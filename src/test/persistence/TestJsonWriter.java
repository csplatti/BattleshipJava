package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Game;
import model.GameLauncher;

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
            testWriter.write(gl);
            testWriter.close();
        } catch (FileNotFoundException e) {
            testWriter = null;
        }

        try {
            String expected = readFile(readerPath);
            String actual = readFile(writerPath);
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
}
