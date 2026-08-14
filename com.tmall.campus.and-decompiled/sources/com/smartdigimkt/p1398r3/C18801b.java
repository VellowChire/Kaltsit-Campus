package com.smartdigimkt.p1398r3;

import android.graphics.Bitmap;
import com.smartdigimkt.p1385p3.C18476k;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1385p3.RunnableC18473h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.io.InputStream;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.smartdigimkt.r3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18801b extends AbstractC18803d {

    /* JADX INFO: renamed from: d */
    public final C18480o f68808d;

    /* JADX INFO: renamed from: e */
    public C18476k f68809e;

    public C18801b(C18480o c18480o) {
        super(c18480o.f68316b);
        this.f68808d = c18480o;
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final boolean mo76546a(InputStream inputStream) {
        C18479n c18479nM77464a = C18479n.m77464a();
        C18480o c18480o = this.f68808d;
        return c18479nM77464a.m77469a(c18480o.f68315a, AbstractC19245i.m78314b(c18480o.f68316b), inputStream);
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76544a(C18802c c18802c) {
        C19202e.m78157a().m78161a(c18802c, 4);
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76543a() {
        C18476k c18476k = this.f68809e;
        if (c18476k != null) {
            C18480o c18480o = this.f68808d;
            String str = c18480o.f68316b;
            Bitmap bitmapM77458a = c18476k.f68304d.m77458a(c18480o, c18476k.f68301a, c18476k.f68302b);
            if (bitmapM77458a != null && !bitmapM77458a.isRecycled()) {
                c18476k.f68304d.m77461a(c18480o.f68316b, bitmapM77458a, c18476k.f68301a, c18476k.f68302b);
            }
            C18478m.m77457a(c18476k.f68304d, c18476k.f68303c.f68316b, bitmapM77458a);
        }
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76545a(String str) {
        LinkedList<InterfaceC18477l> linkedList;
        C18476k c18476k = this.f68809e;
        if (c18476k != null) {
            C18480o c18480o = this.f68808d;
            C18478m c18478m = c18476k.f68304d;
            String str2 = c18480o.f68316b;
            synchronized (c18478m.f68310e) {
                try {
                    linkedList = (LinkedList) c18478m.f68310e.remove(str2);
                } finally {
                }
                if (linkedList != null) {
                    for (InterfaceC18477l interfaceC18477l : linkedList) {
                        if (interfaceC18477l != null) {
                            C19202e.m78157a().m78162a(new RunnableC18473h(interfaceC18477l, str2, str));
                        }
                    }
                }
            }
        }
    }
}
