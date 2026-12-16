package io.github.trysac.archunit_hexagonal_ddd_rules;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Tests of {@link HexagonalLayout}. */
class HexagonalLayoutTest {

  @Test
  void exposesTheLayerNames() {
    HexagonalLayout layout = HexagonalLayout.of("core", "usecases", "infra", "wiring");
    assertEquals("core", layout.domain());
    assertEquals("usecases", layout.application());
    assertEquals("infra", layout.adapters());
    assertEquals("wiring", layout.bootstrap());
  }

  @Test
  void buildsPackageIdentifiers() {
    HexagonalLayout layout = HexagonalLayout.of("core", "usecases", "infra", "wiring");
    assertEquals("..core..", layout.domainPackage());
    assertEquals("..usecases..", layout.applicationPackage());
    assertEquals("..infra..", layout.adaptersPackage());
    assertEquals("..wiring..", layout.bootstrapPackage());
  }

  @Test
  void defaultsToTheFourHexagonalLayers() {
    assertEquals(
        HexagonalLayout.of("domain", "application", "adapters", "bootstrap"),
        HexagonalLayout.DEFAULT);
  }

  @Test
  void comparesByLayerNames() {
    HexagonalLayout layout = HexagonalLayout.of("domain", "application", "adapters", "bootstrap");
    assertEquals(HexagonalLayout.DEFAULT, layout);
    assertEquals(HexagonalLayout.DEFAULT.hashCode(), layout.hashCode());
    assertNotEquals(HexagonalLayout.DEFAULT, HexagonalLayout.of("core", "app", "ad", "boot"));
    assertNotEquals(HexagonalLayout.DEFAULT, "domain");
  }

  @Test
  void rejectsANullLayerName() {
    Executable call = () -> HexagonalLayout.of(null, "application", "adapters", "bootstrap");
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals(HexagonalRulesException.INVALID_LAYOUT, error.code());
    assertEquals("layout domain name must not be null", error.getMessage());
  }

  @Test
  void rejectsABlankLayerName() {
    Executable call = () -> HexagonalLayout.of("domain", " ", "adapters", "bootstrap");
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals("layout application name must not be blank", error.getMessage());
  }

  @Test
  void rejectsALayerNameThatIsTooLong() {
    String tooLong = "a".repeat(HexagonalLayout.MAX_LAYER_NAME_LENGTH + 1);
    Executable call = () -> HexagonalLayout.of(tooLong, "application", "adapters", "bootstrap");
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals("layout domain name is too long", error.getMessage());
  }

  @ParameterizedTest
  @ValueSource(strings = {"1domain", "do-main", "domain.layer"})
  void rejectsLayerNamesThatAreNotIdentifiers(String name) {
    Executable call = () -> HexagonalLayout.of(name, "application", "adapters", "bootstrap");
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals(HexagonalRulesException.INVALID_LAYOUT, error.code());
    assertEquals("layout domain name is not an identifier", error.getMessage());
  }

  @Test
  void rejectsRepeatedLayerNames() {
    Executable call = () -> HexagonalLayout.of("domain", "domain", "adapters", "bootstrap");
    HexagonalRulesException error = assertThrows(HexagonalRulesException.class, call);
    assertEquals("layer names must be distinct: domain", error.getMessage());
  }
}
