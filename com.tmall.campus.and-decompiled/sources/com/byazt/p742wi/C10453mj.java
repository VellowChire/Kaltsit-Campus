package com.byazt.p742wi;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wi.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, 120})
public class C10453mj {

    /* JADX INFO: renamed from: a */
    public int f47550a;

    /* JADX INFO: renamed from: dt */
    public Object f47551dt;

    /* JADX INFO: renamed from: i */
    public long f47552i;

    /* JADX INFO: renamed from: t */
    public int f47553t;

    /* JADX INFO: renamed from: vf */
    public int f47554vf;

    /* JADX INFO: renamed from: w */
    public Handler f47555w;

    private C10453mj(int i, int i2, int i3, Object obj, long j, Handler handler) {
        this.f47554vf = i;
        this.f47550a = i2;
        this.f47553t = i3;
        this.f47551dt = obj;
        this.f47552i = j;
        this.f47555w = handler;
    }

    /* JADX INFO: renamed from: vf */
    public static C10453mj m51042vf(Message message) {
        return new C10453mj(message.what, message.arg1, message.arg2, message.obj, m51039a(message), message.getTarget());
    }

    /* JADX INFO: renamed from: vf */
    public static Message m51041vf(Handler handler, C10453mj c10453mj) {
        Handler handler2 = c10453mj.f47555w;
        if (handler2 != null) {
            return handler2.obtainMessage(c10453mj.f47554vf, c10453mj.f47550a, c10453mj.f47553t, c10453mj.f47551dt);
        }
        return handler.obtainMessage(c10453mj.f47554vf, c10453mj.f47550a, c10453mj.f47553t, c10453mj.f47551dt);
    }

    /* JADX INFO: renamed from: vf */
    public static long m51040vf(C10453mj c10453mj) {
        return c10453mj.f47552i;
    }

    /* JADX INFO: renamed from: a */
    private static long m51039a(Message message) {
        if (message == null) {
            return 0L;
        }
        return Math.max(message.getWhen() - SystemClock.uptimeMillis(), 0L);
    }
}
