package com.byazt.p505ln;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.ln.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 120})
public final class C8821mj {
    /* JADX INFO: renamed from: vf */
    public static File m41059vf(Context context, boolean z, String str) {
        File fileM42946vf;
        if (context == null || (fileM42946vf = C9151a.m42946vf(context)) == null) {
            return null;
        }
        if (!z || TextUtils.isEmpty(str)) {
            return fileM42946vf;
        }
        return new File(fileM42946vf.getParent(), fileM42946vf.getName() + "_" + str);
    }

    /* JADX INFO: renamed from: a */
    public static File m41055a(Context context, boolean z, String str) {
        File fileM42943a;
        if (context == null || (fileM42943a = C9151a.m42943a(context)) == null) {
            return null;
        }
        if (!z || TextUtils.isEmpty(str)) {
            return fileM42943a;
        }
        return new File(fileM42943a.getParent(), fileM42943a.getName() + "_" + str);
    }

    /* JADX INFO: renamed from: t */
    public static File m41057t(Context context, boolean z, String str) {
        return m41058vf(context, null, z, str);
    }

    /* JADX INFO: renamed from: vf */
    public static File m41058vf(Context context, String str, boolean z, String str2) {
        File fileM42947vf;
        if (context == null || (fileM42947vf = C9151a.m42947vf(context, str)) == null) {
            return null;
        }
        if (!z || TextUtils.isEmpty(str2)) {
            return fileM42947vf;
        }
        return new File(fileM42947vf.getParent(), fileM42947vf.getName() + "_" + str2);
    }

    /* JADX INFO: renamed from: dt */
    public static File m41056dt(Context context, boolean z, String str) {
        File fileM42945t;
        if (context == null || (fileM42945t = C9151a.m42945t(context)) == null) {
            return null;
        }
        if (!z || TextUtils.isEmpty(str)) {
            return fileM42945t;
        }
        return new File(fileM42945t.getParent(), fileM42945t.getName() + "_" + str);
    }
}
