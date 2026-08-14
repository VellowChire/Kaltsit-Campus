package p007cj.mobile.p013jt.core.download;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.HandlerThread;
import androidx.core.content.FileProvider;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p645s.DownloadInfo;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.track.C2283b;
import p007cj.mobile.p013jt.common.track.event.C2294h;
import p007cj.mobile.p013jt.common.utils.C2314g;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.jt.core.download.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2424g {

    /* JADX INFO: renamed from: h */
    public static final AtomicInteger f3557h = new AtomicInteger(10);

    /* JADX INFO: renamed from: a */
    public final HandlerC2419b f3558a;

    /* JADX INFO: renamed from: b */
    public C2418a f3559b;

    /* JADX INFO: renamed from: c */
    public final NotificationManager f3560c;

    /* JADX INFO: renamed from: d */
    public final LinkedBlockingQueue f3561d = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: e */
    public final ConcurrentHashMap f3562e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    public String f3563f = null;

    /* JADX INFO: renamed from: g */
    public final Context f3564g;

    public C2424g() {
        Context appContext = JuTuiAdSdk.getAppContext();
        this.f3564g = appContext;
        try {
            C2314g.m1490a(appContext.getApplicationContext());
        } catch (Exception e) {
            e.printStackTrace();
        }
        HandlerThread handlerThread = new HandlerThread("DownloadWorker");
        handlerThread.start();
        HandlerC2419b handlerC2419b = new HandlerC2419b(this, handlerThread.getLooper());
        this.f3558a = handlerC2419b;
        handlerC2419b.sendEmptyMessage(100);
        this.f3560c = (NotificationManager) this.f3564g.getSystemService(RemoteMessageConst.NOTIFICATION);
    }

    /* JADX INFO: renamed from: d */
    public static void m1630d() {
        File file = new File(JuTuiAdSdk.getAppContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "jutui_sdk");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        C2168a.m1342d("directory prepared.");
        File[] fileArrListFiles = file.listFiles(new C2420c(System.currentTimeMillis()));
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1632a() {
        C2418a c2418a = this.f3559b;
        this.f3559b = null;
        int i = c2418a.f3550j + 1;
        c2418a.f3550j = i;
        if (i >= 10) {
            m1631a(c2418a.f3544d, "下载失败", -1, -1, f3557h.getAndIncrement(), null, true);
            C2168a.m1341c("DownloadWorker", "Stop retry. url: " + c2418a.f3542b);
            this.f3562e.remove(c2418a.f3549i);
            return;
        }
        synchronized (this.f3561d) {
            this.f3561d.offer(c2418a);
            this.f3558a.removeMessages(101);
            this.f3558a.sendEmptyMessage(101);
        }
        C2168a.m1342d("Retry. url: " + c2418a.f3542b);
    }

    /* JADX INFO: renamed from: b */
    public final void m1634b() {
        PendingIntent broadcast;
        Intent intent = new Intent(this.f3564g, (Class<?>) C2421d.class);
        intent.putExtra("key", this.f3559b.f3549i);
        intent.setAction("com.jutui.ads.INSTALL_APK_START");
        intent.setPackage(this.f3564g.getPackageName());
        if (Build.VERSION.SDK_INT > 30) {
            Context context = this.f3564g;
            this.f3559b.getClass();
            broadcast = PendingIntent.getBroadcast(context, 0, intent, TTAdConstant.KEY_CLICK_AREA);
        } else {
            Context context2 = this.f3564g;
            this.f3559b.getClass();
            broadcast = PendingIntent.getBroadcast(context2, 0, intent, 268435456);
        }
        m1631a(this.f3559b.f3544d, "下载已完成，点击安装", -1, -1, 0, broadcast, false);
        if (C2325j1.m1519a(this.f3564g)) {
            C2418a c2418a = this.f3559b;
            if (c2418a.f3553m) {
                C2168a.m1336a(DownloadInfo.TAG, "Report dn_inst_start abandon(reported)");
            } else {
                c2418a.f3553m = true;
                C2283b.m1456a(c2418a.f3547g, new C2294h(c2418a.f3549i));
                C2168a.m1336a(DownloadInfo.TAG, "onInstallStart: 开始安装");
            }
            File file = new File(c2418a.f3542b);
            Context appContext = JuTuiAdSdk.getAppContext();
            C2168a.m1342d("Install apk " + file.getAbsolutePath());
            Intent intent2 = new Intent("android.intent.action.INSTALL_PACKAGE");
            Uri uriForFile = FileProvider.getUriForFile(appContext, appContext.getPackageName() + ".JuTuiFileProvider", file);
            intent2.addFlags(268435457);
            intent2.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
            appContext.startActivity(intent2);
        }
        this.f3559b = null;
    }

    /* JADX INFO: renamed from: c */
    public final C2418a m1635c() {
        C2418a c2418a;
        synchronized (this.f3561d) {
            c2418a = (C2418a) this.f3561d.poll();
        }
        return c2418a;
    }

    /* JADX INFO: renamed from: a */
    public final Notification m1631a(String str, String str2, int i, int i2, int i3, PendingIntent pendingIntent, boolean z) {
        String str3;
        Notification.Builder builder = new Notification.Builder(this.f3564g);
        ((NotificationManager) this.f3564g.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("com.jutui.ads", "下载进度通知", 4));
        builder.setChannelId("com.jutui.ads");
        if (i != -1) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(TextNode.PADDING_TEXT);
            sb.append(i);
            if (i2 == -1) {
                str3 = "";
            } else {
                str3 = "/" + i2;
            }
            sb.append(str3);
            sb.append("KB");
            str2 = sb.toString();
            builder.setProgress(i2, i, false);
        }
        if (pendingIntent != null) {
            builder.setContentIntent(pendingIntent);
        }
        builder.setContentTitle(str).setContentText(str2).setAutoCancel(z).setWhen(System.currentTimeMillis()).setOnlyAlertOnce(true).setPriority(0).setDefaults(-1).setSmallIcon(this.f3564g.getApplicationInfo().icon);
        Notification notificationBuild = builder.build();
        this.f3560c.notify(i3, notificationBuild);
        return notificationBuild;
    }

    /* JADX INFO: renamed from: a */
    public final void m1633a(boolean z) {
        if (this.f3559b == null) {
            return;
        }
        if (this.f3561d.isEmpty()) {
            if (z) {
                Context context = this.f3564g;
                int i = C1244R.string.jutui_notification_title_wait;
                Object[] objArr = new Object[1];
                String str = this.f3559b.f3544d;
                objArr[0] = str != null ? str : "";
                this.f3563f = context.getString(i, objArr);
                return;
            }
            Context context2 = this.f3564g;
            int i2 = C1244R.string.jutui_notification_title;
            Object[] objArr2 = new Object[1];
            String str2 = this.f3559b.f3544d;
            objArr2[0] = str2 != null ? str2 : "";
            this.f3563f = context2.getString(i2, objArr2);
            return;
        }
        if (z) {
            Context context3 = this.f3564g;
            int i3 = C1244R.string.jutui_notification_title_more_wait;
            Object[] objArr3 = new Object[2];
            String str3 = this.f3559b.f3544d;
            objArr3[0] = str3 != null ? str3 : "";
            objArr3[1] = Integer.valueOf(this.f3561d.size() + 1);
            this.f3563f = context3.getString(i3, objArr3);
            return;
        }
        Context context4 = this.f3564g;
        int i4 = C1244R.string.jutui_notification_title_more;
        Object[] objArr4 = new Object[2];
        String str4 = this.f3559b.f3544d;
        objArr4[0] = str4 != null ? str4 : "";
        objArr4[1] = Integer.valueOf(this.f3561d.size() + 1);
        this.f3563f = context4.getString(i4, objArr4);
    }
}
