package com.kwad.sdk.crash.report.upload;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.AbstractC15076b;
import com.kwad.sdk.core.network.idc.C15090a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.upload.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15315c extends AbstractC15076b {

    @NonNull
    public final Map<String, String> bfP;

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseHeader() {
    }

    public C15315c(String str, String str2, String str3) {
        HashMap map = new HashMap();
        this.bfP = map;
        map.put("did", str);
        map.put("sid", str2);
        map.put("fileExtend", str3);
        map.put("bizType", "5");
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        return "https://" + C15090a.m68628Mo().m68645Z("ulog", "ulog-sdk.gifshow.com") + "/rest/log/sdk/file/token";
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final Map<String, String> getBodyMap() {
        return this.bfP;
    }
}
