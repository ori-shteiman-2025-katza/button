public class SmartDoor implements Clickable{

    private boolean open= false;

    public void connect(Button button) {
        button.addListener(this);
    }


    @Override
    public void onClick() {
        if(this.open){
            this.open=false;
            System.out.println("the door is closed");
        }
        else {
            this.open=true;
            System.out.println("the door is open");
        }
    }
    }

