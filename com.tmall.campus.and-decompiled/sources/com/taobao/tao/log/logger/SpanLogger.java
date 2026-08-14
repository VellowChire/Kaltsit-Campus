package com.taobao.tao.log.logger;

import androidx.annotation.Keep;
import com.taobao.opentracing.api.Logger;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.interceptor.TLogInterceptorManager;
import com.taobao.tao.log.utils.TLogThreadPool;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class SpanLogger implements Logger {
    private static final String FIELD_BAGGAGE = "bags";
    private static final String FIELD_FINISH_TIME = "finish";
    private static final String FIELD_LOG_EVENT = "event";
    private static final String FIELD_NAME = "name";
    private static final String FIELD_SPAN_ID = "sid";
    private static final String FIELD_START_TIME = "start";
    private static final String FIELD_TAGS = "tags";
    private static final String FIELD_TRACE_ID = "tid";
    private static final String FIELD_TYPE = "type";
    private static final String MODULE = "SpanLog";
    private static final int TYPE_FINISH = 3;
    private static final int TYPE_LOG = 2;
    private static final int TYPE_START = 1;

    @Override // com.taobao.opentracing.api.Logger
    public void startSpan(Span span) {
        writeStart(span);
    }

    public void debugLog(Span span, String log) {
        writeLog(span, log, LogLevel.D);
    }

    @Override // com.taobao.opentracing.api.Logger
    public void releaseLog(Span span, String log) {
        writeLog(span, log, LogLevel.I);
    }

    @Override // com.taobao.opentracing.api.Logger
    public void finishSpan(Span span) {
        writerFinish(span);
    }

    private static void writeStart(final Span span) {
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.logger.SpanLogger$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SpanLogger.lambda$writeStart$0(span);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writeStart$0(Span span) {
        try {
            write(span, span.toString(), LogLevel.I, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void writeLog(final Span span, final String log, final LogLevel logLevel) {
        if (logLevel == LogLevel.D && !TLogInitializer.getInstance().isDebugable()) {
            String strValueOf = String.valueOf(2);
            TLogInterceptorManager.onWriteRawLog(logLevel, LogCategory.SpanLog, MODULE, strValueOf, log);
            TLog.toLogcat(logLevel, MODULE, strValueOf, log);
            return;
        }
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.logger.SpanLogger$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SpanLogger.lambda$writeLog$1(span, log, logLevel);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writeLog$1(Span span, String str, LogLevel logLevel) {
        try {
            write(span, str, logLevel, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void writerFinish(final Span span) {
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.logger.SpanLogger$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SpanLogger.lambda$writerFinish$2(span);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writerFinish$2(Span span) {
        try {
            write(span, span.toString(), LogLevel.I, 3);
            TLogInterceptorManager.onWriteSpanFinish(span);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void write(Span span, String content, LogLevel logLevel, int type) {
        TLogNative.writeLog(LogCategory.SpanLog, logLevel, MODULE, String.valueOf(type), content);
    }
}
