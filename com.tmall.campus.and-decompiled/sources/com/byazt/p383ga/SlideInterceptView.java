package com.byazt.p383ga;

import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.p271az.C7066d;
import com.byazt.p271az.C7072e;
import com.byazt.p370fm.C7828i;
import com.byazt.p373fp.C7868vf;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9390c;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 31, 2293})
public class SlideInterceptView extends View implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public float f34106a;

    /* JADX INFO: renamed from: dt */
    public MotionEvent f34107dt;

    /* JADX INFO: renamed from: fo */
    public final C7868vf f34108fo;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7950vf f34109g;

    /* JADX INFO: renamed from: i */
    public float f34110i;

    /* JADX INFO: renamed from: l */
    public final Map<Integer, C7949a> f34111l;

    /* JADX INFO: renamed from: mj */
    public boolean f34112mj;

    /* JADX INFO: renamed from: t */
    public long f34113t;

    /* JADX INFO: renamed from: vf */
    public float f34114vf;

    /* JADX INFO: renamed from: w */
    public float f34115w;

    /* JADX INFO: renamed from: y */
    public final C7066d f34116y;

    /* JADX INFO: renamed from: z */
    public final HandlerC8813gn f34117z;

    /* JADX INFO: renamed from: com.byazt.ga.SlideInterceptView$vf */
    public interface InterfaceC7950vf {
        /* JADX INFO: renamed from: vf */
        C7828i mo35318vf();

        /* JADX INFO: renamed from: vf */
        void mo35319vf(View view, C7072e c7072e);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m35314vf(float f, float f2, int i, int i2) {
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        boolean z3 = (i & 4) == 4;
        boolean z4 = (i & 8) == 8;
        if (z && (-f2) > i2) {
            return true;
        }
        if (z2 && f2 > i2) {
            return true;
        }
        if (!z3 || (-f) <= i2) {
            return z4 && f > ((float) i2);
        }
        return true;
    }

    /* JADX INFO: renamed from: com.byazt.ga.SlideInterceptView$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 31, 1657})
    public static class C7949a {

        /* JADX INFO: renamed from: a */
        public float f34118a;

        /* JADX INFO: renamed from: dt */
        public float f34119dt;

        /* JADX INFO: renamed from: i */
        public float f34120i;

        /* JADX INFO: renamed from: mj */
        public MotionEvent f34121mj;

        /* JADX INFO: renamed from: t */
        public long f34122t;

        /* JADX INFO: renamed from: vf */
        public float f34123vf;

        /* JADX INFO: renamed from: w */
        public boolean f34124w = false;

        public C7949a(float f, float f2, long j, MotionEvent motionEvent) {
            this.f34123vf = f;
            this.f34118a = f2;
            this.f34122t = j;
            this.f34119dt = f;
            this.f34120i = f2;
            this.f34121mj = motionEvent;
        }
    }

    public SlideInterceptView(Context context, C7066d c7066d, InterfaceC7950vf interfaceC7950vf) {
        super(context);
        this.f34112mj = false;
        this.f34108fo = new C7868vf();
        this.f34117z = new HandlerC8813gn(this);
        this.f34111l = new HashMap();
        this.f34116y = c7066d;
        this.f34109g = interfaceC7950vf;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f34108fo.m34697vf(motionEvent)) {
            return false;
        }
        C7868vf c7868vf = this.f34108fo;
        StringBuilder sb = new StringBuilder();
        sb.append(getId());
        c7868vf.m34694vf(this, sb.toString(), motionEvent);
        m35313vf(motionEvent);
        if (C9390c.m44357a().m52230cf()) {
            return m35310t(motionEvent);
        }
        return m35309a(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    private void m35313vf(MotionEvent motionEvent) {
        C7828i c7828iMo35318vf;
        InterfaceC7950vf interfaceC7950vf = this.f34109g;
        if (interfaceC7950vf == null || (c7828iMo35318vf = interfaceC7950vf.mo35318vf()) == null) {
            return;
        }
        c7828iMo35318vf.m48339t(motionEvent.getDeviceId());
        c7828iMo35318vf.m48336a(motionEvent.getSource());
        c7828iMo35318vf.m48338dt(motionEvent.getToolType(0));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m35309a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.f34110i = motionEvent.getX();
        this.f34115w = motionEvent.getY();
        this.f34107dt = motionEvent;
        float f = x - this.f34114vf;
        float f2 = y - this.f34106a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f34113t;
        int iM27701jq = this.f34116y.m27701jq();
        int iM54256t = C11112ab.m54256t(getContext(), this.f34116y.m27718tn());
        int iM27711p = this.f34116y.m27711p();
        int iM54256t2 = C11112ab.m54256t(getContext(), this.f34116y.m27692e());
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f34114vf = x;
            this.f34106a = y;
            this.f34113t = System.currentTimeMillis();
            if (iM27711p > 0) {
                this.f34117z.sendEmptyMessageDelayed(1, iM27711p);
            }
        } else if (action == 1) {
            this.f34117z.removeMessages(1);
            if (m35314vf(f, f2, iM27701jq, iM54256t)) {
                if (!this.f34112mj) {
                    this.f34112mj = true;
                    InterfaceC7950vf interfaceC7950vf = this.f34109g;
                    if (interfaceC7950vf != null) {
                        interfaceC7950vf.mo35319vf(this, m35311vf(x, y, motionEvent, (byte) 2));
                    }
                }
            } else if (m35315vf(f, f2, jCurrentTimeMillis, iM27711p, iM54256t2)) {
                if (!this.f34112mj) {
                    this.f34112mj = true;
                    InterfaceC7950vf interfaceC7950vf2 = this.f34109g;
                    if (interfaceC7950vf2 != null) {
                        interfaceC7950vf2.mo35319vf(this, m35311vf(x, y, motionEvent, (byte) 5));
                    }
                }
            } else if (!this.f34112mj) {
                this.f34108fo.m34693vf(this);
            }
        } else if (action != 2) {
            if (action == 3) {
                float rawX = motionEvent.getRawX();
                if (motionEvent.getRawY() == 0.0f && rawX == 0.0f) {
                    this.f34117z.removeMessages(1);
                }
            }
        } else if (this.f34116y.m27688cp() == 1 && m35314vf(f, f2, iM27701jq, iM54256t)) {
            if (!this.f34112mj) {
                this.f34112mj = true;
                InterfaceC7950vf interfaceC7950vf3 = this.f34109g;
                if (interfaceC7950vf3 != null) {
                    interfaceC7950vf3.mo35319vf(this, m35311vf(x, y, motionEvent, (byte) 2));
                }
            }
        } else if (m35315vf(f, f2, jCurrentTimeMillis, iM27711p, iM54256t2) && !this.f34112mj) {
            this.f34112mj = true;
            InterfaceC7950vf interfaceC7950vf4 = this.f34109g;
            if (interfaceC7950vf4 != null) {
                interfaceC7950vf4.mo35319vf(this, m35311vf(x, y, motionEvent, (byte) 5));
            }
        }
        return !this.f34112mj;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f2  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m35310t(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        if (actionMasked == 0) {
            C7949a c7949a = new C7949a(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), System.currentTimeMillis(), motionEvent);
            this.f34111l.put(Integer.valueOf(pointerId), c7949a);
            if (actionMasked == 0) {
                float f = c7949a.f34123vf;
                this.f34114vf = f;
                float f2 = c7949a.f34118a;
                this.f34106a = f2;
                this.f34113t = c7949a.f34122t;
                this.f34110i = f;
                this.f34115w = f2;
                this.f34107dt = motionEvent;
                int iM27711p = this.f34116y.m27711p();
                if (iM27711p > 0) {
                    this.f34117z.sendEmptyMessageDelayed(1, iM27711p);
                }
            }
        } else if (actionMasked == 1) {
            C7949a c7949a2 = this.f34111l.get(Integer.valueOf(pointerId));
            if (c7949a2 != null && !c7949a2.f34124w) {
                m35316vf(c7949a2, c7949a2.f34119dt - c7949a2.f34123vf, c7949a2.f34120i - c7949a2.f34118a, System.currentTimeMillis() - c7949a2.f34122t, c7949a2.f34119dt, c7949a2.f34120i, motionEvent, true);
            }
            this.f34111l.remove(Integer.valueOf(pointerId));
            if (actionMasked == 1) {
                this.f34117z.removeMessages(1);
                if (!this.f34112mj && this.f34111l.isEmpty()) {
                    this.f34108fo.m34693vf(this);
                }
                this.f34111l.clear();
                this.f34112mj = false;
            }
        } else if (actionMasked == 2) {
            boolean z = false;
            for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                C7949a c7949a3 = this.f34111l.get(Integer.valueOf(motionEvent.getPointerId(i)));
                if (c7949a3 != null && !c7949a3.f34124w) {
                    float x = motionEvent.getX(i);
                    float y = motionEvent.getY(i);
                    c7949a3.f34119dt = x;
                    c7949a3.f34120i = y;
                    c7949a3.f34121mj = motionEvent;
                    if (m35316vf(c7949a3, x - c7949a3.f34123vf, y - c7949a3.f34118a, System.currentTimeMillis() - c7949a3.f34122t, x, y, motionEvent, false)) {
                        z = true;
                    }
                }
            }
            if (motionEvent.getPointerCount() > 0) {
                this.f34110i = motionEvent.getX(0);
                this.f34115w = motionEvent.getY(0);
                this.f34107dt = motionEvent;
            }
            if (z) {
                this.f34112mj = true;
            }
        } else if (actionMasked == 3) {
            this.f34117z.removeMessages(1);
            this.f34111l.clear();
            this.f34112mj = false;
        } else if (actionMasked != 5) {
            if (actionMasked == 6) {
            }
        }
        return !this.f34112mj;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m35316vf(C7949a c7949a, float f, float f2, long j, float f3, float f4, MotionEvent motionEvent, boolean z) {
        int iM27701jq = this.f34116y.m27701jq();
        int iM54256t = C11112ab.m54256t(getContext(), this.f34116y.m27718tn());
        int iM27711p = this.f34116y.m27711p();
        int iM54256t2 = C11112ab.m54256t(getContext(), this.f34116y.m27692e());
        if ((z || this.f34116y.m27688cp() == 1) && !c7949a.f34124w) {
            if (m35314vf(f, f2, iM27701jq, iM54256t)) {
                c7949a.f34124w = true;
                InterfaceC7950vf interfaceC7950vf = this.f34109g;
                if (interfaceC7950vf != null) {
                    interfaceC7950vf.mo35319vf(this, m35312vf(c7949a, f3, f4, motionEvent, (byte) 2));
                }
                return true;
            }
        }
        if (c7949a.f34124w || !m35315vf(f, f2, j, iM27711p, iM54256t2)) {
            return false;
        }
        c7949a.f34124w = true;
        InterfaceC7950vf interfaceC7950vf2 = this.f34109g;
        if (interfaceC7950vf2 != null) {
            interfaceC7950vf2.mo35319vf(this, m35312vf(c7949a, f3, f4, motionEvent, (byte) 5));
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m35315vf(float f, float f2, long j, int i, int i2) {
        if (i <= 0 || j < i) {
            return false;
        }
        float f3 = i2;
        return Math.abs(f) <= f3 && Math.abs(f2) <= f3;
    }

    /* JADX INFO: renamed from: vf */
    private C7072e m35311vf(float f, float f2, MotionEvent motionEvent, byte b) {
        C7072e.vf vfVar = new C7072e.vf();
        vfVar.m27805dt(this.f34114vf);
        vfVar.m27810t(this.f34106a);
        vfVar.m27801a(f);
        vfVar.m27814vf(f2);
        vfVar.m27813vf(b);
        vfVar.m27820vf(b == 1);
        vfVar.m27803a(this.f34113t);
        vfVar.m27816vf(System.currentTimeMillis());
        return vfVar.m27821vf();
    }

    /* JADX INFO: renamed from: vf */
    private C7072e m35312vf(C7949a c7949a, float f, float f2, MotionEvent motionEvent, byte b) {
        C7072e.vf vfVar = new C7072e.vf();
        vfVar.m27805dt(c7949a.f34123vf);
        vfVar.m27810t(c7949a.f34118a);
        vfVar.m27801a(f);
        vfVar.m27814vf(f2);
        vfVar.m27820vf(b == 1);
        vfVar.m27813vf(b);
        vfVar.m27803a(c7949a.f34122t);
        vfVar.m27816vf(System.currentTimeMillis());
        return vfVar.m27821vf();
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (C9390c.m44357a().m52230cf()) {
            Iterator<Map.Entry<Integer, C7949a>> it = this.f34111l.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                C7949a value = it.next().getValue();
                if (value != null && !value.f34124w && m35315vf(value.f34119dt - value.f34123vf, value.f34120i - value.f34118a, System.currentTimeMillis() - value.f34122t, this.f34116y.m27711p(), C11112ab.m54256t(getContext(), this.f34116y.m27692e()))) {
                    value.f34124w = true;
                    InterfaceC7950vf interfaceC7950vf = this.f34109g;
                    if (interfaceC7950vf != null) {
                        interfaceC7950vf.mo35319vf(this, m35312vf(value, value.f34119dt, value.f34120i, value.f34121mj, (byte) 5));
                    }
                    z = true;
                }
            }
            if (z) {
                this.f34112mj = true;
                return;
            }
            return;
        }
        if (!m35315vf(this.f34110i - this.f34114vf, this.f34115w - this.f34106a, System.currentTimeMillis() - this.f34113t, this.f34116y.m27711p(), C11112ab.m54256t(getContext(), this.f34116y.m27692e())) || this.f34112mj) {
            return;
        }
        this.f34112mj = true;
        InterfaceC7950vf interfaceC7950vf2 = this.f34109g;
        if (interfaceC7950vf2 != null) {
            interfaceC7950vf2.mo35319vf(this, m35311vf(this.f34110i, this.f34115w, this.f34107dt, (byte) 5));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35317vf() {
        this.f34117z.removeMessages(1);
        this.f34111l.clear();
    }
}
