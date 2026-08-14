package com.kwad.sdk.commercial.p1089b;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import java.net.URL;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.b.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14470b extends AbstractC14472a {
    public String aJY;
    public String aKf;
    public String aKg;
    public int aKh;
    public int aKi;
    public int status;
    public String url;

    /* JADX INFO: renamed from: Ip */
    public static C14470b m66760Ip() {
        return new C14470b();
    }

    /* JADX INFO: renamed from: dx */
    public final C14470b m66763dx(int i) {
        this.status = i;
        return this;
    }

    /* JADX INFO: renamed from: dr */
    public final C14470b m66761dr(String str) {
        this.url = str;
        try {
            URL url = new URL(str);
            this.aJY = url.getHost();
            this.aKf = url.getPath();
        } catch (Throwable unused) {
        }
        return this;
    }

    /* JADX INFO: renamed from: dy */
    public final C14470b m66764dy(int i) {
        this.aKh = i;
        return this;
    }

    /* JADX INFO: renamed from: dz */
    public final C14470b m66765dz(int i) {
        this.aKi = i;
        return this;
    }

    /* JADX INFO: renamed from: ds */
    public final C14470b m66762ds(String str) {
        this.aKg = str;
        return this;
    }
}
