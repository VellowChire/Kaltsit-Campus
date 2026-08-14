package com.p1574uc.webview.internal.setup.verify;

import android.text.TextUtils;
import com.p1574uc.webview.base.C23687a;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23815b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static boolean m82263a(File file, File file2, ClassLoader classLoader, boolean z, Object[] objArr) {
        long j;
        String str;
        int i;
        String string;
        char c;
        C23687a.b bVarM81531a;
        File file3 = file;
        char c2 = 1;
        if (file3 == null) {
            return true;
        }
        String[][] strArrM81480a = EnvInfo.m81480a(classLoader);
        int i2 = 2;
        if (strArrM81480a == null || strArrM81480a.length == 0) {
            m82262a(objArr, 2);
            ErrorCode.NATIVE_LIBRARIES_MISSING.report();
        }
        String name = file2 != null ? file2.getName() : null;
        int length = strArrM81480a.length;
        char c3 = 0;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < length) {
            String[] strArr = strArrM81480a[i3];
            if (strArr == null || strArr.length < i2) {
                boolean z3 = c3;
                Log.m81515d("Verifier.lib", "library is invalid");
                m82262a(objArr, 3);
                return z3;
            }
            String str2 = strArr[c3];
            if (!TextUtils.isEmpty(name) && !name.equals(str2)) {
                Log.m81515d("Verifier.lib", "ingore " + str2 + ", target:" + name);
                str = name;
                i = length;
                c = c3;
            } else {
                try {
                    j = Long.parseLong(strArr[c2]);
                } catch (Exception unused) {
                    j = 0;
                }
                int intValue = GlobalSettings.getIntValue(161);
                if (intValue < i2 || intValue > strArr.length) {
                    Log.m81521w("Verifier.lib", "invalid algorithm " + intValue + ", use md5 by default");
                    intValue = i2;
                }
                File file4 = new File(file3, str2);
                String str3 = strArr[intValue];
                char c4 = file4.length() == j ? (char) 1 : c3;
                StringBuilder sb = new StringBuilder("size ");
                String str4 = AtomString.ATOM_ok;
                if (c4 != 0) {
                    str = name;
                    i = length;
                    string = AtomString.ATOM_ok;
                } else {
                    StringBuilder sb2 = new StringBuilder("failed, real:");
                    str = name;
                    i = length;
                    sb2.append(file4.length());
                    sb2.append(", expect:");
                    sb2.append(j);
                    string = sb2.toString();
                }
                sb.append(string);
                sb.append(", [");
                sb.append(file4.getAbsolutePath());
                sb.append("]");
                Log.m81521w("Verifier.lib", sb.toString());
                if (c4 == 0) {
                    m82262a(objArr, 4);
                }
                if (c4 != 0 && !z) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (intValue == 2) {
                        bVarM81531a = C23687a.b.m81531a();
                    } else if (intValue != 4) {
                        bVarM81531a = C23687a.b.m81532b();
                    } else {
                        bVarM81531a = new C23687a.b("SHA-256", "%064x");
                    }
                    bVarM81531a.f74059b = file4;
                    String strM81535c = bVarM81531a.m81535c();
                    char c5 = (TextUtils.isEmpty(strM81535c) || !strM81535c.equals(str3)) ? (char) 0 : (char) 1;
                    StringBuilder sb3 = new StringBuilder("content ");
                    if (c5 == 0) {
                        str4 = "failed, real:" + strM81535c + ", expect:" + str3;
                    }
                    sb3.append(str4);
                    sb3.append(", cost:");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb3.append(", [");
                    sb3.append(file4.getAbsolutePath());
                    sb3.append("]");
                    Log.m81521w("Verifier.lib", sb3.toString());
                    if (c5 == 0) {
                        m82262a(objArr, 5);
                    }
                    c4 = c5;
                }
                c = 0;
                if (c4 == 0) {
                    return false;
                }
                z2 = true;
            }
            i3++;
            c3 = c;
            name = str;
            length = i;
            c2 = 1;
            i2 = 2;
            file3 = file;
        }
        String str5 = name;
        boolean z4 = c3;
        if (z2) {
            return true;
        }
        Log.m81521w("Verifier.lib", "no verification for ".concat(String.valueOf(str5)));
        m82262a(objArr, 6);
        return z4;
    }

    /* JADX INFO: renamed from: a */
    private static void m82262a(Object[] objArr, int i) {
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        objArr[0] = Integer.valueOf(i);
    }
}
