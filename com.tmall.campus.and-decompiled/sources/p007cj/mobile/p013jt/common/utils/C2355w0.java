package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import p007cj.mobile.p013jt.common.cryptor.C2148d;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2186a;
import p007cj.mobile.p013jt.common.oaid.helper.C2194e;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2355w0 implements InterfaceC2186a {

    /* JADX INFO: renamed from: a */
    public final Context f3343a;

    public C2355w0(Context context) {
        this.f3343a = context;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2186a
    /* JADX INFO: renamed from: a */
    public final void mo1367a(String str) {
        boolean z = C2310e1.m1476a(str) || "00000000-0000-0000-0000-000000000000".equals(str);
        StringBuilder sb = new StringBuilder("OAID acquisition successful: ");
        sb.append(!z);
        C2168a.m1335a(sb.toString());
        if (z) {
            m1550a();
        } else if (!C2310e1.m1476a(str)) {
            Context context = this.f3343a;
            String strM1316b = C2148d.m1316b(str);
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("jutui_sp", 0).edit();
            editorEdit.putString("last_oaid_encode", strM1316b);
            editorEdit.commit();
            Context context2 = this.f3343a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit2 = context2.getSharedPreferences("jutui_sp", 0).edit();
            editorEdit2.putLong("last_check_oaid", jCurrentTimeMillis);
            editorEdit2.commit();
            C2168a.m1335a("OAID cached successfully");
        }
        C2357x0.m1557a(this.f3343a);
    }

    /* JADX INFO: renamed from: a */
    public final void m1550a() {
        try {
            new C2194e(new C2353v0(this)).m1384a(this.f3343a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2186a
    /* JADX INFO: renamed from: a */
    public final void mo1366a(Exception exc) {
        C2168a.m1338b("OAID acquisition failed: " + exc.getMessage());
        m1550a();
        C2357x0.m1557a(this.f3343a);
    }
}
