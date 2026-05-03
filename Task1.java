

public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

    // FIX ->> I have initialized  result list to avoid NullPointerException
    List<LoanAccount> result = new ArrayList<>();


    for (LoanAccount account : accounts) {

        // FIX --> I have Skipped null account objects to avoid NullPointerException
        if (account == null) {
            continue;
        }
        // FIX--> Actually, dueDate may be null, that's why I am checking  null condition  before calling before()
        if (account.getDueDate() != null && account.getDueDate().before(new Date())) {

            // I am only including accounts with positive outstanding
            if (account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }
    }

    return result;
}
