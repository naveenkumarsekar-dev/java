public class MobileAppSubscriber implements Observer {
    @Override
    public void update(String taskName){
        System.out.println("Mobile Notification: Task Completed -" + taskName);
    }
}
