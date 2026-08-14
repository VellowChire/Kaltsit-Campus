package com.byazt.p432ie;

import android.content.SharedPreferences;
import android.util.SparseArray;
import com.byazt.p295cb.C7321l;
import com.byazt.p340e.C7596dt;
import com.byazt.p384gb.ThreadFactoryC7958vf;
import com.byazt.p403ha.C8097dt;
import com.byazt.p403ha.C8098i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p533my.C9031ju;
import com.byazt.p610qo.C9628w;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ie.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, 73})
public class C8273i {

    /* JADX INFO: renamed from: a */
    public ExecutorService f36372a;

    /* JADX INFO: renamed from: dt */
    public ExecutorService f36373dt;

    /* JADX INFO: renamed from: t */
    public ScheduledExecutorService f36374t;

    /* JADX INFO: renamed from: vf */
    public ExecutorService f36375vf;

    /* JADX INFO: renamed from: com.byazt.ie.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 894, 304})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C8273i f36377vf = new C8273i();
    }

    /* JADX INFO: renamed from: vf */
    public static C8273i m37763vf() {
        return vf.f36377vf;
    }

    private C8273i() {
    }

    /* JADX INFO: renamed from: vf */
    public void m37771vf(Runnable runnable) {
        m37773vf(runnable, false);
    }

    /* JADX INFO: renamed from: a */
    public void m37765a(Runnable runnable) {
        m37766a(runnable, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m37773vf(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !C9031ju.m42391a()) {
            runnable.run();
        } else {
            m37764a().execute(runnable);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m37770t(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        m37768i().execute(runnable);
    }

    /* JADX INFO: renamed from: a */
    public void m37766a(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !C9031ju.m42391a()) {
            runnable.run();
        } else {
            m37769t().execute(runnable);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37772vf(Runnable runnable, long j) {
        try {
            m37767dt().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public ExecutorService m37764a() {
        if (this.f36375vf == null) {
            synchronized (C8273i.class) {
                try {
                    if (this.f36375vf == null) {
                        this.f36375vf = new C8097dt(0, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC7958vf(C8271fo.class.getName() + "-CPUThreadPool"));
                    }
                } finally {
                }
            }
        }
        return this.f36375vf;
    }

    /* JADX INFO: renamed from: t */
    public ExecutorService m37769t() {
        if (this.f36372a == null) {
            synchronized (C8273i.class) {
                try {
                    if (this.f36372a == null) {
                        this.f36372a = new C8097dt(0, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC7958vf(C8271fo.class.getName() + "-IOThreadPool"));
                    }
                } finally {
                }
            }
        }
        return this.f36372a;
    }

    /* JADX INFO: renamed from: dt */
    public ScheduledExecutorService m37767dt() {
        if (this.f36374t == null) {
            synchronized (C8273i.class) {
                try {
                    if (this.f36374t == null) {
                        this.f36374t = new C8098i(0, new ThreadFactoryC7958vf(C8271fo.class.getName() + "-ScheduledThreadPool"));
                    }
                } finally {
                }
            }
        }
        return this.f36374t;
    }

    /* JADX INFO: renamed from: i */
    public ExecutorService m37768i() {
        if (this.f36373dt == null) {
            synchronized (C8273i.class) {
                try {
                    if (this.f36373dt == null) {
                        this.f36373dt = new C8097dt(5, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC7958vf(C8271fo.class.getName() + "-InstallFinishCheckCPUThreadPool"));
                    }
                } finally {
                }
            }
        }
        return this.f36373dt;
    }

    /* JADX INFO: renamed from: w */
    public void m37774w() {
        m37771vf(new Runnable() { // from class: com.byazt.ie.i.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C8273i.class) {
                    try {
                        String[] strArr = {"sp_ad_download_event", "sp_download_finish_cache", "sp_delay_operation_info", "sp_ttdownloader_md5", "sp_name_installed_app", "misc_config", "sp_ad_install_back_dialog", "sp_ttdownloader_clean", "sp_order_download", "sp_a_b_c", "sp_ah_config", "sp_download_info", "sp_appdownloader"};
                        for (int i = 0; i < 13; i++) {
                            SharedPreferences kVStore = C9628w.getKVStore(C7321l.getContext(), strArr[i], 0);
                            if (kVStore != null) {
                                kVStore.edit().clear().apply();
                            }
                        }
                        InterfaceC9007fo interfaceC9007foM42251pw = C9018t.m42251pw();
                        if (!(interfaceC9007foM42251pw instanceof C7596dt)) {
                            return;
                        }
                        SparseArray<DownloadInfo> sparseArrayM32953vf = ((C7596dt) interfaceC9007foM42251pw).m32708vf().m32953vf();
                        for (int size = sparseArrayM32953vf.size() - 1; size >= 0; size--) {
                            DownloadInfo downloadInfo = sparseArrayM32953vf.get(sparseArrayM32953vf.keyAt(size));
                            if (downloadInfo != null) {
                                Downloader.getInstance(C7321l.getContext()).clearDownloadData(downloadInfo.getId());
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }
}
