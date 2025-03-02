package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Board;
import model.Coordinate;
import model.Game;
import model.GameLauncher;
import model.Player;

public class TestJsonWriter {
    String writerPath = "./data/testing/write/gameLauncherTest.json";
    String readerPath = "./data/testing/read/defaultGamelauncher.json";
    JsonWriter testWriter = new JsonWriter(writerPath);
    String expectedJson;

    @BeforeEach
    void setup() {
        try {
            expectedJson = readFile(readerPath);
        } catch (IOException e) {
            expectedJson = null;
            fail("IOException Thrown");
        }
    }

    @Test
    void testWriteDefaultGameLauncher() {
        GameLauncher gl = new GameLauncher();
        Game g = new Game("a", "b");
        gl.addNewGame(g);

        try {
            testWriter.open();
        } catch (FileNotFoundException e) {
            testWriter = null;
        }
        testWriter.write(gl);
        testWriter.close();

        try {
            String expected = readFile(readerPath);
            //System.out.println(expected);
            String actual = readFile(writerPath);
            System.out.println();
            //System.out.println(actual);
            System.out.println();
            ArrayList<String> diffs = diffBetweenStrings(expected, actual);
            for (String s : diffs) {
                System.out.println(s);
            }
            System.out.println();
            System.out.println();
            assertTrue(expected.equals(actual));
        } catch (IOException e) {
            fail("IOException Thrown!");
        }
        
    }

    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    private ArrayList<String> diffBetweenStrings(String s1, String s2) {
        ArrayList<String> diffs = new ArrayList<String>();
        for (int i = 0; i < s1.length() && i < s2.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                diffs.add("" + s1.charAt(i) + s2.charAt(i));
            }
        }
        return diffs;
    }
}
