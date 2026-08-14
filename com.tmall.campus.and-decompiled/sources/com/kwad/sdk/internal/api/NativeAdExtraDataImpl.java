package com.kwad.sdk.internal.api;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class NativeAdExtraDataImpl extends C15131a implements Serializable {
    private static final long serialVersionUID = 6171753470477273824L;
    public boolean enableRotate;
    public boolean enableShake;
    public int showLiveStatus;
    public int showLiveStyle;
}
