package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1429w3.AbstractC19173a;

/* JADX INFO: renamed from: com.smartdigimkt.r1.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C18727u extends AbstractC19173a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f68720a;

    public C18727u(Runnable runnable) {
        this.f68720a = runnable;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final void recordImpression(View view) {
        Runnable runnable = this.f68720a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
