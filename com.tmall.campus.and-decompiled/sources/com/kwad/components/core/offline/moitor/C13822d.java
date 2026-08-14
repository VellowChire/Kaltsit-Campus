package com.kwad.components.core.offline.moitor;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;

/* JADX INFO: renamed from: com.kwad.components.core.offline.moitor.d */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13822d extends AbstractC14472a {
    public String acX;
    public long acY;
    public long acZ;
    public String adb;
    public long adc;

    /* JADX INFO: renamed from: aV */
    public final C13822d m64108aV(String str) {
        this.acX = str;
        return this;
    }

    /* JADX INFO: renamed from: M */
    public final C13822d m64105M(long j) {
        this.acY = j;
        return this;
    }

    /* JADX INFO: renamed from: N */
    public final C13822d m64106N(long j) {
        this.acZ = j;
        return this;
    }

    /* JADX INFO: renamed from: O */
    public final C13822d m64107O(long j) {
        this.adc = j;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: bu, reason: merged with bridge method [inline-methods] */
    public final C13822d setErrorCode(int i) {
        this.errorCode = i;
        return this;
    }

    /* JADX INFO: renamed from: aW */
    public final C13822d m64109aW(String str) {
        this.errorMsg = str;
        return this;
    }

    /* JADX INFO: renamed from: aX */
    public final C13822d m64110aX(String str) {
        this.adb = str;
        return this;
    }
}
