package com.kwad.components.core.p1004m;

import com.ksad.json.annotation.KsJson;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.kwad.components.core.m.a */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13769a extends C15131a implements InterfaceC14555b {
    private static SimpleDateFormat abh = new SimpleDateFormat(oOO000o.OooO00o);
    public int abi;
    public long abj;

    /* JADX INFO: renamed from: l */
    public final boolean m63961l(int i, int i2) {
        C14994c.m68247d("AdForceActiveInfo", "checkAndAddCount forceActiveIntervalHour: " + i + ", forceActiveThreshold: " + i2);
        if (this.abj > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = abh.format(new Date(this.abj));
            String str2 = abh.format(new Date(jCurrentTimeMillis));
            C14994c.m68247d("AdForceActiveInfo", "checkAndAddCount lastDate: " + str + ", currentDate: " + str2);
            if (!str.equals(str2)) {
                this.abi = 0;
                m63962to();
                return true;
            }
            long j = this.abj + (((long) i) * C12930bg.f54279s);
            C14994c.m68247d("AdForceActiveInfo", "checkAndAddCount minTimestamp: " + j + ", currentActiveCount: " + this.abi);
            if (j >= jCurrentTimeMillis || this.abi > i2) {
                return false;
            }
            m63962to();
            return true;
        }
        m63962to();
        return true;
    }

    /* JADX INFO: renamed from: to */
    public final void m63962to() {
        this.abj = System.currentTimeMillis();
        this.abi++;
        C14994c.m68247d("AdForceActiveInfo", "doAddCount, lastForceActiveTimestamp: " + this.abj + ", currentActiveCount " + this.abi);
    }
}
