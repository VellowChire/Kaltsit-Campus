package com.byazt.p343ed;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ed.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 938, 63})
public abstract class AbstractC7621a {

    /* JADX INFO: renamed from: a */
    public Context f32455a;

    /* JADX INFO: renamed from: vf */
    public C7622dt f32456vf;

    public AbstractC7621a(Context context, String str) {
        try {
            this.f32455a = context == null ? C9390c.getContext() : context.getApplicationContext();
            if (this.f32456vf == null) {
                this.f32456vf = new C7622dt(this.f32455a, str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7622dt m33000vf() {
        return this.f32456vf;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m32999vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.hashCode();
        switch (str) {
            case "dpl_status_record":
            case "union_meta_cache":
            case "union_tmax_record":
            case "sdk_launch":
            case "meta_req_record_v1":
                return true;
            default:
                return false;
        }
    }
}
