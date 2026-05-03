


public class ReportDAO {

    private DataSource dataSource;

    public List<ReportEntry> fetchMonthlyReport(String accountId, int month, int year)
            throws SQLException {

        List<ReportEntry> entries = new ArrayList<>();

        // FIX---> I am Using try-with-resources to ensure automatic closing of resources
        // FIX--> I am using Correct closure order : ResultSet → PreparedStatement → Connection
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM report_entries " +
                             "WHERE account_id = ? AND MONTH(entry_date) = ? " +
                             "AND YEAR(entry_date) = ?"))

             {

            ps.setString(1, accountId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            // FIX--> I am  Including ResultSet in try-with-resources to ensure it is also closed.
            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    entries.add(mapRow(rs));
                }
            }
        }

        return entries;
    }
}