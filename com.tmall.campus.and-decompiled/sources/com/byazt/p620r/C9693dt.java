package com.byazt.p620r;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Environment;
import android.text.TextUtils;
import com.byazt.p340e.C7601jq;
import com.byazt.p356et.C7703w;
import com.byazt.p402h.C8092a;
import com.byazt.p402h.C8093dt;
import com.byazt.p402h.C8094t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p474k.C8584vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9002a;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9011jq;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9053h;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p535n.InterfaceC9059mg;
import com.byazt.p535n.InterfaceC9067r;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p545nl.C9151a;
import com.byazt.p599q.C9545a;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p669t.InterfaceC10081dt;
import com.byazt.p669t.InterfaceC10083g;
import com.byazt.p669t.InterfaceC10084h;
import com.byazt.p669t.InterfaceC10085i;
import com.byazt.p669t.InterfaceC10088lg;
import com.byazt.p669t.InterfaceC10089mj;
import com.byazt.p669t.InterfaceC10090t;
import com.byazt.p669t.InterfaceC10092w;
import com.byazt.p669t.InterfaceC10093y;
import com.byazt.p669t.InterfaceC10094z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.C11042i;
import com.kwad.sdk.api.core.RequestParamsUtils;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.r.dt */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 71})
public class C9693dt {

    /* JADX INFO: renamed from: a */
    public static volatile C9693dt f43453a = null;

    /* JADX INFO: renamed from: mj */
    public static boolean f43454mj = false;

    /* JADX INFO: renamed from: vf */
    public static final String f43455vf = "dt";

    /* JADX INFO: renamed from: w */
    public static boolean f43456w = false;

    /* JADX INFO: renamed from: y */
    public static boolean f43457y = false;

    /* JADX INFO: renamed from: c */
    public InterfaceC9067r f43458c;

    /* JADX INFO: renamed from: cp */
    public InterfaceC10090t f43459cp;

    /* JADX INFO: renamed from: cz */
    public InterfaceC10089mj f43460cz;

    /* JADX INFO: renamed from: dt */
    public String f43461dt;

    /* JADX INFO: renamed from: fo */
    public int f43462fo;

    /* JADX INFO: renamed from: g */
    public Future f43463g;

    /* JADX INFO: renamed from: h */
    public InterfaceC10085i f43464h;

    /* JADX INFO: renamed from: jq */
    public InterfaceC10094z f43466jq;

    /* JADX INFO: renamed from: ju */
    public InterfaceC10081dt f43467ju;

    /* JADX INFO: renamed from: lg */
    public InterfaceC10083g f43469lg;

    /* JADX INFO: renamed from: ot */
    public InterfaceC10088lg f43470ot;

    /* JADX INFO: renamed from: qa */
    public InterfaceC10093y f43471qa;

    /* JADX INFO: renamed from: t */
    public String f43472t;

    /* JADX INFO: renamed from: tn */
    public InterfaceC9059mg f43473tn;

    /* JADX INFO: renamed from: i */
    public DownloadReceiver f43465i = new DownloadReceiver();

    /* JADX INFO: renamed from: z */
    public boolean f43474z = false;

    /* JADX INFO: renamed from: l */
    public boolean f43468l = false;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10090t m46314vf() {
        return this.f43459cp;
    }

    /* JADX INFO: renamed from: vf */
    public void m46325vf(InterfaceC10090t interfaceC10090t) {
        this.f43459cp = interfaceC10090t;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC10081dt m46297a() {
        return this.f43467ju;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC10085i m46311t() {
        return this.f43464h;
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC10083g m46301dt() {
        return this.f43469lg;
    }

    /* JADX INFO: renamed from: vf */
    public void m46328vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f43461dt = str;
    }

    /* JADX INFO: renamed from: i */
    public String m46305i() {
        return this.f43461dt;
    }

    /* JADX INFO: renamed from: w */
    public InterfaceC10089mj m46329w() {
        return this.f43460cz;
    }

    /* JADX INFO: renamed from: vf */
    public void m46324vf(InterfaceC10089mj interfaceC10089mj) {
        this.f43460cz = interfaceC10089mj;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m46309mj() {
        return C8187vf.m37098a().optInt("package_flag_config", 1) == 1;
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC10094z m46330y() {
        return this.f43466jq;
    }

    /* JADX INFO: renamed from: vf */
    public void m46327vf(InterfaceC10094z interfaceC10094z) {
        this.f43466jq = interfaceC10094z;
    }

    /* JADX INFO: renamed from: g */
    public File m46303g() {
        return Downloader.getInstance(C9018t.m42238k()).getGlobalSaveDir();
    }

    /* JADX INFO: renamed from: fo */
    public String m46302fo() {
        return this.f43472t;
    }

    private C9693dt() {
    }

    /* JADX INFO: renamed from: z */
    public static C9693dt m46296z() {
        if (f43453a == null) {
            synchronized (C9693dt.class) {
                try {
                    if (f43453a == null) {
                        f43453a = new C9693dt();
                    }
                } finally {
                }
            }
        }
        return f43453a;
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public void m46319vf(Context context, String str, InterfaceC10081dt interfaceC10081dt, InterfaceC10085i interfaceC10085i, InterfaceC10083g interfaceC10083g) {
        if (interfaceC10081dt != null) {
            this.f43467ju = interfaceC10081dt;
        }
        if (interfaceC10085i != null) {
            this.f43464h = interfaceC10085i;
        }
        if (interfaceC10083g != null) {
            this.f43469lg = interfaceC10083g;
        }
        m46287t(context);
    }

    /* JADX INFO: renamed from: t */
    private void m46287t(Context context) {
        if (context == null || f43456w) {
            return;
        }
        C11042i.m53868vf(AdBaseConstants.MIME_APK);
        C9018t.m42271vf(context);
        C9018t.m42277vf(new C9545a());
        if (this.f43468l) {
            C9018t.m42269vf(new Runnable() { // from class: com.byazt.r.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    C9693dt.this.m46288tn();
                }
            }, 5L, TimeUnit.SECONDS);
        } else {
            m46288tn();
        }
        m46285c();
        f43456w = true;
    }

    /* JADX INFO: renamed from: a */
    public void m46299a(String str) {
        Downloader.getInstance(C9018t.m42238k()).setDefaultSavePath(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tn */
    public void m46288tn() {
        synchronized (this.f43465i) {
            if (f43454mj) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.MEDIA_MOUNTED");
                intentFilter2.addDataScheme(FileSchemeHandler.SCHEME);
                C9018t.m42238k().registerReceiver(this.f43465i, intentFilter);
                C9018t.m42238k().registerReceiver(this.f43465i, intentFilter2);
                f43454mj = true;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            C8763vf.m40734a(f43455vf, "registerDownloadReceiver mIsRegistered:" + f43454mj);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m46307l() {
        if (C8187vf.m37100t().m37116vf("enable_app_install_receiver", 1) <= 0) {
            C8763vf.m40734a(f43455vf, "disable app install receiver");
            return;
        }
        synchronized (this.f43465i) {
            try {
                if (f43457y) {
                    return;
                }
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addDataScheme("package");
                    C9018t.m42238k().registerReceiver(this.f43465i, intentFilter);
                    f43457y = true;
                    InterfaceC10088lg interfaceC10088lg = this.f43470ot;
                    if (interfaceC10088lg != null) {
                        interfaceC10088lg.mo37761vf();
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
                C8763vf.m40734a(f43455vf, "tryRegisterTempAppInstallDownloadReceiver mIsAppInstallRegistered:" + f43454mj);
            } finally {
                m46284a(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m46284a(int i) {
        this.f43462fo = C8187vf.m37100t().m37116vf("app_install_keep_receiver_time_s", 60);
        C8763vf.m40734a(f43455vf, "tryUnRegisterTempAppInstallDownloadReceiver mAppInstallReceiverKeepTime:" + this.f43462fo);
        if (this.f43462fo <= 0) {
            return;
        }
        if (i > 0) {
            this.f43462fo = i;
        }
        Future future = this.f43463g;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        this.f43463g = C9018t.m42269vf(new Runnable() { // from class: com.byazt.r.dt.2
            @Override // java.lang.Runnable
            public void run() {
                C8763vf.m40734a(C9693dt.f43455vf, "registerDownloadReceiver tryUnRegisterTempAppInstallDownloadReceiver run inner");
                C9693dt.this.m46306ju();
                C9693dt.this.m46288tn();
            }
        }, this.f43462fo, TimeUnit.SECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0022 A[Catch: all -> 0x001c, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0014, B:10:0x0018, B:16:0x0022, B:17:0x0027, B:15:0x001f), top: B:22:0x0003, inners: #0 }] */
    /* JADX INFO: renamed from: ju */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m46306ju() {
        InterfaceC10088lg interfaceC10088lg;
        synchronized (this.f43465i) {
            try {
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            if (f43454mj) {
                C9018t.m42238k().unregisterReceiver(this.f43465i);
                if (f43457y && (interfaceC10088lg = this.f43470ot) != null) {
                    interfaceC10088lg.mo37760a();
                    f43454mj = false;
                    f43457y = false;
                } else {
                    f43454mj = false;
                    f43457y = false;
                }
            }
        }
        C8763vf.m40734a(f43455vf, "registerDownloadReceiver unRegisterDownloadReceiver");
    }

    /* JADX INFO: renamed from: c */
    private void m46285c() {
        C7601jq.m32758vf(new C7601jq.a() { // from class: com.byazt.r.dt.3
            @Override // com.byazt.p340e.C7601jq.a
            /* JADX INFO: renamed from: vf */
            public void mo32772vf(DownloadInfo downloadInfo, long j, boolean z, int i) {
                RetryJobSchedulerService.m46246vf(downloadInfo, j, z, i);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46295vf(Context context, int i) {
        return C9696t.m46465vf(context, i, true) == 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m46318vf(Context context, int i, int i2) {
        try {
            switch (i2) {
                case -4:
                case -1:
                    Downloader.getInstance(context).restart(i);
                    break;
                case -3:
                    C9696t.m46465vf(context, i, true);
                    break;
                case -2:
                    Downloader.getInstance(context).resume(i);
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    Downloader.getInstance(context).pause(i);
                    break;
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m46312vf(C9694i c9694i) {
        boolean z;
        int i;
        String str;
        String str2;
        int i2;
        JSONObject jSONObject;
        DownloadInfo downloadInfo;
        if (c9694i == null || c9694i.getContext() == null) {
            return 0;
        }
        try {
            List<C9879t> listM46291vf = m46291vf(c9694i.m46350dt());
            String strM46415vf = c9694i.m46415vf();
            if (TextUtils.isEmpty(strM46415vf)) {
                return 0;
            }
            final int iM46403tn = c9694i.m46403tn();
            final boolean z2 = iM46403tn == 0;
            String strM46384mp = c9694i.m46384mp();
            String strM46337a = c9694i.m46337a();
            if (TextUtils.isEmpty(strM46384mp)) {
                strM46384mp = C9696t.m46477vf(strM46415vf, strM46337a, c9694i.m46375l(), z2);
            }
            if (strM46384mp.length() > 255) {
                strM46384mp = strM46384mp.substring(strM46384mp.length() - 255);
            }
            if (TextUtils.isEmpty(strM46337a)) {
                strM46337a = strM46384mp;
            }
            String strM46375l = c9694i.m46375l();
            if (strM46384mp.endsWith(".apk") && !C9696t.m46461t(c9694i.m46375l())) {
                strM46375l = AdBaseConstants.MIME_APK;
            }
            String str3 = strM46375l;
            String strM46400t = c9694i.m46400t();
            if (TextUtils.isEmpty(c9694i.m46400t())) {
                strM46400t = C9696t.m46452a();
            }
            String str4 = strM46400t;
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(strM46384mp)) {
                return 0;
            }
            String strM46427yq = c9694i.m46427yq();
            if (TextUtils.isEmpty(strM46427yq)) {
                strM46427yq = strM46415vf;
            }
            int iM42263vf = C9018t.m42263vf(strM46427yq, str4);
            if (C8187vf.m37105vf(c9694i.m46378ls()).m37119vf("resume_task_override_settings") && (downloadInfo = Downloader.getInstance(C9018t.m42238k()).getDownloadInfo(iM42263vf)) != null) {
                try {
                    c9694i.m46413vf(new JSONObject(downloadInfo.getDownloadSettingString()));
                } catch (Throwable unused) {
                }
            }
            C8187vf.m37107vf(iM42263vf, c9694i.m46378ls());
            boolean zM46338ab = c9694i.m46338ab();
            boolean z3 = (C8187vf.m37102vf(iM42263vf).m37116vf("modify_force", 1) == 1 && !zM46338ab && C7703w.m33486dt(str4, strM46384mp) && Downloader.getInstance(c9694i.getContext()).getDownloadInfo(iM42263vf) == null) ? true : zM46338ab;
            IDownloadListener iDownloadListenerM46355fo = c9694i.m46355fo();
            if (iDownloadListenerM46355fo != null || (!c9694i.m46367i() && !c9694i.m46420w())) {
                z = z3;
                i = iM42263vf;
                str = str4;
                str2 = str3;
            } else if (c9694i.m46362h() != null) {
                iDownloadListenerM46355fo = new C8092a(c9694i.m46362h());
                z = z3;
                i = iM42263vf;
                str = str4;
                str2 = str3;
            } else {
                z = z3;
                i = iM42263vf;
                str = str4;
                str2 = str3;
                iDownloadListenerM46355fo = new C8092a(c9694i.getContext(), iM42263vf, strM46337a, str4, strM46384mp, c9694i.m46431z());
            }
            InterfaceC9053h interfaceC9053hM46379m = c9694i.m46379m();
            if (interfaceC9053hM46379m == null) {
                interfaceC9053hM46379m = new InterfaceC9053h() { // from class: com.byazt.r.dt.4
                    @Override // com.byazt.p535n.InterfaceC9053h
                    /* JADX INFO: renamed from: vf */
                    public void mo33424vf(DownloadInfo downloadInfo2, BaseException baseException, int i3) {
                        if (C9693dt.this.f43469lg != null) {
                            C9693dt.this.f43469lg.mo30834vf(downloadInfo2, baseException, i3);
                        }
                    }
                };
            }
            List<InterfaceC9056ju> listM42303yz = C9018t.m42303yz();
            if (!listM42303yz.isEmpty()) {
                Iterator<InterfaceC9056ju> it = listM42303yz.iterator();
                while (it.hasNext()) {
                    c9694i.m46409vf(it.next());
                }
            }
            String strM46431z = c9694i.m46431z();
            try {
                if (!TextUtils.isEmpty(strM46431z)) {
                    jSONObject = new JSONObject(strM46431z);
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("auto_install_with_notification", c9694i.m46383mj());
                jSONObject.put("auto_install_without_notification", c9694i.m46420w());
                strM46431z = jSONObject.toString();
            } catch (Throwable unused2) {
            }
            boolean z4 = c9694i.m46367i() || c9694i.m46420w();
            if (!z4 || C8187vf.m37102vf(i).m37110a("enable_notification_ui") <= 0) {
                i2 = i;
            } else {
                i2 = i;
                C8094t.m36346vf().m36349vf(i2, c9694i.m46423xp());
            }
            final DownloadTask autoInstall = C9002a.with(c9694i.getContext()).url(strM46415vf).backUpUrls(c9694i.m46401tc()).name(strM46384mp).title(strM46337a).savePath(str).onlyWifi(c9694i.m46426y()).extraHeaders(listM46291vf).depend(interfaceC9053hM46379m).retryCount(c9694i.m46389p()).backUpUrlRetryCount(c9694i.m46351e()).showNotification(z4).extra(strM46431z).mimeType(str2).minProgressTimeMsInterval(c9694i.m46361gn()).maxProgressCount(c9694i.m46385n()).mainThreadListener(c9694i.m46358g()).notificationListener(iDownloadListenerM46355fo).notificationEventListener(m46289vf(c9694i.m46373k())).force(z).autoResumed(c9694i.m46344cz()).showNotificationForAutoResumed(c9694i.m46369jq()).chunkStategy(c9694i.m46376lg()).chunkAdjustCalculator(c9694i.m46392qa()).needHttpsToHttpRetry(c9694i.m46372ju()).packageName(c9694i.m46342c()).md5(c9694i.m46388ot()).expectFileLength(c9694i.m46343cp()).needRetryDelay(c9694i.m46391pw()).retryDelayTimeArray(c9694i.m46421ww()).needDefaultHttpServiceBackUp(c9694i.m46402td()).needReuseFirstConnection(c9694i.m46428yz()).needReuseChunkRunnable(c9694i.m46394r()).needIndependentProcess(c9694i.m46395s()).enqueueType(c9694i.m46390po()).monitorDepend(c9694i.m46353f()).retryDelayTimeCalculator(c9694i.m46380mg()).headConnectionAvailable(c9694i.m46422xj()).fileUriProvider(c9694i.m46341bp()).diskSpaceHandler(c9694i.m46346dg()).needChunkDowngradeRetry(c9694i.m46354fj()).notificationClickCallback(c9694i.m46387oi()).downloadSetting(c9694i.m46378ls()).iconUrl(c9694i.m46423xp()).needSDKMonitor(c9694i.m46340b()).monitorScene(c9694i.m46386o()).extraMonitorStatus(c9694i.m46404u()).executorGroup(c9694i.m46368if()).throttleNetSpeed(c9694i.m46370jr()).distinctDirectory(c9694i.m46339au()).taskKey(c9694i.m46427yq()).setAutoInstall(c9694i.m46345dd());
            if (autoInstall != null && !c9694i.m46396sh().isEmpty()) {
                autoInstall.setDownloadCompleteHandlers(c9694i.m46396sh());
            }
            if (autoInstall != null) {
                if (z4 && c9694i.m46352em() && c9694i.getActivity() != null && !c9694i.getActivity().isFinishing() && !C8093dt.m36342vf()) {
                    final String str5 = strM46337a;
                    C8093dt.m36340vf(c9694i.getActivity(), new InterfaceC10084h() { // from class: com.byazt.r.dt.5
                        @Override // com.byazt.p669t.InterfaceC10084h
                        /* JADX INFO: renamed from: vf */
                        public void mo46332vf() {
                            C8763vf.m40734a(C9693dt.f43455vf, "notification permission granted, start download :" + str5);
                            C9693dt.this.m46294vf(autoInstall, iM46403tn, z2);
                        }

                        @Override // com.byazt.p669t.InterfaceC10084h
                        /* JADX INFO: renamed from: a */
                        public void mo46331a() {
                            C8763vf.m40734a(C9693dt.f43455vf, "notification permission denied, start download :" + str5);
                            C9693dt.this.m46294vf(autoInstall, iM46403tn, z2);
                        }
                    });
                } else {
                    C8763vf.m40734a(f43455vf, "notification permission need not request, start download :".concat(String.valueOf(strM46337a)));
                    C8093dt.m36339vf(i2);
                    m46294vf(autoInstall, iM46403tn, z2);
                    autoInstall.getDownloadInfo();
                }
            }
            return i2;
        } catch (Throwable th) {
            C10873vf.m53040vf(c9694i.m46353f(), (DownloadInfo) null, new BaseException(1003, C7703w.m33469a(th, "addDownloadTask")), 0);
            C8763vf.m40737i(f43455vf, String.format("add download task error:%s", th));
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m46294vf(DownloadTask downloadTask, int i, boolean z) {
        if (downloadTask == null) {
            return;
        }
        downloadTask.download();
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            downloadInfo.setAntiHijackErrorCode(i);
        }
        if (downloadInfo == null || !z) {
            return;
        }
        downloadInfo.setSavePathRedirected(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<C9879t> m46291vf(List<C9879t> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            boolean z = false;
            for (C9879t c9879t : list) {
                if (c9879t != null && !TextUtils.isEmpty(c9879t.m47636vf()) && !TextUtils.isEmpty(c9879t.m47635a())) {
                    if (c9879t.m47636vf().equals(RequestParamsUtils.USER_AGENT_KEY)) {
                        z = true;
                    }
                    arrayList.add(new C9879t(c9879t.m47636vf(), c9879t.m47635a()));
                }
            }
            if (!z) {
            }
        } else {
            arrayList.add(new C9879t(RequestParamsUtils.USER_AGENT_KEY, C8584vf.f38049vf));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public String m46315vf(String str, String str2) {
        return (TextUtils.isEmpty(str) || !str.endsWith(".apk") || C9696t.m46461t(str2)) ? str2 : AdBaseConstants.MIME_APK;
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC9074ww m46289vf(final InterfaceC10092w interfaceC10092w) {
        if (interfaceC10092w == null) {
            return null;
        }
        return new InterfaceC9074ww() { // from class: com.byazt.r.dt.6
            @Override // com.byazt.p535n.InterfaceC9074ww
            /* JADX INFO: renamed from: vf */
            public void mo33454vf(int i, DownloadInfo downloadInfo, String str, String str2) {
                if (i != 1 && i != 3) {
                    switch (i) {
                        case 8:
                            downloadInfo.getPackageName();
                            break;
                        case 9:
                            C9018t.m42238k();
                            break;
                    }
                    return;
                }
                downloadInfo.getStatus();
                downloadInfo.getDownloadTime();
            }

            @Override // com.byazt.p535n.InterfaceC9074ww
            /* JADX INFO: renamed from: vf */
            public boolean mo33455vf(boolean z) {
                return interfaceC10092w.m49100vf(z);
            }

            @Override // com.byazt.p535n.InterfaceC9074ww
            /* JADX INFO: renamed from: vf */
            public String mo33453vf() {
                return interfaceC10092w.m49099vf();
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public DownloadInfo m46313vf(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                DownloadInfo downloadInfoM46290vf = m46290vf(context, str, m46303g());
                if (downloadInfoM46290vf == null) {
                    downloadInfoM46290vf = m46290vf(context, str, C9151a.m42947vf(context, Environment.DIRECTORY_DOWNLOADS));
                }
                if (downloadInfoM46290vf == null) {
                    downloadInfoM46290vf = m46290vf(context, str, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                }
                if (downloadInfoM46290vf == null) {
                    downloadInfoM46290vf = m46290vf(context, str, C9151a.m42946vf(context));
                }
                return (downloadInfoM46290vf == null && C8187vf.m37100t().m37119vf("get_download_info_by_list")) ? m46282a(context, str) : downloadInfoM46290vf;
            } catch (Throwable th) {
                C8763vf.m40734a(f43455vf, String.format("getAppDownloadInfo error:%s", th.getMessage()));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private DownloadInfo m46290vf(Context context, String str, File file) {
        if (context == null || TextUtils.isEmpty(str) || file == null) {
            return null;
        }
        return Downloader.getInstance(context).getDownloadInfo(str, file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: a */
    private DownloadInfo m46282a(Context context, String str) {
        List<DownloadInfo> downloadInfoList = Downloader.getInstance(context).getDownloadInfoList(str);
        if (downloadInfoList == null) {
            return null;
        }
        for (DownloadInfo downloadInfo : downloadInfoList) {
            if (downloadInfo != null && downloadInfo.isSavePathRedirected()) {
                return downloadInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public List<DownloadInfo> m46316vf(Context context) {
        return Downloader.getInstance(context).getUnCompletedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK);
    }

    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> m46298a(Context context) {
        return Downloader.getInstance(context).getDownloadingDownloadInfosWithMimeType(AdBaseConstants.MIME_APK);
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC10093y m46304h() {
        return this.f43471qa;
    }

    /* JADX INFO: renamed from: vf */
    public void m46326vf(InterfaceC10093y interfaceC10093y) {
        this.f43471qa = interfaceC10093y;
    }

    /* JADX INFO: renamed from: lg */
    public InterfaceC9011jq m46308lg() {
        return Downloader.getInstance(C9018t.m42238k()).getReserveWifiStatusListener();
    }

    /* JADX INFO: renamed from: vf */
    public void m46320vf(InterfaceC9011jq interfaceC9011jq) {
        Downloader.getInstance(C9018t.m42238k()).setReserveWifiStatusListener(interfaceC9011jq);
    }

    /* JADX INFO: renamed from: vf */
    public void m46321vf(InterfaceC9059mg interfaceC9059mg) {
        this.f43473tn = interfaceC9059mg;
    }

    /* JADX INFO: renamed from: qa */
    public InterfaceC9059mg m46310qa() {
        return this.f43473tn;
    }

    /* JADX INFO: renamed from: vf */
    public void m46322vf(InterfaceC9067r interfaceC9067r) {
        this.f43458c = interfaceC9067r;
    }

    /* JADX INFO: renamed from: cz */
    public InterfaceC9067r m46300cz() {
        return this.f43458c;
    }

    /* JADX INFO: renamed from: vf */
    public void m46317vf(int i) {
        if (C8187vf.m37100t().m37116vf("enable_app_install_receiver", 1) <= 0) {
            return;
        }
        m46307l();
        m46284a(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m46323vf(InterfaceC10088lg interfaceC10088lg) {
        this.f43470ot = interfaceC10088lg;
    }
}
