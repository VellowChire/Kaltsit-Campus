package com.byazt.p505ln;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ln.pw */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 34})
public class C8825pw implements SensorEventListener {

    /* JADX INFO: renamed from: tc */
    public static AbstractC8833ww f39138tc;

    /* JADX INFO: renamed from: a */
    public volatile long f39139a;

    /* JADX INFO: renamed from: ab */
    public float f39140ab;

    /* JADX INFO: renamed from: au */
    public t f39141au;

    /* JADX INFO: renamed from: cz */
    public Sensor f39146cz;

    /* JADX INFO: renamed from: dd */
    public boolean f39147dd;

    /* JADX INFO: renamed from: dg */
    public int f39148dg;

    /* JADX INFO: renamed from: dt */
    public float f39149dt;

    /* JADX INFO: renamed from: e */
    public int f39150e;

    /* JADX INFO: renamed from: f */
    public float f39152f;

    /* JADX INFO: renamed from: h */
    public Sensor f39157h;

    /* JADX INFO: renamed from: i */
    public float f39158i;

    /* JADX INFO: renamed from: jq */
    public float f39160jq;

    /* JADX INFO: renamed from: k */
    public float f39163k;

    /* JADX INFO: renamed from: lg */
    public Sensor f39165lg;

    /* JADX INFO: renamed from: mj */
    public volatile long f39168mj;

    /* JADX INFO: renamed from: qa */
    public Sensor f39177qa;

    /* JADX INFO: renamed from: t */
    public float f39181t;

    /* JADX INFO: renamed from: tn */
    public int f39183tn;

    /* JADX INFO: renamed from: ww */
    public float f39187ww;

    /* JADX INFO: renamed from: xj */
    public JSONObject f39188xj;

    /* JADX INFO: renamed from: xp */
    public Context f39189xp;

    /* JADX INFO: renamed from: z */
    public InterfaceC8836z f39193z;

    /* JADX INFO: renamed from: vf */
    public final long f39185vf = 2000;

    /* JADX INFO: renamed from: w */
    public boolean f39186w = false;

    /* JADX INFO: renamed from: y */
    public float f39190y = 13.0f;

    /* JADX INFO: renamed from: g */
    public float f39155g = 50.0f;

    /* JADX INFO: renamed from: fo */
    public int f39154fo = 0;

    /* JADX INFO: renamed from: l */
    public vf f39164l = null;

    /* JADX INFO: renamed from: ju */
    public a f39162ju = null;

    /* JADX INFO: renamed from: c */
    public final long f39144c = 500;

    /* JADX INFO: renamed from: ot */
    public volatile long f39173ot = 0;

    /* JADX INFO: renamed from: cp */
    public volatile boolean f39145cp = false;

    /* JADX INFO: renamed from: p */
    public volatile boolean f39174p = false;

    /* JADX INFO: renamed from: pw */
    public final float f39176pw = 1.0E-9f;

    /* JADX INFO: renamed from: td */
    public float[] f39182td = new float[3];

    /* JADX INFO: renamed from: yz */
    public long f39192yz = 0;

    /* JADX INFO: renamed from: mg */
    public float f39167mg = 0.0f;

    /* JADX INFO: renamed from: gn */
    public float f39156gn = 4.0f;

    /* JADX INFO: renamed from: n */
    public float f39170n = 0.0f;

    /* JADX INFO: renamed from: r */
    public float[] f39178r = new float[3];

    /* JADX INFO: renamed from: s */
    public final float f39179s = 0.0f;

    /* JADX INFO: renamed from: fj */
    public boolean f39153fj = false;

    /* JADX INFO: renamed from: po */
    public boolean f39175po = false;

    /* JADX INFO: renamed from: mp */
    public boolean f39169mp = false;

    /* JADX INFO: renamed from: m */
    public boolean f39166m = false;

    /* JADX INFO: renamed from: bp */
    public int f39143bp = 0;

    /* JADX INFO: renamed from: oi */
    public int f39172oi = 0;

    /* JADX INFO: renamed from: sh */
    public int f39180sh = 0;

    /* JADX INFO: renamed from: yq */
    public int f39191yq = 0;

    /* JADX INFO: renamed from: em */
    public int f39151em = 0;

    /* JADX INFO: renamed from: if */
    public int f39159if = 0;

    /* JADX INFO: renamed from: jr */
    public boolean f39161jr = false;

    /* JADX INFO: renamed from: b */
    public int f39142b = 0;

    /* JADX INFO: renamed from: o */
    public int f39171o = 0;

    /* JADX INFO: renamed from: u */
    public float f39184u = 0.0f;

    /* JADX INFO: renamed from: com.byazt.ln.pw$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo41117vf(float f, float f2, float f3);
    }

    /* JADX INFO: renamed from: com.byazt.ln.pw$t */
    public interface t {
        /* JADX INFO: renamed from: vf */
        void mo41118vf();
    }

    /* JADX INFO: renamed from: com.byazt.ln.pw$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo29568vf(int i);
    }

    /* JADX INFO: renamed from: vf */
    private float m41080vf(double d) {
        if (d <= 0.0d || d > 180.0d) {
            d = 50.0d;
        }
        return (float) d;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41090vf(float f, float f2) {
        return f2 > 0.0f && f > f2;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41091vf(int i, int i2) {
        return (i | i2) == 3;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41092vf(int i, int i2, int i3) {
        return i2 == 3 && (i | i3) == 3;
    }

    /* JADX INFO: renamed from: w */
    private int m41096w(float f) {
        return f < 0.0f ? 1 : 2;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public C8825pw(Context context, int i, boolean z) {
        this.f39193z = null;
        this.f39147dd = z;
        this.f39150e = i;
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.f39189xp = applicationContext;
        if (applicationContext == null) {
            return;
        }
        C8826qa.m41136vf("xgc_cus", "cus:" + z);
        if (z) {
            this.f39193z = C8815i.m41010vf(context);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41113vf(boolean z) {
        Context context;
        StringBuilder sb = new StringBuilder("cus:");
        sb.append(z);
        sb.append(" m:");
        sb.append(this.f39147dd);
        sb.append(" equ:");
        sb.append(this.f39193z != null);
        C8826qa.m41136vf("xgcc", sb.toString());
        if (!z) {
            InterfaceC8836z interfaceC8836z = this.f39193z;
            if (interfaceC8836z != null) {
                interfaceC8836z.mo41014vf(this);
                this.f39193z = null;
                return;
            }
            return;
        }
        if (this.f39147dd || this.f39193z != null || (context = this.f39189xp) == null) {
            return;
        }
        this.f39193z = C8815i.m41010vf(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m41111vf(vf vfVar) {
        this.f39164l = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m41109vf(a aVar) {
        this.f39162ju = aVar;
    }

    /* JADX INFO: renamed from: a */
    private boolean m41066a() {
        InterfaceC8836z interfaceC8836z = this.f39193z;
        if (interfaceC8836z == null) {
            return false;
        }
        try {
            if (this.f39154fo == 4) {
                return m41079t();
            }
            if (this.f39157h == null) {
                this.f39157h = interfaceC8836z.mo41013vf(1);
            }
            boolean zMo41015vf = this.f39193z.mo41015vf(this, this.f39157h, 3);
            m41097w();
            return zMo41015vf;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m41079t() {
        int i;
        InterfaceC8836z interfaceC8836z = this.f39193z;
        boolean zMo41015vf = false;
        if (interfaceC8836z == null) {
            return false;
        }
        try {
            if (this.f39183tn == 0) {
                if (this.f39165lg == null) {
                    this.f39165lg = interfaceC8836z.mo41013vf(15);
                }
                this.f39186w = false;
                zMo41015vf = this.f39193z.mo41015vf(this, this.f39165lg, 1);
            }
            int i2 = this.f39183tn;
            if (i2 == 3 || i2 == 2 || i2 == 4 || i2 == 7) {
                if (this.f39177qa == null) {
                    this.f39177qa = this.f39193z.mo41013vf(4);
                }
                float f = this.f39156gn;
                if (f != 0.0f && ((i = this.f39183tn) == 2 || i == 4)) {
                    this.f39184u = (float) Math.pow(f, 2.0d);
                    if (this.f39146cz == null) {
                        this.f39146cz = this.f39193z.mo41013vf(10);
                    }
                    this.f39193z.mo41015vf(this, this.f39146cz, 1);
                }
                zMo41015vf = this.f39193z.mo41015vf(this, this.f39177qa, 1);
            }
            m41076mj();
        } catch (Throwable unused) {
        }
        return zMo41015vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41087vf(AbstractC8833ww abstractC8833ww) {
        f39138tc = abstractC8833ww;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41115vf(int i) {
        AbstractC8833ww abstractC8833ww;
        m41073g(i);
        if (i > 0 && (abstractC8833ww = f39138tc) != null && !abstractC8833ww.mo41177vf(i)) {
            f39138tc.m41176vf(i, hashCode(), new Runnable() { // from class: com.byazt.ln.pw.1
                @Override // java.lang.Runnable
                public void run() {
                    C8825pw.this.m41070dt();
                }
            });
            return true;
        }
        return m41070dt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public boolean m41070dt() {
        if (this.f39193z == null || this.f39161jr) {
            return false;
        }
        int i = this.f39150e;
        if (i == 1) {
            return m41066a();
        }
        if (i == 2) {
            return m41079t();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m41101a(int i) {
        m41074i();
        this.f39148dg = i;
        AbstractC8833ww abstractC8833ww = f39138tc;
        if (abstractC8833ww != null) {
            abstractC8833ww.m41175vf(i, hashCode());
        }
        m41071fo();
    }

    /* JADX INFO: renamed from: i */
    private void m41074i() {
        InterfaceC8836z interfaceC8836z = this.f39193z;
        if (interfaceC8836z == null) {
            return;
        }
        interfaceC8836z.mo41014vf(this);
    }

    /* JADX INFO: renamed from: t */
    public void m41106t(int i) {
        this.f39161jr = false;
        m41115vf(i);
    }

    /* JADX INFO: renamed from: dt */
    public void m41103dt(int i) {
        this.f39161jr = true;
        m41101a(i);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        t tVar = this.f39141au;
        if (tVar != null) {
            tVar.mo41118vf();
        }
        int type = sensorEvent.sensor.getType();
        float[] fArr = sensorEvent.values;
        if (fArr == null || fArr.length < 3) {
            return;
        }
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[1]);
        float fAbs3 = Math.abs(fArr[2]);
        if (type == 1) {
            if (this.f39164l == null || System.currentTimeMillis() - this.f39139a <= 2000) {
                return;
            }
            int i = this.f39154fo;
            if (i == 1) {
                double dSqrt = Math.sqrt(Math.pow(fAbs, 2.0d) + Math.pow(fAbs2, 2.0d) + Math.pow(fAbs3, 2.0d));
                m41088vf(dSqrt > ((double) this.f39190y), dSqrt, sensorEvent);
                return;
            } else if (i == 2) {
                m41065a(Math.sqrt((Math.pow((double) fAbs, 2.0d) + Math.pow((double) fAbs2, 2.0d)) + Math.pow((double) fAbs3, 2.0d)) > ((double) this.f39190y), sensorEvent);
                return;
            } else if (i == 3) {
                m41089vf(Math.sqrt((Math.pow((double) fAbs, 2.0d) + Math.pow((double) fAbs2, 2.0d)) + Math.pow((double) fAbs3, 2.0d)) > ((double) this.f39190y), sensorEvent);
                return;
            } else {
                double dM41081vf = m41081vf(fAbs, fAbs2, fAbs3);
                m41088vf(dM41081vf > ((double) this.f39190y), dM41081vf, sensorEvent);
                return;
            }
        }
        if (type == 4) {
            int i2 = this.f39183tn;
            if (i2 == 3) {
                m41063a(sensorEvent);
                return;
            } else {
                if (i2 == 2 || i2 == 4 || i2 == 7) {
                    m41086vf(sensorEvent);
                    return;
                }
                return;
            }
        }
        if (type == 10) {
            float[] fArr2 = sensorEvent.values;
            this.f39170n = (float) (Math.pow(fArr2[0], 2.0d) + Math.pow(fArr2[1], 2.0d) + Math.pow(fArr2[2], 2.0d));
            return;
        }
        if (type != 15) {
            return;
        }
        float fAbs4 = Math.abs(fArr[0]);
        float fAbs5 = Math.abs(fArr[1]);
        float fAbs6 = Math.abs(fArr[2]);
        a aVar = this.f39162ju;
        if (aVar != null) {
            aVar.mo41117vf(fArr[0], fArr[1], fArr[2]);
        }
        if (fAbs4 == 0.0f && fAbs5 == 0.0f && fAbs6 == 0.0f) {
            return;
        }
        if (!this.f39186w) {
            this.f39186w = true;
            this.f39181t = fAbs4;
            this.f39149dt = fAbs5;
            this.f39158i = fAbs6;
            return;
        }
        float fAbs7 = Math.abs(fAbs4 - this.f39181t) * 180.0f;
        float fAbs8 = Math.abs(fAbs5 - this.f39149dt) * 180.0f;
        float fAbs9 = Math.abs(fAbs6 - this.f39158i) * 180.0f;
        float[] fArr3 = {fAbs7, fAbs8, fAbs9};
        if (this.f39153fj) {
            boolean z = this.f39175po && fAbs7 > this.f39140ab;
            boolean z2 = this.f39169mp && fAbs8 > this.f39152f;
            boolean z3 = this.f39166m && fAbs9 > this.f39163k;
            if ((z || z2 || z3) && this.f39164l != null && System.currentTimeMillis() - this.f39168mj > 2000) {
                m41085vf(2, fArr3);
                m41098y(11);
                this.f39164l.mo29568vf(getType());
                this.f39168mj = System.currentTimeMillis();
                this.f39186w = false;
                return;
            }
            return;
        }
        float f = this.f39155g;
        if ((fAbs7 > f || fAbs8 > f || fAbs9 > f) && this.f39164l != null && System.currentTimeMillis() - this.f39168mj > 2000) {
            m41085vf(2, fArr3);
            m41098y(11);
            this.f39164l.mo29568vf(getType());
            this.f39168mj = System.currentTimeMillis();
            this.f39186w = false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41086vf(SensorEvent sensorEvent) {
        if (this.f39192yz != 0) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = (sensorEvent.timestamp - r0) * 1.0E-9f;
            float f5 = this.f39167mg;
            if (f5 != 0.0f) {
                if (!m41067a(f5, f) || !m41067a(this.f39167mg, f2) || !m41067a(this.f39167mg, f3)) {
                    m41064a(true);
                } else {
                    m41083vf(f, f2, f3, f4);
                }
            } else {
                float f6 = this.f39184u;
                if (f6 != 0.0f && this.f39170n >= f6) {
                    m41064a(true);
                } else {
                    m41083vf(f, f2, f3, f4);
                }
            }
            if (this.f39183tn == 7) {
                m41077mj(this.f39155g);
            } else {
                m41069dt(this.f39155g);
            }
            a aVar = this.f39162ju;
            if (aVar != null) {
                float[] fArr2 = this.f39178r;
                aVar.mo41117vf(fArr2[0], fArr2[1], fArr2[2]);
            }
        }
        this.f39192yz = sensorEvent.timestamp;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m41063a(SensorEvent sensorEvent) {
        a aVar;
        float f = this.f39187ww;
        if (f != 0.0f) {
            float f2 = (sensorEvent.timestamp - f) * 1.0E-9f;
            float[] fArr = this.f39182td;
            float f3 = fArr[0];
            float[] fArr2 = sensorEvent.values;
            float f4 = f3 + (fArr2[0] * f2);
            fArr[0] = f4;
            fArr[1] = fArr[1] + (fArr2[1] * f2);
            fArr[2] = fArr[2] + (fArr2[2] * f2);
            float fAbs = Math.abs((float) Math.toDegrees(f4));
            float fAbs2 = Math.abs((float) Math.toDegrees(this.f39182td[1]));
            float fAbs3 = Math.abs((float) Math.toDegrees(this.f39182td[2]));
            if (this.f39153fj) {
                boolean z = this.f39175po && m41090vf(fAbs, this.f39140ab);
                boolean z2 = this.f39169mp && m41090vf(fAbs2, this.f39152f);
                boolean z3 = this.f39166m && m41090vf(fAbs3, this.f39163k);
                if (z || z2 || z3) {
                    m41085vf(2, this.f39182td);
                    float[] fArr3 = this.f39182td;
                    fArr3[0] = 0.0f;
                    fArr3[1] = 0.0f;
                    fArr3[2] = 0.0f;
                    if (System.currentTimeMillis() - this.f39168mj > 2000) {
                        if (this.f39164l != null) {
                            m41098y(11);
                            this.f39164l.mo29568vf(getType());
                        }
                        this.f39168mj = System.currentTimeMillis();
                    }
                }
                aVar = this.f39162ju;
                if (aVar != null) {
                    float[] fArr4 = this.f39182td;
                    aVar.mo41117vf(fArr4[0], fArr4[1], fArr4[2]);
                }
            } else {
                if (m41090vf(fAbs, this.f39155g) || m41090vf(fAbs2, this.f39155g) || m41090vf(fAbs3, this.f39155g)) {
                    m41085vf(2, this.f39182td);
                    float[] fArr5 = this.f39182td;
                    fArr5[0] = 0.0f;
                    fArr5[1] = 0.0f;
                    fArr5[2] = 0.0f;
                    if (System.currentTimeMillis() - this.f39168mj > 2000) {
                    }
                }
                aVar = this.f39162ju;
                if (aVar != null) {
                }
            }
        }
        this.f39187ww = sensorEvent.timestamp;
    }

    /* JADX INFO: renamed from: dt */
    private void m41069dt(float f) {
        boolean z = this.f39183tn == 4;
        if (!m41094vf(z, f) || System.currentTimeMillis() - this.f39168mj <= 2000) {
            return;
        }
        if (this.f39164l != null) {
            m41098y(z ? 12 : 11);
            this.f39164l.mo29568vf(getType());
        }
        this.f39168mj = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41094vf(boolean z, float f) {
        float fAbs = Math.abs((float) Math.toDegrees(this.f39178r[0]));
        float fAbs2 = Math.abs((float) Math.toDegrees(this.f39178r[1]));
        float fAbs3 = Math.abs((float) Math.toDegrees(this.f39178r[2]));
        if (this.f39153fj) {
            boolean z2 = this.f39175po && m41090vf(fAbs, this.f39140ab);
            boolean z3 = this.f39169mp && m41090vf(fAbs2, this.f39152f);
            boolean z4 = this.f39166m && m41090vf(fAbs3, this.f39163k);
            if (!z2 && !z3 && !z4) {
                return false;
            }
            m41085vf(2, this.f39178r);
            return m41095vf(z, z2, z3, z4);
        }
        boolean zM41090vf = m41090vf(fAbs, f);
        boolean zM41090vf2 = m41090vf(fAbs2, f);
        boolean zM41090vf3 = m41090vf(fAbs3, f);
        if (!zM41090vf && !zM41090vf2 && !zM41090vf3) {
            return false;
        }
        m41085vf(2, this.f39178r);
        return m41095vf(z, zM41090vf, zM41090vf2, zM41090vf3);
    }

    /* JADX INFO: renamed from: vf */
    private void m41083vf(float f, float f2, float f3, float f4) {
        float[] fArr = this.f39178r;
        fArr[0] = fArr[0] + (f * f4);
        fArr[1] = fArr[1] + (f2 * f4);
        fArr[2] = fArr[2] + (f3 * f4);
    }

    /* JADX INFO: renamed from: a */
    private boolean m41067a(float f, float f2) {
        return Math.abs(f2) < f;
    }

    /* JADX INFO: renamed from: a */
    private void m41064a(boolean z) {
        float[] fArr = this.f39178r;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
    }

    /* JADX INFO: renamed from: vf */
    public void m41108vf(float f) {
        this.f39190y = f;
    }

    /* JADX INFO: renamed from: vf */
    public void m41110vf(t tVar) {
        this.f39141au = tVar;
    }

    /* JADX INFO: renamed from: a */
    public void m41100a(float f) {
        this.f39155g = f;
    }

    /* JADX INFO: renamed from: vf */
    public void m41112vf(JSONObject jSONObject) {
        if (this.f39150e != 2) {
            return;
        }
        this.f39188xj = jSONObject;
        if (jSONObject == null) {
            this.f39175po = false;
            this.f39169mp = false;
            this.f39166m = false;
        } else {
            this.f39175po = jSONObject.has("x_threshold");
            this.f39140ab = m41080vf(this.f39188xj.optDouble("x_threshold", 50.0d));
            this.f39169mp = this.f39188xj.has("y_threshold");
            this.f39152f = m41080vf(this.f39188xj.optDouble("y_threshold", 50.0d));
            this.f39166m = this.f39188xj.has("z_threshold");
            this.f39163k = m41080vf(this.f39188xj.optDouble("z_threshold", 50.0d));
        }
        this.f39153fj = this.f39175po || this.f39169mp || this.f39166m;
    }

    /* JADX INFO: renamed from: a */
    public void m41102a(JSONObject jSONObject) {
        if (this.f39150e != 2) {
            return;
        }
        if (jSONObject == null) {
            this.f39171o = 0;
        } else {
            this.f39171o = jSONObject.optInt("double_direct_match", 0);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m41107t(JSONObject jSONObject) {
        if (this.f39150e != 1) {
            return;
        }
        if (jSONObject == null) {
            this.f39142b = 0;
            this.f39171o = 0;
        } else {
            this.f39142b = jSONObject.optInt("double_direct_conf", 0);
            this.f39171o = jSONObject.optInt("double_direct_match", 0);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m41104i(int i) {
        this.f39154fo = i;
    }

    /* JADX INFO: renamed from: w */
    private void m41097w() {
        this.f39173ot = 0L;
        this.f39145cp = false;
        this.f39174p = false;
        this.f39143bp = 0;
        this.f39172oi = 0;
        this.f39180sh = 0;
        this.f39191yq = 0;
        this.f39151em = 0;
        this.f39159if = 0;
    }

    /* JADX INFO: renamed from: mj */
    private void m41076mj() {
        this.f39143bp = 0;
        this.f39172oi = 0;
        this.f39180sh = 0;
    }

    /* JADX INFO: renamed from: i */
    private void m41075i(float f) {
        if (System.currentTimeMillis() - this.f39173ot >= 500) {
            this.f39145cp = false;
            m41072g();
        } else if (f >= this.f39160jq) {
            this.f39145cp = true;
            m41072g();
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41114vf() {
        return this.f39145cp;
    }

    /* JADX INFO: renamed from: y */
    private boolean m41099y() {
        return this.f39160jq > this.f39190y;
    }

    /* JADX INFO: renamed from: mj */
    private void m41078mj(int i) {
        if (this.f39164l != null) {
            m41098y(i);
            this.f39164l.mo29568vf(getType());
        }
        this.f39139a = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: g */
    private void m41072g() {
        m41078mj(1);
        this.f39173ot = 0L;
        this.f39174p = false;
    }

    /* JADX INFO: renamed from: vf */
    private float m41081vf(float f, float f2, float f3) {
        return Math.max(Math.max(f2, f), f3);
    }

    /* JADX INFO: renamed from: t */
    public void m41105t(float f) {
        this.f39160jq = f;
    }

    /* JADX INFO: renamed from: w */
    public void m41116w(int i) {
        InterfaceC8836z interfaceC8836z = this.f39193z;
        if (interfaceC8836z == null) {
            return;
        }
        if (i == 3 || i == 2 || i == 4 || i == 7) {
            if (this.f39177qa == null && interfaceC8836z != null) {
                this.f39177qa = interfaceC8836z.mo41013vf(4);
            }
            if (this.f39177qa != null) {
                this.f39183tn = i;
                return;
            }
        }
        this.f39183tn = 0;
    }

    /* JADX INFO: renamed from: vf */
    private void m41088vf(boolean z, double d, SensorEvent sensorEvent) {
        if (!m41099y() && z) {
            m41078mj(1);
        } else if (z) {
            this.f39173ot = System.currentTimeMillis();
            this.f39174p = true;
            m41075i((float) d);
        } else if (this.f39174p && System.currentTimeMillis() - this.f39173ot >= 500) {
            this.f39145cp = false;
            m41072g();
        }
        if (z) {
            m41085vf(1, sensorEvent.values);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41089vf(boolean z, SensorEvent sensorEvent) {
        if (z) {
            float[] fArr = sensorEvent.values;
            int iM41082vf = m41082vf(fArr[0], this.f39143bp);
            int iM41082vf2 = m41082vf(fArr[1], this.f39172oi);
            int iM41082vf3 = m41082vf(fArr[2], this.f39180sh);
            if (m41068a(iM41082vf, iM41082vf2, iM41082vf3, false)) {
                m41084vf(iM41082vf, iM41082vf2, iM41082vf3, true);
                m41078mj(3);
            } else {
                this.f39143bp |= iM41082vf;
                if (iM41082vf <= 0) {
                    iM41082vf = this.f39191yq;
                }
                this.f39191yq = iM41082vf;
                this.f39172oi |= iM41082vf2;
                if (iM41082vf2 <= 0) {
                    iM41082vf2 = this.f39151em;
                }
                this.f39151em = iM41082vf2;
                this.f39180sh |= iM41082vf3;
                if (iM41082vf3 <= 0) {
                    iM41082vf3 = this.f39159if;
                }
                this.f39159if = iM41082vf3;
            }
            m41085vf(1, sensorEvent.values);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41065a(boolean z, SensorEvent sensorEvent) {
        if (z) {
            float[] fArr = sensorEvent.values;
            int iM41082vf = m41082vf(fArr[0], this.f39143bp);
            int iM41082vf2 = m41082vf(fArr[1], this.f39172oi);
            int iM41082vf3 = m41082vf(fArr[2], this.f39180sh);
            if (m41068a(iM41082vf, iM41082vf2, iM41082vf3, true)) {
                m41084vf(iM41082vf, iM41082vf2, iM41082vf3, true);
                m41078mj(2);
            } else if (this.f39171o == 1) {
                this.f39143bp = iM41082vf;
                this.f39172oi = iM41082vf2;
                this.f39180sh = iM41082vf3;
            } else {
                this.f39143bp = iM41082vf | this.f39143bp;
                this.f39172oi |= iM41082vf2;
                this.f39180sh = iM41082vf3 | this.f39180sh;
            }
            m41085vf(1, sensorEvent.values);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41095vf(boolean z, boolean z2, boolean z3, boolean z4) {
        if (!z) {
            m41064a(false);
            return true;
        }
        int iM41096w = z2 ? m41096w(this.f39178r[0]) : 0;
        int iM41096w2 = z3 ? m41096w(this.f39178r[1]) : 0;
        int iM41096w3 = z4 ? m41096w(this.f39178r[2]) : 0;
        if (this.f39183tn != 7) {
            m41064a(false);
        }
        if (m41091vf(iM41096w, this.f39143bp) || m41091vf(iM41096w2, this.f39172oi) || m41091vf(iM41096w3, this.f39180sh)) {
            m41084vf(iM41096w, iM41096w2, iM41096w3, true);
            return true;
        }
        if (this.f39171o != 1) {
            m41084vf(iM41096w, iM41096w2, iM41096w3, false);
        } else if (z2 || z3 || z4) {
            this.f39143bp = iM41096w;
            this.f39172oi = iM41096w2;
            this.f39180sh = iM41096w3;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m41084vf(int i, int i2, int i3, boolean z) {
        if (z) {
            this.f39143bp = 0;
            this.f39172oi = 0;
            this.f39180sh = 0;
            this.f39191yq = 0;
            this.f39151em = 0;
            this.f39159if = 0;
            return;
        }
        if (i == 0) {
            i = this.f39143bp;
        }
        this.f39143bp = i;
        if (i2 == 0) {
            i2 = this.f39172oi;
        }
        this.f39172oi = i2;
        if (i3 == 0) {
            i3 = this.f39180sh;
        }
        this.f39180sh = i3;
    }

    /* JADX INFO: renamed from: vf */
    private int m41082vf(float f, int i) {
        if (f != 0.0f) {
            return m41096w(f);
        }
        if (i == 0) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    /* JADX INFO: renamed from: a */
    private boolean m41068a(int i, int i2, int i3, boolean z) {
        boolean zM41091vf;
        boolean zM41092vf;
        boolean zM41092vf2;
        boolean zM41092vf3;
        int i4 = this.f39142b;
        if (i4 == 1) {
            int i5 = this.f39180sh;
            zM41091vf = z ? m41091vf(i3, i5) : m41092vf(i3, i5, this.f39159if);
        } else if (i4 == 2) {
            int i6 = this.f39172oi;
            zM41091vf = z ? m41091vf(i2, i6) : m41092vf(i2, i6, this.f39151em);
        } else {
            if (i4 != 4) {
                if (i4 != 7) {
                    if (z) {
                        zM41092vf = m41091vf(i, this.f39143bp);
                        zM41092vf2 = m41091vf(i2, this.f39172oi);
                        zM41092vf3 = m41091vf(i3, this.f39180sh);
                    } else {
                        zM41092vf = m41092vf(i, this.f39143bp, this.f39191yq);
                        zM41092vf2 = m41092vf(i2, this.f39172oi, this.f39151em);
                        zM41092vf3 = m41092vf(i3, this.f39180sh, this.f39159if);
                    }
                    if (zM41092vf || zM41092vf2 || zM41092vf3) {
                        return true;
                    }
                } else if (z) {
                    if (m41091vf(i, this.f39143bp) && m41091vf(i2, this.f39172oi) && m41091vf(i3, this.f39180sh)) {
                        return true;
                    }
                } else if (m41092vf(i, this.f39143bp, this.f39191yq) && m41092vf(i2, this.f39172oi, this.f39151em) && m41092vf(i3, this.f39180sh, this.f39159if)) {
                    return true;
                }
                return false;
            }
            int i7 = this.f39143bp;
            zM41091vf = z ? m41091vf(i, i7) : m41092vf(i, i7, this.f39191yq);
        }
        return zM41091vf;
    }

    /* JADX INFO: renamed from: mj */
    private void m41077mj(float f) {
        if (!m41094vf(this.f39183tn == 7, f) || System.currentTimeMillis() - this.f39168mj <= 2000) {
            return;
        }
        m41064a(false);
        if (this.f39164l != null) {
            m41098y(13);
            this.f39164l.mo29568vf(getType());
        }
        this.f39168mj = System.currentTimeMillis();
    }

    private int getType() {
        return this.f39150e == 2 ? 2 : 1;
    }

    /* JADX INFO: renamed from: y */
    private void m41098y(int i) {
        C8810e.m40988vf().m40992vf(this.f39148dg, i);
    }

    /* JADX INFO: renamed from: g */
    private void m41073g(int i) {
        try {
            this.f39148dg = i;
            C8810e.m40988vf().m40994vf(this.f39148dg, "calculation_method", Integer.valueOf(this.f39154fo));
            C8810e.m40988vf().m40994vf(this.f39148dg, "calculation_method_twist", Integer.valueOf(this.f39183tn));
            C8810e.m40988vf().m40994vf(this.f39148dg, "shake_threshold", Float.valueOf(this.f39190y));
            C8810e.m40988vf().m40994vf(this.f39148dg, "twist_threshold", Float.valueOf(this.f39155g));
            C8810e.m40988vf().m40994vf(this.f39148dg, "twist_single_threshold", Boolean.valueOf(this.f39153fj));
            C8810e.m40988vf().m40994vf(this.f39148dg, "twist_x_threshold", Float.valueOf(this.f39140ab));
            C8810e.m40988vf().m40994vf(this.f39148dg, "twist_y_threshold", Float.valueOf(this.f39152f));
            C8810e.m40988vf().m40994vf(this.f39148dg, "twist_z_threshold", Float.valueOf(this.f39163k));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m41071fo() {
        C8810e.m40988vf().m40990t(this.f39148dg);
    }

    /* JADX INFO: renamed from: vf */
    private void m41085vf(int i, float[] fArr) {
        C8810e.m40988vf().m40993vf(this.f39148dg, i, fArr);
    }
}
