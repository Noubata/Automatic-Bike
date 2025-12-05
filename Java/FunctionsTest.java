import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class FunctionsTest {

    @Test
    void checkMyDefaultStatus() {
        AutomaticBike bike = new AutomaticBike();
        boolean actual = bike.checkBikeStatus();
        assertFalse(actual);
    }

    @Test
    void testThatMyBikeTurnOn() {
        AutomaticBike bike= new AutomaticBike();
        bike.turnOn();
        boolean actual = bike.checkBikeStatus();
        assertTrue(actual);
    }

    @Test
    void testThatMyBikeTurnOff() {
        AutomaticBike bike= new AutomaticBike();
        bike.turnOn();
        bike.turnOff();
        boolean actual = bike.checkBikeStatus();
        assertFalse(actual);
    }
    
    @Test
    void testMyGear(){
        AutomaticBike bike = new AutomaticBike();
        bike.turnOn();
        bike.setGear(3);
        int actual = bike.getGear();
        int expected = 3;
        assertEquals(expected, actual);
    }

    @Test
    void setMyGear(){
        AutomaticBike bike = new AutomaticBike();
        bike.turnOn();
        int actual = bike.getGear();
        int expected = 0;
        assertEquals(expected, actual);

    }

    @Test
    void testThatTheBikeAccelerates() {
        AutomaticBike bike = new AutomaticBike();
        bike.turnOn();
        

        bike.setGear(2);
        bike.setSpeed(50);
        bike.accelerate();
        int actual = bike.getSpeed();
        int expected = 52;
        assertEquals(expected, actual);

    }

    @Test
    void testThatTheBikeDecelerates() {
        AutomaticBike bike = new AutomaticBike();
        bike.turnOn();
        bike.setGear(2);
        bike.setSpeed(15);
        bike.decelerate();
        int actual = bike.getSpeed();
        int expected = 13;
        assertEquals(expected, actual);
    }
}
