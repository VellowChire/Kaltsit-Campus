package com.taobao.android.remoteso.tbadapter;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import com.taobao.android.remoteso.RemoteSo;
import com.taobao.android.remoteso.api.fetcher.FetchResult;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public final class RSoTriverAdapter {
    @Nullable
    public static synchronized String obtainTriverJsiLibDir(@Nullable Context context) {
        if (context == null) {
            Log.e("RemoteSo", "RSoTriverAdapter, obtainTriverJsiLibDir, return lib dir, context == null");
            return null;
        }
        if (context.getApplicationContext() == null) {
            Log.e("RemoteSo", "RSoTriverAdapter, obtainTriverJsiLibDir, return lib dir, app == null");
            return null;
        }
        try {
            FetchResult fetchResultFetchSync = RemoteSo.fetcher().fetchSync("mnn_jsi");
            FetchResult fetchResultFetchSync2 = RemoteSo.fetcher().fetchSync("fcanvas_v8_jsi");
            String libFullPath = fetchResultFetchSync.getLibFullPath();
            String libFullPath2 = fetchResultFetchSync2.getLibFullPath();
            if (fetchResultFetchSync.isFetchSuccess() && fetchResultFetchSync2.isFetchSuccess()) {
                Log.e("RemoteSo", "RSoTriverAdapter, obtainTriverJsiLibDir, path = " + libFullPath2);
                return new File(libFullPath).getParent();
            }
        } catch (Throwable th) {
            Log.e("RSoTriverAdapter", "obtainTriverJsiLibDir", th);
        }
        Log.e("RemoteSo", "RSoTriverAdapter, obtainTriverJsiLibDir failed, return null");
        return null;
    }
}
