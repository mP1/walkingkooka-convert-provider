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

import org.junit.jupiter.api.Test;
import walkingkooka.collect.list.Lists;
import walkingkooka.collect.set.Sets;
import walkingkooka.collect.set.SortedSets;
import walkingkooka.convert.Converter;
import walkingkooka.convert.Converters;
import walkingkooka.plugin.ProviderContext;
import walkingkooka.plugin.ProviderContexts;
import walkingkooka.reflect.JavaVisibility;
import walkingkooka.reflect.MethodAttributes;
import walkingkooka.text.CaseKind;
import walkingkooka.text.printer.TreePrintableTesting;

import java.lang.reflect.Method;
import java.util.Set;

public final class ConvertersConverterProviderTest implements ConverterProviderTesting<ConvertersConverterProvider>,
    TreePrintableTesting {

    private final static ProviderContext CONTEXT = ProviderContexts.fake();

    @Test
    public void testConverterSelectorBinaryToString() {
        this.converterAndCheck(
            "binary-to-string",
            CONTEXT,
            Converters.binaryToString()
        );
    }

    @Test
    public void testConverterSelectorBooleanToNumber() {
        this.converterAndCheck(
            ConverterSelector.with(
                ConverterName.BOOLEAN_TO_NUMBER,
                ""
            ),
            CONTEXT,
            Converters.booleanToNumber()
        );
    }

    @Test
    public void testConverterSelectorCharacterOrStringToString() {
        this.converterAndCheck(
            ConverterSelector.with(
                ConverterName.CHARACTER_OR_STRING_TO_STRING,
                ""
            ),
            CONTEXT,
            Converters.characterOrStringToString()
        );
    }

    @Test
    public void testConverterNameBooleanToNumber() {
        this.converterAndCheck(
            ConverterName.BOOLEAN_TO_NUMBER,
            Lists.empty(),
            CONTEXT,
            Converters.booleanToNumber()
        );
    }

    @Test
    public void testConverterNameCharacterOrStringToString() {
        this.converterAndCheck(
            ConverterName.CHARACTER_OR_STRING_TO_STRING,
            Lists.empty(),
            CONTEXT,
            Converters.characterOrStringToString()
        );
    }

    @Test
    public void testConverterFactoryMethodWithoutParameters() {
        final Set<ConverterName> missing = SortedSets.tree();
        final ConvertersConverterProvider provider = this.createConverterProvider();
        int i = 0;

        for (final Method method : Converters.class.getMethods()) {
            if (JavaVisibility.PUBLIC != JavaVisibility.of(method)) {
                continue;
            }

            if (false == MethodAttributes.STATIC.is(method)) {
                continue;
            }

            final String methodName = method.getName();
            if ("fake".equals(methodName)) {
                continue;
            }

            if ("textToLocaleLanguageTagSet".equals(methodName)) {
                continue;
            }

            if (method.getReturnType() != Converter.class) {
                continue;
            }

            if (method.getParameters().length > 0) {
                continue;
            }

            final String name = CaseKind.CAMEL.change(
                methodName,
                CaseKind.KEBAB
            );

            final ConverterName converterName = ConverterName.with(name);

            try {
                ConverterSelector.with(
                    converterName,
                    ""
                ).evaluateValueText(
                    provider,
                    CONTEXT
                );
            } catch (final Exception fail) {
                missing.add(converterName);
            }

            i++;
        }

        this.checkNotEquals(
            0,
            i
        );

        this.checkEquals(
            Sets.empty(),
            missing
        );
    }

    @Test
    public void testConverterCollection() {
        this.converterAndCheck(
            ConverterSelector.parse("collection (boolean-to-number)"),
            CONTEXT,
            Converters.collection(
                Lists.of(
                    Converters.booleanToNumber()
                )
            )
        );
    }

    @Test
    public void testConverterCollection2() {
        this.converterAndCheck(
            ConverterSelector.parse("collection (boolean-to-number, character-or-string-to-string)"),
            CONTEXT,
            Converters.collection(
                Lists.of(
                    Converters.booleanToNumber(),
                    Converters.characterOrStringToString()
                )
            )
        );
    }

    @Test
    public void testConverterCollectionTo() {
        this.converterAndCheck(
            ConverterSelector.parse("collection-to"),
            CONTEXT,
            Converters.collectionTo()
        );
    }

    @Test
    public void testConverterCurrencyCodeToCurrency() {
        this.converterAndCheck(
            ConverterSelector.parse("currency-code-to-currency"),
            CONTEXT,
            Converters.currencyCodeToCurrency()
        );
    }

    @Test
    public void testConverterCurrencyValueTo() {
        this.converterAndCheck(
            ConverterSelector.parse("currency-value-to"),
            CONTEXT,
            Converters.currencyValueTo()
        );
    }

    @Test
    public void testConverterCurrencyValueToNumber() {
        this.converterAndCheck(
            ConverterSelector.parse("currency-value-to-number"),
            CONTEXT,
            Converters.currencyValueToNumber()
        );
    }

    @Test
    public void testConverterNumberToCurrencyValue() {
        this.converterAndCheck(
            ConverterSelector.parse("number-to-currency-value"),
            CONTEXT,
            Converters.numberToCurrencyValue()
        );
    }

    @Test
    public void testConverterOptionalTo() {
        this.converterAndCheck(
            ConverterSelector.parse("optional-to"),
            CONTEXT,
            Converters.optionalTo()
        );
    }

    @Test
    public void testConverterPropertiesToDateTimeSymbols() {
        this.converterAndCheck(
            ConverterSelector.parse("properties-to-date-time-symbols"),
            CONTEXT,
            Converters.propertiesToDateTimeSymbols()
        );
    }

    @Test
    public void testConverterPropertiesToDecimalNumberSymbols() {
        this.converterAndCheck(
            ConverterSelector.parse("properties-to-decimal-number-symbols"),
            CONTEXT,
            Converters.propertiesToDecimalNumberSymbols()
        );
    }

    @Test
    public void testConverterTextToBinary() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-binary"),
            CONTEXT,
            Converters.textToBinary()
        );
    }

    @Test
    public void testConverterTextToCharset() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-charset"),
            CONTEXT,
            Converters.textToCharset()
        );
    }

    @Test
    public void testConverterTextToCurrency() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-currency"),
            CONTEXT,
            Converters.textToCurrency()
        );
    }

    @Test
    public void testConverterTextToCurrencyCode() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-currency-code"),
            CONTEXT,
            Converters.textToCurrencyCode()
        );
    }

    @Test
    public void testConverterTextToCurrencyCodeSet() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-currency-code-set"),
            CONTEXT,
            Converters.textToCurrencyCodeSet()
        );
    }

    @Test
    public void testConverterTextToCurrencyValue() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-currency-value"),
            CONTEXT,
            Converters.textToCurrencyValue()
        );
    }

    @Test
    public void testConverterTextToIndentation() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-indentation"),
            CONTEXT,
            Converters.textToIndentation()
        );
    }

    @Test
    public void testConverterTextToLineEnding() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-line-ending"),
            CONTEXT,
            Converters.textToLineEnding()
        );
    }

    @Test
    public void testConverterTextToLocaleLanguageTag() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-locale-language-tag"),
            CONTEXT,
            Converters.textToLocaleLanguageTag()
        );
    }

    @Test
    public void testConverterTextToLocaleLanguageTagSet() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-locale-language-tag-set"),
            CONTEXT,
            Converters.textToLocaleLanguageTagSet()
        );
    }

    @Test
    public void testConverterTextToLoggingLevel() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-logging-level"),
            CONTEXT,
            Converters.textToLoggingLevel()
        );
    }

    @Test
    public void testConverterTextToPath() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-path"),
            CONTEXT,
            Converters.textToPath()
        );
    }

    @Test
    public void testConverterTextToPipeStringList() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-pipe-string-list"),
            CONTEXT,
            Converters.textToPipeStringList()
        );
    }

    @Test
    public void testConverterTextToProperties() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-properties"),
            CONTEXT,
            Converters.textToProperties()
        );
    }

    @Test
    public void testConverterTextToSemiColonStringList() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-semi-colon-string-list"),
            CONTEXT,
            Converters.textToSemiColonStringList()
        );
    }

    @Test
    public void testConverterTextToTsvStringList() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-tsv-string-list"),
            CONTEXT,
            Converters.textToTsvStringList()
        );
    }

    @Test
    public void testConverterTextToZoneOffset() {
        this.converterAndCheck(
            ConverterSelector.parse("text-to-zone-offset"),
            CONTEXT,
            Converters.textToZoneOffset()
        );
    }


    @Test
    public void testConverterToBinary() {
        this.converterAndCheck(
            ConverterSelector.parse("to-binary"),
            CONTEXT,
            Converters.toBinary()
        );
    }

    @Test
    public void testConverterToCsvStringList() {
        this.converterAndCheck(
            ConverterSelector.parse("to-csv-string-list"),
            CONTEXT,
            Converters.toCsvStringList()
        );
    }

    @Test
    public void testConverterToCurrency() {
        this.converterAndCheck(
            ConverterSelector.parse("to-currency"),
            CONTEXT,
            Converters.toCurrency()
        );
    }

    @Test
    public void testConverterToCurrencyCode() {
        this.converterAndCheck(
            ConverterSelector.parse("to-currency-code"),
            CONTEXT,
            Converters.toCurrencyCode()
        );
    }

    @Test
    public void testConverterToCurrencyValue() {
        this.converterAndCheck(
            ConverterSelector.parse("to-currency-value"),
            CONTEXT,
            Converters.toCurrencyValue()
        );
    }

    @Test
    public void testConverterToDateTimeSymbols() {
        this.converterAndCheck(
            ConverterSelector.parse("to-date-time-symbols"),
            CONTEXT,
            Converters.toDateTimeSymbols()
        );
    }

    @Test
    public void testConverterToDecimalNumberSymbols() {
        this.converterAndCheck(
            ConverterSelector.parse("to-decimal-number-symbols"),
            CONTEXT,
            Converters.toDecimalNumberSymbols()
        );
    }

    @Test
    public void testConverterToMultiLineText() {
        this.converterAndCheck(
            ConverterSelector.parse("to-multi-line-text"),
            CONTEXT,
            Converters.toMultiLineText()
        );
    }

    @Test
    public void testConverterToPipeStringList() {
        this.converterAndCheck(
            ConverterSelector.parse("to-pipe-string-list"),
            CONTEXT,
            Converters.toPipeStringList()
        );
    }

    @Test
    public void testConverterToProperties() {
        this.converterAndCheck(
            ConverterSelector.parse("to-properties"),
            CONTEXT,
            Converters.toProperties()
        );
    }

    @Test
    public void testConverterToSemiColonStringList() {
        this.converterAndCheck(
            ConverterSelector.parse("to-semi-colon-string-list"),
            CONTEXT,
            Converters.toSemiColonStringList()
        );
    }
    
    @Test
    public void testConverterToText() {
        this.converterAndCheck(
            ConverterSelector.parse("to-text"),
            CONTEXT,
            Converters.toText()
        );
    }

    @Test
    public void testConverterToTsvStringList() {
        this.converterAndCheck(
            ConverterSelector.parse("to-tsv-string-list"),
            CONTEXT,
            Converters.toTsvStringList()
        );
    }

    @Test
    public void testConverterToValue() {
        this.converterAndCheck(
            ConverterSelector.parse("to-value"),
            CONTEXT,
            Converters.toValue()
        );
    }

    @Override
    public ConvertersConverterProvider createConverterProvider() {
        return ConvertersConverterProvider.INSTANCE;
    }

    // TreePrintable....................................................................................................

    @Test
    public void testPrintTree() {
        this.treePrintAndCheck(
            this.createConverterProvider()
                .converterInfos(),
            "ConverterInfoSet\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/binary-to-string binary-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/boolean-to-number boolean-to-number\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/chain chain\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/character-or-char-sequence-or-has-text-or-string-to-character-or-char-sequence-or-string character-or-char-sequence-or-has-text-or-string-to-character-or-char-sequence-or-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/character-or-string-to-string character-or-string-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/collection collection\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/collection-to collection-to\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/collection-to-list collection-to-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/currency-code-to-currency currency-code-to-currency\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/currency-value-to currency-value-to\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/currency-value-to-number currency-value-to-number\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/custom-to-string custom-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-date-time-to-local-date local-date-time-to-local-date\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-date-time-to-local-time local-date-time-to-local-time\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-date-time-to-number local-date-time-to-number\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-date-time-to-string local-date-time-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-date-to-local-date-time local-date-to-local-date-time\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-date-to-number local-date-to-number\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-date-to-string local-date-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-time-to-local-date-time local-time-to-local-date-time\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-time-to-number local-time-to-number\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/local-time-to-string local-time-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/locale-to-date-time-symbols locale-to-date-time-symbols\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/locale-to-decimal-number-symbols locale-to-decimal-number-symbols\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/locale-to-string locale-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/mapper mapper\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/never never\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/number-to-boolean number-to-boolean\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/number-to-currency-value number-to-currency-value\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/number-to-local-date number-to-local-date\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/number-to-local-date-time number-to-local-date-time\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/number-to-local-time number-to-local-time\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/number-to-number number-to-number\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/number-to-string number-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/object object\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/object-to-string object-to-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/optional-to optional-to\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/parser parser\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/properties-to-date-time-symbols properties-to-date-time-symbols\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/properties-to-decimal-number-symbols properties-to-decimal-number-symbols\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/simple simple\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/string-to-character-or-string string-to-character-or-string\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-binary text-to-binary\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-boolean-list text-to-boolean-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-charset text-to-charset\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-csv-string-list text-to-csv-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-currency text-to-currency\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-currency-code text-to-currency-code\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-currency-code-set text-to-currency-code-set\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-currency-value text-to-currency-value\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-indentation text-to-indentation\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-line-ending text-to-line-ending\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-local-date text-to-local-date\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-local-date-list text-to-local-date-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-local-date-time text-to-local-date-time\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-local-date-time-list text-to-local-date-time-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-local-time text-to-local-time\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-local-time-list text-to-local-time-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-locale text-to-locale\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-locale-language-tag text-to-locale-language-tag\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-locale-language-tag-set text-to-locale-language-tag-set\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-logging-level text-to-logging-level\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-number text-to-number\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-number-list text-to-number-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-path text-to-path\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-pipe-string-list text-to-pipe-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-properties text-to-properties\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-semi-colon-string-list text-to-semi-colon-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-string-list text-to-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-tsv-string-list text-to-tsv-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/text-to-zone-offset text-to-zone-offset\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-binary to-binary\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-boolean to-boolean\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-csv-string-list to-csv-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-currency to-currency\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-currency-code to-currency-code\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-currency-value to-currency-value\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-date-time-symbols to-date-time-symbols\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-decimal-number-symbols to-decimal-number-symbols\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-locale to-locale\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-locale-language-tag to-locale-language-tag\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-multi-line-text to-multi-line-text\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-pipe-string-list to-pipe-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-properties to-properties\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-semi-colon-string-list to-semi-colon-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-text to-text\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-tsv-string-list to-tsv-string-list\n" +
                "  https://github.com/mP1/walkingkooka-convert-provider/Converter/to-value to-value\n"
        );
    }

    // class............................................................................................................

    @Override
    public Class<ConvertersConverterProvider> type() {
        return ConvertersConverterProvider.class;
    }
}
