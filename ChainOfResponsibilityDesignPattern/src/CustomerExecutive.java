public class CustomerExecutive implements CustomerSupportHandler{

    private CustomerSupportHandler customerSupportHandler;

    public CustomerExecutive(CustomerSupportHandler customerSupportHandler) {
        this.customerSupportHandler = customerSupportHandler;
    }

    @Override
    public void handleRequest(Issue issue) {
        if(issue.getSeverity().equals("LEVEL2")){
            issue.setStatus("SUCCESS");
            System.out.println("Issue has been Resolved Successfully by Customer Executive. Issue Status: " + issue.getStatus());
        }
        else{
            System.out.println("Issue cannot be resolved by Customer Executive. Moving to " + customerSupportHandler.toString());
            customerSupportHandler.handleRequest(issue);
        }
    }
}
