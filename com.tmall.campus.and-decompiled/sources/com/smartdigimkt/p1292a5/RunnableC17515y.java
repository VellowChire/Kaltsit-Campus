package com.smartdigimkt.p1292a5;

import android.text.TextUtils;
import com.smartdigimkt.p1299b5.C17562a;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1368m4.C18250h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.a5.y */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17515y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17852f f65067a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SDMLossInfo f65068b;

    public RunnableC17515y(AbstractC17852f abstractC17852f, SDMLossInfo sDMLossInfo) {
        this.f65067a = abstractC17852f;
        this.f65068b = sDMLossInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC17852f abstractC17852f = this.f65067a;
        C17492b0 c17492b0 = new C17492b0(abstractC17852f);
        SDMLossInfo sDMLossInfo = this.f65068b;
        sDMLossInfo.getExtraMap();
        if (!c17492b0.m76489a()) {
            try {
                C17562a c17562aM76482a = C17492b0.m76482a(false, abstractC17852f, null, sDMLossInfo);
                if (TextUtils.isEmpty(c17562aM76482a.f65174f)) {
                    C17492b0.m76486a(c17562aM76482a);
                } else {
                    new C18250h(c17562aM76482a.f65170b ? c17562aM76482a.f65173e : c17562aM76482a.f65174f).mo76528a(0, (InterfaceC18021b) new C17516z(c17562aM76482a));
                }
            } catch (Throwable unused) {
            }
        }
        AbstractC17852f abstractC17852f2 = c17492b0.f65031a;
        try {
            C18073b c18073b = abstractC17852f2.f66030e;
            C17639l c17639l = new C17639l(abstractC17852f2.f66028c, "");
            Map<String, Object> extraMap = sDMLossInfo.getExtraMap();
            if (!c17492b0.m76489a()) {
                extraMap = C17492b0.m76484a(abstractC17852f2, sDMLossInfo, (C17562a) null);
            }
            c17639l.f65427p = extraMap;
            AbstractC19070p.m77974a(36, c18073b, c17639l);
        } catch (Throwable unused2) {
        }
    }
}
