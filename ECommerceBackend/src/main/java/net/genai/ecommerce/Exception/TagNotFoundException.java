package net.genai.ecommerce.Exception;

import java.util.UUID;

public class TagNotFoundException extends RuntimeException {
    private UUID tagId;

    public TagNotFoundException(UUID tagId) {
        super("Tag with ID " + tagId + " not found.");
        this.tagId = tagId;
    }

    public UUID getTagId() {
        return tagId;
    }
}
