package com.byazt.ajc;

import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ajc.C6987a;
import com.byazt.ajc.C6993w;
import com.byazt.eyk.C7724vf;
import com.byazt.gvs.AbstractC8079vf;
import com.byazt.gvs.C8077a;
import com.byazt.gvs.C8078t;
import com.byazt.njz.C9150vf;
import com.byazt.nmf.C9183a;
import com.byazt.nmf.C9185t;
import com.byazt.p403ha.C8097dt;
import com.byazt.p403ha.C8099t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ajc.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 15})
public final class C6991t {

    /* JADX INFO: renamed from: i */
    public static volatile C6991t f28336i;

    /* JADX INFO: renamed from: a */
    public final SparseArray<Map<String, C6987a>> f28337a;

    /* JADX INFO: renamed from: dt */
    public final ExecutorService f28338dt;

    /* JADX INFO: renamed from: fo */
    public final C6987a.a f28339fo;

    /* JADX INFO: renamed from: g */
    public final HashSet<vf> f28340g;

    /* JADX INFO: renamed from: l */
    public volatile boolean f28341l;

    /* JADX INFO: renamed from: mj */
    public volatile C8078t f28342mj;

    /* JADX INFO: renamed from: t */
    public final a<Runnable> f28343t;

    /* JADX INFO: renamed from: vf */
    public volatile int f28344vf = 163840;

    /* JADX INFO: renamed from: w */
    public volatile C9185t f28345w;

    /* JADX INFO: renamed from: y */
    public volatile C8077a f28346y;

    /* JADX INFO: renamed from: z */
    public volatile String f28347z;

    /* JADX INFO: renamed from: vf */
    public void m26853vf(C8078t c8078t) {
        this.f28342mj = c8078t;
    }

    /* JADX INFO: renamed from: vf */
    public void m26854vf(C9185t c9185t) {
        this.f28345w = c9185t;
    }

    /* JADX INFO: renamed from: vf */
    public void m26852vf(int i) {
        if (i > 0) {
            this.f28344vf = i;
        }
        if (C6988dt.f28328i) {
            C8826qa.m41136vf("TAG_PROXY_Preloader", "MaxPreloadSize: ".concat(String.valueOf(i)));
        }
    }

    private C6991t() {
        SparseArray<Map<String, C6987a>> sparseArray = new SparseArray<>(2);
        this.f28337a = sparseArray;
        this.f28340g = new HashSet<>();
        this.f28339fo = new C6987a.a() { // from class: com.byazt.ajc.t.1
            @Override // com.byazt.ajc.C6987a.a
            /* JADX INFO: renamed from: vf */
            public void mo26825vf(C6987a c6987a) {
                int iM26863i = c6987a.m26863i();
                synchronized (C6991t.this.f28337a) {
                    try {
                        Map map = (Map) C6991t.this.f28337a.get(iM26863i);
                        if (map != null) {
                            map.remove(c6987a.f28375y);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C8077a c8077a = C6988dt.f28331vf;
            }
        };
        a<Runnable> aVar = new a<>();
        this.f28343t = aVar;
        ExecutorService executorServiceM26850vf = m26850vf(aVar);
        this.f28338dt = executorServiceM26850vf;
        aVar.m26859vf((ThreadPoolExecutor) executorServiceM26850vf);
        sparseArray.put(0, new HashMap());
        sparseArray.put(1, new HashMap());
    }

    /* JADX INFO: renamed from: vf */
    public static C6991t m26849vf() {
        if (f28336i == null) {
            synchronized (C6991t.class) {
                try {
                    if (f28336i == null) {
                        f28336i = new C6991t();
                    }
                } finally {
                }
            }
        }
        return f28336i;
    }

    /* JADX INFO: renamed from: vf */
    public void m26857vf(boolean z, boolean z2, int i, String str, String... strArr) {
        m26856vf(z, z2, i, str, null, strArr);
    }

    /* JADX INFO: renamed from: vf */
    public void m26856vf(boolean z, boolean z2, int i, String str, Map<String, String> map, String... strArr) {
        ArrayList arrayList;
        C8077a c8077a = C6988dt.f28331vf;
        AbstractC8079vf abstractC8079vf = z ? this.f28346y : this.f28342mj;
        C9185t c9185t = this.f28345w;
        if (abstractC8079vf == null || c9185t == null) {
            if (C6988dt.f28328i) {
                C8826qa.m41125dt("TAG_PROXY_Preloader", "cache or videoProxyDB null in Preloader!!!");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            return;
        }
        int i2 = i <= 0 ? this.f28344vf : i;
        String strM33735vf = z2 ? str : C7724vf.m33735vf(str);
        File fileMo36222dt = abstractC8079vf.mo36222dt(strM33735vf);
        if (fileMo36222dt != null && fileMo36222dt.length() >= i2) {
            if (C6988dt.f28328i) {
                C8826qa.m41136vf("TAG_PROXY_Preloader", "no need preload, file size: " + fileMo36222dt.length() + ", need preload size: " + i2);
                return;
            }
            return;
        }
        synchronized (this.f28337a) {
            try {
                Map<String, C6987a> map2 = this.f28337a.get(z ? 1 : 0);
                if (map2.containsKey(strM33735vf)) {
                    return;
                }
                int i3 = i2;
                vf vfVar = new vf(z, z2, i2, str, map, strArr);
                String str2 = this.f28347z;
                if (str2 != null) {
                    int i4 = C6988dt.f28330t;
                    if (i4 == 3) {
                        synchronized (this.f28340g) {
                            this.f28340g.add(vfVar);
                        }
                        if (C6988dt.f28328i) {
                            C8826qa.m41121a("TAG_PROXY_Preloader", "cancel preload: " + str + ", add to pending queue");
                        }
                        return;
                    }
                    if (i4 == 2) {
                        if (C6988dt.f28328i) {
                            C8826qa.m41121a("TAG_PROXY_Preloader", "cancel preload: ".concat(String.valueOf(str)));
                        }
                        return;
                    } else if (i4 == 1 && this.f28341l == z && str2.equals(strM33735vf)) {
                        if (C6988dt.f28328i) {
                            C8826qa.m41121a("TAG_PROXY_Preloader", "cancel preload: " + str + ", it is playing");
                        }
                        return;
                    }
                }
                List<C6993w.a> listM42935vf = C9150vf.m42935vf(C9150vf.m42936vf(map));
                if (listM42935vf != null) {
                    arrayList = new ArrayList(listM42935vf.size());
                    int size = listM42935vf.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        C6993w.a aVar = listM42935vf.get(i5);
                        if (aVar != null) {
                            arrayList.add(new C6993w.a(aVar.f28382vf, aVar.f28381a));
                        }
                    }
                } else {
                    arrayList = null;
                }
                C6987a c6987aM26835vf = new C6987a.vf().m26830vf(abstractC8079vf).m26831vf(c9185t).m26833vf(str).m26826a(strM33735vf).m26829vf(new C6994y(C9150vf.m42937vf(strArr))).m26834vf((List<C6993w.a>) arrayList).m26827vf(i3).m26828vf(this.f28339fo).m26832vf(vfVar).m26835vf();
                map2.put(strM33735vf, c6987aM26835vf);
                this.f28338dt.execute(c6987aM26835vf);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m26855vf(String str) {
        m26858vf(false, false, str);
    }

    /* JADX INFO: renamed from: vf */
    public void m26858vf(final boolean z, final boolean z2, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C9150vf.m42940vf(new Runnable() { // from class: com.byazt.ajc.t.2
            @Override // java.lang.Runnable
            public void run() {
                C6987a c6987a;
                synchronized (C6991t.this.f28337a) {
                    try {
                        Map map = (Map) C6991t.this.f28337a.get(C9183a.m43244vf(z));
                        if (map != null) {
                            c6987a = (C6987a) map.remove(z2 ? str : C7724vf.m33735vf(str));
                        } else {
                            c6987a = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (c6987a != null) {
                    c6987a.m26866vf();
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m26851a() {
        C9150vf.m42940vf(new Runnable() { // from class: com.byazt.ajc.t.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<C6987a> arrayList = new ArrayList();
                synchronized (C6991t.this.f28337a) {
                    try {
                        int size = C6991t.this.f28337a.size();
                        for (int i = 0; i < size; i++) {
                            Map map = (Map) C6991t.this.f28337a.get(C6991t.this.f28337a.keyAt(i));
                            if (map != null) {
                                arrayList.addAll(map.values());
                                map.clear();
                            }
                        }
                        C6991t.this.f28343t.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (C6987a c6987a : arrayList) {
                    c6987a.m26866vf();
                    if (C6988dt.f28328i) {
                        C8826qa.m41121a("TAG_PROXY_Preloader", "PreloadTask: " + c6987a + ", canceled!!!");
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.ajc.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 77})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public final boolean f28357a;

        /* JADX INFO: renamed from: dt */
        public final String f28358dt;

        /* JADX INFO: renamed from: i */
        public final Map<String, String> f28359i;

        /* JADX INFO: renamed from: t */
        public final int f28360t;

        /* JADX INFO: renamed from: vf */
        public final boolean f28361vf;

        /* JADX INFO: renamed from: w */
        public final String[] f28362w;

        public vf(boolean z, boolean z2, int i, String str, Map<String, String> map, String[] strArr) {
            this.f28361vf = z;
            this.f28357a = z2;
            this.f28360t = i;
            this.f28358dt = str;
            this.f28359i = map;
            this.f28362w = strArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || vf.class != obj.getClass()) {
                return false;
            }
            vf vfVar = (vf) obj;
            if (this.f28361vf == vfVar.f28361vf && this.f28357a == vfVar.f28357a && this.f28360t == vfVar.f28360t) {
                return this.f28358dt.equals(vfVar.f28358dt);
            }
            return false;
        }

        public int hashCode() {
            return ((((((this.f28361vf ? 1 : 0) * 31) + (this.f28357a ? 1 : 0)) * 31) + this.f28360t) * 31) + this.f28358dt.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.byazt.ajc.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 228})
    public static final class a<T> extends LinkedBlockingDeque<T> {

        /* JADX INFO: renamed from: vf */
        public ThreadPoolExecutor f28356vf;

        private a() {
        }

        /* JADX INFO: renamed from: vf */
        public void m26859vf(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                try {
                    if (this.f28356vf != null) {
                        throw new IllegalStateException("You can only call setExecutor() once!");
                    }
                    if (threadPoolExecutor == null) {
                        throw new NullPointerException("executor argument can't be null!");
                    }
                    this.f28356vf = threadPoolExecutor;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T t) {
            synchronized (this) {
                try {
                    int poolSize = this.f28356vf.getPoolSize();
                    int activeCount = this.f28356vf.getActiveCount();
                    int maximumPoolSize = this.f28356vf.getMaximumPoolSize();
                    if (activeCount >= poolSize && poolSize < maximumPoolSize) {
                        if (C6988dt.f28328i) {
                            C8826qa.m41136vf("TAG_PROXY_TT", "create new preloader thread");
                        }
                        return false;
                    }
                    return offerFirst(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static ExecutorService m26850vf(final a<Runnable> aVar) {
        int i;
        int iM42929vf = C9150vf.m42929vf();
        if (iM42929vf > 0) {
            if (iM42929vf > 4) {
                i = 4;
            }
            return new C8097dt(0, i, 60L, TimeUnit.SECONDS, aVar, new ThreadFactory() { // from class: com.byazt.ajc.t.4
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    C8099t c8099t = new C8099t(runnable) { // from class: com.byazt.ajc.t.4.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            try {
                                Process.setThreadPriority(10);
                            } catch (Throwable th) {
                                C8826qa.m41139vf(th);
                            }
                            super.run();
                        }
                    };
                    c8099t.setName("csj_video_preload_" + c8099t.getId());
                    c8099t.setDaemon(true);
                    if (C6988dt.f28328i) {
                        C8826qa.m41136vf("TAG_PROXY_Preloader", "new preload thead: " + c8099t.getName());
                    }
                    return c8099t;
                }
            }, new RejectedExecutionHandler() { // from class: com.byazt.ajc.t.5
                @Override // java.util.concurrent.RejectedExecutionHandler
                public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                    try {
                        aVar.offerFirst(runnable);
                        if (C6988dt.f28328i) {
                            C8826qa.m41136vf("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                        }
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
            });
        }
        iM42929vf = 1;
        i = iM42929vf;
        return new C8097dt(0, i, 60L, TimeUnit.SECONDS, aVar, new ThreadFactory() { // from class: com.byazt.ajc.t.4
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                C8099t c8099t = new C8099t(runnable) { // from class: com.byazt.ajc.t.4.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                        super.run();
                    }
                };
                c8099t.setName("csj_video_preload_" + c8099t.getId());
                c8099t.setDaemon(true);
                if (C6988dt.f28328i) {
                    C8826qa.m41136vf("TAG_PROXY_Preloader", "new preload thead: " + c8099t.getName());
                }
                return c8099t;
            }
        }, new RejectedExecutionHandler() { // from class: com.byazt.ajc.t.5
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    aVar.offerFirst(runnable);
                    if (C6988dt.f28328i) {
                        C8826qa.m41136vf("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }
}
