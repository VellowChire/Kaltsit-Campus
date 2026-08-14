package com.beizi.fusion;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.motion.widget.Key;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.model.AdSpacesBean;
import com.byazt.p428i.C8209z;
import com.ubixnow.ooooo.o0O0o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.s7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6569s7 {

    /* JADX INFO: renamed from: R */
    private static final String f26298R = "s7";

    /* JADX INFO: renamed from: S */
    private static SensorManager f26299S;

    /* JADX INFO: renamed from: H */
    private AnimatorSet f26307H;

    /* JADX INFO: renamed from: I */
    private boolean f26308I;

    /* JADX INFO: renamed from: J */
    private String f26309J;

    /* JADX INFO: renamed from: K */
    private float f26310K;

    /* JADX INFO: renamed from: L */
    private float f26311L;

    /* JADX INFO: renamed from: M */
    private float f26312M;

    /* JADX INFO: renamed from: N */
    private float f26313N;

    /* JADX INFO: renamed from: O */
    private float f26314O;

    /* JADX INFO: renamed from: P */
    private float f26315P;

    /* JADX INFO: renamed from: a */
    private Context f26317a;

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.EulerAngleViewBean f26318b;

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.EulerAngleViewBean f26319c;

    /* JADX INFO: renamed from: d */
    private AdSpacesBean.BuyerBean.EulerAngleViewRuleBean f26320d;

    /* JADX INFO: renamed from: e */
    private AdSpacesBean.BuyerBean.EulerAngleViewRuleBean f26321e;

    /* JADX INFO: renamed from: f */
    private AdSpacesBean.BuyerBean.EulerAngleViewRuleBean f26322f;

    /* JADX INFO: renamed from: g */
    private AdSpacesBean.BuyerBean.EulerAngleRenderBean f26323g;

    /* JADX INFO: renamed from: j */
    private Sensor f26326j;

    /* JADX INFO: renamed from: n */
    private String f26330n;

    /* JADX INFO: renamed from: o */
    private String f26331o;

    /* JADX INFO: renamed from: p */
    private String f26332p;

    /* JADX INFO: renamed from: s */
    private float f26335s;

    /* JADX INFO: renamed from: t */
    private e f26336t;

    /* JADX INFO: renamed from: w */
    private String f26339w;

    /* JADX INFO: renamed from: h */
    private float f26324h = 1.0E-9f;

    /* JADX INFO: renamed from: i */
    private float[] f26325i = new float[3];

    /* JADX INFO: renamed from: k */
    private double f26327k = 0.0d;

    /* JADX INFO: renamed from: l */
    private double f26328l = 0.0d;

    /* JADX INFO: renamed from: m */
    private double f26329m = 0.0d;

    /* JADX INFO: renamed from: q */
    private boolean f26333q = false;

    /* JADX INFO: renamed from: r */
    private int f26334r = 0;

    /* JADX INFO: renamed from: u */
    private boolean f26337u = true;

    /* JADX INFO: renamed from: v */
    private boolean f26338v = false;

    /* JADX INFO: renamed from: x */
    String f26340x = "x";

    /* JADX INFO: renamed from: y */
    String f26341y = "y";

    /* JADX INFO: renamed from: z */
    String f26342z = C8209z.f35854vf;

    /* JADX INFO: renamed from: A */
    String f26300A = "0";

    /* JADX INFO: renamed from: B */
    String f26301B = "1";

    /* JADX INFO: renamed from: C */
    String f26302C = "2";

    /* JADX INFO: renamed from: D */
    private int f26303D = 350;

    /* JADX INFO: renamed from: E */
    private float f26304E = 60.0f;

    /* JADX INFO: renamed from: F */
    private float f26305F = 60.0f;

    /* JADX INFO: renamed from: G */
    private float f26306G = 30.0f;

    /* JADX INFO: renamed from: Q */
    private SensorEventListener f26316Q = new d();

    /* JADX INFO: renamed from: com.beizi.fusion.s7$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ double f26343a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ double f26344b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ double f26345c;

        public a(double d, double d2, double d3) {
            this.f26343a = d;
            this.f26344b = d2;
            this.f26345c = d3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C6569s7.this.f26335s = 0.0f;
                C6569s7.this.f26325i[0] = 0.0f;
                C6569s7.this.f26325i[1] = 0.0f;
                C6569s7.this.f26325i[2] = 0.0f;
                C6569s7.this.f26327k = this.f26343a;
                C6569s7.this.f26328l = this.f26344b;
                C6569s7.this.f26329m = this.f26345c;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.s7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f26347a;

        public b(ImageView imageView) {
            this.f26347a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                ImageView imageView = this.f26347a;
                if (imageView == null || bitmap == null) {
                    return;
                }
                imageView.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.s7$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                if (C6569s7.this.f26307H != null) {
                    C6569s7.this.f26307H.start();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.s7$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements SensorEventListener {
        public d() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            try {
                C6569s7.this.m24440a(sensorEvent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.s7$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo19100a();
    }

    public C6569s7(Context context, AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean, String str, String str2) {
        this.f26339w = null;
        this.f26308I = false;
        this.f26317a = context;
        this.f26318b = eulerAngleViewBean;
        this.f26339w = "beizi_cool_" + str;
        AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean orderDataEulerAngleViewBeanM24438a = m24438a(this.f26318b.getOrderData(), str2);
        if (orderDataEulerAngleViewBeanM24438a != null && orderDataEulerAngleViewBeanM24438a.getEulerAngleRule() != null) {
            this.f26319c = orderDataEulerAngleViewBeanM24438a.getEulerAngleRule();
        }
        AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean2 = this.f26318b;
        if (eulerAngleViewBean2 != null) {
            this.f26322f = eulerAngleViewBean2.getCoolRule();
        }
        AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean3 = this.f26319c;
        if (eulerAngleViewBean3 != null) {
            this.f26321e = eulerAngleViewBean3.getNomalRule();
            this.f26323g = this.f26319c.getRender();
        } else {
            AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleViewBean4 = this.f26318b;
            if (eulerAngleViewBean4 != null) {
                this.f26321e = eulerAngleViewBean4.getNomalRule();
                this.f26323g = this.f26318b.getRender();
            }
        }
        if (!m24450e()) {
            this.f26308I = false;
            return;
        }
        this.f26308I = true;
        m24449d();
        m24455m();
    }

    /* JADX INFO: renamed from: d */
    private void m24449d() {
        try {
            if (!m24454i() && !m24453h()) {
                this.f26333q = false;
            } else if (m24451f()) {
                this.f26333q = true;
            } else {
                this.f26333q = false;
            }
            if (this.f26333q) {
                this.f26320d = this.f26322f;
                m24447b();
            } else {
                this.f26320d = this.f26321e;
                m24447b();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m24450e() {
        List<AdSpacesBean.BuyerBean.EulerAngleRuleBean> rules;
        AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f26321e;
        if (eulerAngleViewRuleBean != null && (rules = eulerAngleViewRuleBean.getRules()) != null && rules.size() != 0) {
            for (AdSpacesBean.BuyerBean.EulerAngleRuleBean eulerAngleRuleBean : rules) {
                if (eulerAngleRuleBean != null) {
                    String axis = eulerAngleRuleBean.getAxis();
                    double angle = eulerAngleRuleBean.getAngle();
                    if (!TextUtils.isEmpty(axis) && angle > 0.0d) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private boolean m24451f() {
        try {
            AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f26322f;
            if (eulerAngleViewRuleBean != null && eulerAngleViewRuleBean.getRules() != null && this.f26322f.getRules().size() > 0) {
                if (this.f26322f.getStyle() != null) {
                    return true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private boolean m24452g() {
        try {
            if (this.f26327k > 0.0d) {
                if (this.f26302C.equals(this.f26330n)) {
                    if (this.f26325i[0] > 0.0f && Math.abs(r1) >= this.f26327k) {
                        return true;
                    }
                } else if (this.f26301B.equals(this.f26330n)) {
                    if (this.f26325i[0] < 0.0f && Math.abs(r1) >= this.f26327k) {
                        return true;
                    }
                } else if (this.f26300A.equals(this.f26330n)) {
                    if (Math.abs(this.f26325i[0]) >= this.f26327k) {
                        return true;
                    }
                } else if ("3".equals(this.f26330n) && Math.abs(this.f26310K) >= this.f26327k && Math.abs(this.f26313N) > this.f26327k) {
                    return true;
                }
            }
            if (this.f26328l > 0.0d) {
                if (this.f26302C.equals(this.f26331o)) {
                    if (this.f26325i[1] < 0.0f && Math.abs(r1) >= this.f26328l) {
                        return true;
                    }
                } else if (this.f26301B.equals(this.f26331o)) {
                    if (this.f26325i[1] > 0.0f && Math.abs(r1) >= this.f26328l) {
                        return true;
                    }
                } else if (this.f26300A.equals(this.f26331o)) {
                    if (Math.abs(this.f26325i[1]) >= this.f26328l) {
                        return true;
                    }
                } else if ("3".equals(this.f26331o) && Math.abs(this.f26311L) >= this.f26328l && Math.abs(this.f26314O) > this.f26328l) {
                    return true;
                }
            }
            if (this.f26329m > 0.0d) {
                if (this.f26302C.equals(this.f26332p)) {
                    if (this.f26325i[2] > 0.0f && Math.abs(r1) >= this.f26329m) {
                        return true;
                    }
                } else if (this.f26301B.equals(this.f26332p)) {
                    if (this.f26325i[2] < 0.0f && Math.abs(r1) >= this.f26329m) {
                        return true;
                    }
                } else if (this.f26300A.equals(this.f26332p)) {
                    if (Math.abs(this.f26325i[2]) >= this.f26329m) {
                        return true;
                    }
                } else if ("3".equals(this.f26332p) && Math.abs(this.f26312M) >= this.f26329m && Math.abs(this.f26315P) > this.f26329m) {
                    return true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private boolean m24453h() {
        try {
            AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f26322f;
            if (eulerAngleViewRuleBean == null) {
                return false;
            }
            long coolTime = eulerAngleViewRuleBean.getCoolTime();
            long jLongValue = ((Long) AbstractC6584sm.m24513b(this.f26317a, this.f26339w, 0L)).longValue();
            if (jLongValue != 0) {
                if (System.currentTimeMillis() - jLongValue < coolTime) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m24454i() {
        try {
            AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f26322f;
            if (eulerAngleViewRuleBean == null) {
                return false;
            }
            return System.currentTimeMillis() - AbstractC6743wo.m25554e(this.f26317a) < eulerAngleViewRuleBean.getUserProtectTime();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m24455m() {
        try {
            if (f26299S == null) {
                f26299S = (SensorManager) this.f26317a.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
            }
            if (this.f26326j == null) {
                this.f26326j = f26299S.getDefaultSensor(4);
            }
            f26299S.registerListener(this.f26316Q, this.f26326j, 1);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m24456n() {
        this.f26335s = 0.0f;
        float[] fArr = this.f26325i;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        this.f26310K = 0.0f;
        this.f26311L = 0.0f;
        this.f26312M = 0.0f;
        this.f26313N = 0.0f;
        this.f26314O = 0.0f;
        this.f26315P = 0.0f;
    }

    /* JADX INFO: renamed from: o */
    private void m24457o() {
        try {
            AbstractC6440nh.m23342a(f26298R, "enter unRegisterListener");
            SensorManager sensorManager = f26299S;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this.f26316Q);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m24463j() {
        try {
            m24457o();
            this.f26318b = null;
            this.f26319c = null;
            this.f26320d = null;
            this.f26321e = null;
            this.f26322f = null;
            this.f26323g = null;
            this.f26317a = null;
            this.f26336t = null;
            f26299S = null;
            this.f26326j = null;
            AnimatorSet animatorSet = this.f26307H;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            this.f26307H = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m24464k() {
        this.f26337u = false;
        m24456n();
        m24457o();
    }

    /* JADX INFO: renamed from: l */
    public void m24465l() {
        if (this.f26338v || !this.f26308I) {
            return;
        }
        this.f26337u = true;
        m24456n();
        m24449d();
        m24455m();
    }

    /* JADX INFO: renamed from: c */
    public String m24462c() {
        return this.f26309J;
    }

    /* JADX INFO: renamed from: b */
    private void m24447b() {
        List<AdSpacesBean.BuyerBean.EulerAngleRuleBean> rules;
        try {
            AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f26320d;
            if (eulerAngleViewRuleBean != null && (rules = eulerAngleViewRuleBean.getRules()) != null && rules.size() != 0) {
                int passivationTime = this.f26320d.getPassivationTime();
                double angle = 0.0d;
                double angle2 = 0.0d;
                double angle3 = 0.0d;
                for (AdSpacesBean.BuyerBean.EulerAngleRuleBean eulerAngleRuleBean : rules) {
                    if (eulerAngleRuleBean != null) {
                        if (this.f26340x.equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if (passivationTime > 0 && eulerAngleRuleBean.getPangle() > 0.0d) {
                                this.f26327k = eulerAngleRuleBean.getPangle();
                            } else {
                                this.f26327k = eulerAngleRuleBean.getAngle();
                            }
                            angle = eulerAngleRuleBean.getAngle();
                            this.f26330n = eulerAngleRuleBean.getDirection();
                        } else if (this.f26341y.equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if (passivationTime > 0 && eulerAngleRuleBean.getPangle() > 0.0d) {
                                this.f26328l = eulerAngleRuleBean.getPangle();
                            } else {
                                this.f26328l = eulerAngleRuleBean.getAngle();
                            }
                            angle2 = eulerAngleRuleBean.getAngle();
                            this.f26331o = eulerAngleRuleBean.getDirection();
                        } else if (this.f26342z.equalsIgnoreCase(eulerAngleRuleBean.getAxis())) {
                            if (passivationTime > 0 && eulerAngleRuleBean.getPangle() > 0.0d) {
                                this.f26329m = eulerAngleRuleBean.getPangle();
                            } else {
                                this.f26329m = eulerAngleRuleBean.getAngle();
                            }
                            angle3 = eulerAngleRuleBean.getAngle();
                            this.f26332p = eulerAngleRuleBean.getDirection();
                        }
                    }
                }
                if (passivationTime > 0) {
                    new Handler().postDelayed(new a(angle, angle2, angle3), m24458a(passivationTime));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean m24438a(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean orderDataEulerAngleViewBean = (AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean) it.next();
                List<String> orderList = orderDataEulerAngleViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataEulerAngleViewBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int m24458a(int i) {
        return (int) ((Math.random() * ((double) i)) + 1.0d);
    }

    /* JADX INFO: renamed from: a */
    public void m24460a(e eVar) {
        this.f26336t = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x016c A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:4:0x000e, B:7:0x0014, B:10:0x0034, B:16:0x003f, B:18:0x0045, B:21:0x004c, B:23:0x0067, B:24:0x006d, B:27:0x00ab, B:30:0x00b2, B:32:0x00b8, B:35:0x00bf, B:37:0x00c5, B:42:0x00e1, B:44:0x00e7, B:49:0x0103, B:51:0x010b, B:56:0x0127, B:58:0x012d, B:63:0x0149, B:65:0x016c, B:67:0x0171, B:68:0x0174, B:60:0x013e, B:62:0x0144, B:52:0x011b, B:54:0x0121, B:45:0x00f7, B:47:0x00fd, B:38:0x00d5, B:40:0x00db, B:70:0x01b8), top: B:74:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:4:0x000e, B:7:0x0014, B:10:0x0034, B:16:0x003f, B:18:0x0045, B:21:0x004c, B:23:0x0067, B:24:0x006d, B:27:0x00ab, B:30:0x00b2, B:32:0x00b8, B:35:0x00bf, B:37:0x00c5, B:42:0x00e1, B:44:0x00e7, B:49:0x0103, B:51:0x010b, B:56:0x0127, B:58:0x012d, B:63:0x0149, B:65:0x016c, B:67:0x0171, B:68:0x0174, B:60:0x013e, B:62:0x0144, B:52:0x011b, B:54:0x0121, B:45:0x00f7, B:47:0x00fd, B:38:0x00d5, B:40:0x00db, B:70:0x01b8), top: B:74:0x000e }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int[] m24444a(ViewGroup viewGroup) {
        int i;
        int i2;
        int i3;
        int i4;
        int iM21113a;
        int iM21113a2;
        int[] iArr = new int[4];
        if (viewGroup != null) {
            try {
                AdSpacesBean.BuyerBean.EulerAngleRenderBean eulerAngleRenderBean = this.f26323g;
                if (eulerAngleRenderBean != null) {
                    String centerX = eulerAngleRenderBean.getCenterX();
                    String centerY = this.f26323g.getCenterY();
                    String width = this.f26323g.getWidth();
                    String height = this.f26323g.getHeight();
                    if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
                        centerX = "10";
                    }
                    if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
                        centerY = "10";
                    }
                    viewGroup.measure(0, 0);
                    int iM21116b = AbstractC6181eq.m21116b(this.f26317a, viewGroup.getMeasuredWidth());
                    int iM21116b2 = AbstractC6181eq.m21116b(this.f26317a, viewGroup.getMeasuredHeight());
                    if (iM21116b <= 0) {
                        iM21116b = AbstractC6743wo.m25559j(this.f26317a);
                    }
                    String str = f26298R;
                    AbstractC6440nh.m23342a(str, "position containerWidth:" + iM21116b + ";containerHeight:" + iM21116b2 + ";" + viewGroup.getLayoutParams().width + ";" + viewGroup.getLayoutParams().height);
                    if (TextUtils.isEmpty(width) || "0".equals(width)) {
                        width = "20";
                    }
                    if (TextUtils.isEmpty(height) || "0".equals(height)) {
                        height = "20";
                    }
                    if (centerX.endsWith("%")) {
                        i = (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * iM21116b) / 100;
                    } else {
                        i = !TextUtils.isEmpty(centerX) ? Integer.parseInt(centerX) : 0;
                    }
                    if (centerY.endsWith("%")) {
                        i2 = (iM21116b2 * Integer.parseInt(centerY.substring(0, centerY.indexOf("%")))) / 100;
                    } else {
                        i2 = !TextUtils.isEmpty(centerY) ? Integer.parseInt(centerY) : 0;
                    }
                    int i5 = 20;
                    if (width.endsWith("%")) {
                        i3 = (iM21116b * Integer.parseInt(width.substring(0, width.indexOf("%")))) / 100;
                    } else {
                        i3 = !TextUtils.isEmpty(width) ? Integer.parseInt(width) : 20;
                    }
                    if (height.endsWith("%")) {
                        i4 = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i3) / 100;
                    } else {
                        if (!TextUtils.isEmpty(width)) {
                            i4 = Integer.parseInt(height);
                        }
                        int iM21113a3 = AbstractC6181eq.m21113a(this.f26317a, i3);
                        int iM21113a4 = AbstractC6181eq.m21113a(this.f26317a, i5);
                        iM21113a = AbstractC6181eq.m21113a(this.f26317a, i);
                        iM21113a2 = AbstractC6181eq.m21113a(this.f26317a, i2);
                        iArr[0] = iM21113a3;
                        iArr[1] = iM21113a4;
                        if (iM21113a > 0) {
                            iArr[2] = iM21113a;
                        }
                        if (iM21113a2 > 0) {
                            iArr[3] = iM21113a2;
                        }
                        AbstractC6440nh.m23342a(str, "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + centerY);
                        return iArr;
                    }
                    i5 = i4;
                    int iM21113a32 = AbstractC6181eq.m21113a(this.f26317a, i3);
                    int iM21113a42 = AbstractC6181eq.m21113a(this.f26317a, i5);
                    iM21113a = AbstractC6181eq.m21113a(this.f26317a, i);
                    iM21113a2 = AbstractC6181eq.m21113a(this.f26317a, i2);
                    iArr[0] = iM21113a32;
                    iArr[1] = iM21113a42;
                    if (iM21113a > 0) {
                    }
                    if (iM21113a2 > 0) {
                    }
                    AbstractC6440nh.m23342a(str, "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + centerY);
                    return iArr;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return iArr;
            }
        }
        int iM21113a5 = AbstractC6181eq.m21113a(this.f26317a, 20.0f);
        int iM21113a6 = AbstractC6181eq.m21113a(this.f26317a, 10.0f);
        iArr[0] = iM21113a5;
        iArr[1] = iM21113a5;
        iArr[2] = iM21113a6;
        iArr[3] = iM21113a6;
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public void m24461b(ViewGroup viewGroup) {
        AdSpacesBean.BuyerBean.EulerAngleStyleBean style;
        List<String> imgs;
        if (viewGroup != null) {
            try {
                if (this.f26317a != null && this.f26308I) {
                    ImageView imageView = new ImageView(this.f26317a);
                    imageView.setVisibility(0);
                    imageView.setImageResource(C5985R.mipmap.beizi_interaction_icon_euler_angle);
                    AdSpacesBean.BuyerBean.EulerAngleViewRuleBean eulerAngleViewRuleBean = this.f26320d;
                    if (eulerAngleViewRuleBean != null && (style = eulerAngleViewRuleBean.getStyle()) != null && (imgs = style.getImgs()) != null && imgs.size() > 0) {
                        this.f26309J = imgs.get(0);
                    }
                    if (!TextUtils.isEmpty(this.f26309J)) {
                        C6549rf.m24132a(this.f26317a).m24140b(this.f26309J, new b(imageView));
                    }
                    int[] iArrM24444a = m24444a(viewGroup);
                    if (viewGroup instanceof RelativeLayout) {
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                        int i = iArrM24444a[0];
                        if (i > 0) {
                            layoutParams.width = i;
                        }
                        int i2 = iArrM24444a[1];
                        if (i2 > 0) {
                            layoutParams.height = i2;
                        }
                        layoutParams.leftMargin = iArrM24444a[2];
                        layoutParams.topMargin = iArrM24444a[3];
                        layoutParams.addRule(17);
                        viewGroup.addView(imageView, layoutParams);
                    } else if (viewGroup instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 17);
                        int i3 = iArrM24444a[0];
                        if (i3 > 0) {
                            layoutParams2.width = i3;
                        }
                        int i4 = iArrM24444a[1];
                        if (i4 > 0) {
                            layoutParams2.height = i4;
                        }
                        layoutParams2.leftMargin = iArrM24444a[2];
                        layoutParams2.topMargin = iArrM24444a[3];
                        viewGroup.addView(imageView, layoutParams2);
                    } else if (viewGroup instanceof LinearLayout) {
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2, 17.0f);
                        int i5 = iArrM24444a[0];
                        if (i5 > 0) {
                            layoutParams3.width = i5;
                        }
                        int i6 = iArrM24444a[1];
                        if (i6 > 0) {
                            layoutParams3.height = i6;
                        }
                        layoutParams3.leftMargin = iArrM24444a[2];
                        layoutParams3.topMargin = iArrM24444a[3];
                        viewGroup.addView(imageView, layoutParams3);
                    } else {
                        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, -2);
                        int i7 = iArrM24444a[0];
                        if (i7 > 0) {
                            layoutParams4.width = i7;
                        }
                        int i8 = iArrM24444a[1];
                        if (i8 > 0) {
                            layoutParams4.height = i8;
                        }
                        viewGroup.addView(imageView, layoutParams4);
                    }
                    m24459a(imageView);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24459a(ImageView imageView) {
        try {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f26330n)) {
                if (this.f26302C.equals(this.f26330n)) {
                    m24441a(imageView, arrayList, "rotationX", 0.0f, -this.f26304E);
                    m24441a(imageView, arrayList, "rotationX", -this.f26304E, 0.0f);
                } else if (this.f26301B.equals(this.f26330n)) {
                    m24441a(imageView, arrayList, "rotationX", 0.0f, this.f26304E);
                    m24441a(imageView, arrayList, "rotationX", this.f26304E, 0.0f);
                } else {
                    m24441a(imageView, arrayList, "rotationX", 0.0f, this.f26304E);
                    m24441a(imageView, arrayList, "rotationX", this.f26304E, 0.0f);
                    m24441a(imageView, arrayList, "rotationX", 0.0f, -this.f26304E);
                    m24441a(imageView, arrayList, "rotationX", -this.f26304E, 0.0f);
                }
            }
            if (!TextUtils.isEmpty(this.f26331o)) {
                if (this.f26302C.equals(this.f26331o)) {
                    m24441a(imageView, arrayList, "rotationY", 0.0f, -this.f26305F);
                    m24441a(imageView, arrayList, "rotationY", -this.f26305F, 0.0f);
                } else if (this.f26301B.equals(this.f26331o)) {
                    m24441a(imageView, arrayList, "rotationY", 0.0f, this.f26305F);
                    m24441a(imageView, arrayList, "rotationY", this.f26305F, 0.0f);
                } else {
                    m24441a(imageView, arrayList, "rotationY", 0.0f, this.f26305F);
                    m24441a(imageView, arrayList, "rotationY", this.f26305F, 0.0f);
                    m24441a(imageView, arrayList, "rotationY", 0.0f, -this.f26305F);
                    m24441a(imageView, arrayList, "rotationY", -this.f26305F, 0.0f);
                }
            }
            if (!TextUtils.isEmpty(this.f26332p)) {
                if (this.f26302C.equals(this.f26332p)) {
                    m24441a(imageView, arrayList, Key.ROTATION, 0.0f, -this.f26306G);
                    m24441a(imageView, arrayList, Key.ROTATION, -this.f26306G, 0.0f);
                } else if (this.f26301B.equals(this.f26332p)) {
                    m24441a(imageView, arrayList, Key.ROTATION, 0.0f, this.f26306G);
                    m24441a(imageView, arrayList, Key.ROTATION, this.f26306G, 0.0f);
                } else {
                    m24441a(imageView, arrayList, Key.ROTATION, 0.0f, this.f26306G);
                    m24441a(imageView, arrayList, Key.ROTATION, this.f26306G, 0.0f);
                    m24441a(imageView, arrayList, Key.ROTATION, 0.0f, -this.f26306G);
                    m24441a(imageView, arrayList, Key.ROTATION, -this.f26306G, 0.0f);
                }
            }
            if (this.f26307H != null) {
                this.f26307H = null;
            }
            if (arrayList.size() > 0) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f26307H = animatorSet;
                animatorSet.addListener(new c());
                this.f26307H.playSequentially(arrayList);
                this.f26307H.start();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24441a(ImageView imageView, List list, String str, float f, float f2) {
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, str, f, f2);
            objectAnimatorOfFloat.setDuration(this.f26303D);
            list.add(objectAnimatorOfFloat);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24440a(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            try {
                if (this.f26337u) {
                    Sensor sensor = sensorEvent.sensor;
                    float[] fArr = sensorEvent.values;
                    int type = sensor.getType();
                    if (fArr != null && type == 4) {
                        float f = this.f26335s;
                        if (f != 0.0f) {
                            float f2 = fArr[0];
                            float f3 = fArr[1];
                            float f4 = fArr[2];
                            float f5 = (sensorEvent.timestamp - f) * this.f26324h;
                            float[] fArr2 = this.f26325i;
                            fArr2[0] = (float) (((double) fArr2[0]) + Math.toDegrees(f2 * f5));
                            float[] fArr3 = this.f26325i;
                            fArr3[1] = (float) (((double) fArr3[1]) + Math.toDegrees(f3 * f5));
                            float[] fArr4 = this.f26325i;
                            fArr4[2] = (float) (((double) fArr4[2]) + Math.toDegrees(f4 * f5));
                            float[] fArr5 = this.f26325i;
                            float f6 = fArr5[0];
                            if (f6 > 0.0f) {
                                if (f6 > this.f26313N) {
                                    this.f26313N = f6;
                                }
                            } else if (f6 < this.f26310K) {
                                this.f26310K = f6;
                            }
                            float f7 = fArr5[1];
                            if (f7 > 0.0f) {
                                if (f7 > this.f26314O) {
                                    this.f26314O = f7;
                                }
                            } else if (f7 < this.f26311L) {
                                this.f26311L = f7;
                            }
                            float f8 = fArr5[2];
                            if (f8 > 0.0f) {
                                if (f8 > this.f26315P) {
                                    this.f26315P = f8;
                                }
                            } else if (f8 < this.f26312M) {
                                this.f26312M = f8;
                            }
                            AbstractC6440nh.m23342a(f26298R, "rotate  x: " + String.format("%.4f", Float.valueOf(this.f26325i[0])) + ",y: " + String.format("%.4f", Float.valueOf(this.f26325i[1])) + ",z: " + String.format("%.4f", Float.valueOf(this.f26325i[2])) + ",x : " + this.f26327k + ",y : " + this.f26328l + ",z : " + this.f26329m);
                            if (m24452g()) {
                                m24439a();
                            }
                        }
                        this.f26335s = sensorEvent.timestamp;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24439a() {
        try {
            if (this.f26336t != null && this.f26337u) {
                AbstractC6440nh.m23342a(f26298R, "onEulerAngleHappened");
                m24464k();
                if (!this.f26333q) {
                    AbstractC6584sm.m24517d(this.f26317a, this.f26339w, Long.valueOf(System.currentTimeMillis()));
                }
                this.f26336t.mo19100a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
