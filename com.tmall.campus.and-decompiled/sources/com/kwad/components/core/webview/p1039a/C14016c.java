package com.kwad.components.core.webview.p1039a;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.components.core.webview.a.c */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14016c extends C15131a implements InterfaceC14555b {

    /* JADX INFO: renamed from: PC */
    public String f59424PC;
    public String apm;
    public String apn;
    public int apo;

    /* JADX INFO: renamed from: bB */
    public final AdInfo.SmallAppJumpInfo m64934bB(String str) {
        AdInfo.SmallAppJumpInfo smallAppJumpInfo = new AdInfo.SmallAppJumpInfo();
        smallAppJumpInfo.mediaSmallAppId = str;
        smallAppJumpInfo.originId = this.apm;
        smallAppJumpInfo.smallAppJumpUrl = this.apn;
        return smallAppJumpInfo;
    }
}
