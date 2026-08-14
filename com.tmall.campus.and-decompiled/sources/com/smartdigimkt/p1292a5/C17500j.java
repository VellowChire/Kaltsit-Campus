package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.smartdigimkt.a5.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C17500j implements SDMAdPlaceInfo {

    /* JADX INFO: renamed from: a */
    public final C18016a f65039a;

    public C17500j(AbstractC17852f abstractC17852f) {
        this.f65039a = abstractC17852f != null ? abstractC17852f.f66028c : null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo
    public final int getFormat() {
        C18016a c18016a = this.f65039a;
        if (c18016a != null) {
            return c18016a.f66589b;
        }
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo
    public final String getPlacementId() {
        C18016a c18016a = this.f65039a;
        return c18016a != null ? c18016a.f66588a : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo
    public final String getRequestId() {
        C18016a c18016a = this.f65039a;
        return c18016a != null ? c18016a.f66593f : "";
    }

    public final String toString() {
        return "SDMAdPlaceInfo{placementId=" + getPlacementId() + ", requestId=" + getRequestId() + ", format=" + getFormat() + DinamicTokenizer.TokenRBR;
    }
}
