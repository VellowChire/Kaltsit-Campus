package com.p1450ta.audid;

import android.content.Context;
import com.p1450ta.audid.utils.UtdidLogger;

/* JADX INFO: loaded from: classes6.dex */
public class Variables {
    public static final Variables mInstance = new Variables();
    public Context mContext = null;
    public volatile boolean bInit = false;
    public long mDeltaTime = 0;

    public static Variables getInstance() {
        return mInstance;
    }

    public synchronized void init() {
        if (!this.bInit) {
            this.bInit = true;
        }
    }

    public synchronized void initContext(Context context) {
        try {
            if (this.mContext == null) {
                if (context == null) {
                    return;
                }
                if (context.getApplicationContext() != null) {
                    this.mContext = context.getApplicationContext();
                } else {
                    this.mContext = context;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setDebug(boolean z) {
        UtdidLogger.setDebug(z);
    }

    public Context getContext() {
        return this.mContext;
    }

    public void setSystemTime(long j) {
        this.mDeltaTime = j - System.currentTimeMillis();
    }

    public long getCurrentTimeMillis() {
        return System.currentTimeMillis() + this.mDeltaTime;
    }

    public String getCurrentTimeMillisString() {
        return "" + getCurrentTimeMillis();
    }
}
