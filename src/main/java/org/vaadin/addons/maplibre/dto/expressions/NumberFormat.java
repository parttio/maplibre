package org.vaadin.addons.maplibre.dto.expressions;


import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Formats a number as a localized string:
 * {@code ["number-format", input, {"locale": "fi", "min-fraction-digits": 1, "max-fraction-digits": 1}]}.
 * The options are set with the fluent methods:
 * <pre>{@code
 * new NumberFormat(new Get("direction")).locale("fi").fractionDigits(1)
 * }</pre>
 */
public class NumberFormat extends FunctionExpression {

    private final Map<String, Object> options = new LinkedHashMap<>();

    public NumberFormat(Object input) {
        super("number-format", input);
        addArgument(options);
    }

    /**
     * @param locale BCP 47 language tag, e.g. "fi"
     * @return this
     */
    public NumberFormat locale(String locale) {
        options.put("locale", locale);
        return this;
    }

    /**
     * @param currency ISO 4217 currency code, e.g. "EUR"
     * @return this
     */
    public NumberFormat currency(String currency) {
        options.put("currency", currency);
        return this;
    }

    public NumberFormat minFractionDigits(int digits) {
        options.put("min-fraction-digits", digits);
        return this;
    }

    public NumberFormat maxFractionDigits(int digits) {
        options.put("max-fraction-digits", digits);
        return this;
    }

    /**
     * Sets both the minimum and the maximum number of fraction digits.
     *
     * @param digits the exact number of fraction digits
     * @return this
     */
    public NumberFormat fractionDigits(int digits) {
        return minFractionDigits(digits).maxFractionDigits(digits);
    }
}
