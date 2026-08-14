package p007cj.mobile.p015wm.common.runnable;

import android.util.Log;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class SafeRunnable implements Runnable {
    public final String TAG = dexc.dexa("XN`DPNNPO`") + SafeRunnable.class.getSimpleName();
    public final Runnable originalRunnable;

    public SafeRunnable(Runnable runnable) {
        this.originalRunnable = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Runnable runnable = this.originalRunnable;
            if (runnable != null) {
                runnable.run();
            }
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            Log.w(this.TAG, dexc.dexa("uisfbe!fodpvoufsfe!bo!fydfqujpo)Dpnnpo.TbgfSvoobcmf*!") + stackTraceString);
        }
    }
}
