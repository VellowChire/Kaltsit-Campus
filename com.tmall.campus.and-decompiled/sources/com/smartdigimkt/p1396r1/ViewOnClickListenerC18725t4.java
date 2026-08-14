package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.RewardExitConfirmDialogActivity;

/* JADX INFO: renamed from: com.smartdigimkt.r1.t4 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18725t4 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RewardExitConfirmDialogActivity f68718a;

    public ViewOnClickListenerC18725t4(RewardExitConfirmDialogActivity rewardExitConfirmDialogActivity) {
        this.f68718a = rewardExitConfirmDialogActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f68718a.finish();
    }
}
