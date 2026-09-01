package com.example.codetranslator.dto;

public class LanguageDto {

    private String id;
    private String name;
    private String extension;
    private String monacoId;
    private String icon;

    public LanguageDto() {}

    public LanguageDto(String id, String name, String extension, String monacoId, String icon) {
        this.id = id;
        this.name = name;
        this.extension = extension;
        this.monacoId = monacoId;
        this.icon = icon;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getExtension() { return extension; }
    public void setExtension(String extension) { this.extension = extension; }

    public String getMonacoId() { return monacoId; }
    public void setMonacoId(String monacoId) { this.monacoId = monacoId; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String id;
        private String name;
        private String extension;
        private String monacoId;
        private String icon;

        public Builder id(String id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder extension(String extension) { this.extension = extension; return this; }
        public Builder monacoId(String monacoId) { this.monacoId = monacoId; return this; }
        public Builder icon(String icon) { this.icon = icon; return this; }

        public LanguageDto build() {
            return new LanguageDto(id, name, extension, monacoId, icon);
        }
    }
}
