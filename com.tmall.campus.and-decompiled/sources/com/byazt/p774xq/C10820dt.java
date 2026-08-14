package com.byazt.p774xq;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p774xq.InterfaceC10821t;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.byazt.xq.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1228, 71})
public class C10820dt<T extends InterfaceC10821t> {

    /* JADX INFO: renamed from: a */
    public BlockingQueue<T> f49318a = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: vf */
    public int f49319vf;

    /* JADX INFO: renamed from: vf */
    public static C10820dt m52877vf(int i) {
        return new C10820dt(i);
    }

    private C10820dt(int i) {
        this.f49319vf = i;
    }

    /* JADX INFO: renamed from: vf */
    public T m52879vf() {
        return this.f49318a.poll();
    }

    /* JADX INFO: renamed from: a */
    public int m52878a() {
        return this.f49318a.size();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m52880vf(T t) {
        if (t == null) {
            return false;
        }
        t.mo52875vf();
        if (this.f49318a.size() >= this.f49319vf) {
            return false;
        }
        return this.f49318a.offer(t);
    }
}
