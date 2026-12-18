package org.itsallcode.openfasttrace.importer.lightweightmarkup;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import org.itsallcode.openfasttrace.api.core.ItemStatus;
import org.itsallcode.openfasttrace.api.importer.ImportEventListener;
import org.itsallcode.openfasttrace.api.importer.input.InputFile;
import org.itsallcode.openfasttrace.importer.lightweightmarkup.linereader.LineContext;
import org.itsallcode.openfasttrace.importer.lightweightmarkup.statemachine.*;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class AbstractLightWeightMarkupImporterStatusTest
{
    private static final Logger LOGGER = Logger.getLogger(AbstractLightWeightMarkupImporter.class.getName());

    // [utest->dsn~lightweight-markup.specification-item-status~2]
    @Test
    void testUnknownStatusIsReportedWithItsSourceLocation()
    {
        final ImportEventListener listener = mock(ImportEventListener.class);
        final Handler handler = mock(Handler.class);
        final Level originalLevel = LOGGER.getLevel();
        LOGGER.setLevel(Level.WARNING);
        LOGGER.addHandler(handler);
        try
        {
            final StatusImporterStub importer = new StatusImporterStub(listener);
            importer.nextLine(new LineContext(7, null, "in review", null));

            final ArgumentCaptor<LogRecord> captor = ArgumentCaptor.forClass(LogRecord.class);
            assertAll(() ->verify(listener).setStatus(ItemStatus.UNKNOWN),
                () -> verify(handler).publish(captor.capture()),
                () -> assertThat(captor.getValue().getLevel(), equalTo(Level.WARNING)),
                () -> assertThat(captor.getValue().getMessage(),
                    equalTo("Found unknown status 'in review' in 'spec.md:7'.")));
        }
        finally
        {
            LOGGER.removeHandler(handler);
            LOGGER.setLevel(originalLevel);
        }
    }

    // [utest->dsn~lightweight-markup.specification-item-status~2]
    @Test
    void testKnownStatusDoesNotProduceWarning()
    {
        final ImportEventListener listener = mock(ImportEventListener.class);
        final Handler handler = mock(Handler.class);
        LOGGER.addHandler(handler);
        try
        {
            final StatusImporterStub importer = new StatusImporterStub(listener);
            importer.nextLine(new LineContext(1, null, "Approved", null));

            verify(listener).setStatus(ItemStatus.APPROVED);
            verify(handler, never()).publish(any());
        }
        finally
        {
            LOGGER.removeHandler(handler);
        }
    }

    private static final class StatusImporterStub extends AbstractLightWeightMarkupImporter
    {
        private StatusImporterStub(final ImportEventListener listener)
        {
            super(mock(InputFile.class, "spec.md"), listener);
        }

        @Override
        protected Transition[] configureTransitions()
        {
            return new Transition[] { transition(LineParserState.START, LineParserState.START,
                    SimpleLinePattern.of("(.*)"), this::setStatus) };
        }

        @Override
        protected boolean isCoverageTagCommentCandidate(final LineContext context)
        {
            return false;
        }
    }
}
