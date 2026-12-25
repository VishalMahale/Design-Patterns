//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Observer Pattern:
        //It is a design pattern where one object automatically notifies multiple other objects whenever
        //any change or any event occurs.
        //One subject and multiple Observers will be there.
        //Subject: TrekWithVishal
        //Observer: Subscriber
        //One-to-many relationship between Subject and Observer.

        TrekWithVishal trekWithVishal = new TrekWithVishal();
        Subscriber subscriber1 = new YoutubeSubscriber(1, "Vishal");
        Subscriber subscriber2 = new YoutubeSubscriber(2, "Priyanka");
        Subscriber subscriber3 = new YoutubeSubscriber(3, "Soham");
        Subscriber subscriber4 = new YoutubeSubscriber(4, "Garima");
        Subscriber instagramFollower1 = new InstagramFollower("@batman","Aditya");
        Subscriber instagramFollower2 = new InstagramFollower("@ironman", "Vishal");

        trekWithVishal.subscribe(subscriber1);
        trekWithVishal.subscribe(subscriber2);
        trekWithVishal.subscribe(subscriber3);
        trekWithVishal.subscribe(subscriber4);
        trekWithVishal.subscribe(instagramFollower1);
        trekWithVishal.subscribe(instagramFollower2);

        trekWithVishal.uploadVideo("Madhyamaheshwar Trek", "Trek to Himalayas", 32);
        trekWithVishal.uploadVideo("Annapurna Base Camp", "Trek to Himalayas", 22);

    }
}