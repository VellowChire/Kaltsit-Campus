package com.smartdigimkt.p1419v;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17636i;
import com.smartdigimkt.p1321f.C17825g;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1379o3.InterfaceC18412b;
import com.smartdigimkt.p1411t3.C18966d;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.smartdigimkt.v.g0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C19060g0 implements InterfaceC18412b {

    /* JADX INFO: renamed from: a */
    public C18966d f70274a;

    /* JADX INFO: renamed from: b */
    public final Context f70275b = C19229g.m78213f().m78225d();

    /* JADX INFO: renamed from: a */
    public final void m77972a(AbstractC18074c abstractC18074c, String str, String str2, boolean z, C17825g c17825g, long j) {
        if (z) {
            if (AbstractC19070p.m77978b(this.f70275b, abstractC18074c)) {
                AbstractC19029h.m77934a(str, abstractC18074c.f66765a, str2, 12, (String) null, 0L, 0L, abstractC18074c, 0, j);
                return;
            } else {
                AbstractC19029h.m77934a(str, abstractC18074c.f66765a, str2, 13, (String) null, 0L, 0L, abstractC18074c, 0, 0L);
                return;
            }
        }
        AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
        if (abstractC18075d == null) {
            return;
        }
        int i = abstractC18075d.f66798B;
        int i2 = abstractC18075d.f66801C;
        if (i == 1) {
            C19056e0 c19056e0 = new C19056e0(this);
            this.f70274a = new C18966d(i2, new RunnableC19058f0(this, c19056e0, abstractC18074c, str, str2, j, c17825g));
            try {
                ((Application) this.f70275b).registerActivityLifecycleCallbacks(c19056e0);
                return;
            } catch (Exception unused) {
                AbstractC19029h.m77935a(AtomString.ATOM_Error, "Error, cannot registerActivityLifecycleCallbacks here!", C19229g.m78213f().m78227g(), "");
                return;
            }
        }
        if (i != 3) {
            return;
        }
        C19053d c19053dM77965a = C19053d.m77965a();
        C17636i c17636i = new C17636i(abstractC18074c, str2, str, c17825g, j);
        synchronized (c19053dM77965a) {
            if (TextUtils.isEmpty("1")) {
                return;
            }
            C19202e.m78157a().m78165c(new RunnableC19051c(c19053dM77965a, c17636i));
        }
    }
}
