package mtopsdk.mtop.util;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public final class RequestIdGenerator {
    private static final AtomicLong sTimeStamp = new AtomicLong();

    private RequestIdGenerator() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static String getRequestId() {
        return "r_" + sTimeStamp.incrementAndGet();
    }
}
