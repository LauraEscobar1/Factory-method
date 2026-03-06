package processors;

import domain.BusinessDocument;

public interface ProcessingUnit {

    void validate(BusinessDocument doc);

    void encrypt(BusinessDocument doc);

    void process(BusinessDocument doc);

}