package com.kwad.sdk.core.response.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class TKAdLiveShopItemInfo extends C15131a implements Serializable {
    private static final long serialVersionUID = -5173667359674628712L;
    public String imageUrl;
    public String itemId;
    public String price;
    public String title;
}
