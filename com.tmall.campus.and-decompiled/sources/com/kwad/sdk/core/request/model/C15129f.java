package com.kwad.sdk.core.request.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.sdk.core.request.model.f */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15129f extends C15131a implements InterfaceC14555b {
    public long aXx;
    public int adStyle;
    public int count;
    public int taskType;

    public C15129f() {
    }

    public C15129f(int i, int i2, int i3, long j) {
        this.adStyle = i;
        this.taskType = i2;
        this.count = 1;
        this.aXx = j;
    }

    /* JADX INFO: renamed from: aL */
    public final void m68766aL(long j) {
        this.aXx = j;
    }
}
