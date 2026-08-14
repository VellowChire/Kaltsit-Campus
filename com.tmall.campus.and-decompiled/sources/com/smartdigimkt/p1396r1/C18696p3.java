package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1365m1.AbstractC18213g;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.sdk.basead.p1406ui.MraidContainerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.p3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18696p3 extends AbstractC18213g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MraidContainerView f68677a;

    public C18696p3(MraidContainerView mraidContainerView) {
        this.f68677a = mraidContainerView;
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77278a(String str) {
        boolean z;
        int i;
        MraidContainerView mraidContainerView = this.f68677a;
        if (mraidContainerView.f69301g != null) {
            synchronized (mraidContainerView) {
                try {
                    z = true;
                    if (System.currentTimeMillis() - mraidContainerView.f69310p > 5000) {
                        boolean z2 = mraidContainerView.f69295a.f66791w.f66878c0 != 1;
                        if (z2) {
                            if (mraidContainerView.f69306l == null) {
                                mraidContainerView.f69306l = new C19178f(1);
                            }
                            C19178f c19178f = mraidContainerView.f69306l;
                            if (mraidContainerView.getParent() != null && c19178f != null) {
                                Object parent = mraidContainerView.getParent();
                                if ((parent instanceof View) && c19178f.m78110a((View) parent, mraidContainerView, 20, 0) && !AbstractC19107d.f70386a) {
                                    z = z2;
                                    i = 1;
                                }
                            }
                            i = 2;
                            z = false;
                        } else {
                            z = z2;
                            i = 1;
                        }
                    } else {
                        i = 1;
                    }
                    if (!z) {
                        String str2 = "";
                        String str3 = "";
                        String str4 = "";
                        C18016a c18016a = mraidContainerView.f69296b;
                        AbstractC18074c abstractC18074c = mraidContainerView.f69295a;
                        if (abstractC18074c != null && (abstractC18074c instanceof C18073b)) {
                            str2 = ((C18073b) abstractC18074c).f67010o0;
                            str3 = ((C18073b) abstractC18074c).f66767b;
                            str4 = ((C18073b) abstractC18074c).f66765a;
                        }
                        C18240c c18240c = new C18240c(null, String.valueOf(66));
                        c18240c.f67763a = "1004735";
                        c18240c.m77297a(c18016a);
                        c18240c.f67774l = str4;
                        c18240c.f67775m = str3;
                        c18240c.f67776n = str2;
                        c18240c.f67777o = str;
                        c18240c.f67778p = String.valueOf(i);
                        AbstractC19029h.m77931a(c18240c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                this.f68677a.f69301g.mo77552a(str);
                this.f68677a.f69310p = 0L;
            }
        }
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    public final void close() {
    }
}
