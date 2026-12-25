package theboys.sorrentomarina;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * The pages name the version of each webjar in the address: an update of the dependency alone
 * would leave them without styles and scripts.
 */
public class WebjarReferencesTest {

  private static final Pattern REFERENCE = Pattern.compile("/webjars/[^\"'*]+");

  static List<String> references() throws IOException {
    try (Stream<Path> files = Files.walk(Path.of("src", "main", "webapp", "WEB-INF"))) {
      return files.filter(file -> file.toString().matches(".*\\.(jsp|tag)"))
          .flatMap(file -> REFERENCE.matcher(read(file)).results().map(MatchResult::group))
          .distinct()
          .toList();
    }
  }

  @ParameterizedTest
  @MethodSource("references")
  public void referencedFileExistsInTheDependency(String reference) {
    assertNotNull(getClass().getResource("/META-INF/resources" + reference), reference);
  }

  /** Some pages are not UTF-8; the addresses are ASCII, so ISO-8859-1 reads all of them. */
  private static String read(Path file) {
    try {
      return Files.readString(file, StandardCharsets.ISO_8859_1);
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }
}
