package com.anythink.china.p098b;

import android.os.SystemClock;
import com.anythink.china.api.ATAppDownloadListener;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C5071q;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4673o;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5265d;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.anythink.china.b.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4425b implements CustomAdapterDownloadListener {

    /* JADX INFO: renamed from: a */
    ATBaseAdAdapter f10224a;

    /* JADX INFO: renamed from: b */
    BaseAd f10225b;

    /* JADX INFO: renamed from: c */
    ATAdInfo f10226c;

    /* JADX INFO: renamed from: d */
    WeakReference<ATAppDownloadListener> f10227d;

    /* JADX INFO: renamed from: e */
    long f10228e;

    /* JADX INFO: renamed from: f */
    boolean f10229f;

    /* JADX INFO: renamed from: g */
    boolean f10230g;

    private C4425b(ATBaseAdAdapter aTBaseAdAdapter, BaseAd baseAd, ATEventInterface aTEventInterface) {
        this.f10224a = aTBaseAdAdapter;
        this.f10225b = baseAd;
        if (aTEventInterface == null || !(aTEventInterface instanceof ATAppDownloadListener)) {
            return;
        }
        this.f10227d = new WeakReference<>((ATAppDownloadListener) aTEventInterface);
    }

    @Override // com.anythink.china.api.CustomAdapterDownloadListener
    public final void onDownloadStart(long j, long j2, String str, String str2) {
        if (this.f10226c == null) {
            m7179a();
        }
        this.f10228e = SystemClock.elapsedRealtime();
        m7180a(18, 0L, str2);
        WeakReference<ATAppDownloadListener> weakReference = this.f10227d;
        ATAppDownloadListener aTAppDownloadListener = weakReference != null ? weakReference.get() : null;
        if (aTAppDownloadListener != null) {
            aTAppDownloadListener.onDownloadStart(this.f10226c, j, j2, str, str2);
        }
    }

    @Override // com.anythink.china.api.CustomAdapterDownloadListener
    public final void onDownloadUpdate(long j, long j2, String str, String str2) {
        if (this.f10226c == null) {
            m7179a();
        }
        WeakReference<ATAppDownloadListener> weakReference = this.f10227d;
        ATAppDownloadListener aTAppDownloadListener = weakReference != null ? weakReference.get() : null;
        if (aTAppDownloadListener != null) {
            aTAppDownloadListener.onDownloadUpdate(this.f10226c, j, j2, str, str2);
        }
    }

    @Override // com.anythink.china.api.CustomAdapterDownloadListener
    public final void onDownloadPause(long j, long j2, String str, String str2) {
        if (this.f10226c == null) {
            m7179a();
        }
        WeakReference<ATAppDownloadListener> weakReference = this.f10227d;
        ATAppDownloadListener aTAppDownloadListener = weakReference != null ? weakReference.get() : null;
        if (aTAppDownloadListener != null) {
            aTAppDownloadListener.onDownloadPause(this.f10226c, j, j2, str, str2);
        }
    }

    @Override // com.anythink.china.api.CustomAdapterDownloadListener
    public final void onDownloadFinish(long j, String str, String str2) {
        if (this.f10226c == null) {
            m7179a();
        }
        if (this.f10228e != 0 && !this.f10230g) {
            this.f10230g = true;
            m7180a(19, SystemClock.elapsedRealtime() - this.f10228e, str2);
        }
        WeakReference<ATAppDownloadListener> weakReference = this.f10227d;
        ATAppDownloadListener aTAppDownloadListener = weakReference != null ? weakReference.get() : null;
        if (aTAppDownloadListener != null) {
            aTAppDownloadListener.onDownloadFinish(this.f10226c, j, str, str2);
        }
    }

    @Override // com.anythink.china.api.CustomAdapterDownloadListener
    public final void onDownloadFail(long j, long j2, String str, String str2) {
        if (this.f10226c == null) {
            m7179a();
        }
        WeakReference<ATAppDownloadListener> weakReference = this.f10227d;
        ATAppDownloadListener aTAppDownloadListener = weakReference != null ? weakReference.get() : null;
        if (aTAppDownloadListener != null) {
            aTAppDownloadListener.onDownloadFail(this.f10226c, j, j2, str, str2);
        }
    }

    @Override // com.anythink.china.api.CustomAdapterDownloadListener
    public final void onInstalled(String str, String str2) {
        if (this.f10226c == null) {
            m7179a();
        }
        if (!this.f10229f) {
            this.f10229f = true;
            m7180a(20, 0L, str2);
        }
        WeakReference<ATAppDownloadListener> weakReference = this.f10227d;
        ATAppDownloadListener aTAppDownloadListener = weakReference != null ? weakReference.get() : null;
        if (aTAppDownloadListener != null) {
            aTAppDownloadListener.onInstalled(this.f10226c, str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7179a() {
        BaseAd baseAd = this.f10225b;
        if (baseAd != null) {
            this.f10226c = C4561k.m8128a(baseAd, this.f10224a);
        } else {
            this.f10226c = C4561k.m8130a(this.f10224a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7180a(final int i, final long j, final String str) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.china.b.b.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C4673o c4673o = new C4673o();
                    C4425b c4425b = C4425b.this;
                    BaseAd baseAd = c4425b.f10225b;
                    c4673o.f13477b = baseAd != null ? baseAd.getDetail() : c4425b.f10224a.getTrackingInfo();
                    c4673o.f13476a = i;
                    c4673o.f13478c = System.currentTimeMillis();
                    AbstractC4651bw abstractC4651bw = c4673o.f13477b;
                    if (abstractC4651bw instanceof C4672n) {
                        ((C4672n) abstractC4651bw).m10265e(str);
                        ((C4672n) c4673o.f13477b).m10323q(j);
                    }
                    C5071q.m13335a(C4569s.m8182b().m8317g()).m13337a(i, c4673o, C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p()));
                } catch (Throwable unused) {
                }
            }
        }, 2);
    }
}
