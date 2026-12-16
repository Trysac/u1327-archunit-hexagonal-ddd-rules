package io.github.trysac.archunit_hexagonal_ddd_rules;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

/**
 * Checks the repository-level acceptance criteria: the sample projects live under {@code src/test}
 * and the README documents the release build.
 */
class RepositoryAcceptanceTest {

  private static final String SAMPLES =
      "src/test/java/io/github/trysac/archunit_hexagonal_ddd_rules/samples";

  @Test
  void theSampleProjectsLiveUnderSrcTest() {
    assertTrue(
        Files.exists(Path.of(SAMPLES, "compliant/domain/order/OrderAggregate.java")),
        "the compliant sample must live under src/test");
    assertTrue(
        Files.exists(
            Path.of(SAMPLES, "violating/framework/spring/domain/SpringOrderRepository.java")),
        "the violating sample must live under src/test");
  }

  @Test
  void theHowToVerifySectionDocumentsTheReleaseBuild() throws IOException {
    String readme = Files.readString(readme());
    assertTrue(
        readme.contains("mvn -Prelease verify"),
        "the How to verify section must document the release build");
  }

  private static Path readme() {
    Path directory = Path.of(System.getProperty("user.dir")).toAbsolutePath();
    Path candidate = directory.resolve("README.md");
    while (!Files.exists(candidate) && directory.getParent() != null) {
      directory = directory.getParent();
      candidate = directory.resolve("README.md");
    }
    return candidate;
  }
}
