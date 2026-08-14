package com.anythink.network.baidu.impression;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BDImpressionController implements BDImpressionInterface {

    /* JADX INFO: renamed from: e */
    private static final int f19197e = 0;

    /* JADX INFO: renamed from: f */
    private static final int f19198f = 50;

    /* JADX INFO: renamed from: a */
    private boolean f19199a;

    /* JADX INFO: renamed from: b */
    private int f19200b = 0;

    /* JADX INFO: renamed from: c */
    private int f19201c = 50;

    /* JADX INFO: renamed from: d */
    private Integer f19202d = null;

    @Override // com.anythink.network.baidu.impression.BDImpressionInterface
    public final int getImpressionMinPercentageViewed() {
        return this.f19201c;
    }

    @Override // com.anythink.network.baidu.impression.BDImpressionInterface
    public final int getImpressionMinTimeViewed() {
        return this.f19200b;
    }

    @Override // com.anythink.network.baidu.impression.BDImpressionInterface
    public final Integer getImpressionMinVisiblePx() {
        return this.f19202d;
    }

    @Override // com.anythink.network.baidu.impression.BDImpressionInterface
    public final boolean isImpressionRecorded() {
        return this.f19199a;
    }

    @Override // com.anythink.network.baidu.impression.BDImpressionInterface
    public abstract void recordImpression(View view);

    @Override // com.anythink.network.baidu.impression.BDImpressionInterface
    public final void setImpressionRecorded() {
        this.f19199a = true;
    }
}
