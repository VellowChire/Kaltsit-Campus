package com.octopus.p1218ad.internal.p1261d.p1262a;

import android.text.TextUtils;
import com.octopus.p1218ad.internal.p1261d.C17281q;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.a.f */
/* JADX INFO: compiled from: Md5FileNameGenerator.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17260f implements InterfaceC17257c {
    @Override // com.octopus.p1218ad.internal.p1261d.p1262a.InterfaceC17257c
    /* JADX INFO: renamed from: a */
    public String mo75207a(String str) {
        String strM75221b = m75221b(str);
        String strM75317d = C17281q.m75317d(str);
        if (TextUtils.isEmpty(strM75221b)) {
            return strM75317d;
        }
        return strM75317d + "." + strM75221b;
    }

    /* JADX INFO: renamed from: b */
    private String m75221b(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || iLastIndexOf + 6 <= str.length()) ? "" : str.substring(iLastIndexOf + 1, str.length());
    }
}
