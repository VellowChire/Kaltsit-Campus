package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.jb */
/* JADX INFO: compiled from: ThreadTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC4048jb implements Runnable {

    /* JADX INFO: renamed from: f */
    a f7491f;

    /* JADX INFO: renamed from: com.amap.api.col.3l.jb$a */
    /* JADX INFO: compiled from: ThreadTask.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5153a(AbstractRunnableC4048jb abstractRunnableC4048jb);

        /* JADX INFO: renamed from: b */
        void mo5154b(AbstractRunnableC4048jb abstractRunnableC4048jb);
    }

    public abstract void runTask();

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        try {
            if (Thread.interrupted()) {
                return;
            }
            runTask();
            if (Thread.interrupted() || (aVar = this.f7491f) == null) {
                return;
            }
            aVar.mo5153a(this);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }

    public final void cancelTask() {
        try {
            a aVar = this.f7491f;
            if (aVar != null) {
                aVar.mo5154b(this);
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "ThreadTask", "cancelTask");
            th.printStackTrace();
        }
    }
}
