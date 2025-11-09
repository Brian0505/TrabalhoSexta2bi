package questao4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;


public abstract class BaseValidator implements Validator {
    
    protected Validator next;

    @Override
    public void setNext(Validator next) {
        this.next = next;
    }

    
    @Override
    public final void validate(ValidationContext context) throws ValidationException {
        
        if (context.isBreakerTripped()) {
            System.out.println("WARN: Circuit Breaker ativado. Pulando validador: " + getName());
            return;
        }

        try {
          
            runWithTimeout(context);
            
            
            context.addExecutedValidator(this);

           
            if (next != null) {
                next.validate(context);
            }
        } catch (ValidationException e) {
            
            context.addFailure(e.getMessage());
            throw e; 
        }
    }
    
    
    private void runWithTimeout(ValidationContext context) throws ValidationException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Void> future = executor.submit(() -> {
            executeValidation(context); // Chama o método abstrato
            return null;
        });

        try {
           
            future.get(getTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            future.cancel(true); // Interrompe a thread
            throw new ValidationException(getName() + " falhou por TIMEOUT.");
        } catch (Exception e) {
           
            if (e.getCause() instanceof ValidationException) {
                throw (ValidationException) e.getCause();
            }
            throw new ValidationException("Erro inesperado em " + getName() + ": " + e.getMessage());
        } finally {
            executor.shutdownNow();
        }
    }

   
    @Override
    public void rollback(ValidationContext context) {
        // Por padrão, validadores não fazem rollback.
    }

   
    protected abstract void executeValidation(ValidationContext context) throws ValidationException;
    
   
    public abstract String getName();
    
    
    protected abstract long getTimeoutMillis();
}
