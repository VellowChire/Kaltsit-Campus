package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.ClickToReLoadView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.e2 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18607e2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public long f68563a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ClickToReLoadView f68564b;

    public ViewOnClickListenerC18607e2(ClickToReLoadView clickToReLoadView) {
        this.f68564b = clickToReLoadView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f68563a > 1000) {
            this.f68563a = jCurrentTimeMillis;
            InterfaceC18615f2 interfaceC18615f2 = this.f68564b.f69174c;
            if (interfaceC18615f2 != null) {
                ((C18724t3) interfaceC18615f2).f68717a.loadMraidWebView(3);
            }
        }
    }
}
