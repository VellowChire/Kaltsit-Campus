package com.anythink.core.common.p202v.p203a;

import android.view.View;

/* JADX INFO: renamed from: com.anythink.core.common.v.a.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5165b {
    int getImpressionMinPercentageViewed();

    int getImpressionMinTimeViewed();

    Integer getImpressionMinVisiblePx();

    boolean isImpressionRecorded();

    void recordImpression(View view);

    void setImpressionRecorded();
}
