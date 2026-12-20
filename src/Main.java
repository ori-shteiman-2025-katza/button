//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Button button = new Button();

    SmartLight light = new SmartLight();
    SmartAlarm alarm = new SmartAlarm();
    SmartDoor door = new SmartDoor();
    light.connect(button);
    alarm.connect(button);
    door.connect(button);
    button.click();
    button.click();


    }

