package net.genai.ecommerce.dto;

import java.util.UUID;

public class TagDto {
    private UUID tagId;
    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getTagId() {
        return tagId;
    }

    public void setTagId(UUID tagId) {
        this.tagId = tagId;
    }

}
