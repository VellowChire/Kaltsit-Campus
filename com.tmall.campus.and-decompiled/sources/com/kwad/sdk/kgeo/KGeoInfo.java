package com.kwad.sdk.kgeo;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class KGeoInfo extends C15131a implements Serializable {
    private static final long serialVersionUID = 7513106797546359464L;
    public double latitude;
    public double longitude;
    public int range;
    public int rate;
}
