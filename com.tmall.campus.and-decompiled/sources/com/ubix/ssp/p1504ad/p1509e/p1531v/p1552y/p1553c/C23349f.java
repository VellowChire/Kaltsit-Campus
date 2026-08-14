package com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.p1553c;

import android.text.TextUtils;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.AbstractC23343b;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.y.c.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23349f extends AbstractC23343b {
    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.AbstractC23343b
    /* JADX INFO: renamed from: a */
    public String mo80310a() {
        return "MagicOS";
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y.AbstractC23343b
    /* JADX INFO: renamed from: b */
    public String mo80311b() {
        String strM80309a = AbstractC23343b.m80309a("ro.honor.build.display.id", "");
        if (TextUtils.isEmpty(strM80309a)) {
            strM80309a = AbstractC23343b.m80309a("ro.build.ver.physical", "");
        }
        return TextUtils.isEmpty(strM80309a) ? AbstractC23343b.m80309a("ro.build.display.id", "") : strM80309a;
    }
}
