package com.amap.api.col.p0933l;

import com.kwad.sdk.api.core.RequestParamsUtils;
import java.util.Hashtable;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.bz */
/* JADX INFO: compiled from: OfflineDownloadRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3858bz extends AbstractC3887db {

    /* JADX INFO: renamed from: a */
    public String f6114a;

    @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final boolean isSupportIPV6() {
        return false;
    }

    public C3858bz(String str) {
        this.f6114a = str;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getRequestHead() {
        Hashtable hashtable = new Hashtable(32);
        hashtable.put(RequestParamsUtils.USER_AGENT_KEY, "MAC=channel:amapapi");
        return hashtable;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        return this.f6114a;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getIPV6URL() {
        return getURL();
    }
}
