package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import p007cj.mobile.p013jt.common.cryptor.C2148d;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.oaid.helper.InterfaceC2193d;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2353v0 implements InterfaceC2193d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2355w0 f3342a;

    public C2353v0(C2355w0 c2355w0) {
        this.f3342a = c2355w0;
    }

    /* JADX INFO: renamed from: a */
    public final void m1549a(String str) {
        this.f3342a.getClass();
        boolean z = C2310e1.m1476a(str) || "00000000-0000-0000-0000-000000000000".equals(str);
        StringBuilder sb = new StringBuilder("OAID get by cn successful ");
        sb.append(!z);
        C2168a.m1335a(sb.toString());
        if (z) {
            return;
        }
        C2355w0 c2355w0 = this.f3342a;
        c2355w0.getClass();
        if (C2310e1.m1476a(str)) {
            return;
        }
        Context context = c2355w0.f3343a;
        String strM1316b = C2148d.m1316b(str);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("jutui_sp", 0).edit();
        editorEdit.putString("last_oaid_encode", strM1316b);
        editorEdit.commit();
        Context context2 = c2355w0.f3343a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit2 = context2.getSharedPreferences("jutui_sp", 0).edit();
        editorEdit2.putLong("last_check_oaid", jCurrentTimeMillis);
        editorEdit2.commit();
        C2168a.m1335a("OAID cached successfully");
    }
}
