package org.android.spdy;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.anythink.core.common.p115b.C4541e;
import com.taobao.android.remoteso.RemoteSo;
import com.taobao.android.remoteso.api.fetcher.FetchCallback;
import com.taobao.android.remoteso.api.fetcher.FetchResult;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.adapter.SwitchConfig;
import org.android.netutil.UtilTool;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes8.dex */
public class SoInstallMgrSdk {
    private static final String QUIC_SO_NAME = "xquic";
    private static final String TAG = "tnetsdk.SoInstallMgrSdk";
    private static final String TNET_SO_NAME = "tnet";
    private static final String ZSTD_SO_NAME = "zstd";
    private static String mQuicSoPath;
    private static String mZstdSoPath;
    private static final AtomicBoolean isLocalSOInit = new AtomicBoolean(false);
    private static final CopyOnWriteArraySet<IPluginFetchCallback> quicListeners = new CopyOnWriteArraySet<>();
    static volatile long fetchLocalSOStartTime = 0;
    private static long fetchQuicTime = 0;
    static volatile boolean loadQuicSucc = false;
    static int loadQuicStat = -1;
    private static final AtomicBoolean isRemoteSOInit = new AtomicBoolean(false);
    static volatile long fetchRemoteSOStartTime = 0;
    private static long fetchZstdTime = 0;
    static int loadZstdStat = -1;

    public static boolean loadTnetSo() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            System.loadLibrary(TNET_SO_NAME);
            z = true;
        } catch (Throwable th) {
            th.printStackTrace();
            z = false;
        }
        spduLog.Tloge(TAG, null, "loadTnet so", "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "succ", Boolean.valueOf(z));
        return z;
    }

    public static void fetchLocalSoAndPluginLoad() {
        if (isLocalSOInit.compareAndSet(false, true)) {
            fetchLocalSOStartTime = System.currentTimeMillis();
            fetchQuicSoAndPluginLoad();
        }
    }

    public static void fetchRemoteSoAndPluginLoad() {
        if (isRemoteSOInit.compareAndSet(false, true)) {
            fetchRemoteSOStartTime = System.currentTimeMillis();
            fetchZstdSoAndPluginLoad();
        }
    }

    public static void fetchQuicSoAndPluginLoad() {
        if (!SwitchConfig.isNeedPluginLoadQuicSo()) {
            spduLog.Tloge(TAG, null, "disable load quic", "enable", Boolean.valueOf(SwitchConfig.isQuicSoPluginLoadEnable()), "process", UtilTool.getProcessName());
            loadQuicStat = 0;
            return;
        }
        try {
            RemoteSo.fetcher().fetchAsync(QUIC_SO_NAME, new FetchCallback() { // from class: org.android.spdy.SoInstallMgrSdk.1
                @Override // com.taobao.android.remoteso.api.fetcher.FetchCallback
                public void onFetchFinished(@NonNull FetchResult fetchResult) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long unused = SoInstallMgrSdk.fetchQuicTime = jCurrentTimeMillis - SoInstallMgrSdk.fetchLocalSOStartTime;
                    if (!TextUtils.isEmpty(fetchResult.getLibFullPath())) {
                        String unused2 = SoInstallMgrSdk.mQuicSoPath = fetchResult.getLibFullPath();
                        SoInstallMgrSdk.loadQuicSucc = SpdyAgent.pluginLoadQuicSo(SoInstallMgrSdk.mQuicSoPath);
                        SoInstallMgrSdk.loadQuicStat = SoInstallMgrSdk.loadQuicSucc ? 1 : 2;
                    } else {
                        SoInstallMgrSdk.loadQuicStat = fetchResult.getException().getErrorCode();
                    }
                    spduLog.Tloge(SoInstallMgrSdk.TAG, null, "[RemoteXquic] succ=" + SoInstallMgrSdk.loadQuicSucc, "stat", Integer.valueOf(SoInstallMgrSdk.loadQuicStat), FileProvider.ATTR_PATH, SoInstallMgrSdk.mQuicSoPath, "fetch", Long.valueOf(SoInstallMgrSdk.fetchQuicTime), MUSEvent.ON_LOAD, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    Iterator it = SoInstallMgrSdk.quicListeners.iterator();
                    while (it.hasNext()) {
                        try {
                            ((IPluginFetchCallback) it.next()).onFetchFinished(SoInstallMgrSdk.loadQuicSucc, null);
                        } catch (Exception e) {
                            spduLog.Tloge(SoInstallMgrSdk.TAG, null, "listener exception", e);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            loadQuicStat = 3;
            spduLog.Tloge(TAG, null, "[RemoteXquic] fail", "qcStat", 3, C4541e.f11120a, th);
        }
    }

    public static void fetchZstdSoAndPluginLoad() {
        if (!SwitchConfig.isZstdSoPluginLoadEnable()) {
            loadZstdStat = 0;
            return;
        }
        try {
            RemoteSo.fetcher().fetchAsync(ZSTD_SO_NAME, new FetchCallback() { // from class: org.android.spdy.SoInstallMgrSdk.2
                @Override // com.taobao.android.remoteso.api.fetcher.FetchCallback
                public void onFetchFinished(@NonNull FetchResult fetchResult) {
                    long unused = SoInstallMgrSdk.fetchZstdTime = System.currentTimeMillis() - SoInstallMgrSdk.fetchRemoteSOStartTime;
                    if (!TextUtils.isEmpty(fetchResult.getLibFullPath())) {
                        String unused2 = SoInstallMgrSdk.mZstdSoPath = fetchResult.getLibFullPath();
                        boolean zPluginLoadZstdSo = SpdyAgent.pluginLoadZstdSo(SoInstallMgrSdk.mZstdSoPath);
                        SoInstallMgrSdk.loadZstdStat = zPluginLoadZstdSo ? 1 : 2;
                        spduLog.Tloge(SoInstallMgrSdk.TAG, null, "[RemoteZstd] succ=" + zPluginLoadZstdSo, FileProvider.ATTR_PATH, SoInstallMgrSdk.mZstdSoPath);
                        return;
                    }
                    int errorCode = fetchResult.getException().getErrorCode();
                    SoInstallMgrSdk.loadZstdStat = errorCode;
                    spduLog.Tloge(SoInstallMgrSdk.TAG, null, "[RemoteZstd] path null", TLogEventConst.PARAM_ERR_CODE, Integer.valueOf(errorCode));
                }
            });
        } catch (Throwable th) {
            loadZstdStat = 3;
            spduLog.Tloge(TAG, null, "[RemoteZstd] fail", C4541e.f11120a, th);
        }
    }

    public static void registerQuicListener(IPluginFetchCallback iPluginFetchCallback) {
        if (iPluginFetchCallback != null) {
            quicListeners.add(iPluginFetchCallback);
        }
    }

    public static void unregisterQuicListener(IPluginFetchCallback iPluginFetchCallback) {
        quicListeners.remove(iPluginFetchCallback);
    }

    public static Long getFetchZstdTime() {
        long jCurrentTimeMillis = fetchZstdTime;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - fetchRemoteSOStartTime;
        }
        return Long.valueOf(jCurrentTimeMillis);
    }

    public static Long getFetchQuicTime() {
        long jCurrentTimeMillis = fetchQuicTime;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - fetchLocalSOStartTime;
        }
        return Long.valueOf(jCurrentTimeMillis);
    }
}
