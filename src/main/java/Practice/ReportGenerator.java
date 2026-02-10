package Practice;

abstract class ReportGenerator {
   public final void generate(){
        fetchData();
        processData();
        sendReport();
    }

    protected abstract void fetchData();
    protected abstract void processData();
    protected void sendReport() {
        System.out.println("Report sent successfully.");
    }
}
