//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Client client = new Client(new Chatbot(new CustomerExecutive(new TechTeam())));
        Issue issue = new Issue("LEVEL4","OPEN");
        client.raiseIssue(issue);

        //Basically chain of responsibility pattern is what the pattern says. There will be a chain of responsibility that we have to create.
        //Here, in this example CustomerSupportHandler has the responsibility of handling the issue raised by client in the chain on responsibility.
        //First chatbot will try to handle the issue, if it cannot then the CustomerExecutive, if he cannot then TechTeam.
        //If TechTeam does not handle the issue then the issue remains unanswered.
        //Like this we have built the chain of responsibility amongst the Chatbot, CustomerExecutive and TechTeam.
    }
}