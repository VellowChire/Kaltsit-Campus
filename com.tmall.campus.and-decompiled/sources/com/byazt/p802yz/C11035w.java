package com.byazt.p802yz;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.HandlerC7792g;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.yz.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, 80})
public class C11035w extends AbstractC11027a implements HandlerC7792g.vf {

    /* JADX INFO: renamed from: c */
    public boolean f50539c;

    /* JADX INFO: renamed from: cp */
    public long f50540cp;

    /* JADX INFO: renamed from: cz */
    public Handler f50541cz;

    /* JADX INFO: renamed from: e */
    public boolean f50542e;

    /* JADX INFO: renamed from: h */
    public int f50543h;

    /* JADX INFO: renamed from: jq */
    public int f50544jq;

    /* JADX INFO: renamed from: ju */
    public String f50545ju;

    /* JADX INFO: renamed from: l */
    public int f50546l;

    /* JADX INFO: renamed from: lg */
    public int f50547lg;

    /* JADX INFO: renamed from: ot */
    public boolean f50548ot;

    /* JADX INFO: renamed from: p */
    public int f50549p;

    /* JADX INFO: renamed from: pw */
    public final List<InterfaceC11032mj> f50550pw;

    /* JADX INFO: renamed from: qa */
    public int f50551qa;

    /* JADX INFO: renamed from: tn */
    public boolean f50552tn;

    /* JADX INFO: renamed from: z */
    public int f50553z;

    public C11035w(Context context) {
        super(context);
        this.f50546l = 0;
        this.f50545ju = "";
        this.f50543h = 0;
        this.f50547lg = 0;
        this.f50551qa = 0;
        this.f50541cz = new HandlerC7792g(Looper.getMainLooper(), this);
        this.f50544jq = 0;
        this.f50552tn = false;
        this.f50539c = false;
        this.f50548ot = false;
        this.f50540cp = 0L;
        this.f50549p = 0;
        this.f50542e = false;
        this.f50550pw = new ArrayList();
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: w */
    public void mo53825w() {
        super.mo53825w();
        Map<String, Object> map = this.f50513i;
        if (map != null) {
            Object obj = map.get("name");
            if (obj != null) {
                this.f50545ju = String.valueOf(obj);
                return;
            } else {
                this.f50545ju = "";
                return;
            }
        }
        this.f50545ju = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo36952vf(Object... objArr) {
        Map<String, Object> map = this.f50513i;
        if (map != null) {
            Object obj = map.get("name");
            if (obj != null) {
                this.f50545ju = String.valueOf(obj);
            } else {
                this.f50545ju = "";
            }
            Object obj2 = this.f50513i.get("condition");
            if (obj2 != null) {
                this.f50543h = C7795t.m34322vf(String.valueOf(obj2), 0);
            } else {
                this.f50543h = 0;
            }
            Object obj3 = this.f50513i.get("pauseMode");
            if (obj3 != null) {
                this.f50547lg = C7795t.m34322vf(String.valueOf(obj3), 0);
            } else {
                this.f50547lg = 0;
            }
            Object obj4 = this.f50513i.get("loop");
            if (obj4 != null) {
                this.f50553z = C7795t.m34322vf(String.valueOf(obj4), 1);
            } else {
                this.f50553z = 1;
            }
            int i = this.f50553z;
            if (i <= 0) {
                this.f50544jq = -1;
            } else {
                this.f50544jq = i;
            }
            Object obj5 = this.f50513i.get("duration");
            if (obj5 == null) {
                this.f50546l = 0;
            } else {
                this.f50546l = C7795t.m34322vf(String.valueOf(obj5), 0);
            }
        }
        int i2 = this.f50543h;
        if (i2 == 0) {
            m53844t();
        } else if (i2 == 1) {
            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f50509a;
            if (abstractViewOnTouchListenerC8137t == null || abstractViewOnTouchListenerC8137t.m36677g() == null || this.f50509a.m36677g().getVisibility() != 0) {
                this.f50552tn = true;
            }
        } else if (i2 == 2) {
            this.f50552tn = true;
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    private void m53844t() {
        if (this.f50539c) {
            return;
        }
        this.f50539c = true;
        this.f50552tn = false;
        this.f50548ot = false;
        this.f50549p = 0;
        this.f50542e = false;
        this.f50551qa = 0;
        m53843l();
        m53839a(this.f50546l);
        m53840dt();
    }

    /* JADX INFO: renamed from: vf */
    public void m53848vf(int i) {
        if (this.f50543h == 1 && this.f50552tn && i == 0) {
            m53844t();
        }
        if (!this.f50539c || (this.f50547lg & 2) == 0) {
            return;
        }
        if (i == 0) {
            this.f50551qa &= -3;
        } else {
            this.f50551qa |= 2;
        }
        m53840dt();
    }

    /* JADX INFO: renamed from: vf */
    public void m53847vf() {
        if (this.f50543h == 2 && this.f50552tn) {
            m53844t();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53850vf(boolean z) {
        if (!this.f50539c || (this.f50547lg & 1) == 0) {
            return;
        }
        if (z) {
            this.f50551qa &= -2;
        } else {
            this.f50551qa |= 1;
        }
        m53840dt();
    }

    /* JADX INFO: renamed from: dt */
    private void m53840dt() {
        if (this.f50539c) {
            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f50509a;
            View viewM36677g = abstractViewOnTouchListenerC8137t != null ? abstractViewOnTouchListenerC8137t.m36677g() : null;
            if ((this.f50547lg & 2) != 0 && viewM36677g != null && viewM36677g.getVisibility() != 0) {
                this.f50551qa |= 2;
            }
            if ((this.f50547lg & 1) != 0 && viewM36677g != null && !viewM36677g.hasWindowFocus()) {
                this.f50551qa |= 1;
            }
            if (this.f50551qa != 0) {
                m53841i();
            } else {
                m53845z();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53839a(int i) {
        this.f50541cz.removeMessages(1001);
        long jMax = Math.max(0, i);
        this.f50540cp = SystemClock.uptimeMillis() + jMax;
        this.f50541cz.sendEmptyMessageDelayed(1001, jMax);
    }

    /* JADX INFO: renamed from: i */
    private void m53841i() {
        if (this.f50548ot) {
            return;
        }
        this.f50549p = (int) Math.max(0L, this.f50540cp - SystemClock.uptimeMillis());
        this.f50541cz.removeMessages(1001);
        this.f50548ot = true;
    }

    /* JADX INFO: renamed from: z */
    private void m53845z() {
        if (this.f50548ot) {
            this.f50548ot = false;
            int i = this.f50549p;
            this.f50549p = 0;
            m53839a(i);
        }
    }

    @Override // com.byazt.p369fl.HandlerC7792g.vf
    /* JADX INFO: renamed from: vf */
    public void mo34317vf(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        this.f50516vf.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
        int i3 = this.f50544jq - 1;
        this.f50544jq = i3;
        if (i3 < 0 && (i2 = this.f50546l) != 0) {
            m53839a(i2);
            return;
        }
        if (i3 > 0 && (i = this.f50546l) != 0) {
            m53839a(i);
            return;
        }
        this.f50541cz.removeMessages(1001);
        this.f50540cp = 0L;
        if (this.f50542e) {
            return;
        }
        this.f50542e = true;
        m53842ju();
    }

    /* JADX INFO: renamed from: vf */
    public void m53849vf(InterfaceC11032mj interfaceC11032mj) {
        if (interfaceC11032mj == null || this.f50550pw.contains(interfaceC11032mj)) {
            return;
        }
        this.f50550pw.add(interfaceC11032mj);
    }

    /* JADX INFO: renamed from: l */
    private void m53843l() {
        if (this.f50550pw.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.f50550pw).iterator();
        while (it.hasNext()) {
            ((InterfaceC11032mj) it.next()).mo53838vf(this.f50545ju);
        }
    }

    /* JADX INFO: renamed from: ju */
    private void m53842ju() {
        if (this.f50550pw.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.f50550pw).iterator();
        while (it.hasNext()) {
            ((InterfaceC11032mj) it.next()).mo53837a(this.f50545ju);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m53846a() {
        return this.f50545ju;
    }
}
