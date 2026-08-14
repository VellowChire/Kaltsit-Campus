package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;

/* JADX INFO: renamed from: com.smartdigimkt.a5.n */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17504n {
    public static final long DEFAULT_SPLASH_TIMEOUT_TIME = 5000;
    protected AbstractC17852f mCacheAd;
    protected final Object mLock = new Object();
    private final InterfaceC17496f mAdCallbackHandler = new C17489a();

    public boolean checkReady(boolean z) {
        boolean zM76829a;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC17852f abstractC17852f = this.mCacheAd;
        if (abstractC17852f != null) {
            int iM76831b = abstractC17852f.m76831b();
            this.mCacheAd.getClass();
            zM76829a = AbstractC17852f.m76829a(iM76831b);
            if (iM76831b == 1) {
                sendLoss(new SDMLossInfo(SDMLossInfo.LOSS_REASON.LOSS_TO_EXPIRE, 0.0d));
                destroy();
            }
            i = iM76831b;
        } else {
            zM76829a = false;
            i = 0;
        }
        if (z) {
            AbstractC19029h.m77938a(zM76829a, getPlacementId(), this.mCacheAd, System.currentTimeMillis() - jCurrentTimeMillis, i);
            AbstractC17852f abstractC17852f2 = this.mCacheAd;
            if (!zM76829a || abstractC17852f2 == null) {
                AbstractC19259w.m78360a(getPlacementId(), AbstractC19246j.m78318a(String.valueOf(getFormat())), "isready", String.valueOf(false), "");
            } else if (abstractC17852f2.f66028c != null) {
                AbstractC19259w.m78360a(getPlacementId(), AbstractC19246j.m78318a(String.valueOf(getFormat())), "isready", String.valueOf(true), "");
            }
        }
        if (!zM76829a) {
            this.mCacheAd = null;
        }
        return zM76829a;
    }

    public void destroy() {
        synchronized (this.mLock) {
            try {
                onDestroy();
                AbstractC17852f abstractC17852f = this.mCacheAd;
                if (abstractC17852f != null) {
                    abstractC17852f.mo76825a();
                    this.mCacheAd = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract int getFormat();

    public abstract String getPlacementId();

    public boolean isAdReady() {
        return checkReady(true);
    }

    public void notifyShow() {
        AbstractC17852f abstractC17852f = this.mCacheAd;
        if (abstractC17852f != null) {
            abstractC17852f.m76832c();
        }
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(13, this.mCacheAd.f66037l);
    }

    public abstract void onDestroy();

    public void printAdStatusLog(String str, String str2, String str3) {
        printAdStatusLog(str, str2, str3, null);
    }

    public void printApiLog(String str, String str2, String str3) {
        AbstractC19259w.m78360a(getPlacementId(), AbstractC19246j.m78318a(String.valueOf(getFormat())), str, str2, str3);
    }

    public void sendLoss(SDMLossInfo sDMLossInfo) {
        C17492b0.m76487a(this.mCacheAd, sDMLossInfo);
    }

    public void sendWin(SDMWinInfo sDMWinInfo) {
        C17492b0.m76488a(this.mCacheAd, sDMWinInfo);
    }

    public void printAdStatusLog(String str, String str2, String str3, AdError adError) {
        InterfaceC17496f interfaceC17496f = this.mAdCallbackHandler;
        ((C17489a) interfaceC17496f).f65028a = this.mCacheAd;
        C17489a.m76479a(interfaceC17496f, str, str2, adError);
        AbstractC17852f abstractC17852f = this.mCacheAd;
        AbstractC19259w.m78359a(abstractC17852f != null ? abstractC17852f.f66037l : null, str, str2, str3);
    }
}
