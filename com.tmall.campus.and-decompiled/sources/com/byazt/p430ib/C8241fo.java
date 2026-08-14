package com.byazt.p430ib;

import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.bdp.C7163dt;
import com.byazt.bdp.C7165mj;
import com.byazt.bdp.C7166t;
import com.byazt.p403ha.C8097dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p771xl.C10744i;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ib.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 88})
public final class C8241fo {

    /* JADX INFO: renamed from: dt */
    public static final Executor f36028dt = new C8097dt(0, Integer.MAX_VALUE, 20, TimeUnit.SECONDS, new SynchronousQueue(), C9649t.m46155vf("OkHttp ConnectionPool", true));

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ boolean f36029t = true;

    /* JADX INFO: renamed from: a */
    public boolean f36030a;

    /* JADX INFO: renamed from: fo */
    public final Deque<C7166t> f36031fo;

    /* JADX INFO: renamed from: g */
    public final Runnable f36032g;

    /* JADX INFO: renamed from: i */
    public int f36033i;

    /* JADX INFO: renamed from: mj */
    public List<String> f36034mj;

    /* JADX INFO: renamed from: vf */
    public final C7163dt f36035vf;

    /* JADX INFO: renamed from: w */
    public long f36036w;

    /* JADX INFO: renamed from: y */
    public long f36037y;

    public C8241fo() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public C8241fo(int i, long j, TimeUnit timeUnit) {
        this.f36032g = new Runnable() { // from class: com.byazt.ib.fo.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long jM37421vf = C8241fo.this.m37421vf(System.nanoTime());
                    if (jM37421vf == -1) {
                        return;
                    }
                    if (jM37421vf > 0) {
                        long j2 = jM37421vf / C11367C.MICROS_PER_SECOND;
                        long j3 = jM37421vf - (C11367C.MICROS_PER_SECOND * j2);
                        synchronized (C8241fo.this) {
                            try {
                                C8241fo.this.wait(j2, (int) j3);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            }
        };
        this.f36031fo = new ArrayDeque();
        this.f36035vf = new C7163dt();
        this.f36033i = i;
        this.f36036w = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: ".concat(String.valueOf(j)));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m37424vf(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.containsKey("max_idle_cnt")) {
                    int i = bundle.getInt("max_idle_cnt");
                    if (i <= 5) {
                        i = this.f36033i;
                    }
                    this.f36033i = i;
                }
                if (bundle.containsKey("max_idle_time")) {
                    long j = bundle.getLong("max_idle_time");
                    this.f36036w = j > 5 ? TimeUnit.MINUTES.toNanos(j) : this.f36036w;
                }
                if (bundle.containsKey("white_hosts") && bundle.containsKey("white_extra_idle_time")) {
                    this.f36034mj = bundle.getStringArrayList("white_hosts");
                    long j2 = bundle.getLong("white_extra_idle_time");
                    this.f36037y = j2 > 0 ? TimeUnit.MINUTES.toNanos(j2) : 0L;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7166t m37422vf(C8261vf c8261vf, C7165mj c7165mj, C8252n c8252n) {
        if (!f36029t && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (C7166t c7166t : this.f36031fo) {
            if (c7166t.m29341vf(c8261vf, c8252n)) {
                if (c7165mj != null) {
                    c7165mj.m29321vf(c7166t, true);
                }
                return c7166t;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public Socket m37423vf(C8261vf c8261vf, C7165mj c7165mj) {
        if (!f36029t && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (C7166t c7166t : this.f36031fo) {
            if (c7166t.m29341vf(c8261vf, null) && c7166t.m29333i() && c7166t != c7165mj.m29314a()) {
                return c7165mj.m29320vf(c7166t);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m37425vf(C7166t c7166t) {
        if (!f36029t && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.f36030a) {
            this.f36030a = true;
            f36028dt.execute(this.f36032g);
        }
        this.f36031fo.add(c7166t);
    }

    /* JADX INFO: renamed from: a */
    public boolean m37420a(C7166t c7166t) {
        if (!f36029t && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (c7166t.f29897vf || this.f36033i == 0) {
            this.f36031fo.remove(c7166t);
            return true;
        }
        notifyAll();
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public long m37421vf(long j) {
        try {
            synchronized (this) {
                try {
                    C7166t c7166t = null;
                    long j2 = Long.MIN_VALUE;
                    int i = 0;
                    int i2 = 0;
                    for (C7166t c7166t2 : this.f36031fo) {
                        if (m37419vf(c7166t2, j) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j3 = j - c7166t2.f29891i;
                            C7166t c7166t3 = c7166t;
                            if (this.f36037y > 0 && m37418t(c7166t2)) {
                                j3 -= this.f36037y;
                            }
                            if (j3 > j2) {
                                c7166t = c7166t2;
                                j2 = j3;
                            } else {
                                c7166t = c7166t3;
                            }
                        }
                    }
                    C7166t c7166t4 = c7166t;
                    long j4 = this.f36036w;
                    if (j2 < j4 && i <= this.f36033i) {
                        if (i > 0) {
                            return j4 - j2;
                        }
                        if (i2 > 0) {
                            return j4;
                        }
                        this.f36030a = false;
                        C8826qa.m41136vf("ConnectionPool", "cleanup: ");
                        return -1L;
                    }
                    this.f36031fo.remove(c7166t4);
                    C9649t.m46158vf(c7166t4.m29334t());
                    return 0L;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (OutOfMemoryError unused) {
            return this.f36036w;
        }
    }

    /* JADX INFO: renamed from: vf */
    private int m37419vf(C7166t c7166t, long j) {
        List<Reference<C7165mj>> list = c7166t.f29887dt;
        int i = 0;
        while (i < list.size()) {
            Reference<C7165mj> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                C10744i.m52748a().mo52759vf("A connection to " + c7166t.mo29336vf().m37522vf().m37649vf() + " was leaked. Did you forget to close a response body?", ((C7165mj.vf) reference).f29885vf);
                list.remove(i);
                c7166t.f29897vf = true;
                if (list.isEmpty()) {
                    c7166t.f29891i = j - this.f36036w;
                    return 0;
                }
            }
        }
        return list.size();
    }

    /* JADX INFO: renamed from: t */
    private boolean m37418t(C7166t c7166t) {
        try {
            List<String> list = this.f36034mj;
            if (list != null && !list.isEmpty() && c7166t.mo29336vf() != null && c7166t.mo29336vf().m37522vf() != null && c7166t.mo29336vf().m37522vf().m37649vf() != null && c7166t.mo29336vf().m37522vf().m37649vf().m37615mj() != null) {
                String strM37615mj = c7166t.mo29336vf().m37522vf().m37649vf().m37615mj();
                if (!TextUtils.isEmpty(strM37615mj)) {
                    if (this.f36034mj.contains(strM37615mj)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
