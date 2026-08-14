package com.smartdigimkt.p1292a5;

import android.text.TextUtils;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1299b5.C17562a;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1368m4.C18250h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.a5.x */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17514x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17852f f65065a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SDMWinInfo f65066b;

    public RunnableC17514x(AbstractC17852f abstractC17852f, SDMWinInfo sDMWinInfo) {
        this.f65065a = abstractC17852f;
        this.f65066b = sDMWinInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC17852f abstractC17852f = this.f65065a;
        C17492b0 c17492b0 = new C17492b0(abstractC17852f);
        SDMWinInfo sDMWinInfo = this.f65066b;
        C18016a c18016a = abstractC17852f.f66028c;
        sDMWinInfo.getExtraMap();
        if (!c17492b0.m76489a()) {
            try {
                C17562a c17562aM76482a = C17492b0.m76482a(true, abstractC17852f, sDMWinInfo, null);
                if (TextUtils.isEmpty(c17562aM76482a.f65173e)) {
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
            Map<String, Object> extraMap = sDMWinInfo.getExtraMap();
            if (!c17492b0.m76489a()) {
                extraMap = C17492b0.m76485a(abstractC17852f2, sDMWinInfo, (C17562a) null);
            }
            c17639l.f65427p = extraMap;
            AbstractC19070p.m77974a(10, c18073b, c17639l);
            C17539f c17539fM76507a = C17539f.m76507a();
            C19229g.m78213f().m78225d();
            c17539fM76507a.getClass();
        } catch (Throwable unused2) {
        }
    }
}
