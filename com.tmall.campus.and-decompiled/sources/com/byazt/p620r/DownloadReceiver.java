package com.byazt.p620r;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p453j.AbstractC8488vf;
import com.byazt.p453j.C8487a;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10085i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 1028})
public class DownloadReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: vf */
    public static final String f43423vf = "DownloadReceiver";

    /* JADX INFO: renamed from: a */
    public Handler f43424a = new Handler(Looper.getMainLooper());

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
            if (C8763vf.m40744vf()) {
                C8763vf.m40742vf(f43423vf, "Received broadcast intent for android.intent.action.MEDIA_MOUNTED");
            }
            m46245vf(context, action);
        } else if (action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REPLACED")) {
            C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.r.DownloadReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    Uri data = intent.getData();
                    if (data == null) {
                        return;
                    }
                    String schemeSpecificPart = data.getSchemeSpecificPart();
                    InterfaceC10085i interfaceC10085iM46311t = C9693dt.m46296z().m46311t();
                    if (interfaceC10085iM46311t != null) {
                        interfaceC10085iM46311t.mo47806vf(context, schemeSpecificPart);
                    }
                    List<DownloadInfo> successedDownloadInfosWithMimeType = Downloader.getInstance(context).getSuccessedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK);
                    if (successedDownloadInfosWithMimeType != null) {
                        for (final DownloadInfo downloadInfo : successedDownloadInfosWithMimeType) {
                            if (downloadInfo != null && C9696t.m46487vf(downloadInfo, schemeSpecificPart)) {
                                InterfaceC9074ww downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
                                if (downloadNotificationEventListener != null && C7703w.m33564w(downloadNotificationEventListener.mo33453vf())) {
                                    downloadNotificationEventListener.mo33454vf(9, downloadInfo, schemeSpecificPart, "");
                                }
                                AbstractC8488vf abstractC8488vfM38826i = C8487a.m38822vf().m38826i(downloadInfo.getId());
                                if (abstractC8488vfM38826i != null) {
                                    abstractC8488vfM38826i.mo36352vf((BaseException) null, false);
                                }
                                if (C8187vf.m37102vf(downloadInfo.getId()).m37116vf("install_queue_enable", 0) == 1) {
                                    C9695mj.m46441vf().m46446vf(downloadInfo, schemeSpecificPart);
                                }
                                DownloadReceiver.this.f43424a.postDelayed(new Runnable() { // from class: com.byazt.r.DownloadReceiver.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.r.DownloadReceiver.1.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    if (downloadInfo.isSavePathRedirected()) {
                                                        C7703w.m33470a(downloadInfo);
                                                    }
                                                } catch (Throwable th) {
                                                    C8826qa.m41139vf(th);
                                                }
                                            }
                                        });
                                    }
                                }, 1000L);
                                return;
                            }
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m46245vf(final Context context, final String str) {
        if (C9018t.m42299xj()) {
            C9018t.m42269vf(new Runnable() { // from class: com.byazt.r.DownloadReceiver.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent(context, (Class<?>) DownloadHandlerService.class);
                        intent.setAction(str);
                        context.startService(intent);
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
            }, 2000L, TimeUnit.MILLISECONDS);
        }
    }
}
