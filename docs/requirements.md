<!-- markdownlint-disable MD013 --><!-- Tables cannot be split up over lines, hence will break 80 characters per line -->

# Requirements

These are the requirements of ProPokeVolley.
The status of a requirement is 'Done' or 'To do'.
Its proof links to the proof that it is done, or to its GitHub issue.

## 1. Requirements

The requirements of these requirements.

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R1.1 | All requirements are kept in `docs/requirements.md`, in a table for each section | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L198) |
| R1.1.1 | A table of requirements has the columns 'ID' (such as `R1.1`), 'Requirement' (its text), 'Status' and 'Proof' | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L206) |
| R1.1.2 | The status of a requirement is 'Done' or 'To do' | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L216) |
| R1.1.3 | The 'Proof' column links to one or more pieces of proof that the requirement is done: a test in the code, a screenshot or a GitHub issue that has been closed with success | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L226) |
| R1.1.4 | The pieces of proof are numbered, e.g. '1, 2, 3' | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L245) |
| R1.1.5 | The proof for a requirement with the 'To do' status always links to a GitHub issue | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L259) |
| R1.2 | Each requirement has a number, `Ra.b`, where `a` is its section and `b` its place in the section (and `Ra.b.c` for a part of a requirement) | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L269) |
| R1.2.1 | Each requirement that is done, and can be tested by code, is tested by one minimal test, of which the documentation says which requirement it tests, such as `/// Tests R1.2: ...` | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L279) |
| R1.3 | The section headings are numbered successively, starting at 1, such as '1. Requirements'. The requirements of a section start with the number of their section, such as `R1.`, and are numbered successively, as are their parts | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L295) |
| R1.4 | When a requirement mentions another section, such as [the screen](#4-screen) or [the website](#8-website), it links to that section | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L319) |

## 2. Game

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R2.1 | ProPokeVolley is a volleyball game for two players | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L338) |
| R2.2 | The goal is to feed the ball to the cloud at the side of the other player | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L345) |
| R2.3 | Each player has a key to go left, a key to go right and a key to jump. The left player uses A, D and W, the right player uses the arrow keys | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L359) |
| R2.4 | The goal of the game is to be simple and fun and not too serious | Done | [1](screenshots/propokevolley_2_0.png) |

## 3. Rules

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R3.1 | The ball starts at the top, in the middle, and falls | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L376) |
| R3.2 | The ball bounces at the ground and at the sides | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L390) |
| R3.3 | A player speeds up for as long as a key is held and slows down after that | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L413) |
| R3.4 | A player stays within the game and can only jump from the ground | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L430) |
| R3.5 | The ball bounces at the players, away from them | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L454) |
| R3.6 | When a cloud eats the ball, the other player gets a point and the ball starts again at the top | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L482) |

## 4. Screen

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R4.1 | The game is 908 x 605 pixels | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L495) |
| R4.2 | The players are frogs: the left one has red swimming trunks, the right one has blue swimming trunks | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L511), [2](screenshots/propokevolley_2_0.png) |
| R4.3 | A frog looks different when it jumps | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L527), [2](screenshots/propokevolley_2_0.png) |
| R4.4 | The clouds have an open mouth and shiver | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L537), [2](screenshots/propokevolley_2_0.png) |
| R4.5 | The ball is a beach ball in white and orange, that rolls | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L555), [2](screenshots/propokevolley_2_0.png) |
| R4.6 | The scores are shown at the top, in the color of the swimming trunks of the player | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L574), [2](screenshots/propokevolley_2_0.png) |
| R4.7 | All that can be seen is drawn by the game itself, to prevent copyright issues | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L589) |

## 5. Technical

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R5.1 | The code is at <https://github.com/richelbilderbeek/ProPokeVolley> | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L597) |
| R5.2 | Written in Processing 4 | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L604) |
| R5.3 | The browser version is the same code, run by Processing.js | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L612) |
| R5.4 | The game is free software, with the GPL 3.0 license | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L620) |
| R5.5 | ProPokeVolley has a 100% code coverage | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L627) |
| R5.6 | Each requirement that can be tested by code, must be tested by code. Such requirements provide proof by a direct link to the test with which the requirement is tested | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L641) |

## 6. Platforms and release

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R6.1 | The game is cross-platform: it runs on Linux and Windows | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L655) |
| R6.2 | The Windows version can be downloaded and runs without installing Java or Processing | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L662) |
| R6.3 | The game can be played in a web browser | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L670) |
| R6.4 | The game can be played on [itch.io](https://richelbilderbeek.itch.io/propokevolley) | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L678) |
| R6.5 | Every change to the game is uploaded to itch.io automatically | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L685) |
| R6.6 | The game can be downloaded as a Debian package, for Debian 13 and Ubuntu 24.04 or newer | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L692) |

## 7. Continuous integration

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R7.1 | A CI script checks that the game builds and that its tests pass | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L701) |
| R7.2 | A CI script checks that the code coverage is 100% | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L709) |
| R7.3 | A CI script checks that the desktop versions start and keep running | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L716) |
| R7.4 | A CI script checks that the browser version works, by playing it in a browser | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L724) |
| R7.5 | A CI script checks the style of all Markdown files | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L731) |
| R7.6 | A CI script checks the spelling of all Markdown files | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L738) |
| R7.7 | A CI script checks for broken links | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L745) |
| R7.8 | A CI script checks that the Debian package installs, runs and uninstalls on clean Debian and Ubuntu systems | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L752) |
| R7.9 | The game's code coverage is displayed as a badge in the root `README.md` file | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L760) |

## 8. Website

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R8.1 | There is a Zensical website about the game, that is updated by a CI script | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L769) |
| R8.2 | The 'Play' page has the game, playable in the browser | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L776) |
| R8.3 | The 'Devlog' page has the posts of the devlog on itch.io, newest first | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L784) |
| R8.4 | The visitors of each page are counted with GoatCounter, without using cookies | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L795) |
| R8.5 | The website has a page called 'Screenshots', which shows screenshots of new features in later releases | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L803), [2](screenshots/propokevolley_2_0.png) |
| R8.6 | The website of the game matches the theme of the game and uses in-game sprites as elements of that theme | Done | [1](https://github.com/richelbilderbeek/ProPokeVolley/blob/main/tests/propokevolley_test.java#L821), [2](screenshots/website.png) |
| R8.7 | Upon a new release, the devlog post is posted to LinkedIn | To do | [1](https://github.com/richelbilderbeek/ProPokeVolley/issues/2) |

<!-- markdownlint-enable MD013 -->
