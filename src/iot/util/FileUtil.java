package iot.util;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class FileUtil {

    public static boolean exists(String path) {
        return Files.exists(Paths.get(path));
    }

    public static String getWorkingDirectory() {
        return System.getProperty("user.dir");
    }

    public static String readAll(String path) throws IOException {
        return Files.readString(Paths.get(path));
    }

    public static List<String> readLines(String path) throws IOException {
        return Files.readAllLines(Paths.get(path));
    }

    public static void write(String path, String content) throws IOException {
        Files.writeString(Paths.get(path), content);
    }
}
