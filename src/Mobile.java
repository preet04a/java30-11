public class Mobile {


    public int makeACall(int a){
        return a;
    }
    public String makeACall(String n){
        return n;
    }

    public void downloadGames() {
        System.out.println("Games download started.");
    }

    public void deleteApp(String app) {
        System.out.println("App deleted: " + app);
    }

    public static void main(String[] args) {
        Mobile mb = new Mobile();
        int CallByNo = mb.makeACall(984064449);
        String CallByName = mb.makeACall("Mon");
        System.out.println(CallByNo);
        System.out.println(CallByName);
        mb.downloadGames();
        mb.deleteApp("WhatsApp");
    }
}
