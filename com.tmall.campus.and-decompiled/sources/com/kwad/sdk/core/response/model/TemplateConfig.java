package com.kwad.sdk.core.response.model;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class TemplateConfig extends C15131a implements InterfaceC14555b, Serializable {
    private static final long serialVersionUID = -6943205584670122269L;
    public String h5Checksum;
    public String h5Url;
    public String h5Version;

    public boolean notEmpty() {
        return (TextUtils.isEmpty(this.h5Url) || TextUtils.isEmpty(this.h5Version) || TextUtils.isEmpty(this.h5Checksum)) ? false : true;
    }
}
