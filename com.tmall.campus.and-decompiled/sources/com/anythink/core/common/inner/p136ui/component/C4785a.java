package com.anythink.core.common.inner.p136ui.component;

import android.view.View;
import com.anythink.core.basead.p106ui.web.WebProgressBarView;
import com.anythink.core.common.inner.p136ui.CountDownView;
import com.anythink.core.common.p121h.AbstractC4683y;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.component.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4785a {

    /* JADX INFO: renamed from: a */
    CountDownView f14418a;

    /* JADX INFO: renamed from: b */
    WebProgressBarView f14419b;

    /* JADX INFO: renamed from: c */
    int f14420c = 4;

    /* JADX INFO: renamed from: d */
    private AbstractC4683y f14421d;

    /* JADX INFO: renamed from: e */
    private long f14422e;

    public C4785a(AbstractC4683y abstractC4683y, CountDownView countDownView, WebProgressBarView webProgressBarView) {
        this.f14421d = abstractC4683y;
        this.f14418a = countDownView;
        this.f14419b = webProgressBarView;
    }

    /* JADX INFO: renamed from: a */
    public final void m11207a(long j) {
        this.f14422e = j;
        CountDownView countDownView = this.f14418a;
        if (countDownView != null) {
            countDownView.setDuration(j);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11208b(long j) {
        CountDownView countDownView = this.f14418a;
        if (countDownView != null) {
            countDownView.refresh(j);
        }
        WebProgressBarView webProgressBarView = this.f14419b;
        if (webProgressBarView != null) {
            long j2 = this.f14422e;
            if (j2 > 0) {
                webProgressBarView.setProgress((int) ((j * 100.0d) / j2));
            } else {
                webProgressBarView.setProgress(100);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11205a() {
        CountDownView countDownView = this.f14418a;
        if (countDownView != null) {
            countDownView.refreshToEnd();
        }
        WebProgressBarView webProgressBarView = this.f14419b;
        if (webProgressBarView != null) {
            webProgressBarView.setProgress(100);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11206a(int i) {
        this.f14420c = i;
        if (this.f14421d.m10658N() == 1 || this.f14421d.m10658N() == 4) {
            m11202a(this.f14418a, i);
        } else {
            m11202a(this.f14418a, 8);
        }
        if (this.f14421d.m10658N() == 2 || this.f14421d.m10658N() == 4) {
            m11202a(this.f14419b, i);
        } else {
            m11202a(this.f14419b, 8);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m11203b() {
        return this.f14421d.m10658N() == 1 || this.f14421d.m10658N() == 4;
    }

    /* JADX INFO: renamed from: c */
    private boolean m11204c() {
        return this.f14421d.m10658N() == 2 || this.f14421d.m10658N() == 4;
    }

    /* JADX INFO: renamed from: a */
    private static void m11202a(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        view.setVisibility(i);
    }
}
