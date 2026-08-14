package com.meishu.sdk.core.p1175ad.banner;

import android.app.Activity;
import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.IAd;

/* JADX INFO: loaded from: classes5.dex */
public interface IBannerAd extends IAd {
    void setCloseButtonVisible(boolean z);

    void setWidthAndHeight(int i, int i2);

    void showAd(Activity activity, ViewGroup viewGroup);

    void showAd(ViewGroup viewGroup);
}
