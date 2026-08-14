package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class GrsClient {
    private C12596d grsClientGlobal;

    public GrsClient(Context context, GrsBaseInfo grsBaseInfo) {
        if (context == null || grsBaseInfo == null) {
            throw new NullPointerException("invalid init params for context is null or GrsBaseInfo instance is null Object.");
        }
        this.grsClientGlobal = C12604e.m56652a(grsBaseInfo, context);
    }

    public void ayncGetGrsUrl(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        this.grsClientGlobal.m56631a(str, str2, iQueryUrlCallBack);
    }

    public void ayncGetGrsUrls(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        this.grsClientGlobal.m56630a(str, iQueryUrlsCallBack);
    }

    public void clearSp() {
        this.grsClientGlobal.m56633b();
    }

    public boolean forceExpire() {
        return this.grsClientGlobal.m56634c();
    }

    public String synGetGrsUrl(String str, String str2) {
        return this.grsClientGlobal.m56628a(str, str2);
    }

    public Map<String, String> synGetGrsUrls(String str) {
        return this.grsClientGlobal.m56629a(str);
    }
}
