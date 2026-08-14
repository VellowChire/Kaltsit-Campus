package p007cj.mobile.p013jt.common.task;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import java.util.HashMap;
import org.json.JSONException;
import p007cj.mobile.p013jt.common.cryptor.C2145a;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.AbstractC2169a;
import p007cj.mobile.p013jt.common.net.C2173e;
import p007cj.mobile.p013jt.common.net.C2175g;
import p007cj.mobile.p013jt.common.net.C2181m;
import p007cj.mobile.p013jt.common.net.InterfaceC2180l;
import p007cj.mobile.p013jt.common.utils.C2317h;
import p007cj.mobile.p013jt.common.utils.C2326k;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.modle.C2464e0;
import p007cj.mobile.p013jt.core.modle.C2466f0;

/* JADX INFO: renamed from: cj.mobile.jt.common.task.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2277b extends AbstractC2280e {
    public C2277b(InterfaceC2281f interfaceC2281f) {
        super(interfaceC2281f);
    }

    @Override // p007cj.mobile.p013jt.common.net.C2179k
    /* JADX INFO: renamed from: a */
    public final InterfaceC2180l mo1356a() {
        if (C2317h.m1491a(JuTuiAdSdk.getAppContext()) == null) {
            return null;
        }
        try {
            String str = C2145a.m1311a("KjSdIUCzGW6Dh4RyOhhrAzTh-iSdWg59Tp7mYZvgKXg") + "/sdk/init";
            String strM1312b = C2145a.m1312b(C2181m.m1359a(C2181m.m1360a()));
            HashMap map = new HashMap();
            map.put("a", strM1312b);
            String strM1358a = C2181m.m1358a(str, map);
            C2326k.f3291a = System.currentTimeMillis();
            C2173e c2173e = new C2173e(strM1358a);
            this.f3074a = c2173e;
            c2173e.m1349a(MUSConnectionModule.NAME, "Keep-Alive");
            ((AbstractC2169a) this.f3074a).m1349a("Charset", "UTF-8");
            return this.f3074a;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p007cj.mobile.p013jt.common.task.AbstractC2280e
    /* JADX INFO: renamed from: b */
    public final boolean mo1441b(C2175g c2175g) {
        try {
            if (m1453a(c2175g)) {
                return false;
            }
            m1442a(C2145a.m1311a(new String(c2175g.f3066b)));
            C2326k.f3292b = System.currentTimeMillis();
            C2168a.m1335a("init task use duration = " + (C2326k.f3292b - C2326k.f3291a));
            return true;
        } catch (Exception unused) {
            ((C2279d) this.f3075b).m1446a(this, 3);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1442a(String str) {
        C2466f0 c2466f0FromJsonNew = C2466f0.fromJsonNew(str);
        if (c2466f0FromJsonNew != null) {
            C2464e0 c2464e0 = c2466f0FromJsonNew.f3675b;
            if (c2464e0 != null && c2466f0FromJsonNew.f3674a) {
                String[] strArr = c2464e0.f3672a;
                if (strArr == null || strArr.length <= 0) {
                    return;
                }
                Context appContext = JuTuiAdSdk.getAppContext();
                long j = c2464e0.f3673b;
                SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("jutui_sp", 0).edit();
                editorEdit.putLong("install_chk_inr", j);
                editorEdit.commit();
                C2317h.m1493a(strArr, c2464e0.f3673b);
                return;
            }
            throw new JSONException("server error code = " + c2466f0FromJsonNew.f3676c + "; desc " + c2466f0FromJsonNew.f3677d);
        }
        C2168a.m1335a("parse json exception");
        throw new JSONException("parse json exception");
    }
}
