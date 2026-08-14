package com.octopus.p1218ad.p1232d;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1219a.C17087c;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1257e.C17193b;
import com.ubixnow.ooooo.o0O0o;
import java.util.Random;

/* JADX INFO: renamed from: com.octopus.ad.d.l */
/* JADX INFO: compiled from: ShakeUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17190l {

    /* JADX INFO: renamed from: a */
    public static volatile long f63118a;

    /* JADX INFO: renamed from: b */
    private static SensorManager f63119b;

    /* JADX INFO: renamed from: A */
    private View f63120A;

    /* JADX INFO: renamed from: B */
    private float f63121B;

    /* JADX INFO: renamed from: c */
    private Context f63125c;

    /* JADX INFO: renamed from: d */
    private double f63126d;

    /* JADX INFO: renamed from: e */
    private double f63127e;

    /* JADX INFO: renamed from: f */
    private double f63128f;

    /* JADX INFO: renamed from: g */
    private int f63129g;

    /* JADX INFO: renamed from: h */
    private int f63130h;

    /* JADX INFO: renamed from: k */
    private int f63133k;

    /* JADX INFO: renamed from: m */
    private C17193b f63135m;

    /* JADX INFO: renamed from: n */
    private a f63136n;

    /* JADX INFO: renamed from: z */
    private View f63148z;

    /* JADX INFO: renamed from: i */
    private int f63131i = 0;

    /* JADX INFO: renamed from: j */
    private int f63132j = 0;

    /* JADX INFO: renamed from: l */
    private int f63134l = 0;

    /* JADX INFO: renamed from: o */
    private boolean f63137o = false;

    /* JADX INFO: renamed from: p */
    private String f63138p = "50%";

    /* JADX INFO: renamed from: q */
    private String f63139q = "70%";

    /* JADX INFO: renamed from: r */
    private String f63140r = "140";

    /* JADX INFO: renamed from: s */
    private String f63141s = "140";

    /* JADX INFO: renamed from: t */
    private boolean f63142t = false;

    /* JADX INFO: renamed from: u */
    private boolean f63143u = false;

    /* JADX INFO: renamed from: v */
    private boolean f63144v = false;

    /* JADX INFO: renamed from: w */
    private boolean f63145w = false;

    /* JADX INFO: renamed from: x */
    private boolean f63146x = false;

    /* JADX INFO: renamed from: y */
    private boolean f63147y = false;

    /* JADX INFO: renamed from: C */
    private final float[] f63122C = new float[3];

    /* JADX INFO: renamed from: D */
    private int f63123D = 2;

    /* JADX INFO: renamed from: E */
    private final SensorEventListener f63124E = new SensorEventListener() { // from class: com.octopus.ad.d.l.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0168  */
        /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
        @Override // android.hardware.SensorEventListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onSensorChanged(SensorEvent sensorEvent) {
            int degrees;
            int degrees2;
            int i;
            float[] fArr = sensorEvent.values;
            if (fArr.length < 3) {
                return;
            }
            int degrees3 = 0;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            if (sensorEvent.sensor.getType() == 1) {
                C17190l c17190l = C17190l.this;
                if (c17190l.m74559a(f, f2, f3, c17190l.f63126d)) {
                    C17190l.this.f63134l = 1;
                }
                if (C17190l.this.f63134l == 1) {
                    C17190l c17190l2 = C17190l.this;
                    if (c17190l2.m74563b(f, f2, f3, c17190l2.f63127e)) {
                        C17190l.this.f63134l = 2;
                        C17190l.m74569d(C17190l.this);
                    }
                }
            } else {
                if (sensorEvent.sensor.getType() == 4) {
                    if (C17190l.this.f63130h == 0) {
                        return;
                    }
                    if (C17190l.this.f63121B != 0.0f) {
                        float f4 = (sensorEvent.timestamp - C17190l.this.f63121B) * 1.0E-9f;
                        float[] fArr2 = C17190l.this.f63122C;
                        fArr2[0] = fArr2[0] + (f * f4);
                        float[] fArr3 = C17190l.this.f63122C;
                        fArr3[1] = fArr3[1] + (f2 * f4);
                        float[] fArr4 = C17190l.this.f63122C;
                        fArr4[2] = fArr4[2] + (f4 * f3);
                        degrees3 = (int) Math.toDegrees(C17190l.this.f63122C[0]);
                        degrees = (int) Math.toDegrees(C17190l.this.f63122C[1]);
                        degrees2 = (int) Math.toDegrees(C17190l.this.f63122C[2]);
                    } else {
                        degrees = 0;
                        degrees2 = 0;
                    }
                    C17190l.this.f63121B = sensorEvent.timestamp;
                    double d = degrees3;
                    if (d > C17190l.this.f63128f) {
                        C17190l.this.f63142t = true;
                        C17190l.m74581i(C17190l.this);
                    }
                    if (d < (-C17190l.this.f63128f)) {
                        C17190l.this.f63143u = true;
                        C17190l.m74581i(C17190l.this);
                    }
                    double d2 = degrees;
                    if (d2 > C17190l.this.f63128f) {
                        C17190l.this.f63144v = true;
                        C17190l.m74581i(C17190l.this);
                    }
                    if (d2 < (-C17190l.this.f63128f)) {
                        C17190l.this.f63145w = true;
                        C17190l.m74581i(C17190l.this);
                    }
                    double d3 = degrees2;
                    if (d3 > C17190l.this.f63128f) {
                        C17190l.this.f63146x = true;
                        C17190l.m74581i(C17190l.this);
                    }
                    if (d3 < (-C17190l.this.f63128f)) {
                        C17190l.this.f63147y = true;
                        C17190l.m74581i(C17190l.this);
                    }
                }
                if (C17190l.this.f63131i < C17190l.this.f63129g) {
                    if ((C17190l.this.f63130h >= 2 || C17190l.this.f63132j < C17190l.this.f63130h) && !((C17190l.this.f63142t && C17190l.this.f63143u) || ((C17190l.this.f63144v && C17190l.this.f63145w) || (C17190l.this.f63146x && C17190l.this.f63147y)))) {
                        return;
                    }
                    float fAbs = Math.abs(f);
                    float fAbs2 = Math.abs(f2);
                    float fAbs3 = Math.abs(f3);
                    float fMax = Math.max(Math.max(fAbs, fAbs2), fAbs3);
                    float fM74594a = C17190l.this.m74594a(fAbs, fMax);
                    float fM74594a2 = C17190l.this.m74594a(fAbs2, fMax);
                    float fM74594a3 = C17190l.this.m74594a(fAbs3, fMax);
                    double dM74553a = C17190l.this.m74553a(fM74594a, fM74594a2, fM74594a3);
                    int iAbs = Math.abs(degrees3);
                    int iAbs2 = Math.abs(degrees);
                    int iMax = Math.max(Math.max(iAbs, iAbs2), Math.abs(degrees2));
                    if (iMax < 35) {
                        int iNextInt = new Random().nextInt(30) + 35;
                        if (iAbs == iMax) {
                            degrees3 = degrees3 < 0 ? -iNextInt : iNextInt;
                        } else if (iAbs2 == iMax) {
                            degrees = degrees < 0 ? -iNextInt : iNextInt;
                        } else {
                            degrees2 = degrees2 < 0 ? -iNextInt : iNextInt;
                        }
                        i = iNextInt;
                    } else {
                        i = iMax;
                    }
                    C17088d c17088d = new C17088d(C17190l.this.f63133k, C17190l.this.m74568d(), C17190l.this.m74571e(), fM74594a, fM74594a2, fM74594a3, (int) dM74553a, i, Math.max(C17190l.this.f63131i, C17190l.this.f63132j));
                    if (C17190l.this.f63133k == 1) {
                        c17088d.m73914a(degrees3, degrees, degrees2, new Random().nextInt(500) + 3000);
                    }
                    C17190l.this.m74601a(c17088d);
                    return;
                }
                return;
            }
            degrees = 0;
            degrees2 = 0;
            if (C17190l.this.f63131i < C17190l.this.f63129g) {
            }
        }
    };

    /* JADX INFO: renamed from: com.octopus.ad.d.l$a */
    /* JADX INFO: compiled from: ShakeUtil.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo74610a(C17088d c17088d);
    }

    /* JADX INFO: renamed from: a */
    public float m74594a(float f, float f2) {
        return (f != f2 || f > 15.0f) ? f : (15.0f + f) - ((int) f);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m74569d(C17190l c17190l) {
        int i = c17190l.f63131i;
        c17190l.f63131i = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m74581i(C17190l c17190l) {
        int i = c17190l.f63132j;
        c17190l.f63132j = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public void m74603a(String str, String str2, String str3, String str4) {
        this.f63138p = str;
        this.f63139q = str2;
        this.f63140r = str3;
        this.f63141s = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public int m74568d() {
        Context context;
        View view = this.f63148z;
        int width = view != null ? view.getWidth() : 0;
        return (width > 0 || (context = this.f63125c) == null) ? width : ViewUtil.getScreenWidth(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public int m74571e() {
        Context context;
        View view = this.f63148z;
        int height = view != null ? view.getHeight() : 0;
        return (height > 0 || (context = this.f63125c) == null) ? height : ViewUtil.getScreenHeight(context);
    }

    public C17190l(Context context) {
        this.f63125c = context;
        f63119b = (SensorManager) context.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
        m74575f();
    }

    /* JADX INFO: renamed from: a */
    public void m74600a(C17087c.v vVar) {
        if (vVar == null) {
            return;
        }
        m74597a(vVar.m73800d());
        m74605b(vVar.m73800d());
        m74608c(vVar.m73804f());
        m74609c(vVar.m73798c());
        m74606b(vVar.m73808h());
        m74598a(1);
    }

    /* JADX INFO: renamed from: f */
    private void m74575f() {
        m74597a(1.5d);
        m74605b(1.5d);
        m74608c(35.0d);
        m74609c(2);
        m74598a(1);
    }

    /* JADX INFO: renamed from: a */
    public void m74597a(double d) {
        this.f63126d = d;
    }

    /* JADX INFO: renamed from: b */
    public void m74605b(double d) {
        this.f63127e = d;
    }

    /* JADX INFO: renamed from: c */
    public void m74608c(double d) {
        this.f63128f = d;
    }

    /* JADX INFO: renamed from: a */
    public void m74598a(int i) {
        this.f63129g = i;
    }

    /* JADX INFO: renamed from: b */
    public void m74606b(int i) {
        this.f63133k = i;
    }

    /* JADX INFO: renamed from: a */
    public void m74602a(a aVar) {
        this.f63136n = aVar;
    }

    /* JADX INFO: renamed from: c */
    public void m74609c(int i) {
        this.f63130h = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m74559a(float f, float f2, float f3, double d) {
        return Math.sqrt((Math.pow(((double) f) / 9.8d, 2.0d) + Math.pow(((double) f2) / 9.8d, 2.0d)) + Math.pow(((double) f3) / 9.8d, 2.0d)) > d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m74563b(float f, float f2, float f3, double d) {
        return Math.sqrt((Math.pow(((double) f) / 9.8d, 2.0d) + Math.pow(((double) f2) / 9.8d, 2.0d)) + Math.pow(((double) f3) / 9.8d, 2.0d)) > d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public double m74553a(float f, float f2, float f3) {
        return Math.sqrt(Math.pow(f, 2.0d) + Math.pow(f2, 2.0d) + Math.pow(f3, 2.0d));
    }

    /* JADX INFO: renamed from: a */
    public void m74601a(C17088d c17088d) {
        View view = this.f63120A;
        if (view == null || !view.isShown()) {
            m74604b();
            return;
        }
        if (System.currentTimeMillis() - f63118a > 1000) {
            StringBuilder sb = new StringBuilder();
            sb.append("enter callBackShakeHappened and mShakeStateListener != null ? ");
            sb.append(this.f63136n != null);
            sb.append(",!isCallBack = ");
            sb.append(!this.f63137o);
            C17177f.m74449a("OctopusAd", sb.toString());
            if (this.f63136n == null || this.f63137o) {
                return;
            }
            C17177f.m74449a("OctopusAd", "callback onShakeHappened()");
            this.f63136n.mo74610a(c17088d);
            this.f63137o = true;
            int i = this.f63123D;
            if (i == 1) {
                m74577g();
                m74607c();
            } else if (i == 2) {
                m74596a();
            } else if (i == 3) {
                m74558a(2000L);
            }
            f63118a = System.currentTimeMillis();
            return;
        }
        m74604b();
    }

    /* JADX INFO: renamed from: a */
    public void m74599a(View view) {
        try {
            this.f63120A = view;
            SensorManager sensorManager = f63119b;
            if (sensorManager != null) {
                sensorManager.registerListener(this.f63124E, sensorManager.getDefaultSensor(1), 2);
                SensorManager sensorManager2 = f63119b;
                sensorManager2.registerListener(this.f63124E, sensorManager2.getDefaultSensor(4), 2);
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m74577g() {
        SensorManager sensorManager = f63119b;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f63124E);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74596a() {
        C17177f.m74449a("OctopusAd", "enter unRegisterShakeListenerAndSetDefault");
        m74580h();
        m74577g();
        m74607c();
    }

    /* JADX INFO: renamed from: h */
    private void m74580h() {
        C17193b c17193b = this.f63135m;
        if (c17193b != null) {
            c17193b.m74626b();
            ViewUtil.removeChildFromParent(this.f63135m);
            this.f63135m = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m74558a(long j) {
        new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.d.l.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C17190l.this.m74604b();
                } catch (Exception e) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                }
            }
        }, j);
    }

    /* JADX INFO: renamed from: b */
    public void m74604b() {
        this.f63142t = false;
        this.f63143u = false;
        this.f63144v = false;
        this.f63145w = false;
        this.f63146x = false;
        this.f63147y = false;
        this.f63137o = false;
        this.f63131i = 0;
        this.f63132j = 0;
        this.f63134l = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m74607c() {
        this.f63142t = false;
        this.f63143u = false;
        this.f63144v = false;
        this.f63145w = false;
        this.f63146x = false;
        this.f63147y = false;
        this.f63137o = false;
        this.f63131i = 0;
        this.f63132j = 0;
        this.f63134l = 0;
        this.f63136n = null;
        this.f63125c = null;
        this.f63135m = null;
        this.f63120A = null;
    }

    /* JADX INFO: renamed from: a */
    public View m74595a(View view, View view2, float f, String str, EnumC17305p enumC17305p, boolean z) {
        String str2;
        int i;
        int i2;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        C17177f.m74449a("OctopusAd", "enter getShakeView");
        if (this.f63125c == null || view == null || view2 == null) {
            return null;
        }
        if (this.f63130h == 0 && this.f63129g == 0) {
            return null;
        }
        this.f63148z = view;
        this.f63120A = view2;
        int iPx2dip = ViewUtil.px2dip(view2.getContext(), view2.getWidth());
        int iPx2dip2 = ViewUtil.px2dip(view2.getContext(), view2.getHeight());
        if (!TextUtils.isEmpty(str)) {
            str2 = str;
        } else if (this.f63133k == 0) {
            str2 = "摇一摇跳转至\n第三方应用或详情页";
        } else {
            str2 = "转一转跳转至\n第三方应用或详情页";
        }
        if (TextUtils.isEmpty(this.f63138p) || "0".equals(this.f63138p)) {
            this.f63138p = "50%";
        }
        if (TextUtils.isEmpty(this.f63139q) || "0".equals(this.f63139q)) {
            this.f63139q = "50%";
        }
        if (TextUtils.isEmpty(this.f63140r) || "0".equals(this.f63140r)) {
            this.f63140r = "180";
        }
        if (TextUtils.isEmpty(this.f63141s) || "0".equals(this.f63141s)) {
            this.f63141s = "180";
        }
        if (this.f63138p.endsWith("%")) {
            String str3 = this.f63138p;
            i = (Integer.parseInt(str3.substring(0, str3.indexOf("%"))) * iPx2dip) / 100;
        } else {
            i = Integer.parseInt(this.f63138p);
        }
        if (this.f63139q.endsWith("%")) {
            String str4 = this.f63139q;
            i2 = (Integer.parseInt(str4.substring(0, str4.indexOf("%"))) * iPx2dip2) / 100;
        } else {
            i2 = Integer.parseInt(this.f63139q);
        }
        if (this.f63140r.endsWith("%")) {
            String str5 = this.f63140r;
            i3 = (Integer.parseInt(str5.substring(0, str5.indexOf("%"))) * iPx2dip) / 100;
        } else {
            i3 = Integer.parseInt(this.f63140r);
        }
        if (i3 > iPx2dip) {
            i3 = iPx2dip;
        }
        if (this.f63141s.endsWith("%")) {
            String str6 = this.f63141s;
            i4 = (Integer.parseInt(str6.substring(0, str6.indexOf("%"))) * iPx2dip2) / 100;
        } else {
            i4 = Integer.parseInt(this.f63141s);
        }
        if (i4 > iPx2dip2) {
            i4 = iPx2dip2;
        }
        int iDip2px = ViewUtil.dip2px(this.f63125c, i3);
        int iDip2px2 = ViewUtil.dip2px(this.f63125c, i4);
        int iDip2px3 = ViewUtil.dip2px(this.f63125c, i);
        int iDip2px4 = ViewUtil.dip2px(this.f63125c, i2);
        C17177f.m74449a("OctopusAd", "widthInt = " + iDip2px + ",heightInt = " + iDip2px2);
        C17177f.m74449a("OctopusAd", "centerYInt = " + iDip2px4 + ",centerXInt = " + iDip2px3 + ",adWidthDp = " + iPx2dip + ",adHeightDp = " + iPx2dip2);
        if (iDip2px4 == 0) {
            iDip2px4 = ViewUtil.dip2px(this.f63125c, iPx2dip2) / 2;
        }
        if (z) {
            f2 = 1.0f;
        } else {
            if (enumC17305p != EnumC17305p.BANNER) {
                f4 = (enumC17305p == EnumC17305p.INTERSTITIAL || enumC17305p == EnumC17305p.NATIVE) ? iPx2dip / 360.0f : 0.5f;
                f2 = 1.0f;
            }
            f2 = f4;
        }
        if (f2 < 1.0f) {
            iDip2px = (int) (iDip2px * f2);
            iDip2px2 = (int) (iDip2px2 * f2);
            f3 = f * f2;
        } else {
            f3 = f;
        }
        C17193b c17193b = new C17193b(this.f63125c, iDip2px, f3, f2, this.f63133k);
        this.f63135m = c17193b;
        c17193b.setTitleText(str2);
        if (enumC17305p == EnumC17305p.NATIVE || enumC17305p == EnumC17305p.BANNER) {
            this.f63135m.setLayoutParams(new FrameLayout.LayoutParams(iDip2px, -2, 17));
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDip2px, -2);
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iDip2px4 - (iDip2px2 / 2);
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = iDip2px3 - (iDip2px / 2);
            this.f63135m.setLayoutParams(layoutParams);
            C17177f.m74449a("OctopusAd", "topMargin = " + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ",leftMargin = " + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ",widthInt = " + iDip2px + ",heightInt = " + iDip2px2);
        }
        this.f63135m.m74624a();
        return this.f63135m;
    }
}
