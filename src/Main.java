import domain.BusinessDocument;
import factories.*;
import processors.ProcessingUnit;
import structures.ProcessingQueue;

public class Main {

    public static void main(String[] args) {

        ProcessingQueue queue = new ProcessingQueue();

        queue.addDocument(new BusinessDocument("Invoice-01","Colombia","data"));
        queue.addDocument(new BusinessDocument("Contract-02","Mexico","data"));
        queue.addDocument(new BusinessDocument("Report-03","Argentina","data"));
        queue.addDocument(new BusinessDocument("Certificate-04","Chile","data"));

        BusinessDocument doc;

        while((doc = queue.nextDocument()) != null){

            ProcessingUnitFactory factory;

            switch(doc.getCountry()){

                case "Colombia":
                    factory = new ColombiaUnitFactory();
                    break;

                case "Mexico":
                    factory = new MexicoUnitFactory();
                    break;

                case "Argentina":
                    factory = new ArgentinaUnitFactory();
                    break;

                default:
                    factory = new ChileUnitFactory();

            }

            ProcessingUnit processor = factory.createProcessor();

            processor.validate(doc);
            processor.encrypt(doc);
            processor.process(doc);

            System.out.println("----------------------");
        }
    }
}