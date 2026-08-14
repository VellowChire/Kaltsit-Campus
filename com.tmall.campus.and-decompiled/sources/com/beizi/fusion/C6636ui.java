package com.beizi.fusion;

import android.content.Context;
import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.ShakeView;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.beizi.fusion.ui */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6636ui {

    /* JADX INFO: renamed from: Q */
    private static SensorManager f26585Q;

    /* JADX INFO: renamed from: C */
    private float f26588C;

    /* JADX INFO: renamed from: D */
    private float f26589D;

    /* JADX INFO: renamed from: E */
    private float f26590E;

    /* JADX INFO: renamed from: F */
    private float f26591F;

    /* JADX INFO: renamed from: G */
    private float f26592G;

    /* JADX INFO: renamed from: H */
    private float f26593H;

    /* JADX INFO: renamed from: I */
    private boolean f26594I;

    /* JADX INFO: renamed from: J */
    private boolean f26595J;

    /* JADX INFO: renamed from: K */
    private long f26596K;

    /* JADX INFO: renamed from: L */
    private double f26597L;

    /* JADX INFO: renamed from: M */
    private boolean f26598M;

    /* JADX INFO: renamed from: N */
    private double f26599N;

    /* JADX INFO: renamed from: O */
    private double f26600O;

    /* JADX INFO: renamed from: P */
    private int f26601P;

    /* JADX INFO: renamed from: a */
    private Context f26602a;

    /* JADX INFO: renamed from: b */
    private double f26603b;

    /* JADX INFO: renamed from: c */
    private double f26604c;

    /* JADX INFO: renamed from: d */
    private double f26605d;

    /* JADX INFO: renamed from: e */
    private int f26606e;

    /* JADX INFO: renamed from: f */
    private int f26607f;

    /* JADX INFO: renamed from: r */
    private AdSpacesBean.BuyerBean.CoolShakeViewBean f26619r;

    /* JADX INFO: renamed from: s */
    private String f26620s;

    /* JADX INFO: renamed from: u */
    private boolean f26622u;

    /* JADX INFO: renamed from: w */
    ShakeView f26624w;

    /* JADX INFO: renamed from: x */
    private int f26625x;

    /* JADX INFO: renamed from: y */
    private Sensor f26626y;

    /* JADX INFO: renamed from: z */
    private float f26627z;

    /* JADX INFO: renamed from: g */
    private int f26608g = 0;

    /* JADX INFO: renamed from: h */
    private int f26609h = 0;

    /* JADX INFO: renamed from: i */
    private float f26610i = -100.0f;

    /* JADX INFO: renamed from: j */
    private float f26611j = -100.0f;

    /* JADX INFO: renamed from: k */
    private float f26612k = -100.0f;

    /* JADX INFO: renamed from: l */
    private int f26613l = 0;

    /* JADX INFO: renamed from: m */
    private b f26614m = null;

    /* JADX INFO: renamed from: n */
    private boolean f26615n = false;

    /* JADX INFO: renamed from: o */
    private int f26616o = 200;

    /* JADX INFO: renamed from: p */
    private View f26617p = null;

    /* JADX INFO: renamed from: q */
    private long f26618q = 0;

    /* JADX INFO: renamed from: t */
    private boolean f26621t = false;

    /* JADX INFO: renamed from: v */
    private final SensorEventListener f26623v = new a();

    /* JADX INFO: renamed from: A */
    private float f26586A = 1.0E-9f;

    /* JADX INFO: renamed from: B */
    private float[] f26587B = new float[3];

    /* JADX INFO: renamed from: com.beizi.fusion.ui$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements SensorEventListener {
        public a() {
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
                    C6636ui.this.m24744b(sensorEvent);
                } else if (type == 4) {
                    C6636ui.this.m24741a(sensorEvent);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ui$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo21437a();
    }

    public C6636ui(Context context) {
        this.f26602a = context;
        f26585Q = (SensorManager) context.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
    }

    /* JADX INFO: renamed from: e */
    private void m24747e() {
        try {
            SensorManager sensorManager = f26585Q;
            if (sensorManager != null) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(4);
                this.f26626y = defaultSensor;
                if (defaultSensor == null) {
                    this.f26594I = true;
                } else {
                    this.f26598M = true;
                    f26585Q.registerListener(this.f26623v, defaultSensor, 1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m24766c(double d) {
        this.f26604c = d;
    }

    /* JADX INFO: renamed from: d */
    public void m24769d(double d) {
        this.f26603b = d;
    }

    /* JADX INFO: renamed from: f */
    public void m24771f() {
        SensorManager sensorManager = f26585Q;
        if (sensorManager != null) {
            sensorManager.registerListener(this.f26623v, sensorManager.getDefaultSensor(1), 100000);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m24772g() {
        this.f26610i = -100.0f;
        this.f26611j = -100.0f;
        this.f26612k = -100.0f;
        this.f26613l = 0;
        this.f26616o = 200;
        this.f26608g = 0;
        this.f26609h = 0;
        this.f26615n = false;
        this.f26588C = 0.0f;
        this.f26589D = 0.0f;
        this.f26590E = 0.0f;
        this.f26591F = 0.0f;
        this.f26592G = 0.0f;
        this.f26593H = 0.0f;
        this.f26627z = 0.0f;
        this.f26595J = false;
        if (this.f26625x <= 0 || !this.f26598M) {
            return;
        }
        this.f26594I = false;
    }

    /* JADX INFO: renamed from: h */
    public void m24773h() {
        AbstractC6396mh.m23008a("BeiZis", "enter unRegisterShakeListenerAndSetDefault");
        SensorManager sensorManager = f26585Q;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f26623v);
        }
        m24772g();
        ShakeView shakeView = this.f26624w;
        if (shakeView != null) {
            shakeView.stopShake();
        }
        this.f26614m = null;
        this.f26602a = null;
        this.f26624w = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m24744b(SensorEvent sensorEvent) {
        int i;
        if (System.currentTimeMillis() - this.f26618q < 200) {
            return;
        }
        if (!AbstractC6098bq.m20272a(this.f26617p)) {
            m24772g();
            return;
        }
        if (this.f26621t && this.f26619r != null && !TextUtils.isEmpty(this.f26620s) && C6613tn.m24669a().m24670a(this.f26620s) > 0) {
            m24764b(this.f26619r);
        }
        float[] fArr = sensorEvent.values;
        if (fArr == null || fArr.length < 3) {
            return;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        if (this.f26610i == -100.0f) {
            this.f26610i = f;
        }
        if (this.f26611j == -100.0f) {
            this.f26611j = f2;
        }
        if (this.f26612k == -100.0f) {
            this.f26612k = f3;
        }
        double dAbs = ((double) Math.abs(f - this.f26610i)) / 9.8d;
        double dAbs2 = ((double) Math.abs(f2 - this.f26611j)) / 9.8d;
        double dAbs3 = ((double) Math.abs(f3 - this.f26612k)) / 9.8d;
        double d = this.f26605d;
        if (dAbs > d) {
            this.f26609h++;
            this.f26610i = f;
        }
        if (dAbs2 > d) {
            this.f26609h++;
            this.f26611j = f2;
        }
        if (dAbs3 > d) {
            this.f26609h++;
            this.f26612k = f3;
        }
        if (m24746b(f, f2, f3, this.f26603b)) {
            double dM24739a = m24739a(f, f2, f3);
            if (this.f26599N < dM24739a) {
                this.f26599N = dM24739a;
            }
            this.f26613l = 1;
        }
        if (this.f26613l == 1 && m24743a(f, f2, f3, this.f26604c)) {
            this.f26613l = 2;
            this.f26608g++;
        }
        int i2 = this.f26606e;
        if ((i2 > 0 && this.f26608g >= i2) || ((i = this.f26607f) > 0 && this.f26609h >= i)) {
            this.f26595J = true;
            AbstractC6396mh.m23010c("ShakeUtil", "mShakeCount = " + this.f26608g + ",dstShakeCount = " + this.f26606e + ",mRotateCount = " + this.f26609h + ",dstRotateCount = " + this.f26607f);
            if (this.f26595J && this.f26594I) {
                m24761b();
            }
        }
        this.f26618q = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public void m24756a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean == null) {
            return;
        }
        AbstractC6396mh.m23008a("BeiZis", "setShakeParams shakeCount:" + shakeViewBean.getShakeCount() + ";rotatCount:" + shakeViewBean.getRotatCount());
        try {
            this.f26621t = true;
            m24767c(shakeViewBean.getShakeCount());
            m24769d(shakeViewBean.getShakeStartAmplitude());
            m24766c(shakeViewBean.getShakeEndAmplitude());
            m24762b(shakeViewBean.getRotatAmplitude());
            m24752a(shakeViewBean.getRotatCount());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m24767c(int i) {
        this.f26606e = i;
    }

    /* JADX INFO: renamed from: d */
    public double m24768d() {
        return this.f26600O;
    }

    /* JADX INFO: renamed from: c */
    public double m24765c() {
        try {
            double d = this.f26599N;
            if (d > 0.0d) {
                this.f26599N = d / 9.8d;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.f26599N;
    }

    /* JADX INFO: renamed from: d */
    public void m24770d(int i) {
        this.f26601P = i;
    }

    /* JADX INFO: renamed from: a */
    public void m24755a(AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean, String str) {
        m24754a(coolShakeViewBean);
        m24759a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m24757a(b bVar) {
        this.f26614m = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m24752a(int i) {
        this.f26607f = i;
    }

    /* JADX INFO: renamed from: a */
    public void m24754a(AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean) {
        this.f26619r = coolShakeViewBean;
    }

    /* JADX INFO: renamed from: a */
    public void m24759a(String str) {
        this.f26620s = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m24743a(float f, float f2, float f3, double d) {
        return Math.sqrt((Math.pow(((double) f) / 9.8d, 2.0d) + Math.pow(((double) f2) / 9.8d, 2.0d)) + Math.pow(((double) f3) / 9.8d, 2.0d)) < d;
    }

    /* JADX INFO: renamed from: a */
    public void m24753a(View view) {
        this.f26617p = view;
    }

    /* JADX INFO: renamed from: a */
    public View m24748a(int i, int i2, AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean) {
        int i3;
        int i4;
        int i5;
        AbstractC6396mh.m23008a("BeiZis", "enter getShakeView");
        if (this.f26602a == null || percentPositionBean == null) {
            return null;
        }
        this.f26624w = new ShakeView(this.f26602a);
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
        float fM25115i = AbstractC6670vo.m25115i(this.f26602a);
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
        int iM25097a = AbstractC6670vo.m25097a(this.f26602a, i6);
        int iM25097a2 = AbstractC6670vo.m25097a(this.f26602a, i5);
        int iM25097a3 = AbstractC6670vo.m25097a(this.f26602a, i3);
        int iM25097a4 = AbstractC6670vo.m25097a(this.f26602a, i4);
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
            iM25097a4 = AbstractC6670vo.m25097a(this.f26602a, i2) / 2;
        }
        if (iM25097a3 == 0) {
            iM25097a3 = AbstractC6670vo.m25097a(this.f26602a, i) / 2;
        }
        marginLayoutParams.topMargin = iM25097a4 - (iM25097a2 / 2);
        marginLayoutParams.leftMargin = iM25097a3 - (iM25097a / 2);
        this.f26624w.setLayoutParams(marginLayoutParams);
        AbstractC6396mh.m23008a("BeiZis", "topMargin = " + marginLayoutParams.topMargin + ",leftMargin = " + marginLayoutParams.leftMargin + ",widthInt = " + iM25097a + ",heightInt = " + iM25097a2);
        this.f26624w.setDownloadApp(Boolean.valueOf(this.f26622u));
        this.f26624w.startShake();
        m24771f();
        return this.f26624w;
    }

    /* JADX INFO: renamed from: b */
    public void m24764b(AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean) {
        if (coolShakeViewBean == null) {
            return;
        }
        AbstractC6396mh.m23009b("ShakeUtil", "setShakeCoolParams mShakeCount:" + coolShakeViewBean.getShakeCount() + ";mRotateCount:" + coolShakeViewBean.getRotatCount());
        try {
            this.f26621t = false;
            m24767c(coolShakeViewBean.getShakeCount());
            m24769d(coolShakeViewBean.getShakeStartAmplitude());
            m24766c(coolShakeViewBean.getShakeEndAmplitude());
            m24762b(coolShakeViewBean.getRotatAmplitude());
            m24752a(coolShakeViewBean.getRotatCount());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24762b(double d) {
        this.f26605d = d;
    }

    /* JADX INFO: renamed from: b */
    private boolean m24746b(float f, float f2, float f3, double d) {
        return Math.sqrt((Math.pow(((double) f) / 9.8d, 2.0d) + Math.pow(((double) f2) / 9.8d, 2.0d)) + Math.pow(((double) f3) / 9.8d, 2.0d)) > d;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m24761b() {
        StringBuilder sb = new StringBuilder();
        sb.append("enter callBackShakeHappened and mShakeStateListener != null ? ");
        sb.append(this.f26614m != null);
        sb.append(",!isCallBack = ");
        sb.append(!this.f26615n);
        AbstractC6396mh.m23008a("BeiZis", sb.toString());
        if (this.f26614m == null || this.f26615n) {
            return;
        }
        AbstractC6396mh.m23008a("BeiZis", "callback onShakeHappened()");
        this.f26615n = true;
        this.f26614m.mo21437a();
    }

    /* JADX INFO: renamed from: b */
    public void m24763b(int i) {
        this.f26625x = i;
        if (i > 0) {
            m24747e();
        } else {
            this.f26594I = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public View m24749a(int i, int i2, AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean, String str) {
        int i3;
        int i4;
        int i5;
        View view;
        AbstractC6396mh.m23008a("BeiZis", "enter getShakeView");
        if (this.f26602a == null || percentPositionBean == null) {
            return null;
        }
        String centerX = percentPositionBean.getCenterX();
        String centerY = percentPositionBean.getCenterY();
        String width = percentPositionBean.getWidth();
        String height = percentPositionBean.getHeight();
        if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
            centerX = "0";
        }
        if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
            centerY = "0";
        }
        if (TextUtils.isEmpty(width) || "0".equals(width)) {
            width = "120";
        }
        if (TextUtils.isEmpty(height) || "0".equals(height)) {
            height = "36";
        }
        float fM25115i = AbstractC6670vo.m25115i(this.f26602a);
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
        int iM25097a = AbstractC6670vo.m25097a(this.f26602a, i6);
        int iM25097a2 = AbstractC6670vo.m25097a(this.f26602a, i5);
        int iM25097a3 = AbstractC6670vo.m25097a(this.f26602a, i3);
        int iM25097a4 = AbstractC6670vo.m25097a(this.f26602a, i4);
        AbstractC6396mh.m23008a("BeiZis", "widthInt = " + iM25097a + ",heightInt = " + iM25097a2);
        if (iM25097a == 0) {
            iM25097a = 360;
        }
        if (iM25097a2 == 0) {
            iM25097a2 = 108;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iM25097a, iM25097a2);
        AbstractC6396mh.m23008a("BeiZis", "centerYInt = " + iM25097a4 + ",centerXInt = " + iM25097a3 + ",adWidthDp = " + i + ",adHeightDp = " + i2);
        float f = (float) i2;
        int iM25097a5 = (AbstractC6670vo.m25097a(this.f26602a, f) - iM25097a4) - iM25097a2;
        if (iM25097a5 < 0) {
            iM25097a5 = AbstractC6670vo.m25097a(this.f26602a, f) / 4;
        }
        marginLayoutParams.topMargin = iM25097a5;
        marginLayoutParams.leftMargin = iM25097a3;
        if (TextUtils.isEmpty(str)) {
            ImageView imageView = new ImageView(this.f26602a);
            if (!this.f26622u) {
                imageView.setImageResource(C5985R.drawable.beizi_icon_shake_native);
                view = imageView;
            } else {
                imageView.setImageResource(C5985R.drawable.beizi_icon_shake_native_download);
                view = imageView;
            }
        } else {
            TextView textView = new TextView(this.f26602a);
            textView.setText(str);
            textView.setTextColor(Color.parseColor("#FFFFFFFF"));
            textView.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
            view = textView;
        }
        view.setLayoutParams(marginLayoutParams);
        AbstractC6396mh.m23008a("BeiZis", "topMargin = " + marginLayoutParams.topMargin + ",leftMargin = " + marginLayoutParams.leftMargin + ",widthInt = " + iM25097a + ",heightInt = " + iM25097a2);
        m24771f();
        return view;
    }

    /* JADX INFO: renamed from: a */
    public void m24758a(Boolean bool) {
        this.f26622u = bool.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public void m24760a(boolean z) {
        this.f26615n = !z;
    }

    /* JADX INFO: renamed from: a */
    public void m24750a(double d) {
        if (this.f26625x > 0) {
            return;
        }
        this.f26597L = d;
        m24747e();
        this.f26594I = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24741a(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            try {
                if (!this.f26615n && System.currentTimeMillis() - this.f26596K >= 50) {
                    Sensor sensor = sensorEvent.sensor;
                    float[] fArr = sensorEvent.values;
                    int type = sensor.getType();
                    if (fArr != null && type == 4) {
                        this.f26596K = System.currentTimeMillis();
                        float f = this.f26627z;
                        if (f != 0.0f) {
                            float f2 = fArr[0];
                            float f3 = fArr[1];
                            float f4 = fArr[2];
                            float f5 = (sensorEvent.timestamp - f) * this.f26586A;
                            float[] fArr2 = this.f26587B;
                            fArr2[0] = (float) (((double) fArr2[0]) + Math.toDegrees(f2 * f5));
                            float[] fArr3 = this.f26587B;
                            fArr3[1] = (float) (((double) fArr3[1]) + Math.toDegrees(f3 * f5));
                            float[] fArr4 = this.f26587B;
                            fArr4[2] = (float) (((double) fArr4[2]) + Math.toDegrees(f4 * f5));
                            float[] fArr5 = this.f26587B;
                            float f6 = fArr5[0];
                            if (f6 > 0.0f) {
                                if (f6 > this.f26591F) {
                                    this.f26591F = f6;
                                }
                            } else if (f6 < this.f26588C) {
                                this.f26588C = f6;
                            }
                            float f7 = fArr5[1];
                            if (f7 > 0.0f) {
                                if (f7 > this.f26592G) {
                                    this.f26592G = f7;
                                }
                            } else if (f7 < this.f26589D) {
                                this.f26589D = f7;
                            }
                            float f8 = fArr5[2];
                            if (f8 > 0.0f) {
                                if (f8 > this.f26593H) {
                                    this.f26593H = f8;
                                }
                            } else if (f8 < this.f26590E) {
                                this.f26590E = f8;
                            }
                            double dMax = Math.max(Math.abs(f6), Math.max(Math.abs(this.f26587B[1]), Math.abs(this.f26587B[2])));
                            if (this.f26600O < dMax) {
                                this.f26600O = dMax;
                            }
                            if (this.f26625x > 0) {
                                m24740a();
                                if (this.f26595J && this.f26594I) {
                                    m24761b();
                                }
                            }
                        }
                        this.f26627z = sensorEvent.timestamp;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private double m24739a(float f, float f2, float f3) {
        return Math.sqrt(Math.pow(f, 2.0d) + Math.pow(f2, 2.0d) + Math.pow(f3, 2.0d));
    }

    /* JADX INFO: renamed from: a */
    private void m24740a() {
        if (this.f26601P == 0) {
            if ((Math.abs(this.f26588C) <= this.f26625x || Math.abs(this.f26591F) <= this.f26625x) && ((Math.abs(this.f26589D) <= this.f26625x || Math.abs(this.f26592G) <= this.f26625x) && (Math.abs(this.f26590E) <= this.f26625x || Math.abs(this.f26593H) <= this.f26625x))) {
                return;
            }
            AbstractC6396mh.m23008a("ShakeUtil", "rotate  xMin: " + String.format("%.4f", Float.valueOf(this.f26588C)) + ",xMax: " + String.format("%.4f", Float.valueOf(this.f26591F)) + ",yMin: " + String.format("%.4f", Float.valueOf(this.f26589D)) + ",yMax: " + String.format("%.4f", Float.valueOf(this.f26592G)) + ",zMin: " + String.format("%.4f", Float.valueOf(this.f26590E)) + ",zMax: " + String.format("%.4f", Float.valueOf(this.f26593H)));
            this.f26594I = true;
            return;
        }
        if (Math.abs(this.f26588C) > this.f26625x || Math.abs(this.f26591F) > this.f26625x || Math.abs(this.f26589D) > this.f26625x || Math.abs(this.f26592G) > this.f26625x || Math.abs(this.f26590E) > this.f26625x || Math.abs(this.f26593H) > this.f26625x) {
            AbstractC6396mh.m23008a("ShakeUtil", "rotate  xMin: " + String.format("%.4f", Float.valueOf(this.f26588C)) + ",xMax: " + String.format("%.4f", Float.valueOf(this.f26591F)) + ",yMin: " + String.format("%.4f", Float.valueOf(this.f26589D)) + ",yMax: " + String.format("%.4f", Float.valueOf(this.f26592G)) + ",zMin: " + String.format("%.4f", Float.valueOf(this.f26590E)) + ",zMax: " + String.format("%.4f", Float.valueOf(this.f26593H)));
            this.f26594I = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24751a(double d, double d2) {
        this.f26603b = d;
        this.f26604c = d2;
        this.f26610i = -100.0f;
        this.f26611j = -100.0f;
        this.f26612k = -100.0f;
        this.f26613l = 0;
        this.f26616o = 200;
        this.f26608g = 0;
        this.f26609h = 0;
        this.f26588C = 0.0f;
        this.f26589D = 0.0f;
        this.f26590E = 0.0f;
        this.f26591F = 0.0f;
        this.f26592G = 0.0f;
        this.f26593H = 0.0f;
        this.f26627z = 0.0f;
        this.f26595J = false;
        if (this.f26625x <= 0 || !this.f26598M) {
            return;
        }
        this.f26594I = false;
    }
}
