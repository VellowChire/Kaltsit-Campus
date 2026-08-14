package com.kwad.sdk.commercial.smallApp;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import java.net.URL;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.smallApp.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14496b extends AbstractC14472a {
    public String aJY;
    public String aKD;
    public String aKE;
    public String aKF;
    public String aKf;
    public int status;
    public String url;

    /* JADX INFO: renamed from: a */
    public static C14496b m66980a(JumpFrom jumpFrom) {
        return new C14496b(jumpFrom);
    }

    private C14496b(JumpFrom jumpFrom) {
        if (jumpFrom != null) {
            this.aKF = jumpFrom.getValue();
        }
    }

    /* JADX INFO: renamed from: dE */
    public final C14496b m66981dE(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: dH */
    public final C14496b m66982dH(String str) {
        this.url = str;
        try {
            URL url = new URL(str);
            this.aJY = url.getHost();
            this.aKf = url.getPath();
        } catch (Throwable unused) {
        }
        return this;
    }

    /* JADX INFO: renamed from: dI */
    public final C14496b m66983dI(String str) {
        this.aKD = str;
        return this;
    }

    /* JADX INFO: renamed from: dJ */
    public final C14496b m66984dJ(String str) {
        this.aKE = str;
        return this;
    }
}
