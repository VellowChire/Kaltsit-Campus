package com.byazt.p595pw;

import android.annotation.SuppressLint;
import android.content.Context;
import com.byazt.cxp.C7463t;
import com.byazt.p271az.C7123xj;
import com.byazt.p378fv.AbstractC7891dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9532vf;
import com.byazt.p638rt.C9843vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p773xp.C10813vf;
import com.byazt.p809zf.C11066vf;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.pw.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 34, 73})
public class C9530i {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C9530i f42805vf;

    /* JADX INFO: renamed from: a */
    public Context f42806a;

    /* JADX INFO: renamed from: dt */
    public final C11066vf f42807dt;

    /* JADX INFO: renamed from: t */
    public C9843vf f42808t;

    /* JADX INFO: renamed from: vf */
    public static C9530i m45672vf() {
        if (f42805vf == null) {
            synchronized (C9530i.class) {
                try {
                    if (f42805vf == null) {
                        C10813vf.m52863vf().m52865vf(C7463t.m31802vf().m31820w() != 2);
                        f42805vf = new C9530i(C9390c.getContext());
                    }
                } finally {
                }
            }
        }
        return f42805vf;
    }

    private C9530i(Context context) {
        this.f42806a = context == null ? C9390c.getContext() : context.getApplicationContext();
        C11066vf.vf vfVar = new C11066vf.vf();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C11066vf c11066vfM54009vf = vfVar.m54005vf(10000L, timeUnit).m54003a(10000L, timeUnit).m54004t(10000L, timeUnit).m54006vf(new C9532vf.vf()).m54007vf(C7123xj.m29001vf()).m54006vf(C7123xj.m28990a()).m54008vf(true).m54009vf();
        this.f42807dt = c11066vfM54009vf;
        AbstractC7891dt abstractC7891dtMo34935vf = c11066vfM54009vf.m53998w().mo34935vf();
        if (abstractC7891dtMo34935vf != null) {
            abstractC7891dtMo34935vf.mo34903vf(32);
            abstractC7891dtMo34935vf.mo34901a(C7463t.m31802vf().m31813i());
        }
    }

    /* JADX INFO: renamed from: a */
    public C11066vf m45673a() {
        return this.f42807dt;
    }

    /* JADX INFO: renamed from: t */
    public C9843vf m45674t() {
        m45671dt();
        return this.f42808t;
    }

    /* JADX INFO: renamed from: dt */
    private void m45671dt() {
        if (this.f42808t == null) {
            this.f42808t = new C9843vf();
        }
    }
}
