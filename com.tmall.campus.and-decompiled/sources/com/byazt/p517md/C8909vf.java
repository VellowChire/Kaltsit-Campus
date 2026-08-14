package com.byazt.p517md;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: renamed from: com.byazt.md.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VIDEO_INFO_CODE, 16})
public class C8909vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C8909vf f39482vf;

    /* JADX INFO: renamed from: a */
    public long f39483a;

    /* JADX INFO: renamed from: dt */
    public final Queue<Long> f39484dt = new LinkedList();

    /* JADX INFO: renamed from: t */
    public long f39485t;

    private C8909vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8909vf m41608vf() {
        if (f39482vf == null) {
            synchronized (C8909vf.class) {
                try {
                    if (f39482vf == null) {
                        f39482vf = new C8909vf();
                    }
                } finally {
                }
            }
        }
        return f39482vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m41610vf(long j, long j2) {
        synchronized (C8909vf.class) {
            try {
                if (this.f39483a != j || this.f39485t != j2) {
                    this.f39483a = j;
                    this.f39485t = j2;
                    this.f39484dt.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41609a() {
        synchronized (C8909vf.class) {
            try {
                if (this.f39483a > 0 && this.f39485t > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.f39484dt.size() >= this.f39483a) {
                        while (this.f39484dt.size() > this.f39483a) {
                            this.f39484dt.poll();
                        }
                        if (Math.abs(jCurrentTimeMillis - this.f39484dt.peek().longValue()) <= this.f39485t) {
                            return true;
                        }
                        this.f39484dt.poll();
                        this.f39484dt.offer(Long.valueOf(jCurrentTimeMillis));
                    } else {
                        this.f39484dt.offer(Long.valueOf(jCurrentTimeMillis));
                    }
                    return false;
                }
                return false;
            } finally {
            }
        }
    }
}
