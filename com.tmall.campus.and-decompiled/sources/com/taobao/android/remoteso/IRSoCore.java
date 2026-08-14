package com.taobao.android.remoteso;

import androidx.annotation.NonNull;
import com.taobao.android.remoteso.api.assets.IRemoAssets;
import com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface;
import com.taobao.android.remoteso.api.loader.RSoLoaderInterface;

/* JADX INFO: loaded from: classes6.dex */
public interface IRSoCore {
    @NonNull
    RSoFetcherInterface fetcher();

    @NonNull
    RSoLoaderInterface loader();

    @NonNull
    IRemoAssets remoAssets();
}
