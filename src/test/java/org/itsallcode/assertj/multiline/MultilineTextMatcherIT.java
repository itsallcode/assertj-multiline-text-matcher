package org.itsallcode.assertj.multiline;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MultilineTextMatcherIT
{
    private static final String LINE_SEPARATOR = System.lineSeparator();

    @Test
    void testMatchesAllLines()
    {
        assertThat("foo" + LINE_SEPARATOR + "bar").is(MultilineTextMatcher.equalToLines("foo", "bar"));
    }

    @Test
    void testDoesNotMatchAllLines()
    {
        assertThat("bar" + LINE_SEPARATOR + "foo").isNot(MultilineTextMatcher.equalToLines("foo", "bar"));
    }

    @Test
    void testDoesNotMatchDifferentLineCount()
    {
        assertThat("foo").isNot(MultilineTextMatcher.equalToLines("foo", "bar"));
    }

    @Test
    void failureShowsExpectedAndActualDiagnostics()
    {
        assertThatThrownBy(() -> assertThat("first\r\nchanged").is(new MultilineTextMatcher("first\nexpected")))
                .isInstanceOf(AssertionError.class)
                .hasMessageContaining("(2 lines)")
                .hasMessageContaining("    first␊")
                .hasMessageContaining(">>> first␍␊")
                .hasMessageContaining(">>> changed");
    }

    @Test
    void failureWithNullActualIsReported()
    {
        assertThatThrownBy(() -> assertThat((String) null).is(MultilineTextMatcher.equalToLines("expected")))
                .isInstanceOf(AssertionError.class);
    }


    @Test
    void differentLineEndingsDoNotMatch()
    {
        assertThat("a\r\nb").isNot(new MultilineTextMatcher("a\nb"));
    }

    @Test
    void failurePreservesPercentCharacters()
    {
        assertThatThrownBy(() -> assertThat("actual %s").is(new MultilineTextMatcher("expected %s")))
                .isInstanceOf(AssertionError.class)
                .hasMessageContaining("expected %s")
                .hasMessageContaining("actual %s");
    }

}