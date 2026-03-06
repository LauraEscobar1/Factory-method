package structures;

import domain.BusinessDocument;

import java.util.LinkedList;
import java.util.Queue;

public class ProcessingQueue {

    private Queue<BusinessDocument> queue = new LinkedList<>();

    public void addDocument(BusinessDocument doc){
        queue.add(doc);
    }

    public BusinessDocument nextDocument(){
        return queue.poll();
    }

}