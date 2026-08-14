package com.kwad.components.core.offline.moitor;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;

/* JADX INFO: renamed from: com.kwad.components.core.offline.moitor.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13820b extends AbstractC14472a {
    public String acX;
    public long acY;
    public long acZ;
    public long ada;
    public String adb;

    /* JADX INFO: renamed from: aS */
    public final C13820b m64096aS(String str) {
        this.acX = str;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public final C13820b m64094K(long j) {
        this.acY = j;
        return this;
    }

    /* JADX INFO: renamed from: L */
    public final C13820b m64095L(long j) {
        this.acZ = j;
        return this;
    }

    /* JADX INFO: renamed from: bs */
    public final C13820b m64099bs(int i) {
        this.ada = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: bt, reason: merged with bridge method [inline-methods] */
    public final C13820b setErrorCode(int i) {
        this.errorCode = i;
        return this;
    }

    /* JADX INFO: renamed from: aT */
    public final C13820b m64097aT(String str) {
        this.errorMsg = str;
        return this;
    }

    /* JADX INFO: renamed from: aU */
    public final C13820b m64098aU(String str) {
        this.adb = str;
        return this;
    }
}
