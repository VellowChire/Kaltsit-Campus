package com.nirvana.tools.requestqueue;

import com.nirvana.tools.core.ExecutorManager;
import com.nirvana.tools.requestqueue.Response;
import com.nirvana.tools.requestqueue.strategy.CallbackStrategy;
import com.nirvana.tools.requestqueue.strategy.ThreadStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RunnableScheduledFuture;

/* JADX INFO: loaded from: classes6.dex */
final class RequestHandler<T extends Response> {

    /* JADX INFO: renamed from: a */
    List<Callback<T>> f62217a = new ArrayList();

    /* JADX INFO: renamed from: b */
    RequestHandler<T>.RunnableC17045a f62218b;

    /* JADX INFO: renamed from: c */
    Request<T> f62219c;

    /* JADX INFO: renamed from: d */
    private DoneAction f62220d;

    /* JADX INFO: renamed from: com.nirvana.tools.requestqueue.RequestHandler$4 */
    public static /* synthetic */ class C170444 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f62228a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f62229b;

        static {
            int[] iArr = new int[CallbackStrategy.values().length];
            f62229b = iArr;
            try {
                iArr[CallbackStrategy.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62229b[CallbackStrategy.COVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ThreadStrategy.values().length];
            f62228a = iArr2;
            try {
                iArr2[ThreadStrategy.THREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62228a[ThreadStrategy.THREAD_MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62228a[ThreadStrategy.SAME_WITH_CALLABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface DoneAction {
        void run(RequestHandler requestHandler);
    }

    /* JADX INFO: renamed from: com.nirvana.tools.requestqueue.RequestHandler$a */
    public class RunnableC17045a implements Runnable {

        /* JADX INFO: renamed from: d */
        private Runnable f62233d;

        /* JADX INFO: renamed from: c */
        private volatile boolean f62232c = false;

        /* JADX INFO: renamed from: a */
        RunnableScheduledFuture<?> f62230a = null;

        public RunnableC17045a(Runnable runnable) {
            this.f62233d = runnable;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m73401a() {
            try {
                if (this.f62233d != null) {
                    ExecutorManager.getInstance().removeFromMain(this.f62233d);
                }
                if (this.f62230a != null) {
                    ExecutorManager.getInstance().removeFromThread(this.f62230a);
                }
                this.f62232c = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f62232c) {
                return;
            }
            try {
                T tCall = RequestHandler.this.f62219c.getAction().call();
                if (this.f62232c) {
                    return;
                }
                RequestHandler.this.m73400a(tCall);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public RequestHandler(Request<T> request, DoneAction doneAction) {
        this.f62219c = request;
        this.f62220d = doneAction;
    }

    /* JADX INFO: renamed from: a */
    public final void m73398a() {
        if (this.f62218b == null) {
            Runnable runnable = new Runnable() { // from class: com.nirvana.tools.requestqueue.RequestHandler.3
                @Override // java.lang.Runnable
                public final void run() {
                    RequestHandler.this.m73400a(RequestHandler.this.f62219c.getAction().onTimeout());
                }
            };
            this.f62218b = new RunnableC17045a(runnable);
            int i = C170444.f62228a[this.f62219c.getThreadStrategy().ordinal()];
            if (i == 1) {
                ExecutorManager.getInstance().scheduleFuture(this.f62218b);
                this.f62218b.f62230a = ExecutorManager.getInstance().scheduleFutureDelay(runnable, this.f62219c.getTimeout());
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("Request Callable ThreadStrategy Illegal");
                }
                ExecutorManager.getInstance().postMain(this.f62218b);
                ExecutorManager.getInstance().postMain(runnable, this.f62219c.getTimeout());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0001, B:13:0x003c, B:15:0x0044, B:8:0x0024, B:9:0x002f, B:12:0x0035), top: B:20:0x0001 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m73399a(Request<T> request) {
        List<Callback<T>> list;
        Callback<T> callback;
        try {
            request.getCallback().setExpiredTime(request.getTimeout() + System.currentTimeMillis());
            int i = C170444.f62229b[request.getCallbackStrategy().ordinal()];
            if (i == 1) {
                list = this.f62217a;
                callback = request.getCallback();
            } else if (i == 2) {
                this.f62217a.clear();
                list = this.f62217a;
                callback = request.getCallback();
            } else if (this.f62217a.isEmpty()) {
                this.f62217a.add(request.getCallback());
            }
            list.add(callback);
            if (this.f62217a.isEmpty()) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m73400a(final T t) {
        try {
            if (this.f62217a.size() > 0) {
                ArrayList arrayList = new ArrayList(this.f62217a.size());
                Iterator<Callback<T>> it = this.f62217a.iterator();
                long j = 0;
                while (it.hasNext()) {
                    final Callback<T> next = it.next();
                    if (t.isTimeout()) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - next.getExpiredTime();
                        if (jCurrentTimeMillis > next.getThreshold()) {
                            if (j > jCurrentTimeMillis) {
                                j = jCurrentTimeMillis;
                            }
                        }
                    }
                    int i = C170444.f62228a[next.getThreadStrategy().ordinal()];
                    if (i == 1) {
                        ExecutorManager.getInstance().scheduleFuture(new Runnable() { // from class: com.nirvana.tools.requestqueue.RequestHandler.1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                next.onResult(t);
                            }
                        });
                    } else if (i == 2) {
                        ExecutorManager.getInstance().postMain(new Runnable() { // from class: com.nirvana.tools.requestqueue.RequestHandler.2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                next.onResult(t);
                            }
                        });
                    } else if (i == 3) {
                        arrayList.add(next);
                    }
                    it.remove();
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Callback) it2.next()).onResult(t);
                }
                arrayList.clear();
                if (this.f62217a.isEmpty()) {
                    DoneAction doneAction = this.f62220d;
                    if (doneAction != null) {
                        doneAction.run(this);
                    }
                } else {
                    Request<T> request = this.f62219c;
                    if (request != null) {
                        request.setTimeout(j);
                    }
                    m73398a();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
