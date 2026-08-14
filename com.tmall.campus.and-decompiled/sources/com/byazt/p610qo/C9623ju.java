package com.byazt.p610qo;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p634rp.C9819po;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.byazt.p774xq.C10822vf;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qo.ju */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 3})
public class C9623ju implements InterfaceC9804fj, Function {

    /* JADX INFO: renamed from: a */
    public ThreadPoolExecutor f43222a;

    /* JADX INFO: renamed from: dt */
    public volatile ScheduledExecutorService f43223dt;

    /* JADX INFO: renamed from: i */
    public volatile Handler f43224i;

    /* JADX INFO: renamed from: mj */
    public volatile Handler f43225mj;

    /* JADX INFO: renamed from: t */
    public volatile ThreadPoolExecutor f43226t;

    /* JADX INFO: renamed from: vf */
    public volatile ThreadPoolExecutor f43227vf;

    /* JADX INFO: renamed from: w */
    public volatile Handler f43228w;

    /* JADX INFO: renamed from: y */
    public C10822vf f43229y = new C10822vf();

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case -3:
                ats_setAtsField((SparseArray) sparseArray.get(1));
                return null;
            case -2:
                return ats_getAtsField();
            case -1:
                release();
                return null;
            case 0:
            default:
                return null;
            case 1:
                return getNormalExecutor();
            case 2:
                return getIoExecutor();
            case 3:
                return getFastExecutor();
            case 4:
                return newCachedThreadPool(((Integer) sparseArray.get(1)).intValue(), ((Integer) sparseArray.get(2)).intValue());
            case 5:
                return getIOHandler();
            case 6:
                return getCsjMainHandler();
            case 7:
                return getMainHandler();
            case 8:
                return getAIDLExecutor();
            case 9:
                return getScheduledThreadPool();
            case 10:
                executeFastTask((Runnable) sparseArray.get(1), ((Integer) sparseArray.get(2)).intValue());
                return null;
            case 11:
                executeFastTask((Runnable) sparseArray.get(1));
                return null;
            case 12:
                executeNormalTask((Runnable) sparseArray.get(1));
                return null;
            case 13:
                return obtainHandler((String) sparseArray.get(1));
            case 14:
                Object c9819po = sparseArray.get(1);
                Object obj2 = sparseArray.get(2);
                if (c9819po != null) {
                    c9819po = new C9819po((Function) c9819po);
                }
                return obtainHandler((InterfaceC9804fj.vf) c9819po, (String) obj2);
            case 15:
                recycleHandler((Handler) sparseArray.get(1));
                return null;
            case 16:
                updateSettings((JSONObject) sparseArray.get(1));
                return null;
            case 17:
                postIOTask((Runnable) sparseArray.get(1));
                return null;
        }
    }

    public SparseArray ats_getAtsField() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, this.f43227vf);
        sparseArray.put(2, this.f43222a);
        sparseArray.put(3, this.f43226t);
        sparseArray.put(4, this.f43223dt);
        sparseArray.put(5, this.f43224i);
        sparseArray.put(6, this.f43228w);
        sparseArray.put(7, this.f43225mj);
        return sparseArray;
    }

    public void ats_setAtsField(SparseArray sparseArray) {
        Object obj = sparseArray.get(1);
        if (obj != null) {
            this.f43227vf = (ThreadPoolExecutor) obj;
        }
        Object obj2 = sparseArray.get(2);
        if (obj2 != null) {
            this.f43222a = (ThreadPoolExecutor) obj2;
        }
        Object obj3 = sparseArray.get(3);
        if (obj3 != null) {
            this.f43226t = (ThreadPoolExecutor) obj3;
        }
        Object obj4 = sparseArray.get(4);
        if (obj4 != null) {
            this.f43223dt = (ScheduledExecutorService) obj4;
        }
        Object obj5 = sparseArray.get(5);
        if (obj5 != null) {
            this.f43224i = (Handler) obj5;
        }
        Object obj6 = sparseArray.get(6);
        if (obj6 != null) {
            this.f43228w = (Handler) obj6;
        }
        Object obj7 = sparseArray.get(7);
        if (obj7 != null) {
            this.f43225mj = (Handler) obj7;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService newCachedThreadPool(int i, int i2) {
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService getNormalExecutor() {
        if (this.f43227vf == null) {
            this.f43227vf = C10181g.f45999a.m49690g();
        }
        return this.f43227vf;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService getIoExecutor() {
        return C10181g.f45999a.m49696ju();
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService getFastExecutor() {
        if (this.f43222a == null) {
            this.f43222a = C10181g.f45999a.m49689fo();
        }
        return this.f43222a;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler getIOHandler() {
        if (this.f43225mj == null) {
            synchronized (C9623ju.class) {
                try {
                    if (this.f43225mj == null) {
                        this.f43225mj = this.f43229y.m52883vf("csj_io");
                    }
                } finally {
                }
            }
        }
        return this.f43225mj;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler getCsjMainHandler() {
        if (this.f43224i == null) {
            synchronized (C9623ju.class) {
                try {
                    if (this.f43224i == null) {
                        this.f43224i = this.f43229y.m52883vf("csj_main");
                    }
                } finally {
                }
            }
        }
        return this.f43224i;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler getMainHandler() {
        if (this.f43228w == null) {
            synchronized (C9623ju.class) {
                try {
                    if (this.f43228w == null) {
                        this.f43228w = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return this.f43228w;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ExecutorService getAIDLExecutor() {
        if (this.f43226t == null) {
            this.f43226t = C10181g.f45999a.m49696ju();
        }
        return this.f43226t;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public ScheduledExecutorService getScheduledThreadPool() {
        if (this.f43223dt == null) {
            this.f43223dt = C10181g.f45999a.m49697l();
        }
        return this.f43223dt;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void executeFastTask(Runnable runnable, int i) {
        getFastExecutor().execute(runnable);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void executeFastTask(Runnable runnable) {
        getFastExecutor().execute(runnable);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void executeNormalTask(Runnable runnable) {
        getNormalExecutor().execute(runnable);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler obtainHandler(@Nullable String str) {
        return this.f43229y.m52883vf(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public Handler obtainHandler(InterfaceC9804fj.vf vfVar, @Nullable String str) {
        return this.f43229y.m52884vf(vfVar, str);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void recycleHandler(@NonNull Handler handler) {
        this.f43229y.m52886vf(handler);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void updateSettings(JSONObject jSONObject) {
        C10181g.f45999a.m49709vf(jSONObject);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj
    public void postIOTask(Runnable runnable) {
        getIOHandler().post(runnable);
    }

    public void release() {
        this.f43229y.m52885vf();
    }
}
