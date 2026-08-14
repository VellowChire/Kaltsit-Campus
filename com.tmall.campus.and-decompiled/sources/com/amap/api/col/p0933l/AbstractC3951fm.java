package com.amap.api.col.p0933l;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.3l.fm */
/* JADX INFO: compiled from: IPV6Request.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3951fm extends AbstractC4020ia {
    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public boolean isSupportIPV6() {
        return true;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public String getIPV6URL() {
        if (TextUtils.isEmpty(getURL())) {
            return getURL();
        }
        String url = getURL();
        Uri uri = Uri.parse(url);
        if (uri.getAuthority().startsWith("dualstack-")) {
            return url;
        }
        if (uri.getAuthority().startsWith("restsdk.amap.com")) {
            return uri.buildUpon().authority("dualstack-arestapi.amap.com").build().toString();
        }
        return uri.buildUpon().authority("dualstack-" + uri.getAuthority()).build().toString();
    }
}
