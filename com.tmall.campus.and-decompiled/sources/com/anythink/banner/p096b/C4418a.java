package com.anythink.banner.p096b;

import android.text.TextUtils;
import android.util.Pair;
import com.anythink.banner.p095a.InterfaceC4407c;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p190t.C5128c;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.anythink.banner.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4418a {

    /* JADX INFO: renamed from: a */
    String f10160a;

    /* JADX INFO: renamed from: b */
    WeakReference<InterfaceC4407c> f10161b;

    /* JADX INFO: renamed from: c */
    C5128c f10162c;

    /* JADX INFO: renamed from: d */
    CustomBannerAdapter f10163d;

    /* JADX INFO: renamed from: f */
    private boolean f10165f = false;

    /* JADX INFO: renamed from: e */
    private Runnable f10164e = new Runnable() { // from class: com.anythink.banner.b.a.1
        @Override // java.lang.Runnable
        public final void run() {
            C4418a.m7161a(C4418a.this);
            C4418a.m7162b(C4418a.this);
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m7161a(C4418a c4418a) {
        c4418a.f10165f = false;
        return false;
    }

    public C4418a(InterfaceC4407c interfaceC4407c) {
        this.f10161b = new WeakReference<>(interfaceC4407c);
    }

    /* JADX INFO: renamed from: a */
    public final void m7165a(String str) {
        this.f10160a = str;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7166a() {
        return this.f10165f;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m7167b() {
        CustomBannerAdapter customBannerAdapter;
        try {
            if (TextUtils.isEmpty(this.f10160a)) {
                return;
            }
            C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(this.f10160a);
            if (this.f10162c != null) {
                m7168c();
            }
            Pair<Boolean, Long> pairM7975a = C4541e.m7975a(c5273lM15749a, c5273lM15749a != null && c5273lM15749a.m15666am() == 1);
            boolean zBooleanValue = ((Boolean) pairM7975a.first).booleanValue();
            long jLongValue = ((Long) pairM7975a.second).longValue();
            if (zBooleanValue) {
                this.f10165f = true;
                if (jLongValue <= 0) {
                    jLongValue = 0;
                }
                if (jLongValue <= 0 && c5273lM15749a.m15727k() == 2 && (customBannerAdapter = this.f10163d) != null) {
                    C4652bx unitGroupInfo = customBannerAdapter.getUnitGroupInfo();
                    jLongValue = unitGroupInfo != null ? unitGroupInfo.m9647aM() : 0L;
                }
                if (jLongValue <= 0) {
                    jLongValue = c5273lM15749a.m15667an();
                }
                if (jLongValue <= 2000) {
                    jLongValue = 2000;
                }
                C5128c c5128c = new C5128c(jLongValue, this.f10164e, (byte) 0);
                this.f10162c = c5128c;
                c5128c.m13891a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m7163d() {
        WeakReference<InterfaceC4407c> weakReference = this.f10161b;
        InterfaceC4407c interfaceC4407c = weakReference != null ? weakReference.get() : null;
        if (interfaceC4407c != null) {
            interfaceC4407c.timeUpRefreshView();
        } else {
            m7168c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7164a(CustomBannerAdapter customBannerAdapter) {
        this.f10163d = customBannerAdapter;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m7168c() {
        try {
            C5128c c5128c = this.f10162c;
            if (c5128c != null) {
                c5128c.m13892b();
            }
            this.f10162c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m7162b(C4418a c4418a) {
        WeakReference<InterfaceC4407c> weakReference = c4418a.f10161b;
        InterfaceC4407c interfaceC4407c = weakReference != null ? weakReference.get() : null;
        if (interfaceC4407c != null) {
            interfaceC4407c.timeUpRefreshView();
        } else {
            c4418a.m7168c();
        }
    }
}
