package com.beizi.fusion;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.TwistView;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.beizi.fusion.mm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6401mm {

    /* JADX INFO: renamed from: q */
    private static final String f25233q = "mm";

    /* JADX INFO: renamed from: r */
    private static SensorManager f25234r;

    /* JADX INFO: renamed from: s */
    private static String f25235s;

    /* JADX INFO: renamed from: t */
    private static String f25236t;

    /* JADX INFO: renamed from: u */
    private static String f25237u;

    /* JADX INFO: renamed from: v */
    private static String f25238v;

    /* JADX INFO: renamed from: a */
    private Context f25239a;

    /* JADX INFO: renamed from: h */
    private long f25246h;

    /* JADX INFO: renamed from: i */
    private double f25247i;

    /* JADX INFO: renamed from: j */
    private double f25248j;

    /* JADX INFO: renamed from: k */
    private TwistView f25249k;

    /* JADX INFO: renamed from: o */
    private Boolean f25253o;

    /* JADX INFO: renamed from: b */
    private long f25240b = 0;

    /* JADX INFO: renamed from: c */
    private double f25241c = -999.0d;

    /* JADX INFO: renamed from: d */
    private double f25242d = -999.0d;

    /* JADX INFO: renamed from: e */
    private boolean f25243e = false;

    /* JADX INFO: renamed from: f */
    private boolean f25244f = false;

    /* JADX INFO: renamed from: g */
    private int f25245g = 0;

    /* JADX INFO: renamed from: l */
    private boolean f25250l = false;

    /* JADX INFO: renamed from: m */
    private boolean f25251m = false;

    /* JADX INFO: renamed from: n */
    private e f25252n = null;

    /* JADX INFO: renamed from: p */
    private final SensorEventListener f25254p = new a();

    /* JADX INFO: renamed from: com.beizi.fusion.mm$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements SensorEventListener {
        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            try {
                if (System.currentTimeMillis() - C6401mm.this.f25240b < 80) {
                    return;
                }
                C6401mm.this.f25240b = System.currentTimeMillis();
                float[] fArr = sensorEvent.values;
                double d = ((double) fArr[0]) / 9.8d;
                double d2 = ((double) fArr[1]) / 9.8d;
                double d3 = ((double) fArr[2]) / 9.8d;
                double degrees = Math.toDegrees(Math.atan2(d, d2));
                double d4 = degrees <= 0.0d ? (-degrees) - 180.0d : 180.0d - degrees;
                double degrees2 = Math.toDegrees(Math.atan2(d, d3));
                double d5 = degrees2 <= 0.0d ? (-degrees2) - 180.0d : 180.0d - degrees2;
                double degrees3 = Math.toDegrees(Math.atan2(d3, Math.sqrt((d * d) + (d2 * d2)))) + 90.0d;
                if (degrees3 > 45.0d && degrees3 < 135.0d && (Math.abs((Math.sin(d2) / 3.141592653589793d) * 180.0d) >= 45.0d || !C6401mm.this.f25243e)) {
                    if (C6401mm.this.f25242d != -999.0d && C6401mm.this.f25244f) {
                        if ((d4 >= C6401mm.this.f25242d && d4 - C6401mm.this.f25242d > C6401mm.this.f25247i && d4 - C6401mm.this.f25242d <= 180.0d) || (d4 < C6401mm.this.f25242d && C6401mm.this.f25242d > 0.0d && (360.0d - C6401mm.this.f25242d) + d4 > C6401mm.this.f25247i && (360.0d - C6401mm.this.f25242d) + d4 <= 180.0d)) {
                            AbstractC6396mh.m23009b(C6401mm.f25233q, "11111发生垂直状态滚动 rollStatus:" + C6401mm.this.f25245g);
                            C6401mm.this.f25245g = 1;
                            C6401mm.this.m23057i();
                            return;
                        }
                        if (d4 < C6401mm.this.f25242d || ((d4 - C6401mm.this.f25242d >= C6401mm.this.f25248j || Math.abs(d4 - C6401mm.this.f25242d) > 180.0d) && (Math.abs(d4 - C6401mm.this.f25242d) < 180.0d || (-(360.0d - Math.abs(d4 - C6401mm.this.f25242d))) >= C6401mm.this.f25248j))) {
                            if (d4 >= C6401mm.this.f25242d) {
                                return;
                            }
                            if ((d4 - C6401mm.this.f25242d >= C6401mm.this.f25248j || Math.abs(d4 - C6401mm.this.f25242d) > 180.0d) && (Math.abs(d4 - C6401mm.this.f25242d) < 180.0d || 360.0d - Math.abs(d4 - C6401mm.this.f25242d) >= C6401mm.this.f25248j)) {
                                return;
                            }
                        }
                        if (C6401mm.this.f25245g == 1) {
                            C6401mm.this.f25245g = 2;
                            AbstractC6396mh.m23008a(C6401mm.f25233q, "发生垂直状态回滚");
                            C6401mm.this.m23057i();
                            return;
                        }
                        return;
                    }
                    C6401mm.this.f25242d = d4;
                    C6401mm.this.f25244f = true;
                    C6401mm.this.f25243e = false;
                    return;
                }
                if (C6401mm.this.f25241c != -999.0d && C6401mm.this.f25243e) {
                    if ((d5 >= C6401mm.this.f25241c && d5 - C6401mm.this.f25241c > C6401mm.this.f25247i && d5 - C6401mm.this.f25241c <= 180.0d) || (d5 < C6401mm.this.f25241c && C6401mm.this.f25241c > 0.0d && (360.0d - C6401mm.this.f25241c) + d5 > C6401mm.this.f25247i && (360.0d - C6401mm.this.f25241c) + d5 <= 180.0d)) {
                        AbstractC6396mh.m23009b(C6401mm.f25233q, "11111发生水平状态滚动 rollStatus:" + C6401mm.this.f25245g);
                        C6401mm.this.f25245g = 1;
                        C6401mm.this.m23057i();
                        return;
                    }
                    if (d5 < C6401mm.this.f25241c || ((d5 - C6401mm.this.f25241c >= C6401mm.this.f25248j || Math.abs(d5 - C6401mm.this.f25241c) > 180.0d) && (Math.abs(d5 - C6401mm.this.f25241c) < 180.0d || (-(360.0d - Math.abs(d5 - C6401mm.this.f25241c))) >= C6401mm.this.f25248j))) {
                        if (d5 >= C6401mm.this.f25241c) {
                            return;
                        }
                        if ((d5 - C6401mm.this.f25241c >= C6401mm.this.f25248j || Math.abs(d5 - C6401mm.this.f25241c) > 180.0d) && (Math.abs(d5 - C6401mm.this.f25241c) < 180.0d || 360.0d - Math.abs(d5 - C6401mm.this.f25241c) >= C6401mm.this.f25248j)) {
                            return;
                        }
                    }
                    AbstractC6396mh.m23008a(C6401mm.f25233q, "2222发生水平状态回滚 rollStatus:" + C6401mm.this.f25245g);
                    if (C6401mm.this.f25245g == 1) {
                        C6401mm.this.f25245g = 2;
                        AbstractC6396mh.m23008a(C6401mm.f25233q, "发生水平状态回滚");
                        C6401mm.this.m23057i();
                        return;
                    }
                    return;
                }
                C6401mm.this.f25241c = d5;
                C6401mm.this.f25243e = true;
                C6401mm.this.f25244f = false;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mm$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6401mm.this.f25251m) {
                return;
            }
            C6401mm.this.f25251m = true;
            if (C6401mm.this.f25252n != null) {
                C6401mm.this.f25252n.mo22379a(C6401mm.f25235s, C6401mm.f25236t, C6401mm.f25237u, C6401mm.f25238v, C6401mm.f25235s, C6401mm.f25236t, C6401mm.f25237u, C6401mm.f25238v);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mm$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                String unused = C6401mm.f25235s = motionEvent.getX() + "";
                String unused2 = C6401mm.f25236t = motionEvent.getY() + "";
                String unused3 = C6401mm.f25237u = motionEvent.getRawX() + "";
                String unused4 = C6401mm.f25238v = motionEvent.getRawY() + "";
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mm$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements TwistView.InterfaceC6735i {
        public d() {
        }

        @Override // com.beizi.fusion.widget.TwistView.InterfaceC6735i
        /* JADX INFO: renamed from: a */
        public void mo23072a() {
            if (C6401mm.this.f25250l) {
                return;
            }
            C6401mm.this.f25250l = true;
            if (C6401mm.this.f25252n != null) {
                C6401mm.this.f25252n.mo22378a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mm$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo22378a();

        /* JADX INFO: renamed from: a */
        void mo22379a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    public C6401mm(Context context) {
        this.f25239a = context;
        f25234r = (SensorManager) context.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m23057i() {
        TwistView twistView = this.f25249k;
        if (twistView != null) {
            twistView.updateRollStatus(this.f25245g);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m23069f() {
        SensorManager sensorManager = f25234r;
        if (sensorManager != null) {
            sensorManager.registerListener(this.f25254p, sensorManager.getDefaultSensor(1), 100000);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m23070g() {
        this.f25251m = false;
    }

    /* JADX INFO: renamed from: h */
    public void m23071h() {
        SensorManager sensorManager = f25234r;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f25254p);
        }
        TwistView twistView = this.f25249k;
        if (twistView != null) {
            twistView.destroyView();
            this.f25249k = null;
        }
        this.f25251m = false;
        this.f25250l = false;
    }

    /* JADX INFO: renamed from: b */
    public void m23068b(double d2) {
        this.f25247i = d2;
    }

    /* JADX INFO: renamed from: a */
    public void m23063a(ViewGroup viewGroup, int i, int i2, AdSpacesBean.BuyerBean.RollViewBean rollViewBean) {
        AdSpacesBean.BuyerBean.PercentPositionBean position;
        int i3;
        int i4;
        int i5;
        String downloadSubTitle;
        AbstractC6396mh.m23008a("BeiZis", "enter addRollView");
        if (this.f25239a == null || viewGroup == null || rollViewBean == null || (position = rollViewBean.getPosition()) == null) {
            return;
        }
        this.f25249k = new TwistView(this.f25239a);
        String centerX = position.getCenterX();
        String centerY = position.getCenterY();
        String width = position.getWidth();
        String height = position.getHeight();
        if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
            centerX = "85%";
        }
        if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
            centerY = "50%";
        }
        if (TextUtils.isEmpty(width) || "0".equals(width)) {
            width = "340";
        }
        if (TextUtils.isEmpty(height) || "0".equals(height)) {
            height = "70";
        }
        float fM25115i = AbstractC6670vo.m25115i(this.f25239a);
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
        int iM25097a = AbstractC6670vo.m25097a(this.f25239a, i6);
        int iM25097a2 = AbstractC6670vo.m25097a(this.f25239a, i5 + 95);
        int iM25097a3 = AbstractC6670vo.m25097a(this.f25239a, i3);
        int iM25097a4 = AbstractC6670vo.m25097a(this.f25239a, i4);
        AbstractC6396mh.m23008a("BeiZis", "widthInt = " + iM25097a + ",heightInt = " + iM25097a2);
        int iM25097a5 = AbstractC6670vo.m25097a(this.f25239a, 340.0f);
        int iM25097a6 = AbstractC6670vo.m25097a(this.f25239a, 165.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM25097a5, iM25097a6);
        AbstractC6396mh.m23008a("BeiZis", "centerYInt = " + iM25097a4 + ",centerXInt = " + iM25097a3 + ",adWidthDp = " + i + ",adHeightDp = " + i2);
        if (iM25097a4 == 0) {
            iM25097a4 = AbstractC6670vo.m25097a(this.f25239a, i2) / 2;
        }
        if (iM25097a3 == 0) {
            iM25097a3 = AbstractC6670vo.m25097a(this.f25239a, i) / 2;
        }
        layoutParams.topMargin = iM25097a4 - (iM25097a6 / 2);
        layoutParams.leftMargin = iM25097a3 - (iM25097a5 / 2);
        this.f25249k.setTwistTotalLayoutWidthAndHeight(iM25097a5, iM25097a6);
        this.f25249k.setLayoutParams(layoutParams);
        this.f25249k.setTwistTotalLayoutBg(rollViewBean.getBgColor());
        this.f25249k.setMainTitleText(rollViewBean.getTitle());
        if (!this.f25253o.booleanValue()) {
            downloadSubTitle = rollViewBean.getSubTitle();
        } else {
            downloadSubTitle = rollViewBean.getDownloadSubTitle();
            if (TextUtils.isEmpty(downloadSubTitle)) {
                downloadSubTitle = "下载应用";
            }
        }
        this.f25249k.setDescribeText(downloadSubTitle);
        this.f25249k.setJumpClickListener(new b());
        this.f25249k.setJumpOnTouchListener(new c());
        this.f25249k.setRotationEndCallback(new d());
        viewGroup.addView(this.f25249k, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public void m23066a(AdSpacesBean.BuyerBean.RollViewBean rollViewBean) {
        if (rollViewBean == null) {
            return;
        }
        try {
            AbstractC6396mh.m23008a(f25233q, "setRollParams getRollTime:" + rollViewBean.getRollTime() + ";getRollPlusAmplitude:" + rollViewBean.getRollPlusAmplitude() + ";getRollMinusAmplitude:" + rollViewBean.getRollMinusAmplitude());
            m23062a(rollViewBean.getRollTime());
            m23068b(rollViewBean.getRollPlusAmplitude());
            m23061a(rollViewBean.getRollMinusAmplitude());
            TwistView twistView = this.f25249k;
            if (twistView != null) {
                twistView.setDurationAnimation(rollViewBean.getRollTime());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23065a(AdSpacesBean.BuyerBean.CoolRollViewBean coolRollViewBean) {
        if (coolRollViewBean == null) {
            return;
        }
        try {
            AbstractC6396mh.m23008a(f25233q, "setRollCoolParams getRollTime:" + coolRollViewBean.getRollTime() + ";getRollPlusAmplitude:" + coolRollViewBean.getRollPlusAmplitude() + ";getRollMinusAmplitude:" + coolRollViewBean.getRollMinusAmplitude());
            m23062a(coolRollViewBean.getRollTime());
            m23068b(coolRollViewBean.getRollPlusAmplitude());
            m23061a(coolRollViewBean.getRollMinusAmplitude());
            TwistView twistView = this.f25249k;
            if (twistView != null) {
                twistView.setDurationAnimation(coolRollViewBean.getRollTime());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23062a(long j) {
        this.f25246h = j;
    }

    /* JADX INFO: renamed from: a */
    public void m23061a(double d2) {
        this.f25248j = d2;
    }

    /* JADX INFO: renamed from: a */
    public void m23064a(e eVar) {
        this.f25252n = eVar;
    }

    /* JADX INFO: renamed from: a */
    public void m23067a(Boolean bool) {
        this.f25253o = bool;
    }
}
