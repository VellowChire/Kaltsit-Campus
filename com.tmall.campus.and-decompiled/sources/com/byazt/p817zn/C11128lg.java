package com.byazt.p817zn;

import android.text.TextUtils;
import com.byazt.p346eh.C7632vf;
import com.byazt.p575oy.C9389a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.zn.lg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 68})
public class C11128lg {

    /* JADX INFO: renamed from: a */
    public static String f51028a;

    /* JADX INFO: renamed from: vf */
    public static volatile String f51029vf;

    /* JADX INFO: renamed from: vf */
    public static void m54408vf(String str) {
        if (C7632vf.m33062vf() != null) {
            C7632vf.m33062vf().m33067vf(str);
        }
        if (TextUtils.isEmpty(str) || str.equals(f51029vf)) {
            return;
        }
        C9389a.m44356vf().put("did", str);
        f51029vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54407vf() {
        if (!TextUtils.isEmpty(f51029vf)) {
            return f51029vf;
        }
        String str = C9389a.m44356vf().get("did", f51028a);
        f51029vf = str;
        return str;
    }
}
