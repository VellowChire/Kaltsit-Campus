package com.byazt.p340e;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.C8881dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9011jq;
import com.byazt.p532mx.InterfaceC9013l;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.e.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 181})
public class C7601jq implements Handler.Callback, C10300vf.vf {

    /* JADX INFO: renamed from: g */
    public static a f32365g;

    /* JADX INFO: renamed from: vf */
    public static volatile C7601jq f32366vf;

    /* JADX INFO: renamed from: i */
    public final boolean f32369i;

    /* JADX INFO: renamed from: w */
    public long f32372w;

    /* JADX INFO: renamed from: y */
    public ConnectivityManager f32373y;

    /* JADX INFO: renamed from: t */
    public final Handler f32371t = new Handler(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: dt */
    public final SparseArray<vf> f32368dt = new SparseArray<>();

    /* JADX INFO: renamed from: mj */
    public int f32370mj = 0;

    /* JADX INFO: renamed from: a */
    public final Context f32367a = C9018t.m42238k();

    /* JADX INFO: renamed from: com.byazt.e.jq$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo32772vf(DownloadInfo downloadInfo, long j, boolean z, int i);
    }

    private C7601jq() {
        m32765w();
        this.f32369i = C7703w.m33508t();
        C10300vf.m50370vf().m50379vf(this);
    }

    /* JADX INFO: renamed from: vf */
    public static C7601jq m32755vf() {
        if (f32366vf == null) {
            synchronized (C7601jq.class) {
                try {
                    if (f32366vf == null) {
                        f32366vf = new C7601jq();
                    }
                } finally {
                }
            }
        }
        return f32366vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m32758vf(a aVar) {
        f32365g = aVar;
    }

    /* JADX INFO: renamed from: w */
    private void m32765w() {
        if (C8187vf.m37100t().m37116vf("use_network_callback", 0) != 1) {
            return;
        }
        C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.e.jq.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (C7601jq.this.f32367a != null) {
                        C7601jq c7601jq = C7601jq.this;
                        c7601jq.f32373y = (ConnectivityManager) c7601jq.f32367a.getApplicationContext().getSystemService("connectivity");
                        C7601jq.this.f32373y.registerNetworkCallback(new NetworkRequest.Builder().build(), new ConnectivityManager.NetworkCallback() { // from class: com.byazt.e.jq.1.1
                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public void onAvailable(Network network) {
                                C8763vf.m40734a("RetryScheduler", "network onAvailable: ");
                                C7601jq.this.m32757vf(1, true);
                            }
                        });
                    }
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m32771vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        m32761vf(downloadInfo, downloadInfo.isOnlyWifi() || downloadInfo.isPauseReserveOnWifi(), m32750mj());
    }

    /* JADX INFO: renamed from: vf */
    private void m32761vf(DownloadInfo downloadInfo, boolean z, int i) {
        BaseException failedException = downloadInfo.getFailedException();
        if (failedException == null) {
            return;
        }
        vf vfVarM32745a = m32745a(downloadInfo.getId());
        if (vfVarM32745a.f32384g <= vfVarM32745a.f32388t) {
            int errorCode = failedException.getErrorCode();
            if (!C7703w.m33568y(failedException) && !C7703w.m33493g(failedException) && (!downloadInfo.statusInPause() || !downloadInfo.isPauseReserveOnWifi())) {
                if (!m32762vf(vfVarM32745a, errorCode)) {
                    return;
                }
                C8763vf.m40739t("RetryScheduler", "allow error code, id = " + vfVarM32745a.f32389vf + ", error code = " + errorCode);
            }
            vfVarM32745a.f32383fo = z;
            synchronized (this.f32368dt) {
                try {
                    if (!vfVarM32745a.f32386l) {
                        vfVarM32745a.f32386l = true;
                        this.f32370mj++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int iM32778dt = vfVarM32745a.m32778dt();
            C8763vf.m40739t("RetryScheduler", "tryStartScheduleRetry: id = " + vfVarM32745a.f32389vf + ", delayTimeMills = " + iM32778dt + ", mWaitingRetryTasks = " + this.f32370mj);
            if (!vfVarM32745a.f32390w) {
                if (z) {
                    return;
                }
                this.f32371t.removeMessages(downloadInfo.getId());
                this.f32371t.sendEmptyMessageDelayed(downloadInfo.getId(), iM32778dt);
                return;
            }
            if (i == 0) {
                vfVarM32745a.m32779t();
            }
            a aVar = f32365g;
            if (aVar != null) {
                aVar.mo32772vf(downloadInfo, iM32778dt, z, i);
            }
            if (this.f32369i) {
                vfVarM32745a.m32781vf(System.currentTimeMillis());
                vfVarM32745a.m32777a();
                vfVarM32745a.m32780vf();
                return;
            }
            return;
        }
        C8763vf.m40736dt("RetryScheduler", "tryStartScheduleRetry, id = " + vfVarM32745a.f32389vf + ", mRetryCount = " + vfVarM32745a.f32384g + ", maxCount = " + vfVarM32745a.f32388t);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m32746a(message.arg1, message.arg2 == 1);
        } else {
            C8763vf.m40739t("RetryScheduler", "handleMessage, doSchedulerRetry, id = " + message.what);
            m32770vf(message.what);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32757vf(int i, boolean z) {
        if (this.f32370mj <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            if (!z) {
                try {
                    if (jCurrentTimeMillis - this.f32372w < 10000) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f32372w = jCurrentTimeMillis;
            C8763vf.m40739t("RetryScheduler", "scheduleAllTaskRetry, level = [" + i + "], force = [" + z + "]");
            if (z) {
                this.f32371t.removeMessages(0);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            messageObtain.arg1 = i;
            messageObtain.arg2 = z ? 1 : 0;
            this.f32371t.sendMessageDelayed(messageObtain, 2000L);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32746a(final int i, final boolean z) {
        C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.e.jq.2
            @Override // java.lang.Runnable
            public void run() {
                int iM32750mj;
                try {
                    if (C7601jq.this.f32370mj > 0 && (iM32750mj = C7601jq.this.m32750mj()) != 0) {
                        C8763vf.m40739t("RetryScheduler", "doScheduleAllTaskRetry: mWaitingRetryTasksCount = " + C7601jq.this.f32370mj);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayList = new ArrayList();
                        synchronized (C7601jq.this.f32368dt) {
                            for (int i2 = 0; i2 < C7601jq.this.f32368dt.size(); i2++) {
                                try {
                                    vf vfVar = (vf) C7601jq.this.f32368dt.valueAt(i2);
                                    if (vfVar != null && vfVar.m32782vf(jCurrentTimeMillis, i, iM32750mj, z)) {
                                        if (z) {
                                            vfVar.m32779t();
                                        }
                                        arrayList.add(vfVar);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (arrayList.size() > 0) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                C7601jq.this.m32756vf(((vf) it.next()).f32389vf, iM32750mj, false);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m32770vf(final int i) {
        C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.e.jq.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C7601jq c7601jq = C7601jq.this;
                    c7601jq.m32756vf(i, c7601jq.m32750mj(), true);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32756vf(int i, int i2, boolean z) {
        InterfaceC9011jq reserveWifiStatusListener;
        boolean zM32763vf;
        Context context = this.f32367a;
        if (context == null) {
            return;
        }
        synchronized (this.f32368dt) {
            try {
                vf vfVar = this.f32368dt.get(i);
                if (vfVar == null) {
                    return;
                }
                boolean z2 = true;
                if (vfVar.f32386l) {
                    vfVar.f32386l = false;
                    int i3 = this.f32370mj - 1;
                    this.f32370mj = i3;
                    if (i3 < 0) {
                        this.f32370mj = 0;
                    }
                }
                C8763vf.m40739t("RetryScheduler", "doSchedulerRetryInSubThread: downloadId = " + i + ", retryCount = " + vfVar.f32384g + ", mWaitingRetryTasksCount = " + this.f32370mj);
                DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
                if (downloadInfo == null) {
                    m32752t(i);
                    return;
                }
                C8763vf.m40737i("RetryScheduler", "doSchedulerRetryInSubThread，id:".concat(String.valueOf(i)));
                int realStatus = downloadInfo.getRealStatus();
                if (realStatus == -3 || realStatus == -4) {
                    m32752t(i);
                    return;
                }
                if (realStatus == -5 || (realStatus == -2 && downloadInfo.isPauseReserveOnWifi())) {
                    if (realStatus == -2 && (reserveWifiStatusListener = Downloader.getInstance(C9018t.m42238k()).getReserveWifiStatusListener()) != null) {
                        reserveWifiStatusListener.mo30717vf(downloadInfo, 4, 3);
                    }
                    InterfaceC9013l interfaceC9013lM42224e = C9018t.m42224e();
                    if (interfaceC9013lM42224e != null) {
                        interfaceC9013lM42224e.mo42195vf(Collections.singletonList(downloadInfo), 3);
                    }
                    m32752t(i);
                    return;
                }
                if (realStatus != -1) {
                    return;
                }
                if (i2 != 0) {
                    zM32763vf = true;
                } else if (!vfVar.f32390w) {
                    return;
                } else {
                    zM32763vf = false;
                }
                BaseException failedException = downloadInfo.getFailedException();
                if (zM32763vf && C7703w.m33568y(failedException)) {
                    zM32763vf = m32763vf(downloadInfo, failedException);
                }
                vfVar.m32777a();
                if (zM32763vf) {
                    C8763vf.m40739t("RetryScheduler", "doSchedulerRetry: restart task, ****** id = " + vfVar.f32389vf);
                    vfVar.m32781vf(System.currentTimeMillis());
                    if (z) {
                        vfVar.m32780vf();
                    }
                    downloadInfo.setRetryScheduleCount(vfVar.f32384g);
                    if (downloadInfo.getStatus() == -1) {
                        Downloader.getInstance(context).restart(downloadInfo.getId());
                        return;
                    }
                    return;
                }
                if (z) {
                    vfVar.m32780vf();
                }
                if (!downloadInfo.isOnlyWifi() && !downloadInfo.isPauseReserveOnWifi()) {
                    z2 = false;
                }
                m32761vf(downloadInfo, z2, i2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m32762vf(vf vfVar, int i) {
        int[] iArr = vfVar.f32387mj;
        if (iArr != null && iArr.length != 0) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private vf m32745a(int i) {
        vf vfVarM32748dt = this.f32368dt.get(i);
        if (vfVarM32748dt == null) {
            synchronized (this.f32368dt) {
                try {
                    vfVarM32748dt = this.f32368dt.get(i);
                    if (vfVarM32748dt == null) {
                        vfVarM32748dt = m32748dt(i);
                    }
                    this.f32368dt.put(i, vfVarM32748dt);
                } finally {
                }
            }
        }
        return vfVarM32748dt;
    }

    /* JADX INFO: renamed from: t */
    private void m32752t(int i) {
        synchronized (this.f32368dt) {
            this.f32368dt.remove(i);
        }
    }

    /* JADX INFO: renamed from: dt */
    private vf m32748dt(int i) {
        int[] iArrM32764vf;
        int i2;
        int i3;
        boolean z;
        C8187vf c8187vfM37102vf = C8187vf.m37102vf(i);
        boolean z2 = false;
        int iM37116vf = c8187vfM37102vf.m37116vf("retry_schedule", 0);
        JSONObject jSONObjectM37112dt = c8187vfM37102vf.m37112dt("retry_schedule_config");
        int i4 = 60;
        if (jSONObjectM37112dt != null) {
            int iOptInt = jSONObjectM37112dt.optInt("max_count", 60);
            int iOptInt2 = jSONObjectM37112dt.optInt("interval_sec", 60);
            int iOptInt3 = jSONObjectM37112dt.optInt("interval_sec_acceleration", 60);
            if (f32365g != null && jSONObjectM37112dt.optInt("use_job_scheduler", 0) == 1) {
                z2 = true;
            }
            iArrM32764vf = m32764vf(jSONObjectM37112dt.optString("allow_error_code"));
            i2 = iOptInt3;
            z = z2;
            i3 = iOptInt;
            i4 = iOptInt2;
        } else {
            iArrM32764vf = null;
            i2 = 60;
            i3 = 60;
            z = false;
        }
        return new vf(i, iM37116vf, i3, i4 * 1000, i2 * 1000, z, iArrM32764vf);
    }

    /* JADX INFO: renamed from: vf */
    private int[] m32764vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length <= 0) {
                return null;
            }
            int[] iArr = new int[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                iArr[i] = Integer.parseInt(strArrSplit[i]);
            }
            return iArr;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.p712v.C10300vf.vf
    /* JADX INFO: renamed from: a */
    public void mo32766a() {
        m32757vf(4, false);
    }

    @Override // com.byazt.p712v.C10300vf.vf
    /* JADX INFO: renamed from: t */
    public void mo32769t() {
        m32757vf(3, false);
    }

    /* JADX INFO: renamed from: dt */
    public void m32767dt() {
        m32757vf(2, true);
    }

    /* JADX INFO: renamed from: i */
    public void m32768i() {
        m32757vf(5, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public int m32750mj() {
        try {
            if (this.f32373y == null) {
                this.f32373y = (ConnectivityManager) this.f32367a.getApplicationContext().getSystemService("connectivity");
            }
            NetworkInfo activeNetworkInfo = this.f32373y.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                return activeNetworkInfo.getType() == 1 ? 2 : 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m32763vf(DownloadInfo downloadInfo, BaseException baseException) {
        long jM33480dt;
        long totalBytes;
        try {
            jM33480dt = C7703w.m33480dt(downloadInfo.getTempPath());
        } catch (BaseException e) {
            C8826qa.m41139vf(e);
            jM33480dt = 0;
        }
        if (baseException instanceof C8881dt) {
            totalBytes = ((C8881dt) baseException).m41296a();
        } else {
            totalBytes = downloadInfo.getTotalBytes() - downloadInfo.getCurBytes();
        }
        if (jM33480dt < totalBytes) {
            C8187vf c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId());
            if (c8187vfM37102vf.m37116vf("space_fill_part_download", 0) == 1) {
                if (jM33480dt > 0) {
                    int iM37116vf = c8187vfM37102vf.m37116vf("space_fill_min_keep_mb", 100);
                    if (iM37116vf > 0) {
                        long j = jM33480dt - (((long) iM37116vf) * 1048576);
                        C8763vf.m40739t("RetryScheduler", "retry schedule: available = " + C7703w.m33517vf(jM33480dt) + "MB, minKeep = " + iM37116vf + "MB, canDownload = " + C7703w.m33517vf(j) + "MB");
                        if (j <= 0) {
                            C8763vf.m40736dt("RetryScheduler", "doSchedulerRetryInSubThread: canDownload <= 0 , canRetry = false !!!!");
                            return false;
                        }
                    }
                } else if (c8187vfM37102vf.m37116vf("download_when_space_negative", 0) != 1) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.byazt.e.jq$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 1077})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final int f32381a;

        /* JADX INFO: renamed from: dt */
        public final int f32382dt;

        /* JADX INFO: renamed from: fo */
        public boolean f32383fo;

        /* JADX INFO: renamed from: g */
        public int f32384g;

        /* JADX INFO: renamed from: i */
        public final int f32385i;

        /* JADX INFO: renamed from: l */
        public boolean f32386l;

        /* JADX INFO: renamed from: mj */
        public final int[] f32387mj;

        /* JADX INFO: renamed from: t */
        public final int f32388t;

        /* JADX INFO: renamed from: vf */
        public final int f32389vf;

        /* JADX INFO: renamed from: w */
        public final boolean f32390w;

        /* JADX INFO: renamed from: y */
        public int f32391y;

        /* JADX INFO: renamed from: z */
        public long f32392z;

        public vf(int i, int i2, int i3, int i4, int i5, boolean z, int[] iArr) {
            i4 = i4 < 3000 ? 3000 : i4;
            i5 = i5 < 5000 ? 5000 : i5;
            this.f32389vf = i;
            this.f32381a = i2;
            this.f32388t = i3;
            this.f32382dt = i4;
            this.f32385i = i5;
            this.f32390w = z;
            this.f32387mj = iArr;
            this.f32391y = i4;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m32782vf(long j, int i, int i2, boolean z) {
            if (!this.f32386l) {
                C8763vf.m40739t("RetryScheduler", "canRetry: mIsWaitingRetry is false, return false!!!");
                return false;
            }
            if (this.f32381a < i || this.f32384g >= this.f32388t) {
                return false;
            }
            if (!this.f32383fo || i2 == 2) {
                return z || j - this.f32392z >= ((long) this.f32382dt);
            }
            return false;
        }

        /* JADX INFO: renamed from: vf */
        public synchronized void m32780vf() {
            this.f32391y += this.f32385i;
        }

        /* JADX INFO: renamed from: vf */
        public synchronized void m32781vf(long j) {
            this.f32392z = j;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m32777a() {
            this.f32384g++;
        }

        /* JADX INFO: renamed from: t */
        public void m32779t() {
            this.f32391y = this.f32382dt;
        }

        /* JADX INFO: renamed from: dt */
        public int m32778dt() {
            return this.f32391y;
        }
    }
}
