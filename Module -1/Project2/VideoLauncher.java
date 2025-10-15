import java.util.*;
public class VideoLauncher {
    public static void main(String[] args) {
        Scanner kb=new Scanner(System.in);
        VideoStore vs=new VideoStore();
        do{
            System.out.println("MAIN MENU\n==============");
            System.out.println("1. Add Video:\n2. Check out Video:\n3. Return Video:\n4. Receive Rating:\n5. List Inventory:\n6. Exit:");
            System.out.print("Enter your choices (1..6): ");
            int choice=kb.nextInt();
            switch (choice) {
                case 1:
                System.out.print("Enter the name of the video you want to add: ");
                vs.addVideo(kb.next());
                break;
                case 2:
                System.out.print("Enter the name of the video you want to check out: ");
                vs.doCheckout(kb.next());
                break;
                case 3:
                System.out.print("Enter the name of the video you want to return: ");
                vs.doReturn(kb.next());
                break;
                case 4:
                System.out.print("Enter the name of the video you want to rate: ");
                String name=kb.next();
                System.out.print("Enter the rating for this video: ");
                vs.receiveRating(name, kb.nextInt());
                break;
                case 5:
                vs.listInventory();
                break;
                case 6:
                System.out.println("Exiting...!! Thanks for using the application.");
                System.exit(0);
            }
            System.out.println("\n");
        }while(true);
    }
}

class Video {
    private String videoName;
    private boolean checkout;
    private int rating;
    
    public Video(String name){
        this.videoName=name;
    }
    
    public String getName(){
        return videoName;
    }
    public void doCheckout(){
        checkout=true;
    }
    public void doReturn(){
        checkout=false;
    }
    public void receiveRating(int rating){
        this.rating=rating;
    }
    public int getRating(){
        return rating;
    }
    public boolean getCheckout(){
        return checkout;
    }
}
class VideoStore {
    private ArrayList<Video> store=new ArrayList<>();
    
    public void addVideo(String name){
        store.add(new Video(name));
        System.out.println("Video "+name+" added successfully");
    }
    public void doCheckout(String name){
        for(Video v:store){
            if(v.getName().equals(name)){
                v.doCheckout();
                
            }
        }
        System.out.println("Video "+name+" checkout successfully");
    }
    public void doReturn(String name){
        for(Video v:store){
            if(v.getName().equals(name)){
                v.doReturn();
            }
        }
        System.out.println("Video "+name+" returned successfully");
    }
    public void receiveRating(String name,int rating){
        for(Video v:store){
            if(v.getName().equals(name)){
                v.receiveRating(rating);
            }
        }
        System.out.println("Rating "+rating+" has been mapped to the video "+name);
    }
    public void listInventory(){
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("Video Name\t\t|\t\tCheckout Status\t\t|\t\tRating");
        for(Video v:store){
            System.out.println(v.getName()+"\t\t|\t\t"+v.getCheckout()+"\t\t|\t\t"+v.getRating());
        }
        System.out.println("----------------------------------------------------------------------------------------------");
    }
}