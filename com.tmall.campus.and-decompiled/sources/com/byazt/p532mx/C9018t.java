package com.byazt.p532mx;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p340e.AbstractC7608vf;
import com.byazt.p340e.C7594a;
import com.byazt.p340e.C7596dt;
import com.byazt.p340e.C7597fo;
import com.byazt.p340e.C7598g;
import com.byazt.p340e.C7600i;
import com.byazt.p340e.C7603l;
import com.byazt.p340e.C7605mj;
import com.byazt.p340e.C7607t;
import com.byazt.p340e.C7609w;
import com.byazt.p340e.C7610y;
import com.byazt.p340e.DownloadHandleService;
import com.byazt.p356et.C7703w;
import com.byazt.p384gb.ThreadFactoryC7958vf;
import com.byazt.p403ha.C8097dt;
import com.byazt.p403ha.C8098i;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.IDownloadHttpService;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p428i.InterfaceC8204mj;
import com.byazt.p428i.InterfaceC8207w;
import com.byazt.p428i.InterfaceC8208y;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.InterfaceC9016ot;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9064po;
import com.byazt.p535n.InterfaceC9070td;
import com.byazt.p535n.InterfaceC9078z;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import com.byazt.p782y.C10873vf;
import com.byazt.p782y.InterfaceC10871a;
import com.byazt.p782y.InterfaceC10872t;
import com.byazt.p803z.C11042i;
import com.byazt.p803z.EnumC11041dt;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mx.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 15})
public class C9018t {

    /* JADX INFO: renamed from: a */
    public static volatile InterfaceC9007fo f40062a;

    /* JADX INFO: renamed from: au */
    public static volatile boolean f40064au;

    /* JADX INFO: renamed from: b */
    public static boolean f40065b;

    /* JADX INFO: renamed from: bp */
    public static final int f40066bp;

    /* JADX INFO: renamed from: c */
    public static volatile ExecutorService f40067c;

    /* JADX INFO: renamed from: cp */
    public static volatile ExecutorService f40068cp;

    /* JADX INFO: renamed from: cz */
    public static volatile ExecutorService f40069cz;

    /* JADX INFO: renamed from: dt */
    public static volatile InterfaceC9022y f40070dt;

    /* JADX INFO: renamed from: e */
    public static volatile InterfaceC9015mj f40071e;

    /* JADX INFO: renamed from: em */
    public static final List<Object> f40072em;

    /* JADX INFO: renamed from: f */
    public static final int f40073f;

    /* JADX INFO: renamed from: fj */
    public static volatile InterfaceC9016ot f40074fj;

    /* JADX INFO: renamed from: fo */
    public static volatile IDownloadHttpService f40075fo;

    /* JADX INFO: renamed from: g */
    public static volatile vf f40076g;

    /* JADX INFO: renamed from: h */
    public static volatile InterfaceC9013l f40078h;

    /* JADX INFO: renamed from: i */
    public static volatile InterfaceC9061n f40079i;

    /* JADX INFO: renamed from: if */
    public static int f40080if;

    /* JADX INFO: renamed from: jq */
    public static volatile ExecutorService f40081jq;

    /* JADX INFO: renamed from: jr */
    public static boolean f40082jr;

    /* JADX INFO: renamed from: ju */
    public static volatile InterfaceC8208y f40083ju;

    /* JADX INFO: renamed from: k */
    public static final int f40084k;

    /* JADX INFO: renamed from: l */
    public static volatile IDownloadHttpService f40085l;

    /* JADX INFO: renamed from: lg */
    public static volatile ExecutorService f40086lg;

    /* JADX INFO: renamed from: m */
    public static final int f40087m;

    /* JADX INFO: renamed from: mg */
    public static volatile InterfaceC9070td f40088mg;

    /* JADX INFO: renamed from: mj */
    public static volatile InterfaceC9014lg f40089mj;

    /* JADX INFO: renamed from: mp */
    public static int f40090mp;

    /* JADX INFO: renamed from: o */
    public static InterfaceC9011jq f40092o;

    /* JADX INFO: renamed from: oi */
    public static int f40093oi;

    /* JADX INFO: renamed from: ot */
    public static volatile ExecutorService f40094ot;

    /* JADX INFO: renamed from: p */
    public static volatile ScheduledExecutorService f40095p;

    /* JADX INFO: renamed from: pw */
    public static volatile DownloadReceiver f40097pw;

    /* JADX INFO: renamed from: qa */
    public static volatile ExecutorService f40098qa;

    /* JADX INFO: renamed from: s */
    public static volatile InterfaceC8207w f40100s;

    /* JADX INFO: renamed from: sh */
    public static boolean f40101sh;

    /* JADX INFO: renamed from: t */
    public static volatile InterfaceC9023z f40102t;

    /* JADX INFO: renamed from: td */
    public static volatile InterfaceC9005cz f40103td;

    /* JADX INFO: renamed from: tn */
    public static volatile ExecutorService f40104tn;

    /* JADX INFO: renamed from: u */
    public static InterfaceC10872t f40105u;

    /* JADX INFO: renamed from: vf */
    public static volatile Context f40106vf;

    /* JADX INFO: renamed from: w */
    public static volatile AbstractC7608vf f40107w;

    /* JADX INFO: renamed from: ww */
    public static volatile InterfaceC9019tn f40108ww;

    /* JADX INFO: renamed from: xj */
    public static volatile InterfaceC8207w f40109xj;

    /* JADX INFO: renamed from: y */
    public static volatile InterfaceC9014lg f40110y;

    /* JADX INFO: renamed from: yq */
    public static final List<InterfaceC9078z> f40111yq;

    /* JADX INFO: renamed from: yz */
    public static volatile InterfaceC10871a f40112yz;

    /* JADX INFO: renamed from: z */
    public static volatile InterfaceC8208y f40113z;

    /* JADX INFO: renamed from: gn */
    public static volatile List<InterfaceC9064po> f40077gn = new ArrayList();

    /* JADX INFO: renamed from: n */
    public static volatile boolean f40091n = false;

    /* JADX INFO: renamed from: r */
    public static volatile OkHttpClient f40099r = null;

    /* JADX INFO: renamed from: po */
    public static final List<InterfaceC9056ju> f40096po = new ArrayList();

    /* JADX INFO: renamed from: ab */
    public static boolean f40063ab = false;

    /* JADX INFO: renamed from: com.byazt.mx.t$vf */
    public interface vf {

        /* JADX INFO: renamed from: com.byazt.mx.t$vf$vf, reason: collision with other inner class name */
        public interface InterfaceC26017vf {
            /* JADX INFO: renamed from: vf */
            void mo32725vf();
        }

        /* JADX INFO: renamed from: a */
        InterfaceC9012ju mo42121a();

        /* JADX INFO: renamed from: vf */
        InterfaceC9003c mo42122vf(InterfaceC26017vf interfaceC26017vf);

        /* JADX INFO: renamed from: vf */
        InterfaceC9014lg mo42123vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m42276vf(InterfaceC9011jq interfaceC9011jq) {
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() + 1;
        f40073f = iAvailableProcessors;
        f40087m = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        f40084k = iAvailableProcessors;
        f40066bp = iAvailableProcessors;
        f40093oi = 8192;
        f40111yq = new ArrayList();
        f40072em = new ArrayList();
        f40082jr = true;
        f40065b = false;
        f40064au = false;
    }

    private C9018t() {
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m42274vf(DownloaderBuilder downloaderBuilder) {
        if (f40064au) {
            C8763vf.m40737i("DownloadComponentManager", "component has init");
            return;
        }
        boolean z = f40091n;
        m42256t(downloaderBuilder);
        if (f40062a == null) {
            f40062a = new C7596dt();
        }
        if (f40089mj == null) {
            f40089mj = new C7610y();
        }
        if (f40110y == null && f40076g != null) {
            f40110y = f40076g.mo42123vf();
        }
        if (f40102t == null) {
            f40102t = new C7598g();
        }
        if (f40107w == null) {
            f40107w = new C7600i();
        }
        if (f40070dt == null) {
            f40070dt = new C7607t();
        }
        if (f40071e == null) {
            f40071e = new C7594a();
        }
        if (f40108ww == null) {
            f40108ww = new C7597fo();
        }
        int i = f40090mp;
        if (i <= 0 || i > f40073f) {
            f40090mp = f40073f;
        }
        m42236jr();
        if (f40091n && !z && !C7703w.m33508t()) {
            C7603l.m32839vf(true).startService();
        } else if (C7703w.m33483dt()) {
            ExecutorService executorServiceM42237ju = m42237ju();
            if (executorServiceM42237ju != null) {
                executorServiceM42237ju.execute(new Runnable() { // from class: com.byazt.mx.t.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Context contextM42238k = C9018t.m42238k();
                        if (contextM42238k != null) {
                            C7703w.m33482dt(contextM42238k);
                        }
                    }
                });
            }
        } else {
            Context contextM42238k = m42238k();
            if (contextM42238k != null) {
                C7703w.m33482dt(contextM42238k);
            }
        }
        m42254s();
        f40064au = true;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m42210a(DownloaderBuilder downloaderBuilder) {
        m42256t(downloaderBuilder);
    }

    /* JADX INFO: renamed from: t */
    private static void m42256t(DownloaderBuilder downloaderBuilder) {
        if (downloaderBuilder != null) {
            if (downloaderBuilder.getContext() != null) {
                m42271vf(downloaderBuilder.getContext());
            }
            if (downloaderBuilder.getDownloadCache() != null) {
                m42275vf(downloaderBuilder.getDownloadCache());
            }
            if (downloaderBuilder.getIdGenerator() != null) {
                m42281vf(downloaderBuilder.getIdGenerator());
            }
            if (downloaderBuilder.getChunkCntCalculator() != null) {
                m42280vf(downloaderBuilder.getChunkCntCalculator());
            }
            if (downloaderBuilder.getNotificationClickCallback() != null) {
                m42282vf(downloaderBuilder.getNotificationClickCallback());
            }
            if (downloaderBuilder.getMaxDownloadPoolSize() != 0) {
                m42209a(downloaderBuilder.getMaxDownloadPoolSize());
            }
            if (downloaderBuilder.getHttpService() != null) {
                m42272vf(downloaderBuilder.getHttpService());
            }
            if (downloaderBuilder.getHeadHttpService() != null) {
                m42273vf(downloaderBuilder.getHeadHttpService());
            }
            if (downloaderBuilder.getDownloadLaunchHandler() != null) {
                m42277vf(downloaderBuilder.getDownloadLaunchHandler());
            }
            if (downloaderBuilder.getCPUThreadExecutor() != null) {
                m42258t(downloaderBuilder.getCPUThreadExecutor());
            }
            if (downloaderBuilder.getIOThreadExecutor() != null) {
                m42223dt(downloaderBuilder.getIOThreadExecutor());
            }
            if (downloaderBuilder.getMixDefaultDownloadExecutor() != null) {
                m42233i(downloaderBuilder.getMixDefaultDownloadExecutor());
            }
            if (downloaderBuilder.getMixFrequentDownloadExecutor() != null) {
                m42297w(downloaderBuilder.getMixFrequentDownloadExecutor());
            }
            if (downloaderBuilder.getMixApkDownloadExecutor() != null) {
                m42244mj(downloaderBuilder.getMixApkDownloadExecutor());
            }
            if (downloaderBuilder.getDBThreadExecutor() != null) {
                m42301y(downloaderBuilder.getDBThreadExecutor());
            }
            if (downloaderBuilder.getChunkThreadExecutor() != null) {
                m42293vf(downloaderBuilder.getChunkThreadExecutor());
            }
            if (downloaderBuilder.getOkHttpDispatcherExecutor() != null) {
                m42215a(downloaderBuilder.getOkHttpDispatcherExecutor());
            }
            if (!downloaderBuilder.getDownloadCompleteHandlers().isEmpty()) {
                m42292vf(downloaderBuilder.getDownloadCompleteHandlers());
            }
            if (downloaderBuilder.getMonitorConfig() != null) {
                f40103td = downloaderBuilder.getMonitorConfig();
            }
            if (downloaderBuilder.getWriteBufferSize() > 1024) {
                f40093oi = downloaderBuilder.getWriteBufferSize();
            }
            if (downloaderBuilder.getChunkAdjustCalculator() != null) {
                m42278vf(downloaderBuilder.getChunkAdjustCalculator());
            }
            if (downloaderBuilder.isDownloadInMultiProcess()) {
                f40091n = true;
            }
            if (downloaderBuilder.getDownloadExpSwitch() != 0) {
                f40080if = downloaderBuilder.getDownloadExpSwitch();
            }
            if (downloaderBuilder.getDownloadSetting() != null) {
                m42284vf(downloaderBuilder.getDownloadSetting());
            }
            if (downloaderBuilder.getDownloadDns() != null) {
                f40100s = downloaderBuilder.getDownloadDns();
            }
            if (downloaderBuilder.getTTNetHandler() != null) {
                InterfaceC9016ot tTNetHandler = downloaderBuilder.getTTNetHandler();
                f40074fj = tTNetHandler;
                if (tTNetHandler.mo42205vf()) {
                    m42272vf(f40074fj.mo42202a());
                    m42273vf(f40074fj.mo42203t());
                } else {
                    m42272vf(m42300y());
                    m42273vf(m42229g());
                }
            }
            m42216a(downloaderBuilder.needAutoRefreshUnSuccessTask());
            if (downloaderBuilder.getDownloadMonitorListener() != null) {
                m42287vf(downloaderBuilder.getDownloadMonitorListener());
            }
        }
    }

    /* JADX INFO: renamed from: jr */
    private static void m42236jr() {
        if (f40097pw == null) {
            f40097pw = new DownloadReceiver();
        }
        if (f40063ab) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            f40106vf.registerReceiver(f40097pw, intentFilter);
            f40063ab = true;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m42270vf() {
        try {
            if (f40063ab && f40097pw != null && f40106vf != null) {
                f40106vf.unregisterReceiver(f40097pw);
                f40063ab = false;
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m42208a() {
        if (f40091n) {
            return;
        }
        f40091n = true;
        try {
            Intent intent = new Intent(m42238k(), (Class<?>) DownloadHandleService.class);
            intent.setAction("com.ss.android.downloader.action.MULTI_PROCESS_NOTIFY");
            m42238k().startService(intent);
            if (!C7703w.m33508t()) {
                C7603l.m32839vf(true).startService();
            }
        } catch (Throwable th) {
            f40091n = false;
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: t */
    public static synchronized boolean m42259t() {
        return f40091n;
    }

    /* JADX INFO: renamed from: dt */
    public static IDownloadHttpService m42222dt() {
        return f40075fo;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42283vf(InterfaceC9064po interfaceC9064po) {
        if (interfaceC9064po == null) {
            return;
        }
        synchronized (f40077gn) {
            f40077gn.add(interfaceC9064po);
        }
    }

    /* JADX INFO: renamed from: i */
    public static List<InterfaceC9064po> m42232i() {
        List<InterfaceC9064po> list;
        synchronized (f40077gn) {
            list = f40077gn;
        }
        return list;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42285vf(InterfaceC9078z interfaceC9078z) {
        List<InterfaceC9078z> list = f40111yq;
        synchronized (list) {
            if (interfaceC9078z != null) {
                try {
                    if (!list.contains(interfaceC9078z)) {
                        list.add(interfaceC9078z);
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42211a(InterfaceC9078z interfaceC9078z) {
        List<InterfaceC9078z> list = f40111yq;
        synchronized (list) {
            if (interfaceC9078z != null) {
                try {
                    if (list.contains(interfaceC9078z)) {
                        list.remove(interfaceC9078z);
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42289vf(EnumC11041dt enumC11041dt) {
        List<InterfaceC9078z> list = f40111yq;
        synchronized (list) {
            try {
                for (InterfaceC9078z interfaceC9078z : list) {
                    if (interfaceC9078z != null && enumC11041dt != EnumC11041dt.SYNC_START && enumC11041dt == EnumC11041dt.SYNC_SUCCESS) {
                        interfaceC9078z.mo42561vf();
                    }
                }
                if (enumC11041dt == EnumC11041dt.SYNC_SUCCESS) {
                    f40111yq.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42286vf(DownloadTask downloadTask, int i) {
        List<Object> list = f40072em;
        synchronized (list) {
            try {
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42212a(DownloadTask downloadTask, int i) {
        List<Object> list = f40072em;
        synchronized (list) {
            try {
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC8208y m42296w() {
        return f40113z;
    }

    /* JADX INFO: renamed from: mj */
    public static InterfaceC10871a m42243mj() {
        return f40112yz;
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8201g m42266vf(boolean z, int i, String str, List<C9879t> list) throws Exception {
        return m42265vf(z, i, str, null, list, 0, false, null);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8201g m42265vf(boolean z, int i, String str, String str2, List<C9879t> list, int i2, boolean z2, DownloadInfo downloadInfo) throws Exception {
        List<C9879t> list2;
        int i3;
        InterfaceC8201g interfaceC8201gM42264vf;
        if (!TextUtils.isEmpty(str2)) {
            List<C9879t> arrayList = list == null ? new ArrayList<>() : list;
            arrayList.add(new C9879t("ss_d_request_host_ip_114", str2));
            list2 = arrayList;
            i3 = 1;
        } else if (z) {
            list2 = list;
            i3 = i2;
        } else {
            i3 = 2;
            list2 = list;
        }
        int[] iArrM42295vf = m42295vf(i3);
        Exception exc = null;
        for (int i4 : iArrM42295vf) {
            try {
                interfaceC8201gM42264vf = m42264vf(i, str, str2, list2, i4, z2, downloadInfo);
            } catch (Exception e) {
                if (downloadInfo.isExpiredRedownload() && C7703w.m33503mj(e) && C7703w.m33516t(list2)) {
                    C8763vf.m40741vf("dcach::http exception 304, throw excepiton, not retry " + e);
                    throw e;
                }
                exc = e;
            }
            if (interfaceC8201gM42264vf != null) {
                return interfaceC8201gM42264vf;
            }
        }
        if (exc == null) {
            return null;
        }
        throw exc;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static InterfaceC8201g m42264vf(int i, String str, String str2, List<C9879t> list, int i2, boolean z, DownloadInfo downloadInfo) throws Throwable {
        IDownloadHttpService iDownloadHttpServiceM42222dt = i2 == 1 ? m42222dt() : m42300y();
        if (iDownloadHttpServiceM42222dt == null) {
            throw new BaseException(1022, new IOException("httpService not exist, netLib = " + i2));
        }
        IOException iOException = null;
        long jCurrentTimeMillis = 0;
        if (z) {
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        InterfaceC8201g interfaceC8201gDownloadWithConnection = iDownloadHttpServiceM42222dt.downloadWithConnection(i, str, list);
                        if (z) {
                            C10873vf.m53039vf(interfaceC8201gDownloadWithConnection, str, str2, System.currentTimeMillis() - jCurrentTimeMillis, "get", i2, null, downloadInfo);
                        }
                        return interfaceC8201gDownloadWithConnection;
                    } catch (IOException e) {
                        e = e;
                        iOException = e;
                        throw iOException;
                    }
                } catch (Throwable th) {
                    th = th;
                    IOException iOException2 = iOException;
                    if (z) {
                        C10873vf.m53039vf(null, str, str2, System.currentTimeMillis() - jCurrentTimeMillis, "get", i2, iOException2, downloadInfo);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
                IOException iOException22 = iOException;
                if (z) {
                }
                throw th;
            }
        } else {
            InterfaceC8201g interfaceC8201gDownloadWithConnection2 = iDownloadHttpServiceM42222dt.downloadWithConnection(i, str, list);
            if (z) {
            }
            return interfaceC8201gDownloadWithConnection2;
        }
        iOException = e;
        throw iOException;
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8204mj m42267vf(String str, List<C9879t> list) throws Exception {
        return m42268vf(str, list, 0, false, null);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8204mj m42268vf(String str, List<C9879t> list, int i, boolean z, DownloadInfo downloadInfo) throws Exception {
        InterfaceC8204mj interfaceC8204mjM42207a;
        Exception e = null;
        for (int i2 : m42295vf(i)) {
            try {
                interfaceC8204mjM42207a = m42207a(str, list, i2, z, downloadInfo);
            } catch (Exception e2) {
                e = e2;
            }
            if (interfaceC8204mjM42207a != null) {
                return interfaceC8204mjM42207a;
            }
        }
        if (e == null) {
            return null;
        }
        throw e;
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC8204mj m42207a(String str, List<C9879t> list, int i, boolean z, DownloadInfo downloadInfo) throws BaseException, IOException {
        InterfaceC8208y interfaceC8208yM42296w = i == 1 ? m42296w() : m42229g();
        if (interfaceC8208yM42296w == null) {
            throw new BaseException(1022, new IOException("httpService not exist, netLib = " + i));
        }
        long jCurrentTimeMillis = 0;
        try {
            if (z) {
                try {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } catch (IOException e) {
                    throw e;
                }
            }
            InterfaceC8204mj interfaceC8204mjMo32950vf = interfaceC8208yM42296w.mo32950vf(str, list);
            if (z) {
                C10873vf.m53039vf(interfaceC8204mjMo32950vf, str, null, System.currentTimeMillis() - jCurrentTimeMillis, "head", i, null, downloadInfo);
            }
            return interfaceC8204mjMo32950vf;
        } catch (Throwable th) {
            if (z) {
                C10873vf.m53039vf(null, str, null, System.currentTimeMillis() - jCurrentTimeMillis, "head", i, null, downloadInfo);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int[] m42295vf(int i) {
        if (i == 1) {
            return new int[]{0};
        }
        if (i == 2) {
            return new int[]{1};
        }
        if (i == 3) {
            return new int[]{0, 1};
        }
        return new int[]{1, 0};
    }

    /* JADX INFO: renamed from: y */
    public static IDownloadHttpService m42300y() {
        if (f40085l == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40085l == null) {
                        f40085l = new C7605mj();
                    }
                } finally {
                }
            }
        }
        return f40085l;
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC8208y m42229g() {
        if (f40083ju == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40083ju == null) {
                        f40083ju = new C7609w();
                    }
                } finally {
                }
            }
        }
        return f40083ju;
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m42277vf(InterfaceC9013l interfaceC9013l) {
        if (interfaceC9013l != null) {
            f40078h = interfaceC9013l;
            if (f40062a instanceof C7596dt) {
                ((C7596dt) f40062a).m32723y();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m42258t(ExecutorService executorService) {
        if (executorService != null) {
            f40086lg = executorService;
        }
    }

    /* JADX INFO: renamed from: dt */
    private static void m42223dt(ExecutorService executorService) {
        if (executorService != null) {
            f40098qa = executorService;
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m42233i(ExecutorService executorService) {
        if (executorService != null) {
            f40069cz = executorService;
        }
    }

    /* JADX INFO: renamed from: w */
    private static void m42297w(ExecutorService executorService) {
        if (executorService != null) {
            f40081jq = executorService;
        }
    }

    /* JADX INFO: renamed from: mj */
    private static void m42244mj(ExecutorService executorService) {
        if (executorService != null) {
            f40104tn = executorService;
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m42301y(ExecutorService executorService) {
        if (executorService != null) {
            f40067c = executorService;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42293vf(ExecutorService executorService) {
        if (executorService != null) {
            f40094ot = executorService;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42215a(ExecutorService executorService) {
        if (executorService != null) {
            f40068cp = executorService;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m42292vf(List<InterfaceC9056ju> list) {
        List<InterfaceC9056ju> list2 = f40096po;
        if (list2.isEmpty()) {
            synchronized (list2) {
                list2.addAll(list);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42294vf(boolean z) {
        f40065b = z;
    }

    /* JADX INFO: renamed from: fo */
    public static boolean m42228fo() {
        return C8187vf.m37100t().m37116vf("switch_not_auto_boot_service", f40065b ? 1 : 0) > 0;
    }

    /* JADX INFO: renamed from: z */
    public static synchronized InterfaceC9005cz m42304z() {
        return f40103td;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42290vf(Runnable runnable) {
        m42291vf(runnable, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m42213a(Runnable runnable) {
        m42214a(runnable, false);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42291vf(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !C7703w.m33483dt()) {
            runnable.run();
        } else {
            m42239l().execute(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42214a(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !C7703w.m33483dt()) {
            runnable.run();
        } else {
            m42237ju().execute(runnable);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m42257t(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!C7703w.m33483dt()) {
            runnable.run();
        } else {
            m42235jq().execute(runnable);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Future m42269vf(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            return null;
        }
        return m42219c().schedule(runnable, j, timeUnit);
    }

    /* JADX INFO: renamed from: l */
    public static ExecutorService m42239l() {
        if (f40086lg == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40086lg == null) {
                        int i = f40073f;
                        C8097dt c8097dt = new C8097dt(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC7958vf("DownloadThreadPool-cpu-fixed", true));
                        try {
                            c8097dt.allowCoreThreadTimeOut(true);
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                        f40086lg = c8097dt;
                    }
                } finally {
                }
            }
        }
        return f40086lg;
    }

    /* JADX INFO: renamed from: ju */
    public static ExecutorService m42237ju() {
        return f40098qa != null ? f40098qa : m42239l();
    }

    /* JADX INFO: renamed from: h */
    public static ExecutorService m42231h() {
        return f40081jq != null ? f40081jq : m42252qa();
    }

    /* JADX INFO: renamed from: lg */
    public static ExecutorService m42240lg() {
        return f40104tn != null ? f40104tn : m42252qa();
    }

    /* JADX INFO: renamed from: qa */
    public static ExecutorService m42252qa() {
        if (f40069cz == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40069cz == null) {
                        int i = f40084k;
                        C8097dt c8097dt = new C8097dt(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC7958vf("DownloadThreadPool-mix-fixed", true));
                        try {
                            c8097dt.allowCoreThreadTimeOut(true);
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                        f40069cz = c8097dt;
                    }
                } finally {
                }
            }
        }
        return f40069cz;
    }

    /* JADX INFO: renamed from: cz */
    public static ExecutorService m42221cz() {
        if (f40094ot == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40094ot == null) {
                        int i = f40087m;
                        C8097dt c8097dt = new C8097dt(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC7958vf("DownloadThreadPool-chunk-fixed", true));
                        try {
                            c8097dt.allowCoreThreadTimeOut(true);
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                        f40094ot = c8097dt;
                    }
                } finally {
                }
            }
        }
        return f40094ot;
    }

    /* JADX INFO: renamed from: jq */
    public static ExecutorService m42235jq() {
        if (f40067c == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40067c == null) {
                        int i = f40066bp;
                        C8097dt c8097dt = new C8097dt(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC7958vf("DownloadThreadPool-db-fixed", true));
                        try {
                            c8097dt.allowCoreThreadTimeOut(true);
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                        f40067c = c8097dt;
                    }
                } finally {
                }
            }
        }
        return f40067c;
    }

    /* JADX INFO: renamed from: tn */
    public static OkHttpClient m42261tn() {
        if (f40099r == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40099r == null) {
                        f40099r = m42248ot().build();
                    }
                } finally {
                }
            }
        }
        return f40099r;
    }

    /* JADX INFO: renamed from: c */
    public static ScheduledExecutorService m42219c() {
        if (f40095p == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40095p == null) {
                        f40095p = new C8098i(1, new ThreadFactoryC7958vf("DownloadThreadPool-Schedule", true));
                    }
                } finally {
                }
            }
        }
        return f40095p;
    }

    /* JADX INFO: renamed from: ot */
    public static OkHttpClient.Builder m42248ot() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.connectTimeout(30000L, timeUnit).readTimeout(30000L, timeUnit).writeTimeout(30000L, timeUnit).retryOnConnectionFailure(true).followRedirects(true).protocols(Collections.singletonList(Protocol.HTTP_1_1));
        if (f40068cp != null) {
            builder.dispatcher(new Dispatcher(f40068cp));
        }
        return builder;
    }

    /* JADX INFO: renamed from: cp */
    public static InterfaceC8207w m42220cp() {
        return f40100s;
    }

    /* JADX INFO: renamed from: p */
    public static InterfaceC8207w m42249p() {
        if (f40109xj == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40109xj == null) {
                        f40109xj = new InterfaceC8207w() { // from class: com.byazt.mx.t.2
                            @Override // com.byazt.p428i.InterfaceC8207w
                            /* JADX INFO: renamed from: vf */
                            public List<InetAddress> mo37252vf(String str) throws UnknownHostException {
                                return Dns.SYSTEM.lookup(str);
                            }
                        };
                    }
                } finally {
                }
            }
        }
        return f40109xj;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized InterfaceC9013l m42224e() {
        return f40078h;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42272vf(IDownloadHttpService iDownloadHttpService) {
        if (iDownloadHttpService != null) {
            f40075fo = iDownloadHttpService;
        }
        f40101sh = f40075fo != null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42273vf(InterfaceC8208y interfaceC8208y) {
        if (interfaceC8208y != null) {
            f40113z = interfaceC8208y;
        }
    }

    /* JADX INFO: renamed from: pw */
    public static InterfaceC9007fo m42251pw() {
        if (f40062a == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40062a == null) {
                        f40062a = new C7596dt();
                    }
                } finally {
                }
            }
        }
        return f40062a;
    }

    /* JADX INFO: renamed from: vf */
    private static void m42275vf(InterfaceC9007fo interfaceC9007fo) {
        if (interfaceC9007fo != null) {
            f40062a = interfaceC9007fo;
        }
    }

    /* JADX INFO: renamed from: ww */
    public static InterfaceC9014lg m42298ww() {
        if (f40089mj == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40089mj == null) {
                        f40089mj = new C7610y();
                    }
                } finally {
                }
            }
        }
        return f40089mj;
    }

    /* JADX INFO: renamed from: td */
    public static InterfaceC9014lg m42260td() {
        if (f40110y == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40110y == null) {
                        f40110y = f40076g.mo42123vf();
                    }
                } finally {
                }
            }
        }
        return f40110y;
    }

    /* JADX INFO: renamed from: yz */
    public static List<InterfaceC9056ju> m42303yz() {
        return f40096po;
    }

    /* JADX INFO: renamed from: mg */
    public static InterfaceC9023z m42242mg() {
        if (f40102t == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40102t == null) {
                        f40102t = new C7598g();
                    }
                } finally {
                }
            }
        }
        return f40102t;
    }

    /* JADX INFO: renamed from: gn */
    public static AbstractC7608vf m42230gn() {
        if (f40107w == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40107w == null) {
                        f40107w = new C7600i();
                    }
                } finally {
                }
            }
        }
        return f40107w;
    }

    /* JADX INFO: renamed from: vf */
    private static void m42281vf(InterfaceC9023z interfaceC9023z) {
        if (interfaceC9023z != null) {
            f40102t = interfaceC9023z;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m42209a(int i) {
        if (i > 0) {
            f40090mp = i;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m42287vf(InterfaceC10871a interfaceC10871a) {
        if (interfaceC10871a != null) {
            f40112yz = interfaceC10871a;
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m42246n() {
        return f40080if;
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public static JSONObject m42253r() {
        if (f40088mg == null || f40088mg.mo42556vf() == null) {
            return C11042i.f50592g;
        }
        return f40088mg.mo42556vf();
    }

    /* JADX INFO: renamed from: s */
    public static void m42254s() {
        if (TextUtils.isEmpty(C11042i.f50595t)) {
            C11042i.f50595t = "oppo";
            C11042i.f50590a = "oppo".toUpperCase();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42284vf(InterfaceC9070td interfaceC9070td) {
        f40088mg = interfaceC9070td;
        C8187vf.m37106vf();
    }

    /* JADX INFO: renamed from: a */
    private static void m42216a(boolean z) {
        f40082jr = z;
    }

    /* JADX INFO: renamed from: xj */
    public static boolean m42299xj() {
        return f40082jr;
    }

    /* JADX INFO: renamed from: fj */
    public static synchronized int m42227fj() {
        return f40093oi;
    }

    /* JADX INFO: renamed from: po */
    public static InterfaceC9022y m42250po() {
        if (f40070dt == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40070dt == null) {
                        f40070dt = new C7607t();
                    }
                } finally {
                }
            }
        }
        return f40070dt;
    }

    /* JADX INFO: renamed from: vf */
    private static void m42280vf(InterfaceC9022y interfaceC9022y) {
        if (interfaceC9022y != null) {
            f40070dt = interfaceC9022y;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42282vf(InterfaceC9061n interfaceC9061n) {
        if (interfaceC9061n != null) {
            f40079i = interfaceC9061n;
        }
    }

    /* JADX INFO: renamed from: ab */
    public static InterfaceC9061n m42217ab() {
        return f40079i;
    }

    /* JADX INFO: renamed from: mp */
    public static InterfaceC9015mj m42245mp() {
        if (f40071e == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40071e == null) {
                        f40071e = new C7594a();
                    }
                } finally {
                }
            }
        }
        return f40071e;
    }

    /* JADX INFO: renamed from: vf */
    private static void m42278vf(InterfaceC9015mj interfaceC9015mj) {
        if (interfaceC9015mj != null) {
            f40071e = interfaceC9015mj;
        }
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC9019tn m42226f() {
        if (f40108ww == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40108ww == null) {
                        f40108ww = new C7597fo();
                    }
                } finally {
                }
            }
        }
        return f40108ww;
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC9016ot m42241m() {
        if (f40074fj == null) {
            synchronized (C9018t.class) {
                try {
                    if (f40074fj == null) {
                        f40074fj = new InterfaceC9016ot.vf();
                    }
                } finally {
                }
            }
        }
        return f40074fj;
    }

    /* JADX INFO: renamed from: k */
    public static synchronized Context m42238k() {
        return f40106vf;
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m42271vf(Context context) {
        if (context != null) {
            if (f40106vf == null) {
                f40106vf = context.getApplicationContext();
                C10300vf.m50370vf().m50377vf(f40106vf);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m42262vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return 0;
        }
        String taskKey = downloadInfo.getTaskKey();
        if (TextUtils.isEmpty(taskKey)) {
            taskKey = downloadInfo.getUrl();
        }
        return m42263vf(taskKey, downloadInfo.getSavePath());
    }

    /* JADX INFO: renamed from: vf */
    public static int m42263vf(String str, String str2) {
        InterfaceC9023z interfaceC9023zM42242mg = m42242mg();
        if (interfaceC9023zM42242mg == null) {
            return 0;
        }
        return interfaceC9023zM42242mg.mo32727vf(str, str2);
    }

    /* JADX INFO: renamed from: bp */
    public static synchronized boolean m42218bp() {
        return f40101sh;
    }

    @NonNull
    /* JADX INFO: renamed from: oi */
    public static InterfaceC10872t m42247oi() {
        if (f40105u == null) {
            f40105u = new InterfaceC10872t() { // from class: com.byazt.mx.t.3
                @Override // com.byazt.p782y.InterfaceC10872t
                /* JADX INFO: renamed from: a */
                public void mo42305a(int i, String str, JSONObject jSONObject) {
                }

                @Override // com.byazt.p782y.InterfaceC10872t
                /* JADX INFO: renamed from: vf */
                public void mo42306vf(int i, String str, JSONObject jSONObject) {
                }
            };
        }
        return f40105u;
    }

    /* JADX INFO: renamed from: sh */
    public static InterfaceC9011jq m42255sh() {
        return f40092o;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42288vf(InterfaceC10872t interfaceC10872t) {
        f40105u = interfaceC10872t;
    }

    /* JADX INFO: renamed from: yq */
    public static boolean m42302yq() {
        return f40064au;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42279vf(vf vfVar) {
        C8763vf.m40742vf("wjd", "setIndependentServiceCreator::creator=" + vfVar);
        f40076g = vfVar;
    }

    /* JADX INFO: renamed from: em */
    public static boolean m42225em() {
        StringBuilder sb = new StringBuilder("supportMultiProc::=");
        sb.append(f40076g != null);
        C8763vf.m40742vf("wjd", sb.toString());
        return f40076g != null;
    }

    /* JADX INFO: renamed from: if */
    public static vf m42234if() {
        return f40076g;
    }
}
