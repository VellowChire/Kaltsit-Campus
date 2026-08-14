package com.smartdigimkt.p1323f1;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1297b3.RunnableC17536c;
import com.smartdigimkt.p1327g.AbstractC17895u;
import com.smartdigimkt.p1329g1.C17944i;
import com.smartdigimkt.p1335h1.C18006c;
import com.smartdigimkt.p1335h1.InterfaceC18008e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.smartdigimkt.f1.f */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17852f {

    /* JADX INFO: renamed from: b */
    public final Context f66027b;

    /* JADX INFO: renamed from: c */
    public final C18016a f66028c;

    /* JADX INFO: renamed from: d */
    public C17853g f66029d;

    /* JADX INFO: renamed from: e */
    public C18073b f66030e;

    /* JADX INFO: renamed from: f */
    public C18180q f66031f;

    /* JADX INFO: renamed from: h */
    public Map f66033h;

    /* JADX INFO: renamed from: i */
    public InterfaceC18008e f66034i;

    /* JADX INFO: renamed from: j */
    public final C19186f f66035j;

    /* JADX INFO: renamed from: k */
    public final C18147b f66036k;

    /* JADX INFO: renamed from: l */
    public C18238a f66037l;

    /* JADX INFO: renamed from: g */
    public boolean f66032g = false;

    /* JADX INFO: renamed from: m */
    public final AtomicBoolean f66038m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final int f66026a = 1;

    public AbstractC17852f(Context context, C18016a c18016a, C19186f c19186f) {
        this.f66027b = context.getApplicationContext();
        this.f66028c = c18016a;
        this.f66035j = c19186f;
        this.f66036k = c19186f.f70731a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76829a(int i) {
        return i == -1;
    }

    /* JADX INFO: renamed from: a */
    public void mo76830a(C17853g c17853g) {
        this.f66029d = c17853g;
    }

    /* JADX INFO: renamed from: b */
    public final int m76831b() {
        if (AbstractC17895u.m76859a(this.f66026a) != 0) {
            return 3;
        }
        if (this.f66030e == null) {
            C19202e.m78157a().getClass();
            if (C19202e.m78158b()) {
                return 0;
            }
            this.f66030e = C17944i.m76924a(this.f66027b).m76925a(this.f66028c);
        }
        C18073b c18073b = this.f66030e;
        if (c18073b == null) {
            return 0;
        }
        if (c18073b.m77164k()) {
            return 1;
        }
        if (this.f66034i == null) {
            C18073b c18073b2 = this.f66030e;
            this.f66034i = !TextUtils.isEmpty(c18073b2.f66736u0) ? null : new C18006c(c18073b2, this.f66028c);
        }
        if (this.f66038m.get()) {
            return 2;
        }
        if (this.f66032g) {
            return -1;
        }
        InterfaceC18008e interfaceC18008e = this.f66034i;
        if (interfaceC18008e == null || !interfaceC18008e.isAdReady()) {
            return 3;
        }
        this.f66032g = true;
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final void m76832c() {
        C18147b c18147b;
        if (!this.f66038m.compareAndSet(false, true) || (c18147b = this.f66036k) == null || TextUtils.isEmpty(c18147b.f67437e)) {
            return;
        }
        C17539f c17539fM76507a = C17539f.m76507a();
        Context contextM78225d = C19229g.m78213f().m78225d();
        String str = this.f66036k.f67437e;
        c17539fM76507a.getClass();
        C19202e.m78157a().m78165c(new RunnableC17536c(c17539fM76507a, contextM78225d, str));
    }

    /* JADX INFO: renamed from: a */
    public void mo76825a() {
        InterfaceC18008e interfaceC18008e = this.f66034i;
        if (interfaceC18008e != null) {
            interfaceC18008e.destroy();
        }
    }
}
