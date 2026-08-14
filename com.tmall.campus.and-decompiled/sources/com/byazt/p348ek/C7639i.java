package com.byazt.p348ek;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Printer;
import android.util.SparseArray;
import com.byazt.aze.C7132fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ek.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, 73})
public class C7639i implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public static C7639i f32552a;

    /* JADX INFO: renamed from: fo */
    public static final Printer f32553fo = new Printer() { // from class: com.byazt.ek.i.1
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.startsWith(">>>>> Dispatching")) {
                C7639i.m33099vf().m33106vf(str);
            } else if (str.startsWith("<<<<< Finished")) {
                C7639i.m33099vf().m33103a(str);
            }
            if (C7639i.f32554vf == null || C7639i.f32554vf == C7639i.f32553fo) {
                return;
            }
            C7639i.f32554vf.println(str);
        }
    };

    /* JADX INFO: renamed from: vf */
    public static Printer f32554vf;

    /* JADX INFO: renamed from: i */
    public long f32557i;

    /* JADX INFO: renamed from: l */
    public boolean f32558l;

    /* JADX INFO: renamed from: w */
    public long f32561w;

    /* JADX INFO: renamed from: dt */
    public int f32555dt = 0;

    /* JADX INFO: renamed from: mj */
    public final SparseArray<List<Runnable>> f32559mj = new SparseArray<>();

    /* JADX INFO: renamed from: y */
    public final List<Printer> f32562y = new LinkedList();

    /* JADX INFO: renamed from: g */
    public final List<Printer> f32556g = new LinkedList();

    /* JADX INFO: renamed from: z */
    public boolean f32563z = false;

    /* JADX INFO: renamed from: t */
    public Handler f32560t = new Handler(C7640mj.m33108vf().getLooper(), this);

    private C7639i() {
        m33102a();
    }

    /* JADX INFO: renamed from: vf */
    public static C7639i m33099vf() {
        if (f32552a == null) {
            synchronized (C7639i.class) {
                try {
                    if (f32552a == null) {
                        f32552a = new C7639i();
                    }
                } finally {
                }
            }
        }
        return f32552a;
    }

    /* JADX INFO: renamed from: a */
    public void m33102a() {
        if (this.f32563z) {
            return;
        }
        this.f32563z = true;
        Printer printerM33097i = m33097i();
        f32554vf = printerM33097i;
        Printer printer = f32553fo;
        if (printerM33097i == printer) {
            f32554vf = null;
        }
        Looper.getMainLooper().setMessageLogging(printer);
    }

    /* JADX INFO: renamed from: i */
    private Printer m33097i() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception e) {
            C7132fo.m29143a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m33104vf(long j, Runnable runnable) {
        m33105vf(j, runnable, 1, 0L);
    }

    /* JADX INFO: renamed from: vf */
    public void m33105vf(long j, Runnable runnable, int i, long j2) {
        if (j < 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) j;
            List<Runnable> linkedList = this.f32559mj.get(i3);
            if (linkedList == null) {
                synchronized (this.f32559mj) {
                    try {
                        linkedList = this.f32559mj.get(i3);
                        if (linkedList == null) {
                            linkedList = new LinkedList<>();
                            this.f32559mj.put(i3, linkedList);
                        }
                    } finally {
                    }
                }
            }
            linkedList.add(runnable);
            j += j2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m33106vf(String str) {
        if (!this.f32558l) {
            C7643w.m33120vf(32L);
            this.f32558l = true;
        }
        this.f32557i = SystemClock.uptimeMillis();
        try {
            m33101vf(this.f32562y, str);
            this.f32560t.sendEmptyMessage(0);
        } catch (Exception e) {
            C7132fo.m29146vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33103a(String str) {
        this.f32561w = SystemClock.uptimeMillis();
        try {
            this.f32560t.removeMessages(2);
            m33101vf(this.f32556g, str);
            this.f32560t.sendEmptyMessage(1);
        } catch (Exception e) {
            C7132fo.m29143a(e);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f32560t.hasMessages(0)) {
            return true;
        }
        int i = message.what;
        if (i == 0) {
            this.f32555dt = 0;
            if (this.f32559mj.size() != 0 && this.f32559mj.keyAt(0) == 0) {
                m33100vf(this.f32559mj.valueAt(0));
                this.f32555dt++;
            }
        } else {
            if (i == 1) {
                this.f32560t.removeMessages(2);
                if (this.f32559mj.size() != 0) {
                    SparseArray<List<Runnable>> sparseArray = this.f32559mj;
                    if (sparseArray.keyAt(sparseArray.size() - 1) == 0) {
                        m33100vf(this.f32559mj.get(Integer.MAX_VALUE));
                    }
                }
                return true;
            }
            if (i == 2) {
                m33100vf(this.f32559mj.valueAt(this.f32555dt));
                this.f32555dt++;
            }
        }
        if (this.f32555dt >= this.f32559mj.size()) {
            return true;
        }
        long jKeyAt = this.f32559mj.keyAt(this.f32555dt);
        if (jKeyAt != 2147483647L) {
            this.f32560t.sendEmptyMessageAtTime(2, this.f32557i + jKeyAt);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static void m33100vf(List<? extends Runnable> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<? extends Runnable> it = list.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        } catch (Exception e) {
            C7132fo.m29146vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m33101vf(List<? extends Printer> list, String str) {
        if (list != null) {
            if (!list.isEmpty()) {
                try {
                    Iterator<? extends Printer> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().println(str);
                    }
                } catch (Exception e) {
                    C7132fo.m29146vf(e);
                }
            }
        }
    }
}
