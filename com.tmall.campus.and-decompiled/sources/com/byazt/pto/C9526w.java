package com.byazt.pto;

import android.os.Handler;
import com.byazt.p254ad.C6961a;
import com.byazt.p254ad.C6962t;
import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7875fo;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7879t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p530mv.C8996a;
import com.byazt.p530mv.C8998vf;
import com.byazt.p655sk.AbstractRunnableC9942a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p755wv.C10558a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pto.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 240, 80})
public class C9526w {

    /* JADX INFO: renamed from: i */
    public final InterfaceC7877i f42783i;

    /* JADX INFO: renamed from: t */
    public C9524t f42784t;

    /* JADX INFO: renamed from: w */
    public final C10558a f42786w;

    /* JADX INFO: renamed from: dt */
    public volatile long f42782dt = 0;

    /* JADX INFO: renamed from: vf */
    public final AtomicInteger f42785vf = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f42781a = new AtomicInteger(0);

    public C9526w(InterfaceC7877i interfaceC7877i, C10558a c10558a) {
        this.f42783i = interfaceC7877i;
        this.f42786w = c10558a;
    }

    /* JADX INFO: renamed from: vf */
    public void m45663vf(List<InterfaceC7873a> list, String str, int i, Object obj) {
        this.f42784t = this.f42786w.m51605dt();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6963vf.m26568vf(list, i, str, this.f42783i);
        if (this.f42783i.mo34786fo() != null) {
            m45661vf(list, jCurrentTimeMillis, obj, i);
        } else {
            C6963vf.m26571vf(list, str);
            m45660vf(list, jCurrentTimeMillis, i, obj);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45660vf(final List<InterfaceC7873a> list, final long j, final int i, final Object obj) {
        InterfaceC7874dt interfaceC7874dtMo34785dt = this.f42783i.mo34785dt();
        if (interfaceC7874dtMo34785dt != null) {
            Executor executorMo34764g = interfaceC7874dtMo34785dt.mo34764g();
            if (list.get(0).mo34748i() == 1) {
                executorMo34764g = interfaceC7874dtMo34785dt.mo34778y();
            }
            if (executorMo34764g == null) {
                return;
            }
            this.f42781a.incrementAndGet();
            executorMo34764g.execute(new AbstractRunnableC9942a("csj_log_upload") { // from class: com.byazt.pto.w.1
                @Override // java.lang.Runnable
                public void run() {
                    C9526w.this.m45653a(list, j, i, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45653a(List<InterfaceC7873a> list, long j, int i, Object obj) {
        C9521a c9521aMo31339vf;
        try {
            InterfaceC7873a interfaceC7873a = list.get(0);
            C6961a.m26520vf(C10558a.f48140vf.m30932s(), 1, this.f42783i);
            if (interfaceC7873a.mo34745dt() == 0) {
                c9521aMo31339vf = C8996a.m42090i().mo31338vf(list);
                m45656vf(c9521aMo31339vf, list);
                if (c9521aMo31339vf != null) {
                    C6963vf.m26572vf(list, c9521aMo31339vf.f42752dt, this.f42783i);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<InterfaceC7873a> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().mo34749mj());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e) {
                    C6962t.m26527t("_error", "json exception:" + e.getMessage(), this.f42783i);
                }
                c9521aMo31339vf = C8996a.m42090i().mo31339vf(jSONObject);
            }
            C9521a c9521a = c9521aMo31339vf;
            this.f42781a.decrementAndGet();
            m45657vf(c9521a, list, j, obj, i);
        } catch (Throwable th) {
            C6962t.m26527t("_error", "inner exception:" + th.getMessage(), this.f42783i);
            C6961a.m26520vf(C10558a.f48140vf.m30933t(), 1, this.f42783i);
            this.f42781a.decrementAndGet();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45656vf(C9521a c9521a, List<InterfaceC7873a> list) {
        if (c9521a == null || !c9521a.f42755vf) {
            return;
        }
        List<InterfaceC7879t> listM42108vf = C8998vf.m42108vf();
        if (list == null || listM42108vf == null || listM42108vf.size() == 0) {
            return;
        }
        for (InterfaceC7873a interfaceC7873a : list) {
            if (interfaceC7873a.mo34748i() == 1) {
                String strM26562vf = C6963vf.m26562vf(interfaceC7873a, this.f42783i);
                String strM26578w = C6963vf.m26578w(interfaceC7873a, this.f42783i);
                for (InterfaceC7879t interfaceC7879t : listM42108vf) {
                    if (interfaceC7879t != null) {
                        interfaceC7879t.mo34809vf(strM26562vf, strM26578w);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45661vf(List<InterfaceC7873a> list, final long j, final Object obj, final int i) {
        this.f42781a.incrementAndGet();
        C6961a.m26520vf(C10558a.f48140vf.m30932s(), 1, this.f42783i);
        try {
            this.f42783i.mo34786fo().mo34858vf(list, new InterfaceC7875fo() { // from class: com.byazt.pto.w.2
                @Override // com.byazt.p376ft.InterfaceC7875fo
                /* JADX INFO: renamed from: vf */
                public void mo34780vf(List<C9525vf> list2) {
                    try {
                        C9526w.this.f42781a.decrementAndGet();
                        if (list2 == null || list2.size() == 0) {
                            return;
                        }
                        int size = list2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            C9525vf c9525vf = list2.get(i2);
                            if (c9525vf != null) {
                                C9526w.this.m45657vf(c9525vf.m45652vf(), c9525vf.m45651a(), j, obj, i);
                            }
                        }
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                }
            });
        } catch (Exception e) {
            C6962t.m26527t("_error", "outer exception：" + e.getMessage(), this.f42783i);
            C6961a.m26520vf(C10558a.f48140vf.m30933t(), 1, this.f42783i);
            this.f42781a.decrementAndGet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45657vf(C9521a c9521a, List<InterfaceC7873a> list, long j, Object obj, int i) {
        if (i == 78) {
            return;
        }
        if (c9521a != null) {
            int i2 = c9521a.f42751a;
            if (c9521a.f42753i) {
                i2 = -1;
            } else if (i2 < 0) {
                i2 = -2;
            }
            if (i2 == 510 || i2 == 511) {
                i2 = -2;
            }
            int i3 = (c9521a.f42755vf || ((i2 < 500 || i2 >= 509) && i2 <= 513)) ? i2 : -2;
            if (list != null) {
                list.size();
                this.f42781a.get();
            }
            m45654vf(i3, list, j, obj, i, c9521a);
            return;
        }
        m45654vf(-1, list, j, obj, i, (C9521a) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x000e, B:9:0x002d, B:37:0x00c9, B:38:0x00cc, B:22:0x0048, B:24:0x0050, B:26:0x005d, B:28:0x006a, B:29:0x0074, B:31:0x007c, B:32:0x008b, B:34:0x0097, B:35:0x00be, B:40:0x00ce), top: B:44:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m45654vf(int i, List<InterfaceC7873a> list, long j, Object obj, int i2, C9521a c9521a) {
        C9524t c9524t = this.f42784t;
        synchronized (obj) {
            try {
                if (list == null || c9524t == null) {
                    return;
                }
                Handler handlerM45645a = c9524t.m45645a();
                C6963vf.m26565vf(i, list, j, this.f42783i, c9521a, c9524t.m45647vf().mo47080vf(i, list, i2));
                InterfaceC7874dt interfaceC7874dtMo34785dt = this.f42783i.mo34785dt();
                if (interfaceC7874dtMo34785dt != null) {
                    interfaceC7874dtMo34785dt.mo34768l();
                }
                if (i == -2) {
                    if (interfaceC7874dtMo34785dt != null) {
                        C6962t.m26527t("_error", "net is available:" + interfaceC7874dtMo34785dt.mo34776vf(this.f42783i.getContext()) + " code:" + i, this.f42783i);
                    }
                    this.f42786w.m51607vf(2);
                    m45655vf(handlerM45645a, list, c9524t);
                } else if (i == -1) {
                    if (this.f42786w.m51606t()) {
                        C6962t.m26527t("_flush", "send reset error", this.f42783i);
                        c9524t.m45648vf(72, "handle_result");
                    } else {
                        this.f42786w.m51607vf(0);
                        m45655vf(handlerM45645a, list, c9524t);
                    }
                } else if (i != 0) {
                    if (i != 200) {
                        if (i == 509 && C6963vf.m26540a(list, this.f42783i)) {
                            this.f42786w.m51607vf(1);
                            if (!handlerM45645a.hasMessages(3) && System.currentTimeMillis() - this.f42782dt >= 15000) {
                                this.f42782dt = System.currentTimeMillis();
                                m45662vf(3, 15000L, handlerM45645a);
                            }
                        }
                    }
                }
                if (i2 == 72) {
                    obj.notify();
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45655vf(Handler handler, List<InterfaceC7873a> list, C9524t c9524t) {
        boolean zM45646dt = c9524t.m45646dt();
        boolean zM26540a = C6963vf.m26540a(list, this.f42783i);
        if (zM45646dt && zM26540a) {
            if (handler.hasMessages(3)) {
                handler.removeMessages(3);
            }
            this.f42785vf.set(0);
            this.f42782dt = 0L;
            C6962t.m26527t("_flush", "send reset busy", this.f42783i);
            C6961a.m26520vf(C10558a.f48140vf.m30909dt(), 1, this.f42783i);
            c9524t.m45648vf(72, "handle_result");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45662vf(int i, long j, Handler handler) {
        if (handler == null) {
            C6962t.m26527t("_error", "mHandler == null", this.f42783i);
            return;
        }
        if (i != 3) {
            C6962t.m26527t("_error", "sendBusyMsg error state", this.f42783i);
            return;
        }
        if (handler.hasMessages(i)) {
            handler.removeMessages(i);
        }
        int iIncrementAndGet = this.f42785vf.incrementAndGet();
        long j2 = ((long) (((iIncrementAndGet - 1) % 4) + 1)) * j;
        C6962t.m26527t("_error", "sendBusyMsg:" + i + "  retryCount:" + iIncrementAndGet + " delayTime:" + (j2 / 1000), this.f42783i);
        handler.sendEmptyMessageDelayed(i, j2);
    }
}
