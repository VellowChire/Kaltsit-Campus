package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C3956fr;
import com.amap.api.col.p0933l.C3991gz;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.gy */
/* JADX INFO: compiled from: MsgProcessorDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3990gy {

    /* JADX INFO: renamed from: a */
    public Context f7143a;

    /* JADX INFO: renamed from: b */
    public C3956fr f7144b;

    /* JADX INFO: renamed from: c */
    public boolean f7145c = true;

    /* JADX INFO: renamed from: d */
    public String f7146d = "40C27E38DCAD404B5465362914090908";

    /* JADX INFO: renamed from: e */
    public C3994hb f7147e = new C3994hb("40C27E38DCAD404B5465362914090908");

    /* JADX INFO: renamed from: a */
    public final void m4813a(Context context, boolean z, String str, String str2, String str3, String[] strArr) {
        try {
            C3956fr c3956frM4521a = new C3956fr.a(str, str2, str).m4520a(strArr).m4519a(str3).m4521a();
            if (context != null) {
                Context applicationContext = context.getApplicationContext();
                this.f7143a = applicationContext;
                this.f7144b = c3956frM4521a;
                this.f7145c = z;
                this.f7147e.m4862a(applicationContext, c3956frM4521a);
            }
        } catch (C3944ff unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4814a(String str, String str2) {
        List<C3956fr> listM4861a = this.f7147e.m4861a(this.f7143a);
        C3991gz c3991gz = C3991gz.a.f7148a;
        C3991gz.m4816a(this.f7143a, str, str2, listM4861a, this.f7145c, this.f7144b);
    }
}
