package com.byazt.p598pz;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p265ar.C7046w;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p404hb.C8102a;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p641rw.InterfaceC9849a;
import com.byazt.p641rw.InterfaceC9850vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p702um.ThemeStatusBroadcastReceiver;
import com.byazt.p758wy.DynamicRootView;
import com.byazt.p758wy.InterfaceC10625i;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.C10653ju;
import com.byazt.p762xc.InterfaceC10648dt;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.byazt.p762xc.InterfaceC10662z;
import com.byazt.p777xt.C10834mj;
import com.byazt.p777xt.InterfaceC10838y;
import com.byazt.p823zt.C11196i;
import com.mxchip.nordicscanner.ScanResult;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 302, 16})
public class C9541vf implements InterfaceC10648dt<DynamicRootView>, InterfaceC10662z {

    /* JADX INFO: renamed from: a */
    public InterfaceC10838y f42847a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10656mj f42848dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC10661y f42850i;

    /* JADX INFO: renamed from: mj */
    public ScheduledFuture<?> f42851mj;

    /* JADX INFO: renamed from: t */
    public Context f42852t;

    /* JADX INFO: renamed from: vf */
    public DynamicRootView f42853vf;

    /* JADX INFO: renamed from: w */
    public C10653ju f42854w;

    /* JADX INFO: renamed from: y */
    public AtomicBoolean f42855y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public volatile boolean f42849g = false;

    public C9541vf(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, InterfaceC10838y interfaceC10838y, C10653ju c10653ju, InterfaceC9850vf interfaceC9850vf) {
        this.f42852t = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z, c10653ju, interfaceC9850vf);
        this.f42853vf = dynamicRootView;
        this.f42847a = interfaceC10838y;
        this.f42854w = c10653ju;
        dynamicRootView.setRenderListener(this);
        this.f42854w = c10653ju;
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: vf */
    public void mo34607vf(InterfaceC10656mj interfaceC10656mj) {
        this.f42848dt = interfaceC10656mj;
        int iM52018y = this.f42854w.m52018y();
        if (iM52018y < 0) {
            int i = this.f42847a instanceof C10834mj ? ScanResult.TX_POWER_NOT_PRESENT : SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET;
            this.f42853vf.m51722vf(i, "time is " + iM52018y);
            return;
        }
        this.f42851mj = C11196i.m54934vf(new vf(2), iM52018y, TimeUnit.MILLISECONDS);
        if (this.f42849g) {
            C8811fo.m40999t().postDelayed(new Runnable() { // from class: com.byazt.pz.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    C9541vf.this.m45749y();
                }
            }, this.f42854w.m52020z());
        } else if (Looper.getMainLooper() == Looper.myLooper() && this.f42854w.m52020z() <= 0) {
            m45749y();
        } else {
            C8811fo.m40998a().postDelayed(new Runnable() { // from class: com.byazt.pz.vf.2
                @Override // java.lang.Runnable
                public void run() {
                    C9541vf.this.m45749y();
                }
            }, this.f42854w.m52020z());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m45749y() {
        this.f42854w.m52006mj().mo34476a(mo34644t());
        JSONObject jSONObjectM52000i = this.f42854w.m52000i();
        if (!C8102a.m36400vf(jSONObjectM52000i)) {
            int i = this.f42847a instanceof C10834mj ? SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE : 113;
            DynamicRootView dynamicRootView = this.f42853vf;
            StringBuilder sb = new StringBuilder("data null is ");
            sb.append(jSONObjectM52000i == null);
            dynamicRootView.m51722vf(i, sb.toString());
            return;
        }
        this.f42847a.mo52951vf(new InterfaceC9849a() { // from class: com.byazt.pz.vf.3
            @Override // com.byazt.p641rw.InterfaceC9849a
            /* JADX INFO: renamed from: vf */
            public void mo45758vf(final C7047y c7047y) {
                C9541vf.this.m45738fo();
                C9541vf.this.f42854w.m52006mj().mo34488t(C9541vf.this.mo34644t());
                C9541vf.this.m45745vf(c7047y);
                C9541vf.this.m45734a(c7047y);
                if (C9541vf.this.f42849g) {
                    C9541vf.this.m45742t(c7047y);
                } else {
                    C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.pz.vf.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C9541vf.this.m45742t(c7047y);
                        }
                    });
                }
                if (C9541vf.this.f42853vf == null || c7047y == null) {
                    return;
                }
                C9541vf.this.f42853vf.setBgColor(c7047y.m27477vf());
                C9541vf.this.f42853vf.setBgMaterialCenterCalcColor(c7047y.m27449a());
            }
        });
        this.f42847a.mo52952vf(this.f42854w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45745vf(C7047y c7047y) {
        List<C7047y> listM27490z;
        if (c7047y == null || (listM27490z = c7047y.m27490z()) == null || listM27490z.size() <= 0) {
            return;
        }
        Collections.sort(listM27490z, new Comparator<C7047y>() { // from class: com.byazt.pz.vf.4
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(C7047y c7047y2, C7047y c7047y3) {
                C7046w c7046wM27112i = c7047y2.m27459fo().m27112i();
                C7046w c7046wM27112i2 = c7047y3.m27459fo().m27112i();
                if (c7046wM27112i == null || c7046wM27112i2 == null) {
                    return 0;
                }
                return c7046wM27112i.m27272da() >= c7046wM27112i2.m27272da() ? 1 : -1;
            }
        });
        for (C7047y c7047y2 : listM27490z) {
            if (c7047y2 != null) {
                m45745vf(c7047y2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45734a(C7047y c7047y) {
        float fM27468mj;
        float fM27119w;
        List<C7047y> listM27490z;
        if (c7047y == null) {
            return;
        }
        List<C7047y> listM27490z2 = c7047y.m27490z();
        if (listM27490z2 == null || listM27490z2.size() <= 0) {
            fM27468mj = 0.0f;
        } else {
            fM27468mj = 0.0f;
            for (C7047y c7047y2 : listM27490z2) {
                if (c7047y2.m27468mj() > c7047y.m27468mj() - c7047y2.m27460g() || (listM27490z = c7047y2.m27490z()) == null || listM27490z.size() <= 0) {
                    fM27119w = 0.0f;
                } else {
                    fM27119w = 0.0f;
                    for (C7047y c7047y3 : listM27490z) {
                        if (c7047y3.m27459fo().getType().equals("logo-union")) {
                            fM27119w = c7047y3.m27459fo().m27119w();
                            fM27468mj = (((-fM27119w) + c7047y.m27468mj()) - c7047y2.m27468mj()) + c7047y2.m27459fo().m27112i().m27426wm();
                        }
                    }
                }
                m45734a(c7047y2);
                if (fM27119w <= -15.0f) {
                    c7047y2.m27488w(c7047y2.m27460g() - fM27119w);
                    c7047y2.m27457dt(c7047y2.m27468mj() + fM27119w);
                    for (C7047y c7047y4 : c7047y2.m27490z()) {
                        c7047y4.m27457dt(c7047y4.m27468mj() - fM27119w);
                    }
                }
            }
        }
        C7047y c7047yM27466l = c7047y.m27466l();
        if (c7047yM27466l == null) {
            return;
        }
        float fM27487w = c7047y.m27487w() - c7047yM27466l.m27487w();
        float fM27468mj2 = c7047y.m27468mj() - c7047yM27466l.m27468mj();
        c7047y.m27474t(fM27487w);
        c7047y.m27457dt(fM27468mj2);
        if (fM27468mj > 0.0f) {
            c7047y.m27457dt(c7047y.m27468mj() - fM27468mj);
            c7047y.m27488w(c7047y.m27460g() + fM27468mj);
            for (C7047y c7047y5 : c7047y.m27490z()) {
                c7047y5.m27457dt(c7047y5.m27468mj() + fM27468mj);
            }
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public DynamicRootView mo34605mj() {
        return m45757w();
    }

    /* JADX INFO: renamed from: a */
    public void m45750a() {
        m45744vf(mo34605mj());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    private void m45744vf(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                m45744vf(viewGroup.getChildAt(i));
                i++;
            }
        }
        if (view instanceof InterfaceC10625i) {
            ((InterfaceC10625i) view).mo40753a();
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: t */
    public int mo34644t() {
        return this.f42847a instanceof C10834mj ? 3 : 2;
    }

    /* JADX INFO: renamed from: dt */
    public void m45752dt() {
        this.f42853vf.m51720vf();
    }

    /* JADX INFO: renamed from: i */
    public void m45753i() {
        this.f42853vf.m51718a();
    }

    /* JADX INFO: renamed from: vf */
    public void m45756vf(boolean z) {
        this.f42853vf.setSoundMute(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m45742t(C7047y c7047y) {
        if (c7047y == null) {
            this.f42853vf.m51722vf(this.f42847a instanceof C10834mj ? SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE : 113, "layoutUnit is null");
            return;
        }
        this.f42854w.m52006mj().mo34479dt(mo34644t());
        try {
            this.f42853vf.m51723vf(c7047y, mo34644t());
        } catch (Exception e) {
            int i = this.f42847a instanceof C10834mj ? 128 : 118;
            this.f42853vf.m51722vf(i, "exception is " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: w */
    public DynamicRootView m45757w() {
        return this.f42853vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m45755vf(InterfaceC10661y interfaceC10661y) {
        this.f42850i = interfaceC10661y;
    }

    /* JADX INFO: renamed from: g */
    private boolean m45739g() {
        DynamicRootView dynamicRootView = this.f42853vf;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    @Override // com.byazt.p762xc.InterfaceC10662z
    /* JADX INFO: renamed from: vf */
    public void mo40382vf(C10651h c10651h) {
        if (this.f42855y.get()) {
            return;
        }
        this.f42855y.set(true);
        if (c10651h.m51978t() && m45739g()) {
            this.f42853vf.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f42848dt.mo30414vf(mo34605mj(), c10651h);
            return;
        }
        this.f42848dt.mo30413vf(c10651h.m51989z(), c10651h.m51967fo());
    }

    @Override // com.byazt.p762xc.InterfaceC10662z
    /* JADX INFO: renamed from: vf */
    public void mo40381vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        InterfaceC10661y interfaceC10661y = this.f42850i;
        if (interfaceC10661y != null) {
            interfaceC10661y.mo30416vf(view, i, interfaceC8047t, i2);
        }
    }

    @Override // com.byazt.p762xc.InterfaceC10662z
    /* JADX INFO: renamed from: a */
    public void mo40380a(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        InterfaceC10661y interfaceC10661y = this.f42850i;
        if (interfaceC10661y != null) {
            interfaceC10661y.mo30415a(view, i, interfaceC8047t, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45751a(boolean z) {
        this.f42849g = z;
    }

    /* JADX INFO: renamed from: com.byazt.pz.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 302, 303})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f42862a;

        public vf(int i) {
            this.f42862a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f42862a == 2) {
                C9541vf.this.f42853vf.m51722vf(C9541vf.this.f42847a instanceof C10834mj ? ScanResult.TX_POWER_NOT_PRESENT : SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, (String) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fo */
    public void m45738fo() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f42851mj;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f42851mj.cancel(false);
            this.f42851mj = null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
