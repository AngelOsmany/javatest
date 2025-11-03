import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.Arrays;

/**
 * This class demonstrates both QuickSort algorithm and Java logging capabilities
 */
public class LoggingExample {
    private static final Logger logger = Logger.getLogger(LoggingExample.class.getName());
    
    public static void main(String[] args) {
        // Configure logger to show ALL levels including FINE (debug)
        logger.setLevel(Level.ALL);
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.ALL);
        for (var handler : rootLogger.getHandlers()) {
            handler.setLevel(Level.ALL);
        }
        
        // Logging section
        logger.info("Application started.");
        
        int balance = 100;
        int withdrawal = 200;
        
        // This will now show up as DEBUG level
        logger.fine("DEBUG: Current balance: " + balance);
        
        if (withdrawal > balance) {
            logger.warning("Insufficient funds for withdrawal.");
        }
        
        try {
            int result = balance / 0;
        } catch (ArithmeticException e) {
            logger.severe("Error: Division by zero - " + e.getMessage());
        }
        
        // QuickSort algorithm test
        logger.info("Testing QuickSort algorithm...");
        int[] numbers = {50, 57, 40, 87, 99, 2, 45, 67, 77, 89, 33, 1, 3, 14, 16, 73, 57};
        
        logger.fine("DEBUG: Original array: " + Arrays.toString(numbers));
        quickSort(numbers, 0, numbers.length - 1);
        logger.info("Sorted array: " + Arrays.toString(numbers));
        
        logger.info("Application finished successfully.");
    }
    
    // QuickSort algorithm
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }
    
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                // Swap elements
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        // Swap pivot to correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }
}