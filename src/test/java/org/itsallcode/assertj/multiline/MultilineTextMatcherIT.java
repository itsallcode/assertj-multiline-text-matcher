package org.itsallcode.assertj.multiline;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.assertj.core.api.AbstractStringAssert;
import org.assertj.core.description.TextDescription;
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
        assertText("foo").isNot(MultilineTextMatcher.equalToLines("foo", "bar"));
    }

    @Test
    void failureShowsExpectedAndActualDiagnostics()
    {
        final AbstractStringAssert<?> abstractStringAssert = assertText("first\r\nchanged");
        final MultilineTextMatcher matcher = new MultilineTextMatcher("first\nexpected");
        assertThatThrownBy(() -> abstractStringAssert.is(matcher))
                .isInstanceOf(AssertionError.class)
                .hasMessageContaining("(2 lines)")
                .hasMessageContaining("    first␊")
                .hasMessageContaining(">>> first␍␊")
                .hasMessageContaining(">>> changed");
    }

    @Test
    void failureWithNullActualIsReported()
    {
        final AbstractStringAssert<?> abstractStringAssert = assertThat((String) null);
        final MultilineTextMatcher matcher = MultilineTextMatcher.equalToLines("expected");
        assertThatThrownBy(() -> abstractStringAssert.is(matcher)).isInstanceOf(AssertionError.class);
    }


    @Test
    void differentLineEndingsDoNotMatch()
    {
        assertText("a\r\nb").isNot(new MultilineTextMatcher("a\nb"));
    }

    @Test
    void failurePreservesPercentCharacters()
    {
        final AbstractStringAssert<?> abstractStringAssert = assertText("actual %s");
        final MultilineTextMatcher matcher = new MultilineTextMatcher("expected %s");
        assertThatThrownBy(() -> abstractStringAssert.is(matcher))
                .isInstanceOf(AssertionError.class)
                .hasMessageContaining("expected %s")
                .hasMessageContaining("actual %s");
    }

    // [itest->dsn~concurrent-assertion-descriptions~2]
    // [itest->dsn~matcher-owned-concurrent-descriptions~2]
    @Test
    void rejectsAssertionsAndDescriptionAccessFromAnotherThread() throws Exception
    {
        final MultilineTextMatcher matcher = new MultilineTextMatcher("expected");
        final ExecutorService executor = Executors.newSingleThreadExecutor();
        try
        {
            final Future<?> result = executor.submit(() -> {
                final AbstractStringAssert<?> assertion = assertText("actual");
                final TextDescription description = new TextDescription("other");
                assertThatThrownBy(() -> assertion.is(matcher))
                        .isInstanceOf(IllegalStateException.class)
                        .hasMessageContaining("creating thread");
                assertThatThrownBy(matcher::description)
                        .isInstanceOf(IllegalStateException.class)
                        .hasMessageContaining("creating thread");
                assertThatThrownBy(() -> matcher.describedAs(description))
                        .isInstanceOf(IllegalStateException.class)
                        .hasMessageContaining("creating thread");
            });
            result.get(10, TimeUnit.SECONDS);
            assertThat(failureMessage(matcher, "own actual")).contains("expected", "own actual");
        } finally
        {
            executor.shutdownNow();
        }
    }

    @Test
    void separateMatchersCanBeUsedOnSeparateThreads() throws Exception
    {
        final ExecutorService executor = Executors.newFixedThreadPool(2);
        try
        {
            final Future<String> first = executor.submit(() -> failureMessage(new MultilineTextMatcher("expected"), "first actual"));
            final Future<String> second = executor.submit(() -> failureMessage(new MultilineTextMatcher("expected"), "second actual"));
            assertThat(first.get(10, TimeUnit.SECONDS)).contains("expected", "first actual").doesNotContain("second actual");
            assertThat(second.get(10, TimeUnit.SECONDS)).contains("expected", "second actual").doesNotContain("first actual");
        } finally
        {
            executor.shutdownNow();
        }
    }

    private static String failureMessage(final MultilineTextMatcher matcher, final String actual)
    {
        try
        {
            assertThat(actual).is(matcher);
        } catch (final AssertionError failure)
        {
            return failure.getMessage();
        }
        throw new AssertionError("Expected the assertion to fail");
    }

    private static AbstractStringAssert<?> assertText(final String actual)
    {
        return assertThat(actual);
    }

    @Test
    void sequentialAssertionsReplaceThePreviousDescription()
    {
        final MultilineTextMatcher matcher = new MultilineTextMatcher("expected");
        assertThat(failureMessage(matcher, "first actual")).contains("first actual");
        assertThat(failureMessage(matcher, "second actual")).contains("expected", "second actual")
                .doesNotContain("first actual");
    }

}
