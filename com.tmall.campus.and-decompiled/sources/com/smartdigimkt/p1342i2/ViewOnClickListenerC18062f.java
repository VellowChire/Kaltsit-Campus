package com.smartdigimkt.p1342i2;

import android.view.View;
import com.smartdigimkt.p1330g2.C17963m;
import com.smartdigimkt.p1330g2.C17964n;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1411t3.C18966d;
import com.smartdigimkt.sdk.basead.p1406ui.SimpleGuideToClickView;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18062f implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CountDownSkipIncentiveTaskView f66720a;

    public ViewOnClickListenerC18062f(CountDownSkipIncentiveTaskView countDownSkipIncentiveTaskView) {
        this.f66720a = countDownSkipIncentiveTaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        view.setOnClickListener(null);
        C18966d c18966d = this.f66720a.f69808a;
        if (c18966d != null) {
            c18966d.m77885c();
        }
        InterfaceC18059c interfaceC18059c = this.f66720a.f69809b;
        if (interfaceC18059c != null) {
            C17964n c17964n = ((C17963m) interfaceC18059c).f66483a;
            c17964n.f66488m = true;
            InterfaceC17953e interfaceC17953e = c17964n.f66470h;
            if (interfaceC17953e != null) {
                interfaceC17953e.mo76567a(16, c17964n.f66489n == 3 ? 42 : 13);
            }
        }
        CountDownSkipIncentiveTaskView countDownSkipIncentiveTaskView = this.f66720a;
        countDownSkipIncentiveTaskView.f69816i = true;
        C18060d c18060d = countDownSkipIncentiveTaskView.f69815h;
        if (c18060d != null) {
            c18060d.m78046a(c18060d.f70382e, c18060d.f70379b);
        } else {
            countDownSkipIncentiveTaskView.m77842b();
        }
        SimpleGuideToClickView simpleGuideToClickView = this.f66720a.f69817j;
        if (simpleGuideToClickView != null) {
            simpleGuideToClickView.setVisibility(8);
        }
    }
}
