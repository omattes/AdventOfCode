package dev.ossenbeck;


import picocli.CommandLine;
import picocli.CommandLine.Parameters;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.stream.IntStream;

import static picocli.CommandLine.Command;
import static picocli.CommandLine.Option;


@Command(name = "aocrun",
        mixinStandardHelpOptions = true,
        version = "aocrun 1.0.0",
        description = "Runs Advent of Code puzzles for specified days.")
public class AocCli implements Callable<Integer> {
    @Parameters(paramLabel = "DAY", description = "Days to run (default: all)")
    private List<Integer> days = IntStream.rangeClosed(1, 12).boxed().toList();

    @Option(
            names = {"-e", "--error"},
            description = "Prints exceptions."
    )
    private boolean showError;
    private final PuzzleRunner puzzleRunner = new PuzzleRunner();

    @Override
    public Integer call() {
        for (var day : days) {
            try {
                puzzleRunner.run(day);
            } catch (Exception e) {
                if (showError) {
                    System.out.println("There was an error loading the puzzle for day " + day);
                    e.printStackTrace();
                }
            }
        }
        return 0;
    }

    static void main(String... args) {
        var exitCode = new CommandLine(new AocCli()).execute(args);
        System.exit(exitCode);
    }
}