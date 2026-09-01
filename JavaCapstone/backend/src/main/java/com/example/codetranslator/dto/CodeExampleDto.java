package com.example.codetranslator.dto;

public class CodeExampleDto {

    private String id;
    private String title;
    private String description;
    private String language;
    private String code;

    public CodeExampleDto() {}

    public CodeExampleDto(String id, String title, String description, String language, String code) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.language = language;
        this.code = code;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private String title;
        private String description;
        private String language;
        private String code;

        public Builder id(String id) { this.id = id; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder language(String language) { this.language = language; return this; }
        public Builder code(String code) { this.code = code; return this; }

        public CodeExampleDto build() {
            return new CodeExampleDto(id, title, description, language, code);
        }
    }
}
