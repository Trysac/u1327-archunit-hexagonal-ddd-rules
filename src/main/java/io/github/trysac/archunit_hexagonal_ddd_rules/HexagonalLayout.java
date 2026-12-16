package io.github.trysac.archunit_hexagonal_ddd_rules;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Names of the four packages that form the hexagonal layering of a project.
 *
 * <p>Every name is a single Java package segment, for example {@code domain}.
 *
 * <p>Instances are immutable and compare by their four names.
 */
public final class HexagonalLayout {

  /** Maximum length, in characters, of one layer name. */
  public static final int MAX_LAYER_NAME_LENGTH = 64;

  /** The layout the rules use when no other layout is given. */
  public static final HexagonalLayout DEFAULT =
      new HexagonalLayout("domain", "application", "adapters", "bootstrap");

  private final String domain;
  private final String application;
  private final String adapters;
  private final String bootstrap;

  private HexagonalLayout(String domain, String application, String adapters, String bootstrap) {
    this.domain = requireLayerName("domain", domain);
    this.application = requireLayerName("application", application);
    this.adapters = requireLayerName("adapters", adapters);
    this.bootstrap = requireLayerName("bootstrap", bootstrap);
    requireDistinct(this.domain, this.application, this.adapters, this.bootstrap);
  }

  /**
   * Returns a layout with the given layer names.
   *
   * <p>Each name must be a Java identifier of at most {@value #MAX_LAYER_NAME_LENGTH} characters.
   *
   * @param domain the package segment of the domain layer
   * @param application the package segment of the application layer
   * @param adapters the package segment of the adapters layer
   * @param bootstrap the package segment of the bootstrap layer
   * @return the layout
   * @throws HexagonalRulesException when a name is not a usable package segment
   */
  public static HexagonalLayout of(
      String domain, String application, String adapters, String bootstrap) {
    return new HexagonalLayout(domain, application, adapters, bootstrap);
  }

  /**
   * Returns the domain layer name.
   *
   * @return the domain layer name
   */
  public String domain() {
    return domain;
  }

  /**
   * Returns the application layer name.
   *
   * @return the application layer name
   */
  public String application() {
    return application;
  }

  /**
   * Returns the adapters layer name.
   *
   * @return the adapters layer name
   */
  public String adapters() {
    return adapters;
  }

  /**
   * Returns the bootstrap layer name.
   *
   * @return the bootstrap layer name
   */
  public String bootstrap() {
    return bootstrap;
  }

  /**
   * Returns the package identifier that matches the domain layer.
   *
   * @return the identifier, for example {@code ..domain..}
   */
  public String domainPackage() {
    return ".." + domain + "..";
  }

  /**
   * Returns the package identifier that matches the application layer.
   *
   * @return the identifier, for example {@code ..application..}
   */
  public String applicationPackage() {
    return ".." + application + "..";
  }

  /**
   * Returns the package identifier that matches the adapters layer.
   *
   * @return the identifier, for example {@code ..adapters..}
   */
  public String adaptersPackage() {
    return ".." + adapters + "..";
  }

  /**
   * Returns the package identifier that matches the bootstrap layer.
   *
   * @return the identifier, for example {@code ..bootstrap..}
   */
  public String bootstrapPackage() {
    return ".." + bootstrap + "..";
  }

  /** {@inheritDoc} */
  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof HexagonalLayout that)) {
      return false;
    }
    return domain.equals(that.domain)
        && application.equals(that.application)
        && adapters.equals(that.adapters)
        && bootstrap.equals(that.bootstrap);
  }

  /** {@inheritDoc} */
  @Override
  public int hashCode() {
    return Objects.hash(domain, application, adapters, bootstrap);
  }

  private static String requireLayerName(String role, String name) {
    if (name == null) {
      throw HexagonalRulesException.invalidLayout("layout " + role + " name must not be null");
    }
    if (name.isBlank()) {
      throw HexagonalRulesException.invalidLayout("layout " + role + " name must not be blank");
    }
    if (name.length() > MAX_LAYER_NAME_LENGTH) {
      throw HexagonalRulesException.invalidLayout("layout " + role + " name is too long");
    }
    if (!isJavaIdentifier(name)) {
      throw HexagonalRulesException.invalidLayout("layout " + role + " name is not an identifier");
    }
    return name;
  }

  private static boolean isJavaIdentifier(String name) {
    if (!Character.isJavaIdentifierStart(name.charAt(0))) {
      return false;
    }
    for (int index = 1; index < name.length(); index++) {
      if (!Character.isJavaIdentifierPart(name.charAt(index))) {
        return false;
      }
    }
    return true;
  }

  private static void requireDistinct(String... names) {
    Set<String> seen = new HashSet<>();
    for (String name : names) {
      if (!seen.add(name)) {
        throw HexagonalRulesException.invalidLayout("layer names must be distinct: " + name);
      }
    }
  }
}
