package org.itsallcode.openfasttrace.api.core;

import static org.hamcrest.MatcherAssert.assertThat;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TestItemStatus
{
    // [utest->dsn~specification-item~4]
    @ParameterizedTest
    @CsvSource({ "approved, APPROVED", "Approved, APPROVED", "dRaft, DRAFT", "PROPOSED, PROPOSED",
            "ReJeCtEd, REJECTED" })
    void testParseString(final String text, final ItemStatus expected)
    {
        assertThat(ItemStatus.parseString(text), equalTo(expected));
    }

    // [utest->dsn~specification-item~4]
    @Test
    void testParseUnknownStringThrowsException()
    {
        final IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> ItemStatus.parseString("unknown"));
        assertThat(exception.getMessage(), equalTo("Unrecognized specification item status: \"unknown\""));
    }

    // [utest->dsn~specification-item~4]
    @Test
    void testParseUnknownStringAsUnknown()
    {
        assertThat(ItemStatus.parseOrUnknown("in review"), equalTo(ItemStatus.UNKNOWN));
    }
}
