public class App {
    public static void main(String[] args) throws Exception {
        iphone iphone1 = new iphone();
        iphone iphone2 = new iphone();

        iphone1.Color = "Gold";
        iphone1.Storage = "128";
        iphone2.Color = "Red";
        

        iphone1.nyala();
        iphone1.mati();
        iphone1.berdering();
        iphone1.memory();

        iphone2.nyala();
        iphone2.mati();
        iphone2.berdering();
    }
}
