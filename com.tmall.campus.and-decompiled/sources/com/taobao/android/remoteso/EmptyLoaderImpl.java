package com.taobao.android.remoteso;

import androidx.annotation.NonNull;
import com.taobao.android.remoteso.api.RSoException;
import com.taobao.android.remoteso.api.loader.LoadCallback;
import com.taobao.android.remoteso.api.loader.LoadResult;
import com.taobao.android.remoteso.api.loader.RSoLoaderInterface;

/* JADX INFO: loaded from: classes6.dex */
class EmptyLoaderImpl implements RSoLoaderInterface {
    private static final String TAG = "W/RemoteSo";

    @NonNull
    static final RSoLoaderInterface sFallbackLoader = new EmptyLoaderImpl();

    @Override // com.taobao.android.remoteso.api.loader.RSoLoaderInterface
    public boolean isLoaded(@NonNull String str) {
        return false;
    }

    @Override // com.taobao.android.remoteso.api.loader.RSoLoaderInterface
    @NonNull
    public LoadResult load(@NonNull String str) {
        try {
            System.loadLibrary(str);
            System.out.println("W/RemoteSoload() - empty impl, do System.loadLibrary(" + str + ")");
            return LoadResult.success(str);
        } catch (Throwable th) {
            RSoException rSoExceptionError = RSoException.error(1001, th);
            System.err.println("W/RemoteSoload() - empty impl, System.loadLibrary(" + str + ") caught exception=" + rSoExceptionError.getErrorMsg());
            return LoadResult.failure(str, rSoExceptionError);
        }
    }

    @Override // com.taobao.android.remoteso.api.loader.RSoLoaderInterface
    @NonNull
    public LoadResult loadSync(@NonNull String str) {
        return load(str);
    }

    @Override // com.taobao.android.remoteso.api.loader.RSoLoaderInterface
    public void loadAsync(@NonNull String str, @NonNull LoadCallback loadCallback) {
        if (loadCallback == null) {
            System.out.println("W/RemoteSoloadAsync() - empty impl, return , callback == null");
        } else {
            loadCallback.onLoadFinished(load(str));
        }
    }
}
