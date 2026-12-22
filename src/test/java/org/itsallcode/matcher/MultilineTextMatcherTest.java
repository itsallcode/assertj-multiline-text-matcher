package org.itsallcode.matcher;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class MultilineTextMatcherTest
{
    private static final String LINE_SEPARATOR = System.lineSeparator();
    private static final String STANDARD_TWO_LINE_TEXT = "Line 1\nLine 2";

    @Test
    void testMatches()
    {
        assertThat(new MultilineTextMatcher(STANDARD_TWO_LINE_TEXT).matches(STANDARD_TWO_LINE_TEXT)).isTrue();
    }

    @Test
    void testDoesNotMatch()
    {
        assertThat(new MultilineTextMatcher(STANDARD_TWO_LINE_TEXT).matches("blah")).isFalse();
    }

    @Test
    void testDescribeMismatchSafelyLine1Different()
    {
        final StringBuilder description = new StringBuilder();
        final MultilineTextMatcher matcher = new MultilineTextMatcher(STANDARD_TWO_LINE_TEXT);
        matcher.describeMismatch("different", description);
        assertThat(description.toString()).isEqualTo("(1 lines)" + LINE_SEPARATOR + ">>> different" + LINE_SEPARATOR);
    }

    @Test
    void testDescribeMismatchSafelyDifferentLineCount()
    {
        final StringBuilder description = new StringBuilder();
        final MultilineTextMatcher matcher = new MultilineTextMatcher(STANDARD_TWO_LINE_TEXT);
        matcher.describeMismatch(STANDARD_TWO_LINE_TEXT + "\nLine 3", description);
        assertThat(description.toString()).isEqualTo("(3 lines)" + LINE_SEPARATOR + "    Line 1␊" + LINE_SEPARATOR
                + ">>> Line 2␊" + LINE_SEPARATOR + "+>> Line 3" + LINE_SEPARATOR);
    }

    @Test
    void testDescribeTo()
    {
        final StringBuilder description = new StringBuilder();
        final MultilineTextMatcher matcher = new MultilineTextMatcher(STANDARD_TWO_LINE_TEXT);
        matcher.describeTo(description);
        assertThat(description.toString())
                .isEqualTo("(2 lines)" + LINE_SEPARATOR + "    Line 1␊" + LINE_SEPARATOR + "    Line 2" + LINE_SEPARATOR);
    }

    @Test
    void testCrLfIsOneLineEnding()
    {
        final StringBuilder description = new StringBuilder();
        final MultilineTextMatcher matcher = new MultilineTextMatcher("a\r\nb");
        matcher.describeMismatch("a\r\nc", description);
        assertThat(description.toString()).isEqualTo("(2 lines)" + LINE_SEPARATOR + "    a␍␊" + LINE_SEPARATOR
                + ">>> c" + LINE_SEPARATOR);
    }

    @Test
    void testMixedLineEndingsAreVisible()
    {
        final StringBuilder description = new StringBuilder();
        final MultilineTextMatcher matcher = new MultilineTextMatcher("a\nb\rc");
        matcher.describeMismatch("a\r\nb\nc", description);
        assertThat(description.toString()).isEqualTo("(3 lines)" + LINE_SEPARATOR + ">>> a␍␊" + LINE_SEPARATOR
                + ">>> b␊" + LINE_SEPARATOR + "    c" + LINE_SEPARATOR);
    }

    @Test
    void testEmptyAndTerminatedTextLineCounts()
    {
        final StringBuilder empty = new StringBuilder();
        final StringBuilder terminated = new StringBuilder();
        new MultilineTextMatcher("").describeTo(empty);
        new MultilineTextMatcher("a\r\n").describeTo(terminated);
        assertThat(empty.toString()).isEqualTo("(1 lines)" + LINE_SEPARATOR + "    " + LINE_SEPARATOR);
        assertThat(terminated.toString()).isEqualTo("(1 lines)" + LINE_SEPARATOR + "    a␍␊" + LINE_SEPARATOR);
    }

    @Test
    void testLiteralControlPictureHasSameLineMarker()
    {
        final StringBuilder description = new StringBuilder();
        final MultilineTextMatcher matcher = new MultilineTextMatcher("a\tb");
        matcher.describeMismatch("a␉b", description);
        assertThat(matcher.matches("a␉b")).isFalse();
        assertThat(description.toString()).isEqualTo("(1 lines)" + LINE_SEPARATOR + "    a␉b" + LINE_SEPARATOR);
    }

}
