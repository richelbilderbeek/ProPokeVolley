# ProPokeVolley

ProPokeVolley is a volleyball game for two players.
It is one of [Richèl Bilderbeek's games](https://richelbilderbeek.github.io/games).

![ProPokeVolley, version 2.0](screenshots/propokevolley_2_0.png)

- [Play it in your browser](play.md)
  or at [itch.io](https://richelbilderbeek.itch.io/propokevolley)
- [Download the Windows version](https://richelbilderbeek.github.io/ProPokeVolley/propokevolley_windows.zip): unzip it and run `propokevolley.exe`
- [Download the Debian package](https://richelbilderbeek.github.io/ProPokeVolley/propokevolley.deb), for Debian 13 and Ubuntu 24.04 or newer:
  see [how to install it](#install-on-debian-and-ubuntu)

ProPokeVolley is written in Processing.

## How to play

The frogs play volleyball below two hungry clouds.
Feed the ball to the cloud at the side of the other player to get a point.
Keep the ball away from the cloud at your own side.

Player|Left|Right|Jump
------|----|-----|----
Left (red)|`A`|`D`|`W`
Right (blue)|Left arrow key|Right arrow key|Up arrow key

## Install on Debian and Ubuntu

Download and install the package:

```bash
wget https://richelbilderbeek.github.io/ProPokeVolley/propokevolley.deb
sudo apt install ./propokevolley.deb
```

Then start ProPokeVolley from the menu, or run `propokevolley`.
Press Escape to quit.
To remove it again, run `sudo apt remove propokevolley`.
