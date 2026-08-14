package com.byazt.p505ln;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ln.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 86})
public class C8830tn {
    /* JADX INFO: renamed from: vf */
    public static void m41155vf(Object obj, String str) {
        if (obj == null) {
            m41154a(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41157vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            m41154a(str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41158vf(boolean z, String str) {
        if (z) {
            return;
        }
        m41154a(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m41156vf(String str) {
        m41154a(str);
    }

    /* JADX INFO: renamed from: a */
    private static void m41154a(String str) {
        throw new IllegalArgumentException(str);
    }
}
