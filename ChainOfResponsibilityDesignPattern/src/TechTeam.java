public class TechTeam implements CustomerSupportHandler{

    @Override
    public void handleRequest(Issue issue) {
        if(issue.getSeverity().equals("LEVEL3")){
            issue.setStatus("SUCCESS");
            System.out.println("Issue has been Resolved Successfully by TechTeam. Issue Status: " + issue.getStatus());
        }
        else{
            System.out.println("Issue cannot be resolved by TechTeam. Closing Issue");
            issue.setStatus("FAILED");
            System.out.println("Issue Status: " + issue.getStatus());
        }
    }
}
