package com.taobao.android.riverlogger.internal;

import androidx.annotation.RestrictTo;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class SoLoader {
    private static final AtomicBoolean soLoaded = new AtomicBoolean(false);

    public static void loadSO() {
        AtomicBoolean atomicBoolean = soLoaded;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            System.loadLibrary("riverlogger");
            atomicBoolean.set(true);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Empty message";
            }
            RVLLog.build(RVLLevel.Error, RVLUtils.RVLModuleName).event("loadSO").error(101, message).done();
        }
    }
}
