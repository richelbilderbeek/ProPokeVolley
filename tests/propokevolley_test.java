import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.junit.Test;

import processing.awt.PGraphicsJava2D;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PImage;

/// The test of each requirement of ProPokeVolley, see docs/requirements.md
public class propokevolley_test
{
  private static final String TEST_FILE = "tests/propokevolley_test.java";
  private static final String REPO_URL = "https://github.com/richelbilderbeek/ProPokeVolley";

  /// The requirements that cannot be tested by code, for example because these are
  /// a matter of taste. These have another kind of proof, such as a screenshot
  private static final Set<String> UNTESTABLE_REQUIREMENTS = Set.of("R2.4");

  /// A row in a table of requirements
  private record requirement(String id, String text, String status, String proof) {}

  // Reading files

  private static String read(final String filename) throws IOException
  {
    return Files.readString(Path.of(filename));
  }

  /// All first captures of a regular expression in a text
  private static List<String> find_all(final String text, final String pattern)
  {
    final List<String> found = new ArrayList<>();
    final Matcher matcher = Pattern.compile(pattern, Pattern.MULTILINE).matcher(text);
    while (matcher.find()) found.add(matcher.group(1));
    return found;
  }

  private static List<requirement> read_requirements() throws IOException
  {
    final List<requirement> requirements = new ArrayList<>();
    final Matcher row = Pattern.compile(
      "^\\| (R\\d\\S*) \\| (.*) \\| ([^|]*) \\| ([^|]*) \\|$", Pattern.MULTILINE
    ).matcher(read("docs/requirements.md"));
    while (row.find())
    {
      requirements.add(new requirement(row.group(1), row.group(2), row.group(3), row.group(4)));
    }
    return requirements;
  }

  /// The section headings, without '## '
  private static List<String> read_headings() throws IOException
  {
    return find_all(read("docs/requirements.md"), "^## (.*)$");
  }

  /// The number of the line at which each requirement is tested.
  private static TreeMap<String, List<Integer>> find_requirement_tests() throws IOException
  {
    final TreeMap<String, List<Integer>> tests = new TreeMap<>();
    final Pattern documentation = Pattern.compile("^ */// Tests (R[\\d.]*\\d): .*");
    int line_number = 0;
    for (final String line: read(TEST_FILE).split("\n"))
    {
      ++line_number;
      final Matcher matcher = documentation.matcher(line);
      if (matcher.matches())
      {
        tests.computeIfAbsent(matcher.group(1), id -> new ArrayList<>()).add(line_number);
      }
    }
    return tests;
  }

  private static void assert_contains(final String filename, final String... texts) throws IOException
  {
    for (final String text: texts)
    {
      assertTrue("No '" + text + "' in " + filename, read(filename).contains(text));
    }
  }

  // Playing the game

  private static final int WIDTH = 908;
  private static final int HEIGHT = 605;
  private static final int BLACK = 0xff000000;

  /// Start the game, without showing it on a screen
  private static propokevolley create_game()
  {
    final propokevolley g = new propokevolley();
    final PGraphicsJava2D screen = new PGraphicsJava2D();
    screen.setParent(g);
    screen.setPrimary(true);
    screen.setSize(WIDTH, HEIGHT);
    g.g = screen;
    g.width = WIDTH;
    g.height = HEIGHT;
    screen.beginDraw();
    g.setup();
    return g;
  }

  private static void press(final propokevolley g, final char key)
  {
    g.key = key;
    g.keyCode = key;
    g.keyPressed();
  }

  private static void press_arrow(final propokevolley g, final int key_code)
  {
    g.key = PConstants.CODED;
    g.keyCode = key_code;
    g.keyPressed();
  }

  private static void draw(final propokevolley g, final int n_steps)
  {
    for (int i = 0; i != n_steps; ++i) g.draw();
  }

  private static int count_pixels(final PImage image, final int color)
  {
    image.loadPixels();
    return (int)Arrays.stream(image.pixels).filter(p -> p == color).count();
  }

  private static final int LEFT = 0;
  private static final int RIGHT = 1;

  private static void release(final propokevolley g, final char key)
  {
    g.key = key;
    g.keyCode = key;
    g.keyReleased();
  }

  private static void release_arrow(final propokevolley g, final int key_code)
  {
    g.key = PConstants.CODED;
    g.keyCode = key_code;
    g.keyReleased();
  }

  /// Put the ball at the center of the game, without speed, and the players at the ground
  private static void put_ball(final propokevolley g, final float center_x, final float center_y)
  {
    g.ball_x = center_x - 30.5f;
    g.ball_y = center_y - 30.5f;
    g.ball_dx = 0.0f;
    g.ball_dy = 0.0f;
  }

  /// Hold the key of a player for some steps
  private static propokevolley hold(final char key, final int n_steps)
  {
    final propokevolley g = create_game();
    put_ball(g, 454.0f, 0.0f);
    press(g, key);
    draw(g, n_steps);
    return g;
  }

  /// Hold the arrow key of a player for some steps
  private static propokevolley hold_arrow(final int key_code, final int n_steps)
  {
    final propokevolley g = create_game();
    put_ball(g, 454.0f, 0.0f);
    press_arrow(g, key_code);
    draw(g, n_steps);
    return g;
  }

  private static final int RED = 0xffdc2828;
  private static final int BLUE = 0xff2846dc;

  // Tests

  /// Tests R1.1: All requirements are kept in `docs/requirements.md`, in a table for each section
  @Test
  public void requirements_are_in_a_table_per_section() throws IOException
  {
    assertFalse(read_requirements().isEmpty());
    assertEquals(read_headings().size(), find_all(read("docs/requirements.md"), "^(\\| ID \\|.*)$").size());
  }

  /// Tests R1.1.1: A table of requirements has the columns 'ID' (such as `R1.1`), 'Requirement' (its text), 'Status' and 'Proof'
  @Test
  public void requirements_tables_have_the_same_columns() throws IOException
  {
    for (final String header: find_all(read("docs/requirements.md"), "^(\\| ID \\|.*)$"))
    {
      assertEquals("| ID | Requirement | Status | Proof |", header);
    }
  }

  /// Tests R1.1.2: The status of a requirement is 'Done' or 'To do'
  @Test
  public void requirements_have_a_valid_status() throws IOException
  {
    for (final requirement r: read_requirements())
    {
      assertTrue(r.id(), Set.of("Done", "To do").contains(r.status()));
    }
  }

  /// Tests R1.1.3: The proof is a test, a screenshot or a GitHub issue
  @Test
  public void requirements_have_valid_proof() throws IOException
  {
    final Pattern valid = Pattern.compile(
      Pattern.quote(REPO_URL) + "/(blob/main/" + Pattern.quote(TEST_FILE) + "#L\\d+|issues/\\d+)|screenshots/\\w+\\.png"
    );
    for (final requirement r: read_requirements())
    {
      final List<String> links = find_all(r.proof(), "\\[\\d+\\]\\(([^)]*)\\)");
      assertFalse(r.id(), links.isEmpty());
      for (final String link: links)
      {
        assertTrue(r.id(), valid.matcher(link).matches());
        if (link.endsWith(".png")) assertTrue(link, Files.exists(Path.of("docs", link)));
      }
    }
  }

  /// Tests R1.1.4: The pieces of proof are numbered, e.g. '1, 2, 3'
  @Test
  public void requirements_proof_is_numbered() throws IOException
  {
    for (final requirement r: read_requirements())
    {
      int expected = 0;
      for (final String number: find_all(r.proof(), "\\[([^\\]]*)\\]"))
      {
        assertEquals(r.id(), String.valueOf(++expected), number);
      }
    }
  }

  /// Tests R1.1.5: The proof for a requirement with the 'To do' status always links to a GitHub issue
  @Test
  public void requirements_to_do_have_an_issue() throws IOException
  {
    for (final requirement r: read_requirements())
    {
      assertTrue(r.id(), r.status().equals("Done") || r.proof().contains("/issues/"));
    }
  }

  /// Tests R1.2: Each requirement has a number, `Ra.b` or `Ra.b.c`
  @Test
  public void requirements_have_a_number() throws IOException
  {
    for (final requirement r: read_requirements())
    {
      assertTrue(r.id(), r.id().matches("R\\d+\\.\\d+(\\.\\d+)?"));
    }
  }

  /// Tests R1.2.1: Each requirement that is done, and can be tested by code, is tested by one test
  @Test
  public void requirements_are_tested_by_one_test() throws IOException
  {
    final TreeMap<String, List<Integer>> tests = find_requirement_tests();
    final Set<String> ids = new HashSet<>();
    for (final requirement r: read_requirements())
    {
      ids.add(r.id());
      if (!r.status().equals("Done")) continue;
      final int n_tests = UNTESTABLE_REQUIREMENTS.contains(r.id()) ? 0 : 1;
      assertEquals(r.id(), n_tests, tests.getOrDefault(r.id(), List.of()).size());
    }
    for (final String id: tests.keySet()) assertTrue(id, ids.contains(id));
  }

  /// Tests R1.3: The sections, requirements and their parts are numbered successively
  @Test
  public void requirements_are_numbered_successively() throws IOException
  {
    int section = 0;
    int place = 0;
    int part = 0;
    for (final String line: read("docs/requirements.md").split("\n"))
    {
      if (line.startsWith("## "))
      {
        ++section;
        place = 0;
        assertTrue(line, line.startsWith("## " + section + ". "));
      }
      final List<String> ids = find_all(line, "^\\| (R\\d\\S*) \\|");
      if (ids.isEmpty()) continue;
      final boolean is_part = ids.get(0).chars().filter(c -> c == '.').count() == 2;
      part = is_part ? part + 1 : 0;
      if (!is_part) ++place;
      assertEquals("R" + section + "." + place + (is_part ? "." + part : ""), ids.get(0));
    }
  }

  /// Tests R1.4: When a requirement mentions another section, it links to that section
  @Test
  public void requirements_link_to_other_sections() throws IOException
  {
    final List<String> anchors = read_headings().stream()
      .map(h -> h.toLowerCase().replaceAll("[^a-z0-9 ]", "").replace(' ', '-'))
      .collect(Collectors.toList());
    for (final requirement r: read_requirements())
    {
      for (final String anchor: find_all(r.text(), "\\]\\(#([^)]*)\\)"))
      {
        assertTrue(r.id() + ": " + anchor, anchors.contains(anchor));
      }
      final String without_links = r.text().toLowerCase().replaceAll("\\[[^\\]]*\\]\\(#[^)]*\\)", "");
      assertTrue(r.id(), r.id().startsWith("R4.") || !without_links.contains("the screen"));
      assertTrue(r.id(), r.id().startsWith("R8.") || !without_links.contains("the website"));
    }
  }

  /// Tests R2.1: ProPokeVolley is a volleyball game for two players
  @Test
  public void game_is_volleyball() throws IOException
  {
    assert_contains("docs/README.md", "ProPokeVolley is a volleyball game for two players");
  }

  /// Tests R2.2: The goal is to feed the ball to the cloud at the side of the other player
  @Test
  public void goal_is_to_feed_the_cloud()
  {
    for (final int side: new int[] { LEFT, RIGHT })
    {
      final propokevolley g = create_game();
      put_ball(g, side == LEFT ? 80.0f : 827.0f, 100.0f);
      g.draw();
      assertEquals(0, g.scores[side]);
      assertEquals(1, g.scores[1 - side]);
    }
  }

  /// Tests R2.3: Each player has a key to go left, a key to go right and a key to jump
  @Test
  public void players_have_keys()
  {
    for (final char key: new char[] { 'd', 'D' }) assertTrue(hold(key, 5).player_x[LEFT] > 0.0f);
    for (final char key: new char[] { 'w', 'W' }) assertTrue(hold(key, 5).is_jumping(LEFT));
    for (final char key: new char[] { 'a', 'A' }) assertTrue(hold(key, 5).player_dx[LEFT] < 0.0f);
    assertTrue(hold_arrow(PConstants.LEFT, 5).player_x[RIGHT] < 759.0f);
    assertTrue(hold_arrow(PConstants.UP, 5).is_jumping(RIGHT));
    assertTrue(hold_arrow(PConstants.RIGHT, 5).player_dx[RIGHT] > 0.0f);
    // The other player and other keys do nothing
    assertEquals(759.0f, hold('d', 5).player_x[RIGHT], 0.0f);
    assertEquals(0.0f, hold_arrow(PConstants.LEFT, 5).player_x[LEFT], 0.0f);
    assertEquals(0.0f, hold('x', 5).player_x[LEFT], 0.0f);
    assertEquals(759.0f, hold_arrow(PConstants.DOWN, 5).player_x[RIGHT], 0.0f);
  }

  /// Tests R3.1: The ball starts at the top, in the middle, and falls
  @Test
  public void ball_falls()
  {
    final propokevolley g = create_game();
    assertEquals(454.0f, g.get_ball_center_x(), 0.0f);
    assertEquals(0.0f, g.ball_y, 0.0f);
    g.draw();
    final float first = g.ball_y;
    g.draw();
    assertTrue(first > 0.0f);
    assertTrue(g.ball_y - first > first);
  }

  /// Tests R3.2: The ball bounces at the ground and at the sides
  @Test
  public void ball_bounces()
  {
    final propokevolley g = create_game();
    put_ball(g, 454.0f, 570.0f);
    g.ball_dy = 10.0f;
    g.draw();
    assertTrue(g.ball_dy < 0.0f);
    // The sides, between the cloud and the player
    for (final int direction: new int[] { -1, 1 })
    {
      put_ball(g, 454.0f + (direction * 423.0f), 300.0f);
      g.player_y[LEFT] = 0.0f;
      g.player_y[RIGHT] = 0.0f;
      g.player_x[LEFT] = 380.0f;
      g.player_x[RIGHT] = 380.0f;
      g.ball_dx = direction * 5.0f;
      g.draw();
      assertEquals(-direction * 5.0f, g.ball_dx, 0.0f);
    }
  }

  /// Tests R3.3: A player speeds up for as long as a key is held and slows down after that
  @Test
  public void players_speed_up()
  {
    final propokevolley g = hold('d', 1);
    final float speed = g.player_dx[LEFT];
    g.draw();
    assertTrue(g.player_dx[LEFT] > speed);
    release(g, 'd');
    draw(g, 20);
    assertTrue(g.player_dx[LEFT] < speed);
    final propokevolley h = hold_arrow(PConstants.LEFT, 2);
    release_arrow(h, PConstants.LEFT);
    draw(h, 50);
    assertEquals(0.0f, h.player_dx[RIGHT], 0.1f);
  }

  /// Tests R3.4: A player stays within the game and can only jump from the ground
  @Test
  public void players_stay_within_the_game()
  {
    assertEquals(0.0f, hold('a', 100).player_x[LEFT], 0.0f);
    assertEquals(759.0f, hold('d', 300).player_x[LEFT], 0.0f);
    final propokevolley g = hold('w', 1);
    float speed = g.player_dy[LEFT];
    assertEquals(-20.0f, speed, 0.0f);
    int n_steps = 1;
    while (g.is_jumping(LEFT))
    {
      release(g, 'w');
      press(g, 'w');
      g.draw();
      ++n_steps;
      // Gravity pulls the player down
      if (g.is_jumping(LEFT)) assertTrue(g.player_dy[LEFT] > speed);
      speed = g.player_dy[LEFT];
    }
    assertEquals(445.0f, g.player_y[LEFT], 0.0f);
    assertTrue(n_steps > 50);
  }

  /// Tests R3.5: The ball bounces at the players, away from them
  @Test
  public void ball_bounces_at_players()
  {
    for (final int side: new int[] { LEFT, RIGHT })
    {
      final propokevolley g = create_game();
      g.player_x[side] = 380.0f;
      // The center of the player is at (454.5, 525), or higher when jumping
      put_ball(g, 454.0f, 425.0f);
      g.ball_dy = 5.0f;
      g.draw();
      assertTrue(g.ball_dy < 0.0f);
      for (final int direction: new int[] { -1, 1 })
      {
        put_ball(g, 454.5f + (direction * 100.0f), 525.0f);
        g.ball_dx = -direction * 5.0f;
        g.draw();
        assertEquals(direction * 5.0f, g.ball_dx, 0.0f);
      }
      g.player_y[side] = 200.0f;
      put_ball(g, 454.0f, 380.0f);
      g.ball_dy = -20.0f;
      g.draw();
      assertTrue(g.ball_dy > 0.0f);
    }
  }

  /// Tests R3.6: When a cloud eats the ball, the other player gets a point and the ball starts again at the top
  @Test
  public void eaten_ball_starts_again()
  {
    final propokevolley g = create_game();
    put_ball(g, 80.0f, 100.0f);
    g.draw();
    assertEquals(1, g.scores[RIGHT]);
    assertEquals(454.0f, g.get_ball_center_x(), 0.0f);
    assertEquals(0.0f, g.ball_y, 0.0f);
    assertEquals(0.0f, g.ball_dy, 0.0f);
  }

  /// Tests R4.1: The game is 908 x 605 pixels
  @Test
  public void game_has_a_fixed_size() throws Exception
  {
    // This shows the game on the screen
    final propokevolley g = new propokevolley();
    PApplet.runSketch(new String[] { "propokevolley" }, g);
    final long timeout = System.nanoTime() + 60_000_000_000L;
    while (g.frameCount < 5 && System.nanoTime() < timeout) Thread.sleep(1);
    g.noLoop();
    g.getSurface().setVisible(false);
    assertTrue(g.frameCount >= 5);
    assertEquals(WIDTH, g.width);
    assertEquals(HEIGHT, g.height);
  }

  /// Tests R4.2: The players are frogs: the left one has red swimming trunks, the right one has blue swimming trunks
  @Test
  public void players_are_frogs()
  {
    final propokevolley g = create_game();
    g.draw();
    final int green = 0xff5fbe4b;
    for (final int side: new int[] { LEFT, RIGHT })
    {
      final int x = (int)g.player_x[side];
      final int y = (int)g.player_y[side];
      assertEquals(side == LEFT ? RED : BLUE, g.get(x + 74, y + 125));
      assertEquals(green, g.get(x + 74, y + 30));
    }
  }

  /// Tests R4.3: A frog looks different when it jumps
  @Test
  public void jumping_frog_looks_different()
  {
    final propokevolley g = hold('w', 1);
    final int mouth_color = 0xff821e32;
    assertEquals(mouth_color, g.get(74, (int)g.player_y[LEFT] + 56));
    assertFalse(mouth_color == g.get(833, (int)g.player_y[RIGHT] + 56));
  }

  /// Tests R4.4: The clouds have an open mouth and shiver
  @Test
  public void clouds_shiver()
  {
    final propokevolley g = create_game();
    final Set<Integer> pictures = new HashSet<>();
    for (int i = 0; i != 20; ++i)
    {
      put_ball(g, 454.0f, 0.0f);
      g.draw();
      for (final int x: new int[] { 80, 827 }) assertEquals(0xff3c142d, g.get(x, 205));
      final PImage cloud = g.g.get(0, 100, 161, 150);
      cloud.loadPixels();
      pictures.add(Arrays.hashCode(cloud.pixels));
    }
    assertTrue(pictures.size() > 5);
  }

  /// Tests R4.5: The ball is a beach ball in white and orange, that rolls
  @Test
  public void ball_is_a_beach_ball()
  {
    final propokevolley g = create_game();
    put_ball(g, 454.0f, 250.0f);
    g.draw();
    final PImage before = g.g.get(424, 220, 61, 61);
    assertTrue(count_pixels(before, 0xffffffff) > 500);
    assertTrue(count_pixels(before, 0xffff7828) > 500);
    // At the same height, at another place
    put_ball(g, 474.0f, 250.0f);
    g.draw();
    final PImage after = g.g.get(444, 220, 61, 61);
    after.loadPixels();
    before.loadPixels();
    assertFalse(Arrays.equals(before.pixels, after.pixels));
  }

  /// Tests R4.6: The scores are shown at the top, in the color of the swimming trunks of the player
  @Test
  public void scores_are_shown()
  {
    final propokevolley g = create_game();
    put_ball(g, 454.0f, 300.0f);
    g.draw();
    final PImage left = g.g.get(280, 10, 100, 80);
    final PImage right = g.g.get(528, 10, 100, 80);
    assertTrue(count_pixels(left, RED) > 100);
    assertEquals(0, count_pixels(left, BLUE));
    assertTrue(count_pixels(right, BLUE) > 100);
    assertEquals(0, count_pixels(right, RED));
  }

  /// Tests R4.7: All that can be seen is drawn by the game itself
  @Test
  public void game_has_no_images() throws IOException
  {
    assertFalse(read("propokevolley.pde").contains("loadImage"));
    assertFalse(Files.exists(Path.of("data")));
  }

  /// Tests R5.1: The code is at <https://github.com/richelbilderbeek/ProPokeVolley>
  @Test
  public void code_is_on_github() throws IOException
  {
    assert_contains("zensical.toml", "repo_url = \"" + REPO_URL + "\"");
  }

  /// Tests R5.2: Written in Processing 4
  @Test
  public void code_is_processing_4() throws IOException
  {
    assertTrue(PApplet.class.isAssignableFrom(propokevolley.class));
    assert_contains("build.sh", "./processing-4.3/processing-java", "propokevolley.pde");
  }

  /// Tests R5.3: The browser version is the same code, run by Processing.js
  @Test
  public void browser_version_is_the_same_code() throws IOException
  {
    assert_contains("scripts/add_game_to_website.sh", "processing-js@", "cp propokevolley.pde docs/game/");
    assert_contains(".github/workflows/create_zensical_website.yaml", "run: ./scripts/add_game_to_website.sh");
  }

  /// Tests R5.4: The game is free software, with the GPL 3.0 license
  @Test
  public void license_is_gpl3() throws IOException
  {
    assert_contains("LICENSE", "GNU GENERAL PUBLIC LICENSE", "Version 3");
  }

  /// Tests R5.5: ProPokeVolley has a 100% code coverage
  @Test
  public void code_coverage_is_complete() throws IOException
  {
    // This fails if the code coverage is below 100%
    assert_contains("test.sh", "java -cp \"build/tests:${jacoco}\" coverage_report", "propokevolley.pde");
    assert_contains(".github/workflows/check_build.yaml", "./test.sh");
    // There is no other code to measure
    try (var files = Files.list(Path.of(".")))
    {
      assertEquals(1, files.filter(f -> f.toString().endsWith(".pde")).count());
    }
  }

  /// Tests R5.6: The proof of a requirement that is tested by code is a direct link to its test
  @Test
  public void requirements_link_to_their_test() throws IOException
  {
    final TreeMap<String, List<Integer>> tests = find_requirement_tests();
    for (final requirement r: read_requirements())
    {
      if (!r.status().equals("Done") || UNTESTABLE_REQUIREMENTS.contains(r.id())) continue;
      // If this fails, run 'scripts/update_requirements_proof.py'
      final String link = REPO_URL + "/blob/main/" + TEST_FILE + "#L" + tests.get(r.id()).get(0) + ")";
      assertTrue(r.id(), r.proof().contains(link));
    }
  }

  /// Tests R6.1: The game is cross-platform: it runs on Linux and Windows
  @Test
  public void game_runs_on_linux_and_windows() throws IOException
  {
    assert_contains(".github/workflows/build_game.yaml", "build_linux:", "build_windows:");
  }

  /// Tests R6.2: The Windows version can be downloaded and runs without installing Java or Processing
  @Test
  public void windows_version_is_self_contained() throws IOException
  {
    assert_contains("docs/README.md", "propokevolley_windows.zip");
    assert_contains(".github/workflows/build_game.yaml", "keep running without Java or Processing being installed");
  }

  /// Tests R6.3: The game can be played in a web browser
  @Test
  public void game_can_be_played_in_a_browser() throws IOException
  {
    assert_contains("docs/play.md", "src=\"game/propokevolley.html\"");
    assert_contains(".github/workflows/create_zensical_website.yaml", "run: ./scripts/add_game_to_website.sh");
  }

  /// Tests R6.4: The game can be played on itch.io
  @Test
  public void game_is_on_itch() throws IOException
  {
    assert_contains("docs/README.md", "https://richelbilderbeek.itch.io/propokevolley");
  }

  /// Tests R6.5: Every change to the game is uploaded to itch.io automatically
  @Test
  public void game_is_uploaded_to_itch() throws IOException
  {
    assert_contains(".github/workflows/release_itch.yaml", "- propokevolley.pde", "butler push");
  }

  /// Tests R6.6: The game can be downloaded as a Debian package
  @Test
  public void game_is_a_debian_package() throws IOException
  {
    assert_contains("docs/README.md", "https://richelbilderbeek.github.io/ProPokeVolley/propokevolley.deb");
    assert_contains("debian/control", "Package: propokevolley");
    assert_contains(".github/workflows/create_zensical_website.yaml", "name: propokevolley_debian");
  }

  /// Tests R7.1: A CI script checks that the game builds and that its tests pass
  @Test
  public void ci_builds_and_tests() throws IOException
  {
    assert_contains(".github/workflows/check_build.yaml", "run: ./test.sh");
    assert_contains("test.sh", "./build.sh", "org.junit.runner.JUnitCore propokevolley_test");
  }

  /// Tests R7.2: A CI script checks that the code coverage is 100%
  @Test
  public void ci_checks_coverage() throws IOException
  {
    assert_contains(".github/workflows/check_build.yaml", "fail if a test fails or if the code coverage is below 100%");
  }

  /// Tests R7.3: A CI script checks that the desktop versions start and keep running
  @Test
  public void ci_starts_the_desktop_versions() throws IOException
  {
    final String script = read(".github/workflows/build_game.yaml");
    assertEquals(2, find_all(script, "(The game must start and keep running)").size());
  }

  /// Tests R7.4: A CI script checks that the browser version works, by playing it in a browser
  @Test
  public void ci_plays_the_browser_version() throws IOException
  {
    assert_contains(".github/workflows/build_game.yaml", "python scripts/test_play_page.py");
  }

  /// Tests R7.5: A CI script checks the style of all Markdown files
  @Test
  public void ci_checks_markdown() throws IOException
  {
    assert_contains(".github/workflows/check_markdown.yaml", "markdownlint");
  }

  /// Tests R7.6: A CI script checks the spelling of all Markdown files
  @Test
  public void ci_checks_spelling() throws IOException
  {
    assert_contains(".github/workflows/check_spelling.yaml", "pyspelling");
  }

  /// Tests R7.7: A CI script checks for broken links
  @Test
  public void ci_checks_links() throws IOException
  {
    assert_contains(".github/workflows/check_links.yaml", "link-check");
  }

  /// Tests R7.8: A CI script checks that the Debian package installs, runs and uninstalls
  @Test
  public void ci_checks_the_debian_package() throws IOException
  {
    assert_contains(".github/workflows/build_game.yaml", "\"debian:13\"", "\"ubuntu:24.04\"",
      "The package must install", "The installed game must run on a screen", "The package must uninstall");
  }

  /// Tests R7.9: The game's code coverage is displayed as a badge in the root `README.md` file
  @Test
  public void readme_shows_code_coverage_badge() throws IOException
  {
    final String readme = read("README.md");
    assertTrue(readme.contains("codecov.io/gh/richelbilderbeek/"));
    assertTrue(readme.contains("badge.svg"));
  }

  /// Tests R8.1: There is a Zensical website about the game, that is updated by a CI script
  @Test
  public void website_is_updated_by_ci() throws IOException
  {
    assert_contains(".github/workflows/create_zensical_website.yaml", "zensical build", "actions/deploy-pages");
  }

  /// Tests R8.2: The 'Play' page has the game, playable in the browser
  @Test
  public void play_page_has_the_game() throws IOException
  {
    assert_contains("zensical.toml", "\"play.md\"");
    assert_contains("docs/play.md", "<iframe");
  }

  /// Tests R8.3: The 'Devlog' page has the posts of the devlog on itch.io, newest first
  @Test
  public void devlog_is_newest_first() throws IOException
  {
    final List<String> dates = find_all(read("docs/devlog.md"), "^(\\d{4}-\\d{2}-\\d{2})\\. ");
    assertFalse(dates.isEmpty());
    final List<String> sorted = new ArrayList<>(dates);
    sorted.sort(Collections.reverseOrder());
    assertEquals(sorted, dates);
  }

  /// Tests R8.4: The visitors of each page are counted with GoatCounter, without using cookies
  @Test
  public void visitors_are_counted() throws IOException
  {
    assert_contains("zensical.toml", "javascripts/goatcounter.js");
    assert_contains("docs/javascripts/goatcounter.js", "goatcounter.com");
  }

  /// Tests R8.5: The 'Screenshots' page shows screenshots of new features in later releases
  @Test
  public void screenshots_page_shows_new_features() throws IOException
  {
    assert_contains("zensical.toml", "{ \"Screenshots\" = \"screenshots.md\" }");
    final String page = read("docs/screenshots.md");
    assertTrue(find_all(page, "^## (Version \\d+\\.\\d+)$").size() > 1);
    // Each version says what is new and shows it
    final String[] sections = page.split("\n## ");
    for (int i = 1; i != sections.length; ++i)
    {
      assertTrue(sections[i], sections[i].contains("\nNew: "));
      final List<String> pictures = find_all(sections[i], "!\\[[^\\]]+\\]\\(([^)]+)\\)");
      assertFalse(sections[i], pictures.isEmpty());
      for (final String picture: pictures) assertTrue(picture, Files.exists(Path.of("docs", picture)));
    }
  }

  /// Tests R8.6: The website matches the theme of the game and uses in-game sprites
  @Test
  public void website_uses_in_game_sprites() throws IOException
  {
    assert_contains("zensical.toml", "\"stylesheets/propokevolley.css\"");
    assert_contains("docs/stylesheets/propokevolley.css", "url(\"../frog.svg\")");
    // The colors of the sky, the sea, the sand and the swimming trunks
    assert_contains("docs/stylesheets/propokevolley.css", "rgb(135 206 235)", "rgb(30 130 190)", "rgb(240 215 155)", "rgb(220 40 40)", "rgb(40 70 220)");
    assert_contains("propokevolley.pde", "(135, 206, 235)", "(30, 130, 190)", "(240, 215, 155)", "(220, 40, 40)", "(40, 70, 220)");
    // The frog of the left player
    assert_contains("docs/frog.svg", "rgb(95,190,75)", "rgb(220,40,40)");
  }
}
