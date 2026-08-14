package p007cj.mobile.p013jt.common.task;

import com.baidu.mobads.sdk.internal.C5707an;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import java.util.ArrayList;
import p007cj.mobile.p013jt.common.cryptor.C2145a;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.AbstractC2169a;
import p007cj.mobile.p013jt.common.net.C2174f;
import p007cj.mobile.p013jt.common.net.C2175g;
import p007cj.mobile.p013jt.common.net.EnumC2170b;
import p007cj.mobile.p013jt.common.net.InterfaceC2180l;
import p007cj.mobile.p013jt.common.utils.C2326k;
import p007cj.mobile.p013jt.core.modle.C2502u;

/* JADX INFO: renamed from: cj.mobile.jt.common.task.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2276a extends AbstractC2280e {
    public C2276a(InterfaceC2281f interfaceC2281f, C2502u c2502u) {
        super(interfaceC2281f);
        this.f3184f = c2502u;
    }

    @Override // p007cj.mobile.p013jt.common.net.C2179k
    /* JADX INFO: renamed from: a */
    public final InterfaceC2180l mo1356a() {
        try {
            String strM1312b = C2145a.m1312b(m1451a(this.f3182d));
            C2174f c2174f = new C2174f(C2145a.m1311a("KjSdIUCzGW6Dh4RyOhhrAzTh-iSdWg59Tp7mYZvgKXg") + "/ad/request");
            this.f3074a = c2174f;
            EnumC2170b enumC2170b = EnumC2170b.TEXT;
            c2174f.m1349a("Content-Type", C5707an.f21066e);
            ((AbstractC2169a) this.f3074a).m1349a(MUSConnectionModule.NAME, "Keep-Alive");
            ((AbstractC2169a) this.f3074a).m1349a("Charset", "UTF-8");
            C2174f c2174f2 = (C2174f) this.f3074a;
            if (strM1312b == null) {
                c2174f2.getClass();
            } else if (!c2174f2.f3057b.containsKey(enumC2170b) || c2174f2.f3057b.get(enumC2170b) == null || !c2174f2.f3057b.get(enumC2170b).equals(strM1312b)) {
                c2174f2.f3057b.put(enumC2170b, strM1312b);
            }
            this.f3184f.f3784b = System.currentTimeMillis();
            return this.f3074a;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p007cj.mobile.p013jt.common.task.AbstractC2280e
    /* JADX INFO: renamed from: b */
    public final boolean mo1441b(C2175g c2175g) {
        C2326k.f3291a = System.currentTimeMillis();
        try {
            this.f3184f.f3784b = System.currentTimeMillis() - this.f3184f.f3784b;
            C2168a.m1335a("load ad from net, use time is ==> " + this.f3184f.f3784b);
            if (m1453a(c2175g)) {
                return false;
            }
            this.f3184f.m1704a(C2145a.m1311a(new String(c2175g.f3066b)));
            ArrayList arrayList = this.f3184f.f3786d;
            if (arrayList == null || arrayList.size() == 0) {
                ((C2279d) this.f3075b).m1446a(this, 7);
                return false;
            }
            C2326k.f3292b = System.currentTimeMillis();
            C2168a.m1335a("response parse duration = " + (C2326k.f3292b - C2326k.f3291a));
            return true;
        } catch (Exception unused) {
            ((C2279d) this.f3075b).m1446a(this, 3);
            return false;
        } finally {
            C2326k.f3292b = System.currentTimeMillis();
            C2168a.m1335a("response parse duration = " + (C2326k.f3292b - C2326k.f3291a));
        }
        C2326k.f3292b = System.currentTimeMillis();
        C2168a.m1335a("response parse duration = " + (C2326k.f3292b - C2326k.f3291a));
    }
}
