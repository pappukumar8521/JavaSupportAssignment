import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DocumentValidator {

    private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

    public ValidationResult validate(Document doc) {
        try {
            // FIX: Expected validation failure.
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            // FIX: Validate empty content.
            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {
            // FIX: Log expected validation failures without stack trace.
            logger.warn("Validation failed: {}", e.getMessage());
            return ValidationResult.invalid(e.getMessage());

        } catch (Exception e) {
            // FIX: Log unexpected exceptions.
            logger.error("Unexpected validation error", e);
            return ValidationResult.invalid("Unexpected validation error");
        }
    }

    public void validateBatch(java.util.List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX: Prevent NullPointerException.
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX: Do not swallow exceptions.
                logger.error("Batch validation failed.", e);
            }
        }
    }
}
