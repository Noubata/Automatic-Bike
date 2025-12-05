const { bike, bikeStatus, turnOnBike, turnOffBike, accelerate, decelerate, getStatus } = require('./functions');

describe('bikeStatus', () => {
test('check my bike status', () => {
    expect(bikeStatus()).toBe(false);
})
});

describe('turnOnBike', () => {
test('turn my bike on', () => {
    turnOnBike();
    expect(bike.isOn).toBe(true);
})
});

describe('turnOffBike', () => {
test('turn my bike off', () => {
    turnOnBike();
    turnOffBike();
    expect(bike.isOn).toBe(false);
})
});

describe('accelerate', () => {
test('accelerate based on gear', () => {
    turnOnBike();
    bike.speed = 10;
    bike.gear = 2;
    accelerate();
    expect(bike.speed).toBe(12);
})
})

describe('decelerate', () => {
test('decelerate based on gear', () => {
    turnOnBike();
    bike.speed = 10;
    bike.gear = 3;
    decelerate();
    expect(bike.speed).toBe(7);
})
})

describe('getStatus', () => {
test('getStatus returns my bike status', () => {
    turnOnBike();
    bike.speed = 5;
    bike.gear = 2;
    expect(getStatus()).toBe('Bike [ON=true, Speed=5, Gear=2]');
})
})