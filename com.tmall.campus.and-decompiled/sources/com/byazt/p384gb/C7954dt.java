package com.byazt.p384gb;

import android.util.SparseArray;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p403ha.C8097dt;
import com.byazt.p425hx.C8187vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.gb.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 988, 71})
public class C7954dt {

    /* JADX INFO: renamed from: vf */
    public static ExecutorService f34262vf = new C8097dt(2, 2, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC7958vf("Download_OP_Thread"));

    /* JADX INFO: renamed from: t */
    public int f34264t = 0;

    /* JADX INFO: renamed from: a */
    public volatile SparseArray<RunnableC7957t> f34263a = new SparseArray<>();

    /* JADX INFO: renamed from: vf */
    public static void m35411vf(Runnable runnable) {
        f34262vf.execute(runnable);
    }

    /* JADX INFO: renamed from: vf */
    public void m35417vf(RunnableC7957t runnableC7957t) {
        runnableC7957t.m35499w();
        synchronized (C7954dt.class) {
            try {
                int i = this.f34264t;
                if (i >= 500) {
                    m35409a();
                    this.f34264t = 0;
                } else {
                    this.f34264t = i + 1;
                }
                this.f34263a.put(runnableC7957t.m35484i(), runnableC7957t);
            } finally {
            }
        }
        DownloadTask downloadTaskM35486t = runnableC7957t.m35486t();
        try {
            ExecutorService executorServiceM42252qa = C9018t.m42252qa();
            if (downloadTaskM35486t != null && downloadTaskM35486t.getDownloadInfo() != null) {
                if ("mime_type_plg".equals(downloadTaskM35486t.getDownloadInfo().getMimeType()) && C8187vf.m37100t().m37116vf("divide_plugin", 1) == 1) {
                    downloadTaskM35486t.getDownloadInfo().safePutToDBJsonData("executor_group", 3);
                }
                int executorGroup = downloadTaskM35486t.getDownloadInfo().getExecutorGroup();
                if (executorGroup == 3) {
                    executorServiceM42252qa = C9018t.m42231h();
                } else if (executorGroup == 4) {
                    executorServiceM42252qa = C9018t.m42240lg();
                }
            }
            if (executorServiceM42252qa != null) {
                if (C8187vf.m37102vf(runnableC7957t.m35484i()).m37111a("pause_with_interrupt", false)) {
                    runnableC7957t.m35497vf(executorServiceM42252qa.submit(runnableC7957t));
                    return;
                } else {
                    executorServiceM42252qa.execute(runnableC7957t);
                    return;
                }
            }
            C10873vf.m53040vf(downloadTaskM35486t.getMonitorDepend(), downloadTaskM35486t.getDownloadInfo(), new BaseException(1003, "execute failed cpu thread executor service is null"), downloadTaskM35486t.getDownloadInfo() != null ? downloadTaskM35486t.getDownloadInfo().getStatus() : 0);
        } catch (Exception e) {
            if (downloadTaskM35486t != null) {
                C10873vf.m53040vf(downloadTaskM35486t.getMonitorDepend(), downloadTaskM35486t.getDownloadInfo(), new BaseException(1003, C7703w.m33469a(e, "DownloadThreadPoolExecute")), downloadTaskM35486t.getDownloadInfo() != null ? downloadTaskM35486t.getDownloadInfo().getStatus() : 0);
            }
            C8826qa.m41139vf(e);
        } catch (OutOfMemoryError e2) {
            if (downloadTaskM35486t != null) {
                C10873vf.m53040vf(downloadTaskM35486t.getMonitorDepend(), downloadTaskM35486t.getDownloadInfo(), new BaseException(1003, "execute OOM"), downloadTaskM35486t.getDownloadInfo() != null ? downloadTaskM35486t.getDownloadInfo().getStatus() : 0);
            }
            C8826qa.m41139vf(e2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35409a() {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.f34263a.size(); i++) {
                int iKeyAt = this.f34263a.keyAt(i);
                if (!this.f34263a.get(iKeyAt).m35483dt()) {
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    Integer num = (Integer) arrayList.get(i2);
                    if (num != null) {
                        this.f34263a.remove(num.intValue());
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35413a(RunnableC7957t runnableC7957t) {
        if (runnableC7957t == null) {
            return;
        }
        synchronized (C7954dt.class) {
            try {
                if (C7702vf.m33461vf(524288)) {
                    int iIndexOfValue = this.f34263a.indexOfValue(runnableC7957t);
                    if (iIndexOfValue >= 0) {
                        this.f34263a.removeAt(iIndexOfValue);
                    }
                } else {
                    this.f34263a.remove(runnableC7957t.m35484i());
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35418vf(int i) {
        synchronized (C7954dt.class) {
            try {
                boolean z = false;
                if (this.f34263a != null && this.f34263a.size() > 0) {
                    RunnableC7957t runnableC7957t = this.f34263a.get(i);
                    if (runnableC7957t != null && runnableC7957t.m35483dt()) {
                        z = true;
                    }
                    return z;
                }
                return false;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public RunnableC7957t m35412a(int i) {
        synchronized (C7954dt.class) {
            try {
                m35409a();
                RunnableC7957t runnableC7957t = this.f34263a.get(i);
                if (runnableC7957t == null) {
                    return null;
                }
                runnableC7957t.m35480a();
                m35410t(runnableC7957t);
                this.f34263a.remove(i);
                return runnableC7957t;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m35414t(int i) {
        synchronized (C7954dt.class) {
            try {
                m35409a();
                RunnableC7957t runnableC7957t = this.f34263a.get(i);
                if (runnableC7957t != null) {
                    runnableC7957t.m35491vf();
                    m35410t(runnableC7957t);
                    this.f34263a.remove(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m35410t(RunnableC7957t runnableC7957t) {
        Future futureM35485mj;
        if (runnableC7957t == null) {
            return;
        }
        try {
            ExecutorService executorServiceM42252qa = C9018t.m42252qa();
            DownloadTask downloadTaskM35486t = runnableC7957t.m35486t();
            if (downloadTaskM35486t != null && downloadTaskM35486t.getDownloadInfo() != null) {
                int executorGroup = downloadTaskM35486t.getDownloadInfo().getExecutorGroup();
                if (executorGroup == 3) {
                    executorServiceM42252qa = C9018t.m42231h();
                } else if (executorGroup == 4) {
                    executorServiceM42252qa = C9018t.m42240lg();
                }
            }
            if (executorServiceM42252qa == null || !(executorServiceM42252qa instanceof ThreadPoolExecutor)) {
                return;
            }
            ((ThreadPoolExecutor) executorServiceM42252qa).remove(runnableC7957t);
            if (!C8187vf.m37102vf(runnableC7957t.m35484i()).m37111a("pause_with_interrupt", false) || (futureM35485mj = runnableC7957t.m35485mj()) == null) {
                return;
            }
            futureM35485mj.cancel(true);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public List<Integer> m35415vf() {
        ArrayList arrayList;
        synchronized (C7954dt.class) {
            try {
                m35409a();
                arrayList = new ArrayList();
                for (int i = 0; i < this.f34263a.size(); i++) {
                    RunnableC7957t runnableC7957t = this.f34263a.get(this.f34263a.keyAt(i));
                    if (runnableC7957t != null) {
                        arrayList.add(Integer.valueOf(runnableC7957t.m35484i()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m35416vf(int i, long j) {
        this.f34263a.get(i);
    }
}
