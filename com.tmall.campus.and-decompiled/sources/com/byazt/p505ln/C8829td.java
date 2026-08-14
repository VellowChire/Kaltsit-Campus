package com.byazt.p505ln;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ln.td */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 84})
public class C8829td {

    /* JADX INFO: renamed from: vf */
    public static volatile String f39200vf;

    /* JADX INFO: renamed from: vf */
    public static String m41153vf() {
        if (!TextUtils.isEmpty(f39200vf)) {
            return f39200vf;
        }
        String str = Build.MODEL;
        f39200vf = str;
        return str;
    }
}
