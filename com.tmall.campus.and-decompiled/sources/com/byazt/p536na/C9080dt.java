package com.byazt.p536na;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.byazt.p303cj.C7362a;
import com.byazt.p303cj.C7367g;
import com.byazt.p303cj.C7381y;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p600qa.C9553l;
import com.byazt.p600qa.C9554mj;
import com.byazt.p600qa.C9559z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p742wi.AbstractC10455vf;
import com.byazt.p742wi.C10448a;
import com.byazt.p742wi.C10451g;
import com.byazt.p742wi.C10453mj;
import com.byazt.p825zv.C11213vf;
import com.byazt.p825zv.Collector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.na.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 465, 71})
public class C9080dt implements Handler.Callback, Comparator<AbstractC10455vf> {

    /* JADX INFO: renamed from: a */
    public static C9080dt f40229a;

    /* JADX INFO: renamed from: ju */
    public static long f40230ju;

    /* JADX INFO: renamed from: dt */
    public C7381y f40231dt;

    /* JADX INFO: renamed from: fo */
    public C9559z f40232fo;

    /* JADX INFO: renamed from: g */
    public C9082mj f40233g;

    /* JADX INFO: renamed from: l */
    public C9085w f40236l;

    /* JADX INFO: renamed from: mj */
    public C7367g f40238mj;

    /* JADX INFO: renamed from: t */
    public C9084vf f40239t;

    /* JADX INFO: renamed from: vf */
    public Application f40240vf;

    /* JADX INFO: renamed from: w */
    public C10448a f40241w;

    /* JADX INFO: renamed from: y */
    public Handler f40242y;

    /* JADX INFO: renamed from: z */
    public Handler f40243z;

    /* JADX INFO: renamed from: i */
    public final ArrayList<AbstractC10455vf> f40235i = new ArrayList<>(32);

    /* JADX INFO: renamed from: h */
    public CopyOnWriteArrayList<Message> f40234h = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: lg */
    public CopyOnWriteArrayList<C10453mj> f40237lg = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: vf */
    public static void m42572vf() {
        if (f40229a != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - f40230ju) > 10000) {
                f40230ju = jCurrentTimeMillis;
                f40229a.m42575vf((String[]) null, true);
            }
        }
    }

    private C9080dt() {
    }

    public Context getContext() {
        return this.f40240vf;
    }

    /* JADX INFO: renamed from: a */
    public C10448a m42578a() {
        return this.f40241w;
    }

    /* JADX INFO: renamed from: t */
    public C7381y m42583t() {
        return this.f40231dt;
    }

    /* JADX INFO: renamed from: dt */
    public C7367g m42579dt() {
        return this.f40238mj;
    }

    /* JADX INFO: renamed from: i */
    public static C9080dt m42570i() {
        if (f40229a == null) {
            synchronized (C9080dt.class) {
                try {
                    if (f40229a == null) {
                        f40229a = new C9080dt();
                    }
                } finally {
                }
            }
        }
        return f40229a;
    }

    /* JADX INFO: renamed from: w */
    public C9082mj m42586w() {
        return this.f40233g;
    }

    /* JADX INFO: renamed from: mj */
    public C9559z m42582mj() {
        if (this.f40232fo == null) {
            C9559z c9559zM39865fo = this.f40231dt.m31101oi().m39865fo();
            this.f40232fo = c9559zM39865fo;
            if (c9559zM39865fo == null) {
                this.f40232fo = C9553l.m45817vf(0);
            }
        }
        return this.f40232fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m42585vf(Application application, C7381y c7381y, C7367g c7367g, C11213vf c11213vf) {
        this.f40240vf = application;
        this.f40241w = new C10448a(this);
        this.f40231dt = c7381y;
        this.f40238mj = c7367g;
        this.f40233g = new C9082mj(this.f40238mj, this.f40231dt);
        this.f40240vf.registerActivityLifecycleCallbacks(c11213vf);
        Looper looperM45804vf = C9552ju.m45804vf(c7381y);
        if (looperM45804vf == null) {
            HandlerThread handlerThread = new HandlerThread("bd_tracker_w");
            handlerThread.start();
            looperM45804vf = handlerThread.getLooper();
        }
        Handler handler = new Handler(looperM45804vf, this);
        this.f40243z = handler;
        handler.sendEmptyMessage(1);
        C9554mj.m45818vf(c7381y.m31087g() != 0);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            int i = message.what;
            if (i == 1) {
                C9549fo.f42877vf = this.f40231dt.m31080cp();
                if (this.f40238mj.m31068w()) {
                    if (this.f40231dt.m31081cz()) {
                        Looper looperM45793a = C9552ju.m45793a(this.f40231dt);
                        if (looperM45793a == null) {
                            HandlerThread handlerThread = new HandlerThread("bd_tracker_n");
                            handlerThread.start();
                            looperM45793a = handlerThread.getLooper();
                        }
                        Handler handler = new Handler(looperM45793a, this);
                        this.f40242y = handler;
                        handler.sendEmptyMessage(2);
                        if (this.f40235i.size() > 0) {
                            this.f40243z.removeMessages(4);
                            this.f40243z.sendEmptyMessageDelayed(4, 1000L);
                        }
                        C9549fo.m45784dt("net|worker start", null);
                    }
                } else {
                    this.f40243z.removeMessages(1);
                    this.f40243z.sendEmptyMessageDelayed(1, 1000L);
                }
                C7362a.m31041vf();
            } else if (i == 2) {
                ArrayList<AbstractC9079a> arrayList = new ArrayList(4);
                arrayList.add(new C9081i(this));
                arrayList.add(new C9083t(this));
                C9085w c9085w = new C9085w(this);
                this.f40236l = c9085w;
                arrayList.add(c9085w);
                for (AbstractC9079a abstractC9079a : arrayList) {
                    if (abstractC9079a instanceof C9085w) {
                        this.f40236l.m42599vf(C9552ju.m45813vf());
                    }
                    long jM42565mj = abstractC9079a.m42565mj();
                    if (jM42565mj < 864000000) {
                        int i2 = (int) jM42565mj;
                        Message messageObtainMessage = this.f40243z.obtainMessage(6, i2, i2, abstractC9079a);
                        this.f40234h.add(messageObtainMessage);
                        this.f40242y.sendMessageDelayed(messageObtainMessage, jM42565mj);
                    }
                }
                this.f40236l.m42599vf(true);
                m42577z();
            } else if (i == 4) {
                m42575vf((String[]) null, false);
            } else if (i == 5) {
                m42575vf((String[]) message.obj, false);
            } else if (i == 6) {
                AbstractC9079a abstractC9079a2 = (AbstractC9079a) message.obj;
                try {
                    this.f40234h.remove(message);
                } catch (Exception unused) {
                }
                if (!abstractC9079a2.m42568w()) {
                    long jM42565mj2 = abstractC9079a2.m42565mj();
                    if (jM42565mj2 < 864000000 && !m42576vf(this.f40234h, abstractC9079a2)) {
                        int i3 = (int) jM42565mj2;
                        Message messageObtainMessage2 = this.f40243z.obtainMessage(6, i3, i3, abstractC9079a2);
                        this.f40234h.add(messageObtainMessage2);
                        this.f40242y.sendMessageDelayed(messageObtainMessage2, jM42565mj2);
                    }
                    m42577z();
                }
                this.f40236l.m42599vf(true);
            } else if (i == 7) {
                synchronized (this.f40235i) {
                    this.f40235i.add(C9082mj.m42589i());
                }
                m42575vf((String[]) null, false);
            } else if (i == 89) {
                C7367g c7367g = this.f40238mj;
                if (c7367g != null) {
                    c7367g.m31058i();
                }
            } else {
                C9549fo.m45783a((Throwable) null);
            }
        } catch (Throwable th) {
            C9549fo.m45786vf("engine:" + th.getMessage());
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m42576vf(List<Message> list, AbstractC9079a abstractC9079a) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).obj == abstractC9079a) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private void m42577z() {
        if (this.f40231dt.m31102ot()) {
            if (this.f40239t == null) {
                C9084vf c9084vf = new C9084vf(this);
                this.f40239t = c9084vf;
                Message messageObtainMessage = this.f40242y.obtainMessage(6, c9084vf);
                this.f40234h.add(messageObtainMessage);
                messageObtainMessage.sendToTarget();
                return;
            }
            return;
        }
        C9084vf c9084vf2 = this.f40239t;
        if (c9084vf2 != null) {
            c9084vf2.m42564i();
            this.f40239t = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42575vf(String[] strArr, boolean z) {
        ArrayList<AbstractC10455vf> arrayList;
        synchronized (this.f40235i) {
            arrayList = (ArrayList) this.f40235i.clone();
            this.f40235i.clear();
        }
        int i = 0;
        if (strArr != null) {
            arrayList.ensureCapacity(arrayList.size() + strArr.length);
            for (String str : strArr) {
                arrayList.add(AbstractC10455vf.m51044vf(str));
            }
        }
        boolean zM31116vf = this.f40231dt.m31116vf(arrayList);
        if (arrayList.size() > 0) {
            if (this.f40231dt.m31081cz()) {
                if (zM31116vf || arrayList.size() > 100) {
                    Collections.sort(arrayList, this);
                    ArrayList<AbstractC10455vf> arrayList2 = new ArrayList<>(arrayList.size());
                    boolean zM42597vf = false;
                    boolean zM42591vf = false;
                    for (AbstractC10455vf abstractC10455vf : arrayList) {
                        zM42597vf |= this.f40233g.m42597vf(abstractC10455vf, arrayList2);
                        if (abstractC10455vf instanceof C10451g) {
                            zM42591vf = C9082mj.m42591vf(abstractC10455vf);
                            i = 1;
                        }
                    }
                    this.f40241w.m51022vf(arrayList2);
                    if (i != 0) {
                        if (zM42591vf) {
                            this.f40243z.removeMessages(7);
                        } else if (!C9552ju.m45796a() && C9552ju.m45813vf()) {
                            this.f40243z.sendEmptyMessageDelayed(7, this.f40231dt.m31103p());
                        }
                    }
                    if (zM42597vf || z) {
                        m42571l();
                        return;
                    }
                    return;
                }
                synchronized (this.f40235i) {
                    this.f40235i.addAll(arrayList);
                }
                return;
            }
            Intent intent = new Intent(this.f40240vf, (Class<?>) Collector.class);
            int size = arrayList.size();
            String[] strArr2 = new String[size];
            int length = 0;
            while (i < size) {
                String string = arrayList.get(i).m51046i().toString();
                strArr2[i] = string;
                length += string.length();
                i++;
            }
            if (length >= 307200) {
                C9549fo.m45783a((Throwable) null);
            }
            intent.putExtra("EMBED_K_DATA", strArr2);
            try {
                this.f40240vf.sendBroadcast(intent);
            } catch (Exception e) {
                C9549fo.m45783a(e);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m42571l() {
        if (C9549fo.f42876a) {
            C9549fo.m45787vf("packAndSend once, " + this.f40233g.m42596vf() + ", hadUI:" + this.f40233g.m42593a(), null);
        }
        C9085w c9085w = this.f40236l;
        if (c9085w != null) {
            c9085w.m42569y();
        }
        if (this.f40242y != null) {
            this.f40236l.m42599vf(C9552ju.m45813vf());
            Message messageObtainMessage = this.f40243z.obtainMessage(6, this.f40236l);
            this.f40234h.add(messageObtainMessage);
            this.f40242y.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42573vf(AbstractC10455vf abstractC10455vf) {
        int size;
        Handler handler;
        C9080dt c9080dt = f40229a;
        if (c9080dt == null) {
            C9549fo.m45782a("Init comes First!", null);
            C7362a.m31042vf(abstractC10455vf);
            return;
        }
        if (abstractC10455vf.f47563a == 0) {
            C9549fo.m45783a((Throwable) null);
        }
        synchronized (c9080dt.f40235i) {
            size = c9080dt.f40235i.size();
            c9080dt.f40235i.add(abstractC10455vf);
        }
        if (size % 10 != 0 || (handler = c9080dt.f40243z) == null) {
            return;
        }
        handler.removeMessages(4);
        c9080dt.f40243z.sendEmptyMessageDelayed(4, size == 0 ? 500L : 250L);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42574vf(String[] strArr) {
        C9080dt c9080dt = f40229a;
        if (c9080dt == null) {
            C9549fo.m45783a(new RuntimeException("Init comes First!"));
            return;
        }
        Handler handler = c9080dt.f40243z;
        if (handler != null) {
            handler.removeMessages(4);
            c9080dt.f40243z.obtainMessage(5, strArr).sendToTarget();
        }
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compare(AbstractC10455vf abstractC10455vf, AbstractC10455vf abstractC10455vf2) {
        long j = abstractC10455vf.f47563a - abstractC10455vf2.f47563a;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: y */
    public void m42587y() {
        Handler handler = this.f40243z;
        if (handler == null || handler.hasMessages(89)) {
            return;
        }
        this.f40243z.sendEmptyMessage(89);
    }

    /* JADX INFO: renamed from: g */
    public void m42581g() {
        if (this.f40242y.hasMessages(6)) {
            int size = this.f40234h.size();
            for (int i = 0; i < size; i++) {
                this.f40237lg.add(C10453mj.m51042vf(this.f40234h.get(i)));
            }
            this.f40234h.clear();
            this.f40242y.removeMessages(6);
        }
    }

    /* JADX INFO: renamed from: fo */
    public void m42580fo() {
        if (this.f40242y == null || this.f40237lg.isEmpty()) {
            return;
        }
        int size = this.f40237lg.size();
        for (int i = 0; i < size; i++) {
            try {
                C10453mj c10453mj = this.f40237lg.get(i);
                Message messageM51041vf = C10453mj.m51041vf(this.f40242y, c10453mj);
                long jM51040vf = C10453mj.m51040vf(c10453mj);
                if (messageM51041vf.what == 6) {
                    this.f40234h.add(messageM51041vf);
                    this.f40242y.sendMessageDelayed(messageM51041vf, jM51040vf);
                }
            } catch (Exception unused) {
            }
        }
        this.f40237lg.clear();
    }
}
