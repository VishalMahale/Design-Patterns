public class Chatbot implements CustomerSupportHandler{
    private CustomerSupportHandler customerSupportHandler;

    public Chatbot(CustomerSupportHandler customerSupportHandler) {
        this.customerSupportHandler = customerSupportHandler;
    }

    @Override
    public void handleRequest(Issue issue) {
        if(issue.getSeverity().equals("LEVEL1")){
            issue.setStatus("SUCCESS");
            System.out.println("Issue has been Resolved Successfully by ChatBot. Issue Status: " + issue.getStatus());
        }
        else{
            System.out.println("Issue cannot be resolved by Chatbot. Moving to " + customerSupportHandler.toString());
            customerSupportHandler.handleRequest(issue);
        }
    }
}
