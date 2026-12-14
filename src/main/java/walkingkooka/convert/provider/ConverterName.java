/*
 * Copyright 2024 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.convert.provider;

import walkingkooka.Cast;
import walkingkooka.collect.map.Maps;
import walkingkooka.convert.Converter;
import walkingkooka.convert.Converters;
import walkingkooka.naming.Name;
import walkingkooka.plugin.PluginName;
import walkingkooka.plugin.PluginNameLike;
import walkingkooka.text.cursor.parser.Parser;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.marshall.JsonNodeContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * The {@link Name} of a {@link Converter}. Note comparator names are case-sensitive.
 */
final public class ConverterName implements PluginNameLike<ConverterName> {

    public static boolean isChar(final int pos,
                                 final char c) {
        return PluginName.isChar(pos, c);
    }

    /**
     * The minimum valid length
     */
    public final static int MIN_LENGTH = 1;

    /**
     * The maximum valid length
     */
    public final static int MAX_LENGTH = PluginName.MAX_LENGTH;

    // constants........................................................................................................

    private static ConverterName registerConstantName(final String name) {
        return registerConstantName(
            name,
            (Function<List<?>, Converter<?>>) null
        );
    }

    static ConverterName registerConstantName(final String name,
                                              final Supplier<Converter<?>> converter) {
        return registerConstantName(
            name,
            (p) -> {
                if (false == p.isEmpty()) {
                    throw new IllegalArgumentException("Expected no parameters got " + p.size() + "=" + p);
                }

                return converter.get();
            }
        );
    }

    private static ConverterName registerConstantName(final String name,
                                                      final Function<List<?>, Converter<?>> factory) {
        final ConverterName converterName = new ConverterName(name);
        NAME_TO_FACTORY.put(
            converterName,
            factory
        );
        return converterName;
    }

    /**
     * Holds all constants in a {@link Set}.
     */
    final static Map<ConverterName, Function<List<?>, Converter<?>>> NAME_TO_FACTORY = Maps.sorted();

    private final static String BINARY_TO_STRING_STRING = "binary-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#binaryToString()}
     */
    public final static ConverterName BINARY_TO_STRING = registerConstantName(
        BINARY_TO_STRING_STRING,
        Converters::binaryToString
    );

    private final static String BOOLEAN_TO_NUMBER_STRING = "boolean-to-number";

    /**
     * The name of the {@link Converter} returned by {@link Converters#booleanToNumber()}
     */
    public final static ConverterName BOOLEAN_TO_NUMBER = registerConstantName(
        BOOLEAN_TO_NUMBER_STRING,
        Converters::booleanToNumber
    );

    private final static String CHAIN_STRING = "chain";

    /**
     * The name of the {@link Converter} returned by {@link Converters#chain(Converter, Class, Converter)}.
     */
    public final static ConverterName CHAIN = registerConstantName(
        CHAIN_STRING
    );

    private final static String CHARACTER_OR_CHAR_SEQUENCE_OR_HAS_TEXT_OR_STRING_TO_CHAR_SEQUENCE_OR_STRING_STRING = "character-or-char-sequence-or-has-text-or-string-to-character-or-char-sequence-or-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#characterOrCharSequenceOrHasTextOrStringToCharacterOrCharSequenceOrString()}
     */
    public final static ConverterName CHARACTER_OR_CHAR_SEQUENCE_OR_HAS_TEXT_OR_STRING_TO_CHAR_SEQUENCE_OR_STRING = registerConstantName(
        CHARACTER_OR_CHAR_SEQUENCE_OR_HAS_TEXT_OR_STRING_TO_CHAR_SEQUENCE_OR_STRING_STRING,
        Converters::characterOrCharSequenceOrHasTextOrStringToCharacterOrCharSequenceOrString
    );

    private final static String CHARACTER_OR_STRING_TO_STRING_STRING = "character-or-string-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#characterOrStringToString}
     */
    public final static ConverterName CHARACTER_OR_STRING_TO_STRING = registerConstantName(
        CHARACTER_OR_STRING_TO_STRING_STRING,
        Converters::characterOrStringToString
    );

    private final static String COLLECTION_STRING = "collection";

    /**
     * The name of the {@link Converter} returned by {@link Converters#collection(List)}
     */
    public final static ConverterName COLLECTION = registerConstantName(
        COLLECTION_STRING,
        (p) -> {
            for (final Object parameter : p) {
                if (false == parameter instanceof Converter) {
                    throw new IllegalArgumentException("Expected only Converter(s) got " + parameter);
                }
            }
            return Converters.collection(
                Cast.to(p)
            );
        }
    );

    private final static String COLLECTION_TO_STRING = "collection-to";

    /**
     * The name of the {@link Converter} returned by {@link Converters#collectionTo()}
     */
    public final static ConverterName COLLECTION_TO = registerConstantName(
        COLLECTION_TO_STRING,
        Converters::collectionTo
    );

    private final static String COLLECTION_TO_LIST_STRING = "collection-to-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#collectionToList()}
     */
    public final static ConverterName COLLECTION_TO_LIST = registerConstantName(
        COLLECTION_TO_LIST_STRING,
        Converters::collectionToList
    );

    private final static String CURRENCY_CODE_TO_CURRENCY_STRING = "currency-code-to-currency";

    /**
     * The name of the {@link Converter} returned by {@link Converters#currencyCodeToCurrency()}
     */
    public final static ConverterName CURRENCY_CODE_TO_CURRENCY = registerConstantName(
        CURRENCY_CODE_TO_CURRENCY_STRING,
        Converters::currencyCodeToCurrency
    );

    private final static String CURRENCY_VALUE_TO_STRING = "currency-value-to";

    /**
     * The name of the {@link Converter} returned by {@link Converters#currencyValueTo()}
     */
    public final static ConverterName CURRENCY_VALUE_TO = registerConstantName(
        CURRENCY_VALUE_TO_STRING,
        Converters::currencyValueTo
    );

    private final static String CURRENCY_VALUE_TO_NUMBER_STRING = "currency-value-to-number";

    /**
     * The name of the {@link Converter} returned by {@link Converters#currencyValueToNumber()}
     */
    public final static ConverterName CURRENCY_VALUE_TO_NUMBER = registerConstantName(
        CURRENCY_VALUE_TO_NUMBER_STRING,
        Converters::currencyValueToNumber
    );
    
    private final static String CUSTOM_TO_STRING_STRING = "custom-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#customToString(Converter, String)}
     */
    public final static ConverterName CUSTOM_TO_STRING = registerConstantName(
        CUSTOM_TO_STRING_STRING
    );

    private final static String LOCAL_DATE_TIME_TO_LOCAL_DATE_STRING = "local-date-time-to-local-date";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localDateTimeToLocalDate()}
     */
    public final static ConverterName LOCAL_DATE_TIME_TO_LOCAL_DATE = registerConstantName(
        LOCAL_DATE_TIME_TO_LOCAL_DATE_STRING,
        Converters::localDateTimeToLocalDate
    );

    private final static String LOCAL_DATE_TIME_TO_LOCAL_TIME_STRING = "local-date-time-to-local-time";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localDateTimeToLocalTime()}
     */
    public final static ConverterName LOCAL_DATE_TIME_TO_LOCAL_TIME = registerConstantName(
        LOCAL_DATE_TIME_TO_LOCAL_TIME_STRING,
        Converters::localDateTimeToLocalTime
    );

    private final static String LOCAL_DATE_TIME_TO_NUMBER_STRING = "local-date-time-to-number";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localDateTimeToNumber()}.
     */
    public final static ConverterName LOCAL_DATE_TIME_TO_NUMBER = registerConstantName(
        LOCAL_DATE_TIME_TO_NUMBER_STRING,
        Converters::localDateTimeToNumber
    );

    private final static String LOCAL_DATE_TIME_TO_STRING_STRING = "local-date-time-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localDateTimeToString(Function)}
     */
    public final static ConverterName LOCAL_DATE_TIME_TO_STRING = registerConstantName(
        LOCAL_DATE_TIME_TO_STRING_STRING
    );

    private final static String LOCAL_DATE_TO_LOCAL_DATE_TIME_STRING = "local-date-to-local-date-time";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localDateToLocalDateTime()}
     */
    public final static ConverterName LOCAL_DATE_TO_LOCAL_DATE_TIME = registerConstantName(
        LOCAL_DATE_TO_LOCAL_DATE_TIME_STRING,
        Converters::localDateToLocalDateTime
    );

    private final static String LOCAL_DATE_TO_NUMBER_STRING = "local-date-to-number";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localDateToNumber()}
     */
    public final static ConverterName LOCAL_DATE_TO_NUMBER = registerConstantName(
        LOCAL_DATE_TO_NUMBER_STRING,
        Converters::localDateToNumber
    );

    private final static String LOCAL_DATE_TO_STRING_STRING = "local-date-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localDateToString(Function)} ()}
     */
    public final static ConverterName LOCAL_DATE_TO_STRING = registerConstantName(
        LOCAL_DATE_TO_STRING_STRING
    );

    private final static String LOCAL_TIME_TO_LOCAL_DATE_TIME_STRING = "local-time-to-local-date-time";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localTimeToLocalDateTime()}
     */
    public final static ConverterName LOCAL_TIME_TO_LOCAL_DATE_TIME = registerConstantName(
        LOCAL_TIME_TO_LOCAL_DATE_TIME_STRING,
        Converters::localTimeToLocalDateTime
    );

    private final static String LOCAL_TIME_TO_NUMBER_STRING = "local-time-to-number";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localTimeToNumber}
     */
    public final static ConverterName LOCAL_TIME_TO_NUMBER = registerConstantName(
        LOCAL_TIME_TO_NUMBER_STRING,
        Converters::localTimeToNumber
    );

    private final static String LOCAL_TIME_TO_STRING_STRING = "local-time-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localTimeToString(Function)} ()}
     */
    public final static ConverterName LOCAL_TIME_TO_STRING = registerConstantName(
        LOCAL_TIME_TO_STRING_STRING
    );

    private final static String LOCALE_TO_DATE_TIME_SYMBOLS_STRING = "locale-to-date-time-symbols";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localeToDateTimeSymbols()}
     */
    public final static ConverterName LOCALE_TO_DATE_TIME_SYMBOLS = registerConstantName(
        LOCALE_TO_DATE_TIME_SYMBOLS_STRING,
        Converters::localeToDateTimeSymbols
    );

    private final static String LOCALE_TO_DECIMAL_NUMBER_SYMBOLS_STRING = "locale-to-decimal-number-symbols";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localeToDateTimeSymbols()}
     */
    public final static ConverterName LOCALE_TO_DECIMAL_NUMBER_SYMBOLS = registerConstantName(
        LOCALE_TO_DECIMAL_NUMBER_SYMBOLS_STRING,
        Converters::localeToDecimalNumberSymbols
    );
    
    private final static String LOCALE_TO_STRING_STRING = "locale-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#localeToString()}
     */
    public final static ConverterName LOCALE_TO_STRING = registerConstantName(
        LOCALE_TO_STRING_STRING,
        Converters::localeToString
    );

    private final static String MAPPER_STRING = "mapper";

    /**
     * The name of the {@link Converter} returned by {@link Converters#mapper(Predicate, Predicate, Function)}
     */
    public final static ConverterName MAPPER = registerConstantName(
        MAPPER_STRING
    );

    private final static String NEVER_STRING = "never";

    /**
     * The name of the {@link Converter} returned by {@link Converters#never()}
     */
    public final static ConverterName NEVER = registerConstantName(
        NEVER_STRING,
        Converters::never
    );

    private final static String NUMBER_TO_BOOLEAN_STRING = "number-to-boolean";

    /**
     * The name of the {@link Converter} returned by {@link Converters#numberToBoolean()}
     */
    public final static ConverterName NUMBER_TO_BOOLEAN = registerConstantName(
        NUMBER_TO_BOOLEAN_STRING,
        Converters::numberToBoolean
    );

    private final static String NUMBER_TO_CURRENCY_VALUE_STRING = "number-to-currency-value";

    /**
     * The name of the {@link Converter} returned by {@link Converters#numberToCurrencyValue()}
     */
    public final static ConverterName NUMBER_TO_CURRENCY_VALUE = registerConstantName(
        NUMBER_TO_CURRENCY_VALUE_STRING,
        Converters::numberToCurrencyValue
    );

    private final static String NUMBER_TO_LOCAL_DATE_STRING = "number-to-local-date";

    /**
     * The name of the {@link Converter} returned by {@link Converters#numberToLocalDate()}
     */
    public final static ConverterName NUMBER_TO_LOCAL_DATE = registerConstantName(
        NUMBER_TO_LOCAL_DATE_STRING,
        Converters::numberToLocalDate
    );

    private final static String NUMBER_TO_LOCAL_DATE_TIME_STRING = "number-to-local-date-time";

    /**
     * The name of the {@link Converter} returned by {@link Converters#numberToLocalDateTime()}
     */
    public final static ConverterName NUMBER_TO_LOCAL_DATE_TIME = registerConstantName(
        NUMBER_TO_LOCAL_DATE_TIME_STRING,
        Converters::numberToLocalDateTime
    );

    private final static String NUMBER_TO_LOCAL_TIME_STRING = "number-to-local-time";

    /**
     * The name of the {@link Converter} returned by {@link Converters#numberToLocalTime()}
     */
    public final static ConverterName NUMBER_TO_LOCAL_TIME = registerConstantName(
        NUMBER_TO_LOCAL_TIME_STRING,
        Converters::numberToLocalTime
    );

    private final static String NUMBER_TO_NUMBER_STRING = "number-to-number";

    /**
     * The name of the {@link Converter} returned by {@link Converters#numberToNumber()}
     */
    public final static ConverterName NUMBER_TO_NUMBER = registerConstantName(
        NUMBER_TO_NUMBER_STRING,
        Converters::numberToNumber
    );

    private final static String NUMBER_TO_STRING_STRING = "number-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#numberToString(Function)}.
     */
    public final static ConverterName NUMBER_TO_STRING = registerConstantName(
        NUMBER_TO_STRING_STRING
    );

    private final static String OBJECT_STRING = "object";

    /**
     * The name of the {@link Converter} returned by {@link Converters#object()}.
     */
    public final static ConverterName OBJECT = registerConstantName(
        OBJECT_STRING,
        Converters::object
    );

    private final static String OBJECT_TO_STRING_STRING = "object-to-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#objectToString()}.
     */
    public final static ConverterName OBJECT_TO_STRING = registerConstantName(
        OBJECT_TO_STRING_STRING,
        Converters::objectToString
    );

    private final static String OPTIONAL_TO_STRING = "optional-to";

    /**
     * The name of the {@link Converter} returned by {@link Converters#optionalTo()}.
     */
    public final static ConverterName OPTIONAL_TO = registerConstantName(
        OPTIONAL_TO_STRING,
        Converters::optionalTo
    );
    
    private final static String PARSER_STRING = "parser";

    /**
     * The name of the {@link Converter} returned by {@link Converters#parser(Class, Parser, Function, BiFunction)}.
     */
    public final static ConverterName PARSER = registerConstantName(
        PARSER_STRING
    );

    private final static String PROPERTIES_TO_DATE_TIME_SYMBOLS_STRING = "properties-to-date-time-symbols";

    /**
     * The name of the {@link Converter} returned by {@link Converters#propertiesToDateTimeSymbols()} .
     */
    public final static ConverterName PROPERTIES_TO_DATE_TIME_SYMBOLS = registerConstantName(
        PROPERTIES_TO_DATE_TIME_SYMBOLS_STRING,
        Converters::propertiesToDateTimeSymbols
    );

    private final static String PROPERTIES_TO_DECIMAL_NUMBER_SYMBOLS_STRING = "properties-to-decimal-number-symbols";

    /**
     * The name of the {@link Converter} returned by {@link Converters#propertiesToDateTimeSymbols()} .
     */
    public final static ConverterName PROPERTIES_TO_DECIMAL_NUMBER_SYMBOLS = registerConstantName(
        PROPERTIES_TO_DECIMAL_NUMBER_SYMBOLS_STRING,
        Converters::propertiesToDecimalNumberSymbols
    );

    private final static String SIMPLE_STRING = "simple";

    /**
     * The name of the {@link Converter} returned by {@link Converters#simple()}.
     */
    public final static ConverterName SIMPLE = registerConstantName(
        SIMPLE_STRING,
        Converters::simple
    );

    private final static String STRING_TO_CHARACTER_OR_STRING_STRING = "string-to-character-or-string";

    /**
     * The name of the {@link Converter} returned by {@link Converters#stringToCharacterOrString()}
     */
    public final static ConverterName STRING_TO_CHARACTER_OR_STRING = registerConstantName(
        STRING_TO_CHARACTER_OR_STRING_STRING,
        Converters::stringToCharacterOrString
    );

    private final static String TEXT_TO_BINARY_STRING = "text-to-binary";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToBinary()}
     */
    public final static ConverterName TEXT_TO_BINARY = registerConstantName(
        TEXT_TO_BINARY_STRING,
        Converters::textToBinary
    );
    
    private final static String TEXT_TO_BOOLEAN_LIST_STRING = "text-to-boolean-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToBooleanList()} 
     */
    public final static ConverterName TEXT_TO_BOOLEAN_LIST = registerConstantName(
        TEXT_TO_BOOLEAN_LIST_STRING,
        Converters::textToBooleanList
    );

    private final static String TEXT_TO_CHARSET_STRING = "text-to-charset";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToCharset()}
     */
    public final static ConverterName TEXT_TO_CHARSET = registerConstantName(
        TEXT_TO_CHARSET_STRING,
        Converters::textToCharset
    );
    
    private final static String TEXT_TO_CURRENCY_CODE_STRING = "text-to-currency-code";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToCurrencyCode()}
     */
    public final static ConverterName TEXT_TO_CURRENCY_CODE = registerConstantName(
        TEXT_TO_CURRENCY_CODE_STRING,
        Converters::textToCurrencyCode
    );

    private final static String TEXT_TO_CURRENCY_CODE_SET_STRING = "text-to-currency-code-set";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToCurrencyCodeSet()}
     */
    public final static ConverterName TEXT_TO_CURRENCY_CODE_SET = registerConstantName(
        TEXT_TO_CURRENCY_CODE_SET_STRING,
        Converters::textToCurrencyCodeSet
    );

    private final static String TEXT_TO_CSV_STRING_LIST_STRING = "text-to-csv-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToCsvStringList()}
     */
    public final static ConverterName TEXT_TO_CSV_STRING_LIST = registerConstantName(
        TEXT_TO_CSV_STRING_LIST_STRING,
        Converters::textToCsvStringList
    );

    private final static String TEXT_TO_CURRENCY_STRING = "text-to-currency";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToCurrency()}
     */
    public final static ConverterName TEXT_TO_CURRENCY = registerConstantName(
        TEXT_TO_CURRENCY_STRING,
        Converters::textToCurrency
    );

    private final static String TEXT_TO_CURRENCY_VALUE_STRING = "text-to-currency-value";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToCurrencyValue()}
     */
    public final static ConverterName TEXT_TO_CURRENCY_VALUE = registerConstantName(
        TEXT_TO_CURRENCY_VALUE_STRING,
        Converters::textToCurrencyValue
    );

    private final static String TEXT_TO_INDENTATION_STRING = "text-to-indentation";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToIndentation()}
     */
    public final static ConverterName TEXT_TO_INDENTATION = registerConstantName(
        TEXT_TO_INDENTATION_STRING,
        Converters::textToIndentation
    );
    
    private final static String TEXT_TO_LINE_ENDING_STRING = "text-to-line-ending";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLineEnding()}
     */
    public final static ConverterName TEXT_TO_LINE_ENDING = registerConstantName(
        TEXT_TO_LINE_ENDING_STRING,
        Converters::textToLineEnding
    );

    private final static String TEXT_TO_LOCAL_DATE_LIST_STRING = "text-to-local-date-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLocalDateList()}
     */
    public final static ConverterName TEXT_TO_LOCAL_DATE_LIST = registerConstantName(
        TEXT_TO_LOCAL_DATE_LIST_STRING,
        Converters::textToLocalDateList
    );

    private final static String TEXT_TO_LOCAL_DATE_STRING = "text-to-local-date";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLocalDate(Function)}
     */
    public final static ConverterName TEXT_TO_LOCAL_DATE = registerConstantName(
        TEXT_TO_LOCAL_DATE_STRING
    );

    private final static String TEXT_TO_LOCAL_DATE_TIME_LIST_STRING = "text-to-local-date-time-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLocalDateTimeList()}
     */
    public final static ConverterName TEXT_TO_LOCAL_DATE_TIME_LIST = registerConstantName(
        TEXT_TO_LOCAL_DATE_TIME_LIST_STRING,
        Converters::textToLocalDateTimeList
    );

    private final static String TEXT_TO_LOCAL_DATE_TIME_STRING = "text-to-local-date-time";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLocalDateTime(Function)}
     */
    public final static ConverterName TEXT_TO_LOCAL_DATE_TIME = registerConstantName(
        TEXT_TO_LOCAL_DATE_TIME_STRING
    );

    private final static String TEXT_TO_LOCAL_TIME_STRING = "text-to-local-time";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLocalTime(Function)}
     */
    public final static ConverterName TEXT_TO_LOCAL_TIME = registerConstantName(
        TEXT_TO_LOCAL_TIME_STRING
    );

    private final static String TEXT_TO_LOCAL_TIME_LIST_STRING = "text-to-local-time-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLocalTimeList()}
     */
    public final static ConverterName TEXT_TO_LOCAL_TIME_LIST = registerConstantName(
        TEXT_TO_LOCAL_TIME_LIST_STRING,
        Converters::textToLocalTimeList
    );

    private final static String TEXT_TO_LOCALE_STRING = "text-to-locale";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLineEnding()}
     */
    public final static ConverterName TEXT_TO_LOCALE = registerConstantName(
        TEXT_TO_LOCALE_STRING,
        Converters::textToLocale
    );

    private final static String TEXT_TO_LOCALE_LANGUAGE_TAG_STRING = "text-to-locale-language-tag";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLocaleLanguageTag()}
     */
    public final static ConverterName TEXT_TO_LOCALE_LANGUAGE_TAG = registerConstantName(
        TEXT_TO_LOCALE_LANGUAGE_TAG_STRING,
        Converters::textToLocaleLanguageTag
    );

    private final static String TEXT_TO_LOCALE_LANGUAGE_TAG_SET_STRING = "text-to-locale-language-tag-set";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLocaleLanguageTagSet()}
     */
    public final static ConverterName TEXT_TO_LOCALE_LANGUAGE_TAG_SET = registerConstantName(
        TEXT_TO_LOCALE_LANGUAGE_TAG_SET_STRING,
        Converters::textToLocaleLanguageTagSet
    );

    private final static String TEXT_TO_LOGGING_LEVEL_STRING = "text-to-logging-level";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToLineEnding()}
     */
    public final static ConverterName TEXT_TO_LOGGING_LEVEL = registerConstantName(
        TEXT_TO_LOGGING_LEVEL_STRING,
        Converters::textToLoggingLevel
    );
    
    private final static String TEXT_TO_NUMBER_STRING = "text-to-number";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToNumber(Function)}
     */
    public final static ConverterName TEXT_TO_NUMBER = registerConstantName(
        TEXT_TO_NUMBER_STRING
    );

    private final static String TEXT_TO_NUMBER_LIST_STRING = "text-to-number-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToNumberList()}
     */
    public final static ConverterName TEXT_TO_NUMBER_LIST = registerConstantName(
        TEXT_TO_NUMBER_LIST_STRING,
        Converters::textToNumberList
    );

    private final static String TEXT_TO_PATH_STRING = "text-to-path";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToPath()}
     */
    public final static ConverterName TEXT_TO_PATH = registerConstantName(
        TEXT_TO_PATH_STRING,
        Converters::textToPath
    );

    private final static String TEXT_TO_PIPE_STRING_LIST_STRING = "text-to-pipe-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToPipeStringList()}
     */
    public final static ConverterName TEXT_TO_PIPE_STRING_LIST = registerConstantName(
        TEXT_TO_PIPE_STRING_LIST_STRING,
        Converters::textToPipeStringList
    );
    
    private final static String TEXT_TO_PROPERTIES_STRING = "text-to-properties";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToProperties()}
     */
    public final static ConverterName TEXT_TO_PROPERTIES = registerConstantName(
        TEXT_TO_PROPERTIES_STRING,
        Converters::textToProperties
    );

    private final static String TEXT_TO_SEMI_COLON_STRING_LIST_STRING = "text-to-semi-colon-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToSemiColonStringList()}
     */
    public final static ConverterName TEXT_TO_SEMI_COLON_STRING_LIST = registerConstantName(
        TEXT_TO_SEMI_COLON_STRING_LIST_STRING,
        Converters::textToSemiColonStringList
    );

    private final static String TEXT_TO_STRING_LIST_STRING = "text-to-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToStringList()}
     */
    public final static ConverterName TEXT_TO_STRING_LIST = registerConstantName(
        TEXT_TO_STRING_LIST_STRING,
        Converters::textToStringList
    );

    private final static String TEXT_TO_TSV_STRING_LIST_STRING = "text-to-tsv-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToTsvStringList()}
     */
    public final static ConverterName TEXT_TO_TSV_STRING_LIST = registerConstantName(
        TEXT_TO_TSV_STRING_LIST_STRING,
        Converters::textToTsvStringList
    );

    private final static String TEXT_TO_ZONE_OFFSET_STRING = "text-to-zone-offset";

    /**
     * The name of the {@link Converter} returned by {@link Converters#textToZoneOffset()}.
     */
    public final static ConverterName TEXT_TO_ZONE_OFFSET = registerConstantName(
        TEXT_TO_ZONE_OFFSET_STRING,
        Converters::textToZoneOffset
    );

    private final static String TO_BINARY_STRING = "to-binary";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toBinary()}.
     */
    public final static ConverterName TO_BINARY = registerConstantName(
        TO_BINARY_STRING,
        Converters::toBinary
    );
    
    private final static String TO_BOOLEAN_STRING = "to-boolean";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toBoolean(Predicate, Predicate, Predicate, Object, Object)}.
     */
    public final static ConverterName TO_BOOLEAN = registerConstantName(
        TO_BOOLEAN_STRING
    );

    private final static String TO_CURRENCY_STRING = "to-currency";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toCurrency()}.
     */
    public final static ConverterName TO_CURRENCY = registerConstantName(
        TO_CURRENCY_STRING,
        Converters::toCurrency
    );

    private final static String TO_CURRENCY_CODE_STRING = "to-currency-code";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toCurrencyCode()}.
     */
    public final static ConverterName TO_CURRENCY_CODE = registerConstantName(
        TO_CURRENCY_CODE_STRING,
        Converters::toCurrencyCode
    );

    private final static String TO_CURRENCY_VALUE_STRING = "to-currency-value";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toCurrencyValue()}.
     */
    public final static ConverterName TO_CURRENCY_VALUE = registerConstantName(
        TO_CURRENCY_VALUE_STRING,
        Converters::toCurrencyValue
    );
    
    private final static String TO_CSV_STRING_LIST_STRING = "to-csv-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toCsvStringList()} ()}.
     */
    public final static ConverterName TO_CSV_STRING_LIST = registerConstantName(
        TO_CSV_STRING_LIST_STRING,
        Converters::toCsvStringList
    );

    private final static String TO_DATE_TIME_SYMBOLS_STRING = "to-date-time-symbols";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toDateTimeSymbols()}.
     */
    public final static ConverterName TO_DATE_TIME_SYMBOLS = registerConstantName(
        TO_DATE_TIME_SYMBOLS_STRING,
        Converters::toDateTimeSymbols
    );

    private final static String TO_DECIMAL_NUMBER_SYMBOLS_STRING = "to-decimal-number-symbols";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toDateTimeSymbols()}.
     */
    public final static ConverterName TO_DECIMAL_NUMBER_SYMBOLS = registerConstantName(
        TO_DECIMAL_NUMBER_SYMBOLS_STRING,
        Converters::toDecimalNumberSymbols
    );

    private final static String TO_LOCALE_STRING = "to-locale";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toLocale()}.
     */
    public final static ConverterName TO_LOCALE = registerConstantName(
        TO_LOCALE_STRING,
        Converters::toLocale
    );

    private final static String TO_LOCALE_LANGUAGE_TAG_STRING = "to-locale-language-tag";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toLocaleLanguageTag()} ()}.
     */
    public final static ConverterName TO_LOCALE_LANGUAGE_TAG = registerConstantName(
        TO_LOCALE_LANGUAGE_TAG_STRING,
        Converters::toLocaleLanguageTag
    );

    private final static String TO_MULTI_LINE_TEXT_STRING = "to-multi-line-text";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toMultiLineText()}
     */
    public final static ConverterName TO_MULTI_LINE_TEXT = registerConstantName(
        TO_MULTI_LINE_TEXT_STRING,
        Converters::toMultiLineText
    );

    private final static String TO_PIPE_STRING_LIST_STRING = "to-pipe-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toPipeStringList()} ()}.
     */
    public final static ConverterName TO_PIPE_STRING_LIST = registerConstantName(
        TO_PIPE_STRING_LIST_STRING,
        Converters::toPipeStringList
    );
    
    private final static String TO_PROPERTIES_STRING = "to-properties";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toProperties()}
     */
    public final static ConverterName TO_PROPERTIES = registerConstantName(
        TO_PROPERTIES_STRING,
        Converters::toProperties
    );

    private final static String TO_SEMI_COLON_STRING_LIST_STRING = "to-semi-colon-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toSemiColonStringList()}
     */
    public final static ConverterName TO_SEMI_COLON_STRING_LIST = registerConstantName(
        TO_SEMI_COLON_STRING_LIST_STRING,
        Converters::toSemiColonStringList
    );

    private final static String TO_TEXT_STRING = "to-text";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toText()}
     */
    public final static ConverterName TO_TEXT = registerConstantName(
        TO_TEXT_STRING,
        Converters::toText
    );

    private final static String TO_TSV_STRING_LIST_STRING = "to-tsv-string-list";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toTsvStringList()} ()}.
     */
    public final static ConverterName TO_TSV_STRING_LIST = registerConstantName(
        TO_TSV_STRING_LIST_STRING,
        Converters::toTsvStringList
    );
    
    private final static String TO_VALUE_STRING = "to-value";

    /**
     * The name of the {@link Converter} returned by {@link Converters#toValue()}.
     */
    public final static ConverterName TO_VALUE = registerConstantName(
        TO_VALUE_STRING,
        Converters::toValue
    );

    /**
     * Factory that creates a {@link ConverterName}
     */
    public static ConverterName with(final String name) {
        Objects.requireNonNull(name, "name");

        final ConverterName converterName;

        switch (name) {
            case BINARY_TO_STRING_STRING:
                converterName = BINARY_TO_STRING;
                break;
            case BOOLEAN_TO_NUMBER_STRING:
                converterName = BOOLEAN_TO_NUMBER;
                break;
            case CHARACTER_OR_STRING_TO_STRING_STRING:
                converterName = CHARACTER_OR_STRING_TO_STRING;
                break;
            case CHARACTER_OR_CHAR_SEQUENCE_OR_HAS_TEXT_OR_STRING_TO_CHAR_SEQUENCE_OR_STRING_STRING:
                converterName = CHARACTER_OR_CHAR_SEQUENCE_OR_HAS_TEXT_OR_STRING_TO_CHAR_SEQUENCE_OR_STRING;
                break;
            case CHAIN_STRING:
                converterName = CHAIN;
                break;
            case COLLECTION_STRING:
                converterName = COLLECTION;
                break;
            case COLLECTION_TO_LIST_STRING:
                converterName = COLLECTION_TO_LIST;
                break;
            case CURRENCY_CODE_TO_CURRENCY_STRING:
                converterName = CURRENCY_CODE_TO_CURRENCY;
                break;
            case CURRENCY_VALUE_TO_NUMBER_STRING:
                converterName = CURRENCY_VALUE_TO_NUMBER;
                break;
            case CURRENCY_VALUE_TO_STRING:
                converterName = CURRENCY_VALUE_TO;
                break;
            case CUSTOM_TO_STRING_STRING:
                converterName = CUSTOM_TO_STRING;
                break;
            case LOCAL_DATE_TIME_TO_LOCAL_DATE_STRING:
                converterName = LOCAL_DATE_TIME_TO_LOCAL_DATE;
                break;
            case LOCAL_DATE_TIME_TO_LOCAL_TIME_STRING:
                converterName = LOCAL_DATE_TIME_TO_LOCAL_TIME;
                break;
            case LOCAL_DATE_TIME_TO_NUMBER_STRING:
                converterName = LOCAL_DATE_TIME_TO_NUMBER;
                break;
            case LOCAL_DATE_TIME_TO_STRING_STRING:
                converterName = LOCAL_DATE_TIME_TO_STRING;
                break;
            case LOCAL_DATE_TO_LOCAL_DATE_TIME_STRING:
                converterName = LOCAL_DATE_TO_LOCAL_DATE_TIME;
                break;
            case LOCAL_DATE_TO_NUMBER_STRING:
                converterName = LOCAL_DATE_TO_NUMBER;
                break;
            case LOCAL_DATE_TO_STRING_STRING:
                converterName = LOCAL_DATE_TO_STRING;
                break;
            case LOCAL_TIME_TO_LOCAL_DATE_TIME_STRING:
                converterName = LOCAL_TIME_TO_LOCAL_DATE_TIME;
                break;
            case LOCAL_TIME_TO_NUMBER_STRING:
                converterName = LOCAL_TIME_TO_NUMBER;
                break;
            case LOCAL_TIME_TO_STRING_STRING:
                converterName = LOCAL_TIME_TO_STRING;
                break;
            case LOCALE_TO_DATE_TIME_SYMBOLS_STRING:
                converterName = LOCALE_TO_DATE_TIME_SYMBOLS;
                break;
            case LOCALE_TO_DECIMAL_NUMBER_SYMBOLS_STRING:
                converterName = LOCALE_TO_DECIMAL_NUMBER_SYMBOLS;
                break;
            case LOCALE_TO_STRING_STRING:
                converterName = LOCALE_TO_STRING;
                break;
            case MAPPER_STRING:
                converterName = MAPPER;
                break;
            case NEVER_STRING:
                converterName = NEVER;
                break;
            case NUMBER_TO_BOOLEAN_STRING:
                converterName = NUMBER_TO_BOOLEAN;
                break;
            case NUMBER_TO_CURRENCY_VALUE_STRING:
                converterName = NUMBER_TO_CURRENCY_VALUE;
                break;
            case NUMBER_TO_LOCAL_DATE_STRING:
                converterName = NUMBER_TO_LOCAL_DATE;
                break;
            case NUMBER_TO_LOCAL_DATE_TIME_STRING:
                converterName = NUMBER_TO_LOCAL_DATE_TIME;
                break;
            case NUMBER_TO_LOCAL_TIME_STRING:
                converterName = NUMBER_TO_LOCAL_TIME;
                break;
            case NUMBER_TO_NUMBER_STRING:
                converterName = NUMBER_TO_NUMBER;
                break;
            case NUMBER_TO_STRING_STRING:
                converterName = NUMBER_TO_STRING;
                break;
            case OBJECT_STRING:
                converterName = OBJECT;
                break;
            case OBJECT_TO_STRING_STRING:
                converterName = OBJECT_TO_STRING;
                break;
            case OPTIONAL_TO_STRING:
                converterName = OPTIONAL_TO;
                break;
            case PARSER_STRING:
                converterName = PARSER;
                break;
            case PROPERTIES_TO_DATE_TIME_SYMBOLS_STRING:
                converterName = PROPERTIES_TO_DATE_TIME_SYMBOLS;
                break;
            case PROPERTIES_TO_DECIMAL_NUMBER_SYMBOLS_STRING:
                converterName = PROPERTIES_TO_DECIMAL_NUMBER_SYMBOLS;
                break;
            case SIMPLE_STRING:
                converterName = SIMPLE;
                break;
            case STRING_TO_CHARACTER_OR_STRING_STRING:
                converterName = STRING_TO_CHARACTER_OR_STRING;
                break;
            case TEXT_TO_BOOLEAN_LIST_STRING:
                converterName = TEXT_TO_BOOLEAN_LIST;
                break;
            case TEXT_TO_BINARY_STRING:
                converterName = TEXT_TO_BINARY;
                break;
            case TEXT_TO_CHARSET_STRING:
                converterName = TEXT_TO_CHARSET;
                break;
            case TEXT_TO_CSV_STRING_LIST_STRING:
                converterName = TEXT_TO_CSV_STRING_LIST;
                break;
            case TEXT_TO_CURRENCY_STRING:
                converterName = TEXT_TO_CURRENCY;
                break;
            case TEXT_TO_CURRENCY_CODE_STRING:
                converterName = TEXT_TO_CURRENCY_CODE;
                break;
            case TEXT_TO_CURRENCY_CODE_SET_STRING:
                converterName = TEXT_TO_CURRENCY_CODE_SET;
                break;
            case TEXT_TO_CURRENCY_VALUE_STRING:
                converterName = TEXT_TO_CURRENCY_VALUE;
                break;
            case TEXT_TO_INDENTATION_STRING:
                converterName = TEXT_TO_INDENTATION;
                break;
            case TEXT_TO_LINE_ENDING_STRING:
                converterName = TEXT_TO_LINE_ENDING;
                break;
            case TEXT_TO_LOCAL_DATE_LIST_STRING:
                converterName = TEXT_TO_LOCAL_DATE_LIST;
                break;
            case TEXT_TO_LOCAL_DATE_STRING:
                converterName = TEXT_TO_LOCAL_DATE;
                break;
            case TEXT_TO_LOCAL_DATE_TIME_LIST_STRING:
                converterName = TEXT_TO_LOCAL_DATE_TIME_LIST;
                break;
            case TEXT_TO_LOCAL_DATE_TIME_STRING:
                converterName = TEXT_TO_LOCAL_DATE_TIME;
                break;
            case TEXT_TO_LOCAL_TIME_LIST_STRING:
                converterName = TEXT_TO_LOCAL_TIME_LIST;
                break;
            case TEXT_TO_LOCAL_TIME_STRING:
                converterName = TEXT_TO_LOCAL_TIME;
                break;
            case TEXT_TO_LOCALE_STRING:
                converterName = TEXT_TO_LOCALE;
                break;
            case TEXT_TO_LOCALE_LANGUAGE_TAG_STRING:
                converterName = TEXT_TO_LOCALE_LANGUAGE_TAG;
                break;
            case TEXT_TO_LOCALE_LANGUAGE_TAG_SET_STRING:
                converterName = TEXT_TO_LOCALE_LANGUAGE_TAG_SET;
                break;
            case TEXT_TO_LOGGING_LEVEL_STRING:
                converterName = TEXT_TO_LOGGING_LEVEL;
                break;
            case TEXT_TO_NUMBER_STRING:
                converterName = TEXT_TO_NUMBER;
                break;
            case TEXT_TO_NUMBER_LIST_STRING:
                converterName = TEXT_TO_NUMBER_LIST;
                break;
            case TEXT_TO_PIPE_STRING_LIST_STRING:
                converterName = TEXT_TO_PIPE_STRING_LIST;
                break;
            case TEXT_TO_PROPERTIES_STRING:
                converterName = TEXT_TO_PROPERTIES;
                break;
            case TEXT_TO_STRING_LIST_STRING:
                converterName = TEXT_TO_STRING_LIST;
                break;
            case TEXT_TO_TSV_STRING_LIST_STRING:
                converterName = TEXT_TO_TSV_STRING_LIST;
                break;
            case TEXT_TO_ZONE_OFFSET_STRING:
                converterName = TEXT_TO_ZONE_OFFSET;
                break;
            case TO_BINARY_STRING:
                converterName = TO_BINARY;
                break;
            case TO_BOOLEAN_STRING:
                converterName = TO_BOOLEAN;
                break;
            case TO_CSV_STRING_LIST_STRING:
                converterName = TO_CSV_STRING_LIST;
                break;
            case TO_CURRENCY_STRING:
                converterName = TO_CURRENCY;
                break;
            case TO_CURRENCY_CODE_STRING:
                converterName = TO_CURRENCY_CODE;
                break;
            case TO_DATE_TIME_SYMBOLS_STRING:
                converterName = TO_DATE_TIME_SYMBOLS;
                break;
            case TO_DECIMAL_NUMBER_SYMBOLS_STRING:
                converterName = TO_DECIMAL_NUMBER_SYMBOLS;
                break;
            case TO_LOCALE_STRING:
                converterName = TO_LOCALE;
                break;
            case TO_LOCALE_LANGUAGE_TAG_STRING:
                converterName = TO_LOCALE_LANGUAGE_TAG;
                break;
            case TO_MULTI_LINE_TEXT_STRING:
                converterName = TO_MULTI_LINE_TEXT;
                break;
            case TO_PROPERTIES_STRING:
                converterName = TO_PROPERTIES;
                break;
            case TO_TEXT_STRING:
                converterName = TO_TEXT;
                break;
            case TO_TSV_STRING_LIST_STRING:
                converterName = TO_TSV_STRING_LIST;
                break;
            case TO_VALUE_STRING:
                converterName = TO_VALUE;
                break;
            default:
                converterName = new ConverterName(name);
                break;
        }

        return converterName;
    }

    /**
     * Private constructor
     */
    private ConverterName(final String name) {
        super();
        this.name = PluginName.with(
            "ConverterName",
            name
        );
    }

    @Override
    public String value() {
        return this.name.value();
    }

    private final PluginName name;

    // Object..................................................................................................

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public boolean equals(final Object other) {
        return this == other ||
            other instanceof ConverterName &&
                this.equals0(Cast.to(other));
    }

    private boolean equals0(final ConverterName other) {
        return this.compareTo(other) == 0;
    }

    @Override
    public String toString() {
        return this.name.toString();
    }

    // Json.............................................................................................................

    static ConverterName unmarshall(final JsonNode jsonNode,
                                    final JsonNodeUnmarshallContext context) {
        Objects.requireNonNull(jsonNode, "jsonNode");
        Objects.requireNonNull(context, "context");

        return with(
            jsonNode.stringOrFail()
        );
    }

    private JsonNode marshall(final JsonNodeMarshallContext context) {
        return JsonNode.string(this.toString());
    }

    static {
        JsonNodeContext.register(
            JsonNodeContext.computeTypeName(ConverterName.class),
            ConverterName::unmarshall,
            ConverterName::marshall,
            ConverterName.class
        );
    }
}
