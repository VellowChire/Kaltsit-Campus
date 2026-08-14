package com.byazt.p613qr;

import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.qr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1207, 15})
public class C9653t {

    /* JADX INFO: renamed from: vf */
    public static volatile Context f43315vf;

    /* JADX INFO: renamed from: vf */
    public static void m46174vf(Context context) {
        if (f43315vf == null && context != null) {
            f43315vf = context.getApplicationContext();
        }
    }

    public static Context getContext() {
        return f43315vf;
    }
}
