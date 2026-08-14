package com.smartdigimkt.p1292a5;

import android.text.TextUtils;
import com.smartdigimkt.p1411t3.C18966d;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1430w4.C19185e;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.a5.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17495e {

    /* JADX INFO: renamed from: a */
    public String f65033a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f65034b;

    /* JADX INFO: renamed from: c */
    public C18966d f65035c;

    /* JADX INFO: renamed from: e */
    public boolean f65037e = false;

    /* JADX INFO: renamed from: d */
    public final RunnableC17494d f65036d = new RunnableC17494d(this);

    public C17495e(InterfaceC17497g interfaceC17497g) {
        this.f65034b = new WeakReference(interfaceC17497g);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76490a() {
        try {
            C18966d c18966d = this.f65035c;
            if (c18966d != null) {
                c18966d.m77885c();
            }
            this.f65035c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m76491b() {
        try {
            if (TextUtils.isEmpty(this.f65033a)) {
                return;
            }
            C19185e c19185eM78071a = C19120m.m78070a().m78071a(this.f65033a);
            if (this.f65035c != null) {
                m76490a();
            }
            if (c19185eM78071a != null && c19185eM78071a.f70715n == 1) {
                this.f65037e = true;
                long j = c19185eM78071a.f70716o;
                if (j <= 2000) {
                    j = 2000;
                }
                C18966d c18966d = new C18966d(j, this.f65036d);
                this.f65035c = c18966d;
                c18966d.m77884b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
