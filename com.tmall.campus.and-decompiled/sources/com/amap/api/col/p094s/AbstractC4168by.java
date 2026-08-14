package com.amap.api.col.p094s;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.s.by */
/* JADX INFO: compiled from: IPV6Request.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4168by extends AbstractC4218du {
    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: a */
    public String mo5979a() {
        if (TextUtils.isEmpty(mo5711h())) {
            return mo5711h();
        }
        String strMo5711h = mo5711h();
        Uri uri = Uri.parse(strMo5711h);
        if (uri.getAuthority().startsWith("dualstack-")) {
            return strMo5711h;
        }
        if (uri.getAuthority().startsWith("restsdk.amap.com")) {
            return uri.buildUpon().authority("dualstack-arestapi.amap.com").build().toString();
        }
        return uri.buildUpon().authority("dualstack-" + uri.getAuthority()).build().toString();
    }
}
