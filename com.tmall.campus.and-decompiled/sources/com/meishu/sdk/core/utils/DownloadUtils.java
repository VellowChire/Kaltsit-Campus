package com.meishu.sdk.core.utils;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.byazt.p439il.AdBaseConstants;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.download.C15962a;
import com.meishu.sdk.core.download.C15963b;
import com.meishu.sdk.core.download.C15965d;
import com.meishu.sdk.core.download.C15967f;
import com.meishu.sdk.core.download.InterfaceC15969h;
import com.meishu.sdk.core.p1175ad.recycler.DownloadStatusListener;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.SafeBroadcastReceiver;
import com.taobao.android.dinamic.DinamicConstant;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadUtils {

    /* JADX INFO: renamed from: h */
    public static Map<Integer, C16097l0> f60038h = new HashMap();

    /* JADX INFO: renamed from: i */
    public static final ConcurrentHashMap<String, C16082g0> f60039i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: j */
    public static final ConcurrentHashMap<String, DownloadStatusListener> f60040j = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: k */
    public static final ConcurrentHashMap<String, DownloadStatusListener> f60041k = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: l */
    public static int f60042l = 0;

    /* JADX INFO: renamed from: a */
    public NotificationManager f60043a;

    /* JADX INFO: renamed from: b */
    public RemoteViews f60044b;

    /* JADX INFO: renamed from: c */
    public Notification f60045c;

    /* JADX INFO: renamed from: d */
    public Handler f60046d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    public long f60047e;

    /* JADX INFO: renamed from: f */
    public long f60048f;

    /* JADX INFO: renamed from: g */
    public boolean f60049g;

    public static class InstallSuccessReceiver extends SafeBroadcastReceiver {

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.DownloadUtils$InstallSuccessReceiver$a */
        public class C16049a extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DownloadStatusListener f60050a;

            public C16049a(InstallSuccessReceiver installSuccessReceiver, DownloadStatusListener downloadStatusListener) {
                this.f60050a = downloadStatusListener;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                this.f60050a.onInstallSuccess();
            }
        }

        @Override // com.meishu.sdk.core.safe.SafeBroadcastReceiver
        /* JADX INFO: renamed from: a */
        public void mo71691a(Context context, Intent intent) {
            String[] strArr;
            if (intent != null) {
                try {
                    String action = intent.getAction();
                    intent.getPackage();
                    LogUtil.m71804i("DownloadUtils", "InstallSuccessReceiver." + action);
                    if ("android.intent.action.PACKAGE_ADDED".equals(action)) {
                        String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                        Map<Integer, C16097l0> map = DownloadUtils.f60038h;
                        C16082g0 c16082g0 = TextUtils.isEmpty(schemeSpecificPart) ? null : DownloadUtils.f60039i.get(schemeSpecificPart);
                        if (c16082g0 != null && (strArr = c16082g0.f60196a) != null) {
                            LogUtil.m71801d("DownloadUtils", "Report send dn_inst_succ");
                            for (String str : strArr) {
                                if (!TextUtils.isEmpty(str)) {
                                    C16063a0.m71815a(context, str, new C16087i());
                                }
                            }
                        }
                        DownloadStatusListener downloadStatusListenerRemove = DownloadUtils.f60041k.remove(schemeSpecificPart);
                        if (downloadStatusListenerRemove != null) {
                            new Handler(Looper.getMainLooper()).post(new C16049a(this, downloadStatusListenerRemove));
                        }
                        if (TextUtils.isEmpty(schemeSpecificPart)) {
                            return;
                        }
                        DownloadUtils.f60039i.remove(schemeSpecificPart);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public class NotificationClickReceiver extends SafeBroadcastReceiver {
        public NotificationClickReceiver() {
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
        @Override // com.meishu.sdk.core.safe.SafeBroadcastReceiver
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo71691a(Context context, Intent intent) {
            C15963b c15963b;
            C15962a c15962a;
            C15965d c15965dM71695b;
            C15963b c15963b2;
            try {
                String action = intent.getAction();
                DownloadUtils downloadUtils = DownloadUtils.this;
                long jCurrentTimeMillis = System.currentTimeMillis();
                DownloadUtils downloadUtils2 = DownloadUtils.this;
                downloadUtils.f60048f = jCurrentTimeMillis - downloadUtils2.f60047e;
                downloadUtils2.f60047e = System.currentTimeMillis();
                if (DownloadUtils.this.f60048f < 500) {
                    return;
                }
                String stringExtra = intent.getStringExtra("notify_url");
                byte b = 0;
                int intExtra = intent.getIntExtra("notify_id", 0);
                int iHashCode = action.hashCode();
                if (iHashCode != 1099814334) {
                    if (iHashCode != 1111837832) {
                        b = (iHashCode == 1777068973 && action.equals("ACTION_DOWNLOAD_INSTALL")) ? (byte) 2 : (byte) -1;
                    } else if (action.equals("ACTION_DOWNLOAD_PAUSE")) {
                    }
                } else if (action.equals("ACTION_DOWNLOAD_CACEL")) {
                    b = 1;
                }
                if (b != 0) {
                    if (b == 1) {
                        C15962a.a.f59833a.m71694a(stringExtra);
                        NotificationManager notificationManager = DownloadUtils.this.f60043a;
                        if (notificationManager != null) {
                            notificationManager.cancel(intExtra);
                        }
                        DownloadUtils.f60038h.remove(Integer.valueOf(DownloadUtils.m71793a(stringExtra)));
                        return;
                    }
                    if (b == 2 && (c15965dM71695b = (c15962a = C15962a.a.f59833a).m71695b(stringExtra)) != null && (c15963b2 = c15965dM71695b.f59845a) != null && c15963b2.f59840g == 5) {
                        c15962a.m71694a(stringExtra);
                        NotificationManager notificationManager2 = DownloadUtils.this.f60043a;
                        if (notificationManager2 != null) {
                            notificationManager2.cancel(intExtra);
                        }
                        DownloadUtils.m71796a(context, stringExtra);
                        DownloadUtils.f60038h.remove(Integer.valueOf(DownloadUtils.m71793a(stringExtra)));
                        return;
                    }
                    return;
                }
                C15965d c15965dM71695b2 = C15962a.a.f59833a.m71695b(stringExtra);
                if (c15965dM71695b2 != null && (c15963b = c15965dM71695b2.f59845a) != null) {
                    int identifier = context.getResources().getIdentifier("ms_notification_pause", "id", context.getPackageName());
                    if (identifier == 0) {
                        identifier = C15841R.id.ms_notification_pause;
                    }
                    if (c15963b.f59840g == 3) {
                        c15965dM71695b2.m71697a();
                        RemoteViews remoteViews = DownloadUtils.this.f60044b;
                        if (remoteViews != null) {
                            remoteViews.setTextViewText(identifier, "暂停");
                        }
                    } else {
                        c15965dM71695b2.f59847c.remove(c15965dM71695b2);
                        C15963b c15963b3 = c15965dM71695b2.f59845a;
                        int i = c15963b3.f59840g;
                        if (i == 1) {
                            c15963b3.f59840g = 3;
                            C15965d.f59844g.post(new C15967f(c15965dM71695b2, c15963b3));
                        } else if (i == 2) {
                            c15963b3.f59840g = 3;
                        }
                        RemoteViews remoteViews2 = DownloadUtils.this.f60044b;
                        if (remoteViews2 != null) {
                            remoteViews2.setTextViewText(identifier, "继续");
                        }
                    }
                }
                if (DownloadUtils.this.f60043a == null || !DownloadUtils.f60038h.containsKey(Integer.valueOf(intExtra))) {
                    return;
                }
                DownloadUtils.this.f60043a.notify(intExtra, DownloadUtils.f60038h.get(Integer.valueOf(intExtra)).f60220a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.DownloadUtils$b */
    public class C16051b extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ DownloadStatusListener f60067a;

        public C16051b(DownloadStatusListener downloadStatusListener) {
            this.f60067a = downloadStatusListener;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            this.f60067a.onInstallStart();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.DownloadUtils$c */
    public static class C16052c {

        /* JADX INFO: renamed from: a */
        public static final DownloadUtils f60068a = new DownloadUtils();
    }

    /* JADX INFO: renamed from: a */
    public static void m71797a(DownloadUtils downloadUtils, String str, Context context, String str2, String str3) {
        C16097l0 c16097l0;
        downloadUtils.getClass();
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("ACTION_DOWNLOAD_PAUSE");
            intentFilter.addAction("ACTION_DOWNLOAD_CACEL");
            intentFilter.addAction("ACTION_DOWNLOAD_INSTALL");
            context.registerReceiver(downloadUtils.new NotificationClickReceiver(), intentFilter);
            m71794a(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        downloadUtils.f60043a = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
        NotificationChannel notificationChannel = new NotificationChannel("ms_download", "正在下载应用" + str2 + "...", 4);
        notificationChannel.setSound(null, null);
        downloadUtils.f60043a.createNotificationChannel(notificationChannel);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context.getApplicationContext(), "ms_download");
        builder.setContentTitle("正在下载应用" + str2 + "...");
        try {
            builder.setSmallIcon(R.drawable.stat_sys_download);
        } catch (Throwable unused) {
        }
        builder.setAutoCancel(true);
        downloadUtils.f60045c = builder.build();
        int identifier = context.getResources().getIdentifier("ms_notification_item", DinamicConstant.DEFAULT_TEMPLATE_TYPE, context.getPackageName());
        if (identifier == 0) {
            downloadUtils.f60044b = new RemoteViews(context.getPackageName(), C15841R.layout.ms_notification_item);
        } else {
            downloadUtils.f60044b = new RemoteViews(context.getPackageName(), identifier);
        }
        int identifier2 = context.getResources().getIdentifier("ms_notification_title", "id", context.getPackageName());
        int identifier3 = context.getResources().getIdentifier("ms_notification_cancel", "id", context.getPackageName());
        int identifier4 = context.getResources().getIdentifier("ms_notification_pause", "id", context.getPackageName());
        int identifier5 = context.getResources().getIdentifier("ms_notification_progressText", "id", context.getPackageName());
        int identifier6 = context.getResources().getIdentifier("ms_notification_pregressBar", "id", context.getPackageName());
        int identifier7 = context.getResources().getIdentifier("ms_notification_rootView", "id", context.getPackageName());
        if (identifier2 != 0) {
            downloadUtils.f60044b.setTextViewText(identifier2, "正在下载:" + str2 + "...");
        } else {
            downloadUtils.f60044b.setTextViewText(C15841R.id.ms_notification_title, "正在下载:" + str2 + "...");
        }
        if (identifier3 != 0) {
            downloadUtils.f60044b.setViewVisibility(identifier3, 0);
        } else {
            downloadUtils.f60044b.setViewVisibility(C15841R.id.ms_notification_cancel, 0);
        }
        if (identifier4 != 0) {
            downloadUtils.f60044b.setViewVisibility(identifier4, 0);
        } else {
            downloadUtils.f60044b.setViewVisibility(C15841R.id.ms_notification_pause, 0);
        }
        if (identifier5 != 0) {
            downloadUtils.f60044b.setTextViewText(identifier5, "0%");
        } else {
            downloadUtils.f60044b.setTextViewText(C15841R.id.ms_notification_progressText, "0%");
        }
        if (identifier6 != 0) {
            downloadUtils.f60044b.setProgressBar(identifier6, 100, 0, false);
        } else {
            downloadUtils.f60044b.setProgressBar(C15841R.id.ms_notification_pregressBar, 100, 0, false);
        }
        int iM71793a = m71793a(str);
        f60042l = iM71793a;
        Intent intent = new Intent();
        intent.setAction("ACTION_DOWNLOAD_PAUSE");
        intent.putExtra("notify_id", iM71793a);
        intent.putExtra("notify_url", str);
        int i = Build.VERSION.SDK_INT;
        PendingIntent broadcast = i >= 31 ? PendingIntent.getBroadcast(context, f60042l, intent, 201326592) : PendingIntent.getBroadcast(context, f60042l, intent, AMapEngineUtils.HALF_MAX_P20_WIDTH);
        if (identifier4 == 0) {
            identifier4 = C15841R.id.ms_notification_pause;
        }
        downloadUtils.f60044b.setOnClickPendingIntent(identifier4, broadcast);
        Intent intent2 = new Intent();
        intent2.setAction("ACTION_DOWNLOAD_CACEL");
        intent2.putExtra("notify_id", iM71793a);
        intent2.putExtra("notify_url", str);
        PendingIntent broadcast2 = i >= 31 ? PendingIntent.getBroadcast(context, f60042l, intent2, 335544320) : PendingIntent.getBroadcast(context, f60042l, intent2, 268435456);
        if (identifier3 == 0) {
            identifier3 = C15841R.id.ms_notification_cancel;
        }
        downloadUtils.f60044b.setOnClickPendingIntent(identifier3, broadcast2);
        Intent intent3 = new Intent();
        intent3.setAction("ACTION_DOWNLOAD_INSTALL");
        intent3.putExtra("notify_id", iM71793a);
        intent3.putExtra("notify_url", str);
        PendingIntent broadcast3 = i >= 31 ? PendingIntent.getBroadcast(context, f60042l, intent3, 201326592) : PendingIntent.getBroadcast(context, f60042l, intent3, AMapEngineUtils.HALF_MAX_P20_WIDTH);
        if (identifier7 == 0) {
            identifier7 = C15841R.id.ms_notification_rootView;
        }
        downloadUtils.f60044b.setOnClickPendingIntent(identifier7, broadcast3);
        if (f60038h.containsKey(Integer.valueOf(iM71793a)) && (c16097l0 = f60038h.get(Integer.valueOf(iM71793a))) != null) {
            c16097l0.f60220a = downloadUtils.f60045c;
            f60038h.put(Integer.valueOf(iM71793a), c16097l0);
        }
        Notification notification = downloadUtils.f60045c;
        notification.contentView = downloadUtils.f60044b;
        downloadUtils.f60043a.notify(iM71793a, notification);
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.DownloadUtils$a */
    public class C16050a implements InterfaceC15969h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f60052a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String[] f60053b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f60054c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f60055d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f60056e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String[] f60057f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String[] f60058g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ String[] f60059h;

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.DownloadUtils$a$a */
        public class a extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DownloadStatusListener f60061a;

            public a(C16050a c16050a, DownloadStatusListener downloadStatusListener) {
                this.f60061a = downloadStatusListener;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                this.f60061a.onDownloadStart();
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.DownloadUtils$a$b */
        public class b extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C15963b f60062a;

            public b(C15963b c15963b) {
                this.f60062a = c15963b;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    C15963b c15963b = this.f60062a;
                    int i = (int) (((c15963b.f59839f * 1.0f) / c15963b.f59838e) * 100.0f);
                    if (i > 100) {
                        i = 100;
                    }
                    DownloadStatusListener downloadStatusListener = DownloadUtils.f60040j.get(C16050a.this.f60052a);
                    if (downloadStatusListener != null) {
                        downloadStatusListener.onDownloadProgress(i);
                    }
                    C16050a c16050a = C16050a.this;
                    DownloadUtils downloadUtils = DownloadUtils.this;
                    if (downloadUtils.f60043a == null || downloadUtils.f60044b == null) {
                        return;
                    }
                    int iM71828a = C16064a1.m71828a(c16050a.f60054c, "ms_notification_progressText");
                    int iM71828a2 = C16064a1.m71828a(C16050a.this.f60054c, "ms_notification_pregressBar");
                    if (iM71828a == 0) {
                        iM71828a = C15841R.id.ms_notification_progressText;
                    }
                    if (iM71828a2 == 0) {
                        iM71828a2 = C15841R.id.ms_notification_pregressBar;
                    }
                    DownloadUtils.this.f60044b.setTextViewText(iM71828a, i + "%");
                    DownloadUtils.this.f60044b.setProgressBar(iM71828a2, 100, i, false);
                    int iM71793a = DownloadUtils.m71793a(this.f60062a.f59834a);
                    if (DownloadUtils.f60038h.containsKey(Integer.valueOf(iM71793a))) {
                        DownloadUtils.this.f60043a.notify(iM71793a, DownloadUtils.f60038h.get(Integer.valueOf(iM71793a)).f60220a);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.DownloadUtils$a$c */
        public class c extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DownloadStatusListener f60064a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f60065b;

            public c(C16050a c16050a, DownloadStatusListener downloadStatusListener, String str) {
                this.f60064a = downloadStatusListener;
                this.f60065b = str;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                this.f60064a.onDownloadError(this.f60065b);
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.DownloadUtils$a$d */
        public class d extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DownloadStatusListener f60066a;

            public d(C16050a c16050a, DownloadStatusListener downloadStatusListener) {
                this.f60066a = downloadStatusListener;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                this.f60066a.onDownloadFinish();
            }
        }

        public C16050a(String str, String[] strArr, Context context, String str2, String str3, String[] strArr2, String[] strArr3, String[] strArr4) {
            this.f60052a = str;
            this.f60053b = strArr;
            this.f60054c = context;
            this.f60055d = str2;
            this.f60056e = str3;
            this.f60057f = strArr2;
            this.f60058g = strArr3;
            this.f60059h = strArr4;
        }

        @Override // com.meishu.sdk.core.download.InterfaceC15969h
        /* JADX INFO: renamed from: a */
        public void mo71704a(File file, C15963b c15963b) {
            try {
                DownloadStatusListener downloadStatusListenerRemove = DownloadUtils.f60040j.remove(this.f60052a);
                if (downloadStatusListenerRemove != null) {
                    DownloadUtils.this.f60046d.post(new d(this, downloadStatusListenerRemove));
                }
                DownloadUtils downloadUtils = DownloadUtils.this;
                Context context = this.f60054c;
                downloadUtils.f60046d.post(new C16102n(downloadUtils, c15963b.f59834a, context));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.core.download.InterfaceC15969h
        /* JADX INFO: renamed from: b */
        public void mo71705b(C15963b c15963b) {
            try {
                DownloadStatusListener downloadStatusListener = DownloadUtils.f60040j.get(this.f60052a);
                if (downloadStatusListener != null) {
                    DownloadUtils.this.f60046d.post(new a(this, downloadStatusListener));
                }
                if (DownloadUtils.f60038h == null) {
                    DownloadUtils.f60038h = new HashMap();
                }
                if (DownloadUtils.f60038h.containsKey(Integer.valueOf(DownloadUtils.m71793a(this.f60052a)))) {
                    return;
                }
                try {
                    if (this.f60053b != null) {
                        LogUtil.m71801d("DownloadUtils", "Report send dn_start");
                        for (String str : this.f60053b) {
                            if (!TextUtils.isEmpty(str)) {
                                C16063a0.m71815a(this.f60054c, str, new C16087i());
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C16097l0 c16097l0 = new C16097l0();
                c16097l0.f60221b = this.f60055d;
                c16097l0.f60222c = this.f60056e;
                c16097l0.f60223d = this.f60053b;
                c16097l0.f60224e = this.f60057f;
                c16097l0.f60225f = this.f60058g;
                c16097l0.f60226g = this.f60059h;
                DownloadUtils.f60038h.put(Integer.valueOf(DownloadUtils.m71793a(this.f60052a)), c16097l0);
                DownloadUtils.m71797a(DownloadUtils.this, this.f60052a, this.f60054c, this.f60055d, this.f60056e);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.core.download.InterfaceC15969h
        /* JADX INFO: renamed from: a */
        public void mo71702a(C15963b c15963b) {
            DownloadUtils.this.f60046d.post(new b(c15963b));
        }

        @Override // com.meishu.sdk.core.download.InterfaceC15969h
        /* JADX INFO: renamed from: a */
        public void mo71703a(C15963b c15963b, String str) {
            try {
                LogUtil.m71802e("DownloadUtils", "err=" + str);
                DownloadStatusListener downloadStatusListenerRemove = DownloadUtils.f60040j.remove(this.f60052a);
                if (downloadStatusListenerRemove != null) {
                    DownloadUtils.this.f60046d.post(new c(this, downloadStatusListenerRemove, str));
                }
                C15962a.a.f59833a.m71694a(this.f60052a);
                NotificationManager notificationManager = DownloadUtils.this.f60043a;
                if (notificationManager != null) {
                    notificationManager.cancel(DownloadUtils.m71793a(this.f60052a));
                }
                DownloadUtils.f60038h.remove(Integer.valueOf(DownloadUtils.m71793a(this.f60052a)));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71798a(C16097l0 c16097l0) {
        String str = c16097l0.f60222c;
        C16082g0 c16082g0 = new C16082g0(c16097l0.f60221b, str, c16097l0.f60223d, c16097l0.f60224e, c16097l0.f60225f, c16097l0.f60226g);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f60039i.put(str, c16082g0);
    }

    /* JADX INFO: renamed from: a */
    public void m71799a(Context context, String str, String str2, String str3, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C15962a c15962a = C15962a.a.f59833a;
        C15965d c15965d = c15962a.f59830a.get(str);
        if (c15965d == null) {
            c15965d = new C15965d(str, str2, "", str);
            c15962a.f59830a.put(str, c15965d);
        }
        C15965d c15965d2 = c15965d;
        c15965d2.f59849e.put(c15965d2.f59846b, new C16050a(str, strArr, context, str2, str3, strArr2, strArr3, strArr4));
        c15965d2.m71697a();
    }

    /* JADX INFO: renamed from: a */
    public static void m71794a(Context context) {
        if (AdSdk.adConfig() == null || !AdSdk.adConfig().enableInstallBroadcast()) {
            return;
        }
        DownloadUtils downloadUtils = C16052c.f60068a;
        if (downloadUtils.f60049g) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            context.registerReceiver(new InstallSuccessReceiver(), intentFilter);
            downloadUtils.f60049g = true;
        } catch (Exception e) {
            LogUtil.m71806w("DownloadUtils", "Failed registerReceiver InstallSuccessReceiver");
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m71793a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return Math.abs(str.hashCode() + 199);
    }

    /* JADX INFO: renamed from: a */
    public static void m71796a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strReplace = str.substring(str.lastIndexOf("/")).replace("/", "");
            String str2 = C15962a.a.f59833a.f59832c;
            try {
                strReplace = C16101m1.m71934a(MessageDigest.getInstance("MD5").digest(str.getBytes())).toLowerCase() + ".apk";
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            m71795a(context, new File(str2, strReplace), f60038h.get(Integer.valueOf(m71793a(str))));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71795a(Context context, File file, C16097l0 c16097l0) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (c16097l0 != null) {
                        try {
                            String[] strArr = c16097l0.f60225f;
                            if (strArr != null) {
                                LogUtil.m71801d("DownloadUtils", "Report send dn_inst_start");
                                for (String str : strArr) {
                                    if (!TextUtils.isEmpty(str)) {
                                        C16063a0.m71815a(context, str, new C16087i());
                                    }
                                }
                            }
                            m71798a(c16097l0);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    DownloadStatusListener downloadStatusListener = f60041k.get(c16097l0 != null ? c16097l0.f60222c : null);
                    if (downloadStatusListener != null) {
                        new Handler(Looper.getMainLooper()).post(new C16051b(downloadStatusListener));
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.INSTALL_PACKAGE");
                        intent.addFlags(268435456);
                        intent.addFlags(1);
                        if (TextUtils.isEmpty(C16117s.f60291a)) {
                            C16117s.m71979a(context, AdSdk.adConfig() != null ? AdSdk.adConfig().getAuthority() : null);
                        }
                        intent.setDataAndType(FileProvider.getUriForFile(context, C16117s.f60291a, file), AdBaseConstants.MIME_APK);
                        context.startActivity(intent);
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        LogUtil.m71802e("DownloadUtils", "file not exists");
    }
}
