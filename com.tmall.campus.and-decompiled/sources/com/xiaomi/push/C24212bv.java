package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24224ch;
import com.xiaomi.push.service.C24457ar;
import com.xiaomi.push.service.C24482bp;

/* JADX INFO: renamed from: com.xiaomi.push.bv */
/* JADX INFO: loaded from: classes8.dex */
public class C24212bv {

    /* JADX INFO: renamed from: a */
    public static volatile C24212bv f76173a;

    /* JADX INFO: renamed from: a */
    public Context f76174a;

    /* JADX INFO: renamed from: e */
    public String f76182e;

    /* JADX INFO: renamed from: f */
    public String f76183f;

    /* JADX INFO: renamed from: a */
    public final String f76176a = "push_stat_sp";

    /* JADX INFO: renamed from: b */
    public final String f76178b = "upload_time";

    /* JADX INFO: renamed from: c */
    public final String f76180c = "delete_time";

    /* JADX INFO: renamed from: d */
    public final String f76181d = "check_time";

    /* JADX INFO: renamed from: a */
    public C24173aj.a f76175a = new C24213bw(this);

    /* JADX INFO: renamed from: b */
    public C24173aj.a f76177b = new C24214bx(this);

    /* JADX INFO: renamed from: c */
    public C24173aj.a f76179c = new C24215by(this);

    public C24212bv(Context context) {
        this.f76174a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24212bv m84222a(Context context) {
        if (f76173a == null) {
            synchronized (C24212bv.class) {
                try {
                    if (f76173a == null) {
                        f76173a = new C24212bv(context);
                    }
                } finally {
                }
            }
        }
        return f76173a;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC24226cl m84223a(C24212bv c24212bv) {
        c24212bv.getClass();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m84226a() {
        return this.f76182e;
    }

    /* JADX INFO: renamed from: a */
    public void m84227a(C24224ch.a aVar) {
        C24224ch.m84294a(this.f76174a).m84297a(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m84228a(C24355hj c24355hj) {
        if (m84231a() && C24482bp.m86208a(c24355hj.m85175e())) {
            m84227a(C24222ce.m84292a(this.f76174a, m84234c(), c24355hj));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84229a(String str) {
        if (m84231a() && !TextUtils.isEmpty(str)) {
            m84228a(C24227cm.m84305a(this.f76174a, str));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84230a(String str, String str2, Boolean bool) {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m84231a() {
        return C24457ar.m86099a(this.f76174a).m86107a(EnumC24356hk.StatDataSwitch.m85185a(), true);
    }

    /* JADX INFO: renamed from: b */
    public String m84232b() {
        return this.f76183f;
    }

    /* JADX INFO: renamed from: b */
    public final void m84233b(String str) {
        SharedPreferences.Editor editorEdit = this.f76174a.getSharedPreferences("push_stat_sp", 0).edit();
        editorEdit.putLong(str, System.currentTimeMillis());
        C24421r.m85873a(editorEdit);
    }

    /* JADX INFO: renamed from: c */
    public final String m84234c() {
        return this.f76174a.getDatabasePath(C24216bz.f76188a).getAbsolutePath();
    }
}
