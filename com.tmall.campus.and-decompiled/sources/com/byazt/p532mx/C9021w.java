package com.byazt.p532mx;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.byazt.p340e.AbstractC7608vf;
import com.byazt.p340e.C7601jq;
import com.byazt.p356et.C7701t;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.C8883i;
import com.byazt.p513m.C8887w;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9048e;
import com.byazt.p535n.InterfaceC9053h;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p535n.InterfaceC9075xj;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.DownloadStatus;
import com.byazt.p803z.EnumC11040a;
import com.byazt.p803z.EnumC11043mj;
import com.byazt.p803z.EnumC11045vf;
import com.byazt.p803z.EnumC11046w;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.mx.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 80})
public class C9021w {

    /* JADX INFO: renamed from: vf */
    public static final String f40123vf = "w";

    /* JADX INFO: renamed from: a */
    public final boolean f40124a;

    /* JADX INFO: renamed from: cz */
    public InterfaceC9048e f40125cz;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC9007fo f40126dt;

    /* JADX INFO: renamed from: g */
    public SparseArray<IDownloadListener> f40128g;

    /* JADX INFO: renamed from: h */
    public int f40129h;

    /* JADX INFO: renamed from: i */
    public final Handler f40130i;

    /* JADX INFO: renamed from: lg */
    public long f40133lg;

    /* JADX INFO: renamed from: mj */
    public SparseArray<IDownloadListener> f40134mj;

    /* JADX INFO: renamed from: qa */
    public InterfaceC9053h f40135qa;

    /* JADX INFO: renamed from: t */
    public DownloadInfo f40136t;

    /* JADX INFO: renamed from: w */
    public DownloadTask f40137w;

    /* JADX INFO: renamed from: y */
    public SparseArray<IDownloadListener> f40138y;

    /* JADX INFO: renamed from: fo */
    public boolean f40127fo = false;

    /* JADX INFO: renamed from: z */
    public volatile long f40139z = 0;

    /* JADX INFO: renamed from: l */
    public final AtomicLong f40132l = new AtomicLong();

    /* JADX INFO: renamed from: ju */
    public boolean f40131ju = false;

    public C9021w(DownloadTask downloadTask, Handler handler) {
        this.f40137w = downloadTask;
        m42314fo();
        this.f40130i = handler;
        this.f40126dt = C9018t.m42251pw();
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            this.f40124a = C8187vf.m37102vf(downloadInfo.getId()).m37119vf("fix_start_with_file_exist_update_error");
        } else {
            this.f40124a = false;
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m42314fo() {
        DownloadTask downloadTask = this.f40137w;
        if (downloadTask != null) {
            this.f40136t = downloadTask.getDownloadInfo();
            this.f40134mj = this.f40137w.getDownloadListeners(EnumC11046w.MAIN);
            this.f40128g = this.f40137w.getDownloadListeners(EnumC11046w.NOTIFICATION);
            this.f40138y = this.f40137w.getDownloadListeners(EnumC11046w.SUB);
            this.f40135qa = this.f40137w.getDepend();
            this.f40125cz = this.f40137w.getMonitorDepend();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42331vf() {
        if (this.f40136t.canSkipStatusHandler()) {
            return;
        }
        this.f40136t.setStatus(1);
        m42325z();
    }

    /* JADX INFO: renamed from: z */
    private void m42325z() {
        ExecutorService executorServiceM42239l = C9018t.m42239l();
        if (executorServiceM42239l != null) {
            executorServiceM42239l.execute(new Runnable() { // from class: com.byazt.mx.w.1
                @Override // java.lang.Runnable
                public void run() {
                    C9021w.this.f40126dt.mo32695g(C9021w.this.f40136t.getId());
                    C9021w.this.m42321vf(1, (BaseException) null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42326a() {
        if (this.f40136t.canSkipStatusHandler()) {
            this.f40136t.changeSkipStatus();
            return;
        }
        this.f40126dt.mo32702mj(this.f40136t.getId());
        if (this.f40136t.isFirstDownload()) {
            m42321vf(6, (BaseException) null);
        }
        m42321vf(2, (BaseException) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m42332vf(long j, String str, String str2) {
        this.f40136t.setTotalBytes(j);
        this.f40136t.seteTag(str);
        if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(this.f40136t.getName())) {
            this.f40136t.setName(str2);
        }
        try {
            this.f40126dt.mo32711vf(this.f40136t.getId(), j, str, str2);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        m42321vf(3, (BaseException) null);
        this.f40133lg = this.f40136t.getMinByteIntervalForPostToMainThread(j);
        this.f40129h = this.f40136t.getMinProgressTimeMsInterval();
        this.f40127fo = true;
        C7601jq.m32755vf().m32768i();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42337vf(long j) {
        this.f40132l.addAndGet(j);
        this.f40136t.increaseCurBytes(j);
        long jUptimeMillis = SystemClock.uptimeMillis();
        return m42324vf(jUptimeMillis, m42313a(jUptimeMillis));
    }

    /* JADX INFO: renamed from: t */
    public void m42330t() {
        m42321vf(-4, (BaseException) null);
    }

    /* JADX INFO: renamed from: dt */
    public void m42327dt() {
        this.f40136t.setStatus(-2);
        try {
            this.f40126dt.mo32690dt(this.f40136t.getId(), this.f40136t.getCurBytes());
        } catch (SQLiteException e) {
            C8826qa.m41139vf(e);
        }
        m42321vf(-2, (BaseException) null);
    }

    /* JADX INFO: renamed from: i */
    public void m42328i() {
        this.f40136t.setStatus(-7);
        try {
            this.f40126dt.mo32694fo(this.f40136t.getId());
        } catch (SQLiteException e) {
            C8826qa.m41139vf(e);
        }
        m42321vf(-7, (BaseException) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m42334vf(BaseException baseException, boolean z) {
        this.f40136t.setFirstDownload(false);
        this.f40132l.set(0L);
        m42312a(baseException, z);
    }

    /* JADX INFO: renamed from: vf */
    public void m42335vf(C9876a c9876a, BaseException baseException, boolean z) {
        this.f40136t.setFirstDownload(false);
        this.f40132l.set(0L);
        this.f40126dt.mo32722y(this.f40136t.getId());
        m42322vf(z ? 10 : 9, baseException, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m42333vf(BaseException baseException) {
        this.f40136t.setFirstDownload(false);
        m42311a(baseException);
    }

    /* JADX INFO: renamed from: a */
    private void m42311a(BaseException baseException) {
        Log.getStackTraceString(new Throwable());
        if (baseException != null && baseException.getCause() != null && (baseException.getCause() instanceof SQLiteFullException)) {
            try {
                this.f40126dt.mo32721w(this.f40136t.getId());
            } catch (SQLiteException e) {
                C8826qa.m41139vf(e);
            }
        } else {
            try {
                try {
                    this.f40126dt.mo32684a(this.f40136t.getId(), this.f40136t.getCurBytes());
                } catch (SQLiteException e2) {
                    C8826qa.m41139vf(e2);
                }
            } catch (SQLiteException unused) {
                this.f40126dt.mo32721w(this.f40136t.getId());
            }
        }
        BaseException baseExceptionM42318t = m42318t(baseException);
        this.f40136t.setFailedException(baseExceptionM42318t);
        m42321vf(baseExceptionM42318t instanceof C8883i ? -2 : -1, baseExceptionM42318t);
        if (C8187vf.m37102vf(this.f40136t.getId()).m37116vf("retry_schedule", 0) > 0) {
            C7601jq.m32755vf().m32771vf(this.f40136t);
        }
    }

    /* JADX INFO: renamed from: t */
    private BaseException m42318t(BaseException baseException) {
        Context contextM42238k;
        if (C8187vf.m37102vf(this.f40136t.getId()).m37116vf("download_failed_check_net", 1) != 1 || !C7703w.m33493g(baseException) || (contextM42238k = C9018t.m42238k()) == null || C7703w.m33510t(contextM42238k)) {
            return baseException;
        }
        return new BaseException(this.f40136t.isOnlyWifi() ? 1013 : 1049, baseException.getErrorMessage());
    }

    /* JADX INFO: renamed from: w */
    public void m42338w() {
        this.f40136t.setFirstDownload(false);
        if (!this.f40136t.isIgnoreDataVerify() && this.f40136t.getCurBytes() != this.f40136t.getTotalBytes()) {
            C8763vf.m40734a(f40123vf, this.f40136t.getErrorBytesLog());
            m42333vf(new C8887w(1027, "current bytes is not equals to total bytes, bytes changed with process : " + this.f40136t.getByteInvalidRetryStatus()));
            return;
        }
        if (this.f40136t.getCurBytes() <= 0) {
            C8763vf.m40734a(f40123vf, this.f40136t.getErrorBytesLog());
            m42333vf(new C8887w(1026, "curBytes is 0, bytes changed with process : " + this.f40136t.getByteInvalidRetryStatus()));
            return;
        }
        if (!this.f40136t.isIgnoreDataVerify() && this.f40136t.getTotalBytes() <= 0) {
            C8763vf.m40734a(f40123vf, this.f40136t.getErrorBytesLog());
            m42333vf(new C8887w(1044, "TotalBytes is 0, bytes changed with process : " + this.f40136t.getByteInvalidRetryStatus()));
            return;
        }
        C8763vf.m40734a(f40123vf, this.f40136t.getName() + " onCompleted start save file as target name");
        InterfaceC9048e monitorDepend = this.f40125cz;
        DownloadTask downloadTask = this.f40137w;
        if (downloadTask != null) {
            monitorDepend = downloadTask.getMonitorDepend();
        }
        C7703w.m33540vf(this.f40136t, monitorDepend, new InterfaceC9075xj() { // from class: com.byazt.mx.w.2
            @Override // com.byazt.p535n.InterfaceC9075xj
            /* JADX INFO: renamed from: vf */
            public void mo42340vf() {
                C9021w.this.m42317l();
            }

            @Override // com.byazt.p535n.InterfaceC9075xj
            /* JADX INFO: renamed from: vf */
            public void mo42341vf(BaseException baseException) {
                String str = C9021w.f40123vf;
                StringBuilder sb = new StringBuilder("saveFileAsTargetName onFailed : ");
                sb.append(baseException != null ? baseException.getErrorMessage() : "");
                C8763vf.m40734a(str, sb.toString());
                C9021w.this.m42333vf(baseException);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m42317l() {
        try {
            C8763vf.m40734a(f40123vf, "saveFileAsTargetName onSuccess");
            try {
                m42316ju();
                this.f40136t.setFirstSuccess(false);
                this.f40136t.setSuccessByCache(false);
                m42321vf(-3, (BaseException) null);
                this.f40126dt.mo32704t(this.f40136t.getId(), this.f40136t.getTotalBytes());
                this.f40126dt.mo32692dt(this.f40136t.getId());
                this.f40126dt.mo32700ju(this.f40136t.getId());
            } catch (BaseException e) {
                m42333vf(e);
            }
        } catch (Throwable th) {
            m42333vf(new BaseException(1008, C7703w.m33469a(th, "onCompleted")));
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m42329mj() throws BaseException {
        if (this.f40124a) {
            m42316ju();
            C8763vf.m40734a(f40123vf, "onCompleteForFileExist");
            this.f40136t.setSuccessByCache(true);
            m42321vf(-3, (BaseException) null);
            this.f40126dt.mo32704t(this.f40136t.getId(), this.f40136t.getTotalBytes());
            this.f40126dt.mo32692dt(this.f40136t.getId());
            this.f40126dt.mo32719vf(this.f40136t);
            this.f40126dt.mo32700ju(this.f40136t.getId());
            return;
        }
        m42316ju();
        C8763vf.m40734a(f40123vf, "onCompleteForFileExist");
        this.f40136t.setSuccessByCache(true);
        m42321vf(-3, (BaseException) null);
        this.f40126dt.mo32704t(this.f40136t.getId(), this.f40136t.getTotalBytes());
        this.f40126dt.mo32692dt(this.f40136t.getId());
        this.f40126dt.mo32700ju(this.f40136t.getId());
    }

    /* JADX INFO: renamed from: vf */
    public void m42336vf(String str) throws BaseException {
        C8763vf.m40734a(f40123vf, "onCompleteForFileExist existTargetFileName is " + str + " but curName is " + this.f40136t.getName());
        if (this.f40124a) {
            C7703w.m33541vf(this.f40136t, str);
            m42316ju();
            this.f40136t.setSuccessByCache(true);
            m42321vf(-3, (BaseException) null);
            this.f40126dt.mo32719vf(this.f40136t);
            return;
        }
        this.f40126dt.mo32719vf(this.f40136t);
        C7703w.m33541vf(this.f40136t, str);
        this.f40136t.setSuccessByCache(true);
        m42316ju();
        m42321vf(-3, (BaseException) null);
    }

    /* JADX INFO: renamed from: ju */
    private void m42316ju() throws BaseException {
        List<InterfaceC9056ju> downloadCompleteHandlers = this.f40137w.getDownloadCompleteHandlers();
        if (downloadCompleteHandlers.isEmpty()) {
            return;
        }
        DownloadInfo downloadInfo = this.f40136t;
        m42321vf(11, (BaseException) null);
        this.f40126dt.mo32719vf(downloadInfo);
        for (InterfaceC9056ju interfaceC9056ju : downloadCompleteHandlers) {
            try {
                if (interfaceC9056ju.mo33456a(downloadInfo)) {
                    interfaceC9056ju.mo33457vf(downloadInfo);
                    this.f40126dt.mo32719vf(downloadInfo);
                }
            } catch (BaseException e) {
                throw e;
            } catch (Throwable th) {
                throw new BaseException(1071, th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m42324vf(long j, boolean z) {
        boolean z2 = false;
        if (this.f40136t.getCurBytes() == this.f40136t.getTotalBytes()) {
            try {
                this.f40126dt.mo32710vf(this.f40136t.getId(), this.f40136t.getCurBytes());
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            return false;
        }
        if (this.f40127fo) {
            this.f40127fo = false;
            this.f40136t.setStatus(4);
        }
        if (this.f40136t.isNeedPostProgress() && z) {
            z2 = true;
        }
        m42322vf(4, (BaseException) null, z2);
        return z;
    }

    /* JADX INFO: renamed from: a */
    private boolean m42313a(long j) {
        boolean z = true;
        if (!this.f40131ju) {
            this.f40131ju = true;
            return true;
        }
        long j2 = j - this.f40139z;
        if (this.f40132l.get() < this.f40133lg && j2 < this.f40129h) {
            z = false;
        }
        if (z) {
            this.f40139z = j;
            this.f40132l.set(0L);
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    private void m42312a(BaseException baseException, boolean z) {
        this.f40126dt.mo32722y(this.f40136t.getId());
        m42321vf(z ? 7 : 5, baseException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42321vf(int i, BaseException baseException) {
        m42322vf(i, baseException, true);
    }

    /* JADX INFO: renamed from: y */
    public void m42339y() {
        this.f40136t.setStatus(8);
        this.f40136t.setAsyncHandleStatus(EnumC11045vf.ASYNC_HANDLE_WAITING);
        AbstractC7608vf abstractC7608vfM42230gn = C9018t.m42230gn();
        if (abstractC7608vfM42230gn != null) {
            abstractC7608vfM42230gn.m32940vf(this.f40136t.getId(), this.f40137w.getHashCodeForSameTask(), 8);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42322vf(int i, BaseException baseException, boolean z) {
        SparseArray<IDownloadListener> sparseArray;
        SparseArray<IDownloadListener> sparseArray2;
        int status = this.f40136t.getStatus();
        if (status == -3 && i == 4) {
            return;
        }
        m42314fo();
        if (i != 4 && DownloadStatus.isRealTimeUploadStatus(i)) {
            this.f40136t.updateRealDownloadTime(false);
            if (DownloadStatus.isTimeUploadStatus(i)) {
                this.f40136t.updateDownloadTime();
            }
        }
        if (!this.f40136t.isAddListenerToSameTask()) {
            C10873vf.m53042vf(this.f40137w, baseException, i);
        }
        if (i == 6) {
            this.f40136t.setStatus(2);
        } else if (i == -6) {
            this.f40136t.setStatus(-3);
        } else {
            this.f40136t.setStatus(i);
        }
        if (status == -3 || status == -1) {
            if (this.f40136t.getRetryDelayStatus() == EnumC11043mj.DELAY_RETRY_DOWNLOADING) {
                this.f40136t.setRetryDelayStatus(EnumC11043mj.DELAY_RETRY_DOWNLOADED);
            }
            if (this.f40136t.getAsyncHandleStatus() == EnumC11045vf.ASYNC_HANDLE_DOWNLOADING) {
                this.f40136t.setAsyncHandleStatus(EnumC11045vf.ASYNC_HANDLE_DOWNLOADED);
            }
            if (this.f40136t.getByteInvalidRetryStatus() == EnumC11040a.BYTE_INVALID_RETRY_STATUS_DOWNLOADING) {
                this.f40136t.setByteInvalidRetryStatus(EnumC11040a.BYTE_INVALID_RETRY_STATUS_DOWNLOADED);
            }
        }
        C7701t.m33460vf(i, this.f40138y, true, this.f40136t, baseException);
        if (i == -4) {
            return;
        }
        if (z && this.f40130i != null && (((sparseArray = this.f40134mj) != null && sparseArray.size() > 0) || ((sparseArray2 = this.f40128g) != null && sparseArray2.size() > 0 && (this.f40136t.canShowNotification() || this.f40136t.isAutoInstallWithoutNotification())))) {
            this.f40130i.obtainMessage(i, this.f40136t.getId(), this.f40137w.getHashCodeForSameTask(), baseException).sendToTarget();
            return;
        }
        AbstractC7608vf abstractC7608vfM42230gn = C9018t.m42230gn();
        if (abstractC7608vfM42230gn != null) {
            abstractC7608vfM42230gn.m32940vf(this.f40136t.getId(), this.f40137w.getHashCodeForSameTask(), i);
        }
    }
}
