package com.anythink.core.common.inner.mixad.p133d;

import android.app.Activity;
import com.anythink.core.basead.p105b.C4472c;
import com.anythink.core.common.inner.mixad.C4706a;
import com.anythink.core.common.inner.p136ui.activity.ATMixSplashActivity;
import com.anythink.core.common.p145l.p154f.p155a.InterfaceC4844a;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.d.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4722a implements InterfaceC4844a {
    @Override // com.anythink.core.common.p145l.p154f.p155a.InterfaceC4844a
    /* JADX INFO: renamed from: a */
    public final void mo11004a(Activity activity, C4472c c4472c, InterfaceC4844a.a aVar) {
        if (activity == null || c4472c == null || aVar == null) {
            return;
        }
        C4706a.m10917a().m10921a(c4472c.f10444d, aVar);
        ATMixSplashActivity.m11200b(activity, c4472c);
    }
}
