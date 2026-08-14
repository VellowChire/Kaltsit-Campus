package com.smartdigimkt.p1425w;

import android.text.TextUtils;
import android.view.View;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1429w3.AbstractC19173a;

/* JADX INFO: renamed from: com.smartdigimkt.w.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C19135i extends AbstractC19173a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19136j f70477a;

    public C19135i(C19136j c19136j) {
        this.f70477a = c19136j;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final int getImpressionMinPercentageViewed() {
        return 50;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final void recordImpression(View view) {
        C19133g c19133g;
        if (!TextUtils.isEmpty(this.f70477a.f70478a)) {
            C19136j c19136j = this.f70477a;
            if (!c19136j.f70479b.equals(c19136j.f70478a)) {
                C19136j c19136j2 = this.f70477a;
                int i = c19136j2.f70480c;
                if (i != 2 && i != 3) {
                    C19137k c19137k = c19136j2.f70481d;
                    String str = c19137k.f70454a;
                    AbstractC19029h.m77916a(c19137k.f70457d, c19137k.f70456c, c19136j2.f70479b, c19136j2.f70478a, 2);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C19136j c19136j3 = this.f70477a;
                C19137k c19137k2 = c19136j3.f70481d;
                if (jCurrentTimeMillis - c19137k2.f70483i > 5000) {
                    return;
                }
                AbstractC19029h.m77916a(c19137k2.f70457d, c19137k2.f70456c, c19136j3.f70479b, c19136j3.f70478a, 0);
                C19137k c19137k3 = this.f70477a.f70481d;
                if (c19137k3.f70457d.f66605r.f66894h1 == 1 && (c19133g = c19137k3.f70485k) != null) {
                    this.f70477a.f70481d.f70485k.m78078a(5, c19133g.m78080b());
                    return;
                }
                return;
            }
        }
        C19136j c19136j4 = this.f70477a;
        C19137k c19137k4 = c19136j4.f70481d;
        String str2 = c19137k4.f70454a;
        AbstractC19029h.m77916a(c19137k4.f70457d, c19137k4.f70456c, c19136j4.f70479b, c19136j4.f70478a, 1);
    }
}
