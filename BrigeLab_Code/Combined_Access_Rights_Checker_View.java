import java.util.*;

public class Combined_Access_Rights_Checker_View {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();

        String canView = ((code & 1) != 0) ? "Yes" : "No";
        String canEdit = ((code & 2) != 0) ? "Yes" : "No";
        String canDelete = ((code & 4) != 0) ? "Yes" : "No";

        System.out.println("Code " + code + " -> View: " + canView + " | Edit: " + canEdit + " | Delete: " + canDelete);
    }
}
