package com.kwad.sdk.core.request.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.sdk.core.request.model.g */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15130g extends C15131a {
    public String aXA;
    public String aXB;
    public String aXy;
    public String aXz;
    public String serviceToken;
    public int thirdAge;
    public int thirdGender;
    public String thirdInterest;

    /* JADX INFO: renamed from: Nw */
    public static C15130g m68767Nw() {
        return new C15130g();
    }

    /* JADX INFO: renamed from: fi */
    public final C15130g m68768fi(String str) {
        this.aXy = str;
        return this;
    }

    /* JADX INFO: renamed from: fj */
    public final C15130g m68769fj(String str) {
        this.aXA = str;
        return this;
    }

    /* JADX INFO: renamed from: fk */
    public final C15130g m68770fk(String str) {
        this.serviceToken = str;
        return this;
    }

    /* JADX INFO: renamed from: fl */
    public final void m68771fl(String str) {
        this.aXB = str;
    }
}
