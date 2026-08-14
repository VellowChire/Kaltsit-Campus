package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1330g2.C17967q;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.sdk.basead.p1406ui.ShakeNativeBorderThumbView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.c5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18594c5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ShakeNativeBorderThumbView f68550a;

    public C18594c5(ShakeNativeBorderThumbView shakeNativeBorderThumbView) {
        this.f68550a = shakeNativeBorderThumbView;
    }

    /* JADX INFO: renamed from: a */
    public final int m77555a() {
        int[] iArr = new int[2];
        this.f68550a.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int width = (this.f68550a.getWidth() / 2) + i;
        int height = (this.f68550a.getHeight() / 2) + i2;
        C17967q c17967qM76943a = C17967q.m76943a();
        if (c17967qM76943a.f66502g == 0) {
            c17967qM76943a.f66502g = AbstractC19244h.m78280j(C19229g.m78213f().m78225d());
        }
        int i3 = c17967qM76943a.f66502g;
        C17967q c17967qM76943a2 = C17967q.m76943a();
        if (c17967qM76943a2.f66503h == 0) {
            c17967qM76943a2.f66503h = AbstractC19244h.m78278i(C19229g.m78213f().m78225d());
        }
        int i4 = c17967qM76943a2.f66503h / 2;
        return (int) Math.sqrt(Math.pow(height - i4, 2.0d) + Math.pow(width - (i3 / 2), 2.0d));
    }
}
