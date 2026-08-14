package com.huawei.hmf.tasks.p846a;

import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.huawei.hmf.tasks.a.e */
/* JADX INFO: loaded from: classes4.dex */
final class C12470e<TResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TResult> {

    /* JADX INFO: renamed from: a */
    private final Object f52860a = new Object();

    /* JADX INFO: renamed from: b */
    private final int f52861b;

    /* JADX INFO: renamed from: c */
    private final C12474i<Void> f52862c;

    /* JADX INFO: renamed from: d */
    private int f52863d;

    /* JADX INFO: renamed from: e */
    private Exception f52864e;

    /* JADX INFO: renamed from: f */
    private boolean f52865f;

    public C12470e(int i, C12474i<Void> c12474i) {
        this.f52861b = i;
        this.f52862c = c12474i;
    }

    /* JADX INFO: renamed from: a */
    private void m56171a() {
        if (this.f52863d >= this.f52861b) {
            if (this.f52864e != null) {
                this.f52862c.m56181a(new ExecutionException("a task failed", this.f52864e));
            } else if (this.f52865f) {
                this.f52862c.m56183a();
            } else {
                this.f52862c.m56182a((Void) null);
            }
        }
    }

    @Override // com.huawei.hmf.tasks.OnCanceledListener
    public final void onCanceled() {
        synchronized (this.f52860a) {
            this.f52863d++;
            this.f52865f = true;
            m56171a();
        }
    }

    @Override // com.huawei.hmf.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        synchronized (this.f52860a) {
            this.f52863d++;
            this.f52864e = exc;
            m56171a();
        }
    }

    @Override // com.huawei.hmf.tasks.OnSuccessListener
    public final void onSuccess(TResult tresult) {
        synchronized (this.f52860a) {
            this.f52863d++;
            m56171a();
        }
    }
}
