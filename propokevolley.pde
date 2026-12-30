// ProPokeVolley: volleyball for two frogs and two hungry clouds

final int game_width = 908;
final int game_height = 605;
final float gravity = 0.5;
final float acceleration = 1.0;
final float friction = 0.9;
final float jump_speed = -20.0;

final int player_width = 149;
final int player_height = 160;
final int cloud_width = 161;
final int cloud_height = 150;
final int cloud_y = 100;
final int ball_size = 61;

// The left player is player 0, the right player is player 1
final float[] player_x = { 0.0, game_width - player_width };
final float[] player_y = { game_height - player_height, game_height - player_height };
final float[] player_dx = { 0.0, 0.0 };
final float[] player_dy = { 0.0, 0.0 };
final int[] cloud_x = { 0, game_width - cloud_width };
final int[] scores = { 0, 0 };

final boolean[] is_going_left = { false, false };
final boolean[] is_going_right = { false, false };
final boolean[] is_going_up = { false, false };

float ball_x = (game_width - ball_size) / 2.0;
float ball_y = 0.0;
float ball_dx = 5.0;
float ball_dy = 0.0;

void setup()
{
  size(908, 605); // Must be equal to game_width x game_height
}

void draw()
{
  for (int i = 0; i != 2; ++i) move_player(i);
  move_ball();
  draw_all();
}

void keyPressed()
{
  set_key(true);
}

void keyReleased()
{
  set_key(false);
}

void set_key(boolean is_pressed)
{
  if (key == 'a' || key == 'A') is_going_left[0] = is_pressed;
  if (key == 'd' || key == 'D') is_going_right[0] = is_pressed;
  if (key == 'w' || key == 'W') is_going_up[0] = is_pressed;
  if (key != CODED) return;
  if (keyCode == LEFT) is_going_left[1] = is_pressed;
  if (keyCode == RIGHT) is_going_right[1] = is_pressed;
  if (keyCode == UP) is_going_up[1] = is_pressed;
}

boolean is_jumping(int i)
{
  return player_y[i] < game_height - player_height;
}

void move_player(int i)
{
  if (is_going_left[i]) player_dx[i] -= acceleration;
  if (is_going_right[i]) player_dx[i] += acceleration;
  player_dx[i] *= friction;
  if (is_jumping(i)) player_dy[i] += gravity;
  else if (is_going_up[i]) player_dy[i] = jump_speed;
  player_x[i] = constrain(player_x[i] + player_dx[i], 0, game_width - player_width);
  player_y[i] = min(player_y[i] + player_dy[i], game_height - player_height);
  if (!is_jumping(i)) player_dy[i] = 0.0;
}

void move_ball()
{
  ball_dy += gravity;
  ball_x += ball_dx;
  ball_y += ball_dy;
  if (ball_x < 0) ball_dx = abs(ball_dx);
  if (ball_x > game_width - ball_size) ball_dx = -abs(ball_dx);
  if (ball_y > game_height - ball_size)
  {
    ball_y = game_height - ball_size;
    ball_dy = -abs(ball_dy);
  }
  for (int i = 0; i != 2; ++i)
  {
    bounce_at_player(i);
    if (is_ball_at(cloud_x[i], cloud_y, cloud_width, cloud_height)) feed_cloud(i);
  }
}

// Does the ball touch something with this place and size?
boolean is_ball_at(float x, float y, int w, int h)
{
  float distance = dist(get_ball_center_x(), get_ball_center_y(), x + (w / 2.0), y + (h / 2.0));
  return distance < (ball_size + w) / 2.0;
}

float get_ball_center_x()
{
  return ball_x + (ball_size / 2.0);
}

float get_ball_center_y()
{
  return ball_y + (ball_size / 2.0);
}

void bounce_at_player(int i)
{
  if (!is_ball_at(player_x[i], player_y[i], player_width, player_height)) return;
  float to_right = get_ball_center_x() - (player_x[i] + (player_width / 2.0));
  float to_bottom = get_ball_center_y() - (player_y[i] + (player_height / 2.0));
  if (abs(to_right) < abs(to_bottom))
  {
    ball_dy = to_bottom < 0 ? -abs(ball_dy) : abs(ball_dy);
    ball_y += ball_dy;
  }
  else
  {
    ball_dx = to_right < 0 ? -abs(ball_dx) : abs(ball_dx);
    ball_x += ball_dx;
  }
}

// The cloud at the side of a player eats the ball: the other player scores
void feed_cloud(int i)
{
  ++scores[1 - i];
  ball_x = (game_width - ball_size) / 2.0;
  ball_y = 0.0;
  ball_dy = 0.0;
}

void draw_all()
{
  draw_beach();
  for (int i = 0; i != 2; ++i)
  {
    draw_cloud(i);
    draw_frog(i);
  }
  draw_ball();
  draw_scores();
}

void draw_beach()
{
  noStroke();
  // The sky, the sun, the sea and the sand
  background(135, 206, 235);
  fill(255, 230, 90);
  ellipse(454, 110, 110, 110);
  fill(30, 130, 190);
  rect(0, 330, game_width, 100);
  fill(120, 190, 225);
  for (int i = 0; i != 12; ++i) rect((i * 83) % 900, 345 + ((i * 29) % 70), 45, 4);
  fill(240, 215, 155);
  rect(0, 425, game_width, 180);
  fill(220, 190, 125);
  for (int i = 0; i != 40; ++i) ellipse((i * 137) % 900, 440 + ((i * 53) % 160), 7, 4);
  // A small island with a palm tree
  fill(240, 215, 155);
  ellipse(640, 338, 150, 26);
  stroke(140, 95, 50);
  strokeWeight(9);
  line(640, 334, 655, 250);
  stroke(35, 135, 60);
  strokeWeight(8);
  for (int i = 0; i != 5; ++i) line(655, 250, 610 + (i * 23), 262 - (18 * (i % 4 == 0 ? 0 : 2)));
}

// A hungry cloud, that shivers
void draw_cloud(int i)
{
  pushMatrix();
  translate(cloud_x[i] + int(random(-3, 4)), cloud_y + int(random(-3, 4)));
  noStroke();
  fill(95, 100, 125);
  ellipse(80, 78, 130, 104);
  ellipse(35, 85, 66, 62);
  ellipse(126, 85, 66, 62);
  ellipse(52, 42, 66, 62);
  ellipse(105, 38, 72, 64);
  ellipse(55, 118, 60, 50);
  ellipse(108, 118, 60, 50);
  // The mouth has two square teeth
  fill(60, 20, 45);
  ellipse(80, 98, 78, 52);
  fill(255);
  rect(62, 74, 15, 13);
  rect(83, 74, 15, 13);
  // The eyes look at the ball
  fill(255);
  ellipse(56, 52, 30, 30);
  ellipse(104, 52, 30, 30);
  fill(0);
  float look = i == 0 ? 6 : -6;
  ellipse(56 + look, 54, 11, 11);
  ellipse(104 + look, 54, 11, 11);
  popMatrix();
}

// The left frog has red swimming trunks, the right frog has blue ones
void draw_frog(int i)
{
  boolean is_in_air = is_jumping(i);
  pushMatrix();
  translate(player_x[i], player_y[i]);
  // The legs and arms
  noFill();
  stroke(60, 150, 50);
  strokeWeight(15);
  if (is_in_air)
  {
    line(52, 118, 24, 148);
    line(97, 118, 125, 148);
    line(40, 85, 14, 52);
    line(109, 85, 135, 52);
  }
  else
  {
    line(45, 122, 18, 150);
    line(18, 150, 46, 151);
    line(104, 122, 131, 150);
    line(131, 150, 103, 151);
    line(38, 90, 16, 116);
    line(111, 90, 133, 116);
  }
  // The body
  noStroke();
  fill(95, 190, 75);
  ellipse(74, 88, 96, 104);
  fill(225, 240, 170);
  ellipse(74, 88, 60, 66);
  if (i == 0) fill(220, 40, 40);
  else fill(40, 70, 220);
  rect(33, 108, 83, 26, 0, 0, 14, 14);
  // The head
  fill(95, 190, 75);
  ellipse(74, 48, 104, 56);
  ellipse(46, 22, 36, 36);
  ellipse(102, 22, 36, 36);
  fill(255);
  ellipse(46, 21, 24, 24);
  ellipse(102, 21, 24, 24);
  fill(0);
  float look = i == 0 ? 4 : -4;
  ellipse(46 + look, 21, 10, 10);
  ellipse(102 + look, 21, 10, 10);
  // The mouth is open when jumping
  if (is_in_air)
  {
    fill(130, 30, 50);
    ellipse(74, 56, 40, 22);
  }
  else
  {
    noFill();
    stroke(30, 90, 30);
    strokeWeight(4);
    arc(74, 46, 60, 28, 0.2, PI - 0.2);
  }
  popMatrix();
}

// A beach ball, that rolls
void draw_ball()
{
  pushMatrix();
  translate(get_ball_center_x(), get_ball_center_y());
  rotate(get_ball_center_x() / 30.0);
  stroke(60);
  strokeWeight(2);
  for (int i = 0; i != 6; ++i)
  {
    if (i % 2 == 0) fill(255);
    else fill(255, 120, 40);
    arc(0, 0, ball_size - 2, ball_size - 2, i * PI / 3.0, (i + 1) * PI / 3.0, PIE);
  }
  fill(255);
  ellipse(0, 0, 14, 14);
  popMatrix();
}

void draw_scores()
{
  textSize(64);
  textAlign(CENTER);
  fill(220, 40, 40);
  text(scores[0], 330, 70);
  fill(40, 70, 220);
  text(scores[1], 578, 70);
}
