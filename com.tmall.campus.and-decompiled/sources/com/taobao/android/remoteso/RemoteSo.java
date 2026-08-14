package com.taobao.android.remoteso;

import androidx.annotation.NonNull;
import com.taobao.android.remoteso.api.fetcher.RSoFetcherInterface;
import com.taobao.android.remoteso.api.loader.RSoLoaderInterface;

/* JADX INFO: loaded from: classes6.dex */
public final class RemoteSo {
    public static final /* synthetic */ int $r8$clinit = 0;

    @NonNull
    private static volatile IRSoCore sCore;

    static {
        sCore = new EmptyRSoCore();
        try {
            sCore = Initializer.obtainInitializedCore();
        } catch (Throwable unused) {
            System.err.println("no loader, not in taobao env");
        }
    }

    @NonNull
    public static RSoLoaderInterface loader() {
        return sCore.loader();
    }

    @NonNull
    public static RSoFetcherInterface fetcher() {
        return sCore.fetcher();
    }

    @NonNull
    public static IRSoCore getCore() {
        return sCore;
    }
}
