package processors;

import domain.BusinessDocument;
import security.EncryptionManager;

public class MexicoRegulationProcessor implements ProcessingUnit {

    public void validate(BusinessDocument doc){
        System.out.println("Validating RFC compliance for Mexico...");
    }

    public void encrypt(BusinessDocument doc){
        EncryptionManager.getInstance().encrypt(doc);
    }

    public void process(BusinessDocument doc){
        System.out.println("Processing Mexican document: " + doc.getName());
    }

}