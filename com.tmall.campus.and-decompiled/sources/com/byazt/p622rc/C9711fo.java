package com.byazt.p622rc;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p538nc.C9111g;
import com.byazt.p538nc.C9116mj;
import com.byazt.p551nt.C9228g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.rc.fo */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1050, 88})
public class C9711fo implements Comparable<C9711fo> {

    /* JADX INFO: renamed from: a */
    public String f43666a;

    /* JADX INFO: renamed from: c */
    public Map<String, String> f43667c;

    /* JADX INFO: renamed from: cp */
    public String f43668cp;

    /* JADX INFO: renamed from: cz */
    public int f43669cz;

    /* JADX INFO: renamed from: e */
    public C9111g f43671e;

    /* JADX INFO: renamed from: fo */
    public int f43672fo;

    /* JADX INFO: renamed from: g */
    public int f43673g;

    /* JADX INFO: renamed from: h */
    public int f43674h;

    /* JADX INFO: renamed from: jq */
    public int f43676jq;

    /* JADX INFO: renamed from: ju */
    public String f43677ju;

    /* JADX INFO: renamed from: l */
    public String f43678l;

    /* JADX INFO: renamed from: lg */
    public int f43679lg;

    /* JADX INFO: renamed from: mj */
    public int f43680mj;

    /* JADX INFO: renamed from: ot */
    public int f43681ot;

    /* JADX INFO: renamed from: p */
    public int f43682p;

    /* JADX INFO: renamed from: pw */
    public C9116mj f43683pw;

    /* JADX INFO: renamed from: qa */
    public int f43684qa;

    /* JADX INFO: renamed from: t */
    public String f43685t;

    /* JADX INFO: renamed from: tn */
    public C9718y f43686tn;

    /* JADX INFO: renamed from: vf */
    public String f43687vf;

    /* JADX INFO: renamed from: w */
    public String f43688w;

    /* JADX INFO: renamed from: ww */
    public int f43689ww;

    /* JADX INFO: renamed from: y */
    public int f43690y;

    /* JADX INFO: renamed from: z */
    public String f43691z;

    /* JADX INFO: renamed from: dt */
    public String f43670dt = "1";

    /* JADX INFO: renamed from: i */
    public String f43675i = "0";

    /* JADX INFO: renamed from: vf */
    public void m46723vf(int i) {
        this.f43689ww = i;
    }

    /* JADX INFO: renamed from: vf */
    public int m46721vf() {
        return this.f43689ww;
    }

    /* JADX INFO: renamed from: a */
    public C9116mj m46674a() {
        return this.f43683pw;
    }

    /* JADX INFO: renamed from: vf */
    public void m46725vf(C9116mj c9116mj) {
        this.f43683pw = c9116mj;
    }

    /* JADX INFO: renamed from: t */
    public C9111g m46716t() {
        return this.f43671e;
    }

    /* JADX INFO: renamed from: vf */
    public void m46724vf(C9111g c9111g) {
        this.f43671e = c9111g;
    }

    /* JADX INFO: renamed from: a */
    public void m46675a(int i) {
        this.f43682p = i;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m46683dt() {
        return this.f43682p == 1;
    }

    /* JADX INFO: renamed from: i */
    public C9711fo m46695i() {
        ConcurrentHashMap concurrentHashMap;
        List<String> listM43508a = C9228g.m43508a();
        C9711fo c9711fo = new C9711fo();
        c9711fo.f43687vf = this.f43687vf;
        C9228g.m43511vf(listM43508a, "mAdnetworkName");
        c9711fo.f43685t = this.f43685t;
        C9228g.m43511vf(listM43508a, "mAdnetwokrSlotId");
        c9711fo.f43670dt = this.f43670dt;
        C9228g.m43511vf(listM43508a, "mExchangeRate");
        c9711fo.f43675i = this.f43675i;
        C9228g.m43511vf(listM43508a, "mEcpm");
        c9711fo.f43688w = this.f43688w;
        C9228g.m43511vf(listM43508a, "mDiscount");
        c9711fo.f43680mj = this.f43680mj;
        C9228g.m43511vf(listM43508a, "mAdnetworkSlotType");
        c9711fo.f43690y = this.f43690y;
        C9228g.m43511vf(listM43508a, "mLoadSort");
        c9711fo.f43673g = this.f43673g;
        C9228g.m43511vf(listM43508a, "mShowSort");
        c9711fo.f43672fo = this.f43672fo;
        C9228g.m43511vf(listM43508a, "mRitType");
        c9711fo.f43684qa = this.f43684qa;
        C9228g.m43511vf(listM43508a, "originType");
        c9711fo.f43681ot = this.f43681ot;
        C9228g.m43511vf(listM43508a, "mSubAdType");
        c9711fo.f43691z = this.f43691z;
        C9228g.m43511vf(listM43508a, "mLoaderAdapterName");
        c9711fo.f43678l = this.f43678l;
        C9228g.m43511vf(listM43508a, "mWaterfallAbTestParam");
        c9711fo.f43677ju = this.f43677ju;
        C9228g.m43511vf(listM43508a, "mServerBiddingExtra");
        c9711fo.f43674h = this.f43674h;
        C9228g.m43511vf(listM43508a, "adExpiredTime");
        c9711fo.f43679lg = this.f43679lg;
        C9228g.m43511vf(listM43508a, "ifReuseAds");
        c9711fo.f43669cz = this.f43669cz;
        C9228g.m43511vf(listM43508a, "ifPreRequest");
        c9711fo.f43676jq = this.f43676jq;
        C9228g.m43511vf(listM43508a, "ifIsReady");
        c9711fo.f43689ww = this.f43689ww;
        C9228g.m43511vf(listM43508a, "isRefresh");
        c9711fo.f43666a = this.f43666a;
        C9228g.m43511vf(listM43508a, "mCustomAdnetworkName");
        Map<String, String> map = this.f43667c;
        if (map == null || map.size() <= 0) {
            concurrentHashMap = null;
        } else {
            concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.putAll(this.f43667c);
        }
        c9711fo.f43667c = concurrentHashMap;
        C9228g.m43511vf(listM43508a, "mMultilevelSlotCpm");
        c9711fo.f43668cp = this.f43668cp;
        C9228g.m43511vf(listM43508a, "mCustomAdapterJson");
        c9711fo.f43682p = this.f43682p;
        C9228g.m43511vf(listM43508a, "mAdnRitTimingMode");
        c9711fo.f43683pw = this.f43683pw;
        C9228g.m43511vf(listM43508a, "mIntervalFreqctlBean");
        c9711fo.f43671e = this.f43671e;
        C9228g.m43511vf(listM43508a, "mIntervalPacingBean");
        C9228g.m43509a(listM43508a, "WaterFallConfig");
        return c9711fo;
    }

    /* JADX INFO: renamed from: w */
    public int m46729w() {
        return this.f43681ot;
    }

    /* JADX INFO: renamed from: t */
    public void m46717t(int i) {
        this.f43681ot = i;
    }

    /* JADX INFO: renamed from: mj */
    public String m46704mj() {
        return this.f43691z;
    }

    /* JADX INFO: renamed from: vf */
    public void m46727vf(String str) {
        this.f43691z = str;
    }

    /* JADX INFO: renamed from: y */
    public int m46734y() {
        return this.f43674h;
    }

    /* JADX INFO: renamed from: dt */
    public void m46681dt(int i) {
        this.f43674h = i;
    }

    /* JADX INFO: renamed from: g */
    public int m46690g() {
        return this.f43679lg;
    }

    /* JADX INFO: renamed from: i */
    public void m46696i(int i) {
        this.f43679lg = i;
    }

    /* JADX INFO: renamed from: fo */
    public int m46687fo() {
        return this.f43684qa;
    }

    /* JADX INFO: renamed from: w */
    public void m46730w(int i) {
        this.f43684qa = i;
    }

    /* JADX INFO: renamed from: z */
    public int m46738z() {
        return this.f43669cz;
    }

    /* JADX INFO: renamed from: mj */
    public void m46705mj(int i) {
        this.f43669cz = i;
    }

    /* JADX INFO: renamed from: l */
    public int m46700l() {
        return this.f43676jq;
    }

    /* JADX INFO: renamed from: y */
    public void m46735y(int i) {
        this.f43676jq = i;
    }

    /* JADX INFO: renamed from: ju */
    public int m46699ju() {
        return this.f43672fo;
    }

    /* JADX INFO: renamed from: g */
    public void m46691g(int i) {
        this.f43672fo = i;
    }

    /* JADX INFO: renamed from: h */
    public String m46694h() {
        return this.f43670dt;
    }

    /* JADX INFO: renamed from: a */
    public void m46676a(String str) {
        this.f43670dt = str;
    }

    /* JADX INFO: renamed from: lg */
    public String m46702lg() {
        return this.f43687vf;
    }

    /* JADX INFO: renamed from: t */
    public void m46718t(String str) {
        this.f43687vf = str;
    }

    /* JADX INFO: renamed from: qa */
    public String m46713qa() {
        return this.f43666a;
    }

    /* JADX INFO: renamed from: dt */
    public void m46682dt(String str) {
        this.f43666a = str;
    }

    /* JADX INFO: renamed from: cz */
    public String m46680cz() {
        return TextUtils.isEmpty(this.f43687vf) ? this.f43666a : this.f43687vf;
    }

    /* JADX INFO: renamed from: jq */
    public String m46698jq() {
        return this.f43685t;
    }

    /* JADX INFO: renamed from: i */
    public void m46697i(String str) {
        this.f43685t = str;
    }

    /* JADX INFO: renamed from: tn */
    public int m46720tn() {
        return this.f43680mj;
    }

    /* JADX INFO: renamed from: fo */
    public void m46688fo(int i) {
        this.f43680mj = i;
    }

    /* JADX INFO: renamed from: c */
    public boolean m46678c() {
        int i = this.f43680mj;
        return i == 0 || i == 100;
    }

    /* JADX INFO: renamed from: ot */
    public double m46709ot() {
        C9718y c9718y = this.f43686tn;
        if (c9718y != null && !TextUtils.isEmpty(c9718y.m46798i())) {
            try {
                return Double.valueOf(this.f43686tn.m46798i()).doubleValue();
            } catch (Exception e) {
                C8651a.m40003dt("WaterFallConfig", "getServerBiddingShowEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: cp */
    public double m46679cp() {
        C9718y c9718y = this.f43686tn;
        if (c9718y != null && !TextUtils.isEmpty(c9718y.m46808w())) {
            try {
                return Double.valueOf(this.f43686tn.m46808w()).doubleValue();
            } catch (Exception e) {
                C8651a.m40003dt("WaterFallConfig", "getServerBiddingLoadEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: p */
    public String m46710p() {
        return this.f43688w;
    }

    /* JADX INFO: renamed from: w */
    public void m46731w(String str) {
        this.f43688w = str;
    }

    /* JADX INFO: renamed from: e */
    public double m46684e() {
        try {
            return Double.valueOf(this.f43675i).doubleValue() * Double.valueOf(this.f43670dt).doubleValue();
        } catch (Exception e) {
            C8651a.m40003dt("WaterFallConfig", "getEcpm error " + e.toString());
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: pw */
    public double m46712pw() {
        if (TextUtils.isEmpty(this.f43688w)) {
            return m46684e();
        }
        try {
            double d = Double.parseDouble(this.f43688w);
            if (d > 0.0d && d <= 100.0d) {
                return (m46684e() * d) / 100.0d;
            }
            return m46684e();
        } catch (Exception unused) {
            return m46684e();
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m46706mj(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        this.f43675i = str;
    }

    /* JADX INFO: renamed from: ww */
    public int m46732ww() {
        return this.f43690y;
    }

    /* JADX INFO: renamed from: z */
    public void m46739z(int i) {
        this.f43690y = i;
    }

    /* JADX INFO: renamed from: td */
    public int m46719td() {
        return this.f43673g;
    }

    /* JADX INFO: renamed from: l */
    public void m46701l(int i) {
        this.f43673g = i;
    }

    /* JADX INFO: renamed from: yz */
    public String m46737yz() {
        return this.f43678l;
    }

    /* JADX INFO: renamed from: y */
    public void m46736y(String str) {
        this.f43678l = str;
    }

    /* JADX INFO: renamed from: mg */
    public String m46703mg() {
        return this.f43677ju;
    }

    /* JADX INFO: renamed from: g */
    public void m46692g(String str) {
        this.f43677ju = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m46726vf(C9718y c9718y) {
        this.f43686tn = c9718y;
    }

    /* JADX INFO: renamed from: gn */
    public C9718y m46693gn() {
        return this.f43686tn;
    }

    /* JADX INFO: renamed from: n */
    public Map<String, String> m46708n() {
        return this.f43667c;
    }

    /* JADX INFO: renamed from: vf */
    public void m46728vf(Map<String, String> map) {
        this.f43667c = map;
    }

    public String toString() {
        return "WaterFallConfig{mAdnetworkName='" + this.f43687vf + DinamicTokenizer.TokenSQ + ", mCustomAdnetworkName='" + this.f43666a + DinamicTokenizer.TokenSQ + ", mAdnetwokrSlotId='" + this.f43685t + DinamicTokenizer.TokenSQ + ", mExchangeRate=" + this.f43670dt + ", mSlotEcpm=" + this.f43675i + ", mAdnetworkSlotType=" + this.f43680mj + ", mLoadSort=" + this.f43690y + ", mShowSort=" + this.f43673g + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: r */
    public boolean m46714r() {
        return this.f43680mj == 2;
    }

    /* JADX INFO: renamed from: s */
    public boolean m46715s() {
        return this.f43680mj == 1;
    }

    /* JADX INFO: renamed from: xj */
    public boolean m46733xj() {
        return this.f43680mj == 100;
    }

    /* JADX INFO: renamed from: fj */
    public boolean m46686fj() {
        return this.f43680mj == 3;
    }

    /* JADX INFO: renamed from: po */
    public boolean m46711po() {
        return m46714r() || m46715s() || m46686fj();
    }

    /* JADX INFO: renamed from: ab */
    public boolean m46677ab() {
        return this.f43680mj == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(C9711fo c9711fo) {
        if (c9711fo == null || this.f43690y > c9711fo.m46732ww()) {
            return 1;
        }
        if (this.f43690y < c9711fo.m46732ww()) {
            return -1;
        }
        if (this.f43673g > c9711fo.m46719td()) {
            return 1;
        }
        return this.f43673g < c9711fo.m46719td() ? -1 : 0;
    }

    /* JADX INFO: renamed from: fo */
    public void m46689fo(String str) {
        this.f43668cp = str;
    }

    /* JADX INFO: renamed from: mp */
    public String m46707mp() {
        return this.f43668cp;
    }

    /* JADX INFO: renamed from: f */
    public boolean m46685f() {
        return C8155a.m36855a().m41512t(this.f43687vf);
    }
}
