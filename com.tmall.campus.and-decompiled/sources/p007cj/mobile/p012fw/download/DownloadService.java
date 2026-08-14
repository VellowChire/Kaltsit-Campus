package p007cj.mobile.p012fw.download;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p007cj.mobile._d1;
import p007cj.mobile._d4;
import p007cj.mobile._d5;
import p007cj.mobile._d6;
import p007cj.mobile._ds;
import p007cj.mobile._g2;
import p007cj.mobile._hi;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.p012fw.download.beans.RequestInfo;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class DownloadService extends Service {

    /* JADX INFO: renamed from: _e */
    public static final int f2902_e;

    /* JADX INFO: renamed from: _f */
    public static final int f2903_f;

    /* JADX INFO: renamed from: _g */
    public static final HashMap f2904_g;

    /* JADX INFO: renamed from: _h */
    public static final HashSet f2905_h;

    /* JADX INFO: renamed from: _i */
    public static final HashSet f2906_i;

    /* JADX INFO: renamed from: _a */
    public final C2094_b f2907_a = new C2094_b(f2902_e, f2903_f, TimeUnit.MILLISECONDS, new LinkedBlockingDeque());

    /* JADX INFO: renamed from: _b */
    public final HashMap<String, RunnableC2096_d> f2908_b = new HashMap<>();

    /* JADX INFO: renamed from: _c */
    public final HashMap<String, List<RunnableC2096_d>> f2909_c = new HashMap<>();

    /* JADX INFO: renamed from: _d */
    public final HashMap<String, _d4> f2910_d = new HashMap<>(100);

    /* JADX INFO: renamed from: cj.mobile.fw.download.DownloadService$_a */
    public class C2093_a implements _d5 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ RequestInfo f2911_a;

        public C2093_a(RequestInfo requestInfo) {
            this.f2911_a = requestInfo;
        }

        /* JADX INFO: renamed from: _a */
        public final void m1284_a(boolean z, String str, _d4 _d4Var) {
            List<RunnableC2096_d> listRemove;
            if (!z) {
                DownloadService downloadService = DownloadService.this;
                RequestInfo requestInfo = this.f2911_a;
                RuntimeException runtimeException = new RuntimeException("download metadata fail");
                int i = DownloadService.f2902_e;
                downloadService.getClass();
                DownloadService.m1279_a(requestInfo, runtimeException);
                return;
            }
            synchronized (DownloadService.this.f2910_d) {
                DownloadService.this.f2910_d.put(str, _d4Var);
            }
            synchronized (DownloadService.this.f2909_c) {
                listRemove = DownloadService.this.f2909_c.remove(str);
            }
            if (listRemove != null) {
                for (RunnableC2096_d runnableC2096_d : listRemove) {
                    C2094_b c2094_b = DownloadService.this.f2907_a;
                    c2094_b.getClass();
                    _ds _dsVar = runnableC2096_d.f2919_d;
                    int i2 = _dsVar != null ? _dsVar.f760_g : 47;
                    if (i2 == 45 || i2 == 47) {
                        _dsVar.f760_g = 42;
                        Intent intent = new Intent();
                        intent.setAction(runnableC2096_d.f2918_c.f682_d);
                        intent.putExtra("download_extra", runnableC2096_d.f2919_d);
                        runnableC2096_d.f2917_b.sendBroadcast(intent);
                        c2094_b.execute(runnableC2096_d);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.download.DownloadService$_b */
    public static class C2094_b extends ThreadPoolExecutor {
        public C2094_b(int i, int i2, TimeUnit timeUnit, BlockingQueue blockingQueue) {
            super(i, i2, 0L, timeUnit, blockingQueue);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.download.DownloadService$_c */
    public class RunnableC2095_c implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final RequestInfo f2913_a;

        /* JADX INFO: renamed from: _b */
        public final _d5 f2914_b;

        public RunnableC2095_c(RequestInfo requestInfo, C2093_a c2093_a) {
            this.f2913_a = requestInfo;
            this.f2914_b = c2093_a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                DownloadService downloadService = DownloadService.this;
                RequestInfo requestInfo = this.f2913_a;
                _d4 _d4VarM1274_a = DownloadService.m1274_a(downloadService, requestInfo.f2931_c, requestInfo.f2929_a, requestInfo.f2930_b);
                _d5 _d5Var = this.f2914_b;
                if (_d5Var != null) {
                    ((C2093_a) _d5Var).m1284_a(true, this.f2913_a.f2931_c, _d4VarM1274_a);
                }
            } catch (Exception e) {
                _d5 _d5Var2 = this.f2914_b;
                if (_d5Var2 != null) {
                    ((C2093_a) _d5Var2).m1284_a(false, this.f2913_a.f2931_c, null);
                }
                DownloadService downloadService2 = DownloadService.this;
                RequestInfo requestInfo2 = this.f2913_a;
                int i = DownloadService.f2902_e;
                downloadService2.getClass();
                DownloadService.m1279_a(requestInfo2, e);
            }
        }
    }

    static {
        int iMax = Math.max(3, Runtime.getRuntime().availableProcessors() / 2);
        f2902_e = iMax;
        f2903_f = iMax * 2;
        f2904_g = new HashMap();
        f2905_h = new HashSet();
        f2906_i = new HashSet();
    }

    /* JADX INFO: renamed from: _a */
    public static _d4 m1274_a(DownloadService downloadService, String str, String str2, String str3) throws IOException {
        downloadService.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.connect();
        String string = httpURLConnection.getURL().toString();
        long contentLength = httpURLConnection.getContentLength();
        String strM555_a = _d6.m555_a(str2, str3);
        httpURLConnection.disconnect();
        return new _d4(string, strM555_a, contentLength);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        RunnableC2096_d runnableC2096_d;
        if (intent != null) {
            String action = intent.getAction();
            if (action == null || TextUtils.isEmpty(action) || !action.endsWith(".ptg.action.download.cancel")) {
                synchronized (this) {
                    if (intent.hasExtra("service_intent_extra")) {
                        ArrayList<RequestInfo> parcelableArrayListExtra = null;
                        try {
                            parcelableArrayListExtra = intent.getParcelableArrayListExtra("service_intent_extra");
                            if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
                                for (RequestInfo requestInfo : parcelableArrayListExtra) {
                                    try {
                                        m1282_a(requestInfo);
                                    } catch (Exception e) {
                                        m1279_a(requestInfo, e);
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            if (parcelableArrayListExtra != null) {
                                for (RequestInfo requestInfo2 : parcelableArrayListExtra) {
                                    if (requestInfo2 != null) {
                                        m1279_a(requestInfo2, e2);
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                _d1 _d1Var = (_d1) intent.getSerializableExtra("download_extra");
                if (_d1Var != null && (runnableC2096_d = this.f2908_b.get(_d1Var.m547_b())) != null) {
                    runnableC2096_d.f2921_f = true;
                    this.f2908_b.remove(_d1Var.m547_b());
                    RequestInfo requestInfo3 = runnableC2096_d.f2924_i;
                    requestInfo3.f2932_d = 11;
                    m1282_a(requestInfo3);
                    if (requestInfo3.f2933_e != null) {
                        Message messageObtain = Message.obtain();
                        messageObtain.obj = requestInfo3.f2931_c;
                        Bundle bundle = new Bundle();
                        messageObtain.setData(bundle);
                        bundle.putInt("download_progress", 0);
                        bundle.putInt("download_status_extra", 48);
                        try {
                            requestInfo3.f2933_e.send(messageObtain);
                        } catch (RemoteException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
            }
        }
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: renamed from: _a */
    public static void m1278_a(DownloadService downloadService, int i, Notification notification) {
        downloadService.getClass();
        NotificationManagerCompat.from(PtgAdSdk.getContext()).notify(i, notification);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || downloadService.checkSelfPermission("android.permission.FOREGROUND_SERVICE") == 0) {
            HashSet hashSet = f2906_i;
            synchronized (hashSet) {
                hashSet.add(Integer.valueOf(i));
            }
            if (i2 >= 29) {
                downloadService.startForeground(i, notification, 1);
            } else {
                downloadService.startForeground(i, notification);
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1277_a(DownloadService downloadService, int i) {
        downloadService.getClass();
        NotificationManagerCompat.from(PtgAdSdk.getContext()).cancel(i);
        HashSet hashSet = f2906_i;
        synchronized (hashSet) {
            try {
                hashSet.remove(Integer.valueOf(i));
                if (hashSet.size() == 0) {
                    downloadService.stopForeground(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.download.DownloadService$_d */
    public class RunnableC2096_d implements Runnable {

        /* JADX INFO: renamed from: _a */
        public String f2916_a;

        /* JADX INFO: renamed from: _b */
        public final Context f2917_b;

        /* JADX INFO: renamed from: _c */
        public final _d1 f2918_c;

        /* JADX INFO: renamed from: _d */
        public final _ds f2919_d;

        /* JADX INFO: renamed from: _e */
        public final _g2 f2920_e;

        /* JADX INFO: renamed from: _f */
        public boolean f2921_f;

        /* JADX INFO: renamed from: _g */
        public int f2922_g;

        /* JADX INFO: renamed from: _h */
        public final Messenger f2923_h;

        /* JADX INFO: renamed from: _i */
        public final RequestInfo f2924_i;

        /* JADX INFO: renamed from: cj.mobile.fw.download.DownloadService$_d$_a */
        public class _a implements Runnable {

            /* JADX INFO: renamed from: _a */
            public int f2926_a = -1;

            public _a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i = this.f2926_a;
                RunnableC2096_d runnableC2096_d = RunnableC2096_d.this;
                int i2 = runnableC2096_d.f2922_g;
                if (i != i2) {
                    RunnableC2096_d.m1285_a(runnableC2096_d, runnableC2096_d.f2918_c, i2);
                    this.f2926_a = RunnableC2096_d.this.f2922_g;
                }
                Handler handler = C1976_d.f2672_b;
                handler.removeCallbacks(this);
                handler.postDelayed(this, 1000L);
            }
        }

        /* JADX INFO: renamed from: cj.mobile.fw.download.DownloadService$_d$_b */
        public class _b implements Runnable {
            public _b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC2096_d runnableC2096_d = RunnableC2096_d.this;
                DownloadService.m1277_a(DownloadService.this, runnableC2096_d.hashCode());
            }
        }

        public RunnableC2096_d(Context context, String str, Messenger messenger, RequestInfo requestInfo, _d1 _d1Var, _g2 _g2Var) {
            long jM574_a;
            this.f2917_b = context;
            this.f2918_c = _d1Var;
            this.f2920_e = _g2Var;
            this.f2923_h = messenger;
            this.f2916_a = str;
            this.f2924_i = requestInfo;
            _ds _dsVar = new _ds();
            this.f2919_d = _dsVar;
            _dsVar.m581_b(_d1Var.m547_b());
            _dsVar.m577_a(str);
            if (_d1Var.m546_a() != null) {
                _d1Var.m546_a().getName();
            }
            _dsVar.m583_c(_d1Var.m546_a() == null ? null : _d1Var.m546_a().getAbsolutePath());
            _ds _dsVarM701_b = _g2Var.m701_b(_d1Var.m547_b());
            long j = 0;
            if (_dsVarM701_b != null) {
                jM574_a = _dsVarM701_b.m574_a();
                long jM585_e = _dsVarM701_b.m585_e();
                if (jM574_a == 0) {
                    if (_d1Var.m546_a() != null && _d1Var.m546_a().exists()) {
                        _d1Var.m546_a().delete();
                    }
                } else if (_d1Var.m546_a() != null && !_d1Var.m546_a().exists()) {
                    _g2Var.m700_a(_d1Var.m547_b());
                    jM574_a = 0;
                }
                j = jM585_e;
            } else {
                jM574_a = 0;
            }
            _dsVar.m580_b(j);
            _dsVar.m576_a(jM574_a);
        }

        /* JADX INFO: renamed from: _a */
        public static void m1285_a(RunnableC2096_d runnableC2096_d, _d1 _d1Var, int i) {
            int i2;
            String str;
            if (_hi.m740_a(DownloadService.this.getApplicationContext())) {
                NotificationManager notificationManager = (NotificationManager) DownloadService.this.getSystemService(NotificationManager.class);
                if (notificationManager.getNotificationChannel("ptg_download_channel") == null) {
                    NotificationChannel notificationChannel = new NotificationChannel("ptg_download_channel", "下载", 2);
                    notificationChannel.setDescription("下载信息通知");
                    notificationManager.createNotificationChannel(notificationChannel);
                    notificationManager.getNotificationChannel("ptg_download_channel");
                }
                RemoteViews remoteViews = new RemoteViews(PtgAdSdk.getContext().getPackageName(), C1244R.layout.fw_download_progress);
                remoteViews.setProgressBar(C1244R.id.ptg_progress, 100, i, false);
                if (TextUtils.isEmpty(runnableC2096_d.f2916_a)) {
                    runnableC2096_d.f2916_a = "下载管理";
                }
                remoteViews.setTextViewText(C1244R.id.ptg_text_title, runnableC2096_d.f2916_a);
                if (i == 0) {
                    i2 = C1244R.id.ptgNotifyTextContent;
                    str = "开始下载";
                } else {
                    if (i < 100) {
                        remoteViews.setTextViewText(C1244R.id.ptgNotifyTextContent, "已下载" + i + "%");
                        Intent intent = new Intent(DownloadService.this.getPackageName() + ".ptg.action.download.cancel");
                        intent.putExtra("download_extra", _d1Var);
                        remoteViews.setOnClickPendingIntent(C1244R.id.ptg_controller_btn, PendingIntent.getService(runnableC2096_d.f2917_b, 10000, intent, 1140850688));
                        remoteViews.setViewVisibility(C1244R.id.ptg_controller_btn, 0);
                        Notification notificationBuild = new NotificationCompat.Builder(PtgAdSdk.getContext(), "ptg_download_channel").setSmallIcon(C1244R.drawable.fw_ic_download).setTicker("准备下载...").setShowWhen(false).setCustomContentView(remoteViews).build();
                        notificationBuild.flags = 32;
                        DownloadService.m1278_a(DownloadService.this, runnableC2096_d.hashCode(), notificationBuild);
                    }
                    i2 = C1244R.id.ptgNotifyTextContent;
                    str = "已完成下载";
                }
                remoteViews.setTextViewText(i2, str);
                Intent intent2 = new Intent(DownloadService.this.getPackageName() + ".ptg.action.download.cancel");
                intent2.putExtra("download_extra", _d1Var);
                remoteViews.setOnClickPendingIntent(C1244R.id.ptg_controller_btn, PendingIntent.getService(runnableC2096_d.f2917_b, 10000, intent2, 1140850688));
                remoteViews.setViewVisibility(C1244R.id.ptg_controller_btn, 0);
                Notification notificationBuild2 = new NotificationCompat.Builder(PtgAdSdk.getContext(), "ptg_download_channel").setSmallIcon(C1244R.drawable.fw_ic_download).setTicker("准备下载...").setShowWhen(false).setCustomContentView(remoteViews).build();
                notificationBuild2.flags = 32;
                DownloadService.m1278_a(DownloadService.this, runnableC2096_d.hashCode(), notificationBuild2);
            }
        }

        /* JADX INFO: renamed from: _b */
        public final _ds m1288_b() {
            return this.f2919_d;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            m1286_a();
        }

        /* JADX WARN: Code restructure failed: missing block: B:162:0x033a, code lost:
        
            r25.f2919_d.m575_a(45);
            r25.f2921_f = false;
            r4 = r25.f2920_e;
            r5 = r25.f2919_d;
            r4.f1050_a.put(r5.f754_a, r5);
            m1287_a(r25.f2919_d, r3);
            r7.disconnect();
            r6.close();
            r8.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:163:0x035c, code lost:
        
            p007cj.mobile.adsdk.lib.utils.C1976_d.m1229_a(r2);
            p007cj.mobile.adsdk.lib.utils.C1976_d.m1231_c(new p007cj.mobile.p012fw.download.DownloadService.RunnableC2096_d._b(r25));
         */
        /* JADX WARN: Code restructure failed: missing block: B:164:0x0367, code lost:
        
            r6.close();
            r8.close();
            r7.disconnect();
         */
        /* JADX WARN: Code restructure failed: missing block: B:166:0x0371, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:167:0x0372, code lost:
        
            r0.printStackTrace();
         */
        /* JADX WARN: Code restructure failed: missing block: B:227:0x0487, code lost:
        
            r12 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:228:0x0488, code lost:
        
            r13.renameTo(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:229:0x048f, code lost:
        
            if (r11.exists() == false) goto L275;
         */
        /* JADX WARN: Code restructure failed: missing block: B:230:0x0491, code lost:
        
            r25.f2919_d.m575_a(46);
            r3 = r25.f2920_e;
            r4 = r25.f2919_d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:231:0x049c, code lost:
        
            r3.f1050_a.put(r4.f754_a, r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:234:0x04a6, code lost:
        
            m1287_a(r25.f2919_d, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:235:0x04a9, code lost:
        
            p007cj.mobile.adsdk.lib.utils.C1976_d.m1229_a(r2);
            p007cj.mobile.adsdk.lib.utils.C1976_d.m1231_c(new p007cj.mobile.p012fw.download.DownloadService.RunnableC2096_d._b(r25));
         */
        /* JADX WARN: Code restructure failed: missing block: B:236:0x04b4, code lost:
        
            r12.close();
            r8.close();
            r7.disconnect();
         */
        /* JADX WARN: Code restructure failed: missing block: B:238:0x04be, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:239:0x04bf, code lost:
        
            r0.printStackTrace();
         */
        /* JADX WARN: Code restructure failed: missing block: B:270:0x0556, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:271:0x0557, code lost:
        
            r5 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:272:0x055a, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:273:0x055b, code lost:
        
            r5 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:275:0x0560, code lost:
        
            r5 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:277:0x0569, code lost:
        
            throw new java.lang.RuntimeException("tmp file rename fail");
         */
        /* JADX WARN: Code restructure failed: missing block: B:278:0x056a, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:178:0x039a A[Catch: all -> 0x03e1, TRY_ENTER, TryCatch #27 {all -> 0x03e1, blocks: (B:170:0x037b, B:171:0x037f, B:174:0x038f, B:178:0x039a, B:179:0x039e, B:181:0x03a4, B:183:0x03b0, B:186:0x03e4, B:188:0x03f0, B:189:0x03fd, B:194:0x0402, B:172:0x0380, B:173:0x038e), top: B:463:0x037b, inners: #41 }] */
        /* JADX WARN: Removed duplicated region for block: B:188:0x03f0 A[Catch: all -> 0x03e1, TryCatch #27 {all -> 0x03e1, blocks: (B:170:0x037b, B:171:0x037f, B:174:0x038f, B:178:0x039a, B:179:0x039e, B:181:0x03a4, B:183:0x03b0, B:186:0x03e4, B:188:0x03f0, B:189:0x03fd, B:194:0x0402, B:172:0x0380, B:173:0x038e), top: B:463:0x037b, inners: #41 }] */
        /* JADX WARN: Removed duplicated region for block: B:250:0x04e7 A[Catch: all -> 0x052f, TRY_ENTER, TryCatch #5 {all -> 0x052f, blocks: (B:242:0x04c8, B:243:0x04cc, B:246:0x04dc, B:250:0x04e7, B:251:0x04eb, B:253:0x04f1, B:255:0x04fd, B:259:0x0534, B:261:0x0540, B:262:0x054d, B:267:0x0553, B:244:0x04cd, B:245:0x04db), top: B:432:0x04c8, inners: #21 }] */
        /* JADX WARN: Removed duplicated region for block: B:261:0x0540 A[Catch: all -> 0x052f, TryCatch #5 {all -> 0x052f, blocks: (B:242:0x04c8, B:243:0x04cc, B:246:0x04dc, B:250:0x04e7, B:251:0x04eb, B:253:0x04f1, B:255:0x04fd, B:259:0x0534, B:261:0x0540, B:262:0x054d, B:267:0x0553, B:244:0x04cd, B:245:0x04db), top: B:432:0x04c8, inners: #21 }] */
        /* JADX WARN: Removed duplicated region for block: B:335:0x05f3 A[Catch: IOException -> 0x05ee, TryCatch #3 {IOException -> 0x05ee, blocks: (B:331:0x05ea, B:335:0x05f3, B:337:0x05f8), top: B:430:0x05ea }] */
        /* JADX WARN: Removed duplicated region for block: B:337:0x05f8 A[Catch: IOException -> 0x05ee, TRY_LEAVE, TryCatch #3 {IOException -> 0x05ee, blocks: (B:331:0x05ea, B:335:0x05f3, B:337:0x05f8), top: B:430:0x05ea }] */
        /* JADX WARN: Removed duplicated region for block: B:342:0x0604  */
        /* JADX WARN: Removed duplicated region for block: B:383:0x06bf A[Catch: IOException -> 0x06ba, TryCatch #28 {IOException -> 0x06ba, blocks: (B:379:0x06b6, B:383:0x06bf, B:385:0x06c4), top: B:464:0x06b6 }] */
        /* JADX WARN: Removed duplicated region for block: B:385:0x06c4 A[Catch: IOException -> 0x06ba, TRY_LEAVE, TryCatch #28 {IOException -> 0x06ba, blocks: (B:379:0x06b6, B:383:0x06bf, B:385:0x06c4), top: B:464:0x06b6 }] */
        /* JADX WARN: Removed duplicated region for block: B:390:0x06d0  */
        /* JADX WARN: Removed duplicated region for block: B:430:0x05ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:464:0x06b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v18, types: [java.io.RandomAccessFile] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v40 */
        /* JADX WARN: Type inference failed for: r3v42 */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7, types: [java.io.RandomAccessFile] */
        /* JADX WARN: Type inference failed for: r3v83 */
        /* JADX WARN: Type inference failed for: r3v86 */
        /* JADX WARN: Type inference failed for: r3v87 */
        /* JADX WARN: Type inference failed for: r3v88 */
        /* JADX WARN: Type inference failed for: r3v89 */
        /* JADX WARN: Type inference failed for: r3v90 */
        /* JADX WARN: Type inference failed for: r4v12 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v16 */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v63 */
        /* JADX WARN: Type inference failed for: r4v65 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v16, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r5v32 */
        /* JADX WARN: Type inference failed for: r5v7, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r5v78 */
        /* JADX WARN: Type inference failed for: r5v79 */
        /* JADX WARN: Type inference failed for: r5v80 */
        /* JADX WARN: Type inference failed for: r5v81 */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v22 */
        /* JADX WARN: Type inference failed for: r7v24 */
        /* JADX WARN: Type inference failed for: r7v25 */
        /* JADX WARN: Type inference failed for: r7v3, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v66 */
        /* JADX WARN: Type inference failed for: r7v67 */
        /* JADX WARN: Type inference failed for: r7v68 */
        /* JADX WARN: Type inference failed for: r7v69 */
        /* JADX WARN: Type inference failed for: r7v7, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r7v70 */
        /* JADX WARN: Type inference failed for: r7v71 */
        /* JADX WARN: Type inference failed for: r7v72 */
        /* JADX INFO: renamed from: _a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m1286_a() throws Throwable {
            _a _aVar;
            File file;
            File file2;
            Throwable th;
            Exception exc;
            Exception exc2;
            File file3;
            File file4;
            Exception exc3;
            ?? r7;
            Exception exc4;
            File file5;
            ?? r4;
            ?? r3;
            File file6;
            Exception exc5;
            Throwable th2;
            File file7;
            ?? r72;
            ?? r5;
            Exception exc6;
            ?? r32;
            List<RunnableC2096_d> list;
            ?? r73;
            ?? r42;
            ?? r74;
            ?? r52;
            ?? r33;
            List<RunnableC2096_d> list2;
            _d4 _d4Var;
            File file8;
            Exception exc7;
            Exception exc8;
            RandomAccessFile randomAccessFile;
            Throwable th3;
            HttpURLConnection httpURLConnection;
            InputStream inputStream;
            InputStream inputStream2;
            Exception exc9;
            HttpURLConnection httpURLConnection2;
            HttpURLConnection httpURLConnection3;
            float f;
            byte[] bArr;
            long jUptimeMillis;
            List<RunnableC2096_d> list3;
            List<RunnableC2096_d> list4;
            List<RunnableC2096_d> list5;
            this.f2919_d.m575_a(43);
            Exception exc10 = null;
            exc = null;
            Exception exc11 = null;
            ?? r34 = 0;
            Exception exc12 = null;
            m1287_a(this.f2919_d, null);
            if (_hi.m740_a(DownloadService.this.getApplicationContext())) {
                _aVar = new _a();
                Handler handler = C1976_d.f2672_b;
                handler.removeCallbacks(_aVar);
                handler.postDelayed(_aVar, 1000L);
            } else {
                _aVar = null;
            }
            try {
                try {
                    synchronized (DownloadService.this.f2910_d) {
                        try {
                            _d4Var = (_d4) DownloadService.this.f2910_d.get(this.f2918_c.m548_c());
                        } catch (Throwable th4) {
                            th = th4;
                            file = null;
                            while (true) {
                                try {
                                    try {
                                        break;
                                    } catch (Exception e) {
                                        e = e;
                                        exc2 = e;
                                        File file9 = file;
                                        File file10 = file9;
                                        file3 = file10;
                                        r33 = file9;
                                        r52 = file;
                                        r74 = file10;
                                        try {
                                            this.f2919_d.m575_a(47);
                                            _g2 _g2Var = this.f2920_e;
                                            _ds _dsVar = this.f2919_d;
                                            try {
                                                _g2Var.f1050_a.put(_dsVar.f754_a, _dsVar);
                                                m1287_a(this.f2919_d, exc2);
                                                exc2.printStackTrace();
                                                C1976_d.m1229_a(_aVar);
                                                C1976_d.m1231_c(new _b());
                                                if (r33 != 0) {
                                                }
                                                if (r52 != 0) {
                                                }
                                                if (r74 != 0) {
                                                }
                                                synchronized (DownloadService.f2905_h) {
                                                }
                                            } catch (Throwable th5) {
                                                th2 = th5;
                                                Exception exc13 = exc2;
                                                r42 = r33;
                                                r34 = r52;
                                                exc5 = exc13;
                                                r73 = r74;
                                                file6 = file3;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            exc4 = exc2;
                                            r4 = r33;
                                            r3 = r52;
                                            file5 = file3;
                                            r7 = r74;
                                            file6 = file5;
                                            exc5 = exc4;
                                            th2 = th;
                                            r34 = r3;
                                            r42 = r4;
                                            r73 = r7;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        exc10 = null;
                                        file2 = file;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            }
                            throw th;
                        }
                    }
                    if (_d4Var == null) {
                        try {
                            synchronized (DownloadService.this.f2910_d) {
                                _d4Var = (_d4) DownloadService.this.f2910_d.get(this.f2918_c.m548_c());
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            exc3 = null;
                            file4 = null;
                            exc = null;
                            r7 = exc;
                            r3 = exc12;
                            r4 = exc3;
                            file5 = file4;
                            exc4 = exc;
                            file6 = file5;
                            exc5 = exc4;
                            th2 = th;
                            r34 = r3;
                            r42 = r4;
                            r73 = r7;
                        }
                    }
                } catch (Throwable th10) {
                    file2 = null;
                    th = th10;
                }
                try {
                } catch (Throwable th11) {
                    th2 = th11;
                    r42 = 0;
                    exc5 = null;
                    r73 = 0;
                    file6 = null;
                    Exception exc14 = exc5;
                    r5 = r34;
                    r32 = r42;
                    exc6 = exc14;
                    r72 = r73;
                    file7 = file6;
                }
            } catch (Exception e2) {
                e = e2;
                file = null;
            }
            if (_d4Var == null) {
                this.f2919_d.m575_a(47);
                m1287_a(this.f2919_d, new RuntimeException("request download metadata fail"));
                C1976_d.m1229_a(_aVar);
                C1976_d.m1231_c(new _b());
                synchronized (DownloadService.f2905_h) {
                    try {
                        if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                            DownloadService.f2905_h.remove(this.f2918_c.m548_c());
                        }
                    } finally {
                    }
                }
                return;
            }
            String strM551_b = _d4Var.m551_b();
            long jM552_c = _d4Var.m552_c();
            String strM550_a = _d4Var.m550_a();
            File fileM546_a = this.f2918_c.m546_a();
            if (fileM546_a == null) {
                fileM546_a = _d6.m553_a(this.f2917_b, strM550_a);
            }
            if (fileM546_a != null) {
                _ds _dsVar2 = this.f2919_d;
                fileM546_a.getName();
                _dsVar2.getClass();
                this.f2919_d.m583_c(fileM546_a.getAbsolutePath());
            }
            if (jM552_c <= 0) {
                if (fileM546_a != null && fileM546_a.exists()) {
                    fileM546_a.delete();
                }
                this.f2920_e.m700_a(this.f2918_c.m547_b());
                this.f2919_d.m575_a(47);
                m1287_a(this.f2919_d, new RuntimeException("download file length is 0 byte"));
                C1976_d.m1229_a(_aVar);
                C1976_d.m1231_c(new _b());
                synchronized (DownloadService.f2905_h) {
                    try {
                        if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                            DownloadService.f2905_h.remove(this.f2918_c.m548_c());
                        }
                    } finally {
                    }
                }
                return;
            }
            this.f2919_d.m580_b(jM552_c);
            if (fileM546_a != null && fileM546_a.exists() && fileM546_a.length() == jM552_c) {
                this.f2919_d.m576_a(fileM546_a.length());
                this.f2919_d.m579_b(100);
                this.f2919_d.m575_a(46);
                _g2 _g2Var2 = this.f2920_e;
                _ds _dsVar3 = this.f2919_d;
                _g2Var2.f1050_a.put(_dsVar3.f754_a, _dsVar3);
                m1287_a(this.f2919_d, null);
                C1976_d.m1229_a(_aVar);
                C1976_d.m1231_c(new _b());
                synchronized (DownloadService.f2905_h) {
                    try {
                        if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                            DownloadService.f2905_h.remove(this.f2918_c.m548_c());
                        }
                    } finally {
                    }
                }
                return;
            }
            file8 = new File(fileM546_a.getAbsolutePath() + ".tmp");
            try {
            } catch (Exception e3) {
                e = e3;
                exc7 = null;
            } catch (Throwable th12) {
                th = th12;
                exc7 = null;
            }
            synchronized (DownloadService.f2905_h) {
                try {
                    if (file8.exists()) {
                        if (DownloadService.f2905_h.contains(this.f2918_c.m548_c())) {
                            synchronized (DownloadService.f2904_g) {
                                try {
                                    List arrayList = (List) DownloadService.f2904_g.get(file8.getAbsolutePath());
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        DownloadService.f2904_g.put(file8.getAbsolutePath(), arrayList);
                                    }
                                    arrayList.add(this);
                                } finally {
                                }
                            }
                            C1976_d.m1229_a(_aVar);
                            C1976_d.m1231_c(new _b());
                            synchronized (DownloadService.f2905_h) {
                                try {
                                    synchronized (DownloadService.f2904_g) {
                                        list5 = (List) DownloadService.f2904_g.get(file8.getAbsolutePath());
                                    }
                                    if (file8.exists()) {
                                        try {
                                            file8.deleteOnExit();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    if (list5 != null) {
                                        for (RunnableC2096_d runnableC2096_d : list5) {
                                            _ds _dsVarM1288_b = runnableC2096_d.m1288_b();
                                            if (_dsVarM1288_b != null) {
                                                _dsVarM1288_b.m576_a(this.f2919_d.m574_a());
                                                _dsVarM1288_b.m579_b(this.f2919_d.m584_d());
                                                _dsVarM1288_b.m583_c(this.f2919_d.m582_c());
                                                _dsVarM1288_b.m580_b(this.f2919_d.m585_e());
                                                _dsVarM1288_b.m575_a(this.f2919_d.m578_b());
                                                runnableC2096_d.m1287_a(_dsVarM1288_b, null);
                                            }
                                        }
                                    }
                                    if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                                        DownloadService.f2905_h.remove(this.f2918_c.m548_c());
                                    }
                                } finally {
                                }
                            }
                            return;
                        }
                        file8.deleteOnExit();
                        this.f2919_d.m575_a(47);
                        _g2 _g2Var3 = this.f2920_e;
                        _ds _dsVar4 = this.f2919_d;
                        _g2Var3.f1050_a.put(_dsVar4.f754_a, _dsVar4);
                        m1287_a(this.f2919_d, exc2);
                        exc2.printStackTrace();
                        C1976_d.m1229_a(_aVar);
                        C1976_d.m1231_c(new _b());
                        if (r33 != 0) {
                            try {
                                r33.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (r52 != 0) {
                            r52.close();
                        }
                        if (r74 != 0) {
                            r74.disconnect();
                        }
                        synchronized (DownloadService.f2905_h) {
                            if (file3 != null) {
                                synchronized (DownloadService.f2904_g) {
                                    list2 = (List) DownloadService.f2904_g.get(file3.getAbsolutePath());
                                }
                                if (file3.exists()) {
                                    try {
                                        file3.deleteOnExit();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                if (list2 != null) {
                                    for (RunnableC2096_d runnableC2096_d2 : list2) {
                                        _ds _dsVarM1288_b2 = runnableC2096_d2.m1288_b();
                                        if (_dsVarM1288_b2 != null) {
                                            _dsVarM1288_b2.m576_a(this.f2919_d.m574_a());
                                            _dsVarM1288_b2.m579_b(this.f2919_d.m584_d());
                                            _dsVarM1288_b2.m583_c(this.f2919_d.m582_c());
                                            _dsVarM1288_b2.m580_b(this.f2919_d.m585_e());
                                            _dsVarM1288_b2.m575_a(this.f2919_d.m578_b());
                                            runnableC2096_d2.m1287_a(_dsVarM1288_b2, exc2);
                                        }
                                    }
                                }
                            }
                            if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                                DownloadService.f2905_h.remove(this.f2918_c.m548_c());
                            }
                        }
                        return;
                    }
                    if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                        DownloadService.f2905_h.add(this.f2918_c.m548_c());
                    }
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file8, "rwd");
                    try {
                        httpURLConnection3 = (HttpURLConnection) new URL(strM551_b).openConnection();
                        try {
                            httpURLConnection3.setConnectTimeout(10000);
                            httpURLConnection3.setRequestProperty("Connection", "Keep-Alive");
                            httpURLConnection3.setReadTimeout(10000);
                            httpURLConnection3.setRequestProperty("Range", "bytes=0-");
                            httpURLConnection3.connect();
                            inputStream = httpURLConnection3.getInputStream();
                            f = jM552_c;
                            int i = (int) ((f / 100.0f) + 0.5f);
                            if (i <= 0) {
                                i = 1;
                            } else if (i > 8192) {
                                i = 8192;
                            }
                            try {
                                try {
                                    bArr = new byte[i];
                                    randomAccessFile2.seek(this.f2919_d.m574_a());
                                    jUptimeMillis = SystemClock.uptimeMillis();
                                } catch (Exception e5) {
                                    e = e5;
                                    randomAccessFile = randomAccessFile2;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                exc8 = exc11;
                                randomAccessFile = randomAccessFile2;
                            }
                        } catch (Exception e6) {
                            inputStream2 = null;
                            randomAccessFile = randomAccessFile2;
                            exc9 = e6;
                            httpURLConnection2 = httpURLConnection3;
                        } catch (Throwable th14) {
                            exc8 = null;
                            randomAccessFile = randomAccessFile2;
                            th3 = th14;
                            inputStream = null;
                            httpURLConnection = httpURLConnection3;
                        }
                    } catch (Exception e7) {
                        inputStream2 = null;
                        randomAccessFile = randomAccessFile2;
                        exc9 = e7;
                        httpURLConnection2 = null;
                    } catch (Throwable th15) {
                        exc8 = null;
                        randomAccessFile = randomAccessFile2;
                        th3 = th15;
                        httpURLConnection = null;
                        inputStream = null;
                    }
                    while (true) {
                        int i2 = inputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        try {
                            if (this.f2921_f) {
                                try {
                                    break;
                                } catch (Exception e8) {
                                    exc9 = e8;
                                    randomAccessFile = randomAccessFile2;
                                }
                            } else {
                                randomAccessFile2.write(bArr, 0, i2);
                                _ds _dsVar5 = this.f2919_d;
                                long j = jUptimeMillis;
                                randomAccessFile = randomAccessFile2;
                                try {
                                    try {
                                        _dsVar5.m576_a(_dsVar5.m574_a() + i2);
                                        this.f2919_d.m575_a(44);
                                        int iM574_a = (int) (((this.f2919_d.m574_a() + r3) / f) * 100.0f);
                                        this.f2922_g = iM574_a;
                                        if (iM574_a > 100) {
                                            this.f2922_g = 100;
                                        }
                                        this.f2919_d.m579_b(this.f2922_g);
                                        if (SystemClock.uptimeMillis() - j >= 1000) {
                                            long jUptimeMillis2 = SystemClock.uptimeMillis();
                                            _g2 _g2Var4 = this.f2920_e;
                                            _ds _dsVar6 = this.f2919_d;
                                            try {
                                                _g2Var4.f1050_a.put(_dsVar6.f754_a, _dsVar6);
                                                m1287_a(this.f2919_d, null);
                                                jUptimeMillis = jUptimeMillis2;
                                            } catch (Exception e9) {
                                                e = e9;
                                            }
                                        } else {
                                            jUptimeMillis = j;
                                        }
                                        exc11 = null;
                                        randomAccessFile2 = randomAccessFile;
                                    } catch (Throwable th16) {
                                        th = th16;
                                        th3 = th;
                                        exc8 = null;
                                        httpURLConnection = httpURLConnection3;
                                        th2 = th3;
                                        exc6 = exc8;
                                        r5 = inputStream;
                                        r32 = randomAccessFile;
                                        r72 = httpURLConnection;
                                        file7 = file8;
                                        C1976_d.m1229_a(_aVar);
                                        C1976_d.m1231_c(new _b());
                                        if (r32 != 0) {
                                        }
                                        if (r5 != 0) {
                                        }
                                        if (r72 != 0) {
                                        }
                                        synchronized (DownloadService.f2905_h) {
                                        }
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                }
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            randomAccessFile = randomAccessFile2;
                        }
                        th3 = th;
                        httpURLConnection = httpURLConnection3;
                        th2 = th3;
                        exc6 = exc8;
                        r5 = inputStream;
                        r32 = randomAccessFile;
                        r72 = httpURLConnection;
                        file7 = file8;
                        C1976_d.m1229_a(_aVar);
                        C1976_d.m1231_c(new _b());
                        if (r32 != 0) {
                            try {
                                r32.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        if (r5 != 0) {
                            r5.close();
                        }
                        if (r72 != 0) {
                            r72.disconnect();
                        }
                        synchronized (DownloadService.f2905_h) {
                            if (file7 != null) {
                                synchronized (DownloadService.f2904_g) {
                                    list = (List) DownloadService.f2904_g.get(file7.getAbsolutePath());
                                }
                                if (file7.exists()) {
                                    try {
                                        file7.deleteOnExit();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (list != null) {
                                    for (RunnableC2096_d runnableC2096_d3 : list) {
                                        _ds _dsVarM1288_b3 = runnableC2096_d3.m1288_b();
                                        if (_dsVarM1288_b3 != null) {
                                            _dsVarM1288_b3.m576_a(this.f2919_d.m574_a());
                                            _dsVarM1288_b3.m579_b(this.f2919_d.m584_d());
                                            _dsVarM1288_b3.m583_c(this.f2919_d.m582_c());
                                            _dsVarM1288_b3.m580_b(this.f2919_d.m585_e());
                                            _dsVarM1288_b3.m575_a(this.f2919_d.m578_b());
                                            runnableC2096_d3.m1287_a(_dsVarM1288_b3, exc6);
                                        }
                                    }
                                }
                            }
                            if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                                DownloadService.f2905_h.remove(this.f2918_c.m548_c());
                            }
                        }
                        throw th2;
                        e = e9;
                        exc9 = e;
                        inputStream2 = inputStream;
                        httpURLConnection2 = httpURLConnection3;
                        exc2 = exc9;
                        r33 = randomAccessFile;
                        r52 = inputStream2;
                        r74 = httpURLConnection2;
                        file3 = file8;
                        this.f2919_d.m575_a(47);
                        _g2 _g2Var32 = this.f2920_e;
                        _ds _dsVar42 = this.f2919_d;
                        _g2Var32.f1050_a.put(_dsVar42.f754_a, _dsVar42);
                        m1287_a(this.f2919_d, exc2);
                        exc2.printStackTrace();
                        C1976_d.m1229_a(_aVar);
                        C1976_d.m1231_c(new _b());
                        if (r33 != 0) {
                        }
                        if (r52 != 0) {
                        }
                        if (r74 != 0) {
                        }
                        synchronized (DownloadService.f2905_h) {
                        }
                    }
                } catch (Throwable th18) {
                    th = th18;
                    exc7 = null;
                    while (true) {
                        try {
                            try {
                                break;
                            } catch (Exception e12) {
                                e = e12;
                                exc2 = e;
                                Exception exc15 = exc7;
                                r74 = exc15;
                                r33 = exc15;
                                r52 = exc7;
                                file3 = file8;
                                this.f2919_d.m575_a(47);
                                _g2 _g2Var322 = this.f2920_e;
                                _ds _dsVar422 = this.f2919_d;
                                _g2Var322.f1050_a.put(_dsVar422.f754_a, _dsVar422);
                                m1287_a(this.f2919_d, exc2);
                                exc2.printStackTrace();
                                C1976_d.m1229_a(_aVar);
                                C1976_d.m1231_c(new _b());
                                if (r33 != 0) {
                                }
                                if (r52 != 0) {
                                }
                                if (r74 != 0) {
                                }
                                synchronized (DownloadService.f2905_h) {
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                th2 = th;
                                Exception exc16 = exc7;
                                Exception exc17 = exc16;
                                r72 = exc17;
                                r32 = exc16;
                                exc6 = exc17;
                                r5 = exc7;
                                file7 = file8;
                                C1976_d.m1229_a(_aVar);
                                C1976_d.m1231_c(new _b());
                                if (r32 != 0) {
                                }
                                if (r5 != 0) {
                                }
                                if (r72 != 0) {
                                }
                                synchronized (DownloadService.f2905_h) {
                                }
                            }
                        } catch (Throwable th20) {
                            th = th20;
                        }
                    }
                    throw th;
                }
            }
            Exception exc18 = exc10;
            exc = exc18;
            exc12 = exc10;
            exc3 = exc18;
            file4 = file2;
            r7 = exc;
            r3 = exc12;
            r4 = exc3;
            file5 = file4;
            exc4 = exc;
            file6 = file5;
            exc5 = exc4;
            th2 = th;
            r34 = r3;
            r42 = r4;
            r73 = r7;
            Exception exc142 = exc5;
            r5 = r34;
            r32 = r42;
            exc6 = exc142;
            r72 = r73;
            file7 = file6;
            C1976_d.m1229_a(_aVar);
            C1976_d.m1231_c(new _b());
            if (r32 != 0) {
            }
            if (r5 != 0) {
            }
            if (r72 != 0) {
            }
            synchronized (DownloadService.f2905_h) {
            }
            synchronized (DownloadService.f2905_h) {
                try {
                    synchronized (DownloadService.f2904_g) {
                        list4 = (List) DownloadService.f2904_g.get(file8.getAbsolutePath());
                    }
                    if (file8.exists()) {
                        try {
                            file8.deleteOnExit();
                        } catch (Throwable unused4) {
                        }
                    }
                    if (list4 != null) {
                        for (RunnableC2096_d runnableC2096_d4 : list4) {
                            _ds _dsVarM1288_b4 = runnableC2096_d4.m1288_b();
                            if (_dsVarM1288_b4 != null) {
                                _dsVarM1288_b4.m576_a(this.f2919_d.m574_a());
                                _dsVarM1288_b4.m579_b(this.f2919_d.m584_d());
                                _dsVarM1288_b4.m583_c(this.f2919_d.m582_c());
                                _dsVarM1288_b4.m580_b(this.f2919_d.m585_e());
                                _dsVarM1288_b4.m575_a(this.f2919_d.m578_b());
                                runnableC2096_d4.m1287_a(_dsVarM1288_b4, exc11);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                        DownloadService.f2905_h.remove(this.f2918_c.m548_c());
                    }
                } finally {
                }
            }
            return;
            synchronized (DownloadService.f2905_h) {
                try {
                    synchronized (DownloadService.f2904_g) {
                        list3 = (List) DownloadService.f2904_g.get(file8.getAbsolutePath());
                    }
                    if (file8.exists()) {
                        try {
                            file8.deleteOnExit();
                        } catch (Throwable unused5) {
                        }
                    }
                    if (list3 != null) {
                        for (RunnableC2096_d runnableC2096_d5 : list3) {
                            _ds _dsVarM1288_b5 = runnableC2096_d5.m1288_b();
                            if (_dsVarM1288_b5 != null) {
                                _dsVarM1288_b5.m576_a(this.f2919_d.m574_a());
                                _dsVarM1288_b5.m579_b(this.f2919_d.m584_d());
                                _dsVarM1288_b5.m583_c(this.f2919_d.m582_c());
                                _dsVarM1288_b5.m580_b(this.f2919_d.m585_e());
                                _dsVarM1288_b5.m575_a(this.f2919_d.m578_b());
                                runnableC2096_d5.m1287_a(_dsVarM1288_b5, null);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
                        DownloadService.f2905_h.remove(this.f2918_c.m548_c());
                    }
                } finally {
                }
            }
            if (list4 != null) {
            }
            if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
            }
            return;
            if (list3 != null) {
            }
            if (!TextUtils.isEmpty(this.f2918_c.m548_c())) {
            }
        }

        /* JADX INFO: renamed from: _a */
        public final void m1287_a(_ds _dsVar, Exception exc) {
            if (this.f2923_h != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = _dsVar;
                Bundle bundle = new Bundle();
                messageObtain.setData(bundle);
                if (exc != null) {
                    bundle.putSerializable("error_extra", exc);
                }
                bundle.putInt("download_status_extra", _dsVar.f760_g);
                bundle.putInt("download_progress", _dsVar.f759_f);
                bundle.putLong("download_total_bytes", _dsVar.f757_d);
                bundle.putLong("download_current_bytes", _dsVar.f758_e);
                bundle.putString("download_file_name", _dsVar.f755_b);
                bundle.putString("download_path_extra", _dsVar.f756_c);
                try {
                    this.f2923_h.send(messageObtain);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final synchronized void m1282_a(RequestInfo requestInfo) {
        _d4 _d4Var;
        int i;
        try {
            _d1 _d1Var = requestInfo.f2934_f;
            synchronized (this.f2910_d) {
                _d4Var = this.f2910_d.get(requestInfo.f2931_c);
            }
            if (_d4Var != null) {
                _d1 _d1Var2 = requestInfo.f2934_f;
                if (_d1Var2 != null && _d1Var2.f681_c == null && !TextUtils.isEmpty(_d4Var.f697_c)) {
                    requestInfo.f2934_f.f681_c = new File(_d6.m554_a(getApplicationContext()), _d4Var.f697_c);
                }
                if (requestInfo.f2934_f != null && !TextUtils.isEmpty(_d4Var.f697_c)) {
                    requestInfo.f2934_f.f683_e = _d4Var.f696_b;
                }
            } else {
                this.f2907_a.execute(new RunnableC2095_c(requestInfo, new C2093_a(requestInfo)));
            }
            RunnableC2096_d runnableC2096_d = this.f2908_b.get(_d1Var.m547_b());
            _g2 _g2Var = new _g2();
            _ds _dsVarM701_b = _g2Var.m701_b(_d1Var.m547_b());
            if (runnableC2096_d == null) {
                if (_dsVarM701_b != null && (i = _dsVarM701_b.f760_g) != 44 && i != 43 && i == 46) {
                    File file = _d1Var.f681_c;
                    if (file != null && file.exists()) {
                        if (!TextUtils.isEmpty(_d1Var.f682_d)) {
                            Intent intent = new Intent();
                            intent.setAction(_d1Var.f682_d);
                            intent.putExtra("download_extra", _dsVarM701_b);
                            sendBroadcast(intent);
                        }
                        m1280_a(requestInfo, _d1Var.f681_c.getAbsolutePath());
                        return;
                    }
                    _g2Var.f1050_a.remove(_d1Var.m547_b());
                }
                if (requestInfo.f2932_d == 10) {
                    RunnableC2096_d runnableC2096_d2 = new RunnableC2096_d(this, requestInfo.f2929_a, requestInfo.f2933_e, requestInfo, _d1Var, _g2Var);
                    this.f2908_b.put(_d1Var.m547_b(), runnableC2096_d2);
                    runnableC2096_d = runnableC2096_d2;
                }
            } else {
                _ds _dsVar = runnableC2096_d.f2919_d;
                if ((_dsVar == null || _dsVar.f760_g != 46) && (_dsVar == null || _dsVar.f760_g != 44)) {
                    if (_dsVar != null) {
                        if (_dsVar.f760_g == 47) {
                        }
                    }
                    this.f2908_b.remove(_d1Var.m547_b());
                    m1282_a(requestInfo);
                    return;
                }
                File file2 = _d1Var.f681_c;
                if (file2 != null) {
                    if (file2.exists()) {
                        m1280_a(requestInfo, _d1Var.f681_c.getAbsolutePath());
                    } else {
                        runnableC2096_d.f2921_f = true;
                        this.f2908_b.remove(_d1Var.m547_b());
                        m1282_a(requestInfo);
                    }
                    return;
                }
            }
            if (runnableC2096_d != null) {
                if (requestInfo.f2932_d == 10) {
                    synchronized (this.f2910_d) {
                        try {
                            if (this.f2910_d.containsKey(requestInfo.f2931_c)) {
                                C2094_b c2094_b = this.f2907_a;
                                c2094_b.getClass();
                                _ds _dsVar2 = runnableC2096_d.f2919_d;
                                int i2 = _dsVar2 != null ? _dsVar2.f760_g : 47;
                                if (i2 == 45 || i2 == 47) {
                                    _dsVar2.f760_g = 42;
                                    Intent intent2 = new Intent();
                                    intent2.setAction(runnableC2096_d.f2918_c.f682_d);
                                    intent2.putExtra("download_extra", runnableC2096_d.f2919_d);
                                    runnableC2096_d.f2917_b.sendBroadcast(intent2);
                                    c2094_b.execute(runnableC2096_d);
                                }
                            } else {
                                List<RunnableC2096_d> arrayList = this.f2909_c.get(requestInfo.f2931_c);
                                if (arrayList == null) {
                                    arrayList = new ArrayList<>();
                                    this.f2909_c.put(requestInfo.f2931_c, arrayList);
                                }
                                arrayList.add(runnableC2096_d);
                            }
                        } finally {
                        }
                    }
                } else {
                    runnableC2096_d.f2921_f = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1280_a(RequestInfo requestInfo, String str) {
        if (requestInfo == null || requestInfo.f2933_e == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = requestInfo.f2931_c;
        Bundle bundle = new Bundle();
        messageObtain.setData(bundle);
        bundle.putInt("download_progress", 100);
        bundle.putString("download_path_extra", str);
        bundle.putString("download_file_name", requestInfo.f2934_f.f679_a);
        bundle.putLong("download_total_bytes", requestInfo.f2934_f.f683_e);
        bundle.putInt("download_status_extra", 46);
        try {
            requestInfo.f2933_e.send(messageObtain);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1279_a(RequestInfo requestInfo, Exception exc) {
        if (requestInfo == null || requestInfo.f2933_e == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = requestInfo.f2931_c;
        Bundle bundle = new Bundle();
        messageObtain.setData(bundle);
        bundle.putSerializable("error_extra", exc);
        bundle.putInt("download_progress", 0);
        bundle.putString("download_file_name", requestInfo.f2934_f.f679_a);
        bundle.putString("download_path_extra", "");
        bundle.putInt("download_status_extra", 47);
        try {
            requestInfo.f2933_e.send(messageObtain);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
