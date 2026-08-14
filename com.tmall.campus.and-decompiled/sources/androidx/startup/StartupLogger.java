package androidx.startup;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class StartupLogger {
    static final boolean DEBUG = false;
    private static final String TAG = "StartupLogger";

    private StartupLogger() {
    }

    /* JADX INFO: renamed from: i */
    public static void m330i(@NonNull String str) {
        Log.i(TAG, str);
    }

    /* JADX INFO: renamed from: w */
    public static void m331w(@NonNull String str) {
        Log.w(TAG, str);
    }

    /* JADX INFO: renamed from: e */
    public static void m329e(@NonNull String str, @Nullable Throwable th) {
        Log.e(TAG, str, th);
    }
}
