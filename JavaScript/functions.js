const bike = {
    isOn: false,
    speed: 0,
    gear: 0
};

function bikeStatus() {
    return bike.isOn;
}

function turnOnBike() {
    bike.isOn = true;
}

function turnOffBike() {
    if (bike.speed === 0) {
        bike.isOn = false;
        bike.gear = 1;
        bike.speed = 0;
    }
}

function accelerate() {
    if (bike.gear === 1) {
        bike.speed = bike.speed + 1;
    }
    else if (bike.gear === 2) {
        bike.speed = bike.speed + 2;
    }
    else if (bike.gear === 3) {
        bike.speed = bike.speed + 3;
    }
    else if (bike.gear === 4) {
        bike.speed = bike.speed + 4;
    }
}

function decelerate() {
    if (bike.speed === 0) {
        return;
    }
    if (bike.gear === 1) {
        bike.speed = bike.speed - 1;
        if (bike.speed < 0) bike.speed = 0;
    }
    else if (bike.gear === 2) {
        bike.speed = bike.speed - 2;
        if (bike.speed < 0) bike.speed = 0;
    }
    else if (bike.gear === 3) {
        bike.speed = bike.speed - 3;
        if (bike.speed < 0) bike.speed = 0;
    }
    else if (bike.gear === 4) {
        bike.speed = bike.speed - 4;
        if (bike.speed < 0) bike.speed = 0;
    }
}
function getStatus() {
    return `Bike [ON=${bike.isOn}, Speed=${bike.speed}, Gear=${bike.gear}]`;
}

module.exports = {bike, bikeStatus, turnOnBike, turnOffBike, accelerate, decelerate, getStatus };