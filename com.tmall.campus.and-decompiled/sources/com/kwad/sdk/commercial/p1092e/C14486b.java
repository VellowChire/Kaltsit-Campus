package com.kwad.sdk.commercial.p1092e;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import java.net.URL;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.e.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14486b extends AbstractC14472a {
    public String aJY;
    public String aKf;
    public int status;
    public String url;

    /* JADX INFO: renamed from: It */
    public static C14486b m66923It() {
        return new C14486b();
    }

    /* JADX INFO: renamed from: dB */
    public final C14486b m66925dB(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: dA */
    public final C14486b m66924dA(String str) {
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
