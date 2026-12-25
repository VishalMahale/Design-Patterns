public class InstagramFollower implements Subscriber{

    String instagramId;
    String userName;
    InstagramFollower(String instagramId, String userName){
        this.instagramId = instagramId;
        this.userName = userName;
    }
    @Override
    public void update(TrekWithVishal trekWithVishal) {
        System.out.println("Hey Insta Buddy, " + instagramId + " Please check out my new video uploaded. Video Name: " +
                trekWithVishal.getVideoTitle() + " Duration: " + trekWithVishal.getDuration() +
                " PlayList Name: " + trekWithVishal.getPlayListName());
    }
}
