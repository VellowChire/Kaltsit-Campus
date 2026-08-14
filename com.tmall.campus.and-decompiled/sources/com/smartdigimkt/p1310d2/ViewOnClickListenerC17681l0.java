package com.smartdigimkt.p1310d2;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.LuckyBagG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.l0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17681l0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LuckyBagG2CV2View f65525a;

    public ViewOnClickListenerC17681l0(LuckyBagG2CV2View luckyBagG2CV2View) {
        this.f65525a = luckyBagG2CV2View;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f65525a.removeAllViews();
        this.f65525a.m77822b();
    }
}
