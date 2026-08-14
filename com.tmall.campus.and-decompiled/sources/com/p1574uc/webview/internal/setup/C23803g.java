package com.p1574uc.webview.internal.setup;

import android.text.TextUtils;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.internal.setup.component.C23795y;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.g */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23803g {

    /* JADX INFO: renamed from: a */
    private static final String[] f74664a = {"未知", "小核", "大核", "旧小核", "旧大核"};

    /* JADX INFO: renamed from: a */
    public static int m82120a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        int iM82063b = C23795y.m82063b(str, str2);
        if (iM82063b == 0) {
            return 0;
        }
        if (iM82063b > 0) {
            return 1;
        }
        return str.endsWith(".0") ? 2 : 3;
    }

    /* JADX INFO: renamed from: a */
    public static String m82121a(int i) {
        return f74664a[i + 1];
    }

    /* JADX INFO: renamed from: a */
    public static int m82119a(ICoreVersion iCoreVersion) {
        return m82120a(iCoreVersion == null ? null : iCoreVersion.version(), "5.18.9.0");
    }
}
