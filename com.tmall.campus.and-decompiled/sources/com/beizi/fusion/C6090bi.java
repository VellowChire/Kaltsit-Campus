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

/* JADX INFO: renamed from: com.beizi.fusion.bi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6090bi extends AbstractC6502pn {

    /* JADX INFO: renamed from: l */
    private final Map f23203l;

    /* JADX INFO: renamed from: m */
    private boolean f23204m;

    /* JADX INFO: renamed from: n */
    private boolean f23205n;

    /* JADX INFO: renamed from: o */
    private float[] f23206o;

    /* JADX INFO: renamed from: p */
    private float[] f23207p;

    /* JADX INFO: renamed from: q */
    private float[] f23208q;

    /* JADX INFO: renamed from: r */
    private float[] f23209r;

    /* JADX INFO: renamed from: s */
    private float[] f23210s;

    /* JADX INFO: renamed from: t */
    private float[] f23211t;

    /* JADX INFO: renamed from: u */
    private float[] f23212u;

    /* JADX INFO: renamed from: v */
    private long f23213v;

    /* JADX INFO: renamed from: com.beizi.fusion.bi$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b {

        /* JADX INFO: renamed from: a */
        private final int f23214a;

        /* JADX INFO: renamed from: b */
        private final String f23215b;

        /* JADX INFO: renamed from: c */
        private final double f23216c;

        /* JADX INFO: renamed from: d */
        private final double f23217d;

        /* JADX INFO: renamed from: e */
        private final String f23218e;

        /* JADX INFO: renamed from: f */
        private double f23219f;

        /* JADX INFO: renamed from: g */
        private double f23220g;

        /* JADX INFO: renamed from: h */
        private int f23221h;

        /* JADX INFO: renamed from: i */
        private double f23222i;

        /* JADX INFO: renamed from: j */
        private double f23223j;

        /* JADX INFO: renamed from: k */
        private int f23224k;

        /* JADX INFO: renamed from: l */
        private boolean f23225l;

        /* JADX INFO: renamed from: m */
        private boolean f23226m;

        /* JADX INFO: renamed from: n */
        private long f23227n;

        /* JADX INFO: renamed from: o */
        private int f23228o;

        /* JADX INFO: renamed from: p */
        private int f23229p;

        /* JADX INFO: renamed from: q */
        private double f23230q;

        /* JADX INFO: renamed from: r */
        private e f23231r;

        /* JADX INFO: renamed from: s */
        private long f23232s;

        /* JADX INFO: renamed from: com.beizi.fusion.bi$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6263hn {
            public a(int i, int i2, long j) {
                super(i, i2, j);
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: a */
            public void mo19658a(ValueAnimator valueAnimator) {
                if (b.this.f23228o == 1) {
                    b.this.m20174a(((double) ((Integer) valueAnimator.getAnimatedValue()).intValue()) / 10.0d);
                }
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: b */
            public void mo20193b(Animator animator) {
                b.this.f23229p = 0;
                b.this.m20173a();
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: d */
            public void mo20194d(Animator animator) {
                b.this.f23229p = 0;
                b.this.m20174a(1.0d);
                b bVar = b.this;
                bVar.m20185a(bVar.f23218e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m20187b() {
        }

        private b(double d, double d2, int i, String str, String str2) {
            this.f23225l = false;
            this.f23226m = false;
            this.f23229p = 0;
            this.f23230q = 0.0d;
            this.f23231r = e.SHAKE_STATUS_STANDBY;
            this.f23232s = 0L;
            this.f23218e = str2;
            this.f23217d = d;
            this.f23216c = d2;
            this.f23214a = i;
            this.f23215b = str;
            this.f23224k = i;
            this.f23222i = d;
            this.f23223j = d2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m20188b(SensorEvent sensorEvent) {
            if (this.f23225l) {
                m20190c();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f23232s > C6090bi.this.m20170o()) {
                this.f23232s = jCurrentTimeMillis;
                m20178a(sensorEvent);
            }
        }

        /* JADX INFO: renamed from: c */
        private void m20190c() {
            if (this.f23226m) {
                return;
            }
            this.f23226m = true;
            long j = this.f23227n;
            if (j > 0) {
                new a(10, 1, j).m21953c();
            } else {
                m20173a();
            }
        }

        /* JADX INFO: renamed from: d */
        private void m20191d() {
            View view = C6090bi.this.f25997d;
            if (view == null || !(view instanceof ScopeShakeView)) {
                return;
            }
            ((ScopeShakeView) view).setMaxProgress(this.f23224k);
            ((ScopeShakeView) C6090bi.this.f25997d).setProgress(this.f23229p);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20175a(double d, double d2, int i) {
            this.f23219f = d;
            this.f23220g = d2;
            this.f23221h = i;
            if (i <= 0) {
                i = this.f23214a;
            }
            this.f23224k = i;
            if (d <= 0.0d) {
                d = this.f23217d;
            }
            this.f23222i = d;
            if (d2 <= 0.0d) {
                d2 = this.f23216c;
            }
            this.f23223j = d2;
            this.f23225l = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20177a(long j, int i) {
            this.f23227n = j;
            this.f23228o = i;
        }

        /* JADX INFO: renamed from: a */
        private void m20176a(float f, float[] fArr) {
            if (f > fArr[1]) {
                fArr[1] = f;
            }
            if (f < fArr[0]) {
                fArr[0] = f;
            }
        }

        /* JADX INFO: renamed from: a */
        private void m20178a(SensorEvent sensorEvent) {
            if (C6090bi.this.m23801a(sensorEvent, 1).booleanValue()) {
                float[] fArr = sensorEvent.values;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                double dM20171a = m20171a(f, f2, f3, "XYZ");
                m20176a(f, C6090bi.this.f23209r);
                m20176a(f2, C6090bi.this.f23210s);
                m20176a(f3, C6090bi.this.f23211t);
                m20176a((float) dM20171a, C6090bi.this.f23212u);
                double dM20171a2 = m20171a(f, f2, f3, this.f23215b);
                if (dM20171a < 1.1d || this.f23230q == 0.0d) {
                    this.f23230q = Math.min(dM20171a2, 1.0d);
                }
                double d = dM20171a2 - this.f23230q;
                double d2 = this.f23222i - 1.0d;
                double d3 = this.f23223j - 1.0d;
                if (d >= d2) {
                    this.f23231r = e.SHAKE_STATUS_START;
                    return;
                }
                if (d > d3 || this.f23231r != e.SHAKE_STATUS_START) {
                    return;
                }
                this.f23229p++;
                m20191d();
                this.f23231r = e.SHAKE_STATUS_STANDBY;
                int i = this.f23224k;
                if (i <= 0 || this.f23229p < i) {
                    return;
                }
                C6090bi.this.f23204m = true;
                C6090bi.this.mo20169j();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20185a(String str) {
            KeyEvent.Callback callback = C6090bi.this.f25997d;
            if (callback == null || !(callback instanceof InterfaceC6365le)) {
                return;
            }
            ((InterfaceC6365le) callback).updateByInteractiveStatus(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20173a() {
            this.f23222i = this.f23217d;
            this.f23223j = this.f23216c;
            this.f23224k = this.f23214a;
            m20185a("Normal");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20174a(double d) {
            double d2 = this.f23217d;
            this.f23222i = d2 + ((this.f23219f - d2) * d);
            double d3 = this.f23216c;
            this.f23223j = d3 + ((this.f23220g - d3) * d);
            this.f23224k = this.f23221h;
        }

        /* JADX INFO: renamed from: a */
        private double m20171a(float f, float f2, float f3, String str) {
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
    }

    /* JADX INFO: renamed from: com.beizi.fusion.bi$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c {

        /* JADX INFO: renamed from: a */
        private final float f23235a;

        /* JADX INFO: renamed from: b */
        private final int f23236b;

        /* JADX INFO: renamed from: c */
        private float f23237c;

        /* JADX INFO: renamed from: d */
        private float f23238d;

        /* JADX INFO: renamed from: e */
        private float f23239e;

        /* JADX INFO: renamed from: f */
        private float f23240f;

        /* JADX INFO: renamed from: g */
        private long f23241g;

        /* JADX INFO: renamed from: h */
        private int f23242h;

        /* JADX INFO: renamed from: i */
        private int f23243i;

        /* JADX INFO: renamed from: j */
        private boolean f23244j;

        /* JADX INFO: renamed from: k */
        private boolean f23245k;

        /* JADX INFO: renamed from: l */
        private int f23246l;

        /* JADX INFO: renamed from: m */
        private long f23247m;

        /* JADX INFO: renamed from: com.beizi.fusion.bi$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6263hn {
            public a(int i, int i2, long j) {
                super(i, i2, j);
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: a */
            public void mo19658a(ValueAnimator valueAnimator) {
                if (c.this.f23242h == 1) {
                    c.this.m20196a(((double) ((Integer) valueAnimator.getAnimatedValue()).intValue()) / 10.0d);
                }
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: b */
            public void mo20193b(Animator animator) {
                c.this.m20195a();
            }

            @Override // com.beizi.fusion.AbstractC6263hn
            /* JADX INFO: renamed from: d */
            public void mo20194d(Animator animator) {
                c.this.m20196a(1.0d);
            }
        }

        private c(int i) {
            this.f23235a = 1.0E-9f;
            this.f23238d = 0.0f;
            this.f23239e = 0.0f;
            this.f23240f = 0.0f;
            this.f23247m = 0L;
            this.f23236b = i;
            this.f23246l = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m20209b(SensorEvent sensorEvent) {
            if (this.f23244j) {
                m20210c();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f23247m > C6090bi.this.m20170o()) {
                this.f23247m = jCurrentTimeMillis;
                m20200a(sensorEvent);
            }
        }

        /* JADX INFO: renamed from: c */
        private void m20210c() {
            if (this.f23245k) {
                return;
            }
            this.f23245k = true;
            long j = this.f23241g;
            if (j > 0) {
                new a(10, 1, j).m21953c();
            } else {
                m20195a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20196a(double d) {
            int i = this.f23236b;
            this.f23246l = (int) (((double) i) + (((double) (this.f23243i - i)) * d));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20195a() {
            this.f23246l = this.f23236b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20198a(int i) {
            this.f23244j = true;
            this.f23243i = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20199a(long j, int i) {
            this.f23241g = j;
            this.f23242h = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m20208b() {
            this.f23237c = 0.0f;
            C6090bi.this.f23206o = new float[2];
            C6090bi.this.f23207p = new float[2];
            C6090bi.this.f23208q = new float[2];
        }

        /* JADX INFO: renamed from: a */
        private void m20200a(SensorEvent sensorEvent) {
            if (C6090bi.this.m23801a(sensorEvent, 4).booleanValue()) {
                float f = this.f23237c;
                if (f != 0.0f) {
                    float[] fArr = sensorEvent.values;
                    float f2 = fArr[0];
                    float f3 = fArr[1];
                    float f4 = fArr[2];
                    float f5 = (sensorEvent.timestamp - f) * 1.0E-9f;
                    this.f23238d += (float) Math.toDegrees(f2 * f5);
                    this.f23239e += (float) Math.toDegrees(f3 * f5);
                    this.f23240f += (float) Math.toDegrees(f4 * f5);
                    m20197a(this.f23238d, C6090bi.this.f23206o);
                    m20197a(this.f23239e, C6090bi.this.f23207p);
                    m20197a(this.f23240f, C6090bi.this.f23208q);
                    if (m20206a(C6090bi.this.f23206o) || m20206a(C6090bi.this.f23207p) || m20206a(C6090bi.this.f23208q)) {
                        C6090bi.this.f23205n = true;
                        C6090bi.this.mo20169j();
                    }
                }
                this.f23237c = sensorEvent.timestamp;
            }
        }

        /* JADX INFO: renamed from: a */
        private void m20197a(float f, float[] fArr) {
            if (f > 0.0f) {
                if (f > fArr[1]) {
                    fArr[1] = f;
                }
            } else if (f < fArr[0]) {
                fArr[0] = f;
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m20206a(float[] fArr) {
            return Math.abs(fArr[0]) >= ((float) this.f23246l) && Math.abs(fArr[1]) >= ((float) this.f23246l);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.bi$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements AbstractC6502pn.b {

        /* JADX INFO: renamed from: a */
        private final b f23250a;

        /* JADX INFO: renamed from: b */
        private final c f23251b;

        private d(double d, double d2, int i, String str, String str2, int i2) {
            this.f23250a = new b(d, d2, i, str, str2);
            this.f23251b = new c(i2);
        }

        @Override // com.beizi.fusion.AbstractC6502pn.b
        /* JADX INFO: renamed from: a */
        public void mo20215a(SensorEvent sensorEvent) {
            if (C6090bi.this.f23213v == 0) {
                C6090bi.this.f23213v = System.currentTimeMillis();
            }
            if (C6090bi.this.m23801a(sensorEvent, 4).booleanValue()) {
                this.f23251b.m20209b(sensorEvent);
            }
            if (C6090bi.this.m23801a(sensorEvent, 1).booleanValue()) {
                this.f23250a.m20188b(sensorEvent);
            }
        }

        @Override // com.beizi.fusion.AbstractC6502pn.b
        /* JADX INFO: renamed from: a */
        public void mo20214a() {
            C6090bi.this.f23204m = false;
            C6090bi.this.f23205n = false;
            C6090bi.this.f23213v = 0L;
            this.f23250a.m20187b();
            this.f23251b.m20208b();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.bi$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum e {
        SHAKE_STATUS_START,
        SHAKE_STATUS_STANDBY
    }

    public C6090bi(Context context) {
        super(context);
        this.f23203l = new HashMap();
        this.f23204m = false;
        this.f23205n = false;
        this.f23206o = new float[2];
        this.f23207p = new float[2];
        this.f23208q = new float[2];
        this.f23209r = new float[2];
        this.f23210s = new float[2];
        this.f23211t = new float[2];
        this.f23212u = new float[2];
        this.f23213v = 0L;
    }

    /* JADX INFO: renamed from: l */
    private void m20161l() {
        d dVarM20146a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (dVarM20146a = m20146a(interactionModel.getShake(), "Cooling")) == null) {
            return;
        }
        this.f23203l.put("Cooling", dVarM20146a);
    }

    /* JADX INFO: renamed from: m */
    private void m20162m() {
        d dVarM20146a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (dVarM20146a = m20146a(interactionModel.getShake(), "Normal")) == null) {
            return;
        }
        this.f23203l.put("Normal", dVarM20146a);
    }

    /* JADX INFO: renamed from: n */
    private void m20163n() {
        ShakeModel shake;
        d dVarM20146a;
        InteractionModel interactionModel = this.f25999f;
        if (interactionModel == null || (dVarM20146a = m20146a((shake = interactionModel.getShake()), "Passive")) == null) {
            return;
        }
        StatusParamModel startAmplitude = shake.getStartAmplitude();
        StatusParamModel endAmplitude = shake.getEndAmplitude();
        StatusParamModel count = shake.getCount();
        StatusParamModel regulatoryAngle = shake.getRegulatoryAngle();
        double dM24030a = startAmplitude != null ? AbstractC6531qo.m24030a(startAmplitude.getPassivation(), -1.0d) : -1.0d;
        double dM24030a2 = endAmplitude != null ? AbstractC6531qo.m24030a(endAmplitude.getPassivation(), -1.0d) : -1.0d;
        int iM24045i = count != null ? AbstractC6531qo.m24045i(count.getPassivation()) : 0;
        int iM24045i2 = regulatoryAngle != null ? AbstractC6531qo.m24045i(regulatoryAngle.getPassivation()) : 0;
        dVarM20146a.f23250a.m20177a(this.f25999f.getPassivationTime(), this.f25999f.getPassivationType());
        dVarM20146a.f23250a.m20175a(dM24030a, dM24030a2, iM24045i);
        dVarM20146a.f23251b.m20199a(this.f25999f.getPassivationTime(), this.f25999f.getPassivationType());
        dVarM20146a.f23251b.m20198a(iM24045i2);
        this.f23203l.put("Passive", dVarM20146a);
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: i */
    public AbstractC6502pn.b mo20168i() {
        if (this.f25999f == null) {
            return null;
        }
        C6447no c6447no = (C6447no) C6744wp.m25561a().m25701b(this.f25995b);
        return (c6447no.m23437a(this.f25999f.getProtectTime()) || c6447no.m23438a(this.f26000g, this.f25999f.getCoolTime())) ? (AbstractC6502pn.b) this.f23203l.get("Cooling") : this.f25999f.getPassivationTime() > 0 ? (AbstractC6502pn.b) this.f23203l.get("Passive") : (AbstractC6502pn.b) this.f23203l.get("Normal");
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: j */
    public void mo20169j() {
        if (this.f23204m && this.f23205n) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f23213v;
            this.f25787k.mo23543a(1, m20144a(this.f23209r), m20144a(this.f23210s), m20144a(this.f23211t), this.f23212u[1], jCurrentTimeMillis);
            InterfaceC6817ze interfaceC6817ze = this.f25787k;
            float f = this.f23206o[1];
            float f2 = this.f23207p[1];
            interfaceC6817ze.mo23543a(4, f, f2, f2, 0.0f, jCurrentTimeMillis);
            super.mo20169j();
        }
    }

    /* JADX INFO: renamed from: o */
    public long m20170o() {
        return 50L;
    }

    @Override // com.beizi.fusion.AbstractC6537r3
    /* JADX INFO: renamed from: e */
    public void mo20164e() {
        this.f23203l.clear();
        m20162m();
        m20163n();
        m20161l();
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: f */
    public InterfaceC6197fd.a mo20165f() {
        return InterfaceC6197fd.a.SHAKE_INTERACTIVE_TRIGGER;
    }

    @Override // com.beizi.fusion.AbstractC6502pn
    /* JADX INFO: renamed from: g */
    public Sensor[] mo20166g() {
        SensorManager sensorManager = this.f25785i;
        if (sensorManager == null) {
            return null;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(4);
        if (defaultSensor != null) {
            return new Sensor[]{defaultSensor};
        }
        this.f23205n = true;
        return null;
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

    /* JADX INFO: renamed from: a */
    private d m20146a(ShakeModel shakeModel, String str) {
        if (shakeModel == null) {
            return null;
        }
        StatusParamModel startAmplitude = shakeModel.getStartAmplitude();
        StatusParamModel endAmplitude = shakeModel.getEndAmplitude();
        StatusParamModel count = shakeModel.getCount();
        StatusParamModel axial = shakeModel.getAxial();
        StatusParamModel regulatoryAngle = shakeModel.getRegulatoryAngle();
        return new d(startAmplitude != null ? AbstractC6531qo.m24043g(m20147a(startAmplitude, str)) : -1.0d, endAmplitude != null ? AbstractC6531qo.m24043g(m20147a(endAmplitude, str)) : -1.0d, count != null ? AbstractC6531qo.m24045i(m20147a(count, str)) : 0, axial != null ? m20147a(axial, str) : "", str, regulatoryAngle != null ? AbstractC6531qo.m24045i(m20147a(regulatoryAngle, str)) : 0);
    }

    /* JADX INFO: renamed from: a */
    private String m20147a(StatusParamModel statusParamModel, String str) {
        if ("Cooling".equalsIgnoreCase(str)) {
            return statusParamModel.getCool();
        }
        return statusParamModel.getNormal();
    }

    /* JADX INFO: renamed from: a */
    private float m20144a(float[] fArr) {
        return Math.max(Math.abs(fArr[0]), Math.abs(fArr[1]));
    }
}
