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
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.ShakeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeShakeView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.c1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6101c1 extends AbstractC6502pn {

    /* JADX INFO: renamed from: l */
    private final Map f23301l;

    /* JADX INFO: renamed from: com.beizi.fusion.c1$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements AbstractC6502pn.b {

        /* JADX INFO: renamed from: a */
        private final int f23302a;

        /* JADX INFO: renamed from: b */
        private final String f23303b;

        /* JADX INFO: renamed from: c */
        private final double f23304c;

        /* JADX INFO: renamed from: d */
        private final double f23305d;

        /* JADX INFO: renamed from: e */
        private final String f23306e;

        /* JADX INFO: renamed from: f */
        private double f23307f;

        /* JADX INFO: renamed from: g */
        private double f23308g;

        /* JADX INFO: renamed from: h */
        private int f23309h;

        /* JADX INFO: renamed from: i */
        private double f23310i;

        /* JADX INFO: renamed from: j */
        private double f23311j;

        /* JADX INFO: renamed from: k */
        private int f23312k;

        /* JADX INFO: renamed from: l */
        private boolean f23313l;

        /* JADX INFO: renamed from: m */
        private boolean f23314m;

        /* JADX INFO: renamed from: n */
        private long f23315n;

        /* JADX INFO: renamed from: o */
        private int f23316o;

        /* JADX INFO: renamed from: p */
        private int f23317p;

        /* JADX INFO: renamed from: q */
        private double f23318q;

        /* JADX INFO: renamed from: r */
        private c f23319r;

        /* JADX INFO: renamed from: s */
        private long f23320s;

        /* JADX INFO: renamed from: t */
        private float[] f23321t;

        /* JADX INFO: renamed from: u */
        private float[] f23322u;

        /* JADX INFO: renamed from: v */
        private float[] f23323v;

        /* JADX INFO: renamed from: w */
        private float[] f23324w;

        /* JADX INFO: renamed from: x */
        private long f23325x;

        /* JADX INFO: renamed from: com.beizi.fusion.c1$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6263hn {
            public a(int i, int i2, long j) {
                super(i, i2, j);
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: a */
            public void mo19658a(ValueAnimator valueAnimator) {
                if (b.this.f23316o == 1) {
                    b.this.m20294a(((double) ((Integer) valueAnimator.getAnimatedValue()).intValue()) / 10.0d);
                }
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: b */
            public void mo20193b(Animator animator) {
                b.this.f23317p = 0;
                b.this.m20304b();
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: d */
            public void mo20194d(Animator animator) {
                b.this.f23317p = 0;
                b.this.m20294a(1.0d);
                b bVar = b.this;
                bVar.m20302a(bVar.f23306e);
            }
        }

        /* JADX INFO: renamed from: d */
        private void m20308d() {
            View view = C6101c1.this.f25997d;
            if (view == null || !(view instanceof ScopeShakeView)) {
                return;
            }
            ((ScopeShakeView) view).setMaxProgress(this.f23312k);
            ((ScopeShakeView) C6101c1.this.f25997d).setProgress(this.f23317p);
        }

        private b(double d, double d2, int i, String str, String str2) {
            this.f23313l = false;
            this.f23314m = false;
            this.f23317p = 0;
            this.f23318q = 0.0d;
            this.f23319r = c.SHAKE_STATUS_STANDBY;
            this.f23320s = 0L;
            this.f23321t = new float[2];
            this.f23322u = new float[2];
            this.f23323v = new float[2];
            this.f23324w = new float[2];
            this.f23325x = 0L;
            this.f23306e = str2;
            this.f23305d = d;
            this.f23304c = d2;
            this.f23302a = i;
            this.f23303b = str;
            this.f23312k = i;
            this.f23310i = d;
            this.f23311j = d2;
        }

        /* JADX INFO: renamed from: b */
        private void m20305b(SensorEvent sensorEvent) {
            if (C6101c1.this.m23801a(sensorEvent, 1).booleanValue()) {
                float[] fArr = sensorEvent.values;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                double dM20290a = m20290a(f, f2, f3, "XYZ");
                m20296a(f, this.f23321t);
                m20296a(f2, this.f23322u);
                m20296a(f3, this.f23323v);
                m20296a((float) dM20290a, this.f23324w);
                double dM20290a2 = m20290a(f, f2, f3, this.f23303b);
                if (dM20290a < 1.1d || this.f23318q == 0.0d) {
                    this.f23318q = Math.min(dM20290a2, 1.0d);
                }
                double d = dM20290a2 - this.f23318q;
                double d2 = this.f23310i - 1.0d;
                double d3 = this.f23311j - 1.0d;
                if (d >= d2) {
                    this.f23319r = c.SHAKE_STATUS_START;
                    return;
                }
                if (d > d3 || this.f23319r != c.SHAKE_STATUS_START) {
                    return;
                }
                this.f23317p++;
                m20308d();
                this.f23319r = c.SHAKE_STATUS_STANDBY;
                int i = this.f23312k;
                if (i <= 0 || this.f23317p < i) {
                    return;
                }
                C6101c1.this.f25787k.mo23543a(1, m20291a(this.f23321t), m20291a(this.f23322u), m20291a(this.f23323v), this.f23324w[1], System.currentTimeMillis() - this.f23325x);
                C6101c1.this.mo20169j();
            }
        }

        /* JADX INFO: renamed from: c */
        private void m20306c() {
            if (this.f23314m) {
                return;
            }
            this.f23314m = true;
            long j = this.f23315n;
            if (j > 0) {
                new a(10, 1, j).m21953c();
            } else {
                m20304b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20295a(double d, double d2, int i) {
            this.f23307f = d;
            this.f23308g = d2;
            this.f23309h = i;
            if (i <= 0) {
                i = this.f23302a;
            }
            this.f23312k = i;
            if (d <= 0.0d) {
                d = this.f23305d;
            }
            this.f23310i = d;
            if (d2 <= 0.0d) {
                d2 = this.f23304c;
            }
            this.f23311j = d2;
            this.f23313l = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20297a(long j, int i) {
            this.f23315n = j;
            this.f23316o = i;
        }

        @Override // com.beizi.fusion.AbstractC6502pn.b
        /* JADX INFO: renamed from: a */
        public void mo20215a(SensorEvent sensorEvent) {
            if (this.f23325x == 0) {
                this.f23325x = System.currentTimeMillis();
            }
            if (this.f23313l) {
                m20306c();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f23320s > C6101c1.this.m20289o()) {
                this.f23320s = jCurrentTimeMillis;
                m20305b(sensorEvent);
            }
        }

        @Override // com.beizi.fusion.AbstractC6502pn.b
        /* JADX INFO: renamed from: a */
        public void mo20214a() {
            this.f23325x = 0L;
        }

        /* JADX INFO: renamed from: a */
        private float m20291a(float[] fArr) {
            return Math.max(Math.abs(fArr[0]), Math.abs(fArr[1]));
        }

        /* JADX INFO: renamed from: a */
        private void m20296a(float f, float[] fArr) {
            if (f > fArr[1]) {
                fArr[1] = f;
            }
            if (f < fArr[0]) {
                fArr[0] = f;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20302a(String str) {
            KeyEvent.Callback callback = C6101c1.this.f25997d;
            if (callback == null || !(callback instanceof InterfaceC6365le)) {
                return;
            }
            ((InterfaceC6365le) callback).updateByInteractiveStatus(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20294a(double d) {
            double d2 = this.f23305d;
            this.f23310i = d2 + ((this.f23307f - d2) * d);
            double d3 = this.f23304c;
            this.f23311j = d3 + ((this.f23308g - d3) * d);
            this.f23312k = this.f23309h;
        }

        /* JADX INFO: renamed from: a */
        private double m20290a(float f, float f2, float f3, String str) {
            String upperCase = str.toUpperCase();
            double dPow = upperCase.contains("X") ? 0.0d + Math.pow(f / 9.80665f, 2.0d) : 0.0d;
            if (upperCase.contains("Y")) {
                dPow += Math.pow(f2 / 9.80665f, 2.0d);
            }
            if (upperCase.contains("Z")) {
                dPow += Math.pow(f3 / 9.80665f, 2.0d);
            }
            return Math.sqrt(dPow);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m20304b() {
            this.f23310i = this.f23305d;
            this.f23311j = this.f23304c;
            this.f23312k = this.f23302a;
            m20302a("Normal");
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.c1$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum c {
        SHAKE_STATUS_START,
        SHAKE_STATUS_STANDBY
    }

    public C6101c1(Context context) {
        super(context);
        this.f23301l = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private b m20284a(ShakeModel shakeModel, String str) {
        if (shakeModel == null) {
            return null;
        }
        StatusParamModel startAmplitude = shakeModel.getStartAmplitude();
        StatusParamModel endAmplitude = shakeModel.getEndAmplitude();
        StatusParamModel count = shakeModel.getCount();
        StatusParamModel axial = shakeModel.getAxial();
        return new b(startAmplitude != null ? AbstractC6531qo.m24043g(m20285a(startAmplitude, str)) : -1.0d, endAmplitude != null ? AbstractC6531qo.m24043g(m20285a(endAmplitude, str)) : -1.0d, count != null ? AbstractC6531qo.m24045i(m20285a(count, str)) : 0, axial != null ? m20285a(axial, str) : "", str);
    }

    /* JADX INFO: renamed from: l */
    private void m20286l() {
        b bVarM20284a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (bVarM20284a = m20284a(interactionModel.getShake(), "Cooling")) == null) {
            return;
        }
        this.f23301l.put("Cooling", bVarM20284a);
    }

    /* JADX INFO: renamed from: m */
    private void m20287m() {
        b bVarM20284a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (bVarM20284a = m20284a(interactionModel.getShake(), "Normal")) == null) {
            return;
        }
        this.f23301l.put("Normal", bVarM20284a);
    }

    /* JADX INFO: renamed from: n */
    private void m20288n() {
        ShakeModel shake;
        b bVarM20284a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (bVarM20284a = m20284a((shake = interactionModel.getShake()), "Passive")) == null) {
            return;
        }
        StatusParamModel startAmplitude = shake.getStartAmplitude();
        StatusParamModel endAmplitude = shake.getEndAmplitude();
        StatusParamModel count = shake.getCount();
        bVarM20284a.m20295a(startAmplitude != null ? AbstractC6531qo.m24030a(startAmplitude.getPassivation(), -1.0d) : -1.0d, endAmplitude != null ? AbstractC6531qo.m24030a(endAmplitude.getPassivation(), -1.0d) : -1.0d, count != null ? AbstractC6531qo.m24045i(count.getPassivation()) : 0);
        bVarM20284a.m20297a(this.f25999f.getPassivationTime(), this.f25999f.getPassivationType());
        this.f23301l.put("Passive", bVarM20284a);
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: e */
    public void mo20164e() {
        this.f23301l.clear();
        m20287m();
        m20288n();
        m20286l();
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: f */
    public InterfaceC6197fd.a mo20165f() {
        return InterfaceC6197fd.a.SHAKE_INTERACTIVE_TRIGGER;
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
            return sensorManager.getDefaultSensor(1);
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
        return (c6447no.m23437a(this.f25999f.getProtectTime()) || c6447no.m23438a(this.f26000g, this.f25999f.getCoolTime())) ? (AbstractC6502pn.b) this.f23301l.get("Cooling") : this.f25999f.getPassivationTime() > 0 ? (AbstractC6502pn.b) this.f23301l.get("Passive") : (AbstractC6502pn.b) this.f23301l.get("Normal");
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: j */
    public void mo20169j() {
        super.mo20169j();
    }

    /* JADX INFO: renamed from: o */
    public long m20289o() {
        return 50L;
    }

    /* JADX INFO: renamed from: a */
    private String m20285a(StatusParamModel statusParamModel, String str) {
        if ("Cooling".equalsIgnoreCase(str)) {
            return statusParamModel.getCool();
        }
        return statusParamModel.getNormal();
    }
}
