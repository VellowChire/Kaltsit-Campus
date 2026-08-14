package com.kwad.sdk.commercial.p1088a;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.net.URL;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.a.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14467b extends AbstractC14472a {
    public String aJY;
    public String aJZ;
    public String aKa;
    public long aKb;
    public long aKc;
    public int aKd;
    public int aKe;
    public String downloadId;
    public long downloadTime;
    public int status;
    public String url;

    /* JADX INFO: renamed from: Io */
    public static C14467b m66748Io() {
        return new C14467b();
    }

    /* JADX INFO: renamed from: du */
    public final C14467b m66751du(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: ax */
    public final C14467b m66749ax(long j) {
        this.downloadTime = j;
        return this;
    }

    /* JADX INFO: renamed from: dv */
    public final C14467b m66752dv(int i) {
        this.aKd = i;
        return this;
    }

    /* JADX INFO: renamed from: dw */
    public final C14467b m66753dw(int i) {
        this.aKe = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: bJ, reason: merged with bridge method [inline-methods] */
    public final C14467b setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.url = C15136e.m69171eR(adTemplate);
        try {
            this.aJY = new URL(this.url).getHost();
        } catch (Throwable unused) {
        }
        this.downloadId = adInfoM69168eO.downloadId;
        AdInfo.AdBaseInfo adBaseInfo = adInfoM69168eO.adBaseInfo;
        this.aJZ = adBaseInfo.appPackageName;
        this.aKa = adBaseInfo.appName;
        this.aKb = adInfoM69168eO.totalBytes;
        this.aKc = adInfoM69168eO.soFarBytes;
        return this;
    }
}
