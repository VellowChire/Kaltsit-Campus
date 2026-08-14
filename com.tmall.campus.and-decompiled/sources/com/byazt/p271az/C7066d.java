package com.byazt.p271az;

import android.graphics.Color;
import android.text.TextUtils;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.d */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LLASH_FAST_OPEN})
public class C7066d {

    /* JADX INFO: renamed from: a */
    public String f28860a;

    /* JADX INFO: renamed from: dt */
    public int f28864dt;

    /* JADX INFO: renamed from: h */
    public vf f28868h;

    /* JADX INFO: renamed from: i */
    public int f28869i;

    /* JADX INFO: renamed from: ju */
    public int f28871ju;

    /* JADX INFO: renamed from: l */
    public a f28872l;

    /* JADX INFO: renamed from: lg */
    public int f28873lg;

    /* JADX INFO: renamed from: mj */
    public int f28874mj;

    /* JADX INFO: renamed from: vf */
    public int f28881vf;

    /* JADX INFO: renamed from: w */
    public int f28882w;

    /* JADX INFO: renamed from: y */
    public int f28883y;

    /* JADX INFO: renamed from: z */
    public a f28884z;

    /* JADX INFO: renamed from: t */
    public boolean f28879t = false;

    /* JADX INFO: renamed from: g */
    public String f28867g = "#008DEA";

    /* JADX INFO: renamed from: fo */
    public String f28866fo = "点击查看";

    /* JADX INFO: renamed from: qa */
    public float f28878qa = 0.0f;

    /* JADX INFO: renamed from: cz */
    public int f28863cz = 0;

    /* JADX INFO: renamed from: jq */
    public int f28870jq = 0;

    /* JADX INFO: renamed from: tn */
    public int f28880tn = 55;

    /* JADX INFO: renamed from: c */
    public int f28861c = 0;

    /* JADX INFO: renamed from: ot */
    public float f28875ot = 0.0f;

    /* JADX INFO: renamed from: cp */
    public int f28862cp = 100;

    /* JADX INFO: renamed from: p */
    public int f28876p = 0;

    /* JADX INFO: renamed from: e */
    public int f28865e = 0;

    /* JADX INFO: renamed from: pw */
    public int f28877pw = 0;

    /* JADX INFO: renamed from: vf */
    public int m27719vf() {
        return this.f28881vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m27721vf(int i) {
        this.f28881vf = i;
    }

    /* JADX INFO: renamed from: a */
    public String m27682a() {
        if (this.f28864dt == 4 && !C9420y.m44864qa().m44956vf(C9390c.getContext())) {
            this.f28860a = "点击跳转至详情页或第三方应用";
        } else if (this.f28864dt == 7 && !C9420y.m44864qa().m44873a(C9390c.getContext())) {
            this.f28860a = "点击跳转至详情页或第三方应用";
        }
        return this.f28860a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m27717t() {
        return this.f28879t;
    }

    /* JADX INFO: renamed from: vf */
    public void m27722vf(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f28879t = true;
            int i = this.f28864dt;
            if (i == 3) {
                this.f28860a = "跳转至详情页或第三方应用";
                return;
            }
            if (i == 4) {
                this.f28860a = "前往详情页或第三方应用";
                return;
            } else if (i == 5 || i == 7) {
                this.f28860a = "前往详情页或第三方应用";
                return;
            } else {
                this.f28860a = "点击跳转至详情页或第三方应用";
                return;
            }
        }
        this.f28860a = str;
    }

    /* JADX INFO: renamed from: dt */
    public int m27690dt() {
        return this.f28869i;
    }

    /* JADX INFO: renamed from: a */
    public void m27684a(int i) {
        this.f28869i = i;
    }

    /* JADX INFO: renamed from: i */
    public int m27699i() {
        return this.f28882w;
    }

    /* JADX INFO: renamed from: t */
    public void m27715t(int i) {
        this.f28882w = i;
    }

    /* JADX INFO: renamed from: w */
    public int m27725w() {
        return this.f28874mj;
    }

    /* JADX INFO: renamed from: dt */
    public void m27691dt(int i) {
        this.f28874mj = i;
    }

    /* JADX INFO: renamed from: mj */
    public int m27708mj() {
        return this.f28883y;
    }

    /* JADX INFO: renamed from: i */
    public void m27700i(int i) {
        this.f28883y = i;
    }

    /* JADX INFO: renamed from: w */
    public void m27726w(int i) {
        this.f28873lg = i;
    }

    /* JADX INFO: renamed from: y */
    public int m27727y() {
        return this.f28873lg;
    }

    /* JADX INFO: renamed from: g */
    public int m27695g() {
        if (this.f28864dt == 4 && !C9420y.m44864qa().m44956vf(C9390c.getContext())) {
            this.f28864dt = 0;
        } else if (this.f28864dt == 7 && !C9420y.m44864qa().m44873a(C9390c.getContext())) {
            this.f28864dt = 0;
        }
        return this.f28864dt;
    }

    /* JADX INFO: renamed from: mj */
    public void m27709mj(int i) {
        this.f28864dt = i;
    }

    /* JADX INFO: renamed from: fo */
    public String m27693fo() {
        return this.f28867g;
    }

    /* JADX INFO: renamed from: a */
    public void m27685a(String str) {
        try {
            Color.parseColor(str);
            this.f28867g = str;
        } catch (Throwable unused) {
            this.f28867g = "#008DEA";
        }
    }

    /* JADX INFO: renamed from: z */
    public String m27729z() {
        return this.f28866fo;
    }

    /* JADX INFO: renamed from: t */
    public void m27716t(String str) {
        if (TextUtils.isEmpty(str)) {
            int i = this.f28864dt;
            if (i == 7) {
                this.f28866fo = "扭动手机";
                return;
            } else if (i == 5) {
                this.f28866fo = "向上滑动";
                return;
            } else {
                if (i == 4) {
                    this.f28866fo = "摇一摇";
                    return;
                }
                return;
            }
        }
        this.f28866fo = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m27723vf(JSONObject jSONObject) {
        this.f28884z = new a(jSONObject, 14);
    }

    /* JADX INFO: renamed from: a */
    public void m27686a(JSONObject jSONObject) {
        this.f28872l = new a(jSONObject, 20);
    }

    /* JADX INFO: renamed from: l */
    public a m27704l() {
        return this.f28884z;
    }

    /* JADX INFO: renamed from: ju */
    public a m27702ju() {
        return this.f28872l;
    }

    /* JADX INFO: renamed from: vf */
    public void m27724vf(JSONObject jSONObject, int i) {
        this.f28868h = new vf(jSONObject, i);
    }

    /* JADX INFO: renamed from: h */
    public vf m27697h() {
        return this.f28868h;
    }

    /* JADX INFO: renamed from: com.byazt.az.d$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 1494})
    public class vf {

        /* JADX INFO: renamed from: a */
        public int f28887a;

        /* JADX INFO: renamed from: dt */
        public int f28888dt;

        /* JADX INFO: renamed from: t */
        public int f28890t;

        /* JADX INFO: renamed from: vf */
        public int f28891vf;

        /* JADX INFO: renamed from: vf */
        public int m27737vf() {
            return this.f28891vf;
        }

        /* JADX INFO: renamed from: a */
        public int m27733a() {
            return this.f28887a;
        }

        /* JADX INFO: renamed from: t */
        public int m27736t() {
            return this.f28890t;
        }

        /* JADX INFO: renamed from: dt */
        public int m27734dt() {
            return this.f28888dt;
        }

        /* JADX INFO: renamed from: i */
        public JSONObject m27735i() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("left_margin", 30);
                jSONObject.put("right_margin", 30);
                jSONObject.put("top_margin", 150);
                jSONObject.put("bottom_margin", 40);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public vf(JSONObject jSONObject, int i) {
            this.f28891vf = 30;
            this.f28887a = 30;
            this.f28890t = 150;
            this.f28888dt = 40;
            if (jSONObject == null) {
                if (i == 2) {
                    this.f28890t = 40;
                    this.f28888dt = 20;
                    return;
                }
                return;
            }
            int iOptInt = jSONObject.optInt("left_margin", 30);
            this.f28891vf = iOptInt;
            if (iOptInt < 0 || iOptInt > C7066d.this.m27679td()) {
                this.f28891vf = 30;
            }
            int iOptInt2 = jSONObject.optInt("right_margin", 30);
            this.f28887a = iOptInt2;
            if (iOptInt2 < 0 || iOptInt2 > C7066d.this.m27679td()) {
                this.f28887a = 30;
            }
            if (i == 2) {
                int iOptInt3 = jSONObject.optInt("top_margin", 40);
                this.f28890t = iOptInt3;
                if (iOptInt3 < 0 || iOptInt3 > C7066d.this.m27681ww()) {
                    this.f28890t = 40;
                }
                int iOptInt4 = jSONObject.optInt("bottom_margin", 20);
                this.f28888dt = iOptInt4;
                if (iOptInt4 < 0 || iOptInt4 > C7066d.this.m27681ww()) {
                    this.f28888dt = 20;
                    return;
                }
                return;
            }
            int iOptInt5 = jSONObject.optInt("top_margin", 150);
            this.f28890t = iOptInt5;
            if (iOptInt5 < 0 || iOptInt5 > C7066d.this.m27681ww()) {
                this.f28890t = 150;
            }
            int iOptInt6 = jSONObject.optInt("bottom_margin", 40);
            this.f28888dt = iOptInt6;
            if (iOptInt6 < 0 || iOptInt6 > C7066d.this.m27681ww()) {
                this.f28888dt = 40;
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.az.d$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 316})
    public class a {

        /* JADX INFO: renamed from: vf */
        public int f28886vf;

        /* JADX INFO: renamed from: vf */
        public JSONObject m27732vf() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("font_size", this.f28886vf);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public a(JSONObject jSONObject, int i) {
            this.f28886vf = 14;
            if (jSONObject == null) {
                return;
            }
            this.f28886vf = jSONObject.optInt("font_size", i);
        }

        /* JADX INFO: renamed from: a */
        public int m27731a() {
            return this.f28886vf;
        }
    }

    /* JADX INFO: renamed from: lg */
    public int m27706lg() {
        return this.f28871ju;
    }

    /* JADX INFO: renamed from: y */
    public void m27728y(int i) {
        if (i <= 0 || i >= m27681ww()) {
            this.f28871ju = 5;
        } else {
            this.f28871ju = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ww */
    public int m27681ww() {
        return C11112ab.m54235dt(C9390c.getContext(), C11112ab.m54244i(C9390c.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: td */
    public int m27679td() {
        return C11112ab.m54235dt(C9390c.getContext(), C11112ab.m54234dt(C9390c.getContext()));
    }

    /* JADX INFO: renamed from: vf */
    public void m27720vf(float f) {
        this.f28878qa = f;
    }

    /* JADX INFO: renamed from: qa */
    public float m27713qa() {
        return this.f28878qa;
    }

    /* JADX INFO: renamed from: g */
    public void m27696g(int i) {
        this.f28863cz = i;
    }

    /* JADX INFO: renamed from: cz */
    public int m27689cz() {
        return this.f28863cz;
    }

    /* JADX INFO: renamed from: fo */
    public void m27694fo(int i) {
        this.f28870jq = i;
    }

    /* JADX INFO: renamed from: jq */
    public int m27701jq() {
        return this.f28870jq;
    }

    /* JADX INFO: renamed from: z */
    public void m27730z(int i) {
        this.f28880tn = i;
    }

    /* JADX INFO: renamed from: tn */
    public int m27718tn() {
        return this.f28880tn;
    }

    /* JADX INFO: renamed from: l */
    public void m27705l(int i) {
        this.f28861c = i;
    }

    /* JADX INFO: renamed from: c */
    public int m27687c() {
        return this.f28861c;
    }

    /* JADX INFO: renamed from: ju */
    public void m27703ju(int i) {
        this.f28862cp = i;
    }

    /* JADX INFO: renamed from: ot */
    public int m27710ot() {
        return this.f28862cp;
    }

    /* JADX INFO: renamed from: h */
    public void m27698h(int i) {
        this.f28876p = i;
    }

    /* JADX INFO: renamed from: cp */
    public int m27688cp() {
        return this.f28876p;
    }

    /* JADX INFO: renamed from: lg */
    public void m27707lg(int i) {
        this.f28865e = i;
    }

    /* JADX INFO: renamed from: p */
    public int m27711p() {
        return this.f28865e;
    }

    /* JADX INFO: renamed from: qa */
    public void m27714qa(int i) {
        this.f28877pw = i;
    }

    /* JADX INFO: renamed from: e */
    public int m27692e() {
        return this.f28877pw;
    }

    /* JADX INFO: renamed from: a */
    public void m27683a(float f) {
        this.f28875ot = f;
    }

    /* JADX INFO: renamed from: pw */
    public float m27712pw() {
        return this.f28875ot;
    }
}
