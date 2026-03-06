package security;

import domain.BusinessDocument;

public class EncryptionManager {

    private static EncryptionManager instance;

    private EncryptionManager(){}

    public static EncryptionManager getInstance(){

        if(instance == null){
            instance = new EncryptionManager();
        }

        return instance;
    }

    public void encrypt(BusinessDocument doc){
        System.out.println("Encrypting sensitive data of: " + doc.getName());
    }

}