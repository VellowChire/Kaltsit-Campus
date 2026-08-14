package com.smartdigimkt.p1327g;

import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.smartdigimkt.p1345j.AbstractC18089c;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.smartdigimkt.g.y */
/* JADX INFO: loaded from: classes6.dex */
public final class C17899y implements InterfaceC17897w {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f66177a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f66178b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final AtomicInteger f66179c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d */
    public final AtomicInteger f66180d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    public final AtomicInteger f66181e = new AtomicInteger(0);

    /* JADX INFO: renamed from: f */
    public final AtomicInteger f66182f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g */
    public final AtomicInteger f66183g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h */
    public final SparseIntArray f66184h = new SparseIntArray();

    /* JADX INFO: renamed from: i */
    public final HandlerThread f66185i;

    /* JADX INFO: renamed from: j */
    public final HandlerC17898x f66186j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C17900z f66187k;

    public C17899y(C17900z c17900z) {
        this.f66187k = c17900z;
        try {
            HandlerThread handlerThread = new HandlerThread("sdm_download_apk");
            this.f66185i = handlerThread;
            handlerThread.start();
            this.f66186j = new HandlerC17898x(this, handlerThread.getLooper());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76863a(int i) {
        C17876c0 c17876c0;
        C17892r c17892r;
        int iAddAndGet = this.f66183g.addAndGet(i);
        int iIncrementAndGet = this.f66179c.incrementAndGet();
        C17900z c17900z = this.f66187k;
        if (iIncrementAndGet != c17900z.f66193e || (c17876c0 = c17900z.f66198j) == null) {
            return;
        }
        c17900z.f66197i = 3;
        c17876c0.m76843a(3);
        C17900z c17900z2 = this.f66187k;
        C17876c0 c17876c02 = c17900z2.f66198j;
        long j = iAddAndGet;
        long j2 = c17900z2.f66194f;
        int i2 = c17900z2.f66193e;
        C17878d0 c17878d0 = c17876c02.f66093a;
        C17892r c17892r2 = c17878d0.f66083a;
        if (c17892r2 != null) {
            if (c17892r2.f66131A <= 0) {
                c17878d0.f66097e = System.currentTimeMillis();
                C17878d0 c17878d02 = c17876c02.f66093a;
                c17878d02.f66083a.f66131A = c17878d02.f66097e;
            }
            C17878d0 c17878d03 = c17876c02.f66093a;
            C17892r c17892r3 = c17878d03.f66083a;
            c17892r3.f66145h = j2;
            c17892r3.f66161x = i2;
            c17892r3.f66163z = c17878d03.f66095c.f66192d;
        }
        C17878d0 c17878d04 = c17876c02.f66093a;
        InterfaceC17871a interfaceC17871a = c17878d04.f66096d;
        if (interfaceC17871a != null) {
            interfaceC17871a.mo76799a(c17878d04.f66083a, j, j2);
        }
        C17878d0 c17878d05 = c17876c02.f66093a;
        C17889o c17889o = c17878d05.f66098f;
        if (c17889o == null || (c17892r = c17878d05.f66083a) == null) {
            return;
        }
        try {
            c17889o.m76853a(c17892r.f66139b, (int) j2, c17878d05.f66095c.f66192d);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76866b() {
        try {
            HandlerC17898x handlerC17898x = this.f66186j;
            if (handlerC17898x != null) {
                handlerC17898x.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = this.f66185i;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76864a(int i, int i2, long j) {
        HandlerC17898x handlerC17898x;
        synchronized (this.f66184h) {
            this.f66184h.put(i, (int) (((long) i2) + j));
        }
        if (this.f66180d.get() == 1 || this.f66180d.incrementAndGet() != 1 || (handlerC17898x = this.f66186j) == null) {
            return;
        }
        this.f66186j.sendMessageDelayed(handlerC17898x.obtainMessage(100), 500L);
    }

    /* JADX INFO: renamed from: a */
    public final void m76862a() {
        String str;
        int iIncrementAndGet = this.f66181e.incrementAndGet();
        C17900z c17900z = this.f66187k;
        int i = c17900z.f66193e;
        if (iIncrementAndGet == i) {
            String str2 = c17900z.f66191c;
            try {
                File file = new File(str2);
                if (!file.exists()) {
                    file.createNewFile();
                } else {
                    file.delete();
                    file.createNewFile();
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                for (int i2 = 0; i2 < i; i2++) {
                    this.f66187k.getClass();
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(AbstractC18089c.m77177a(i2, str2)));
                    byte[] bArr = new byte[1048576];
                    while (true) {
                        int i3 = bufferedInputStream.read(bArr);
                        if (i3 != -1) {
                            bufferedOutputStream.write(bArr, 0, i3);
                        }
                    }
                    bufferedInputStream.close();
                }
                bufferedOutputStream.close();
                str = "";
            } catch (Throwable th) {
                th.getMessage();
                str = "mergeFiles() >>> failed: " + th.getMessage();
            }
            if (this.f66187k.f66198j != null) {
                if (TextUtils.isEmpty(str)) {
                    C17900z c17900z2 = this.f66187k;
                    c17900z2.f66197i = 6;
                    c17900z2.f66198j.m76843a(6);
                    C17900z c17900z3 = this.f66187k;
                    int i4 = c17900z3.f66193e;
                    String str3 = c17900z3.f66191c;
                    for (int i5 = 0; i5 < i4; i5++) {
                        this.f66187k.getClass();
                        File file2 = new File(AbstractC18089c.m77177a(i5, str3));
                        if (file2.exists()) {
                            file2.delete();
                        }
                    }
                    C17876c0 c17876c0 = this.f66187k.f66198j;
                    c17876c0.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C17878d0 c17878d0 = c17876c0.f66093a;
                    long j = jCurrentTimeMillis - c17878d0.f66097e;
                    C17892r c17892r = c17878d0.f66083a;
                    if (c17892r != null) {
                        c17892r.f66132B = jCurrentTimeMillis;
                        c17892r.f66146i = j;
                    }
                    InterfaceC17871a interfaceC17871a = c17878d0.f66096d;
                    if (interfaceC17871a != null) {
                        interfaceC17871a.mo76798a(c17892r, j);
                    }
                } else {
                    C17900z c17900z4 = this.f66187k;
                    c17900z4.f66197i = 7;
                    c17900z4.f66198j.m76843a(7);
                    this.f66187k.f66198j.m76844a(3, str);
                }
            }
            m76866b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76865a(int i, String str) {
        if (this.f66182f.incrementAndGet() == 1) {
            C17900z c17900z = this.f66187k;
            c17900z.f66197i = 7;
            c17900z.m76869a(i, str);
            m76866b();
        }
    }
}
