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
     * Records messages propagated to the root logger.
     *
     * @param level level to set on the root logger
     * @return a handler attached to the root logger
     */
    public static RecordingLogHandler forRootLogger(final Level level)
    {
        return forLogger(Logger.getLogger(""), level);
    }

    /**
     * Records messages propagated to the given logger.
     *
     * @param logger logger to observe
     * @param level level to set on the logger
     * @return a handler attached to the given logger
     */
    public static RecordingLogHandler forLogger(final Logger logger, final Level level)
    {
        return new RecordingLogHandler(logger, level);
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
