package org.itsallcode.assertj.multiline;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.assertj.core.api.AbstractStringAssert;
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
        final AbstractStringAssert<?> abstractStringAssert = assertThat("first\r\nchanged");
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
        assertThat("a\r\nb").isNot(new MultilineTextMatcher("a\nb"));
    }

    @Test
    void failurePreservesPercentCharacters()
    {
        final AbstractStringAssert<?> abstractStringAssert = assertThat("actual %s");
        final MultilineTextMatcher matcher = new MultilineTextMatcher("expected %s");
        assertThatThrownBy(() -> abstractStringAssert.is(matcher))
                .isInstanceOf(AssertionError.class)
                .hasMessageContaining("expected %s")
                .hasMessageContaining("actual %s");
    }

    // [itest->dsn~concurrent-assertion-descriptions~1]
    // [itest->dsn~matcher-owned-concurrent-descriptions~1]
    @Test
    void concurrentAssertionsUseTheirOwnDescriptions() throws Exception
    {
        final MultilineTextMatcher matcher = getCountDownLatchMatcher();
        final ExecutorService executor = Executors.newFixedThreadPool(2);
        try
        {
            final Future<String> first = executor.submit(() -> failureMessage(matcher, "first actual"));
            final Future<String> second = executor.submit(() -> failureMessage(matcher, "second actual"));
            assertThat(first.get(10, TimeUnit.SECONDS)).contains("expected", "first actual")
                    .doesNotContain("second actual");
            assertThat(second.get(10, TimeUnit.SECONDS)).contains("expected", "second actual")
                    .doesNotContain("first actual");
        } finally
        {
            executor.shutdownNow();
        }
    }

    private static MultilineTextMatcher getCountDownLatchMatcher() {
        final CountDownLatch comparisonsFinished = new CountDownLatch(2);
        return new MultilineTextMatcher("expected")
        {
            @Override
            public boolean matches(final String text)
            {
                final boolean result = super.matches(text);
                comparisonsFinished.countDown();
                try
                {
                    if (!comparisonsFinished.await(5, TimeUnit.SECONDS))
                    {
                        throw new AssertionError("Concurrent comparison did not finish");
                    }
                } catch (final InterruptedException exception)
                {
                    Thread.currentThread().interrupt();
                    throw new AssertionError(exception);
                }
                return result;
            }
        };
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

    @Test
    void sequentialAssertionsReplaceThePreviousDescription()
    {
        final MultilineTextMatcher matcher = new MultilineTextMatcher("expected");
        assertThat(failureMessage(matcher, "first actual")).contains("first actual");
        assertThat(failureMessage(matcher, "second actual")).contains("expected", "second actual")
                .doesNotContain("first actual");
    }

}
