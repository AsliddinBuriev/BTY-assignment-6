package Observer;

public class ConcreteObserver implements IObserver {
    private final String userName;
    private final ISubject subject;

    public ConcreteObserver(String userName, ISubject subject) {
        this.userName = userName;
        this.subject = subject;
        subject.registerObserver(this);
    }

    public String getUserName() {
        return userName;
    }

    @Override
    public void update(String availability) {
        System.out.println("Hello " + userName + ", Product is now " + availability + " on Amazon");
    }

    public void removeObserver() {
        subject.removeObserver(this);
    }
}
