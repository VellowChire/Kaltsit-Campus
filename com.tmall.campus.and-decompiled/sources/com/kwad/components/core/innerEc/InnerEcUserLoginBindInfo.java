package com.kwad.components.core.innerEc;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class InnerEcUserLoginBindInfo extends C15131a implements Serializable {
    private static final long serialVersionUID = 8996582408537739885L;
    public long expire;
    public String serviceToken;
    public String sid;
    public long userId;
    public String userName;
}
