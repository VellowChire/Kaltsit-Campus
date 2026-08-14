package mtopsdk.network.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public interface ResponseProtocolType {
    public static final String COMMENT = ": ";
    public static final String DATA = "data: ";
    public static final String EVENT = "event: ";

    /* JADX INFO: renamed from: ID */
    public static final String f78465ID = "id: ";
    public static final String RETRY = "retry: ";

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }
}
