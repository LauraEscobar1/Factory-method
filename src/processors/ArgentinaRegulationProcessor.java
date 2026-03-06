package processors;

import domain.BusinessDocument;
import security.EncryptionManager;

public class ArgentinaRegulationProcessor implements ProcessingUnit {

    public void validate(BusinessDocument doc){
        System.out.println("Validating CUIT regulations for Argentina...");
    }

    public void encrypt(BusinessDocument doc){
        EncryptionManager.getInstance().encrypt(doc);
    }

    public void process(BusinessDocument doc){
        System.out.println("Processing Argentine document: " + doc.getName());
    }

}