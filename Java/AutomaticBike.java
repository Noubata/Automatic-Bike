public class AutomaticBike {

    private boolean bikeIsOn;
    private int currentSpeed;
    private int currentGear; 

    public boolean checkBikeStatus() {
        return bikeIsOn;
    }

    public void setGear(int gear){

        currentGear = gear;
    }

    public int getGear(){
        return currentGear;
    }

    public void setSpeed(int speed){
        currentSpeed = speed;
    }

    public int getSpeed(){
        return currentSpeed;
    }

    public void turnOn() {
        bikeIsOn = true;
    }

    public void turnOff() {
        if (currentSpeed == 0) {
            bikeIsOn = false;
            currentGear = 1;
            currentSpeed = 0;
        }
    }

    public void accelerate() {
        if (currentGear == 1) {
            currentSpeed = currentSpeed + 1;
        }
        else if (currentGear == 2) {
            currentSpeed = currentSpeed + 2;
        }
        else if (currentGear == 3) {
            currentSpeed = currentSpeed + 3;
        }
        else if (currentGear == 4) {
            currentSpeed = currentSpeed + 4;
        }
    }

    public void decelerate() {
        if (currentSpeed == 0) {
            return;
        }

        if (currentGear == 1) {
            currentSpeed = currentSpeed - 1;
            if (currentSpeed < 0) currentSpeed = 0;
        }
        else if (currentGear == 2) {
            currentSpeed = currentSpeed - 2;
            if (currentSpeed < 0) currentSpeed = 0;
        }
        else if (currentGear == 3) {
            currentSpeed = currentSpeed - 3;
            if (currentSpeed < 0) currentSpeed = 0;
        }
        else if (currentGear == 4) {
            currentSpeed = currentSpeed - 4;
            if (currentSpeed < 0) currentSpeed = 0;
        }    
    }
}
