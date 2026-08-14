package android.taobao.windvane.extra.p001uc.remotefetch;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.jsbridge.api.WVDevelopTool;
import android.taobao.windvane.trace.TraceUtils;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.remoteso.RemoteSo;
import com.taobao.android.remoteso.api.fetcher.FetchCallback;
import com.taobao.android.remoteso.api.fetcher.FetchResult;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class WVUCRemoteFetcher {
    public static volatile String sValidLocalUCPath;

    public interface WVUCFetcherCallback {
        void onFetchFail(Throwable th);

        void onFetchSuccess(String str);
    }

    public static boolean isValidRemoteSoPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static String fetchUCRemoteLocal() {
        TraceUtils.beginSection("fetchUCRemoteLocal");
        String strFetchUCRemoteLocalInternal = sValidLocalUCPath;
        if (!WVCommonConfig.commonConfig.enableCacheFetchLocalResult || TextUtils.isEmpty(strFetchUCRemoteLocalInternal)) {
            strFetchUCRemoteLocalInternal = fetchUCRemoteLocalInternal();
            sValidLocalUCPath = strFetchUCRemoteLocalInternal;
        }
        TraceUtils.endSection();
        return strFetchUCRemoteLocalInternal;
    }

    public static String fetchUCRemoteLocalInternal() {
        if (WVDevelopTool.isEnableUCRemoteDebug()) {
            String uCRemoteDebugFilePath = WVDevelopTool.getUCRemoteDebugFilePath();
            if (!TextUtils.isEmpty(uCRemoteDebugFilePath)) {
                TaoLog.m19e("WVUCRemoteFetcher", "use uc remote debug file path:" + uCRemoteDebugFilePath);
                return uCRemoteDebugFilePath;
            }
        }
        FetchResult fetchResultFetch = RemoteSo.fetcher().fetch("kernelu4_7z_uc");
        if (fetchResultFetch.isFetchSuccess() && isValidRemoteSoPath(fetchResultFetch.getLibFullPath())) {
            return fetchResultFetch.getLibFullPath();
        }
        return "";
    }

    public static boolean hasUCRemoteLocal() {
        return !TextUtils.isEmpty(fetchUCRemoteLocal());
    }

    public static void fetchUCRemote(final WVUCFetcherCallback wVUCFetcherCallback) {
        try {
            String strFetchUCRemoteLocal = fetchUCRemoteLocal();
            if (TextUtils.isEmpty(strFetchUCRemoteLocal) || !isValidRemoteSoPath(strFetchUCRemoteLocal)) {
                RemoteSo.fetcher().fetchAsync("kernelu4_7z_uc", new FetchCallback() { // from class: android.taobao.windvane.extra.uc.remotefetch.WVUCRemoteFetcher.1
                    @Override // com.taobao.android.remoteso.api.fetcher.FetchCallback
                    public void onFetchFinished(@NonNull FetchResult fetchResult) {
                        if (fetchResult.isFetchSuccess() && WVUCRemoteFetcher.isValidRemoteSoPath(fetchResult.getLibFullPath())) {
                            WVUCFetcherCallback wVUCFetcherCallback2 = wVUCFetcherCallback;
                            if (wVUCFetcherCallback2 != null) {
                                wVUCFetcherCallback2.onFetchSuccess(fetchResult.getLibFullPath());
                                return;
                            }
                            return;
                        }
                        WVUCFetcherCallback wVUCFetcherCallback3 = wVUCFetcherCallback;
                        if (wVUCFetcherCallback3 != null) {
                            wVUCFetcherCallback3.onFetchFail(fetchResult.getException());
                        }
                    }
                });
            } else if (wVUCFetcherCallback != null) {
                wVUCFetcherCallback.onFetchSuccess(strFetchUCRemoteLocal);
            }
        } catch (Throwable th) {
            if (wVUCFetcherCallback != null) {
                wVUCFetcherCallback.onFetchFail(th);
            }
        }
    }
}
