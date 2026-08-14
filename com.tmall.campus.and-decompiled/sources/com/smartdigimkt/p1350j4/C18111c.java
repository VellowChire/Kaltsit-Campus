package com.smartdigimkt.p1350j4;

import android.content.Context;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1344i4.C18086d;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.j4.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18111c extends AbstractC18112d {

    /* JADX INFO: renamed from: d */
    public volatile C18116h f67142d;

    public C18111c(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public final void mo77199a(C18085c c18085c, C18086d c18086d) {
        Context context = this.f67143a;
        if (context == null || c18085c == null || !AbstractC19247k.m78341g(context) || !C4875g.f14989d.equals(c18085c.f67094a) || this.f67142d == null) {
            return;
        }
        this.f67142d.m77206a(c18085c, c18086d);
    }

    @Override // com.smartdigimkt.p1350j4.AbstractC18112d
    /* JADX INFO: renamed from: b */
    public final String mo77201b(C18085c c18085c) {
        if (this.f67142d == null) {
            return c18085c.f67094a;
        }
        this.f67142d.getClass();
        return C18116h.m77205a(c18085c);
    }

    @Override // com.smartdigimkt.p1350j4.AbstractC18112d, com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public final C18086d mo77198a(C18085c c18085c) {
        Context context = this.f67143a;
        if (context == null || c18085c == null || !AbstractC19247k.m78341g(context) || !C4875g.f14989d.equals(c18085c.f67094a)) {
            return null;
        }
        if (this.f67142d == null) {
            synchronized (this.f67145c) {
                try {
                    if (this.f67142d == null) {
                        this.f67142d = new C18116h(this.f67143a, this.f67144b, new C18115g());
                    }
                } finally {
                }
            }
        }
        return this.f67142d.m77208b(c18085c, super.mo77198a(c18085c));
    }
}
