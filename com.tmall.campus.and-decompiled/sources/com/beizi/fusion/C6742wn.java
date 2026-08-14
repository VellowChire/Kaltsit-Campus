package com.beizi.fusion;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.update.ShakeArcView;
import com.beizi.fusion.widget.ShakeView;
import com.byazt.p428i.C8209z;
import com.ubixnow.ooooo.o0O0o;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.beizi.fusion.wn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6742wn {

    /* JADX INFO: renamed from: k0 */
    private static SensorManager f27416k0;

    /* JADX INFO: renamed from: A */
    private Map f27417A;

    /* JADX INFO: renamed from: B */
    private boolean f27418B;

    /* JADX INFO: renamed from: C */
    private double f27419C;

    /* JADX INFO: renamed from: G */
    ShakeView f27423G;

    /* JADX INFO: renamed from: I */
    private float f27425I;

    /* JADX INFO: renamed from: M */
    private int f27429M;

    /* JADX INFO: renamed from: N */
    private Sensor f27430N;

    /* JADX INFO: renamed from: O */
    private float f27431O;

    /* JADX INFO: renamed from: R */
    private float f27434R;

    /* JADX INFO: renamed from: S */
    private float f27435S;

    /* JADX INFO: renamed from: T */
    private float f27436T;

    /* JADX INFO: renamed from: U */
    private float f27437U;

    /* JADX INFO: renamed from: V */
    private float f27438V;

    /* JADX INFO: renamed from: W */
    private float f27439W;

    /* JADX INFO: renamed from: X */
    private boolean f27440X;

    /* JADX INFO: renamed from: Y */
    private boolean f27441Y;

    /* JADX INFO: renamed from: Z */
    private long f27442Z;

    /* JADX INFO: renamed from: a */
    private Context f27443a;

    /* JADX INFO: renamed from: a0 */
    private double f27444a0;

    /* JADX INFO: renamed from: b */
    private double f27445b;

    /* JADX INFO: renamed from: b0 */
    private boolean f27446b0;

    /* JADX INFO: renamed from: c */
    private double f27447c;

    /* JADX INFO: renamed from: c0 */
    private int f27448c0;

    /* JADX INFO: renamed from: d */
    private double f27449d;

    /* JADX INFO: renamed from: d0 */
    private int f27450d0;

    /* JADX INFO: renamed from: e */
    private int f27451e;

    /* JADX INFO: renamed from: e0 */
    private String f27452e0;

    /* JADX INFO: renamed from: f */
    private int f27453f;

    /* JADX INFO: renamed from: f0 */
    private long f27454f0;

    /* JADX INFO: renamed from: g */
    private int f27455g;

    /* JADX INFO: renamed from: g0 */
    private long f27456g0;

    /* JADX INFO: renamed from: h */
    private int f27457h;

    /* JADX INFO: renamed from: u */
    private boolean f27473u;

    /* JADX INFO: renamed from: v */
    private double f27474v;

    /* JADX INFO: renamed from: w */
    private int f27475w;

    /* JADX INFO: renamed from: x */
    private int f27476x;

    /* JADX INFO: renamed from: y */
    private int f27477y;

    /* JADX INFO: renamed from: z */
    private boolean f27478z;

    /* JADX INFO: renamed from: i */
    private int f27459i = 0;

    /* JADX INFO: renamed from: j */
    private int f27461j = 0;

    /* JADX INFO: renamed from: k */
    private float f27463k = -100.0f;

    /* JADX INFO: renamed from: l */
    private float f27464l = -100.0f;

    /* JADX INFO: renamed from: m */
    private float f27465m = -100.0f;

    /* JADX INFO: renamed from: n */
    private int f27466n = 0;

    /* JADX INFO: renamed from: o */
    private c f27467o = null;

    /* JADX INFO: renamed from: p */
    private boolean f27468p = false;

    /* JADX INFO: renamed from: q */
    private int f27469q = 200;

    /* JADX INFO: renamed from: r */
    private long f27470r = 0;

    /* JADX INFO: renamed from: s */
    private ShakeArcView f27471s = null;

    /* JADX INFO: renamed from: t */
    private int f27472t = 0;

    /* JADX INFO: renamed from: D */
    private float[] f27420D = new float[3];

    /* JADX INFO: renamed from: E */
    private float[] f27421E = new float[3];

    /* JADX INFO: renamed from: F */
    private final SensorEventListener f27422F = new b();

    /* JADX INFO: renamed from: H */
    private float f27424H = 0.0f;

    /* JADX INFO: renamed from: J */
    private float f27426J = 0.0f;

    /* JADX INFO: renamed from: K */
    private float f27427K = 0.0f;

    /* JADX INFO: renamed from: L */
    final float f27428L = 0.85f;

    /* JADX INFO: renamed from: P */
    private float f27432P = 1.0E-9f;

    /* JADX INFO: renamed from: Q */
    private float[] f27433Q = new float[3];

    /* JADX INFO: renamed from: h0 */
    private double f27458h0 = 0.35d;

    /* JADX INFO: renamed from: i0 */
    private float[] f27460i0 = new float[3];

    /* JADX INFO: renamed from: j0 */
    private Random f27462j0 = new Random();

    /* JADX INFO: renamed from: com.beizi.fusion.wn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6742wn.this.m25529c();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.wn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements SensorEventListener {
        public b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent == null) {
                return;
            }
            try {
                Sensor sensor = sensorEvent.sensor;
                if (sensor == null) {
                    return;
                }
                int type = sensor.getType();
                if (type == 1) {
                    if (C6742wn.this.m25512k()) {
                        C6742wn.this.m25502b(sensorEvent);
                        return;
                    } else {
                        C6742wn.this.m25506d(sensorEvent);
                        return;
                    }
                }
                if (type == 2) {
                    C6742wn.this.f27421E = (float[]) sensorEvent.values.clone();
                } else if (type == 4) {
                    if (C6742wn.this.m25512k()) {
                        C6742wn.this.m25495a(sensorEvent);
                    } else {
                        C6742wn.this.m25504c(sensorEvent);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.wn$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo20956a();
    }

    public C6742wn(Context context) {
        this.f27443a = context;
        f27416k0 = (SensorManager) context.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
    }

    /* JADX INFO: renamed from: g */
    private Map m25510g() {
        HashMap map = new HashMap();
        map.put("actionType", 1);
        map.put("maxAcc", Double.valueOf(Double.parseDouble(String.format("%.2f", Double.valueOf(this.f27474v)))));
        if (this.f27478z) {
            map.put("angle", Long.valueOf(Math.round(this.f27419C)));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public boolean m25512k() {
        return this.f27475w == 1 && this.f27446b0;
    }

    /* JADX INFO: renamed from: l */
    private void m25513l() {
        try {
            SensorManager sensorManager = f27416k0;
            if (sensorManager != null) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(4);
                this.f27430N = defaultSensor;
                if (defaultSensor != null) {
                    f27416k0.registerListener(this.f27422F, defaultSensor, 1);
                } else {
                    this.f27440X = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m25514o() {
        if (((Boolean) m25492a(this.f27457h).second).booleanValue()) {
            AbstractC6137d9.m20680a(new a(), this.f27455g + (((Integer) r0.first).intValue() * 10));
        }
    }

    /* JADX INFO: renamed from: p */
    private void m25515p() {
        int i;
        ShakeArcView shakeArcView = this.f27471s;
        if (shakeArcView == null || (i = this.f27472t) == 0) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                shakeArcView.setMaxProgress(this.f27451e);
            }
        } else {
            if (this.f27453f > 0) {
                double d = this.f27449d;
                if (d > 0.0d) {
                    shakeArcView.setMaxProgress(d);
                    return;
                }
            }
            shakeArcView.setMaxProgress(this.f27445b);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m25535e(int i) {
        this.f27457h = i;
        if (i > 0) {
            m25514o();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m25536f(int i) {
        this.f27455g = i;
    }

    /* JADX INFO: renamed from: h */
    public void m25538h(int i) {
        this.f27451e = i;
    }

    /* JADX INFO: renamed from: i */
    public double m25539i() {
        try {
            double d = this.f27474v;
            if (d > 0.0d) {
                this.f27474v = d / 9.8d;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.f27474v;
    }

    /* JADX INFO: renamed from: j */
    public double m25540j() {
        return this.f27419C;
    }

    /* JADX INFO: renamed from: m */
    public void m25541m() {
        SensorManager sensorManager = f27416k0;
        if (sensorManager != null) {
            sensorManager.registerListener(this.f27422F, sensorManager.getDefaultSensor(1), 100000);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m25542n() {
        this.f27468p = false;
        this.f27459i = 0;
        this.f27461j = 0;
        this.f27463k = -100.0f;
        this.f27464l = -100.0f;
        this.f27465m = -100.0f;
        this.f27466n = 0;
        this.f27467o = null;
        this.f27443a = null;
        this.f27423G = null;
        this.f27469q = 200;
        this.f27471s = null;
        this.f27434R = 0.0f;
        this.f27435S = 0.0f;
        this.f27436T = 0.0f;
        this.f27437U = 0.0f;
        this.f27438V = 0.0f;
        this.f27439W = 0.0f;
        this.f27431O = 0.0f;
        this.f27441Y = false;
        if (this.f27429M > 0) {
            this.f27440X = false;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m25543q() {
        AbstractC6396mh.m23008a("BeiZis", "enter unRegisterShakeListenerAndSetDefault");
        SensorManager sensorManager = f27416k0;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f27422F);
        }
        m25542n();
        ShakeView shakeView = this.f27423G;
        if (shakeView != null) {
            shakeView.stopShake();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m25506d(SensorEvent sensorEvent) {
        float[] fArr;
        int i;
        if (sensorEvent == null || (fArr = sensorEvent.values) == null || fArr.length < 3) {
            return;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        if (this.f27463k == -100.0f) {
            this.f27463k = f;
        }
        if (this.f27464l == -100.0f) {
            this.f27464l = f2;
        }
        if (this.f27465m == -100.0f) {
            this.f27465m = f3;
        }
        double dAbs = ((double) Math.abs(f - this.f27463k)) / 9.8d;
        double dAbs2 = ((double) Math.abs(f2 - this.f27464l)) / 9.8d;
        double dAbs3 = ((double) Math.abs(f3 - this.f27465m)) / 9.8d;
        double d = this.f27449d;
        if (dAbs > d) {
            this.f27461j++;
            this.f27463k = f;
        }
        if (dAbs2 > d) {
            this.f27461j++;
            this.f27464l = f2;
        }
        if (dAbs3 > d) {
            this.f27461j++;
            this.f27465m = f3;
        }
        if (this.f27418B && this.f27478z) {
            float[] fArr2 = (float[]) sensorEvent.values.clone();
            this.f27420D = fArr2;
            float f4 = fArr2[0] * 0.85f;
            float[] fArr3 = sensorEvent.values;
            fArr2[0] = f4 + (fArr3[0] * 0.14999998f);
            fArr2[1] = (fArr2[1] * 0.85f) + (fArr3[1] * 0.14999998f);
            fArr2[2] = (fArr2[2] * 0.85f) + (fArr3[2] * 0.14999998f);
            m25501b();
        }
        double dM25500b = m25500b(f, f2, f3, this.f27445b);
        if (dM25500b > this.f27445b) {
            double dM25491a = m25491a(f, f2, f3);
            if (this.f27474v < dM25491a) {
                this.f27474v = dM25491a;
            }
            this.f27466n = 1;
        }
        if (this.f27466n == 1 && m25497a(f, f2, f3, this.f27447c)) {
            this.f27466n = 2;
            this.f27459i++;
        }
        m25494a(dAbs, dAbs2, dAbs3, dM25500b);
        int i2 = this.f27451e;
        if ((i2 <= 0 || this.f27459i < i2) && ((i = this.f27453f) <= 0 || this.f27461j < i)) {
            return;
        }
        if (this.f27418B && this.f27478z && this.f27419C < this.f27476x) {
            this.f27459i--;
            return;
        }
        AbstractC6396mh.m23010c("ShakeUtil", "mShakeCount = " + this.f27459i + ",dstShakeCount = " + this.f27451e + ",mRotateCount = " + this.f27461j + ",dstRotateCount = " + this.f27453f);
        this.f27441Y = true;
        if (this.f27440X) {
            m25529c();
        }
    }

    /* JADX INFO: renamed from: f */
    private int m25509f() {
        int iNextInt = this.f27476x + new Random().nextInt(150 - this.f27476x);
        return iNextInt > 120 ? iNextInt - new Random().nextInt(30) : iNextInt;
    }

    /* JADX INFO: renamed from: h */
    private Map m25511h() {
        HashMap map = new HashMap();
        map.put("actionType", 1);
        Map map2 = this.f27417A;
        if (map2 == null) {
            Double dM25508e = m25508e();
            dM25508e.doubleValue();
            map.put("maxAcc", dM25508e);
            if (this.f27478z) {
                map.put("angle", Integer.valueOf(m25509f()));
                return map;
            }
        } else {
            double dDoubleValue = map2.containsKey("maxAcc") ? ((Double) this.f27417A.get("maxAcc")).doubleValue() : 0.0d;
            if (dDoubleValue <= 0.0d) {
                dDoubleValue = m25508e().doubleValue();
            }
            map.put("maxAcc", Double.valueOf(dDoubleValue));
            if (this.f27478z) {
                int iRound = this.f27417A.containsKey("angle") ? (int) Math.round(((Double) this.f27417A.get("angle")).doubleValue()) : 0;
                if (iRound > 0) {
                    map.put("angle", Integer.valueOf(iRound));
                    return map;
                }
                map.put("angle", Integer.valueOf(m25509f()));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public void m25527b(double d) {
        this.f27449d = d;
    }

    /* JADX INFO: renamed from: c */
    public void m25530c(double d) {
        this.f27447c = d;
    }

    /* JADX INFO: renamed from: b */
    private double m25500b(float f, float f2, float f3, double d) {
        return Math.sqrt(Math.pow(((double) f) / 9.8d, 2.0d) + Math.pow(((double) f2) / 9.8d, 2.0d) + Math.pow(((double) f3) / 9.8d, 2.0d));
    }

    /* JADX INFO: renamed from: c */
    public void m25531c(int i) {
        this.f27453f = i;
    }

    /* JADX INFO: renamed from: e */
    private Double m25508e() {
        return Double.valueOf(Double.parseDouble(String.format("%.2f", Double.valueOf((((double) new Random().nextInt(1500)) / 100.0d) + 15.0d))));
    }

    /* JADX INFO: renamed from: a */
    public void m25522a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean == null) {
            return;
        }
        AbstractC6396mh.m23009b("ShakeUtil", "setShakeParams mShakeCount:" + shakeViewBean.getShakeCount() + ";mRotateCount:" + shakeViewBean.getRotatCount());
        try {
            this.f27463k = -100.0f;
            this.f27464l = -100.0f;
            this.f27465m = -100.0f;
            this.f27459i = 0;
            this.f27461j = 0;
            this.f27466n = 0;
            m25538h(shakeViewBean.getShakeCount());
            m25533d(shakeViewBean.getShakeStartAmplitude());
            m25530c(shakeViewBean.getShakeEndAmplitude());
            m25527b(shakeViewBean.getRotatAmplitude());
            m25531c(shakeViewBean.getRotatCount());
            m25536f(shakeViewBean.getRandomClickTime());
            m25535e(shakeViewBean.getRandomClickNum());
            m25528b(shakeViewBean.getAnimationInterval());
            m25515p();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25528b(int i) {
        this.f27469q = i;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m25529c() {
        StringBuilder sb = new StringBuilder();
        sb.append("enter callBackShakeHappened and mShakeStateListener != null ? ");
        sb.append(this.f27467o != null);
        sb.append(",!isCallBack = ");
        sb.append(!this.f27468p);
        AbstractC6396mh.m23008a("BeiZis", sb.toString());
        if (this.f27467o != null && !this.f27468p) {
            AbstractC6396mh.m23008a("BeiZis", "callback onShakeHappened()");
            ShakeArcView shakeArcView = this.f27471s;
            if (shakeArcView != null && !AbstractC6098bq.m20274b(shakeArcView)) {
                AbstractC6396mh.m23010c("ShakeUtil", "mShakeCount onShakeHappened mShakeArcView is not show");
                this.f27463k = -100.0f;
                this.f27464l = -100.0f;
                this.f27465m = -100.0f;
                this.f27459i = 0;
                this.f27461j = 0;
                this.f27466n = 0;
                return;
            }
            this.f27468p = true;
            this.f27467o.mo20956a();
            ShakeView shakeView = this.f27423G;
            if (shakeView != null) {
                shakeView.stopShake();
                m25543q();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m25501b() {
        float[] fArr = new float[9];
        SensorManager.getRotationMatrix(fArr, null, this.f27420D, this.f27421E);
        float[] fArr2 = {degrees, 0.0f, 0.0f};
        SensorManager.getOrientation(fArr, fArr2);
        float degrees = (float) Math.toDegrees(fArr2[0]);
        if (degrees == 0.0f) {
            return;
        }
        float f = this.f27424H;
        if (f == 0.0f) {
            this.f27424H = degrees;
            return;
        }
        float f2 = degrees - f;
        if (Math.abs(f2) > 180.0f) {
            this.f27424H = fArr2[0];
            return;
        }
        float f3 = this.f27425I + f2;
        this.f27425I = f3;
        if (f3 < this.f27426J) {
            this.f27426J = f3;
        }
        if (f3 > this.f27427K) {
            this.f27427K = f3;
        }
        double dAbs = Math.abs(this.f27427K - this.f27426J);
        if (dAbs <= 360.0d) {
            if (dAbs > 180.0d) {
                this.f27419C = 360.0d - dAbs;
            } else {
                this.f27419C = dAbs;
            }
        }
        double d = this.f27419C;
        if (d > 120.0d) {
            this.f27419C = d - ((double) new Random().nextInt(30));
        }
        this.f27424H = fArr2[0];
    }

    /* JADX INFO: renamed from: g */
    public void m25537g(int i) {
        this.f27429M = i;
        if (i > 0) {
            m25513l();
        } else {
            this.f27440X = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m25504c(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            try {
                if (!this.f27468p && System.currentTimeMillis() - this.f27442Z >= 50) {
                    Sensor sensor = sensorEvent.sensor;
                    float[] fArr = sensorEvent.values;
                    int type = sensor.getType();
                    if (fArr != null && type == 4) {
                        this.f27442Z = System.currentTimeMillis();
                        float f = this.f27431O;
                        if (f != 0.0f) {
                            float f2 = fArr[0];
                            float f3 = fArr[1];
                            float f4 = fArr[2];
                            float f5 = (sensorEvent.timestamp - f) * this.f27432P;
                            float[] fArr2 = this.f27433Q;
                            fArr2[0] = (float) (((double) fArr2[0]) + Math.toDegrees(f2 * f5));
                            float[] fArr3 = this.f27433Q;
                            fArr3[1] = (float) (((double) fArr3[1]) + Math.toDegrees(f3 * f5));
                            float[] fArr4 = this.f27433Q;
                            fArr4[2] = (float) (((double) fArr4[2]) + Math.toDegrees(f4 * f5));
                            float[] fArr5 = this.f27433Q;
                            float f6 = fArr5[0];
                            if (f6 > 0.0f) {
                                if (f6 > this.f27437U) {
                                    this.f27437U = f6;
                                }
                            } else if (f6 < this.f27434R) {
                                this.f27434R = f6;
                            }
                            float f7 = fArr5[1];
                            if (f7 > 0.0f) {
                                if (f7 > this.f27438V) {
                                    this.f27438V = f7;
                                }
                            } else if (f7 < this.f27435S) {
                                this.f27435S = f7;
                            }
                            float f8 = fArr5[2];
                            if (f8 > 0.0f) {
                                if (f8 > this.f27439W) {
                                    this.f27439W = f8;
                                }
                            } else if (f8 < this.f27436T) {
                                this.f27436T = f8;
                            }
                            double dMax = Math.max(Math.abs(f6), Math.max(Math.abs(this.f27433Q[1]), Math.abs(this.f27433Q[2])));
                            if (this.f27419C < dMax) {
                                this.f27419C = dMax;
                            }
                            if (this.f27429M > 0) {
                                m25493a();
                                if (this.f27441Y && this.f27440X) {
                                    m25529c();
                                }
                            }
                        }
                        this.f27431O = sensorEvent.timestamp;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25521a(AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean) {
        if (coolShakeViewBean == null) {
            return;
        }
        AbstractC6396mh.m23009b("ShakeUtil", "setShakeCoolParams mShakeCount:" + coolShakeViewBean.getShakeCount() + ";mRotateCount:" + coolShakeViewBean.getRotatCount());
        try {
            m25538h(coolShakeViewBean.getShakeCount());
            m25533d(coolShakeViewBean.getShakeStartAmplitude());
            m25530c(coolShakeViewBean.getShakeEndAmplitude());
            m25527b(coolShakeViewBean.getRotatAmplitude());
            m25531c(coolShakeViewBean.getRotatCount());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25520a(AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeViewBean) {
        if (aliaseShakeViewBean == null) {
            return;
        }
        AbstractC6396mh.m23009b("ShakeUtil", "setShakeAliaseParams mShakeCount:" + aliaseShakeViewBean.getShakeCount() + ";mRotateCount:" + aliaseShakeViewBean.getRotatCount());
        try {
            m25538h(aliaseShakeViewBean.getShakeCount());
            m25533d(aliaseShakeViewBean.getShakeStartAmplitude());
            m25530c(aliaseShakeViewBean.getShakeEndAmplitude());
            m25527b(aliaseShakeViewBean.getRotatAmplitude());
            m25531c(aliaseShakeViewBean.getRotatCount());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25524a(ShakeArcView shakeArcView, int i) {
        AbstractC6396mh.m23009b("ShakeUtil", "setShakeFeedback feedback:" + i);
        m25523a(shakeArcView);
        m25534d(i);
        m25515p();
    }

    /* JADX INFO: renamed from: a */
    private void m25494a(double d, double d2, double d3, double d4) {
        ShakeArcView shakeArcView = this.f27471s;
        if (shakeArcView == null) {
            return;
        }
        if (this.f27472t == 2) {
            shakeArcView.setCurrentProgress(this.f27459i);
            return;
        }
        if (this.f27453f > 0 && this.f27449d > 0.0d) {
            double dDoubleValue = new BigDecimal((d < d2 || d < d3) ? (d2 < d || d2 < d3) ? (d3 < d || d3 < d2) ? 0.0d : d3 : d2 : d).setScale(2, 4).doubleValue();
            if (dDoubleValue >= 0.1d) {
                this.f27471s.setCurrentProgress(dDoubleValue);
                return;
            } else {
                if (dDoubleValue < 0.1d) {
                    this.f27471s.setCurrentProgress(0.0d);
                    return;
                }
                return;
            }
        }
        int i = this.f27451e;
        if (i > 0 && this.f27459i >= i) {
            shakeArcView.setCurrentProgress(this.f27445b);
            return;
        }
        double dDoubleValue2 = new BigDecimal(d4).setScale(2, 4).doubleValue();
        if (dDoubleValue2 >= 1.1d) {
            this.f27471s.setCurrentProgress(dDoubleValue2);
        } else if (dDoubleValue2 < 1.1d) {
            this.f27471s.setCurrentProgress(0.0d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25502b(SensorEvent sensorEvent) {
        if (sensorEvent == null) {
            return;
        }
        try {
            float[] fArr = sensorEvent.values;
            if (fArr != null && fArr.length >= 3) {
                double dM25491a = m25491a(fArr[0], fArr[1], fArr[2]);
                if (dM25491a > 10.7d && this.f27454f0 > 0) {
                    this.f27456g0 += System.currentTimeMillis() - this.f27454f0;
                }
                this.f27454f0 = System.currentTimeMillis();
                if (this.f27474v < dM25491a) {
                    this.f27474v = dM25491a;
                }
                if (dM25491a > this.f27450d0) {
                    AbstractC6396mh.m23010c("ShakeUtil", "tempShakeAcc:" + dM25491a + ";shakeMaxAngle:" + this.f27419C + ";mShakeDurationTime:" + this.f27456g0 + ";mDirection:" + this.f27452e0);
                }
                if (this.f27474v >= this.f27450d0 && this.f27419C >= this.f27476x && this.f27456g0 >= this.f27448c0) {
                    this.f27441Y = true;
                    if (this.f27440X) {
                        m25529c();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m25534d(int i) {
        this.f27472t = i;
    }

    /* JADX INFO: renamed from: d */
    public void m25533d(double d) {
        this.f27445b = d;
    }

    /* JADX INFO: renamed from: d */
    public Map m25532d() {
        int i = this.f27475w;
        if (i == 0) {
            return null;
        }
        if (i == 2) {
            return m25511h();
        }
        if (i != 1) {
            return null;
        }
        if (this.f27418B) {
            return m25510g();
        }
        return m25511h();
    }

    /* JADX INFO: renamed from: a */
    public void m25525a(c cVar) {
        this.f27467o = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m25523a(ShakeArcView shakeArcView) {
        this.f27471s = shakeArcView;
    }

    /* JADX INFO: renamed from: a */
    private boolean m25497a(float f, float f2, float f3, double d) {
        return Math.sqrt((Math.pow(((double) f) / 9.8d, 2.0d) + Math.pow(((double) f2) / 9.8d, 2.0d)) + Math.pow(((double) f3) / 9.8d, 2.0d)) < d;
    }

    /* JADX INFO: renamed from: a */
    public static Pair m25492a(int i) {
        int iRandom = (int) ((Math.random() * 100.0d) + 1.0d);
        if (iRandom <= i) {
            return new Pair(Integer.valueOf(iRandom), Boolean.TRUE);
        }
        return new Pair(Integer.valueOf(iRandom), Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a */
    public View m25516a(int i, int i2, AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean) {
        int i3;
        int i4;
        int i5;
        AbstractC6396mh.m23008a("BeiZis", "enter getShakeView");
        if (this.f27443a == null || percentPositionBean == null) {
            return null;
        }
        this.f27423G = new ShakeView(this.f27443a);
        String centerX = percentPositionBean.getCenterX();
        String centerY = percentPositionBean.getCenterY();
        String width = percentPositionBean.getWidth();
        String height = percentPositionBean.getHeight();
        if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
            centerX = "50%";
        }
        if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
            centerY = "50%";
        }
        if (TextUtils.isEmpty(width) || "0".equals(width)) {
            width = "180";
        }
        if (TextUtils.isEmpty(height) || "0".equals(height)) {
            height = "180";
        }
        float fM25115i = AbstractC6670vo.m25115i(this.f27443a);
        if (centerX.endsWith("%")) {
            i3 = (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * i) / 100;
        } else {
            i3 = Integer.parseInt(centerX);
        }
        if (centerY.endsWith("%")) {
            i4 = (Integer.parseInt(centerY.substring(0, centerY.indexOf("%"))) * i2) / 100;
        } else {
            i4 = Integer.parseInt(centerY);
        }
        int i6 = 400;
        if (width.endsWith("%")) {
            int i7 = Integer.parseInt(width.substring(0, width.indexOf("%")));
            if (fM25115i >= 400.0f) {
                i6 = (i7 * 400) / 100;
            } else {
                i6 = (((int) fM25115i) * i7) / 100;
            }
        } else {
            int i8 = Integer.parseInt(width);
            if (i8 < 400) {
                i6 = i8;
            }
        }
        if (height.endsWith("%")) {
            i5 = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i6) / 100;
        } else {
            i5 = Integer.parseInt(height);
        }
        int iM25097a = AbstractC6670vo.m25097a(this.f27443a, i6);
        int iM25097a2 = AbstractC6670vo.m25097a(this.f27443a, i5);
        int iM25097a3 = AbstractC6670vo.m25097a(this.f27443a, i3);
        int iM25097a4 = AbstractC6670vo.m25097a(this.f27443a, i4);
        AbstractC6396mh.m23008a("BeiZis", "widthInt = " + iM25097a + ",heightInt = " + iM25097a2);
        if (iM25097a == 0) {
            iM25097a = 180;
        }
        if (iM25097a2 == 0) {
            iM25097a2 = iM25097a;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iM25097a, iM25097a2);
        AbstractC6396mh.m23008a("BeiZis", "centerYInt = " + iM25097a4 + ",centerXInt = " + iM25097a3 + ",adWidthDp = " + i + ",adHeightDp = " + i2);
        if (iM25097a4 == 0) {
            iM25097a4 = AbstractC6670vo.m25097a(this.f27443a, i2) / 2;
        }
        if (iM25097a3 == 0) {
            iM25097a3 = AbstractC6670vo.m25097a(this.f27443a, i) / 2;
        }
        marginLayoutParams.topMargin = iM25097a4 - (iM25097a2 / 2);
        marginLayoutParams.leftMargin = iM25097a3 - (iM25097a / 2);
        this.f27423G.setLayoutParams(marginLayoutParams);
        AbstractC6396mh.m23008a("BeiZis", "topMargin = " + marginLayoutParams.topMargin + ",leftMargin = " + marginLayoutParams.leftMargin + ",widthInt = " + iM25097a + ",heightInt = " + iM25097a2);
        this.f27423G.setDownloadApp(Boolean.valueOf(this.f27473u));
        this.f27423G.startShake();
        m25541m();
        return this.f27423G;
    }

    /* JADX INFO: renamed from: a */
    public void m25519a(int i, int i2, boolean z, int i3, Map map) {
        Sensor defaultSensor;
        try {
            this.f27475w = i;
            this.f27476x = i2;
            this.f27478z = z;
            this.f27477y = i3;
            this.f27417A = map;
            if (i2 <= 0) {
                this.f27476x = 35;
            }
            if (i == 1) {
                if (map == null) {
                    this.f27418B = true;
                    return;
                } else {
                    if (!map.containsKey("forceUnreal")) {
                        this.f27418B = true;
                        return;
                    }
                    Object obj = map.get("forceUnreal");
                    if (!(obj instanceof Boolean) || !((Boolean) obj).booleanValue()) {
                        this.f27418B = true;
                    }
                }
            }
            if (this.f27418B && z && (defaultSensor = f27416k0.getDefaultSensor(2)) != null) {
                f27416k0.registerListener(this.f27422F, defaultSensor, 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private double m25491a(float f, float f2, float f3) {
        return Math.sqrt(Math.pow(f, 2.0d) + Math.pow(f2, 2.0d) + Math.pow(f3, 2.0d));
    }

    /* JADX INFO: renamed from: a */
    public void m25526a(Boolean bool) {
        this.f27473u = bool.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public void m25517a(double d) {
        if (this.f27429M > 0) {
            return;
        }
        this.f27444a0 = d;
        m25513l();
        this.f27440X = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25495a(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            try {
                if (!this.f27468p && System.currentTimeMillis() - this.f27442Z >= 50) {
                    Sensor sensor = sensorEvent.sensor;
                    float[] fArr = sensorEvent.values;
                    int type = sensor.getType();
                    if (fArr != null && type == 4) {
                        this.f27442Z = System.currentTimeMillis();
                        float f = this.f27431O;
                        if (f != 0.0f) {
                            float f2 = fArr[0];
                            float f3 = fArr[1];
                            float f4 = fArr[2];
                            double d = this.f27458h0;
                            double d2 = ((double) f2) * d;
                            double d3 = 1.0d - d;
                            float[] fArr2 = this.f27460i0;
                            fArr2[0] = (float) (d2 + (((double) fArr2[0]) * d3));
                            fArr2[1] = (float) ((d * ((double) f3)) + (((double) fArr2[1]) * d3));
                            fArr2[2] = (float) ((d * ((double) f4)) + (d3 * ((double) fArr2[2])));
                            float f5 = (sensorEvent.timestamp - f) * this.f27432P;
                            float[] fArr3 = this.f27433Q;
                            fArr3[0] = (float) (((double) fArr3[0]) + Math.toDegrees(r4 * f5));
                            float[] fArr4 = this.f27433Q;
                            fArr4[1] = (float) (((double) fArr4[1]) + Math.toDegrees(r9 * f5));
                            float[] fArr5 = this.f27433Q;
                            fArr5[2] = (float) (((double) fArr5[2]) + Math.toDegrees(r10 * f5));
                            float[] fArr6 = this.f27433Q;
                            float f6 = fArr6[0];
                            if (f6 > 0.0f) {
                                if (f6 > this.f27437U) {
                                    this.f27437U = f6;
                                }
                            } else if (f6 < this.f27434R) {
                                this.f27434R = f6;
                            }
                            float f7 = fArr6[1];
                            if (f7 > 0.0f) {
                                if (f7 > this.f27438V) {
                                    this.f27438V = f7;
                                }
                            } else if (f7 < this.f27435S) {
                                this.f27435S = f7;
                            }
                            float f8 = fArr6[2];
                            if (f8 > 0.0f) {
                                if (f8 > this.f27439W) {
                                    this.f27439W = f8;
                                }
                            } else if (f8 < this.f27436T) {
                                this.f27436T = f8;
                            }
                            if (m25512k() && ((Math.abs(this.f27434R) > this.f27476x && Math.abs(this.f27437U) > this.f27476x) || ((Math.abs(this.f27435S) > this.f27476x && Math.abs(this.f27438V) > this.f27476x) || (Math.abs(this.f27436T) > this.f27476x && Math.abs(this.f27439W) > this.f27476x)))) {
                                List listAsList = Arrays.asList(Float.valueOf(Math.abs(this.f27434R)), Float.valueOf(Math.abs(this.f27437U)), Float.valueOf(Math.abs(this.f27435S)), Float.valueOf(Math.abs(this.f27438V)), Float.valueOf(Math.abs(this.f27436T)), Float.valueOf(Math.abs(this.f27439W)));
                                int iIndexOf = listAsList.indexOf((Float) Collections.max(listAsList));
                                if (this.f27419C < r3.floatValue() && (this.f27474v < this.f27450d0 || this.f27419C < this.f27476x)) {
                                    this.f27419C = r3.floatValue();
                                    if (iIndexOf == 0 || iIndexOf == 1) {
                                        this.f27452e0 = "x";
                                    } else if (iIndexOf == 2 || iIndexOf == 3) {
                                        this.f27452e0 = "y";
                                    } else if (iIndexOf == 4 || iIndexOf == 5) {
                                        this.f27452e0 = C8209z.f35854vf;
                                    }
                                }
                            }
                            double dMax = Math.max(Math.abs(this.f27433Q[0]), Math.max(Math.abs(this.f27433Q[1]), Math.abs(this.f27433Q[2])));
                            if (this.f27419C < dMax) {
                                this.f27419C = dMax;
                            }
                            if (this.f27429M > 0) {
                                m25493a();
                                if (this.f27441Y && this.f27440X) {
                                    m25529c();
                                }
                            }
                        }
                        this.f27431O = sensorEvent.timestamp;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25493a() {
        if (this.f27477y == 0) {
            if ((Math.abs(this.f27434R) <= this.f27429M || Math.abs(this.f27437U) <= this.f27429M) && ((Math.abs(this.f27435S) <= this.f27429M || Math.abs(this.f27438V) <= this.f27429M) && (Math.abs(this.f27436T) <= this.f27429M || Math.abs(this.f27439W) <= this.f27429M))) {
                return;
            }
            AbstractC6396mh.m23008a("ShakeUtil", "rotate  xMin: " + String.format("%.4f", Float.valueOf(this.f27434R)) + ",xMax: " + String.format("%.4f", Float.valueOf(this.f27437U)) + ",yMin: " + String.format("%.4f", Float.valueOf(this.f27435S)) + ",yMax: " + String.format("%.4f", Float.valueOf(this.f27438V)) + ",zMin: " + String.format("%.4f", Float.valueOf(this.f27436T)) + ",zMax: " + String.format("%.4f", Float.valueOf(this.f27439W)));
            this.f27440X = true;
            return;
        }
        if (Math.abs(this.f27434R) > this.f27429M || Math.abs(this.f27437U) > this.f27429M || Math.abs(this.f27435S) > this.f27429M || Math.abs(this.f27438V) > this.f27429M || Math.abs(this.f27436T) > this.f27429M || Math.abs(this.f27439W) > this.f27429M) {
            AbstractC6396mh.m23008a("ShakeUtil", "rotate  xMin: " + String.format("%.4f", Float.valueOf(this.f27434R)) + ",xMax: " + String.format("%.4f", Float.valueOf(this.f27437U)) + ",yMin: " + String.format("%.4f", Float.valueOf(this.f27435S)) + ",yMax: " + String.format("%.4f", Float.valueOf(this.f27438V)) + ",zMin: " + String.format("%.4f", Float.valueOf(this.f27436T)) + ",zMax: " + String.format("%.4f", Float.valueOf(this.f27439W)));
            this.f27440X = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25518a(double d, double d2) {
        this.f27445b = d;
        this.f27447c = d2;
        this.f27459i = 0;
        this.f27461j = 0;
        this.f27463k = -100.0f;
        this.f27464l = -100.0f;
        this.f27465m = -100.0f;
        this.f27466n = 0;
        this.f27469q = 200;
        this.f27434R = 0.0f;
        this.f27435S = 0.0f;
        this.f27436T = 0.0f;
        this.f27437U = 0.0f;
        this.f27438V = 0.0f;
        this.f27439W = 0.0f;
        this.f27431O = 0.0f;
    }
}
