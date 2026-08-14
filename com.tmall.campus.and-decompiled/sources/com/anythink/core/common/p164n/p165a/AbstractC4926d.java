package com.anythink.core.common.p164n.p165a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.anythink.core.common.n.a.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4926d implements InterfaceC4931i {

    /* JADX INFO: renamed from: a */
    protected final long f15411a;

    /* JADX INFO: renamed from: b */
    protected final int f15412b;

    /* JADX INFO: renamed from: e */
    private final int f15413e;

    /* JADX INFO: renamed from: f */
    private final String f15414f;

    /* JADX INFO: renamed from: a */
    public abstract C4927e mo11831a(a aVar, String str, String str2, int i);

    private AbstractC4926d(String str) {
        this(str, (byte) 0);
    }

    private AbstractC4926d(String str, byte b) {
        this(str, 53, 500L);
    }

    public AbstractC4926d(String str, int i, long j) {
        this(str, i, j, 1);
    }

    public AbstractC4926d(String str, int i, long j, int i2) {
        this.f15414f = str;
        this.f15412b = i;
        this.f15411a = j <= 0 ? 500L : j;
        this.f15413e = i2;
    }

    @Override // com.anythink.core.common.p164n.p165a.InterfaceC4931i
    /* JADX INFO: renamed from: a */
    public final C4934l[] mo11833a(C4930h c4930h) {
        String str = c4930h.f15438a;
        int i = this.f15413e;
        if (TextUtils.isEmpty(this.f15414f)) {
            throw new IllegalArgumentException("server can not empty");
        }
        if (str != null && !str.isEmpty()) {
            List<C4934l> listM11849a = mo11831a(new a(), this.f15414f, str, i).m11849a();
            if (listM11849a == null || listM11849a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (C4934l c4934l : listM11849a) {
                if (c4934l.m11869a() || c4934l.f15468h == 5 || c4934l.m11870b() || c4934l.f15468h == this.f15413e) {
                    arrayList.add(c4934l);
                }
            }
            return (C4934l[]) arrayList.toArray(new C4934l[0]);
        }
        throw new IllegalArgumentException("host can not empty");
    }

    @Override // com.anythink.core.common.p164n.p165a.InterfaceC4931i
    /* JADX INFO: renamed from: a */
    public final C4928f mo11832a() {
        return new C4928f(this.f15414f, this.f15412b, this.f15411a);
    }

    /* JADX INFO: renamed from: a */
    private C4927e m11829a(String str) {
        int i = this.f15413e;
        if (TextUtils.isEmpty(this.f15414f)) {
            throw new IllegalArgumentException("server can not empty");
        }
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("host can not empty");
        }
        return mo11831a(new a(), this.f15414f, str, i);
    }

    /* JADX INFO: renamed from: a */
    private C4927e m11830a(String str, int i) {
        if (TextUtils.isEmpty(this.f15414f)) {
            throw new IllegalArgumentException("server can not empty");
        }
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("host can not empty");
        }
        return mo11831a(new a(), this.f15414f, str, i);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.a.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        Queue<Runnable> f15415a = new ConcurrentLinkedQueue();

        /* JADX INFO: renamed from: a */
        private void m11835a(Runnable runnable) {
            this.f15415a.add(runnable);
        }

        /* JADX INFO: renamed from: a */
        private void m11834a() {
            for (Runnable runnable : this.f15415a) {
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }
}
