package dataflowsystem;

import java.util.logging.Level;
import java.util.logging.Logger;


public class DataFlowSystem {

    
    private static boolean isDataCollected = false;
    private static boolean isDataProcessed = false;
    
    public static void main(String[] args) {
        
        Thread dataCollectThread = new DataCollectThread();
        Thread dataProcessingThread = new DataProcessingThread();
        Thread dataStorageThread = new DataStorageThread();
        
        
        dataCollectThread.setPriority(Thread.MAX_PRIORITY);
        dataProcessingThread.setPriority(Thread.NORM_PRIORITY);
        dataStorageThread.setPriority(Thread.MIN_PRIORITY);
        
        dataCollectThread.start();
        dataProcessingThread.start();
        dataStorageThread.start();
    }

    
    private static class DataProcessingThread extends Thread {

        @Override
    public void run() {
        
        synchronized (DataFlowSystem.class) {
            try {
                
                while (!isDataCollected) {
                    System.out.println("Waiting for data collection...");
                    DataFlowSystem.class.wait();
                }
                
                
                System.out.println("Data processing started.");
                Thread.sleep(1000); // Simulate processing time
                isDataProcessed = true;
                System.out.println("Data processing completed.");
                
                
                DataFlowSystem.class.notifyAll();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
    

   
    private static class DataStorageThread extends Thread {

        @Override
        public void run(){
            synchronized (DataFlowSystem.class){
                try{
                    
                    while(!isDataProcessed){
                        System.out.println("waiting for data to be processed");
                        DataFlowSystem.class.wait();
                    }
                    
                    System.out.println("Data storage started.");
                    Thread.sleep(1000);
                    System.out.println("Data storage completed."); // Added completion printout
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
    }

    
    private static class DataCollectThread extends Thread {

        @Override
        public void run(){
            synchronized (DataFlowSystem.class){
                System.out.println("Data collection started.");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
                isDataCollected = true;
                System.out.println("Data collection completed.");
               
                DataFlowSystem.class.notifyAll();
            }
        }
    }
}
