package com.kwad.sdk.api.loader;

import android.content.Context;
import android.util.Log;
import com.kwad.sdk.api.C14399c;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.f */
/* JADX INFO: loaded from: classes5.dex */
public class C14416f implements Thread.UncaughtExceptionHandler {
    private static C14416f aHX;
    private Thread.UncaughtExceptionHandler aHY;
    private int aHZ;
    private long aIb;
    private Context mContext;
    private boolean DEBUG = false;
    private final AtomicBoolean aIa = new AtomicBoolean();

    /* JADX INFO: renamed from: bn */
    public static C14416f m66460bn(Context context) {
        if (aHX == null) {
            synchronized (C14416f.class) {
                try {
                    if (aHX == null) {
                        aHX = new C14416f(context);
                    }
                } finally {
                }
            }
        }
        return aHX;
    }

    private C14416f(Context context) {
        this.mContext = context;
    }

    public final void setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (uncaughtExceptionHandler != this) {
            this.aHY = uncaughtExceptionHandler;
        }
    }

    /* JADX INFO: renamed from: do */
    public final void m66461do(int i) {
        this.aIb = System.currentTimeMillis();
        this.aHZ = i;
        if (this.DEBUG) {
            Log.d("test.chen", "startCheck:");
        }
    }

    public final void cancel() {
        if (this.DEBUG) {
            Log.d("test.chen", "AutoRevertHandler cancel:");
        }
        this.aIa.set(true);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            if (this.DEBUG) {
                Log.d("test.chen", "AutoRevertHandler uncaughtException, mStartCheckTime:" + this.aIb + ",mMaxDuration:" + this.aHZ + ",mIsCancel:" + this.aIa.get());
            }
            if (!this.aIa.get() && this.aIb > 0 && System.currentTimeMillis() - this.aIb <= this.aHZ) {
                Boolean bool = (Boolean) C14399c.m66382g("filterStack", th);
                boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                Context context = this.mContext;
                if (context != null && zBooleanValue) {
                    C14412b.m66445a(context, C14419i.aIf, true);
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.aHY;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.aHY;
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                }
            } catch (Throwable th3) {
                if (this.aHY != null) {
                    this.aHY.uncaughtException(thread, th);
                }
                throw th3;
            }
        }
    }
}
