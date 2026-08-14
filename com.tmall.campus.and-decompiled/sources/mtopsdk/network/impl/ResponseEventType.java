package mtopsdk.network.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public interface ResponseEventType {
    public static final String EVENT_RESPONSE = "resp";
    public static final String EVENT_TRAILER = "trailer";

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }
}
