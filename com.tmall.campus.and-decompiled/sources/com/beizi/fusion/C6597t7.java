package com.beizi.fusion;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.EulerAngleView;
import com.byazt.p428i.C8209z;
import com.ubixnow.ooooo.o0O0o;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.t7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6597t7 {

    /* JADX INFO: renamed from: F */
    private static SensorManager f26425F;

    /* JADX INFO: renamed from: A */
    private float f26426A;

    /* JADX INFO: renamed from: B */
    private float f26427B;

    /* JADX INFO: renamed from: C */
    private float f26428C;

    /* JADX INFO: renamed from: D */
    private float f26429D;

    /* JADX INFO: renamed from: a */
    private Context f26431a;

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.EulerAngleViewBean f26432b;

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.EulerAngleViewBean f26433c;

    /* JADX INFO: renamed from: d */
    private AdSpacesBean.BuyerBean.EulerAngleViewRuleBean f26434d;

    /* JADX INFO: renamed from: e */
    private AdSpacesBean.BuyerBean.EulerAngleViewRuleBean f26435e;

    /* JADX INFO: renamed from: f */
    private AdSpacesBean.BuyerBean.EulerAngleViewRuleBean f26436f;

    /* JADX INFO: renamed from: g */
    private AdSpacesBean.BuyerBean.EulerAngleRenderBean f26437g;

    /* JADX INFO: renamed from: j */
    private Sensor f26440j;

    /* JADX INFO: renamed from: n */
    private String f26444n;

    /* JADX INFO: renamed from: o */
    private String f26445o;

    /* JADX INFO: renamed from: p */
    private String f26446p;

    /* JADX INFO: renamed from: s */
    private float f26449s;

    /* JADX INFO: renamed from: t */
    private EulerAngleView f26450t;

    /* JADX INFO: renamed from: u */
    private c f26451u;

    /* JADX INFO: renamed from: w */
    private String f26453w;

    /* JADX INFO: renamed from: x */
    private Boolean f26454x;

    /* JADX INFO: renamed from: y */
    private float f26455y;

    /* JADX INFO: renamed from: z */
    private float f26456z;

    /* JADX INFO: renamed from: h */
    private float f26438h = 1.0E-9f;

    /* JADX INFO: renamed from: i */
    private float[] f26439i = new float[3];

    /* JADX INFO: renamed from: k */
    private double f26441k = 0.0d;

    /* JADX INFO: renamed from: l */
    private double f26442l = 0.0d;

    /* JADX INFO: renamed from: m */
    private double f26443m = 0.0d;

    /* JADX INFO: renamed from: q */
    private boolean f26447q = false;

    /* JADX INFO: renamed from: r */
    private int f26448r = 0;

    /* JADX INFO: renamed from: v */
    private boolean f26452v = false;

    /* JADX INFO: renamed from: E */
    private SensorEventListener f26430E = new b();

    /* JADX INFO: renamed from: com.beizi.fusion.t7$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ double f26457a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ double f26458b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ double f26459c;

        public a(double d, double d2, double d3) {
            this.f26457a = d;
            this.f26458b = d2;
            this.f26459c = d3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C6597t7.this.f26447q = true;
                C6597t7.this.f26449s = 0.0f;
                C6597t7.this.f26439i[0] = 0.0f;
                C6597t7.this.f26439i[1] = 0.0f;
                C6597t7.this.f26439i[2] = 0.0f;
                C6597t7.this.f26441k = this.f26457a;
                C6597t7.this.f26442l = this.f26458b;
                C6597t7.this.f26443m = this.f26459c;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.t7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements SensorEventListener {
        public b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            try {
                C6597t7.this.m24583a(sensorEvent);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.t7$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo22380a();
    }

    public C6597t7(Context context, String str, AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean, AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean2) {
        this.f26453w = null;
        f26425F = (SensorManager) context.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
        this.f26431a = context;
        this.f26432b = eulerAngleViewBean;
        this.f26433c = eulerAngleViewBean2;
        this.f26453w = "splash_cool_" + str;
        m24592c();
        m24589b();
    }

    /* JADX INFO: renamed from: d */
    private boolean m24593d() {
        try {
            if (this.f26441k > 0.0d) {
                if ("2".equals(this.f26444n)) {
                    if (this.f26439i[0] > 0.0f && Math.abs(r1) >= this.f26441k) {
                        return true;
                    }
                } else if ("1".equals(this.f26444n)) {
                    if (this.f26439i[0] < 0.0f && Math.abs(r1) >= this.f26441k) {
                        return true;
                    }
                } else if ("0".equals(this.f26444n)) {
                    if (Math.abs(this.f26439i[0]) >= this.f26441k) {
                        return true;
                    }
                } else if ("3".equals(this.f26444n) && Math.abs(this.f26455y) >= this.f26441k && Math.abs(this.f26427B) > this.f26441k) {
                    return true;
                }
            }
            if (this.f26442l > 0.0d) {
                if ("2".equals(this.f26445o)) {
                    if (this.f26439i[1] < 0.0f && Math.abs(r1) >= this.f26442l) {
                        return true;
                    }
                } else if ("1".equals(this.f26445o)) {
                    if (this.f26439i[1] > 0.0f && Math.abs(r1) >= this.f26442l) {
                        return true;
                    }
                } else if ("0".equals(this.f26445o)) {
                    if (Math.abs(this.f26439i[1]) >= this.f26442l) {
                        return true;
                    }
                } else if ("3".equals(this.f26445o) && Math.abs(this.f26456z) >= this.f26442l && Math.abs(this.f26428C) > this.f26442l) {
                    return true;
                }
            }
            if (this.f26443m > 0.0d) {
                if ("2".equals(this.f26446p)) {
                    if (this.f26439i[2] > 0.0f && Math.abs(r1) >= this.f26443m) {
                        return true;
                    }
                } else if ("1".equals(this.f26446p)) {
                    if (this.f26439i[2] < 0.0f && Math.abs(r1) >= this.f26443m) {
                        return true;
                    }
                } else if ("0".equals(this.f26446p)) {
                    if (Math.abs(this.f26439i[2]) >= this.f26443m) {
                        return true;
                    }
                } else if ("3".equals(this.f26446p) && Math.abs(this.f26426A) >= this.f26443m && Math.abs(this.f26429D) > this.f26443m) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m24597e() {
        try {
            SensorManager sensorManager = f26425F;
            if (sensorManager != null) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(4);
                this.f26440j = defaultSensor;
                if (defaultSensor != null) {
                    f26425F.registerListener(this.f26430E, defaultSensor, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public void m24598f() {
        try {
            AbstractC6396mh.m23008a("BeiZis", "enter unRegisterListener");
            SensorManager sensorManager = f26425F;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this.f26430E);
            }
            EulerAngleView eulerAngleView = this.f26450t;
            if (eulerAngleView != null) {
                eulerAngleView.onDestroy();
            }
            this.f26450t = null;
            this.f26431a = null;
            this.f26451u = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m24589b() {
        List<AdSpacesBean.BuyerBean.EulerAngleRuleBean> rules;
        try {
            AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f26434d;
            if (eulerAngleViewRuleBean != null && (rules = eulerAngleViewRuleBean.getRules()) != null && rules.size() != 0) {
                int passivationTime = this.f26434d.getPassivationTime();
                double angle = 0.0d;
                double angle2 = 0.0d;
                double angle3 = 0.0d;
                for (AdSpacesBean.BuyerBean.EulerAngleRuleBean eulerAngleRuleBean : rules) {
                    if (eulerAngleRuleBean != null) {
                        if ("x".equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if (passivationTime <= 0 || eulerAngleRuleBean.getPangle() <= 0.0d) {
                                this.f26441k = eulerAngleRuleBean.getAngle();
                            } else {
                                this.f26441k = eulerAngleRuleBean.getPangle();
                            }
                            angle = eulerAngleRuleBean.getAngle();
                            this.f26444n = eulerAngleRuleBean.getDirection();
                        } else if ("y".equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if (passivationTime <= 0 || eulerAngleRuleBean.getPangle() <= 0.0d) {
                                this.f26442l = eulerAngleRuleBean.getAngle();
                            } else {
                                this.f26442l = eulerAngleRuleBean.getPangle();
                            }
                            angle2 = eulerAngleRuleBean.getAngle();
                            this.f26445o = eulerAngleRuleBean.getDirection();
                        } else if (C8209z.f35854vf.equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if (passivationTime <= 0 || eulerAngleRuleBean.getPangle() <= 0.0d) {
                                this.f26443m = eulerAngleRuleBean.getAngle();
                            } else {
                                this.f26443m = eulerAngleRuleBean.getPangle();
                            }
                            angle3 = eulerAngleRuleBean.getAngle();
                            this.f26446p = eulerAngleRuleBean.getDirection();
                        }
                    }
                }
                if (passivationTime > 0) {
                    new Handler().postDelayed(new a(angle, angle2, angle3), AbstractC6555rl.m24189b(passivationTime));
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m24592c() {
        try {
            AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean = this.f26432b;
            if (eulerAngleViewBean != null) {
                this.f26436f = eulerAngleViewBean.getCoolRule();
            }
            AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean2 = this.f26433c;
            if (eulerAngleViewBean2 != null) {
                this.f26435e = eulerAngleViewBean2.getNomalRule();
                this.f26437g = this.f26433c.getRender();
            } else {
                AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean3 = this.f26432b;
                if (eulerAngleViewBean3 != null) {
                    this.f26435e = eulerAngleViewBean3.getNomalRule();
                    this.f26437g = this.f26432b.getRender();
                }
            }
            AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f26436f;
            if (eulerAngleViewRuleBean == null) {
                this.f26447q = true;
                this.f26434d = this.f26435e;
            } else if (m24585a(eulerAngleViewRuleBean.getCoolTime())) {
                this.f26447q = false;
                this.f26434d = this.f26436f;
            } else if (m24590b(this.f26436f.getUserProtectTime())) {
                this.f26447q = false;
                this.f26434d = this.f26436f;
            } else {
                this.f26447q = true;
                this.f26434d = this.f26435e;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m24585a(long j) {
        try {
            long jLongValue = ((Long) AbstractC6236go.m21583a(this.f26431a, this.f26453w, (Object) 0L)).longValue();
            if (jLongValue != 0) {
                return System.currentTimeMillis() - jLongValue < j;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24594a(ViewGroup viewGroup, int i, int i2) {
        AdSpacesBean.BuyerBean.EulerAngleRenderBean eulerAngleRenderBean;
        int iM25097a;
        int iM25097a2;
        int i3;
        int i4;
        try {
            if (this.f26431a != null && (eulerAngleRenderBean = this.f26437g) != null && viewGroup != null) {
                String centerX = eulerAngleRenderBean.getCenterX();
                String centerY = this.f26437g.getCenterY();
                String width = this.f26437g.getWidth();
                String height = this.f26437g.getHeight();
                if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
                    centerX = "85%";
                }
                if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
                    centerY = "50%";
                }
                if (TextUtils.isEmpty(width) || "0".equals(width)) {
                    width = "120";
                }
                if (TextUtils.isEmpty(height) || "0".equals(height)) {
                    height = "120";
                }
                float fM25115i = AbstractC6670vo.m25115i(this.f26431a);
                int i5 = 100;
                if (centerX.endsWith("%")) {
                    iM25097a = (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * i) / 100;
                } else {
                    iM25097a = Integer.parseInt(centerX);
                }
                if (centerY.endsWith("%")) {
                    iM25097a2 = (Integer.parseInt(centerY.substring(0, centerY.indexOf("%"))) * i2) / 100;
                } else {
                    iM25097a2 = Integer.parseInt(centerY);
                }
                if (width.endsWith("%")) {
                    i3 = (((int) fM25115i) * Integer.parseInt(width.substring(0, width.indexOf("%")))) / 100;
                } else {
                    i3 = Integer.parseInt(width);
                }
                if (height.endsWith("%")) {
                    i4 = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i3) / 100;
                } else {
                    i4 = Integer.parseInt(height);
                }
                if (i3 == 0) {
                    i3 = 100;
                }
                if (i4 != 0) {
                    i5 = i4;
                }
                if (iM25097a2 == 0) {
                    iM25097a2 = AbstractC6670vo.m25097a(this.f26431a, i2) / 2;
                }
                if (iM25097a == 0) {
                    iM25097a = AbstractC6670vo.m25097a(this.f26431a, i) / 2;
                }
                int iM25097a3 = AbstractC6670vo.m25097a(this.f26431a, i3);
                int iM25097a4 = AbstractC6670vo.m25097a(this.f26431a, i5);
                int iM25097a5 = AbstractC6670vo.m25097a(this.f26431a, iM25097a);
                int iM25097a6 = AbstractC6670vo.m25097a(this.f26431a, iM25097a2);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                EulerAngleView eulerAngleView = new EulerAngleView(this.f26431a);
                this.f26450t = eulerAngleView;
                eulerAngleView.setEulerAngleViewRuleBean(this.f26434d);
                this.f26450t.setEulerAngleRenderBean(this.f26437g);
                this.f26450t.setAnimationViewWidthAndHeight(iM25097a3, iM25097a4);
                this.f26450t.setDownloadApp(this.f26454x);
                this.f26450t.buildEulerAngleView();
                this.f26450t.measure(0, 0);
                int measuredWidth = this.f26450t.getMeasuredWidth();
                int measuredHeight = this.f26450t.getMeasuredHeight();
                AbstractC6396mh.m23008a("BeiZis", "centerYInt = " + iM25097a6 + ",centerXInt = " + iM25097a5 + ",adWidthDp = " + i + ",adHeightDp = " + i2 + ",widthInt = " + iM25097a3 + ",heightInt = " + iM25097a4 + ",viewWidth = " + measuredWidth + ",viewHeight = " + measuredHeight);
                layoutParams.topMargin = iM25097a6 - (measuredHeight / 2);
                layoutParams.leftMargin = iM25097a5 - (measuredWidth / 2);
                viewGroup.addView(this.f26450t, layoutParams);
                this.f26450t.startContinuousRotations();
            }
        } catch (NumberFormatException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m24590b(long j) {
        try {
            return System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f26431a).longValue() < j;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24595a(c cVar) {
        this.f26451u = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24583a(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            try {
                if (this.f26452v) {
                    return;
                }
                Sensor sensor = sensorEvent.sensor;
                float[] fArr = sensorEvent.values;
                int type = sensor.getType();
                if (fArr != null && type == 4) {
                    float f = this.f26449s;
                    if (f != 0.0f) {
                        float f2 = fArr[0];
                        float f3 = fArr[1];
                        float f4 = fArr[2];
                        float f5 = (sensorEvent.timestamp - f) * this.f26438h;
                        float[] fArr2 = this.f26439i;
                        fArr2[0] = (float) (((double) fArr2[0]) + Math.toDegrees(f2 * f5));
                        float[] fArr3 = this.f26439i;
                        fArr3[1] = (float) (((double) fArr3[1]) + Math.toDegrees(f3 * f5));
                        float[] fArr4 = this.f26439i;
                        fArr4[2] = (float) (((double) fArr4[2]) + Math.toDegrees(f4 * f5));
                        float[] fArr5 = this.f26439i;
                        float f6 = fArr5[0];
                        if (f6 > 0.0f) {
                            if (f6 > this.f26427B) {
                                this.f26427B = f6;
                            }
                        } else if (f6 < this.f26455y) {
                            this.f26455y = f6;
                        }
                        float f7 = fArr5[1];
                        if (f7 > 0.0f) {
                            if (f7 > this.f26428C) {
                                this.f26428C = f7;
                            }
                        } else if (f7 < this.f26456z) {
                            this.f26456z = f7;
                        }
                        float f8 = fArr5[2];
                        if (f8 > 0.0f) {
                            if (f8 > this.f26429D) {
                                this.f26429D = f8;
                            }
                        } else if (f8 < this.f26426A) {
                            this.f26426A = f8;
                        }
                        EulerAngleView eulerAngleView = this.f26450t;
                        if (eulerAngleView != null) {
                            eulerAngleView.setAngle(this.f26441k, this.f26442l, this.f26443m);
                            EulerAngleView eulerAngleView2 = this.f26450t;
                            float[] fArr6 = this.f26439i;
                            eulerAngleView2.setCurrentProgress(fArr6[0], fArr6[1], fArr6[2]);
                        }
                        AbstractC6396mh.m23008a("ShakeUtil", "rotate  x: " + String.format("%.4f", Float.valueOf(this.f26439i[0])) + ",y: " + String.format("%.4f", Float.valueOf(this.f26439i[1])) + ",z: " + String.format("%.4f", Float.valueOf(this.f26439i[2])) + ",x : " + this.f26441k + ",y : " + this.f26442l + ",z : " + this.f26443m);
                        if (m24593d()) {
                            m24582a();
                        }
                    }
                    this.f26449s = sensorEvent.timestamp;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24582a() {
        try {
            if (this.f26451u == null || this.f26452v || !AbstractC6098bq.m20274b(this.f26450t)) {
                return;
            }
            this.f26452v = true;
            if (this.f26447q && this.f26436f != null) {
                AbstractC6236go.m21587b(this.f26431a, this.f26453w, Long.valueOf(System.currentTimeMillis()));
            }
            this.f26451u.mo22380a();
            m24598f();
            AbstractC6396mh.m23008a("ShakeUtil", "onEulerAngleHappened");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24596a(Boolean bool) {
        this.f26454x = bool;
    }
}
