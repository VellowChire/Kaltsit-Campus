package com.aliyun.sls.android.producer;

import com.aliyun.sls.android.producer.utils.TimeUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LogProducerClient {
    private IAddLogInterceptor addLogInterceptor;
    private final long client;
    private final long producer;

    public interface IAddLogInterceptor {
        void onBeforeLogAdded(Log log);
    }

    private static native long create_log_producer(long j, LogProducerCallback logProducerCallback);

    private static native void destroy_log_producer(long j);

    private static native long get_log_producer_client(long j);

    private static native int log_producer_client_add_log_with_len(long j, long j2, int i, String[] strArr, String[] strArr2, int i2);

    private static native int log_producer_client_add_log_with_len_time_int32(long j, long j2, int i, byte[][] bArr, byte[][] bArr2);

    public LogProducerClient(LogProducerConfig logProducerConfig) throws LogProducerException {
        this(logProducerConfig, null);
    }

    public LogProducerClient(LogProducerConfig logProducerConfig, LogProducerCallback logProducerCallback) throws LogProducerException {
        long jCreate_log_producer = create_log_producer(logProducerConfig.getConfig(), logProducerCallback);
        this.producer = jCreate_log_producer;
        if (jCreate_log_producer == 0) {
            throw new LogProducerException("Can not create log producer");
        }
        long j = get_log_producer_client(jCreate_log_producer);
        this.client = j;
        if (j == 0) {
            throw new LogProducerException("Can not create log producer client");
        }
        TimeUtils.startUpdateServerTime(logProducerConfig.getContext(), logProducerConfig.getEndpoint(), logProducerConfig.getProject());
    }

    public LogProducerResult addLog(Log log) {
        return addLog(log, 0);
    }

    public LogProducerResult addLog(Log log, int i) {
        if (this.client == 0 || log == null) {
            return LogProducerResult.LOG_PRODUCER_INVALID;
        }
        IAddLogInterceptor iAddLogInterceptor = this.addLogInterceptor;
        if (iAddLogInterceptor != null) {
            iAddLogInterceptor.onBeforeLogAdded(log);
        }
        Map<String, String> content = log.getContent();
        int size = content.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i2 = 0;
        for (Map.Entry<String, String> entry : content.entrySet()) {
            String key = entry.getKey();
            String str = "";
            if (key == null) {
                key = "";
            }
            strArr[i2] = key;
            String value = entry.getValue();
            if (value != null) {
                str = value;
            }
            strArr2[i2] = str;
            i2++;
        }
        return LogProducerResult.fromInt(log_producer_client_add_log_with_len(this.client, log.getLogTime(), size, strArr, strArr2, i));
    }

    public void setAddLogInterceptor(IAddLogInterceptor iAddLogInterceptor) {
        this.addLogInterceptor = iAddLogInterceptor;
    }

    public LogProducerResult addLogRaw(byte[][] bArr, byte[][] bArr2) {
        if (this.client == 0 || bArr == null || bArr2 == null) {
            return LogProducerResult.LOG_PRODUCER_INVALID;
        }
        return LogProducerResult.fromInt(log_producer_client_add_log_with_len_time_int32(this.client, new Log().getLogTime(), bArr.length, bArr, bArr2));
    }

    public void destroyLogProducer() {
        destroy_log_producer(this.producer);
    }
}
