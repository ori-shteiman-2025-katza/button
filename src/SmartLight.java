public class SmartLight implements Clickable {


    private boolean mode = false;

   public void connect(Button button){
       button.addListener(this);
   }



    @Override
    public void onClick() {
    if(this.mode){
        this.mode=false;
        System.out.println("light! is off");
    }
        else {
            this.mode=true;
            System.out.println("light! is on");
        }
    }
}
