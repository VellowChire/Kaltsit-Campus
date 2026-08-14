package com.android.taobao.zstd;

import androidx.annotation.NonNull;
import com.taobao.android.remoteso.RemoteSo;
import com.taobao.android.remoteso.api.loader.LoadCallback;
import com.taobao.android.remoteso.api.loader.LoadResult;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class ZstdLoader {
    public static AtomicBoolean isRemoteLoaded;
    public static boolean supportRemoteSo;

    static {
        try {
            int i = RemoteSo.$r8$clinit;
            supportRemoteSo = true;
            isRemoteLoaded = new AtomicBoolean(false);
        } catch (ClassNotFoundException unused) {
            supportRemoteSo = false;
        }
    }

    public static boolean isReady() {
        if (!supportRemoteSo) {
            return true;
        }
        if (!isRemoteLoaded.get()) {
            RemoteSo.loader().loadAsync("zstd", new LoadCallback() { // from class: com.android.taobao.zstd.ZstdLoader.1
                @Override // com.taobao.android.remoteso.api.loader.LoadCallback
                public void onLoadFinished(@NonNull LoadResult loadResult) {
                    ZstdLoader.isRemoteLoaded.set(loadResult.isLoadSuccess());
                }
            });
        }
        return isRemoteLoaded.get();
    }

    public static boolean load() {
        try {
            if (supportRemoteSo) {
                if (!isRemoteLoaded.get()) {
                    isRemoteLoaded.set(RemoteSo.loader().load("zstd").isLoadSuccess());
                }
                return isRemoteLoaded.get();
            }
            System.loadLibrary("zstd");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
