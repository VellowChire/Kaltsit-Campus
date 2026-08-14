package com.kwad.sdk.core.response.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class ABParams extends C15131a implements InterfaceC14555b, Serializable {
    public static final int DEFAULT_TIME = 3;
    public static final int PLAYABLE_STYLE_1 = 1;
    public static final int PLAYABLE_STYLE_2 = 2;
    private static final long serialVersionUID = 2242970085362179363L;
    public String drawActionBarTimes;
    public int playableStyle;
    public int showVideoAtH5;
    public int videoBlackAreaClick;
    public int videoBlackAreaNewStyle;
}
