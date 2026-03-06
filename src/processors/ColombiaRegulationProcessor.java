package processors;

import domain.BusinessDocument;
import security.EncryptionManager;

public class ColombiaRegulationProcessor implements ProcessingUnit {

    public void validate(BusinessDocument doc){
        System.out.println("Validating DIAN regulations for Colombia...");
    }

    public void encrypt(BusinessDocument doc){
        EncryptionManager.getInstance().encrypt(doc);
    }

    public void process(BusinessDocument doc){
        System.out.println("Processing Colombian document: " + doc.getName());
    }

}