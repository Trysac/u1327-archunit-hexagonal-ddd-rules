package io.github.trysac.archunit_hexagonal_ddd_rules;

/**
 * The error every rule configuration problem raises.
 *
 * <p>Each instance carries a stable machine-readable {@link #code() code}.
 */
public final class HexagonalRulesException extends IllegalArgumentException {

  /** Code of an invalid layout. */
  public static final String INVALID_LAYOUT = "hexagonal-layout-invalid";

  /** Code of an invalid rule configuration. */
  public static final String INVALID_RULE = "hexagonal-rule-invalid";

  private static final long serialVersionUID = 1L;

  private final String code;

  private HexagonalRulesException(String code, String message) {
    super(message);
    this.code = code;
  }

  static HexagonalRulesException invalidLayout(String message) {
    return new HexagonalRulesException(INVALID_LAYOUT, message);
  }

  static HexagonalRulesException invalidRule(String message) {
    return new HexagonalRulesException(INVALID_RULE, message);
  }

  /**
   * Returns the stable machine-readable code of this error.
   *
   * @return the code of this error
   */
  public String code() {
    return code;
  }
}
