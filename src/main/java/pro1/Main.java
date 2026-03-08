package pro1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Path inputDir = Paths.get(System.getProperty("user.dir"), "input");
        Path outputDir = Paths.get(System.getProperty("user.dir"), "output");

        try {
            if (!Files.exists(outputDir)) {
                Files.createDirectories(outputDir);
            }

            try (Stream<Path> paths = Files.list(inputDir)) {
                paths.filter(Files::isRegularFile)
                        .filter(p -> p.toString().endsWith(".csv"))
                        .forEach(inputFile -> processFile(inputFile, outputDir));
            }

        } catch (IOException e) {
            System.err.println("Chyba při přístupu ke složkám: " + e.getMessage());
        }
    }

    private static void processFile(Path inputFile, Path outputDir) {
        try {
            Path outputFile = outputDir.resolve(inputFile.getFileName());

            List<String> lines = Files.readAllLines(inputFile);

            List<String> processedLines = lines.stream().map(line -> {
                if (line.trim().isEmpty()) return line;

                String[] parts = line.split("[,;]");
                if (parts.length < 2) return line;

                String name = parts[0].trim();
                String expression = parts[1].trim();

                try {
                    Fraction result = Fraction.parse(expression);
                    String resultStr = result.toString().replace(" ", "");
                    return name + "," + resultStr;
                } catch (Exception e) {
                    return line;
                }

            }).collect(Collectors.toList());

            Files.write(outputFile, processedLines);
            System.out.println("Zpracováno: " + inputFile.getFileName());

        } catch (IOException e) {
            System.err.println("Chyba u souboru " + inputFile.getFileName() + ": " + e.getMessage());
        }
    }
}