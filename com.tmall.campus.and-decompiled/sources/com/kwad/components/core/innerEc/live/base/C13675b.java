package com.kwad.components.core.innerEc.live.base;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.base.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13675b extends C15131a {

    /* JADX INFO: renamed from: Tt */
    public int f59066Tt;

    /* JADX INFO: renamed from: Tu */
    public long f59067Tu;
    public String authorId;
    public String content;
    public String kwaiUserId;
    public String liveStreamId;

    /* JADX INFO: renamed from: rv */
    public static C13675b m63679rv() {
        return new C13675b();
    }

    /* JADX INFO: renamed from: aC */
    public final C13675b m63681aC(String str) {
        this.authorId = str;
        return this;
    }

    /* JADX INFO: renamed from: aD */
    public final C13675b m63682aD(String str) {
        this.liveStreamId = str;
        return this;
    }

    /* JADX INFO: renamed from: aE */
    public final C13675b m63683aE(String str) {
        this.kwaiUserId = str;
        return this;
    }

    /* JADX INFO: renamed from: aF */
    public final C13675b m63684aF(String str) {
        this.content = str;
        return this;
    }

    /* JADX INFO: renamed from: aV */
    public final C13675b m63685aV(int i) {
        this.f59066Tt = i;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final C13675b m63680I(long j) {
        this.f59067Tu = 1L;
        return this;
    }
}
