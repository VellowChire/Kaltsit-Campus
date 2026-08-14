package com.kwad.sdk.commercial.p1093f;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import java.net.URL;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.f.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14489b extends AbstractC14472a {
    public String aJY;
    public String aKf;
    public int ads;
    public int status;
    public String url;

    /* JADX INFO: renamed from: Iu */
    public static C14489b m66939Iu() {
        return new C14489b();
    }

    /* JADX INFO: renamed from: dC */
    public final C14489b m66941dC(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: dD */
    public final C14489b m66942dD(int i) {
        this.ads = i;
        return this;
    }

    /* JADX INFO: renamed from: dB */
    public final C14489b m66940dB(String str) {
        this.url = str;
        try {
            URL url = new URL(str);
            this.aJY = url.getHost();
            this.aKf = url.getPath();
        } catch (Throwable unused) {
        }
        return this;
    }
}
