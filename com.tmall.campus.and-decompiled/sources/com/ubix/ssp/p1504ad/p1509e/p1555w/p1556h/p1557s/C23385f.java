package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s;

import android.text.TextUtils;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.C23376o;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.s.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23385f implements InterfaceC23382c {
    /* JADX INFO: renamed from: b */
    private String m80501b(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || iLastIndexOf + 6 <= str.length()) ? "" : str.substring(iLastIndexOf + 1, str.length());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.InterfaceC23382c
    /* JADX INFO: renamed from: a */
    public String mo80383a(String str) {
        String strM80501b = m80501b(str);
        String strM80477a = C23376o.m80477a(str);
        if (TextUtils.isEmpty(strM80501b)) {
            return strM80477a;
        }
        return strM80477a + "." + strM80501b;
    }
}
