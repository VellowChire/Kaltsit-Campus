package com.smartdigimkt.p1443z;

import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1403s2.InterfaceC18862x;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: renamed from: com.smartdigimkt.z.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C19275k implements InterfaceC18862x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC19276l f71060a;

    public C19275k(RunnableC19276l runnableC19276l) {
        this.f71060a = runnableC19276l;
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18862x
    /* JADX INFO: renamed from: a */
    public final void mo77599a() {
        RunnableC19276l runnableC19276l = this.f71060a;
        C19277m c19277m = runnableC19276l.f71065e;
        String str = runnableC19276l.f71062b;
        long j = runnableC19276l.f71064d;
        String str2 = runnableC19276l.f71061a;
        if (c19277m.f71066a && !TextUtils.isEmpty(str)) {
            C19202e.m78157a().m78162a(new RunnableC19282r((WTWebView) AbstractC19283s.f71091c.remove(str)));
        }
        c19277m.m78375a(true, null, 0, "", j, str2);
    }

    @Override // com.smartdigimkt.p1403s2.InterfaceC18862x
    /* JADX INFO: renamed from: a */
    public final void mo77600a(C17633f c17633f) {
        C19277m c19277m = this.f71060a.f71065e;
        int i = TextUtils.equals(c17633f.f65398a, C4691b.f13866u) ? 5 : 4;
        String strM76608a = c17633f.m76608a();
        RunnableC19276l runnableC19276l = this.f71060a;
        c19277m.m78375a(false, c17633f, i, strM76608a, runnableC19276l.f71064d, runnableC19276l.f71061a);
    }
}
