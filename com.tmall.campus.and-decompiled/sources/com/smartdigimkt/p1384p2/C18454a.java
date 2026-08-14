package com.smartdigimkt.p1384p2;

import com.anythink.core.common.inner.p124b.C4691b;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1435x3.AbstractRunnableC19204g;

/* JADX INFO: renamed from: com.smartdigimkt.p2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18454a extends AbstractRunnableC19204g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f68231b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18455b f68232c;

    public C18454a(C18455b c18455b, String str) {
        this.f68232c = c18455b;
        this.f68231b = str;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX INFO: renamed from: a */
    public final void m77423a(java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 1173
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.p1384p2.C18454a.m77423a(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // com.smartdigimkt.p1435x3.AbstractRunnableC19204g
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo77300b() {
        InterfaceC18021b interfaceC18021b;
        try {
            InterfaceC18021b interfaceC18021b2 = this.f68232c.f68234b;
            if (interfaceC18021b2 != null) {
                interfaceC18021b2.mo76494a(AVMDLDataLoader.KeyIsEnableEventInfo);
            }
            m77423a(this.f68231b);
        } catch (Exception e) {
            String str = e + "";
            InterfaceC18021b interfaceC18021b3 = this.f68232c.f68234b;
            if (interfaceC18021b3 != null) {
                interfaceC18021b3.mo76496a(AVMDLDataLoader.KeyIsEnableEventInfo, str, AbstractC17996b.m77003a(C4691b.f13854i, str));
            }
        } catch (OutOfMemoryError e2) {
            e = e2;
            System.gc();
            String str2 = e + "";
            interfaceC18021b = this.f68232c.f68234b;
            if (interfaceC18021b == null) {
                interfaceC18021b.mo76496a(AVMDLDataLoader.KeyIsEnableEventInfo, str2, AbstractC17996b.m77003a(C4691b.f13854i, str2));
            }
        } catch (StackOverflowError e3) {
            e = e3;
            System.gc();
            String str22 = e + "";
            interfaceC18021b = this.f68232c.f68234b;
            if (interfaceC18021b == null) {
            }
        }
    }
}
