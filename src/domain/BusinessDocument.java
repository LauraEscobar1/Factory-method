package domain;

public class BusinessDocument {

    private String name;
    private String country;
    private String sensitiveData;

    public BusinessDocument(String name, String country, String sensitiveData) {
        this.name = name;
        this.country = country;
        this.sensitiveData = sensitiveData;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getSensitiveData() {
        return sensitiveData;
    }
}

