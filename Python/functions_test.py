import unittest
from Python.functions import *

class TestBike(unittest.TestCase):

    def test_bike_initial_state(self):
        bike = Bike()
        actual = bike.bike_status()
        expected = False
        self.assertEqual(actual, expected)

    def test_turn_on_bike(self):
        bike = Bike()
        bike.turn_on_bike()
        self.assertTrue(bike.bike_status())

    def test_turn_off_bike(self):
        bike = Bike()
        bike.turn_on_bike()
        bike.speed = 0
        bike.turn_off_bike()

        self.assertFalse(bike.on)
        self.assertEqual(bike.gear, 1)
        self.assertEqual(bike.speed, 0)

    def test_accelerate(self):
        bike = Bike()
        bike.turn_on_bike()
        bike.gear = 2
        bike.accelerate()
        self.assertEqual(bike.speed, 2)

    def test_decelerate(self):
        bike = Bike()
        bike.turn_on_bike()
        bike.gear = 3
        bike.speed = 10
        bike.decelerate()
        self.assertEqual(bike.speed, 7)
