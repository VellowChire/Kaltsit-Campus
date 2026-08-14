package com.smartdigimkt.p1390q1;

import android.text.TextUtils;
import android.view.View;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1383p1.C18453m;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.q1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18491c {

    /* JADX INFO: renamed from: b */
    public final AbstractC18074c f68331b;

    /* JADX INFO: renamed from: c */
    public final C18016a f68332c;

    /* JADX INFO: renamed from: f */
    public final boolean f68335f;

    /* JADX INFO: renamed from: g */
    public ArrayList f68336g;

    /* JADX INFO: renamed from: a */
    public final String f68330a = C18491c.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    public boolean f68333d = false;

    /* JADX INFO: renamed from: e */
    public boolean f68334e = false;

    /* JADX INFO: renamed from: h */
    public boolean f68337h = false;

    public C18491c(AbstractC18074c abstractC18074c, C18016a c18016a) {
        this.f68331b = abstractC18074c;
        this.f68332c = c18016a;
        C18453m.m77418a().getClass();
        boolean z = C19111d.m78055c().m78058a().f70647R == 1;
        this.f68335f = z;
        if (z) {
            return;
        }
        C19229g.m78213f().getClass();
    }

    /* JADX INFO: renamed from: a */
    public final void m77477a(View view, int i) {
        if (this.f68333d || !this.f68335f || !C18492d.m77479a().m77480b() || this.f68337h || TextUtils.isEmpty(this.f68331b.f66768b0)) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC18490b(this, view, i));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77478a() {
        return !AbstractC19080z.m77995e(this.f68331b, this.f68332c) && this.f68331b.m77085j();
    }
}
