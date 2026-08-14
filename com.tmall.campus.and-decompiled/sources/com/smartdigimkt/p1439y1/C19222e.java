package com.smartdigimkt.p1439y1;

import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;

/* JADX INFO: renamed from: com.smartdigimkt.y1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19222e {

    /* JADX INFO: renamed from: a */
    public final AbstractC18075d f70831a;

    /* JADX INFO: renamed from: b */
    public final CountDownView f70832b;

    /* JADX INFO: renamed from: c */
    public final WebProgressBarView f70833c;

    /* JADX INFO: renamed from: d */
    public long f70834d;

    public C19222e(AbstractC18075d abstractC18075d, CountDownView countDownView, WebProgressBarView webProgressBarView) {
        this.f70831a = abstractC18075d;
        this.f70832b = countDownView;
        this.f70833c = webProgressBarView;
    }

    /* JADX INFO: renamed from: a */
    public final void m78207a(int i) {
        long j = this.f70831a.f66885e1;
        if (j == 1 || j == 4) {
            CountDownView countDownView = this.f70832b;
            if (countDownView != null && countDownView.getVisibility() != i) {
                countDownView.setVisibility(i);
            }
        } else {
            CountDownView countDownView2 = this.f70832b;
            if (countDownView2 != null && countDownView2.getVisibility() != 8) {
                countDownView2.setVisibility(8);
            }
        }
        long j2 = this.f70831a.f66885e1;
        if (j2 == 2 || j2 == 4) {
            WebProgressBarView webProgressBarView = this.f70833c;
            if (webProgressBarView == null || webProgressBarView.getVisibility() == i) {
                return;
            }
            webProgressBarView.setVisibility(i);
            return;
        }
        WebProgressBarView webProgressBarView2 = this.f70833c;
        if (webProgressBarView2 == null || webProgressBarView2.getVisibility() == 8) {
            return;
        }
        webProgressBarView2.setVisibility(8);
    }
}
