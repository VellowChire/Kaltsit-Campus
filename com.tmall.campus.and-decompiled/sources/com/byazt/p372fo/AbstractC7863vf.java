package com.byazt.p372fo;

import com.byazt.jce.RunnableC8505t;
import com.byazt.p403ha.C8100vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.fo.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 88, 16})
public abstract class AbstractC7863vf extends ThreadPoolExecutor {
    /* JADX INFO: renamed from: a */
    public int mo34664a() {
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo34666vf() {
        return false;
    }

    public AbstractC7863vf(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        this(i, i2, j, timeUnit, blockingQueue, threadFactory, C8100vf.f35007vf);
    }

    public AbstractC7863vf(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }

    /* JADX INFO: renamed from: vf */
    private void m34670vf(Runnable runnable) {
        RunnableC8505t runnableC8505t;
        try {
            if (runnable instanceof RunnableC8505t) {
                runnableC8505t = (RunnableC8505t) runnable;
            } else {
                runnableC8505t = new RunnableC8505t(runnable);
            }
            runnableC8505t.m38946a();
            C10181g c10181g = C10181g.f45999a;
            if (c10181g.m49692h() && (getCorePoolSize() <= getActiveCount() || getQueue().size() > 0)) {
                C8826qa.m41121a("BaseThreadPool", "crashing drop task :".concat(String.valueOf(runnable)));
                runnableC8505t.m38952vf(3);
                c10181g.m49697l().submit(runnableC8505t);
                return;
            }
            runnableC8505t.m38952vf(mo34664a());
            super.execute(runnableC8505t);
        } catch (InternalError e) {
            C8826qa.m41128t("BaseThreadPool", AtomString.ATOM_InternalError, e);
        } catch (OutOfMemoryError e2) {
            if (C10181g.f45999a.m49681a()) {
                C10181g.f46000dt = false;
            }
            mo34665vf(runnable, e2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void mo34665vf(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        RunnableC8505t.f37462a = true;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m34670vf(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int i) {
        try {
            super.setCorePoolSize(i);
        } catch (Exception e) {
            C8826qa.m41136vf("BaseThreadPool", e.getMessage());
        } catch (OutOfMemoryError e2) {
            mo34665vf(null, e2);
        }
    }
}
