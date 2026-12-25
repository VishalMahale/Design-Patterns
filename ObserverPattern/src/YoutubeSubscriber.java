public class YoutubeSubscriber implements Subscriber{
    int id;
    String subscriberName;

    YoutubeSubscriber(int id, String subscriberName){
        this.id = id;
        this.subscriberName = subscriberName;
    }
    @Override
    public void update(TrekWithVishal trekWithVishal) {
        System.out.println("Hey, " + subscriberName + " Video Uploaded: " + " Video Name - " + trekWithVishal.getVideoTitle() +
                " duration : " + trekWithVishal.getDuration() +
                " in playlist : " + trekWithVishal.getPlayListName());
    }
}
