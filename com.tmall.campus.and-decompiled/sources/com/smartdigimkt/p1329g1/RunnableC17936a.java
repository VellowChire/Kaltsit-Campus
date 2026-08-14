package com.smartdigimkt.p1329g1;

import android.text.TextUtils;
import com.smartdigimkt.p1297b3.AbstractC17545l;
import com.smartdigimkt.p1323f1.C17851e;
import com.smartdigimkt.p1323f1.C17853g;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1368m4.C18245c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.g1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17936a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18016a f66418a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18147b f66419b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17853g f66420c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC17943h f66421d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C17944i f66422e;

    public RunnableC17936a(C17944i c17944i, C18016a c18016a, C18147b c18147b, C17853g c17853g, C17851e c17851e) {
        this.f66422e = c17944i;
        this.f66418a = c18016a;
        this.f66419b = c18147b;
        this.f66420c = c17853g;
        this.f66421d = c17851e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18073b c18073bM76511a;
        C17944i c17944i = this.f66422e;
        C18016a c18016a = this.f66418a;
        C18147b c18147b = this.f66419b;
        C17853g c17853g = this.f66420c;
        InterfaceC17943h interfaceC17943h = this.f66421d;
        c17944i.getClass();
        C18073b c18073bM76925a = null;
        if (c18147b != null) {
            if (TextUtils.isEmpty(c18147b.f67473x)) {
                c18073bM76511a = null;
            } else {
                JSONObject jSONObject = c18147b.f67461Q;
                if (jSONObject == null) {
                    jSONObject = new JSONObject(c18147b.f67473x);
                }
                c18073bM76511a = AbstractC17545l.m76511a(c18016a.f66596i, jSONObject, c18147b.f67473x, c18016a.f66597j, false);
                try {
                    c18073bM76511a.f67014s0 = c18016a.f66601n;
                } catch (Throwable unused) {
                }
            }
            if (c18073bM76511a != null) {
                try {
                    c17944i.m76927a(c18073bM76511a, c18016a);
                    c18073bM76925a = c18073bM76511a;
                } catch (Throwable unused2) {
                }
            } else {
                c18073bM76925a = c18073bM76511a;
            }
        }
        if (c18073bM76925a == null) {
            try {
                c18073bM76925a = c17944i.m76925a(c18016a);
            } catch (Throwable unused3) {
            }
        }
        if (c18073bM76925a == null) {
            new C18245c(c18016a).mo76528a(0, (InterfaceC18021b) new C17937b(c17944i, c18016a, interfaceC17943h, c17853g));
            return;
        }
        if (interfaceC17943h != null) {
            interfaceC17943h.mo76828b(c18073bM76925a);
        }
        c17944i.m76928a(c18073bM76925a, c18016a, c17853g, interfaceC17943h);
    }
}
