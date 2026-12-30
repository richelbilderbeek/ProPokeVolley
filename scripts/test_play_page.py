#!/usr/bin/env python3
"""Play the browser version of the game on the 'Play' page of a built website.

Usage: test_play_page.py <URL of the play page>

The ball must move and both frogs must move when holding their keys.
"""
import sys
import time

import cv2
import numpy
from playwright.sync_api import sync_playwright

TIMEOUT_SECS = 60
WIDTH = 908
HEIGHT = 605
# The color of the swimming trunks of each frog: blue, green, red
COLORS = {"left": (40, 40, 220), "right": (220, 70, 40)}

def find_frogs(shot):
    """Get the x and y coordinate of the swimming trunks of each frog."""
    frogs = {}
    for name, color in COLORS.items():
        # The scores have these colors too
        area = shot[100:].astype(int)
        rows, columns = numpy.nonzero(
            (numpy.abs(area - color) < 30).all(axis=2))
        if len(columns) < 100:
            return None
        frogs[name] = (int(columns.mean()), int(rows.mean()) + 100)
    return frogs


def find_ball(shot):
    """Get the y coordinate of the ball, by its orange parts."""
    is_ball = (numpy.abs(shot.astype(int) - (40, 120, 255)) < 30).all(axis=2)
    rows = numpy.nonzero(is_ball)[0]
    return int(rows.mean()) if len(rows) else None


def main():
    url = sys.argv[1]
    errors = []
    with sync_playwright() as playwright:
        browser = playwright.chromium.launch()
        # High enough to not have the header of the website over the game
        page = browser.new_page(viewport={"width": 1600, "height": 2000})
        page.on("pageerror", lambda error: errors.append(str(error)))
        page.goto(url)
        frame = page.locator("iframe")

        def screenshot():
            data = numpy.frombuffer(frame.screenshot(), numpy.uint8)
            image = cv2.imdecode(data, cv2.IMREAD_COLOR)
            return cv2.resize(image, (WIDTH, HEIGHT),
                              interpolation=cv2.INTER_NEAREST)

        def wait_for(what, read, is_good):
            print(f"Waiting for {what}")
            deadline = time.time() + TIMEOUT_SECS
            value = read(screenshot())
            while time.time() < deadline:
                if value is not None and is_good(value):
                    print(f"  {value}")
                    return value
                time.sleep(0.05)
                value = read(screenshot())
            raise AssertionError(f"No {what}, but {value}")

        frogs = wait_for("both frogs", find_frogs, lambda frogs: True)
        wait_for("the ball at the top", find_ball, lambda y: y < 150)
        wait_for("the ball falling down", find_ball, lambda y: y > 250)
        frame.click()
        for key, name, is_good in (
                ("d", "left", lambda x, y: x > frogs["left"][0] + 100),
                ("a", "left", lambda x, y: x < frogs["left"][0] + 50),
                ("w", "left", lambda x, y: y < frogs["left"][1] - 100),
                ("ArrowLeft", "right", lambda x, y: x < frogs["right"][0] - 100),
                ("ArrowUp", "right", lambda x, y: y < frogs["right"][1] - 100)):
            page.keyboard.down(key)
            wait_for(f"the {name} frog after holding '{key}'", find_frogs,
                     lambda found: is_good(*found[name]))
            page.keyboard.up(key)
        assert not errors, errors
        browser.close()
    print("OK: the game can be played")


if __name__ == "__main__":
    main()
