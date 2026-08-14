package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.RewardExitConfirmDialogActivity;

/* JADX INFO: renamed from: com.smartdigimkt.r1.s4 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18718s4 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RewardExitConfirmDialogActivity f68710a;

    public ViewOnClickListenerC18718s4(RewardExitConfirmDialogActivity rewardExitConfirmDialogActivity) {
        this.f68710a = rewardExitConfirmDialogActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f68710a.finish();
        Runnable runnable = RewardExitConfirmDialogActivity.f69380b;
        if (runnable != null) {
            runnable.run();
        }
    }
}
