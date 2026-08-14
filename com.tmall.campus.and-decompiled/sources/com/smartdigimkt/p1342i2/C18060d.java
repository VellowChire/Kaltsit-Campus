package com.smartdigimkt.p1342i2;

import com.smartdigimkt.p1423v3.AbstractC19105b;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18060d extends AbstractC19105b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ CountDownSkipIncentiveTaskView f66717f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18060d(CountDownSkipIncentiveTaskView countDownSkipIncentiveTaskView, long j) {
        super(j);
        this.f66717f = countDownSkipIncentiveTaskView;
    }

    @Override // com.smartdigimkt.p1423v3.AbstractC19105b
    /* JADX INFO: renamed from: a */
    public final void mo76621a(long j) {
        CountDownSkipIncentiveTaskView countDownSkipIncentiveTaskView = this.f66717f;
        if (countDownSkipIncentiveTaskView.f69812e != null) {
            this.f66717f.f69812e.setText(String.format(countDownSkipIncentiveTaskView.getContext().getString(AbstractC19247k.m78322a(this.f66717f.getContext(), "myoffer_inctask_cts_time", "string")), Integer.valueOf((int) Math.ceil(j / 1000.0d))));
        }
    }

    @Override // com.smartdigimkt.p1423v3.AbstractC19105b
    /* JADX INFO: renamed from: a */
    public final void mo76620a() {
        CountDownSkipIncentiveTaskView countDownSkipIncentiveTaskView = this.f66717f;
        if (!countDownSkipIncentiveTaskView.f69816i) {
            countDownSkipIncentiveTaskView.f69816i = true;
        } else {
            countDownSkipIncentiveTaskView.m77842b();
        }
    }
}
