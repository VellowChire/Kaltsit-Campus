package com.byazt.p780xx;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.aze.C7132fo;
import com.byazt.chz.C7347vf;
import com.byazt.fzn.C7939a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.xx.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 962, 16})
public class C10856vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C10856vf f49405vf;

    /* JADX INFO: renamed from: a */
    public C7939a f49406a;

    /* JADX INFO: renamed from: t */
    public SQLiteDatabase f49407t;

    private C10856vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10856vf m53007vf() {
        if (f49405vf == null) {
            synchronized (C10856vf.class) {
                try {
                    if (f49405vf == null) {
                        f49405vf = new C10856vf();
                    }
                } finally {
                }
            }
        }
        return f49405vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m53008vf(Context context) {
        try {
            this.f49407t = new C10855a(context).getWritableDatabase();
        } catch (Throwable th) {
            C7132fo.m29143a(th);
        }
        this.f49406a = new C7939a();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m53009vf(C7347vf c7347vf) {
        C7939a c7939a = this.f49406a;
        if (c7939a != null) {
            c7939a.insert(this.f49407t, c7347vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized boolean m53010vf(String str) {
        C7939a c7939a = this.f49406a;
        if (c7939a == null) {
            return false;
        }
        return c7939a.m35200vf(this.f49407t, str);
    }
}
