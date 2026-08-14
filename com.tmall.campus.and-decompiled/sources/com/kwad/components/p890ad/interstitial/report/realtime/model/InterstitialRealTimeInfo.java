package com.kwad.components.p890ad.interstitial.report.realtime.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class InterstitialRealTimeInfo extends AbstractC14472a implements Serializable {
    public String materialUrl;
    public long monitorIndex;
    public long renderType;

    public void setMaterialUrl(String str) {
        this.materialUrl = str;
    }

    public void setRenderType(long j) {
        this.renderType = j;
    }
}
