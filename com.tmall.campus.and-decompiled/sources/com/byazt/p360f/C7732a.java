package com.byazt.p360f;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10085i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.f.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 85, 63})
public class C7732a {
    /* JADX INFO: renamed from: vf */
    public static void m33762vf(DownloadInfo downloadInfo) {
        m33761a(downloadInfo);
    }

    /* JADX INFO: renamed from: a */
    private static void m33761a(final DownloadInfo downloadInfo) {
        final Context contextM42238k = C9018t.m42238k();
        final int iM46465vf = (((!downloadInfo.isAutoResumed() || downloadInfo.isShowNotificationForNetworkResumed()) && !C9696t.m46455a(downloadInfo.getExtra()) && !TextUtils.isEmpty(downloadInfo.getMimeType()) && downloadInfo.getMimeType().equals(AdBaseConstants.MIME_APK)) || C8187vf.m37102vf(downloadInfo.getId()).m37116vf("auto_install_when_resume", 0) == 1) ? C9696t.m46465vf(contextM42238k, downloadInfo.getId(), false) : 2;
        C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.f.a.1
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC10085i interfaceC10085iM46311t = C9693dt.m46296z().m46311t();
                InterfaceC9074ww downloadNotificationEventListener = Downloader.getInstance(contextM42238k).getDownloadNotificationEventListener(downloadInfo.getId());
                if (interfaceC10085iM46311t == null && downloadNotificationEventListener == null) {
                    return;
                }
                File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                if (file.exists()) {
                    try {
                        PackageInfo packageInfoM46470vf = C9696t.m46470vf(downloadInfo, file);
                        if (packageInfoM46470vf != null) {
                            String packageName = (iM46465vf == 1 || TextUtils.isEmpty(downloadInfo.getPackageName())) ? packageInfoM46470vf.packageName : downloadInfo.getPackageName();
                            if (interfaceC10085iM46311t != null) {
                                interfaceC10085iM46311t.mo47804vf(downloadInfo.getId(), 1, packageName, -3, downloadInfo.getDownloadTime());
                            }
                            if (downloadNotificationEventListener != null) {
                                downloadNotificationEventListener.mo33454vf(1, downloadInfo, packageName, "");
                            }
                        }
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        });
    }
}
