package com.kwad.components.p890ad.fullscreen.p911b;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.b.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13141b extends C15131a {

    /* JADX INFO: renamed from: kc */
    private static SimpleDateFormat f55682kc = new SimpleDateFormat(oOO000o.OooO00o);

    /* JADX INFO: renamed from: kd */
    public long f55683kd;

    /* JADX INFO: renamed from: ke */
    public int f55684ke;

    public C13141b() {
        this.f55683kd = -1L;
        this.f55684ke = -1;
    }

    public C13141b(long j, int i) {
        this.f55683kd = j;
        this.f55684ke = 1;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m59981m(long j) {
        if (this.f55683kd > 0 && j > 0) {
            try {
                return f55682kc.format(new Date(this.f55683kd)).equals(f55682kc.format(new Date(j)));
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m59980Q(int i) {
        int i2 = this.f55684ke;
        return i2 > 0 && i2 >= i;
    }
}
