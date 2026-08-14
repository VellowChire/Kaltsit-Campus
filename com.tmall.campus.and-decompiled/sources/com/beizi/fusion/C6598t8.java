package com.beizi.fusion;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.view.KeyEvent;
import android.view.View;
import com.beizi.fusion.AbstractC6502pn;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.EulerAngleModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.axis.AxisModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeEulerAngleView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.t8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6598t8 extends AbstractC6502pn {

    /* JADX INFO: renamed from: l */
    private final Map f26462l;

    /* JADX INFO: renamed from: com.beizi.fusion.t8$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final double f26463a;

        /* JADX INFO: renamed from: b */
        private final String f26464b;

        /* JADX INFO: renamed from: c */
        private double f26465c;

        private b(String str, String str2) {
            this.f26463a = AbstractC6531qo.m24043g(str);
            this.f26464b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m24608a(String str) {
            double dM24043g = AbstractC6531qo.m24043g(str);
            if (dM24043g <= 0.0d) {
                dM24043g = this.f26463a;
            }
            this.f26465c = dM24043g;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.t8$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements AbstractC6502pn.b {

        /* JADX INFO: renamed from: a */
        private final float f26466a;

        /* JADX INFO: renamed from: b */
        private final b f26467b;

        /* JADX INFO: renamed from: c */
        private final b f26468c;

        /* JADX INFO: renamed from: d */
        private final b f26469d;

        /* JADX INFO: renamed from: e */
        private final String f26470e;

        /* JADX INFO: renamed from: f */
        private boolean f26471f;

        /* JADX INFO: renamed from: g */
        private long f26472g;

        /* JADX INFO: renamed from: h */
        private int f26473h;

        /* JADX INFO: renamed from: i */
        private boolean f26474i;

        /* JADX INFO: renamed from: j */
        private boolean f26475j;

        /* JADX INFO: renamed from: k */
        private long f26476k;

        /* JADX INFO: renamed from: l */
        private double f26477l;

        /* JADX INFO: renamed from: m */
        private double f26478m;

        /* JADX INFO: renamed from: n */
        private double f26479n;

        /* JADX INFO: renamed from: o */
        private float f26480o;

        /* JADX INFO: renamed from: p */
        private float f26481p;

        /* JADX INFO: renamed from: q */
        private float f26482q;

        /* JADX INFO: renamed from: r */
        private float[] f26483r;

        /* JADX INFO: renamed from: s */
        private float[] f26484s;

        /* JADX INFO: renamed from: t */
        private float[] f26485t;

        /* JADX INFO: renamed from: u */
        private long f26486u;

        /* JADX INFO: renamed from: v */
        private long f26487v;

        /* JADX INFO: renamed from: com.beizi.fusion.t8$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6263hn {
            public a(int i, int i2, long j) {
                super(i, i2, j);
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: a */
            public void mo19658a(ValueAnimator valueAnimator) {
                if (c.this.f26473h == 1) {
                    c.this.m24613a(((double) ((Integer) valueAnimator.getAnimatedValue()).intValue()) / 10.0d);
                }
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: b */
            public void mo20193b(Animator animator) {
                c.this.m24625b();
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: d */
            public void mo20194d(Animator animator) {
                c.this.m24613a(1.0d);
                c cVar = c.this;
                cVar.m24621a(cVar.f26470e);
            }
        }

        private c(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f26466a = 1.0E-9f;
            this.f26471f = false;
            this.f26474i = false;
            this.f26475j = false;
            this.f26476k = 0L;
            this.f26480o = 0.0f;
            this.f26481p = 0.0f;
            this.f26482q = 0.0f;
            this.f26483r = new float[2];
            this.f26484s = new float[2];
            this.f26485t = new float[2];
            this.f26486u = 0L;
            this.f26487v = 0L;
            b bVar = new b(str, str2);
            this.f26467b = bVar;
            b bVar2 = new b(str3, str4);
            this.f26468c = bVar2;
            b bVar3 = new b(str5, str6);
            this.f26469d = bVar3;
            this.f26470e = str7;
            this.f26477l = bVar.f26463a;
            this.f26478m = bVar2.f26463a;
            this.f26479n = bVar3.f26463a;
        }

        /* JADX INFO: renamed from: b */
        private void m24626b(SensorEvent sensorEvent) {
            if (C6598t8.this.m23801a(sensorEvent, 4).booleanValue()) {
                if (this.f26476k != 0) {
                    float[] fArr = sensorEvent.values;
                    float f = fArr[0];
                    float f2 = fArr[1];
                    float f3 = fArr[2];
                    float f4 = (sensorEvent.timestamp - r0) * 1.0E-9f;
                    this.f26480o += (float) Math.toDegrees(f * f4);
                    this.f26481p += (float) Math.toDegrees(f2 * f4);
                    this.f26482q += (float) Math.toDegrees(f3 * f4);
                    m24615a(this.f26480o, this.f26483r);
                    m24615a(this.f26481p, this.f26484s);
                    m24615a(this.f26482q, this.f26485t);
                    m24614a(this.f26480o, this.f26481p, this.f26482q);
                    if (m24624a(this.f26477l, this.f26480o, this.f26467b.f26464b, this.f26483r) || m24624a(this.f26478m, this.f26481p, this.f26468c.f26464b, this.f26484s) || m24624a(this.f26479n, this.f26482q, this.f26469d.f26464b, this.f26485t)) {
                        this.f26475j = false;
                        C6598t8.this.f25787k.mo23543a(4, this.f26483r[1], this.f26484s[1], this.f26485t[1], 0.0f, System.currentTimeMillis() - this.f26487v);
                        C6598t8.this.mo20169j();
                    }
                }
                this.f26476k = sensorEvent.timestamp;
            }
        }

        /* JADX INFO: renamed from: c */
        private void m24629c() {
            if (this.f26471f) {
                return;
            }
            this.f26471f = true;
            long j = this.f26472g;
            if (j > 0) {
                new a(10, 1, j).m21953c();
            } else {
                m24625b();
            }
        }

        @Override // com.beizi.fusion.AbstractC6502pn.b
        /* JADX INFO: renamed from: a */
        public void mo20215a(SensorEvent sensorEvent) {
            if (this.f26487v == 0) {
                this.f26487v = System.currentTimeMillis();
            }
            if (this.f26474i) {
                m24629c();
            }
            if (!this.f26475j) {
                this.f26475j = true;
                m24623a(this.f26467b.f26464b, this.f26468c.f26464b, this.f26469d.f26464b);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f26486u > C6598t8.this.m24605o()) {
                this.f26486u = jCurrentTimeMillis;
                m24626b(sensorEvent);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m24625b() {
            this.f26477l = this.f26467b.f26463a;
            this.f26478m = this.f26468c.f26463a;
            this.f26479n = this.f26469d.f26463a;
            m24621a("Normal");
        }

        @Override // com.beizi.fusion.AbstractC6502pn.b
        /* JADX INFO: renamed from: a */
        public void mo20214a() {
            this.f26476k = 0L;
            this.f26487v = 0L;
            this.f26483r = new float[2];
            this.f26484s = new float[2];
            this.f26485t = new float[2];
            this.f26480o = 0.0f;
            this.f26481p = 0.0f;
            this.f26482q = 0.0f;
        }

        /* JADX INFO: renamed from: a */
        private void m24615a(float f, float[] fArr) {
            if (f > 0.0f) {
                if (f > fArr[1]) {
                    fArr[1] = f;
                }
            } else if (f < fArr[0]) {
                fArr[0] = f;
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m24624a(double d, float f, String str, float[] fArr) {
            if (d > 0.0d) {
                if ("2".equals(str)) {
                    return f > 0.0f && ((double) Math.abs(f)) >= d;
                }
                if ("1".equals(str)) {
                    return f < 0.0f && ((double) Math.abs(f)) >= d;
                }
                if ("0".equals(str)) {
                    return ((double) Math.abs(f)) >= d;
                }
                if ("3".equals(str) && Math.abs(fArr[0]) >= d && Math.abs(fArr[1]) >= d) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m24616a(long j, int i) {
            this.f26472g = j;
            this.f26473h = i;
            this.f26474i = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m24622a(String str, String str2) {
            if ("X".equals(str)) {
                this.f26467b.m24608a(str2);
            }
            if ("Y".equals(str)) {
                this.f26468c.m24608a(str2);
            }
            if ("Z".equals(str)) {
                this.f26469d.m24608a(str2);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m24614a(float f, float f2, float f3) {
            View view = C6598t8.this.f25997d;
            if (view == null || !(view instanceof ScopeEulerAngleView)) {
                return;
            }
            double[] dArr = {m24611a(this.f26477l, f, this.f26467b.f26464b, false), m24611a(this.f26478m, f2, this.f26468c.f26464b, true), m24611a(this.f26479n, f3, this.f26469d.f26464b, false)};
            Arrays.sort(dArr);
            ((ScopeEulerAngleView) C6598t8.this.f25997d).setCurrentProgress(dArr[2]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m24621a(String str) {
            KeyEvent.Callback callback = C6598t8.this.f25997d;
            if (callback == null || !(callback instanceof InterfaceC6365le)) {
                return;
            }
            ((InterfaceC6365le) callback).updateByInteractiveStatus(str);
        }

        /* JADX INFO: renamed from: a */
        private void m24623a(String str, String str2, String str3) {
            View view = C6598t8.this.f25997d;
            if (view == null || !(view instanceof ScopeEulerAngleView)) {
                return;
            }
            ((ScopeEulerAngleView) view).startInteractionAnimation(str, str2, str3);
        }

        /* JADX INFO: renamed from: a */
        private double m24611a(double d, float f, String str, boolean z) {
            if (d <= 0.0d || ((!"2".equals(str) || (!z ? f > 0.0f : f < 0.0f)) && ((!"1".equals(str) || (!z ? f < 0.0f : f > 0.0f)) && !"0".equals(str)))) {
                return 0.0d;
            }
            return ((double) (Math.abs(f) * 100.0f)) / d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m24613a(double d) {
            this.f26477l = this.f26467b.f26463a + ((this.f26467b.f26465c - this.f26467b.f26463a) * d);
            this.f26478m = this.f26468c.f26463a + ((this.f26468c.f26465c - this.f26468c.f26463a) * d);
            this.f26479n = this.f26469d.f26463a + ((this.f26469d.f26465c - this.f26469d.f26463a) * d);
        }
    }

    public C6598t8(Context context) {
        super(context);
        this.f26462l = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private c m24599a(EulerAngleModel eulerAngleModel, String str) {
        if (eulerAngleModel == null) {
            return null;
        }
        AxisModel xAxis = eulerAngleModel.getXAxis();
        AxisModel yAxis = eulerAngleModel.getYAxis();
        AxisModel zAxis = eulerAngleModel.getZAxis();
        return "Cooling".equalsIgnoreCase(str) ? new c(m24600a(xAxis, str), m24601b(xAxis, str), m24600a(yAxis, str), m24601b(yAxis, str), m24600a(zAxis, str), m24601b(zAxis, str), str) : new c(m24600a(xAxis, "Normal"), m24601b(xAxis, "Normal"), m24600a(yAxis, "Normal"), m24601b(yAxis, "Normal"), m24600a(zAxis, "Normal"), m24601b(zAxis, "Normal"), str);
    }

    /* JADX INFO: renamed from: b */
    private String m24601b(AxisModel axisModel, String str) {
        return (axisModel == null || axisModel.getDirection() == null) ? "" : "Cooling".equalsIgnoreCase(str) ? axisModel.getDirection().getCool() : axisModel.getDirection().getNormal();
    }

    /* JADX INFO: renamed from: l */
    private void m24602l() {
        c cVarM24599a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (cVarM24599a = m24599a(interactionModel.getEulerAngle(), "Cooling")) == null) {
            return;
        }
        this.f26462l.put("Cooling", cVarM24599a);
    }

    /* JADX INFO: renamed from: m */
    private void m24603m() {
        c cVarM24599a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (cVarM24599a = m24599a(interactionModel.getEulerAngle(), "Normal")) == null) {
            return;
        }
        this.f26462l.put("Normal", cVarM24599a);
    }

    /* JADX INFO: renamed from: n */
    private void m24604n() {
        c cVarM24599a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (cVarM24599a = m24599a(interactionModel.getEulerAngle(), "Passive")) == null) {
            return;
        }
        EulerAngleModel eulerAngle = this.f25999f.getEulerAngle();
        AxisModel xAxis = eulerAngle.getXAxis();
        AxisModel yAxis = eulerAngle.getYAxis();
        AxisModel zAxis = eulerAngle.getZAxis();
        cVarM24599a.m24622a("X", m24600a(xAxis, "Passive"));
        cVarM24599a.m24622a("Y", m24600a(yAxis, "Passive"));
        cVarM24599a.m24622a("Z", m24600a(zAxis, "Passive"));
        cVarM24599a.m24616a(this.f25999f.getPassivationTime(), this.f25999f.getPassivationType());
        this.f26462l.put("Passive", cVarM24599a);
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: e */
    public void mo20164e() {
        this.f26462l.clear();
        m24603m();
        m24604n();
        m24602l();
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: f */
    public InterfaceC6197fd.a mo20165f() {
        return InterfaceC6197fd.a.EULER_INTERACTIVE_TRIGGER;
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: g */
    public Sensor[] mo20166g() {
        return new Sensor[0];
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: h */
    public Sensor mo20167h() {
        SensorManager sensorManager = this.f25785i;
        if (sensorManager != null) {
            return sensorManager.getDefaultSensor(4);
        }
        return null;
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: i */
    public AbstractC6502pn.b mo20168i() {
        if (this.f25999f == null) {
            return null;
        }
        C6447no c6447no = (C6447no) C6744wp.m25561a().m25701b(this.f25995b);
        return (c6447no.m23437a(this.f25999f.getProtectTime()) || c6447no.m23438a(this.f26000g, this.f25999f.getCoolTime())) ? (AbstractC6502pn.b) this.f26462l.get("Cooling") : this.f25999f.getPassivationTime() > 0 ? (AbstractC6502pn.b) this.f26462l.get("Passive") : (AbstractC6502pn.b) this.f26462l.get("Normal");
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: j */
    public void mo20169j() {
        super.mo20169j();
    }

    /* JADX INFO: renamed from: o */
    public long m24605o() {
        return 50L;
    }

    /* JADX INFO: renamed from: a */
    private String m24600a(AxisModel axisModel, String str) {
        if (axisModel != null && axisModel.getAngle() != null) {
            if ("Cooling".equalsIgnoreCase(str)) {
                return axisModel.getAngle().getCool();
            }
            if ("Normal".equalsIgnoreCase(str)) {
                return axisModel.getAngle().getNormal();
            }
            return axisModel.getAngle().getPassivation();
        }
        return "";
    }
}
