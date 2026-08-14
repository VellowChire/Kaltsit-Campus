package com.kwad.components.p890ad.reward.p940c;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.c.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13263b extends C15131a {
    public static int STATUS_NONE = 2;

    /* JADX INFO: renamed from: vg */
    public static int f56555vg = 1;

    /* JADX INFO: renamed from: vh */
    public static int f56556vh = 3;

    /* JADX INFO: renamed from: vi */
    public int f56557vi;

    /* JADX INFO: renamed from: vj */
    public int f56558vj;

    public C13263b() {
        this.f56557vi = STATUS_NONE;
    }

    public C13263b(int i) {
        this.f56557vi = 1;
    }

    public final int getType() {
        return this.f56557vi;
    }

    /* JADX INFO: renamed from: ik */
    public final int m60962ik() {
        return this.f56558vj;
    }

    /* JADX INFO: renamed from: ak */
    public final void m60961ak(int i) {
        this.f56558vj = i;
    }
}
