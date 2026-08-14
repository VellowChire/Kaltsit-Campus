package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1371n1.AbstractC18305d;

/* JADX INFO: renamed from: com.smartdigimkt.a5.r */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17508r {
    public static final long DEFAULT_SPLASH_TIMEOUT_TIME = 5000;
    protected AbstractC18305d mCacheAd;
    protected final Object mLock = new Object();

    public boolean checkReady() {
        AbstractC18305d abstractC18305d = this.mCacheAd;
        boolean zMo77338d = abstractC18305d != null ? abstractC18305d.mo77338d() : false;
        if (!zMo77338d) {
            this.mCacheAd = null;
        }
        return zMo77338d;
    }

    public void destroy() {
        synchronized (this.mLock) {
            try {
                onDestroy();
                AbstractC18305d abstractC18305d = this.mCacheAd;
                if (abstractC18305d != null) {
                    abstractC18305d.mo77335c();
                    this.mCacheAd = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isAdReady() {
        return checkReady();
    }

    public void notifyShow() {
    }

    public abstract void onDestroy();
}
