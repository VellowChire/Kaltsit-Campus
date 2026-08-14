package com.amap.api.col.p094s;

/* JADX INFO: renamed from: com.amap.api.col.s.et */
/* JADX INFO: compiled from: ThreadTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC4243et implements Runnable {

    /* JADX INFO: renamed from: e */
    public a f8971e;

    /* JADX INFO: renamed from: com.amap.api.col.s.et$a */
    /* JADX INFO: compiled from: ThreadTask.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo6582a(AbstractRunnableC4243et abstractRunnableC4243et);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo5975a();

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        try {
            if (Thread.interrupted()) {
                return;
            }
            mo5975a();
            if (Thread.interrupted() || (aVar = this.f8971e) == null) {
                return;
            }
            aVar.mo6582a(this);
        } catch (Throwable th) {
            C4198da.m6321c(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }
}
