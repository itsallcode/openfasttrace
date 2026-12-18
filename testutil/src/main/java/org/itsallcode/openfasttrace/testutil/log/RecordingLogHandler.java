package org.itsallcode.openfasttrace.testutil.log;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.stream.Stream;

/**
 * Records messages from a logger for assertions in tests.
 */
public final class RecordingLogHandler extends Handler implements AutoCloseable
{
    private final Logger logger;
    private final Level originalLevel;
    private final List<LogRecord> records = new ArrayList<>();

    /**
     * Create a recording log handler with the given log level.
     *
     * @param level
     *          level to set on the logger
     * @return
     *          new {@link RecordingLogHandler} instance
     */
    public static RecordingLogHandler of(final Level level)
    {
        final Class<?> callerClass = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE)
                .getCallerClass();
        return new RecordingLogHandler(Logger.getLogger(callerClass.getName()), level);
    }

    /**
     * Attaches this handler and sets the logger level until it is closed.
     *
     * @param logger
     *            logger to observe
     * @param level
     *            level to set on the logger
     */
    public RecordingLogHandler(final Logger logger, final Level level)
    {
        this.logger = logger;
        this.originalLevel = logger.getLevel();
        logger.setLevel(level);
        logger.addHandler(this);
    }

    /**
     * Records the supplied log record.
     *
     * @param logRecord
     *            record to store
     */
    @Override
    public void publish(final LogRecord logRecord)
    {
        this.records.add(logRecord);
    }

    /**
     * Returns the recorded log records.
     *
     * @return a stream of recorded log records
     */
    public Stream<LogRecord> getLogRecords()
    {
        return this.records.stream();
    }

    /**
     * Does nothing because records are kept in memory.
     */
    @Override
    public void flush()
    {
        // Nothing to flush.
    }

    /**
     * Detaches this handler and restores the logger's original level.
     */
    @Override
    public void close()
    {
        this.logger.removeHandler(this);
        this.logger.setLevel(this.originalLevel);
    }
}
