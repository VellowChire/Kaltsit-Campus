package com.byazt.p534mz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7891dt;
import com.byazt.p420hs.C8155a;
import com.byazt.p548no.C9193dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p809zf.C11066vf;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.mz.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1217, 63})
public class C9039a {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C9039a f40179vf;

    /* JADX INFO: renamed from: a */
    public Context f40180a;

    /* JADX INFO: renamed from: t */
    public final C11066vf f40181t;

    /* JADX INFO: renamed from: vf */
    public static C9039a m42502vf() {
        if (f40179vf == null) {
            synchronized (C9039a.class) {
                try {
                    if (f40179vf == null) {
                        f40179vf = new C9039a(C8155a.getContext());
                    }
                } finally {
                }
            }
        }
        return f40179vf;
    }

    private C9039a(Context context) {
        Map<String, Object> map;
        this.f40180a = context == null ? C8155a.getContext() : context.getApplicationContext();
        C11066vf.vf vfVar = new C11066vf.vf();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C11066vf.vf vfVarM54008vf = vfVar.m54005vf(10000L, timeUnit).m54003a(10000L, timeUnit).m54004t(10000L, timeUnit).m54008vf(true);
        if (C9193dt.m43270vf() && (map = C9193dt.f40876vf) != null) {
            Object obj = map.get("case_id");
            if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
                vfVarM54008vf.m54006vf(new C9193dt.vf());
            }
        }
        C11066vf c11066vfM54009vf = vfVarM54008vf.m54009vf();
        this.f40181t = c11066vfM54009vf;
        AbstractC7891dt abstractC7891dtMo34935vf = c11066vfM54009vf.m53998w().mo34935vf();
        if (abstractC7891dtMo34935vf != null) {
            abstractC7891dtMo34935vf.mo34903vf(16);
        }
    }

    /* JADX INFO: renamed from: a */
    public C11066vf m42503a() {
        return this.f40181t;
    }
}
