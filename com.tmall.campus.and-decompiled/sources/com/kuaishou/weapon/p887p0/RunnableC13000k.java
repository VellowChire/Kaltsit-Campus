package com.kuaishou.weapon.p887p0;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.k */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC13000k<T> implements Runnable {

    /* JADX INFO: renamed from: a */
    private String f54656a;

    /* JADX INFO: renamed from: b */
    private JSONObject f54657b;

    /* JADX INFO: renamed from: c */
    private InterfaceC12998j f54658c;

    /* JADX INFO: renamed from: d */
    private Context f54659d;

    /* JADX INFO: renamed from: e */
    private String f54660e;

    /* JADX INFO: renamed from: f */
    private String f54661f;

    public RunnableC13000k(Context context, String str, String str2, String str3, JSONObject jSONObject, InterfaceC12998j interfaceC12998j) {
        this.f54659d = context;
        this.f54656a = str3;
        this.f54657b = jSONObject;
        this.f54658c = interfaceC12998j;
        this.f54660e = str;
        this.f54661f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C13001l c13001lM58629a = C13001l.m58629a(this.f54659d);
            C13002m c13002m = new C13002m(this.f54656a, this.f54657b);
            c13002m.m58641a(this.f54660e);
            c13002m.m58643b(this.f54661f);
            c13001lM58629a.m58639b(c13002m, new InterfaceC12998j() { // from class: com.kuaishou.weapon.p0.k.1
                @Override // com.kuaishou.weapon.p887p0.InterfaceC12998j
                /* JADX INFO: renamed from: a */
                public void mo58388a(String str) {
                    C12993e.m58578c("WeaponHttpTask sendLog response: --- " + str);
                    if (RunnableC13000k.this.f54658c != null) {
                        RunnableC13000k.this.f54658c.mo58388a(str);
                    }
                }

                @Override // com.kuaishou.weapon.p887p0.InterfaceC12998j
                /* JADX INFO: renamed from: b */
                public void mo58389b(String str) {
                    C12993e.m58578c("WeaponHttpTask sendLog errorMsg: --- " + str);
                    if (RunnableC13000k.this.f54658c != null) {
                        RunnableC13000k.this.f54658c.mo58389b(str);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
