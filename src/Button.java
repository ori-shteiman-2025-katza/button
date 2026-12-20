public class Button {
private Clickable[] listeners = new Clickable[5];
private Clickable listener;

public void addListener(Clickable listener){
    for (int i = 0; i < 5; i++) {
        if(listeners[i]== listener)
            return;
        if(listeners[i] == null){
            listeners[i]=listener;
            return;
        }
    }
    System.out.println("Button is full");
}
public Clickable getLast(){
    if(listeners[0]==null)
        return null;
    for (int i=1; i<5; i++){
        if(listeners[i]==null)
            return listeners[i-1];
    }
    return listeners[5];
}
public void removeListener(Clickable listener){
    boolean flag=false;
    for (int i = 0; i < 5; i++) {
        if(listeners[i]==listener){
            listeners[i]=getLast();
            flag=true;
        }
        if(flag && listeners[i]==getLast())
            listeners[i]=null;
    }
}
public void click(){
    if(listeners[0]!=null){
        for (int i = 0; i < 5; i++) {
            if(listeners[i]==null){
                return;
            }
            listeners[i].onClick();
        }
    }
}

}
