import java.util.*;
public class Task1 {
    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // FIX: Initialize result list.
        List<LoanAccount> result = new ArrayList<>();
        // FIX: Handle null input.
        if (accounts == null) {
            return result;
        }
        for (LoanAccount account : accounts) {
            // FIX: Prevent NullPointerException for null dueDate.
            if (account.getDueDate() != null &&
                account.getDueDate().before(new Date())) {
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }
        return result;
    }
}
