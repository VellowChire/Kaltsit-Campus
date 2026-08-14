package com.meishu.sdk.core.loader;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public interface IAdLoader {
    void destroy();

    Context getContext();

    IAdLoadListener getLoaderListener();

    void loadAd();
}
