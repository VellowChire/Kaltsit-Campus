package com.byazt.p384gb;

import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.PointerIconCompat;
import com.byazt.p340e.AbstractC7608vf;
import com.byazt.p340e.C7595cz;
import com.byazt.p340e.C7600i;
import com.byazt.p340e.C7601jq;
import com.byazt.p356et.C7695a;
import com.byazt.p356et.C7696dt;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.C8198a;
import com.byazt.p428i.C8209z;
import com.byazt.p428i.EnumC8203l;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p428i.InterfaceC8204mj;
import com.byazt.p495l.C8763vf;
import com.byazt.p501lh.C8794dt;
import com.byazt.p501lh.C8795t;
import com.byazt.p501lh.C8796vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.C8880a;
import com.byazt.p513m.C8881dt;
import com.byazt.p513m.C8882g;
import com.byazt.p513m.C8883i;
import com.byazt.p513m.C8885t;
import com.byazt.p513m.C8886vf;
import com.byazt.p513m.C8887w;
import com.byazt.p513m.EnumC8888y;
import com.byazt.p532mx.C9010i;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.C9021w;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p532mx.InterfaceC9015mj;
import com.byazt.p532mx.InterfaceC9019tn;
import com.byazt.p532mx.InterfaceC9022y;
import com.byazt.p535n.AbstractC9043a;
import com.byazt.p535n.IDownloadInterceptor;
import com.byazt.p535n.InterfaceC9046cz;
import com.byazt.p535n.InterfaceC9048e;
import com.byazt.p535n.InterfaceC9055jq;
import com.byazt.p535n.InterfaceC9063p;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.C9877dt;
import com.byazt.p645s.C9878i;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p734w.C10386g;
import com.byazt.p734w.C10387h;
import com.byazt.p734w.C10398z;
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.C11042i;
import com.byazt.p803z.EnumC11040a;
import com.byazt.p803z.EnumC11047y;
import com.kuaishou.weapon.p887p0.C12995g;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLHandshakeException;
import mtopsdk.common.util.HttpHeaderConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gb.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 988, 15})
public class RunnableC7957t implements InterfaceC7959w, Runnable {

    /* JADX INFO: renamed from: vf */
    public static final String f34275vf = "t";

    /* JADX INFO: renamed from: a */
    public Future f34276a;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9015mj f34278c;

    /* JADX INFO: renamed from: cp */
    public final C9021w f34279cp;

    /* JADX INFO: renamed from: cz */
    public InterfaceC9022y f34280cz;

    /* JADX INFO: renamed from: e */
    public InterfaceC8201g f34282e;

    /* JADX INFO: renamed from: fj */
    public final C8187vf f34283fj;

    /* JADX INFO: renamed from: fo */
    public boolean f34284fo;

    /* JADX INFO: renamed from: g */
    public boolean f34285g;

    /* JADX INFO: renamed from: i */
    public AtomicInteger f34288i;

    /* JADX INFO: renamed from: jq */
    public final InterfaceC9022y f34289jq;

    /* JADX INFO: renamed from: ju */
    public final AtomicBoolean f34290ju;

    /* JADX INFO: renamed from: l */
    public boolean f34291l;

    /* JADX INFO: renamed from: lg */
    public final InterfaceC9007fo f34292lg;

    /* JADX INFO: renamed from: mj */
    public volatile C9010i f34294mj;

    /* JADX INFO: renamed from: n */
    public String f34295n;

    /* JADX INFO: renamed from: ot */
    public InterfaceC9019tn f34296ot;

    /* JADX INFO: renamed from: p */
    public volatile BaseException f34297p;

    /* JADX INFO: renamed from: pw */
    public InterfaceC8204mj f34299pw;

    /* JADX INFO: renamed from: qa */
    public DownloadInfo f34300qa;

    /* JADX INFO: renamed from: s */
    public long f34302s;

    /* JADX INFO: renamed from: t */
    public final DownloadTask f34303t;

    /* JADX INFO: renamed from: td */
    public InterfaceC9055jq f34304td;

    /* JADX INFO: renamed from: tn */
    public InterfaceC9015mj f34305tn;

    /* JADX INFO: renamed from: ww */
    public InterfaceC9063p f34307ww;

    /* JADX INFO: renamed from: xj */
    public long f34308xj;

    /* JADX INFO: renamed from: y */
    public boolean f34309y;

    /* JADX INFO: renamed from: z */
    public boolean f34311z;

    /* JADX INFO: renamed from: dt */
    public volatile boolean f34281dt = false;

    /* JADX INFO: renamed from: w */
    public final ArrayList<RunnableC7953a> f34306w = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public volatile EnumC11047y f34287h = EnumC11047y.RUN_STATUS_NONE;

    /* JADX INFO: renamed from: yz */
    public volatile int f34310yz = 5;

    /* JADX INFO: renamed from: mg */
    public boolean f34293mg = false;

    /* JADX INFO: renamed from: gn */
    public boolean f34286gn = false;

    /* JADX INFO: renamed from: r */
    public boolean f34301r = false;

    /* JADX INFO: renamed from: po */
    public int f34298po = 0;

    /* JADX INFO: renamed from: ab */
    public volatile C10398z f34277ab = null;

    /* JADX INFO: renamed from: ab */
    private boolean m35433ab() {
        return false;
    }

    public RunnableC7957t(DownloadTask downloadTask, Handler handler) {
        this.f34303t = downloadTask;
        if (downloadTask != null) {
            this.f34300qa = downloadTask.getDownloadInfo();
            this.f34280cz = downloadTask.getChunkStrategy();
            this.f34305tn = downloadTask.getChunkAdjustCalculator();
            this.f34307ww = downloadTask.getForbiddenHandler();
            this.f34304td = downloadTask.getDiskSpaceHandler();
            this.f34296ot = m35460vf(downloadTask);
            this.f34283fj = C8187vf.m37102vf(this.f34300qa.getId());
        } else {
            this.f34283fj = C8187vf.m37100t();
        }
        m35477y();
        this.f34292lg = C9018t.m42251pw();
        this.f34289jq = C9018t.m42250po();
        this.f34278c = C9018t.m42245mp();
        this.f34279cp = new C9021w(downloadTask, handler);
        this.f34290ju = new AtomicBoolean(true);
    }

    /* JADX INFO: renamed from: y */
    private void m35477y() {
        DownloadInfo downloadInfo = this.f34300qa;
        if (downloadInfo == null) {
            return;
        }
        int retryCount = downloadInfo.getRetryCount() - this.f34300qa.getCurRetryTime();
        if (retryCount < 0) {
            retryCount = 0;
        }
        AtomicInteger atomicInteger = this.f34288i;
        if (atomicInteger == null) {
            this.f34288i = new AtomicInteger(retryCount);
        } else {
            atomicInteger.set(retryCount);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35491vf() {
        EnumC11047y enumC11047y = EnumC11047y.RUN_STATUS_PAUSE;
        this.f34287h = enumC11047y;
        if (this.f34277ab != null) {
            this.f34277ab.m50794a();
        }
        if (this.f34294mj != null) {
            this.f34294mj.m42187a();
        }
        if (this.f34277ab == null && this.f34294mj == null) {
            m35458tn();
            this.f34287h = enumC11047y;
            m35454qa();
        }
        try {
            for (RunnableC7953a runnableC7953a : (ArrayList) this.f34306w.clone()) {
                if (runnableC7953a != null) {
                    runnableC7953a.m35407vf();
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35480a() {
        EnumC11047y enumC11047y = EnumC11047y.RUN_STATUS_CANCELED;
        this.f34287h = enumC11047y;
        if (this.f34277ab != null) {
            this.f34277ab.m50795vf();
        }
        if (this.f34294mj != null) {
            this.f34294mj.m42190t();
        }
        if (this.f34277ab == null && this.f34294mj == null) {
            m35458tn();
            this.f34287h = enumC11047y;
            m35454qa();
        }
        m35439fj();
    }

    /* JADX INFO: renamed from: t */
    public DownloadTask m35486t() {
        return this.f34303t;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m35459vf(long j, List<C9876a> list) {
        int iMo32674vf;
        int iMo32909vf;
        if (m35448mg()) {
            if (!this.f34285g) {
                InterfaceC9022y interfaceC9022y = this.f34280cz;
                if (interfaceC9022y != null) {
                    iMo32909vf = interfaceC9022y.mo32909vf(j);
                } else {
                    iMo32909vf = this.f34289jq.mo32909vf(j);
                }
                EnumC8203l enumC8203lM37257a = C8209z.m37256vf().m37257a();
                C8763vf.m40734a(f34275vf, String.format("NetworkQuality is : %s", enumC8203lM37257a.name()));
                this.f34300qa.setNetworkQuality(enumC8203lM37257a.name());
                InterfaceC9015mj interfaceC9015mj = this.f34305tn;
                if (interfaceC9015mj != null) {
                    iMo32674vf = interfaceC9015mj.mo32674vf(iMo32909vf, enumC8203lM37257a);
                } else {
                    iMo32674vf = this.f34278c.mo32674vf(iMo32909vf, enumC8203lM37257a);
                }
            } else if (list != null) {
                iMo32674vf = list.size();
            } else {
                iMo32674vf = this.f34300qa.getChunkCount();
            }
            if (iMo32674vf <= 0) {
            }
        } else {
            iMo32674vf = 1;
        }
        if (C8763vf.m40744vf()) {
            C8763vf.m40734a(f34275vf, String.format("chunk count : %s for %s contentLen:%s", String.valueOf(iMo32674vf), this.f34300qa.getName(), String.valueOf(j)));
        }
        return iMo32674vf;
    }

    /* JADX INFO: renamed from: g */
    private boolean m35441g() {
        int status = this.f34300qa.getStatus();
        if (status == 1 || this.f34300qa.canSkipStatusHandler()) {
            return true;
        }
        if (status == -2 || status == -4) {
            return false;
        }
        mo35481a(new BaseException(1000, "The download Task can't start, because its status is not prepare:" + status));
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00f7: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:87:0x0104, block:B:81:0x00f7 */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* JADX INFO: renamed from: fo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m35440fo() throws C8886vf {
        boolean z;
        boolean z2;
        DownloadTask downloadTask;
        boolean z3 = false;
        try {
            try {
                int id = this.f34300qa.getId();
                if (this.f34292lg != null) {
                    if (C7702vf.m33461vf(2048)) {
                        this.f34292lg.mo32698i();
                    }
                    DownloadInfo downloadInfoMo32683a = this.f34292lg.mo32683a(id);
                    z = true;
                    if (downloadInfoMo32683a == null || downloadInfoMo32683a.isNewTask()) {
                        this.f34300qa.reset();
                    } else {
                        String savePath = this.f34300qa.getSavePath();
                        String md5 = this.f34300qa.getMd5();
                        this.f34300qa.copyFromCacheData(downloadInfoMo32683a, true);
                        boolean z4 = C7702vf.m33461vf(4096) && downloadInfoMo32683a != this.f34300qa;
                        try {
                            if (savePath.equals(downloadInfoMo32683a.getSavePath()) && C7703w.m33555vf(downloadInfoMo32683a, false, md5)) {
                                try {
                                    throw new C8886vf(downloadInfoMo32683a.getName());
                                } catch (C8886vf e) {
                                    e = e;
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = z4;
                                    downloadTask = this.f34303t;
                                    if (downloadTask != null) {
                                        C10873vf.m53040vf(downloadTask.getMonitorDepend(), this.f34300qa, new BaseException(1003, C7703w.m33469a(th, "checkTaskCache")), this.f34300qa.getStatus());
                                    }
                                    if (z3) {
                                    }
                                }
                            } else if (C9018t.m42262vf(downloadInfoMo32683a) != id) {
                                try {
                                    this.f34292lg.mo32721w(id);
                                } catch (SQLiteException e2) {
                                    C8826qa.m41139vf(e2);
                                }
                            } else {
                                z = z4;
                            }
                        } catch (C8886vf e3) {
                            e = e3;
                        } catch (Throwable th2) {
                            th = th2;
                            z = false;
                        }
                        throw e;
                    }
                } else {
                    z = false;
                }
                try {
                    m35477y();
                    if (z) {
                        try {
                            this.f34292lg.mo32719vf(this.f34300qa);
                        } catch (SQLiteException e4) {
                            C8826qa.m41139vf(e4);
                        }
                    }
                } catch (C8886vf e5) {
                    throw e5;
                } catch (Throwable th3) {
                    th = th3;
                    boolean z5 = z;
                    z = false;
                    z3 = z5;
                    downloadTask = this.f34303t;
                    if (downloadTask != null && this.f34300qa != null) {
                        C10873vf.m53040vf(downloadTask.getMonitorDepend(), this.f34300qa, new BaseException(1003, C7703w.m33469a(th, "checkTaskCache")), this.f34300qa.getStatus());
                    }
                    if (z3) {
                        return;
                    }
                    if (z) {
                        try {
                            if (!this.f34283fj.m37119vf("fix_file_exist_update_download_info")) {
                                return;
                            }
                        } catch (SQLiteException e6) {
                            C8826qa.m41139vf(e6);
                            return;
                        }
                    }
                    this.f34292lg.mo32719vf(this.f34300qa);
                }
            } catch (Throwable th4) {
                if (0 != 0) {
                    if (z2) {
                        try {
                            if (this.f34283fj.m37119vf("fix_file_exist_update_download_info")) {
                                this.f34292lg.mo32719vf(this.f34300qa);
                            }
                        } catch (SQLiteException e7) {
                            C8826qa.m41139vf(e7);
                        }
                    } else {
                        this.f34292lg.mo32719vf(this.f34300qa);
                    }
                }
                throw th4;
            }
        } catch (C8886vf e8) {
            throw e8;
        } catch (Throwable th5) {
            th = th5;
            z = false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C9018t.m42286vf(this.f34303t, 3);
        try {
            C8198a.m37235vf().m37236a();
            m35479z();
            C8198a.m37235vf().m37238t();
            C9018t.m42212a(this.f34303t, 3);
        } catch (Throwable th) {
            C8198a.m37235vf().m37238t();
            throw th;
        }
    }

    /* JADX INFO: renamed from: z */
    private void m35479z() {
        Process.setThreadPriority(10);
        try {
            DownloadInfo downloadInfo = this.f34300qa;
            if (downloadInfo != null && this.f34308xj > 0) {
                downloadInfo.increaseDownloadPrepareTime(System.currentTimeMillis() - this.f34308xj);
            }
        } catch (Throwable unused) {
        }
        try {
            IDownloadInterceptor interceptor = this.f34303t.getInterceptor();
            if (interceptor != null) {
                if (interceptor.intercepte()) {
                    this.f34279cp.m42328i();
                    return;
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (!m35441g()) {
            InterfaceC9048e monitorDepend = this.f34303t.getMonitorDepend();
            DownloadInfo downloadInfo2 = this.f34300qa;
            BaseException baseException = new BaseException(1003, "task status is invalid");
            DownloadInfo downloadInfo3 = this.f34300qa;
            C10873vf.m53040vf(monitorDepend, downloadInfo2, baseException, downloadInfo3 != null ? downloadInfo3.getStatus() : 0);
            return;
        }
        while (true) {
            m35446l();
            if (!this.f34293mg) {
                return;
            }
            if (this.f34310yz > 0) {
                this.f34310yz--;
            } else {
                if (this.f34300qa.getCurBytes() != this.f34300qa.getTotalBytes()) {
                    C8763vf.m40734a(f34275vf, this.f34300qa.getErrorBytesLog());
                    this.f34279cp.m42333vf(new C8887w(1027, "current bytes is not equals to total bytes, bytes invalid retry status is : " + this.f34300qa.getByteInvalidRetryStatus()));
                    return;
                }
                if (this.f34300qa.getCurBytes() <= 0) {
                    C8763vf.m40734a(f34275vf, this.f34300qa.getErrorBytesLog());
                    this.f34279cp.m42333vf(new C8887w(1026, "curBytes is 0, bytes invalid retry status is : " + this.f34300qa.getByteInvalidRetryStatus()));
                    return;
                }
                if (this.f34300qa.getTotalBytes() <= 0) {
                    C8763vf.m40734a(f34275vf, this.f34300qa.getErrorBytesLog());
                    this.f34279cp.m42333vf(new C8887w(1044, "TotalBytes is 0, bytes invalid retry status is : " + this.f34300qa.getByteInvalidRetryStatus()));
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m35446l() {
        boolean z;
        List<C9876a> listMo32705t;
        try {
            this.f34287h = EnumC11047y.RUN_STATUS_NONE;
            this.f34300qa.updateStartDownloadTime();
            this.f34300qa.resetRealStartDownloadTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f34300qa.setFirstSpeedTime(-1L);
            try {
                m35440fo();
                z = false;
            } catch (C8886vf e) {
                C8763vf.m40734a(f34275vf, "file exist " + e.m41301vf());
                this.f34295n = e.m41301vf();
                z = true;
            }
            if (!this.f34293mg) {
                this.f34279cp.m42326a();
            }
            this.f34293mg = false;
            if (m35435cp()) {
                m35454qa();
                return;
            }
            if (!TextUtils.isEmpty(this.f34295n) && z) {
                if (this.f34300qa.isExpiredRedownload()) {
                    this.f34301r = C7703w.m33485dt(this.f34300qa);
                }
                if (!this.f34301r) {
                    m35445ju();
                    m35454qa();
                    return;
                }
            }
            while (!m35435cp()) {
                try {
                    try {
                        m35455r();
                        m35478yz();
                        m35449n();
                        listMo32705t = this.f34292lg.mo32705t(this.f34300qa.getId());
                        m35456s();
                    } catch (BaseException e2) {
                        C8763vf.m40736dt(f34275vf, "downloadInner: baseException = " + e2);
                        if (this.f34287h != EnumC11047y.RUN_STATUS_PAUSE) {
                            if (e2.getErrorCode() != 1025 && e2.getErrorCode() != 1009) {
                                if (mo35498vf(e2)) {
                                    if (C7703w.m33553vf(e2)) {
                                        m35476xj();
                                    }
                                    if (mo35488vf(e2, 0L) == EnumC8888y.RETURN) {
                                        m35458tn();
                                        m35454qa();
                                        return;
                                    }
                                    m35458tn();
                                } else {
                                    mo35481a(e2);
                                }
                            }
                            this.f34287h = EnumC11047y.RUN_STATUS_END_RIGHT_NOW;
                            m35458tn();
                            m35454qa();
                            return;
                        }
                    } catch (C8882g e3) {
                        try {
                            C8763vf.m40736dt(f34275vf, "downloadInner: retry throwable for " + e3.m41298vf());
                            if (this.f34287h != EnumC11047y.RUN_STATUS_PAUSE) {
                                AtomicInteger atomicInteger = this.f34288i;
                                if (atomicInteger != null && atomicInteger.get() > 0) {
                                    this.f34300qa.updateCurRetryTime(this.f34288i.decrementAndGet());
                                    this.f34300qa.setStatus(5);
                                } else if (this.f34288i == null) {
                                    mo35481a(new BaseException(1043, "retry for Throwable, but retain retry time is NULL, last error is" + e3.m41298vf()));
                                } else if (this.f34300qa.trySwitchToNextBackupUrl()) {
                                    this.f34300qa.setStatus(5);
                                    this.f34288i.set(this.f34300qa.getRetryCount());
                                    this.f34300qa.updateCurRetryTime(this.f34288i.get());
                                } else {
                                    mo35481a(new BaseException(PointerIconCompat.TYPE_ZOOM_IN, String.format("retry for Throwable, but retry Time %s all used, last error is %s", String.valueOf(this.f34300qa.getRetryCount()), e3.m41298vf())));
                                }
                                m35458tn();
                            }
                        } finally {
                            m35458tn();
                        }
                    }
                } catch (C8886vf unused) {
                    m35445ju();
                } catch (Throwable th) {
                    C8763vf.m40736dt(f34275vf, "downloadInner: throwable =  " + th);
                    if (this.f34287h != EnumC11047y.RUN_STATUS_PAUSE) {
                        mo35481a(new BaseException(1045, th));
                    }
                }
                if (m35443h()) {
                    C8763vf.m40739t(f34275vf, "downloadSegments return");
                    m35458tn();
                    m35454qa();
                    return;
                }
                String connectionUrl = this.f34300qa.getConnectionUrl();
                if (m35435cp()) {
                    m35458tn();
                    m35454qa();
                    return;
                }
                long jM33494i = this.f34285g ? C7703w.m33494i(this.f34300qa) : 0L;
                C9876a c9876aM35461vf = m35461vf(this.f34300qa, jM33494i);
                List<C9879t> listM35463vf = m35463vf(c9876aM35461vf);
                C7703w.m33545vf(listM35463vf, this.f34300qa);
                C7703w.m33472a(listM35463vf, this.f34300qa);
                this.f34300qa.setPreconnectLevel(0);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                try {
                    m35471vf(connectionUrl, listM35463vf, jM33494i);
                    this.f34300qa.increaseAllConnectTime(System.currentTimeMillis() - jCurrentTimeMillis2);
                    if (m35435cp()) {
                        m35458tn();
                        m35454qa();
                        return;
                    }
                    long totalBytes = this.f34300qa.getTotalBytes();
                    mo35492vf(totalBytes);
                    int iM35459vf = m35459vf(totalBytes, listMo32705t);
                    if (m35435cp()) {
                        m35458tn();
                        m35454qa();
                        return;
                    }
                    if (iM35459vf <= 0) {
                        throw new BaseException(1032, "chunkCount is 0");
                    }
                    boolean z2 = iM35459vf == 1;
                    this.f34309y = z2;
                    if (z2) {
                        if (this.f34282e == null) {
                            try {
                                jCurrentTimeMillis2 = System.currentTimeMillis();
                                m35470vf(connectionUrl, listM35463vf);
                                this.f34300qa.increaseAllConnectTime(System.currentTimeMillis() - jCurrentTimeMillis2);
                            } finally {
                            }
                        }
                        if (m35435cp()) {
                            m35458tn();
                            m35454qa();
                            return;
                        } else {
                            this.f34300qa.setFirstSpeedTime(System.currentTimeMillis() - jCurrentTimeMillis);
                            m35447lg();
                            m35468vf(c9876aM35461vf, connectionUrl, this.f34282e);
                        }
                    } else {
                        if (!this.f34300qa.isNeedReuseFirstConnection()) {
                            m35444jq();
                        }
                        if (m35435cp()) {
                            m35458tn();
                            m35454qa();
                            return;
                        } else {
                            m35447lg();
                            this.f34300qa.setFirstSpeedTime(System.currentTimeMillis() - jCurrentTimeMillis);
                            if (this.f34285g) {
                                m35464vf(iM35459vf, listMo32705t);
                            } else {
                                m35465vf(totalBytes, iM35459vf);
                            }
                        }
                    }
                    m35454qa();
                    return;
                } finally {
                }
            }
            m35454qa();
        } catch (Throwable th2) {
            m35454qa();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: ju */
    private void m35445ju() {
        C8763vf.m40734a(f34275vf, "finishWithFileExist");
        if (C8187vf.m37100t().m37111a("fix_end_for_file_exist_error", true)) {
            if (this.f34295n.equals(this.f34300qa.getName())) {
                this.f34287h = EnumC11047y.RUN_STATUS_END_RIGHT_NOW;
                return;
            } else {
                this.f34287h = EnumC11047y.RUN_STATUS_END_FOR_FILE_EXIST;
                return;
            }
        }
        if (this.f34295n.equals(this.f34300qa.getTargetFilePath())) {
            this.f34287h = EnumC11047y.RUN_STATUS_END_RIGHT_NOW;
        } else {
            this.f34287h = EnumC11047y.RUN_STATUS_END_FOR_FILE_EXIST;
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m35443h() throws BaseException, InterruptedException {
        if (this.f34300qa.isExpiredRedownload() || this.f34300qa.getChunkCount() != 1 || this.f34300qa.getThrottleNetSpeed() > 0) {
            return false;
        }
        JSONObject jSONObjectM37112dt = C8187vf.m37102vf(this.f34300qa.getId()).m37112dt("segment_config");
        List<C10386g> listMo32697h = this.f34292lg.mo32697h(this.f34300qa.getId());
        if (this.f34300qa.getCurBytes() > 0) {
            if (listMo32697h == null || listMo32697h.isEmpty()) {
                return false;
            }
            if (jSONObjectM37112dt == null) {
                jSONObjectM37112dt = new JSONObject();
            }
        }
        if (jSONObjectM37112dt == null) {
            return false;
        }
        this.f34277ab = new C10398z(this.f34300qa, C10387h.m50669vf(jSONObjectM37112dt), this);
        if (m35435cp()) {
            C8763vf.m40739t(f34275vf, "downloadSegments: is stopped by user");
            if (this.f34287h == EnumC11047y.RUN_STATUS_CANCELED) {
                this.f34277ab.m50795vf();
            } else {
                this.f34277ab.m50794a();
            }
            return true;
        }
        return this.f34277ab.m50796vf(listMo32697h);
    }

    /* JADX INFO: renamed from: lg */
    private void m35447lg() {
        if (C8187vf.m37102vf(this.f34300qa.getId()).m37116vf("reset_retain_retry_times", 0) != 1 || this.f34298po >= 3) {
            return;
        }
        this.f34288i.set(this.f34300qa.isBackUpUrlUsed() ? this.f34300qa.getBackUpUrlRetryCount() : this.f34300qa.getRetryCount());
        this.f34298po++;
    }

    /* JADX INFO: renamed from: vf */
    private void m35471vf(String str, List<C9879t> list, long j) throws BaseException, C8882g {
        m35432a(str, list, j);
        InterfaceC8204mj interfaceC8204mj = this.f34299pw;
        if (interfaceC8204mj != null) {
            try {
                mo35496vf(str, interfaceC8204mj, j);
            } catch (Throwable unused) {
                this.f34286gn = true;
            }
        }
        if (this.f34299pw == null || this.f34286gn) {
            m35470vf(str, list);
            mo35496vf(str, this.f34282e, j);
        }
    }

    /* JADX INFO: renamed from: qa */
    private void m35454qa() {
        boolean zM35451p;
        boolean z;
        C8763vf.m40734a(f34275vf, "endDownloadRunnable::runStatus=" + this.f34287h);
        boolean z2 = (this.f34287h == EnumC11047y.RUN_STATUS_PAUSE || this.f34287h == EnumC11047y.RUN_STATUS_CANCELED) ? false : true;
        try {
            zM35451p = m35451p();
            z = false;
        } catch (Exception e) {
            if (e instanceof BaseException) {
                this.f34279cp.m42333vf((BaseException) e);
            } else {
                this.f34279cp.m42333vf(new BaseException(1046, e));
            }
            zM35451p = true;
            z = true;
        }
        if (zM35451p || z) {
            this.f34290ju.set(false);
            if (z2) {
                try {
                    AbstractC7608vf abstractC7608vfM42230gn = C9018t.m42230gn();
                    if (abstractC7608vfM42230gn != null) {
                        abstractC7608vfM42230gn.mo32742vf(this);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                    InterfaceC9048e monitorDepend = this.f34303t.getMonitorDepend();
                    DownloadInfo downloadInfo = this.f34300qa;
                    BaseException baseException = new BaseException(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, C7703w.m33469a(th, "removeDownloadRunnable"));
                    DownloadInfo downloadInfo2 = this.f34300qa;
                    C10873vf.m53040vf(monitorDepend, downloadInfo, baseException, downloadInfo2 != null ? downloadInfo2.getStatus() : 0);
                    return;
                }
            }
            return;
        }
        this.f34293mg = true;
        C8763vf.m40734a(f34275vf, "jump to restart");
    }

    /* JADX INFO: renamed from: a */
    private void m35432a(String str, List<C9879t> list, long j) throws BaseException, C8882g {
        C8795t c8795tM40925vf;
        boolean z = true;
        if (this.f34300qa.getChunkCount() == 1 && (c8795tM40925vf = C8796vf.m40923vf().m40925vf(str, list)) != null) {
            this.f34299pw = c8795tM40925vf;
            this.f34300qa.setPreconnectLevel(1);
        }
        if (this.f34299pw == null && !this.f34286gn && this.f34300qa.isHeadConnectionAvailable()) {
            try {
                int iM37110a = this.f34283fj.m37110a("net_lib_strategy");
                if (this.f34283fj.m37116vf("monitor_download_connect", 0) <= 0) {
                    z = false;
                }
                this.f34299pw = C9018t.m42268vf(str, list, iM37110a, z, this.f34300qa);
            } catch (Throwable th) {
                this.f34300qa.setHeadConnectionException(C7703w.m33490fo(th));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35470vf(String str, List<C9879t> list) throws BaseException, C8882g {
        InterfaceC8201g interfaceC8201gM42265vf;
        if (this.f34282e != null) {
            return;
        }
        C8794dt c8794dtM40924a = this.f34300qa.getChunkCount() == 1 ? C8796vf.m40923vf().m40924a(str, list) : null;
        try {
            if (c8794dtM40924a != null) {
                mo35494vf(this.f34282e);
                this.f34300qa.setPreconnectLevel(2);
                this.f34282e = c8794dtM40924a;
            } else {
                try {
                    try {
                        interfaceC8201gM42265vf = C9018t.m42265vf(this.f34300qa.isNeedDefaultHttpServiceBackUp(), this.f34300qa.getMaxBytes(), str, null, list, this.f34283fj.m37110a("net_lib_strategy"), this.f34283fj.m37116vf("monitor_download_connect", 0) > 0, this.f34300qa);
                        this.f34282e = interfaceC8201gM42265vf;
                    } catch (BaseException e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    if (this.f34300qa.isExpiredRedownload() && C7703w.m33503mj(th) && C7703w.m33516t(list)) {
                        C8763vf.m40734a(f34275vf, "dcache=execepiton responseCode=304 lastModified not changed, use local file.. old cacheControl=" + this.f34300qa.getCacheControl());
                        long jM33491g = C7703w.m33491g(this.f34300qa.getCacheControl());
                        if (jM33491g <= 0) {
                            jM33491g = C8187vf.m37102vf(this.f34300qa.getId()).m37116vf("default_304_max_age", 300);
                        }
                        this.f34300qa.setCacheExpiredTime(System.currentTimeMillis() + (jM33491g * 1000));
                        throw new C8886vf(this.f34295n);
                    }
                    if (C7703w.m33565w(th)) {
                        m35469vf("", "http code 416");
                    } else if (C7703w.m33500i(th)) {
                        m35469vf("", "http code 412");
                    } else {
                        C7703w.m33544vf(th, "CreateFirstConnection");
                    }
                    interfaceC8201gM42265vf = this.f34282e;
                }
                mo35494vf(interfaceC8201gM42265vf);
            }
            if (this.f34282e == null) {
                throw new BaseException(1022, new IOException("download can't continue, firstConnection is null"));
            }
        } catch (Throwable th2) {
            mo35494vf(this.f34282e);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: cz */
    private void m35436cz() {
        InterfaceC8204mj interfaceC8204mj = this.f34299pw;
        if (interfaceC8204mj != null) {
            interfaceC8204mj.mo32905t();
            this.f34299pw = null;
        }
    }

    /* JADX INFO: renamed from: jq */
    private void m35444jq() {
        InterfaceC8201g interfaceC8201g = this.f34282e;
        if (interfaceC8201g != null) {
            interfaceC8201g.mo32903dt();
            this.f34282e = null;
        }
    }

    /* JADX INFO: renamed from: tn */
    private void m35458tn() {
        m35436cz();
        m35444jq();
    }

    /* JADX INFO: renamed from: vf */
    public static C9876a m35461vf(DownloadInfo downloadInfo, long j) {
        return new C9876a.vf(downloadInfo.getId()).m47614vf(-1).m47615vf(0L).m47612i(j).m47610a(j).m47613t(0L).m47611dt(downloadInfo.getTotalBytes() - j).m47617vf();
    }

    /* JADX INFO: renamed from: vf */
    private List<C9879t> m35463vf(C9876a c9876a) {
        List<C9879t> listM33536vf = C7703w.m33536vf(this.f34300qa.getExtraHeaders(), this.f34300qa.geteTag(), c9876a);
        if (this.f34300qa.isExpiredRedownload() && this.f34301r && this.f34300qa.getLastModified() != null) {
            listM33536vf.add(new C9879t(HttpHeaderConstant.IF_MODIFIED_SINCE, this.f34300qa.getLastModified()));
            listM33536vf.add(new C9879t("download-tc21-1-15", "download-tc21-1-15"));
            C8763vf.m40734a(f34275vf, "dcache::add head IF_MODIFIED_SINCE=" + this.f34300qa.getLastModified());
        }
        return listM33536vf;
    }

    /* JADX INFO: renamed from: c */
    private void m35434c() throws BaseException {
        if (this.f34294mj != null) {
            if (this.f34287h == EnumC11047y.RUN_STATUS_CANCELED) {
                this.f34300qa.setStatus(-4);
                this.f34294mj.m42190t();
            } else if (this.f34287h == EnumC11047y.RUN_STATUS_PAUSE) {
                this.f34300qa.setStatus(-2);
                this.f34294mj.m42187a();
            } else {
                this.f34294mj.m42188dt();
            }
        }
    }

    /* JADX INFO: renamed from: ot */
    private boolean m35450ot() {
        return this.f34287h == EnumC11047y.RUN_STATUS_CANCELED || this.f34287h == EnumC11047y.RUN_STATUS_PAUSE;
    }

    /* JADX INFO: renamed from: cp */
    private boolean m35435cp() {
        if (!m35450ot() && this.f34300qa.getStatus() != -2) {
            return false;
        }
        if (m35450ot()) {
            return true;
        }
        if (this.f34300qa.getStatus() == -2) {
            this.f34287h = EnumC11047y.RUN_STATUS_PAUSE;
            return true;
        }
        if (this.f34300qa.getStatus() != -4) {
            return true;
        }
        this.f34287h = EnumC11047y.RUN_STATUS_CANCELED;
        return true;
    }

    /* JADX INFO: renamed from: p */
    private boolean m35451p() {
        if (this.f34287h == EnumC11047y.RUN_STATUS_ERROR) {
            this.f34279cp.m42333vf(this.f34297p);
        } else if (this.f34287h == EnumC11047y.RUN_STATUS_CANCELED) {
            this.f34279cp.m42330t();
        } else if (this.f34287h == EnumC11047y.RUN_STATUS_PAUSE) {
            this.f34279cp.m42327dt();
        } else if (this.f34287h == EnumC11047y.RUN_STATUS_END_RIGHT_NOW) {
            try {
                this.f34279cp.m42329mj();
            } catch (BaseException e) {
                this.f34279cp.m42333vf(e);
            }
        } else if (this.f34287h == EnumC11047y.RUN_STATUS_END_FOR_FILE_EXIST) {
            try {
                this.f34279cp.m42336vf(this.f34295n);
            } catch (BaseException e2) {
                this.f34279cp.m42333vf(e2);
            }
        } else {
            if (this.f34287h == EnumC11047y.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET) {
                this.f34279cp.m42334vf(this.f34297p, false);
                return false;
            }
            if (this.f34287h == EnumC11047y.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                return true;
            }
            EnumC11047y enumC11047y = this.f34287h;
            EnumC11047y enumC11047y2 = EnumC11047y.RUN_STATUS_RETRY_DELAY;
            if (enumC11047y == enumC11047y2 && !m35438e()) {
                C8763vf.m40734a(f34275vf, "doTaskStatusHandle retryDelay");
                m35475ww();
                return this.f34287h == enumC11047y2;
            }
            try {
                if (!m35453pw()) {
                    return false;
                }
                this.f34279cp.m42338w();
                C7601jq.m32755vf().m32767dt();
            } catch (Throwable th) {
                mo35481a(new BaseException(1008, C7703w.m33469a(th, "doTaskStatusHandle onComplete")));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private boolean m35438e() {
        if (this.f34300qa.getChunkCount() <= 1) {
            return this.f34300qa.getCurBytes() > 0 && this.f34300qa.getCurBytes() == this.f34300qa.getTotalBytes();
        }
        List<C9876a> listMo32705t = this.f34292lg.mo32705t(this.f34300qa.getId());
        if (listMo32705t == null || listMo32705t.size() <= 1) {
            return false;
        }
        for (C9876a c9876a : listMo32705t) {
            if (c9876a == null || !c9876a.m47575g()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: pw */
    private boolean m35453pw() {
        if (this.f34300qa.isChunked()) {
            DownloadInfo downloadInfo = this.f34300qa;
            downloadInfo.setTotalBytes(downloadInfo.getCurBytes());
        }
        C8763vf.m40739t(f34275vf, "checkCompletedByteValid: downloadInfo.getCurBytes() = " + this.f34300qa.getCurBytes() + ",  downloadInfo.getTotalBytes() = " + this.f34300qa.getTotalBytes());
        if (this.f34300qa.getCurBytes() > 0) {
            if (this.f34300qa.isIgnoreDataVerify()) {
                return true;
            }
            if (this.f34300qa.getTotalBytes() > 0 && this.f34300qa.getCurBytes() == this.f34300qa.getTotalBytes()) {
                return true;
            }
        }
        this.f34300qa.setByteInvalidRetryStatus(EnumC11040a.BYTE_INVALID_RETRY_STATUS_RESTART);
        this.f34300qa.reset();
        this.f34292lg.mo32719vf(this.f34300qa);
        this.f34292lg.mo32692dt(this.f34300qa.getId());
        this.f34292lg.mo32700ju(this.f34300qa.getId());
        C7703w.m33539vf(this.f34300qa);
        return false;
    }

    /* JADX INFO: renamed from: ww */
    private void m35475ww() {
        this.f34287h = EnumC11047y.RUN_STATUS_NONE;
    }

    /* JADX INFO: renamed from: td */
    private long m35457td() {
        return this.f34296ot.mo32676vf(this.f34300qa.getCurRetryTimeInTotal(), this.f34300qa.getTotalRetryCount());
    }

    /* JADX INFO: renamed from: yz */
    private void m35478yz() throws BaseException, C8882g {
        AbstractC7608vf abstractC7608vfM42230gn;
        int id = this.f34300qa.getId();
        int iM42262vf = C9018t.m42262vf(this.f34300qa);
        if (this.f34300qa.isDownloaded() && !this.f34300qa.isExpiredRedownload() && !this.f34301r) {
            throw new BaseException(1009, "file has downloaded");
        }
        DownloadInfo downloadInfoMo32683a = this.f34292lg.mo32683a(iM42262vf);
        if (downloadInfoMo32683a == null || (abstractC7608vfM42230gn = C9018t.m42230gn()) == null || downloadInfoMo32683a.getId() == id || !downloadInfoMo32683a.equalsTask(this.f34300qa)) {
            return;
        }
        if (abstractC7608vfM42230gn.mo32743vf(downloadInfoMo32683a.getId())) {
            this.f34292lg.mo32721w(id);
            throw new BaseException(1025, "another same task is downloading");
        }
        List<C9876a> listMo32705t = this.f34292lg.mo32705t(iM42262vf);
        C7703w.m33539vf(this.f34300qa);
        this.f34292lg.mo32721w(iM42262vf);
        if (downloadInfoMo32683a.isBreakpointAvailable()) {
            this.f34300qa.copyFromCacheData(downloadInfoMo32683a, false);
            this.f34292lg.mo32719vf(this.f34300qa);
            if (listMo32705t != null) {
                for (C9876a c9876a : listMo32705t) {
                    c9876a.m47569a(id);
                    this.f34292lg.mo32717vf(c9876a);
                }
            }
            throw new C8882g("retry task because id generator changed");
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35464vf(int i, List<C9876a> list) throws BaseException {
        if (list.size() != i) {
            throw new BaseException(1033, new IllegalArgumentException());
        }
        m35473vf(list, this.f34300qa.getTotalBytes());
    }

    /* JADX INFO: renamed from: vf */
    private void m35465vf(long j, int i) throws BaseException {
        long j2 = j / ((long) i);
        int id = this.f34300qa.getId();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j3 = 0;
        while (i2 < i) {
            C9876a c9876aM47617vf = new C9876a.vf(id).m47614vf(i2).m47615vf(j3).m47612i(j3).m47610a(j3).m47613t(i2 == i + (-1) ? 0L : (j3 + j2) - 1).m47617vf();
            arrayList.add(c9876aM47617vf);
            this.f34292lg.mo32717vf(c9876aM47617vf);
            j3 += j2;
            i2++;
        }
        this.f34300qa.setChunkCount(i);
        this.f34292lg.mo32709vf(id, i);
        m35473vf(arrayList, j);
    }

    /* JADX INFO: renamed from: vf */
    private void m35473vf(List<C9876a> list, long j) throws BaseException {
        long jM47583qa;
        for (C9876a c9876a : list) {
            if (c9876a != null) {
                if (c9876a.m47583qa() == 0) {
                    jM47583qa = j - c9876a.m47576h();
                } else {
                    jM47583qa = (c9876a.m47583qa() - c9876a.m47576h()) + 1;
                }
                if (jM47583qa > 0) {
                    c9876a.m47591vf(jM47583qa);
                    if (this.f34300qa.isNeedReuseFirstConnection() && this.f34282e != null && (!this.f34300qa.isHeadConnectionAvailable() || this.f34286gn)) {
                        if (c9876a.m47587tn() == 0) {
                            this.f34306w.add(new RunnableC7953a(c9876a, this.f34303t, this.f34282e, this));
                        } else if (c9876a.m47587tn() > 0) {
                            this.f34306w.add(new RunnableC7953a(c9876a, this.f34303t, this));
                        }
                    } else {
                        this.f34306w.add(new RunnableC7953a(c9876a, this.f34303t, this));
                    }
                }
            }
        }
        if (C7702vf.m33461vf(64)) {
            ArrayList arrayList = new ArrayList(this.f34306w.size());
            for (RunnableC7953a runnableC7953a : this.f34306w) {
                if (this.f34287h == EnumC11047y.RUN_STATUS_CANCELED) {
                    runnableC7953a.m35406a();
                } else if (this.f34287h == EnumC11047y.RUN_STATUS_PAUSE) {
                    runnableC7953a.m35407vf();
                } else {
                    arrayList.add(runnableC7953a);
                }
            }
            try {
                List<Future> listM32734dt = C7600i.m32734dt(arrayList);
                for (Runnable runnableM32735i = (Runnable) arrayList.remove(0); runnableM32735i != null; runnableM32735i = C7600i.m32735i(listM32734dt)) {
                    if (m35435cp()) {
                        return;
                    }
                    try {
                        runnableM32735i.run();
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
                if (listM32734dt == null || listM32734dt.isEmpty()) {
                    return;
                }
                for (Future future : listM32734dt) {
                    if (future != null && !future.isDone()) {
                        try {
                            future.get();
                        } catch (Throwable unused) {
                        }
                    }
                }
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList(this.f34306w.size());
        for (RunnableC7953a runnableC7953a2 : this.f34306w) {
            if (this.f34287h == EnumC11047y.RUN_STATUS_CANCELED) {
                runnableC7953a2.m35406a();
            } else if (this.f34287h == EnumC11047y.RUN_STATUS_PAUSE) {
                runnableC7953a2.m35407vf();
            } else {
                arrayList2.add(Executors.callable(runnableC7953a2));
            }
        }
        if (m35435cp()) {
            return;
        }
        try {
            C7600i.m32736t(arrayList2);
        } catch (InterruptedException e) {
            throw new BaseException(PointerIconCompat.TYPE_GRAB, e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35468vf(C9876a c9876a, String str, InterfaceC8201g interfaceC8201g) throws BaseException {
        c9876a.m47591vf(this.f34300qa.getTotalBytes() - c9876a.m47576h());
        this.f34300qa.setChunkCount(1);
        this.f34292lg.mo32709vf(this.f34300qa.getId(), 1);
        this.f34294mj = new C9010i(this.f34300qa, str, interfaceC8201g, c9876a, this);
        m35434c();
    }

    /* JADX INFO: renamed from: mg */
    private boolean m35448mg() {
        DownloadInfo downloadInfo = this.f34300qa;
        return (downloadInfo == null || downloadInfo.isExpiredRedownload() || (this.f34285g && this.f34300qa.getChunkCount() <= 1) || this.f34300qa.isChunkDowngradeRetryUsed() || !this.f34284fo || this.f34291l) ? false : true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:84|6|7|(9:9|(1:11)|14|(2:16|(4:18|(2:20|(1:22)(2:23|24))(1:25)|26|(3:28|(1:30)|31))(2:32|(1:34)(4:35|(1:37)(1:38)|39|40)))|82|52|53|74|75)(2:41|(4:43|(1:45)(1:46)|47|48)(2:49|(2:78|79)))|51|31|82|52|53|74|75) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0168, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016a, code lost:
    
        com.byazt.p495l.C8763vf.m40737i(com.byazt.p384gb.RunnableC7957t.f34275vf, "checkSpaceOverflow: setLength1 e = " + r0 + ", mustSetLength = " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0189, code lost:
    
        if (r7 >= r24) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0195, code lost:
    
        r9.m47630a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0199, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x019b, code lost:
    
        com.byazt.p495l.C8763vf.m40737i(com.byazt.p384gb.RunnableC7957t.f34275vf, "checkSpaceOverflow: setLength2 ex = " + r0 + ", mustSetLength = " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01b4, code lost:
    
        if (r4 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01bc, code lost:
    
        throw new com.byazt.p513m.BaseException(com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader.KeyIsPreloadWaitListType, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bd, code lost:
    
        if (r4 != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ce, code lost:
    
        throw new com.byazt.p513m.BaseException(com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader.KeyIsPreloadWaitListType, r0);
     */
    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo35492vf(long j) throws BaseException {
        long j2;
        boolean z;
        long j3;
        String tempPath = this.f34300qa.getTempPath();
        String tempName = this.f34300qa.getTempName();
        if (C7703w.m33474a(j)) {
            return;
        }
        C9878i c9878iM33522vf = C7703w.m33522vf(this.f34300qa, tempPath, tempName, -1);
        try {
            long length = new File(tempPath, tempName).length();
            long totalBytes = j - length;
            long jM33480dt = C7703w.m33480dt(tempPath);
            C8187vf c8187vfM37102vf = C8187vf.m37102vf(this.f34300qa.getId());
            if (c8187vfM37102vf.m37116vf("space_fill_part_download", 0) == 1) {
                this.f34302s = 0L;
                if (totalBytes <= 0) {
                    totalBytes = this.f34300qa.getTotalBytes() - this.f34300qa.getCurBytes();
                }
                if (jM33480dt < totalBytes) {
                    String str = f34275vf;
                    C8763vf.m40736dt(str, "checkSpaceOverflow: contentLength = " + C7703w.m33517vf(j) + "MB, downloaded = " + C7703w.m33517vf(length) + "MB, required = " + C7703w.m33517vf(totalBytes) + "MB, available = " + C7703w.m33517vf(jM33480dt) + "MB");
                    if (jM33480dt > 0) {
                        int iM37116vf = c8187vfM37102vf.m37116vf("space_fill_min_keep_mb", 100);
                        if (iM37116vf > 0) {
                            long j4 = jM33480dt - (((long) iM37116vf) * 1048576);
                            C8763vf.m40736dt(str, "checkSpaceOverflow: minKeep = " + iM37116vf + "MB, canDownload = " + C7703w.m33517vf(j4) + "MB");
                            if (j4 <= 0) {
                                throw new C8881dt(jM33480dt, totalBytes);
                            }
                            this.f34302s = this.f34300qa.getCurBytes() + j4;
                            j3 = j4;
                        } else {
                            j3 = jM33480dt;
                        }
                        if (length < j) {
                            j2 = j3 + length;
                            if (j2 > j) {
                            }
                            z = true;
                        }
                    } else {
                        if (c8187vfM37102vf.m37116vf("download_when_space_negative", 0) != 1) {
                            StringBuilder sb = new StringBuilder("availableSpace ");
                            sb.append(jM33480dt == 0 ? "=" : "<");
                            sb.append(" 0");
                            throw new BaseException(1052, sb.toString());
                        }
                        j2 = j;
                        z = false;
                    }
                }
                c9878iM33522vf.m47630a(j);
                C7703w.m33547vf(c9878iM33522vf);
            }
            if (jM33480dt <= 0) {
                StringBuilder sb2 = new StringBuilder("availableSpace ");
                sb2.append(jM33480dt == 0 ? "=" : "<");
                sb2.append(" 0");
                throw new BaseException(1052, sb2.toString());
            }
            if (jM33480dt < totalBytes) {
                throw new C8881dt(jM33480dt, totalBytes);
            }
            j2 = j;
            z = true;
            c9878iM33522vf.m47630a(j);
            C7703w.m33547vf(c9878iM33522vf);
        } catch (Throwable th) {
            C7703w.m33547vf(c9878iM33522vf);
            throw th;
        }
    }

    /* JADX INFO: renamed from: gn */
    private void m35442gn() throws BaseException {
        long jM33480dt;
        int iM37116vf;
        try {
            jM33480dt = C7703w.m33480dt(this.f34300qa.getTempPath());
        } catch (BaseException unused) {
            jM33480dt = 0;
        }
        String str = f34275vf;
        C8763vf.m40739t(str, "checkSpaceOverflowInProgress: available = " + C7703w.m33517vf(jM33480dt) + "MB");
        if (jM33480dt > 0) {
            long totalBytes = this.f34300qa.getTotalBytes() - this.f34300qa.getCurBytes();
            if (jM33480dt < totalBytes && (iM37116vf = C8187vf.m37102vf(this.f34300qa.getId()).m37116vf("space_fill_min_keep_mb", 100)) > 0) {
                long j = jM33480dt - (((long) iM37116vf) * 1048576);
                C8763vf.m40739t(str, "checkSpaceOverflowInProgress: minKeep  = " + iM37116vf + "MB, canDownload = " + C7703w.m33517vf(j) + "MB");
                if (j <= 0) {
                    this.f34302s = 0L;
                    throw new C8881dt(jM33480dt, totalBytes);
                }
                this.f34302s = this.f34300qa.getCurBytes() + j + 1048576;
                return;
            }
        }
        this.f34302s = 0L;
    }

    /* JADX INFO: renamed from: n */
    private void m35449n() throws C8887w {
        if (this.f34300qa.isOnlyWifi() && !C7703w.m33552vf(C9018t.m42238k(), C12995g.f54641b)) {
            throw new C8887w(PointerIconCompat.TYPE_ZOOM_OUT, String.format("download task need permission:%s", C12995g.f54641b));
        }
        if (!this.f34300qa.isDownloadWithWifiValid()) {
            throw new C8885t();
        }
        if (!this.f34300qa.isPauseReserveWithWifiValid()) {
            throw new C8883i();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m35455r() throws BaseException {
        if (TextUtils.isEmpty(this.f34300qa.getSavePath())) {
            throw new BaseException(1028, "download savePath can not be empty");
        }
        if (TextUtils.isEmpty(this.f34300qa.getName())) {
            throw new BaseException(1029, "download name can not be empty");
        }
        File file = new File(this.f34300qa.getSavePath());
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            if (zMkdirs || file.exists()) {
                return;
            }
            int i = 0;
            if (C8187vf.m37102vf(this.f34300qa.getId()).m37116vf("opt_mkdir_failed", 0) == 1) {
                while (!zMkdirs) {
                    int i2 = i + 1;
                    if (i >= 3) {
                        break;
                    }
                    try {
                        Thread.sleep(10L);
                        zMkdirs = file.mkdirs();
                        i = i2;
                    } catch (InterruptedException unused) {
                    }
                }
                if (zMkdirs || file.exists()) {
                    return;
                }
                if (C7703w.m33480dt(this.f34300qa.getSavePath()) < 16384) {
                    throw new BaseException(1006, "download savePath directory can not created:" + this.f34300qa.getSavePath());
                }
                throw new BaseException(1030, "download savePath directory can not created:" + this.f34300qa.getSavePath());
            }
            throw new BaseException(1030, "download savePath directory can not created:" + this.f34300qa.getSavePath());
        }
        if (file.isDirectory()) {
            return;
        }
        if (C7696dt.m33340a(this.f34300qa)) {
            file.delete();
            if (file.mkdirs() || file.exists()) {
                return;
            }
            throw new BaseException(1031, "download savePath is not directory:path=" + this.f34300qa.getSavePath());
        }
        throw new BaseException(1031, "download savePath is not a directory:" + this.f34300qa.getSavePath());
    }

    /* JADX INFO: renamed from: vf */
    private boolean m35474vf(int i, String str, String str2) {
        if (i == 412) {
            return true;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2) || !(this.f34311z || this.f34284fo)) {
            return (i == 201 || i == 416) && this.f34300qa.getCurBytes() > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private void m35469vf(String str, String str2) throws C8882g {
        this.f34292lg.mo32692dt(this.f34300qa.getId());
        this.f34292lg.mo32700ju(this.f34300qa.getId());
        C7703w.m33539vf(this.f34300qa);
        this.f34285g = false;
        this.f34300qa.resetDataForEtagEndure(str);
        this.f34292lg.mo32719vf(this.f34300qa);
        throw new C8882g(str2);
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    public void mo35496vf(String str, InterfaceC8204mj interfaceC8204mj, long j) throws BaseException, C8882g {
        InterfaceC8204mj interfaceC8204mj2;
        String strM33523vf;
        long jM33464a;
        if (interfaceC8204mj == null) {
            return;
        }
        try {
            C9877dt c9877dt = new C9877dt(str, interfaceC8204mj);
            int i = c9877dt.f44469t;
            String strM47619dt = c9877dt.m47619dt();
            if (TextUtils.isEmpty(this.f34300qa.getMimeType()) && !TextUtils.isEmpty(strM47619dt)) {
                this.f34300qa.setMimeType(strM47619dt);
            }
            boolean zM47618a = c9877dt.m47618a();
            this.f34284fo = zM47618a;
            this.f34300qa.setSupportPartial(zM47618a);
            this.f34311z = c9877dt.m47625vf();
            String str2 = this.f34300qa.geteTag();
            String strM47624t = c9877dt.m47624t();
            String strM47626w = c9877dt.m47626w();
            String strM47623mj = c9877dt.m47623mj();
            String str3 = f34275vf;
            C8763vf.m40734a(str3, "dcache=responseCode=" + i + " last_modified=" + strM47626w + " CACHE_CONTROL=" + strM47623mj + " max-age=" + c9877dt.m47628z() + " isDeleteCacheIfCheckFailed=" + this.f34300qa.isDeleteCacheIfCheckFailed());
            StringBuilder sb = new StringBuilder("dcache=firstOffset=");
            sb.append(j);
            sb.append(" cur=");
            sb.append(strM47626w);
            sb.append(" before=");
            sb.append(this.f34300qa.getLastModified());
            sb.append(" cur=");
            String str4 = strM47624t;
            sb.append(c9877dt.m47620fo());
            sb.append(" before=");
            sb.append(this.f34300qa.getTotalBytes());
            C8763vf.m40734a(str3, sb.toString());
            if (!TextUtils.isEmpty(strM47623mj)) {
                this.f34300qa.setCacheControl(strM47623mj);
                if (c9877dt.m47628z() > 0) {
                    this.f34300qa.setCacheExpiredTime(System.currentTimeMillis() + (c9877dt.m47628z() * 1000));
                }
            }
            if (this.f34300qa.isExpiredRedownload() && this.f34301r && !TextUtils.isEmpty(this.f34295n)) {
                if (i == 304 || ((!TextUtils.isEmpty(this.f34300qa.getLastModified()) || !this.f34300qa.isDeleteCacheIfCheckFailed()) && TextUtils.equals(strM47626w, this.f34300qa.getLastModified()))) {
                    C8763vf.m40734a(str3, "dcache=responseCode=" + i + " lastModified not changed, use local file  " + strM47626w);
                    throw new C8886vf(this.f34295n);
                }
                C7703w.m33539vf(this.f34300qa);
            }
            if (j > 0 && this.f34300qa.isExpiredRedownload() && !TextUtils.equals(strM47626w, this.f34300qa.getLastModified())) {
                C8763vf.m40734a(str3, "dcache cdn file change, so retry");
                m35469vf("", "cdn file changed");
            }
            if (!TextUtils.isEmpty(strM47626w)) {
                this.f34300qa.setLastModified(strM47626w);
            }
            if (m35474vf(i, str2, str4)) {
                interfaceC8204mj2 = interfaceC8204mj;
                if (interfaceC8204mj2 instanceof InterfaceC8201g) {
                    if (!TextUtils.isEmpty(str2) && str2.equals(str4)) {
                        str4 = "";
                    }
                    m35469vf(str4, "eTag of server file changed");
                } else {
                    throw new C8880a(1002, i, "");
                }
            } else {
                interfaceC8204mj2 = interfaceC8204mj;
            }
            if (!this.f34284fo && !this.f34311z) {
                if (i == 403) {
                    throw new BaseException(1047, "response code error : 403");
                }
                throw new C8880a(1004, i, "response code error : " + i);
            }
            if (this.f34311z && j > 0) {
                if (interfaceC8204mj2 instanceof InterfaceC8201g) {
                    m35469vf("", "http head request not support");
                } else {
                    throw new BaseException(1004, "isResponseFromBegin but firstOffset > 0");
                }
            }
            long jM47627y = c9877dt.m47627y();
            if (!(interfaceC8204mj2 instanceof InterfaceC8201g) && jM47627y < 0 && C7696dt.m33341vf(this.f34300qa)) {
                throw new BaseException(1004, "");
            }
            if (!TextUtils.isEmpty(this.f34300qa.getName())) {
                strM33523vf = "";
            } else {
                strM33523vf = C7703w.m33523vf(interfaceC8204mj2, this.f34300qa.getUrl());
            }
            boolean zM47621g = c9877dt.m47621g();
            this.f34291l = zM47621g;
            if (!zM47621g && jM47627y == 0 && !(interfaceC8204mj2 instanceof InterfaceC8201g)) {
                throw new BaseException(1004, "");
            }
            if (zM47621g) {
                jM33464a = -1;
            } else {
                String strM33467a = C7703w.m33467a(interfaceC8204mj2, "Content-Range");
                C8763vf.m40739t(str3, "firstConnection: contentRange = " + strM33467a);
                if (!TextUtils.isEmpty(strM33467a) && this.f34283fj.m37111a("fix_get_total_bytes", true)) {
                    jM33464a = C7703w.m33464a(strM33467a);
                    C8763vf.m40739t(str3, "firstConnection: 1 totalLength = " + jM33464a);
                } else {
                    long j2 = j + jM47627y;
                    C8763vf.m40737i(str3, "firstConnection: 2 totalLength = " + j2 + ", contentLength = " + jM47627y);
                    jM33464a = j2;
                }
            }
            if (!TextUtils.isEmpty(this.f34300qa.getTaskKey()) && this.f34300qa.getTotalBytes() > 0 && jM33464a != this.f34300qa.getTotalBytes()) {
                if (interfaceC8204mj2 instanceof InterfaceC8201g) {
                    m35469vf("", "file totalLength changed");
                } else {
                    throw new C8880a(1002, i, "");
                }
            }
            if (m35435cp()) {
                return;
            }
            if (this.f34300qa.getExpectFileLength() > 0 && C8187vf.m37102vf(this.f34300qa.getId()).m37110a("force_check_file_length") == 1 && this.f34300qa.getExpectFileLength() != jM33464a) {
                throw new BaseException(1070, "expectFileLength = " + this.f34300qa.getExpectFileLength() + " , totalLength = " + jM33464a);
            }
            this.f34279cp.m42332vf(jM33464a, str4, strM33523vf);
        } catch (BaseException e) {
            throw e;
        } catch (C8882g e2) {
            throw e2;
        } catch (Throwable th) {
            C7703w.m33544vf(th, "HandleFirstConnection");
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m35483dt() {
        return this.f34290ju.get();
    }

    /* JADX INFO: renamed from: i */
    public int m35484i() {
        DownloadInfo downloadInfo = this.f34300qa;
        if (downloadInfo != null) {
            return downloadInfo.getId();
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public void m35499w() {
        this.f34308xj = System.currentTimeMillis();
        this.f34279cp.m42331vf();
    }

    /* JADX INFO: renamed from: s */
    private void m35456s() {
        long jM33562w = C7703w.m33562w(this.f34300qa);
        long curBytes = this.f34300qa.getCurBytes();
        if (jM33562w != curBytes) {
            C8763vf.m40736dt(f34275vf, "checkTaskCanResume: offset = " + jM33562w + ", curBytes = " + curBytes);
        }
        this.f34300qa.setCurBytes(jM33562w);
        boolean z = jM33562w > 0;
        this.f34285g = z;
        if (z || this.f34301r) {
            return;
        }
        C8763vf.m40739t(f34275vf, "checkTaskCanResume: deleteAllDownloadFiles");
        this.f34292lg.mo32692dt(this.f34300qa.getId());
        this.f34292lg.mo32700ju(this.f34300qa.getId());
        C7703w.m33539vf(this.f34300qa);
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: a */
    public boolean mo35482a(long j) throws BaseException {
        if (this.f34302s > 0 && this.f34300qa.getCurBytes() > this.f34302s) {
            m35442gn();
        }
        return this.f34279cp.m42337vf(j);
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    public void mo35493vf(RunnableC7953a runnableC7953a) {
        if (this.f34309y) {
            return;
        }
        synchronized (this) {
            this.f34306w.remove(runnableC7953a);
        }
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    public boolean mo35498vf(BaseException baseException) {
        if (this.f34277ab != null && C7703w.m33493g(baseException) && this.f34288i.get() < this.f34300qa.getRetryCount()) {
            return false;
        }
        if (C7703w.m33476a(baseException)) {
            if (this.f34309y && !this.f34281dt) {
                C7703w.m33539vf(this.f34300qa);
                this.f34281dt = true;
            }
            return true;
        }
        AtomicInteger atomicInteger = this.f34288i;
        return ((atomicInteger != null && atomicInteger.get() > 0) || this.f34300qa.hasNextBackupUrl() || (baseException != null && ((baseException.getErrorCode() == 1011 || (baseException.getCause() != null && (baseException.getCause() instanceof SSLHandshakeException))) && this.f34300qa.canReplaceHttpForRetry()))) && !(baseException instanceof C8887w);
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: a */
    public void mo35481a(BaseException baseException) {
        C8763vf.m40734a(f34275vf, "onError:" + baseException.getMessage());
        this.f34287h = EnumC11047y.RUN_STATUS_ERROR;
        this.f34297p = baseException;
        m35439fj();
    }

    /* JADX INFO: renamed from: xj */
    private void m35476xj() {
        C8763vf.m40736dt(f34275vf, "clearCurrentDownloadData::" + Log.getStackTraceString(new Throwable()));
        try {
            this.f34292lg.mo32692dt(this.f34300qa.getId());
            this.f34292lg.mo32700ju(this.f34300qa.getId());
            C7703w.m33539vf(this.f34300qa);
            this.f34285g = false;
            this.f34300qa.resetDataForEtagEndure("");
            this.f34292lg.mo32719vf(this.f34300qa);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: t */
    public void mo35487t(BaseException baseException) {
        DownloadInfo downloadInfo = this.f34300qa;
        if (downloadInfo != null) {
            downloadInfo.setChunkDowngradeRetryUsed(true);
        }
        mo35495vf(baseException, false);
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    public void mo35495vf(BaseException baseException, boolean z) {
        C8763vf.m40734a(f34275vf, "onAllChunkRetryWithReset");
        this.f34287h = EnumC11047y.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET;
        this.f34297p = baseException;
        m35439fj();
        if (z && m35437dt(baseException)) {
            return;
        }
        m35476xj();
    }

    /* JADX INFO: renamed from: fj */
    private void m35439fj() {
        try {
            for (RunnableC7953a runnableC7953a : (ArrayList) this.f34306w.clone()) {
                if (runnableC7953a != null) {
                    runnableC7953a.m35406a();
                }
            }
        } catch (Throwable th) {
            C8763vf.m40739t(f34275vf, "cancelAllChunkRunnable: " + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35472vf(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f34300qa.setForbiddenBackupUrls(list, this.f34287h == EnumC11047y.RUN_STATUS_WAITING_ASYNC_HANDLER);
        AbstractC7608vf abstractC7608vfM42230gn = C9018t.m42230gn();
        if (abstractC7608vfM42230gn != null) {
            abstractC7608vfM42230gn.m32936l(this.f34300qa.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: po */
    public void m35452po() {
        AbstractC7608vf abstractC7608vfM42230gn;
        if (m35435cp() || (abstractC7608vfM42230gn = C9018t.m42230gn()) == null) {
            return;
        }
        abstractC7608vfM42230gn.m32936l(this.f34300qa.getId());
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    public EnumC8888y mo35489vf(C9876a c9876a, BaseException baseException, long j) {
        if (m35450ot()) {
            return EnumC8888y.RETURN;
        }
        if (baseException != null && (baseException.getErrorCode() == 1047 || C7703w.m33568y(baseException))) {
            return mo35488vf(baseException, j);
        }
        this.f34297p = baseException;
        this.f34300qa.increaseCurBytes(-j);
        this.f34292lg.mo32719vf(this.f34300qa);
        if (m35437dt(baseException)) {
            return EnumC8888y.RETURN;
        }
        C9021w c9021w = this.f34279cp;
        EnumC11047y enumC11047y = this.f34287h;
        EnumC11047y enumC11047y2 = EnumC11047y.RUN_STATUS_RETRY_DELAY;
        c9021w.m42335vf(c9876a, baseException, enumC11047y == enumC11047y2);
        if (this.f34287h != enumC11047y2 && this.f34300qa.isNeedRetryDelay()) {
            long jM35457td = m35457td();
            if (jM35457td > 0) {
                C8763vf.m40739t(f34275vf, "onSingleChunkRetry with delay time " + jM35457td);
                try {
                    Thread.sleep(jM35457td);
                } catch (Throwable th) {
                    C8763vf.m40736dt(f34275vf, "onSingleChunkRetry:" + th.getMessage());
                }
            }
        }
        return EnumC8888y.CONTINUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00fc  */
    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC8888y mo35488vf(BaseException baseException, long j) {
        long jM41297vf;
        long totalBytes;
        this.f34297p = baseException;
        this.f34300qa.increaseCurBytes(-j);
        this.f34292lg.mo32719vf(this.f34300qa);
        if (m35450ot()) {
            return EnumC8888y.RETURN;
        }
        if (baseException != null && baseException.getErrorCode() == 1047) {
            if (this.f34307ww == null || this.f34300qa.isForbiddenRetryed()) {
                if (m35437dt(baseException)) {
                    return EnumC8888y.RETURN;
                }
            } else {
                AbstractC9043a abstractC9043a = new AbstractC9043a() { // from class: com.byazt.gb.t.1
                    @Override // com.byazt.p535n.AbstractC9043a, com.byazt.p535n.InterfaceC9045cp
                    /* JADX INFO: renamed from: vf */
                    public void mo33445vf(List<String> list) {
                        super.mo33445vf(list);
                        RunnableC7957t.this.m35472vf(list);
                    }
                };
                boolean zMo33428vf = this.f34307ww.mo33428vf(abstractC9043a);
                this.f34300qa.setForbiddenRetryed();
                if (zMo33428vf) {
                    if (!abstractC9043a.mo33446vf()) {
                        m35439fj();
                        this.f34279cp.m42339y();
                        this.f34287h = EnumC11047y.RUN_STATUS_WAITING_ASYNC_HANDLER;
                        return EnumC8888y.RETURN;
                    }
                }
            }
            if (m35433ab()) {
            }
        } else if (C7703w.m33568y(baseException)) {
            if (this.f34304td == null) {
                mo35481a(baseException);
                return EnumC8888y.RETURN;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            InterfaceC9046cz interfaceC9046cz = new InterfaceC9046cz() { // from class: com.byazt.gb.t.2
                @Override // com.byazt.p535n.InterfaceC9046cz
                /* JADX INFO: renamed from: vf */
                public void mo33433vf() {
                    synchronized (RunnableC7957t.this) {
                        atomicBoolean.set(true);
                        RunnableC7957t.this.m35452po();
                    }
                }
            };
            if (baseException instanceof C8881dt) {
                C8881dt c8881dt = (C8881dt) baseException;
                jM41297vf = c8881dt.m41297vf();
                totalBytes = c8881dt.m41296a();
            } else {
                jM41297vf = -1;
                totalBytes = this.f34300qa.getTotalBytes();
            }
            synchronized (this) {
                try {
                    if (this.f34304td.mo33432vf(jM41297vf, totalBytes, interfaceC9046cz)) {
                        if (!C8187vf.m37102vf(this.f34300qa.getId()).m37111a("not_delete_when_clean_space", false)) {
                            m35453pw();
                        }
                        if (!atomicBoolean.get()) {
                            EnumC11047y enumC11047y = this.f34287h;
                            EnumC11047y enumC11047y2 = EnumC11047y.RUN_STATUS_WAITING_ASYNC_HANDLER;
                            if (enumC11047y != enumC11047y2) {
                                this.f34287h = enumC11047y2;
                                m35439fj();
                                this.f34279cp.m42339y();
                            }
                            return EnumC8888y.RETURN;
                        }
                        if (m35437dt(baseException)) {
                            return EnumC8888y.RETURN;
                        }
                    } else {
                        if (this.f34287h == EnumC11047y.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                            return EnumC8888y.RETURN;
                        }
                        mo35481a(baseException);
                        return EnumC8888y.RETURN;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (m35437dt(baseException)) {
                return EnumC8888y.RETURN;
            }
            if (m35433ab()) {
                m35439fj();
            }
        }
        C9021w c9021w = this.f34279cp;
        EnumC11047y enumC11047y3 = this.f34287h;
        EnumC11047y enumC11047y4 = EnumC11047y.RUN_STATUS_RETRY_DELAY;
        c9021w.m42334vf(baseException, enumC11047y3 == enumC11047y4);
        return this.f34287h == enumC11047y4 ? EnumC8888y.RETURN : EnumC8888y.CONTINUE;
    }

    /* JADX INFO: renamed from: dt */
    private boolean m35437dt(BaseException baseException) {
        AtomicInteger atomicInteger = this.f34288i;
        boolean z = true;
        if (atomicInteger != null) {
            if (atomicInteger.get() <= 0 || (baseException != null && baseException.getErrorCode() == 1070)) {
                if (this.f34300qa.trySwitchToNextBackupUrl()) {
                    this.f34288i.set(this.f34300qa.getBackUpUrlRetryCount());
                    this.f34300qa.updateCurRetryTime(this.f34288i.get());
                } else if (baseException != null && ((baseException.getErrorCode() == 1011 || (baseException.getCause() != null && (baseException.getCause() instanceof SSLHandshakeException))) && this.f34300qa.canReplaceHttpForRetry())) {
                    this.f34288i.set(this.f34300qa.getRetryCount());
                    this.f34300qa.updateCurRetryTime(this.f34288i.get());
                    this.f34300qa.setHttpsToHttpRetryUsed(true);
                } else {
                    mo35481a(new BaseException(baseException.getErrorCode(), String.format("retry for exception, but current retry time : %s , retry Time %s all used, last error is %s", String.valueOf(this.f34288i), String.valueOf(this.f34300qa.getRetryCount()), baseException.getErrorMessage())));
                    return true;
                }
                z = false;
            }
            if (this.f34287h != EnumC11047y.RUN_STATUS_RETRY_DELAY && z) {
                this.f34300qa.updateCurRetryTime(this.f34288i.decrementAndGet());
            }
            return false;
        }
        mo35481a(new BaseException(1043, "retry for exception, but retain retry time is null, last error is :" + baseException.getErrorMessage()));
        return true;
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    public synchronized C9876a mo35490vf(int i) {
        C9876a c9876aM35462vf;
        if (this.f34300qa.getChunkCount() < 2) {
            return null;
        }
        List<C9876a> listMo32705t = this.f34292lg.mo32705t(this.f34300qa.getId());
        if (listMo32705t != null && !listMo32705t.isEmpty()) {
            for (int i2 = 0; i2 < listMo32705t.size(); i2++) {
                C9876a c9876a = listMo32705t.get(i2);
                if (c9876a != null && (c9876aM35462vf = m35462vf(c9876a, i)) != null) {
                    return c9876aM35462vf;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.byazt.p384gb.InterfaceC7959w
    /* JADX INFO: renamed from: vf */
    public void mo35494vf(InterfaceC8204mj interfaceC8204mj) {
        if (interfaceC8204mj != null) {
            try {
                int iMo32902a = interfaceC8204mj.mo32902a();
                this.f34300qa.setHttpStatusCode(iMo32902a);
                this.f34300qa.setHttpStatusMessage(C7695a.m33339vf(iMo32902a));
                return;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        this.f34300qa.setHttpStatusCode(-1);
        this.f34300qa.setHttpStatusMessage("");
    }

    /* JADX INFO: renamed from: vf */
    private C9876a m35462vf(C9876a c9876a, int i) {
        C9876a c9876a2 = null;
        if (!c9876a.m47573dt()) {
            return null;
        }
        long jM47584t = c9876a.m47584t(true);
        C8763vf.m40734a(f34275vf, "reuseChunk retainLen:" + jM47584t + " chunkIndex:" + i);
        if (!c9876a.m47597w() && jM47584t > C11042i.f50597w && this.f34300qa.isNeedReuseChunkRunnable()) {
            List<C9876a> listM47589vf = c9876a.m47589vf(this.f34300qa.getChunkCount(), this.f34300qa.getTotalBytes());
            if (listM47589vf != null) {
                Iterator<C9876a> it = listM47589vf.iterator();
                while (it.hasNext()) {
                    this.f34292lg.mo32689a(it.next());
                }
            }
        } else {
            if (c9876a.m47597w()) {
            }
            return c9876a2;
        }
        if (c9876a.m47597w()) {
            for (int i2 = 1; i2 < c9876a.m47582mj().size(); i2++) {
                C9876a c9876a3 = c9876a.m47582mj().get(i2);
                if (c9876a3 != null) {
                    C8763vf.m40734a(f34275vf, "check can checkUnCompletedChunk -- chunkIndex:" + c9876a3.m47587tn() + " currentOffset:" + c9876a3.m47576h() + "  startOffset:" + c9876a3.m47580l() + " contentLen:" + c9876a3.m47572cz());
                    if (c9876a3.m47587tn() < 0 || (!c9876a3.m47575g() && !c9876a3.m47586t())) {
                        c9876a2 = c9876a3;
                        break;
                    }
                }
            }
            if (c9876a2 != null) {
                long jM47576h = c9876a.m47576h();
                C8763vf.m40734a(f34275vf, "unComplete chunk " + c9876a.m47587tn() + " curOffset:" + jM47576h + " reuseChunk chunkIndex:" + i + " for subChunk:" + c9876a2.m47587tn());
                this.f34292lg.mo32713vf(c9876a2.m47599z(), c9876a2.m47587tn(), c9876a2.m47568a(), i);
                c9876a2.m47585t(i);
                c9876a2.m47596vf(true);
            }
        }
        return c9876a2;
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC9019tn m35460vf(DownloadTask downloadTask) {
        InterfaceC9019tn retryDelayTimeCalculator = downloadTask.getRetryDelayTimeCalculator();
        if (retryDelayTimeCalculator != null) {
            return retryDelayTimeCalculator;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            String retryDelayTimeArray = downloadInfo.getRetryDelayTimeArray();
            if (!TextUtils.isEmpty(retryDelayTimeArray)) {
                return new C7595cz(retryDelayTimeArray);
            }
        }
        return C9018t.m42226f();
    }

    /* JADX INFO: renamed from: mj */
    public Future m35485mj() {
        return this.f34276a;
    }

    /* JADX INFO: renamed from: vf */
    public void m35497vf(Future future) {
        this.f34276a = future;
    }
}
