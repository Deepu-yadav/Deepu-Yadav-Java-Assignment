

public class BankStatementBatchProcessor {

    // FIX-->>  I am Replacing non-thread-safe int with AtomicInteger to ensure atomic increments
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);

                // FIX-->>  I Use atomic increment to avoid race condition.
                processedCount.incrementAndGet();
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    public int getProcessedCount() {
        // FIX--->>  Here I am  Returning actual int value from AtomicInteger
        return processedCount.get();
    }
}