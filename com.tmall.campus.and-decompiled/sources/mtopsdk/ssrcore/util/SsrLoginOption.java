package mtopsdk.ssrcore.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public interface SsrLoginOption {
    public static final String NONE = "none";
    public static final String SILENT = "silent";
    public static final String SILENT_UI = "silent-ui";

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }
}
