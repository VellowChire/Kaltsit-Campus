package com.byazt.pto;

import android.os.Handler;
import android.os.Message;
import com.byazt.p254ad.C6961a;
import com.byazt.p254ad.C6962t;
import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p629rj.C9767t;
import com.byazt.p629rj.InterfaceC9766i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p755wv.C10558a;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.pto.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 240, 15})
public class C9524t extends C9523i implements Handler.Callback {

    /* JADX INFO: renamed from: lg */
    public static int f42760lg = 10;

    /* JADX INFO: renamed from: qa */
    public static int f42761qa = 200;

    /* JADX INFO: renamed from: c */
    public volatile String f42762c;

    /* JADX INFO: renamed from: cz */
    public final String f42763cz;

    /* JADX INFO: renamed from: dt */
    public final Object f42764dt;

    /* JADX INFO: renamed from: fo */
    public final long f42765fo;

    /* JADX INFO: renamed from: g */
    public final long f42766g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f42767h;

    /* JADX INFO: renamed from: i */
    public C9526w f42768i;

    /* JADX INFO: renamed from: jq */
    public final String f42769jq;

    /* JADX INFO: renamed from: ju */
    public final List<InterfaceC7873a> f42770ju;

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC7873a> f42771l;

    /* JADX INFO: renamed from: mj */
    public int f42772mj;

    /* JADX INFO: renamed from: ot */
    public final HashMap<String, List<InterfaceC7873a>> f42773ot;

    /* JADX INFO: renamed from: tn */
    public volatile int f42774tn;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9766i f42775vf;

    /* JADX INFO: renamed from: w */
    public int f42776w;

    /* JADX INFO: renamed from: y */
    public final AtomicInteger f42777y;

    /* JADX INFO: renamed from: z */
    public volatile Handler f42778z;

    public C9524t(InterfaceC7877i interfaceC7877i, C10558a c10558a) {
        super(interfaceC7877i, c10558a);
        this.f42764dt = new Object();
        this.f42776w = 0;
        this.f42772mj = 0;
        this.f42777y = new AtomicInteger(0);
        this.f42766g = 5000L;
        this.f42765fo = 5000000000L;
        this.f42771l = new ArrayList();
        this.f42770ju = new CopyOnWriteArrayList();
        this.f42767h = false;
        this.f42763cz = "after_upload";
        this.f42769jq = "prepare_upload";
        this.f42774tn = 0;
        this.f42762c = "DEFAULT";
        this.f42773ot = new HashMap<>();
        this.f42775vf = new C9767t(interfaceC7877i, this);
        this.f42768i = new C9526w(this.f42757a, this.f42758t);
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC9766i m45647vf() {
        return this.f42775vf;
    }

    /* JADX INFO: renamed from: a */
    public Handler m45645a() {
        return this.f42778z;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
            boolean zMo34776vf = this.f42757a.mo34785dt().mo34776vf(this.f42757a.getContext());
            if (i == 1) {
                synchronized (C9524t.class) {
                    try {
                        if (!this.f42770ju.isEmpty()) {
                            int size = this.f42770ju.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                m45640vf(this.f42770ju.get(i2), 1, zMo34776vf);
                            }
                        }
                        this.f42767h = true;
                        this.f42770ju.clear();
                    } finally {
                    }
                }
            } else if (i == 3) {
                m45637t((InterfaceC7873a) null, 3, zMo34776vf);
            } else if (i == 5) {
                ArrayList arrayList = new ArrayList(this.f42771l);
                this.f42771l.clear();
                m45638t(arrayList, "timeout_dispatch", 5);
            } else if (i == 74) {
                m45640vf((InterfaceC7873a) message.obj, 74, zMo34776vf);
            } else if (i == 71) {
                m45637t((InterfaceC7873a) null, 71, zMo34776vf);
            } else if (i == 72) {
                m45637t((InterfaceC7873a) null, 72, zMo34776vf);
            }
        } catch (Throwable th) {
            C6962t.m26527t("_ms", "error:" + th.getMessage(), this.f42757a);
        }
        return true;
    }

    @Override // com.byazt.pto.C9523i
    /* JADX INFO: renamed from: t */
    public void mo45632t() {
        super.mo45632t();
        this.f42778z = new Handler(m45631mj(), this);
        this.f42758t.m51608vf(this.f42778z);
        this.f42778z.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m45650vf(int i, String str, InterfaceC7873a interfaceC7873a) {
        if (this.f42757a == null) {
            return false;
        }
        return this.f42775vf.mo47085vf(i, str, interfaceC7873a);
    }

    /* JADX INFO: renamed from: vf */
    public void m45649vf(InterfaceC7873a interfaceC7873a, boolean z) {
        if (interfaceC7873a == null) {
            return;
        }
        if (z) {
            if (this.f42778z != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(interfaceC7873a);
                m45638t(arrayList, "ignore_result_dispatch", 78);
                return;
            }
            C6962t.m26527t("_error", "other thread handler is null，ignore is true", this.f42757a);
            return;
        }
        if (this.f42767h) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = interfaceC7873a;
            messageObtain.what = 74;
            this.f42778z.sendMessage(messageObtain);
            return;
        }
        this.f42770ju.add(interfaceC7873a);
    }

    /* JADX INFO: renamed from: vf */
    public void m45648vf(int i, String str) {
        try {
            if (!this.f42757a.mo34785dt().mo34776vf(this.f42757a.getContext())) {
                C6962t.m26527t("_error", "AdThread NET IS NOT AVAILABLE", this.f42757a);
                return;
            }
            boolean zM45650vf = m45650vf(i, str + " check", (InterfaceC7873a) null);
            C6962t.m26523a("_flush", "notify runOnce check: " + zM45650vf + TextNode.PADDING_TEXT + str, this.f42757a);
            if (zM45650vf) {
                Message messageObtain = Message.obtain();
                messageObtain.what = i;
                this.f42778z.sendMessage(messageObtain);
            }
        } catch (Throwable th) {
            C6962t.m26526t(th.getMessage(), this.f42757a);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45640vf(InterfaceC7873a interfaceC7873a, int i, boolean z) {
        try {
            m45634a(interfaceC7873a, i, z);
            m45637t(interfaceC7873a, i, z);
        } catch (Throwable th) {
            C6962t.m26527t("_error", "run exception:" + th.getMessage(), this.f42757a);
            C6961a.m26520vf(C10558a.f48140vf.m30933t(), 1, this.f42757a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45634a(InterfaceC7873a interfaceC7873a, int i, boolean z) {
        this.f42777y.set(0);
        C6961a.m26520vf(C10558a.f48140vf.m30944z(), 1, this.f42757a);
        this.f42775vf.mo47084vf(interfaceC7873a, i, z);
        C6963vf.m26566vf(interfaceC7873a, this.f42757a, "_ad");
        C6963vf.m26581y(interfaceC7873a, this.f42757a);
    }

    /* JADX INFO: renamed from: y */
    private boolean m45644y() {
        return C6963vf.m26577vf(this.f42757a) && this.f42757a.mo34792t();
    }

    /* JADX INFO: renamed from: dt */
    public boolean m45646dt() {
        return C6963vf.m26577vf(this.f42757a) && this.f42758t.m51604a();
    }

    /* JADX INFO: renamed from: t */
    private void m45637t(InterfaceC7873a interfaceC7873a, int i, boolean z) {
        if (m45644y()) {
            C6962t.m26529vf("_error", " upload cancel cause config " + C6963vf.m26553t(interfaceC7873a, this.f42757a), this.f42757a);
            return;
        }
        boolean zM45646dt = m45646dt();
        boolean z2 = false;
        boolean z3 = C6963vf.m26545g(interfaceC7873a, this.f42757a) || i == 3;
        boolean zM26575vf = C6963vf.m26575vf(i);
        C6962t.m26527t("_error", "serbusy:" + zM45646dt + " isCsjBusy:" + z3 + " flush:" + zM26575vf, this.f42757a);
        if (zM45646dt && !zM26575vf && z3) {
            if (i == 3) {
                C6962t.m26527t("_error", "start do flush", this.f42757a);
                m45637t((InterfaceC7873a) null, 72, z);
                return;
            } else {
                if (i == 74 || i == 1) {
                    boolean zHasMessages = this.f42778z.hasMessages(3);
                    C6962t.m26527t("_error", "server busy return : hasBusyMsg:".concat(String.valueOf(zHasMessages)), this.f42757a);
                    if (zHasMessages) {
                        return;
                    }
                    this.f42768i.m45662vf(3, 15000L, this.f42778z);
                    return;
                }
                C6962t.m26527t("_error", "server busy", this.f42757a);
                return;
            }
        }
        if (!z) {
            C6962t.m26527t("_error", "AdThread NET IS NOT AVAILABLE!!!", this.f42757a);
            return;
        }
        boolean zM45650vf = m45650vf(i, "needUpload check", interfaceC7873a);
        if (zM45650vf) {
            List<InterfaceC7873a> listMo47081vf = this.f42775vf.mo47081vf(i, interfaceC7873a, zM45646dt, this.f42774tn + "_" + this.f42762c);
            if (listMo47081vf != null && !listMo47081vf.isEmpty()) {
                C6962t.m26523a("_ms", "prepare get size =" + listMo47081vf.size(), this.f42757a);
                m45642vf(listMo47081vf, i);
            } else {
                C6962t.m26523a("_ms", "prepare get no event need upload", this.f42757a);
                m45641vf("prepare_upload");
                C6962t.m26529vf("_ms", "prepare upload end needUpload:".concat(String.valueOf(z2)), this.f42757a);
            }
        } else {
            C6962t.m26523a("_ms", "prepare upload no need", this.f42757a);
            this.f42773ot.clear();
            m45641vf("prepare_upload");
        }
        z2 = zM45650vf;
        C6962t.m26529vf("_ms", "prepare upload end needUpload:".concat(String.valueOf(z2)), this.f42757a);
    }

    /* JADX INFO: renamed from: vf */
    private void m45641vf(String str) {
        if (!this.f42771l.isEmpty()) {
            InterfaceC7874dt interfaceC7874dtMo34785dt = this.f42757a.mo34785dt();
            if (this.f42778z.hasMessages(5)) {
                this.f42778z.removeMessages(5);
            }
            long jMo34851t = f42761qa;
            if (interfaceC7874dtMo34785dt != null && interfaceC7874dtMo34785dt.mo34768l() != null) {
                jMo34851t = interfaceC7874dtMo34785dt.mo34768l().mo34851t();
            }
            this.f42778z.sendEmptyMessageDelayed(5, jMo34851t);
            this.f42771l.size();
            return;
        }
        C6962t.m26529vf("_ms", "do nothing", this.f42757a);
    }

    /* JADX INFO: renamed from: vf */
    private void m45643vf(List<InterfaceC7873a> list, String str, int i) {
        m45638t(list, str, i);
    }

    /* JADX INFO: renamed from: vf */
    private void m45642vf(List<InterfaceC7873a> list, int i) {
        C6963vf.m26569vf(list, this.f42757a);
        InterfaceC7873a interfaceC7873a = list.get(0);
        if (interfaceC7873a == null) {
            C6962t.m26527t("_error", "adLogEvent is null", this.f42757a);
            return;
        }
        if (list.size() > 1 || C6963vf.m26539a(this.f42757a) || C6963vf.m26544dt(this.f42757a)) {
            if (interfaceC7873a.mo34745dt() == 0 && interfaceC7873a.mo34748i() == 2 && i == 74) {
                if (interfaceC7873a.mo34740a() == 3) {
                    m45643vf(list, "version_v3_batch", i);
                    return;
                } else {
                    m45635a(list, "batchOptimize", i);
                    return;
                }
            }
            m45643vf(list, "batchRead", i);
            return;
        }
        if (interfaceC7873a.mo34748i() == 1) {
            m45643vf(list, "highPriority", i);
            return;
        }
        if (interfaceC7873a.mo34745dt() == 0 && interfaceC7873a.mo34748i() == 2) {
            if (interfaceC7873a.mo34740a() == 3) {
                m45643vf(list, "version_v3_single_directly", i);
                return;
            } else {
                m45635a(list, "singleOptimize", i);
                return;
            }
        }
        if (interfaceC7873a.mo34745dt() == 1) {
            m45643vf(list, "stats_directly", i);
            return;
        }
        if (interfaceC7873a.mo34745dt() == 3) {
            m45643vf(list, "adType_v3_directly", i);
        } else if (interfaceC7873a.mo34745dt() != 2) {
            C6962t.m26527t("_error", "adLogEvent adType error", this.f42757a);
        } else {
            m45643vf(list, "other_directly", i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45635a(List<InterfaceC7873a> list, String str, int i) {
        this.f42771l.addAll(list);
        InterfaceC7874dt interfaceC7874dtMo34785dt = this.f42757a.mo34785dt();
        if (interfaceC7874dtMo34785dt != null && interfaceC7874dtMo34785dt.mo34768l() != null) {
            f42760lg = interfaceC7874dtMo34785dt.mo34768l().mo34846dt();
        }
        if (this.f42771l.size() >= f42760lg) {
            if (this.f42778z.hasMessages(5)) {
                this.f42778z.removeMessages(5);
            }
            ArrayList arrayList = new ArrayList(this.f42771l);
            this.f42771l.clear();
            m45638t(arrayList, "max_size_dispatch", i);
            return;
        }
        m45641vf(str);
    }

    /* JADX INFO: renamed from: t */
    private void m45638t(List<InterfaceC7873a> list, String str, int i) {
        this.f42768i.m45663vf(list, str, i, this.f42764dt);
        if (i != 78) {
            m45639vf(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45639vf(int i) {
        m45641vf("after_upload");
        if (i != 72) {
            this.f42772mj = 0;
            this.f42776w = 0;
            if (this.f42778z.hasMessages(72)) {
                this.f42778z.removeMessages(72);
                return;
            }
            return;
        }
        m45636g();
    }

    /* JADX INFO: renamed from: g */
    private void m45636g() {
        long jNanoTime;
        synchronized (this.f42764dt) {
            try {
                try {
                    if (this.f42776w == 0 && C6963vf.m26577vf(this.f42757a)) {
                        int iMo47078a = this.f42775vf.mo47078a() + this.f42775vf.mo47079vf();
                        int iM45438a = this.f42757a.mo34797y().m45438a();
                        if (iMo47078a != 0 && iM45438a != 0) {
                            this.f42776w = (iMo47078a / iM45438a) + 4;
                        }
                    }
                    long jNanoTime2 = System.nanoTime();
                    this.f42764dt.wait(5000L);
                    jNanoTime = System.nanoTime() - jNanoTime2;
                } catch (InterruptedException e) {
                    C6962t.m26527t("_error", "wait exception:" + e.getMessage(), this.f42757a);
                }
                if (jNanoTime < 5000000000L && 5000000000L - jNanoTime >= 50000000) {
                    if (m45646dt()) {
                        C6962t.m26527t("_error", "return wait serverBusy", this.f42757a);
                        return;
                    }
                    if (this.f42758t.m51606t()) {
                        C6962t.m26527t("_error", "return wait otherError", this.f42757a);
                        return;
                    }
                    C6961a.m26520vf(C10558a.f48140vf.m30904a(), 1, this.f42757a);
                    int i = this.f42772mj;
                    if (i < this.f42776w) {
                        this.f42772mj = i + 1;
                        C6962t.m26523a("_flush", "afterUpload send flush again:" + this.f42772mj, this.f42757a);
                        m45648vf(72, AtomString.ATOM_continue);
                    } else {
                        this.f42772mj = 0;
                        this.f42776w = 0;
                        if (this.f42778z.hasMessages(72)) {
                            this.f42778z.removeMessages(72);
                        }
                        C6962t.m26527t("_flush", "afterUpload send flush end", this.f42757a);
                    }
                    return;
                }
                C6962t.m26527t("_error", "return wait timeout", this.f42757a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
