public class SmartAlarm implements Clickable{

private int count=0;

public void connect(Button button){
    button.addListener(this);
}




    @Override
    public void onClick() {
        ++this.count;
        System.out.println("Alarm! the total of clicks: "+count);
    }
}
