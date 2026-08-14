package com.kwad.sdk.p1162m;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.p1162m.p1163a.C15439a;
import com.kwad.sdk.p1162m.p1163a.C15440b;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.m.d */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15449d extends C15131a {
    public List<C15439a> bmI;
    public List<String> bmQ;
    public List<a> bmR;
    public List<C15440b> bmS;
    public long funcSwitch;
    public long byteCount = 1000;
    public double sampleRate = 1.0d;

    /* JADX INFO: renamed from: com.kwad.sdk.m.d$a */
    @KsJson
    public static class a extends C15131a {
        public String bmT;
        public String bmU;
    }

    /* JADX INFO: renamed from: TK */
    public final boolean m70291TK() {
        return (this.funcSwitch & 1) == 0;
    }

    /* JADX INFO: renamed from: TL */
    public final boolean m70292TL() {
        return m70290fM(4);
    }

    /* JADX INFO: renamed from: TM */
    public final boolean m70293TM() {
        return m70290fM(16);
    }

    /* JADX INFO: renamed from: TN */
    public final boolean m70294TN() {
        return m70290fM(32);
    }

    /* JADX INFO: renamed from: fM */
    private boolean m70290fM(int i) {
        return (m70291TK() || (this.funcSwitch & ((long) i)) == 0) ? false : true;
    }
}
