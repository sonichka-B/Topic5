package Practice;

public class DailyReport extends ReportGenerator{
    @Override
    protected void fetchData() {
        System.out.println("Fetching daily data...");
    }

    @Override
    protected void processData() {
        System.out.println("Processing daily data...");
    }
}
