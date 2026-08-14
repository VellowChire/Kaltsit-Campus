package com.byazt.p532mx;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p356et.C7702vf;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p535n.InterfaceC9077yz;
import com.byazt.p535n.InterfaceC9078z;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.EnumC11046w;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mx.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 63})
public class C9002a {
    public String globalDefaultSavePath;
    public String globalDefaultSaveTempPath;

    public static DownloadTask with(Context context) {
        Downloader.getInstance(context);
        return new DownloadTask();
    }

    public void pause(int i) {
        C9006dt.m42128vf().m42141dt(i);
    }

    public int getDownloadId(String str, String str2) {
        return C9006dt.m42128vf().m42161vf(str, str2);
    }

    public List<DownloadInfo> getDownloadInfoList(String str) {
        return C9006dt.m42128vf().m42162vf(str);
    }

    public void cancel(int i) {
        cancel(i, true);
    }

    public void cancel(int i, boolean z) {
        C9006dt.m42128vf().m42159t(i, z);
    }

    public void resume(int i) {
        C9006dt.m42128vf().m42173w(i);
    }

    public boolean canResume(int i) {
        return C9006dt.m42128vf().m42149i(i);
    }

    public void restart(int i) {
        C9006dt.m42128vf().m42154mj(i);
    }

    public void pauseAll() {
        C9006dt.m42128vf().m42158t();
    }

    public List<DownloadInfo> getFailedDownloadInfosWithMimeType(String str) {
        return C9006dt.m42128vf().m42132a(str);
    }

    public void restartAllFailedDownloadTasks(List<String> list) {
        C9006dt.m42128vf().m42171vf(list);
    }

    public void restartAllPauseReserveOnWifiDownloadTasks(List<String> list) {
        C9006dt.m42128vf().m42138a(list);
    }

    public long getCurBytes(int i) {
        return C9006dt.m42128vf().m42175y(i);
    }

    public int getStatus(int i) {
        return C9006dt.m42128vf().m42145g(i);
    }

    public boolean isDownloading(int i) {
        boolean zM42144fo;
        if (C7702vf.m33461vf(4194304)) {
            synchronized (this) {
                zM42144fo = C9006dt.m42128vf().m42144fo(i);
            }
            return zM42144fo;
        }
        return C9006dt.m42128vf().m42144fo(i);
    }

    public DownloadInfo getDownloadInfo(int i) {
        return C9006dt.m42128vf().m42176z(i);
    }

    public DownloadInfo getDownloadInfo(String str, String str2) {
        return C9006dt.m42128vf().m42131a(str, str2);
    }

    public InterfaceC9074ww getDownloadNotificationEventListener(int i) {
        return C9006dt.m42128vf().m42152l(i);
    }

    public void setDownloadNotificationEventListener(int i, InterfaceC9074ww interfaceC9074ww) {
        C9006dt.m42128vf().m42166vf(i, interfaceC9074ww);
    }

    public List<DownloadInfo> getSuccessedDownloadInfosWithMimeType(String str) {
        return C9006dt.m42128vf().m42157t(str);
    }

    public void clearDownloadData(int i) {
        C9006dt.m42128vf().m42142dt(i, true);
    }

    public void clearDownloadData(int i, boolean z) {
        C9006dt.m42128vf().m42142dt(i, z);
    }

    public void forceDownloadIngoreRecommendSize(int i) {
        C9006dt.m42128vf().m42146h(i);
    }

    @Deprecated
    public void removeTaskMainListener(int i) {
        C9006dt.m42128vf().m42164vf(i, null, EnumC11046w.MAIN, true);
    }

    public void removeMainThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42164vf(i, iDownloadListener, EnumC11046w.MAIN, false);
    }

    @Deprecated
    public void setMainThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42134a(i, iDownloadListener, EnumC11046w.MAIN, true);
    }

    @Deprecated
    public void setMainThreadListener(int i, IDownloadListener iDownloadListener, boolean z) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42165vf(i, iDownloadListener, EnumC11046w.MAIN, true, z);
    }

    public void addMainThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42134a(i, iDownloadListener, EnumC11046w.MAIN, false);
    }

    @Deprecated
    public void setSubThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42134a(i, iDownloadListener, EnumC11046w.SUB, true);
    }

    public void addSubThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42134a(i, iDownloadListener, EnumC11046w.SUB, false);
    }

    @Deprecated
    public void removeTaskSubListener(int i) {
        C9006dt.m42128vf().m42164vf(i, null, EnumC11046w.SUB, true);
    }

    public void removeSubThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42164vf(i, iDownloadListener, EnumC11046w.SUB, false);
    }

    @Deprecated
    public void removeTaskNotificationListener(int i) {
        C9006dt.m42128vf().m42164vf(i, null, EnumC11046w.NOTIFICATION, true);
    }

    public void removeNotificationListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42164vf(i, iDownloadListener, EnumC11046w.NOTIFICATION, false);
    }

    @Deprecated
    public void setNotificationListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42134a(i, iDownloadListener, EnumC11046w.NOTIFICATION, true);
    }

    public void addNotificationListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        C9006dt.m42128vf().m42134a(i, iDownloadListener, EnumC11046w.NOTIFICATION, false);
    }

    public boolean isDownloadSuccessAndFileNotExist(DownloadInfo downloadInfo) {
        return C9006dt.m42128vf().m42172vf(downloadInfo);
    }

    public boolean isHttpServiceInit() {
        return C9006dt.m42128vf().m42143dt();
    }

    public List<DownloadInfo> getUnCompletedDownloadInfosWithMimeType(String str) {
        return C9006dt.m42128vf().m42140dt(str);
    }

    public List<DownloadInfo> getDownloadingDownloadInfosWithMimeType(String str) {
        return C9006dt.m42128vf().m42148i(str);
    }

    public List<DownloadInfo> getAllDownloadInfo() {
        return C9006dt.m42128vf().m42147i();
    }

    public void destoryDownloader() {
        C9018t.m42270vf();
    }

    public void setLogLevel(int i) {
        C9006dt.m42128vf().m42155qa(i);
    }

    public void registerDownloadCacheSyncListener(InterfaceC9078z interfaceC9078z) {
        C9006dt.m42128vf().m42169vf(interfaceC9078z);
    }

    public void unRegisterDownloadCacheSyncListener(InterfaceC9078z interfaceC9078z) {
        C9006dt.m42128vf().m42137a(interfaceC9078z);
    }

    public boolean isDownloadCacheSyncSuccess() {
        return C9006dt.m42128vf().m42174w();
    }

    public void setDownloadInMultiProcess() {
        if (C7702vf.m33461vf(4194304)) {
            synchronized (this) {
                C9018t.m42208a();
            }
        } else {
            C9018t.m42208a();
        }
    }

    public IDownloadFileUriProvider getDownloadFileUriProvider(int i) {
        return C9006dt.m42128vf().m42150jq(i);
    }

    public void registerDownloaderProcessConnectedListener(InterfaceC9077yz interfaceC9077yz) {
        C9006dt.m42128vf().m42168vf(interfaceC9077yz);
    }

    public void unRegisterDownloaderProcessConnectedListener(InterfaceC9077yz interfaceC9077yz) {
        C9006dt.m42128vf().m42136a(interfaceC9077yz);
    }

    public boolean isDownloadServiceForeground(int i) {
        return C9006dt.m42128vf().m42156t(i).mo32848a();
    }

    public InterfaceC9011jq getReserveWifiStatusListener() {
        return C9018t.m42255sh();
    }

    public void setReserveWifiStatusListener(InterfaceC9011jq interfaceC9011jq) {
        C9018t.m42276vf(interfaceC9011jq);
    }

    public void setThrottleNetSpeed(int i, long j) {
        C9006dt.m42128vf().m42163vf(i, j);
    }

    public File getGlobalSaveDir() {
        return getGlobalSaveDir(this.globalDefaultSavePath, true);
    }

    public File getGlobalSaveTempDir() {
        return getGlobalSaveDir(this.globalDefaultSaveTempPath, false);
    }

    private File getGlobalSaveDir(String str, boolean z) {
        File file = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file2 = new File(str);
            try {
                if (!file2.exists()) {
                    file2.mkdirs();
                } else if (!file2.isDirectory()) {
                    if (!z) {
                        return null;
                    }
                    file2.delete();
                    file2.mkdirs();
                }
                return file2;
            } catch (Throwable unused) {
                file = file2;
                return file;
            }
        } catch (Throwable unused2) {
        }
    }

    public void setDefaultSavePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.globalDefaultSavePath = str;
    }

    public void setDefaultSaveTempPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.globalDefaultSaveTempPath = str;
    }
}
