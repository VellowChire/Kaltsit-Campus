package com.smartdigimkt.p1342i2;

import android.view.View;
import com.smartdigimkt.p1330g2.C17963m;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.j */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18066j implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CountDownSkipIncentiveTaskView f66724a;

    public ViewOnClickListenerC18066j(CountDownSkipIncentiveTaskView countDownSkipIncentiveTaskView) {
        this.f66724a = countDownSkipIncentiveTaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18059c interfaceC18059c = this.f66724a.f69809b;
        if (interfaceC18059c != null) {
            ((C17963m) interfaceC18059c).m76942a(-1L);
            ((C17963m) this.f66724a.f69809b).m76941a();
        }
    }
}
