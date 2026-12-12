/*
 * ================================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ================================================================
 *
 * Use Case 20: Exception Handling During Search Operations
 *
 * Description:
 * This class demonstrates successful and unsuccessful searches,
 * then handles the empty-train case with an exception.
 *
 * At this stage, the application:
 * - Searches a sample consist for present and absent bogie IDs
 * - Validates system state before searching
 * - Reports an empty consist without terminating the application
 *
 * This maps defensive programming using runtime exceptions.
 *
 * Author: Sajani G
 * Version: 1.0
 */
public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("UC20 - Exception Handling During Search");
        System.out.println("====================================\n");

        String[] sampleTrain = {"BG101", "BG205", "BG310"};
        searchBogie(sampleTrain, "BG205");
        searchBogie(sampleTrain, "BG404");

        try {
            searchBogie(new String[0], "BG101");
        } catch (IllegalStateException exception) {
            System.out.println("Search error: " + exception.getMessage());
        }

        System.out.println("\nUC20 execution completed...");
    }

    private static void searchBogie(String[] bogieIds, String searchId) {
        if (bogieIds.length == 0) {
            throw new IllegalStateException("No bogies available in train. Cannot perform search.");
        }
        boolean found = false;
        for (String id : bogieIds) {
            if (id.equals(searchId)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Bogie " + searchId + " found.");
        } else {
            System.out.println("Bogie " + searchId + " not found.");
        }
    }
}
