public class EmailSubscriber implements Observer {
    @Override
    public void update(String taskName){
        System.out.println("Email Notification: Task Completed -" + taskName);
    }
}
