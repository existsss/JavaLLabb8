package labs.lab08;

import labs.common.Media;
import java.nio.file.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Path input = Path.of(args.length == 0 ? "data/downloads.txt" : args[0]);
            List<String> lines = Files.readAllLines(input);
            if (lines.size() != 2) throw new IllegalArgumentException("Нужно ровно две строки");
            String[] a = lines.get(0).trim().split("\\s+", 2);
            String[] b = lines.get(1).trim().split("\\s+", 2);
            if (a.length != 2 || b.length != 2)
                throw new IllegalArgumentException("Ожидается ссылка и путь через пробел");
            if (Path.of(a[1]).toAbsolutePath().normalize().equals(Path.of(b[1]).toAbsolutePath().normalize()))
                throw new IllegalArgumentException("Укажите разные пути");
            Thread picture = new Thread(() -> {
                try {
                    Media.download(lines.get(0), false);
                } catch (Exception e) {
                    System.err.println("Ошибка картинки: " + e.getMessage());
                }
            });
            Thread music = new Thread(() -> {
                try {
                    Path mp3 = Media.download(lines.get(1), true);
                    Media.play(mp3);
                } catch (Exception e) {
                    System.err.println("Ошибка музыки: " + e.getMessage());
                }
            });
            picture.start();
            music.start();
            picture.join();
            music.join();
        } catch (Exception e) {
            System.err.println("Ошибка входных данных: " + e.getMessage());
        }
    }
}
