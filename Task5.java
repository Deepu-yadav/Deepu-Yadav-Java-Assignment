

public class DocumentValidator {

    // FIX--> I am Using SLF4J logger instead of printStackTrace for  logging
    private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                // FIX--> I am Treating validation failures as expected cases, avoiding RuntimeException
                logger.warn("Validation failed: Document is null");
                return new ValidationResult(false, "Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                // FIX-->  I am Handling expected validation failure without throwing exception
                logger.warn("Validation failed: Empty content");
                return new ValidationResult(false, "Empty content");
            }

            return runValidationRules(content);

        } catch (Exception e) {
            // FIX--> I have replaced printStackTrace with structured logging for unexpected errors
            logger.error("Unexpected error during validation", e);

            // FIX--> To avoid the NullPointerException I am returning a safe ValidationResult.
            return new ValidationResult(false, "Internal validation error");
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX--> I have added null safety check before calling isValid()
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX-->  Do not swallow exceptions -->> log them for debugging
                logger.error("Error processing document in batch", e);
            }
        }
    }
}