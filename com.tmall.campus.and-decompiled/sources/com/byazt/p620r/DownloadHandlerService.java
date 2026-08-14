package com.byazt.p620r;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import android.text.TextUtils;
import android.widget.Toast;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p453j.AbstractC8488vf;
import com.byazt.p453j.C8487a;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10085i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1449ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 1449})
public class DownloadHandlerService extends Service {

    /* JADX INFO: renamed from: vf */
    public static final String f43418vf = "DownloadHandlerService";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C9018t.m42271vf(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (C8763vf.m40744vf()) {
            C8763vf.m40734a(f43418vf, "onStartCommand");
        }
        m46243vf(C9018t.m42238k(), intent);
        stopSelf();
        return 2;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m46243vf(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return false;
        }
        int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
        intent.getIntExtra("extra_click_download_type", 0);
        InterfaceC10085i interfaceC10085iM46311t = C9693dt.m46296z().m46311t();
        InterfaceC9074ww downloadNotificationEventListener = Downloader.getInstance(this).getDownloadNotificationEventListener(intExtra);
        if (intent.getBooleanExtra("extra_from_notification", false) && C8187vf.m37102vf(intExtra).m37110a("notification_opt_2") == 1) {
            C8487a.m38822vf().m38832w(intExtra);
        }
        DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(intExtra);
        if (downloadInfo == null) {
            return false;
        }
        if (action.equals("android.ss.intent.action.DOWNLOAD_CLICK_CONTENT")) {
            m46237a(context, downloadInfo, interfaceC10085iM46311t, downloadNotificationEventListener);
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_OPEN")) {
            m46241vf(context, downloadInfo, interfaceC10085iM46311t, downloadNotificationEventListener);
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_CLICK_BTN")) {
            if (downloadInfo.getStatus() == 0) {
                return false;
            }
            m46241vf(context, downloadInfo, interfaceC10085iM46311t, downloadNotificationEventListener);
            if (downloadInfo.isDownloadOverStatus() && C8187vf.m37102vf(intExtra).m37116vf("no_hide_notification", 0) == 0 && (C8187vf.m37102vf(intExtra).m37110a("enable_notification_ui") < 2 || downloadInfo.getStatus() != -1)) {
                C8487a.m38822vf().m38828vf(intExtra);
                C8487a.m38822vf().m38832w(intExtra);
            }
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_DELETE")) {
            m46238t(context, downloadInfo, interfaceC10085iM46311t, downloadNotificationEventListener);
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_HIDE")) {
            C8487a.m38822vf().m38828vf(intExtra);
        } else if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
            C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.r.DownloadHandlerService.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(AdBaseConstants.MIME_APK);
                        arrayList.add("mime_type_plg");
                        Downloader.getInstance(C9018t.m42238k()).restartAllFailedDownloadTasks(arrayList);
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                }
            });
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static void m46240vf(Context context, DownloadInfo downloadInfo) {
        if (C7703w.m33475a(context.getApplicationContext()) && downloadInfo.isPauseReserveOnWifi()) {
            downloadInfo.stopPauseReserveOnWifi();
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m46242vf(Context context, final InterfaceC10085i interfaceC10085i, final DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        final InterfaceC9074ww downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
        if (interfaceC10085i == null && downloadNotificationEventListener == null) {
            return;
        }
        C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.r.DownloadHandlerService.2
            @Override // java.lang.Runnable
            public void run() {
                File file;
                String str;
                PackageInfo packageInfoM46470vf;
                try {
                    file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
                if (file.exists()) {
                    try {
                        if (C9018t.m42238k() == null || (packageInfoM46470vf = C9696t.m46470vf(downloadInfo, file)) == null) {
                            str = "";
                        } else {
                            str = packageInfoM46470vf.packageName;
                        }
                        InterfaceC10085i interfaceC10085i2 = interfaceC10085i;
                        if (interfaceC10085i2 != null) {
                            interfaceC10085i2.mo47804vf(downloadInfo.getId(), 3, str, -3, downloadInfo.getDownloadTime());
                        }
                        InterfaceC9074ww interfaceC9074ww = downloadNotificationEventListener;
                        if (interfaceC9074ww != null) {
                            interfaceC9074ww.mo33454vf(3, downloadInfo, str, "");
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        C8826qa.m41139vf(e2);
                        return;
                    }
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m46237a(Context context, DownloadInfo downloadInfo, InterfaceC10085i interfaceC10085i, InterfaceC9074ww interfaceC9074ww) {
        int id = downloadInfo.getId();
        InterfaceC9061n interfaceC9061nM42151ju = C9006dt.m42128vf().m42151ju(id);
        if (interfaceC9061nM42151ju != null) {
            try {
                if (interfaceC9061nM42151ju.mo33410vf(downloadInfo)) {
                    return;
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        Intent intent = new Intent(context, (Class<?>) DownloadTaskDeleteActivity.class);
        intent.putExtra("extra_click_download_ids", id);
        intent.addFlags(268435456);
        context.startActivity(intent);
        C8487a.m38822vf().m38828vf(id);
        downloadInfo.updateDownloadTime();
        if (interfaceC10085i != null) {
            interfaceC10085i.mo47804vf(id, 7, "", downloadInfo.getStatus(), downloadInfo.getDownloadTime());
        }
        if (interfaceC9074ww != null) {
            interfaceC9074ww.mo33454vf(7, downloadInfo, "", "");
        }
    }

    /* JADX INFO: renamed from: t */
    private void m46238t(Context context, DownloadInfo downloadInfo, InterfaceC10085i interfaceC10085i, InterfaceC9074ww interfaceC9074ww) {
        int id = downloadInfo.getId();
        Intent intent = new Intent(context, (Class<?>) DownloadTaskDeleteActivity.class);
        intent.putExtra("extra_click_download_ids", id);
        intent.addFlags(268435456);
        context.startActivity(intent);
        C8487a.m38822vf().m38828vf(id);
        downloadInfo.updateDownloadTime();
        if (interfaceC10085i != null) {
            interfaceC10085i.mo47804vf(id, 7, "", downloadInfo.getStatus(), downloadInfo.getDownloadTime());
        }
        if (interfaceC9074ww != null) {
            interfaceC9074ww.mo33454vf(7, downloadInfo, "", "");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m46239vf(Context context, int i, boolean z) {
        InterfaceC9061n interfaceC9061nM42151ju;
        if (z && (interfaceC9061nM42151ju = C9006dt.m42128vf().m42151ju(i)) != null) {
            try {
                DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
                if (downloadInfo != null) {
                    if (interfaceC9061nM42151ju.mo33408a(downloadInfo)) {
                        return;
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        if (C9696t.m46465vf(context, i, true) == 0) {
            Toast.makeText(context, "Open Fail!", 0).show();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46241vf(Context context, DownloadInfo downloadInfo, InterfaceC10085i interfaceC10085i, InterfaceC9074ww interfaceC9074ww) {
        AbstractC8488vf abstractC8488vfM38826i;
        int id = downloadInfo.getId();
        InterfaceC9061n interfaceC9061nM42151ju = C9006dt.m42128vf().m42151ju(id);
        if (AdBaseConstants.MIME_APK.equals(downloadInfo.getMimeType()) && interfaceC9061nM42151ju != null && C9696t.m46482vf(context, downloadInfo) && interfaceC9061nM42151ju.mo33409t(downloadInfo)) {
        }
        switch (downloadInfo.getStatus()) {
            case -4:
            case -1:
                if (C8187vf.m37102vf(id).m37110a("enable_notification_ui") >= 2 && downloadInfo.isOnlyWifi()) {
                    downloadInfo.setOnlyWifi(false);
                }
                Downloader.getInstance(context).restart(id);
                break;
            case -3:
                m46239vf(C9018t.m42238k(), id, true);
                m46242vf(context, interfaceC10085i, downloadInfo);
                if (C8187vf.m37102vf(id).m37116vf("notification_click_install_auto_cancel", 1) == 0 && (abstractC8488vfM38826i = C8487a.m38822vf().m38826i(id)) != null) {
                    abstractC8488vfM38826i.m38837mj();
                    abstractC8488vfM38826i.m38841vf(-3, null, false, true);
                } else {
                    C8487a.m38822vf().m38828vf(id);
                }
                break;
            case -2:
                if (C9006dt.m42128vf().m42149i(id)) {
                    Downloader.getInstance(context).resume(id);
                } else {
                    C9696t.m46480vf(downloadInfo, true, false);
                }
                if (interfaceC10085i != null) {
                    interfaceC10085i.mo47804vf(id, 6, "", downloadInfo.getStatus(), downloadInfo.getDownloadTime());
                }
                if (interfaceC9074ww != null) {
                    interfaceC9074ww.mo33454vf(6, downloadInfo, "", "");
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                Downloader.getInstance(context).pause(id);
                m46240vf(context, downloadInfo);
                if (interfaceC10085i != null) {
                    interfaceC10085i.mo47804vf(id, 5, "", downloadInfo.getStatus(), downloadInfo.getDownloadTime());
                }
                if (interfaceC9074ww != null) {
                    interfaceC9074ww.mo33454vf(5, downloadInfo, "", "");
                }
                break;
        }
    }
}
