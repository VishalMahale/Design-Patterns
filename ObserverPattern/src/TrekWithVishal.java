import java.util.ArrayList;
import java.util.List;

public class TrekWithVishal {

    private String videoTitle;
    private String playListName;
    private int duration;

    private List<Subscriber> subscribersList = new ArrayList<>();

    public String getVideoTitle() {
        return videoTitle;
    }

    public String getPlayListName() {
        return playListName;
    }

    public int getDuration() {
        return duration;
    }

    public List<Subscriber> getSubscribersList() {
        return subscribersList;
    }

    public void subscribe(Subscriber subscriber){
        subscribersList.add(subscriber);
    }

    public void uploadVideo(String videoTitle, String playListName, int duration){
        this.videoTitle = videoTitle;
        this.playListName = playListName;
        this.duration = duration;
        System.out.println(videoTitle + " has been uploaded.");
        for(Subscriber i : subscribersList){
            i.update(this);
        }
    }
}
