package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATView;
import com.smartdigimkt.sdk.basead.p1406ui.ScanningAnimButton;

/* JADX INFO: renamed from: com.smartdigimkt.r1.y */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18755y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f68749a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseATView f68750b;

    public RunnableC18755y(BaseATView baseATView, AbstractC18074c abstractC18074c) {
        this.f68750b = baseATView;
        this.f68749a = abstractC18074c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC18075d abstractC18075d;
        View view = this.f68750b.f69049m;
        if (!(view instanceof ScanningAnimButton) || (abstractC18075d = this.f68749a.f66791w) == null) {
            return;
        }
        ((ScanningAnimButton) view).startAnimation(abstractC18075d.f66802C0);
    }
}
