package org.itsallcode.assertj.multiline;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;


import org.assertj.core.api.Condition;
import org.assertj.core.description.Description;
import org.assertj.core.description.TextDescription;

/**
 * This class implements a matcher for multi-line text that helps to find the differences more quickly.
 */
public class MultilineTextMatcher extends Condition<String>
{
    private static final String LINE_SEPARATOR = System.lineSeparator();
    private final String originalText;
    // [impl->dsn~concurrent-assertion-descriptions~1]
    // [impl->dsn~matcher-owned-concurrent-descriptions~1]
    private final Map<Thread, Description> threadDescriptions = Collections.synchronizedMap(new WeakHashMap<>());

    /**
     * Create a new instance.
     * 
     * @param originalText the original text
     */
    public MultilineTextMatcher(final String originalText)
    {
        this.originalText = Objects.requireNonNull(originalText, "originalText");
    }

    /**
     * Match the text against the original text.
     * <p>
     * A full match (including line separators) is required.
     * </p>
     * @param text the text to be matched against the original text.
     * @return whether the text exactly matches the expected text
     */
    @Override
    public boolean matches(final String text)
    {
        final StringBuilder expected = new StringBuilder();
        describeTo(expected);
        final StringBuilder actual = new StringBuilder();
        if (text == null)
        {
            actual.append("null");
        } else
        {
            describeMismatch(text, actual);
        }
        describedAs(new TextDescription("%s", "multiline text matching:" + LINE_SEPARATOR + expected
                + "actual:" + LINE_SEPARATOR + actual));
        return this.originalText.equals(text);
    }

    @Override
    public Condition<String> describedAs(final Description description)
    {
        // Condition's constructor calls this method before our fields are initialized.
        if (this.threadDescriptions == null)
        {
            return super.describedAs(description);
        }
        this.threadDescriptions.put(Thread.currentThread(), Description.emptyIfNull(description));
        return this;
    }

    @Override
    public Description description()
    {
        final Description description = this.threadDescriptions.get(Thread.currentThread());
        return description == null ? super.description() : description;
    }

    void describeMismatch(final String text, final StringBuilder mismatchDescription)
    {
        final List<String> originalLines = splitPreservingNewLines(this.originalText);
        final List<String> lines = splitPreservingNewLines(text);

        final int originalLineCount = originalLines.size();
        final int lineCount = lines.size();

        mismatchDescription.append(describeLineCount(lineCount));

        for (int i = 0; i < lineCount; ++i)
        {
            final String line = lines.get(i);
            if (i > originalLineCount - 1)
            {
                mismatchDescription.append("+>> ");
            } else if (line.equals(originalLines.get(i)))
            {
                mismatchDescription.append("    ");
            } else
            {
                mismatchDescription.append(">>> ");
            }
            mismatchDescription.append(line);
            mismatchDescription.append(LINE_SEPARATOR);
        }
    }

    private static String describeLineCount(final int lineCount)
    {
        return "(" + lineCount + " lines)" + LINE_SEPARATOR;
    }

    void describeTo(final StringBuilder description)
    {
        final List<String> originalLines = splitPreservingNewLines(this.originalText);
        final int originalLineCount = originalLines.size();

        description.append(describeLineCount(originalLineCount));
        for (final String line : originalLines)
        {
            description.append("    ");
            description.append(line);
            description.append(LINE_SEPARATOR);
        }
    }

    /**
     * Factory method for multi-line text matcher
     * 
     * @param lines the expected lines
     * @return the matcher
     */
    @SuppressWarnings("java:S923") // Varargs are required here
    public static MultilineTextMatcher equalToLines(final String... lines)
    {
        return new MultilineTextMatcher(String.join(LINE_SEPARATOR, lines));
    }

    private static List<String> splitPreservingNewLines(final String text)
    {
        return Arrays.stream(text.split("(?<=\\n)|(?<=\\r)(?!\\n)"))
                .map(MultilineTextMatcher::renderControlCharacters)
                .toList();
    }

    private static String renderControlCharacters(final String line)
    {
        return line.replace('\n', '␊')
                .replace('\r', '␍')
                .replace('\t', '␉');
    }
}
