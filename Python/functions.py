class Bike:
    def __init__(self):
        self.on = False
        self.speed = 0
        self.gear = 0

    def bike_status(self):
        return self.on

    def turn_on_bike(self):
        self.on = True

    def turn_off_bike(self):
        if self.speed == 0:
            self.on = False
            self.gear = 1
            self.speed = 0

    def accelerate(self):
        if self.gear == 1:
            self.speed += 1
        elif self.gear == 2:
            self.speed += 2
        elif self.gear == 3:
            self.speed += 3
        elif self.gear == 4:
            self.speed += 4

    def decelerate(self):
        if self.speed == 0:
            return

        if self.gear == 1:
            self.speed -= 1
        elif self.gear == 2:
            self.speed -= 2
        elif self.gear == 3:
            self.speed -= 3
        elif self.gear == 4:
            self.speed -= 4

        if self.speed < 0:
            self.speed = 0

    def get_status(self):
        return f"Bike [ON={self.on}, Speed={self.speed}, Gear={self.gear}]"
