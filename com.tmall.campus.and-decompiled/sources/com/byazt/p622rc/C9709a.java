package com.byazt.p622rc;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p420hs.C8155a;
import com.byazt.p457je.C8509dt;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p538nc.C9111g;
import com.byazt.p538nc.C9116mj;
import com.byazt.p551nt.C9228g;
import com.byazt.p576oz.C9424dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11182dt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rc.a */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1050, 63})
public class C9709a {

    /* JADX INFO: renamed from: a */
    public int f43606a;

    /* JADX INFO: renamed from: ab */
    public C9111g f43607ab;

    /* JADX INFO: renamed from: c */
    public String f43611c;

    /* JADX INFO: renamed from: cp */
    public int f43612cp;

    /* JADX INFO: renamed from: cz */
    public long f43613cz;

    /* JADX INFO: renamed from: dt */
    public long f43615dt;

    /* JADX INFO: renamed from: e */
    public String f43616e;

    /* JADX INFO: renamed from: em */
    public int f43617em;

    /* JADX INFO: renamed from: f */
    public int f43618f;

    /* JADX INFO: renamed from: fj */
    public int f43619fj;

    /* JADX INFO: renamed from: gn */
    public double f43622gn;

    /* JADX INFO: renamed from: i */
    public long f43624i;

    /* JADX INFO: renamed from: jq */
    public int f43626jq;

    /* JADX INFO: renamed from: k */
    public int f43629k;

    /* JADX INFO: renamed from: lg */
    public int f43631lg;

    /* JADX INFO: renamed from: m */
    public JSONObject f43632m;

    /* JADX INFO: renamed from: mg */
    public int f43633mg;

    /* JADX INFO: renamed from: mj */
    public long f43634mj;

    /* JADX INFO: renamed from: mp */
    public C9116mj f43635mp;

    /* JADX INFO: renamed from: n */
    public int f43636n;

    /* JADX INFO: renamed from: oi */
    public double f43638oi;

    /* JADX INFO: renamed from: ot */
    public int f43639ot;

    /* JADX INFO: renamed from: p */
    public int f43640p;

    /* JADX INFO: renamed from: po */
    public int f43641po;

    /* JADX INFO: renamed from: pw */
    public int f43642pw;

    /* JADX INFO: renamed from: qa */
    public int f43643qa;

    /* JADX INFO: renamed from: r */
    public int f43644r;

    /* JADX INFO: renamed from: s */
    public int f43645s;

    /* JADX INFO: renamed from: sh */
    public double f43646sh;

    /* JADX INFO: renamed from: t */
    public int f43647t;

    /* JADX INFO: renamed from: td */
    public boolean f43648td;

    /* JADX INFO: renamed from: tn */
    public String f43649tn;

    /* JADX INFO: renamed from: vf */
    public String f43651vf;

    /* JADX INFO: renamed from: w */
    public long f43652w;

    /* JADX INFO: renamed from: ww */
    public long f43653ww;

    /* JADX INFO: renamed from: xj */
    public int f43654xj;

    /* JADX INFO: renamed from: y */
    public String f43655y;

    /* JADX INFO: renamed from: yq */
    public long f43656yq;

    /* JADX INFO: renamed from: yz */
    public boolean f43657yz;

    /* JADX INFO: renamed from: g */
    public List<C9711fo> f43621g = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: fo */
    public Map<Integer, List<C9711fo>> f43620fo = new HashMap();

    /* JADX INFO: renamed from: z */
    public Map<Integer, List<C9711fo>> f43658z = new HashMap();

    /* JADX INFO: renamed from: l */
    public List<Integer> f43630l = new ArrayList();

    /* JADX INFO: renamed from: ju */
    public double f43628ju = -1.0d;

    /* JADX INFO: renamed from: h */
    public double f43623h = -1.0d;

    /* JADX INFO: renamed from: bp */
    public int f43610bp = 1000;

    /* JADX INFO: renamed from: if */
    public int f43625if = 0;

    /* JADX INFO: renamed from: jr */
    public int f43627jr = 2;

    /* JADX INFO: renamed from: b */
    public int f43609b = 0;

    /* JADX INFO: renamed from: o */
    public int f43637o = 0;

    /* JADX INFO: renamed from: u */
    public long f43650u = 0;

    /* JADX INFO: renamed from: au */
    public int f43608au = 0;

    /* JADX INFO: renamed from: dd */
    public Map<String, Object> f43614dd = new HashMap();

    /* JADX INFO: renamed from: vf */
    public int m46644vf() {
        return this.f43608au;
    }

    /* JADX INFO: renamed from: vf */
    public void m46646vf(int i) {
        this.f43608au = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m46647vf(long j) {
        this.f43650u = j;
    }

    /* JADX INFO: renamed from: a */
    public long m46570a() {
        return this.f43650u;
    }

    /* JADX INFO: renamed from: a */
    public void m46572a(int i) {
        this.f43637o = i;
    }

    /* JADX INFO: renamed from: t */
    public int m46636t() {
        return this.f43637o;
    }

    /* JADX INFO: renamed from: dt */
    public int m46586dt() {
        return this.f43617em;
    }

    /* JADX INFO: renamed from: t */
    public void m46638t(int i) {
        this.f43617em = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m46645vf(double d) {
        if (d < 0.1d || d > 1.0d) {
            d = 0.1d;
        }
        this.f43646sh = d;
    }

    /* JADX INFO: renamed from: i */
    public double m46602i() {
        return this.f43646sh;
    }

    /* JADX INFO: renamed from: a */
    public void m46571a(double d) {
        if (d < 0.01d || d > 1.0d) {
            d = 0.01d;
        }
        this.f43638oi = d;
    }

    /* JADX INFO: renamed from: w */
    public double m46654w() {
        return this.f43638oi;
    }

    /* JADX INFO: renamed from: a */
    public void m46573a(long j) {
        if (j < 1000) {
            j = 1000;
        }
        this.f43656yq = j;
    }

    /* JADX INFO: renamed from: mj */
    public long m46620mj() {
        return this.f43656yq;
    }

    /* JADX INFO: renamed from: y */
    public Map<String, Object> m46660y() {
        return this.f43614dd;
    }

    /* JADX INFO: renamed from: g */
    public int m46597g() {
        return this.f43629k;
    }

    /* JADX INFO: renamed from: dt */
    public void m46588dt(int i) {
        this.f43629k = i;
    }

    /* JADX INFO: renamed from: fo */
    public int m46595fo() {
        int iMin = Math.min(this.f43610bp, 1000);
        if (iMin <= 0) {
            return 1000;
        }
        return iMin;
    }

    /* JADX INFO: renamed from: i */
    public void m46604i(int i) {
        this.f43610bp = i;
    }

    /* JADX INFO: renamed from: w */
    public void m46656w(int i) {
        this.f43618f = i;
    }

    /* JADX INFO: renamed from: z */
    public C9116mj m46666z() {
        return this.f43635mp;
    }

    /* JADX INFO: renamed from: vf */
    public void m46649vf(C9116mj c9116mj) {
        this.f43635mp = c9116mj;
    }

    /* JADX INFO: renamed from: l */
    public C9111g m46614l() {
        return this.f43607ab;
    }

    /* JADX INFO: renamed from: vf */
    public void m46648vf(C9111g c9111g) {
        this.f43607ab = c9111g;
    }

    /* JADX INFO: renamed from: mj */
    public void m46621mj(int i) {
        this.f43641po = i;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m46612ju() {
        return this.f43641po == 1;
    }

    /* JADX INFO: renamed from: h */
    public boolean m46601h() {
        return this.f43645s == 3;
    }

    /* JADX INFO: renamed from: lg */
    public boolean m46617lg() {
        return this.f43618f == 1;
    }

    /* JADX INFO: renamed from: y */
    public void m46661y(int i) {
        this.f43625if = i;
    }

    /* JADX INFO: renamed from: qa */
    public int m46631qa() {
        return this.f43625if;
    }

    /* JADX INFO: renamed from: g */
    public void m46598g(int i) {
        this.f43627jr = i;
    }

    /* JADX INFO: renamed from: cz */
    public int m46584cz() {
        int i = this.f43627jr;
        if (i < 2) {
            return 2;
        }
        return i;
    }

    /* JADX INFO: renamed from: jq */
    public C9709a m46608jq() {
        List<String> listM43510vf = C9228g.m43510vf();
        C9709a c9709a = new C9709a();
        c9709a.f43651vf = this.f43651vf;
        C9228g.m43511vf(listM43510vf, "mRitId");
        c9709a.f43606a = this.f43606a;
        C9228g.m43511vf(listM43510vf, "mRitType");
        c9709a.f43647t = this.f43647t;
        C9228g.m43511vf(listM43510vf, "mLookType");
        c9709a.f43615dt = this.f43615dt;
        C9228g.m43511vf(listM43510vf, "mMinWaitTime");
        c9709a.f43624i = this.f43624i;
        C9228g.m43511vf(listM43510vf, "mLayerTimeOut");
        c9709a.f43652w = this.f43652w;
        C9228g.m43511vf(listM43510vf, "mTotalTimeOut");
        c9709a.f43634mj = this.f43634mj;
        C9228g.m43511vf(listM43510vf, "mCacheTimeOut");
        c9709a.f43655y = this.f43655y;
        C9228g.m43511vf(listM43510vf, "mVersion");
        c9709a.f43613cz = this.f43613cz;
        C9228g.m43511vf(listM43510vf, "mWaterFallId");
        c9709a.f43640p = this.f43640p;
        C9228g.m43511vf(listM43510vf, "reqType");
        c9709a.f43611c = this.f43611c;
        C9228g.m43511vf(listM43510vf, "mWaterfallAbTestParam");
        c9709a.f43626jq = this.f43626jq;
        C9228g.m43511vf(listM43510vf, "segmentId");
        c9709a.f43649tn = this.f43649tn;
        C9228g.m43511vf(listM43510vf, "segmentVersion");
        c9709a.f43639ot = this.f43639ot;
        C9228g.m43511vf(listM43510vf, "preLoadSortControl");
        c9709a.f43612cp = this.f43612cp;
        C9228g.m43511vf(listM43510vf, "preShowSortControl");
        c9709a.f43616e = this.f43616e;
        C9228g.m43511vf(listM43510vf, "waterfallExtra");
        c9709a.f43642pw = this.f43642pw;
        C9228g.m43511vf(listM43510vf, "mMultilevelAfterP");
        c9709a.f43653ww = this.f43653ww;
        C9228g.m43511vf(listM43510vf, "mMultilevelTimeOut");
        c9709a.f43633mg = this.f43633mg;
        C9228g.m43511vf(listM43510vf, "mRefreshTime");
        c9709a.f43622gn = this.f43622gn;
        C9228g.m43511vf(listM43510vf, "mBidFloor");
        c9709a.f43645s = this.f43645s;
        C9228g.m43511vf(listM43510vf, "mParallelType");
        c9709a.f43654xj = this.f43654xj;
        C9228g.m43511vf(listM43510vf, "mReqParallelNum");
        c9709a.f43619fj = this.f43619fj;
        C9228g.m43511vf(listM43510vf, "mAdCount");
        c9709a.f43636n = this.f43636n;
        C9228g.m43511vf(listM43510vf, "serverSideVerifyPreRequestTime");
        c9709a.f43644r = this.f43644r;
        C9228g.m43511vf(listM43510vf, "serverSideRewardType");
        c9709a.f43618f = this.f43618f;
        C9228g.m43511vf(listM43510vf, "mAdPrime");
        c9709a.f43627jr = this.f43627jr;
        C9228g.m43511vf(listM43510vf, "mRefreshNum");
        c9709a.f43625if = this.f43625if;
        C9228g.m43511vf(listM43510vf, "mIsRefresh");
        c9709a.f43635mp = this.f43635mp;
        C9228g.m43511vf(listM43510vf, "mIntervalFreqctlBean");
        c9709a.f43607ab = this.f43607ab;
        C9228g.m43511vf(listM43510vf, "mIntervalPacingBean");
        c9709a.f43641po = this.f43641po;
        C9228g.m43511vf(listM43510vf, "mWaterFallTimingMode");
        c9709a.f43656yq = this.f43656yq;
        C9228g.m43511vf(listM43510vf, "mReqInterval");
        c9709a.f43638oi = this.f43638oi;
        C9228g.m43511vf(listM43510vf, "mTotalTimeoutRate");
        c9709a.f43646sh = this.f43646sh;
        C9228g.m43511vf(listM43510vf, "mLayerTimeoutRate");
        c9709a.f43614dd = new HashMap(this.f43614dd);
        c9709a.f43629k = this.f43629k;
        c9709a.f43610bp = this.f43610bp;
        c9709a.f43623h = this.f43623h;
        c9709a.f43658z = new HashMap(this.f43658z);
        C9228g.m43509a(listM43510vf, "AdsenseRitConfig");
        c9709a.f43609b = this.f43609b;
        C9228g.m43511vf(listM43510vf, "mBehaviorTTL");
        c9709a.f43637o = this.f43637o;
        C9228g.m43511vf(listM43510vf, "mIsSamste");
        c9709a.f43608au = this.f43608au;
        C9228g.m43511vf(listM43510vf, "fillStrategy");
        return c9709a;
    }

    /* JADX INFO: renamed from: tn, reason: merged with bridge method [inline-methods] */
    public C9709a clone() {
        C9709a c9709a = new C9709a();
        c9709a.f43651vf = this.f43651vf;
        c9709a.f43606a = this.f43606a;
        c9709a.f43647t = this.f43647t;
        c9709a.f43615dt = this.f43615dt;
        c9709a.f43624i = this.f43624i;
        c9709a.f43652w = this.f43652w;
        c9709a.f43634mj = this.f43634mj;
        c9709a.f43655y = this.f43655y;
        c9709a.f43613cz = this.f43613cz;
        c9709a.f43640p = this.f43640p;
        c9709a.f43611c = this.f43611c;
        c9709a.f43626jq = this.f43626jq;
        c9709a.f43649tn = this.f43649tn;
        c9709a.f43639ot = this.f43639ot;
        c9709a.f43612cp = this.f43612cp;
        c9709a.f43616e = this.f43616e;
        c9709a.f43642pw = this.f43642pw;
        c9709a.f43653ww = this.f43653ww;
        c9709a.f43633mg = this.f43633mg;
        c9709a.f43622gn = this.f43622gn;
        c9709a.f43645s = this.f43645s;
        c9709a.f43654xj = this.f43654xj;
        c9709a.f43619fj = this.f43619fj;
        c9709a.f43636n = this.f43636n;
        c9709a.f43644r = this.f43644r;
        c9709a.f43618f = this.f43618f;
        c9709a.f43635mp = this.f43635mp;
        c9709a.f43607ab = this.f43607ab;
        c9709a.f43641po = this.f43641po;
        c9709a.f43648td = this.f43648td;
        c9709a.f43657yz = this.f43657yz;
        c9709a.f43632m = this.f43632m;
        c9709a.f43628ju = this.f43628ju;
        c9709a.f43643qa = this.f43643qa;
        c9709a.f43621g = new CopyOnWriteArrayList(this.f43621g);
        c9709a.f43620fo = new HashMap(this.f43620fo);
        c9709a.f43631lg = this.f43631lg;
        c9709a.f43630l = new ArrayList(this.f43630l);
        c9709a.f43614dd = new HashMap(this.f43614dd);
        c9709a.f43658z = new HashMap(this.f43658z);
        c9709a.f43629k = this.f43629k;
        c9709a.f43610bp = this.f43610bp;
        c9709a.f43623h = this.f43623h;
        c9709a.f43656yq = this.f43656yq;
        c9709a.f43638oi = this.f43638oi;
        c9709a.f43646sh = this.f43646sh;
        c9709a.f43625if = this.f43625if;
        c9709a.f43627jr = this.f43627jr;
        c9709a.f43609b = this.f43609b;
        c9709a.f43637o = this.f43637o;
        c9709a.f43608au = this.f43608au;
        c9709a.f43650u = this.f43650u;
        return c9709a;
    }

    /* JADX INFO: renamed from: c */
    public int m46580c() {
        return this.f43619fj;
    }

    /* JADX INFO: renamed from: fo */
    public void m46596fo(int i) {
        this.f43619fj = i;
    }

    /* JADX INFO: renamed from: ot */
    public double m46626ot() {
        return this.f43622gn;
    }

    /* JADX INFO: renamed from: t */
    public void m46637t(double d) {
        this.f43622gn = d;
    }

    /* JADX INFO: renamed from: z */
    public int m46665z(int i) {
        if (m46597g() == 2) {
            int iM44992vf = C9424dt.m44992vf(this.f43651vf, i, m46660y());
            if (this.f43633mg != 0 && iM44992vf != 0) {
                return iM44992vf;
            }
        }
        return this.f43633mg;
    }

    /* JADX INFO: renamed from: l */
    public void m46615l(int i) {
        this.f43633mg = i;
    }

    /* JADX INFO: renamed from: cp */
    public String m46582cp() {
        return this.f43616e;
    }

    /* JADX INFO: renamed from: vf */
    public void m46650vf(String str) {
        this.f43616e = str;
    }

    /* JADX INFO: renamed from: ju */
    public void m46611ju(int i) {
        this.f43642pw = i;
    }

    /* JADX INFO: renamed from: p */
    public long m46628p() {
        return this.f43653ww;
    }

    /* JADX INFO: renamed from: t */
    public void m46639t(long j) {
        this.f43653ww = j;
    }

    /* JADX INFO: renamed from: e */
    public int m46591e() {
        return this.f43640p;
    }

    /* JADX INFO: renamed from: h */
    public void m46600h(int i) {
        this.f43640p = i;
    }

    /* JADX INFO: renamed from: pw */
    public int m46630pw() {
        return this.f43643qa;
    }

    /* JADX INFO: renamed from: ww */
    public double m46658ww() {
        return this.f43628ju;
    }

    /* JADX INFO: renamed from: dt */
    public void m46587dt(double d) {
        this.f43628ju = d;
    }

    /* JADX INFO: renamed from: td */
    public double m46641td() {
        return this.f43623h;
    }

    /* JADX INFO: renamed from: i */
    public void m46603i(double d) {
        this.f43623h = d;
    }

    /* JADX INFO: renamed from: yz */
    public Map<Integer, List<C9711fo>> m46664yz() {
        HashMap map = new HashMap();
        Map<Integer, List<C9711fo>> map2 = this.f43620fo;
        if (map2 != null) {
            for (Map.Entry<Integer, List<C9711fo>> entry : map2.entrySet()) {
                List<C9711fo> value = entry.getValue();
                Integer key = entry.getKey();
                key.intValue();
                map.put(key, new ArrayList(value));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: mg */
    public long m46619mg() {
        return this.f43613cz;
    }

    /* JADX INFO: renamed from: dt */
    public void m46589dt(long j) {
        this.f43613cz = j;
    }

    /* JADX INFO: renamed from: lg */
    public void m46616lg(int i) {
        this.f43626jq = i;
    }

    /* JADX INFO: renamed from: gn */
    public int m46599gn() {
        return this.f43626jq;
    }

    /* JADX INFO: renamed from: a */
    public void m46574a(String str) {
        this.f43649tn = str;
    }

    /* JADX INFO: renamed from: n */
    public String m46624n() {
        return this.f43649tn;
    }

    /* JADX INFO: renamed from: r */
    public boolean m46633r() {
        return this.f43648td;
    }

    /* JADX INFO: renamed from: vf */
    public void m46653vf(boolean z) {
        this.f43648td = z;
    }

    /* JADX INFO: renamed from: s */
    public boolean m46634s() {
        return this.f43657yz;
    }

    /* JADX INFO: renamed from: a */
    public void m46576a(boolean z) {
        this.f43657yz = z;
    }

    /* JADX INFO: renamed from: xj */
    public String m46659xj() {
        return this.f43655y;
    }

    /* JADX INFO: renamed from: t */
    public void m46640t(String str) {
        this.f43655y = str;
    }

    /* JADX INFO: renamed from: fj */
    public List<Integer> m46594fj() {
        return this.f43630l;
    }

    /* JADX INFO: renamed from: po */
    public String m46629po() {
        return this.f43651vf;
    }

    /* JADX INFO: renamed from: dt */
    public void m46590dt(String str) {
        this.f43651vf = str;
    }

    /* JADX INFO: renamed from: ab */
    public int m46577ab() {
        return this.f43606a;
    }

    /* JADX INFO: renamed from: qa */
    public void m46632qa(int i) {
        this.f43606a = i;
    }

    /* JADX INFO: renamed from: cz */
    public void m46585cz(int i) {
        this.f43647t = i;
    }

    /* JADX INFO: renamed from: mp */
    public long m46623mp() {
        return this.f43615dt;
    }

    /* JADX INFO: renamed from: i */
    public void m46605i(long j) {
        this.f43615dt = j;
    }

    /* JADX INFO: renamed from: f */
    public long m46593f() {
        return this.f43624i;
    }

    /* JADX INFO: renamed from: w */
    public void m46657w(long j) {
        this.f43624i = j;
    }

    /* JADX INFO: renamed from: m */
    public long m46618m() {
        return this.f43652w;
    }

    /* JADX INFO: renamed from: mj */
    public void m46622mj(long j) {
        this.f43652w = j;
    }

    /* JADX INFO: renamed from: k */
    public long m46613k() {
        return this.f43634mj;
    }

    /* JADX INFO: renamed from: y */
    public void m46662y(long j) {
        this.f43634mj = j;
    }

    /* JADX INFO: renamed from: jq */
    public void m46609jq(int i) {
        this.f43636n = i;
    }

    /* JADX INFO: renamed from: bp */
    public int m46579bp() {
        return this.f43636n;
    }

    /* JADX INFO: renamed from: tn */
    public void m46643tn(int i) {
        this.f43644r = i;
    }

    /* JADX INFO: renamed from: oi */
    public int m46625oi() {
        return this.f43644r;
    }

    /* JADX INFO: renamed from: sh */
    public Map<Integer, List<C9711fo>> m46635sh() {
        return this.f43658z;
    }

    /* JADX INFO: renamed from: yq */
    public List<C9711fo> m46663yq() {
        return this.f43621g;
    }

    /* JADX INFO: renamed from: t */
    private void m46568t(List<C9711fo> list) {
        int iM46732ww;
        List<C9711fo> arrayList;
        if (list == null) {
            return;
        }
        this.f43658z.clear();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C9711fo c9711fo = list.get(i2);
            if (c9711fo != null) {
                if (c9711fo.m46720tn() == 0) {
                    arrayList = new ArrayList<>();
                    iM46732ww = c9711fo.m46719td();
                } else if (c9711fo.m46732ww() != i) {
                    arrayList = new ArrayList<>();
                    iM46732ww = c9711fo.m46732ww();
                } else {
                    iM46732ww = i;
                    arrayList = this.f43658z.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(c9711fo);
                    this.f43658z.put(Integer.valueOf(iM46732ww), arrayList);
                }
                i = iM46732ww;
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m46564dt(List<C9711fo> list) {
        int iM46732ww;
        List<C9711fo> arrayList;
        if (list == null) {
            return;
        }
        this.f43658z.clear();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C9711fo c9711fo = list.get(i2);
            if (c9711fo != null) {
                if (c9711fo.m46732ww() != i) {
                    arrayList = new ArrayList<>();
                    iM46732ww = c9711fo.m46732ww();
                } else {
                    iM46732ww = i;
                    arrayList = this.f43658z.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(c9711fo);
                    this.f43658z.put(Integer.valueOf(iM46732ww), arrayList);
                }
                i = iM46732ww;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m46651vf(List<C9711fo> list) {
        int iM46732ww;
        List<C9711fo> arrayList;
        m46564dt(list);
        this.f43621g = list;
        if (list == null) {
            return;
        }
        this.f43631lg = 0;
        this.f43620fo.clear();
        this.f43630l.clear();
        this.f43643qa = this.f43621g.size();
        int i = -1000;
        for (int i2 = 0; i2 < this.f43621g.size(); i2++) {
            C9711fo c9711fo = list.get(i2);
            if (c9711fo != null) {
                if (c9711fo.m46732ww() != i) {
                    this.f43631lg++;
                    arrayList = new ArrayList<>();
                    iM46732ww = c9711fo.m46732ww();
                } else {
                    iM46732ww = i;
                    arrayList = this.f43620fo.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(c9711fo);
                    this.f43620fo.put(Integer.valueOf(iM46732ww), arrayList);
                }
                i = iM46732ww;
            }
        }
        this.f43630l.addAll(this.f43620fo.keySet());
    }

    /* JADX INFO: renamed from: a */
    public void m46575a(List<C9711fo> list) {
        int iM46732ww;
        List<C9711fo> arrayList;
        m46568t(list);
        this.f43621g = list;
        if (list == null) {
            return;
        }
        this.f43631lg = 0;
        this.f43620fo.clear();
        this.f43630l.clear();
        this.f43643qa = this.f43621g.size();
        int i = -1000;
        for (int i2 = 0; i2 < this.f43621g.size(); i2++) {
            C9711fo c9711fo = list.get(i2);
            if (c9711fo != null) {
                if (c9711fo.m46720tn() == 0) {
                    this.f43631lg++;
                    arrayList = new ArrayList<>();
                    iM46732ww = c9711fo.m46719td();
                } else if (c9711fo.m46732ww() != i) {
                    this.f43631lg++;
                    arrayList = new ArrayList<>();
                    iM46732ww = c9711fo.m46732ww();
                } else {
                    iM46732ww = i;
                    arrayList = this.f43620fo.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(c9711fo);
                    this.f43620fo.put(Integer.valueOf(iM46732ww), arrayList);
                }
                i = iM46732ww;
            }
        }
        this.f43630l.addAll(this.f43620fo.keySet());
    }

    /* JADX INFO: renamed from: em */
    public String m46592em() {
        return this.f43611c;
    }

    /* JADX INFO: renamed from: i */
    public void m46606i(String str) {
        this.f43611c = str;
    }

    /* JADX INFO: renamed from: w */
    public C9711fo m46655w(String str) {
        List<C9711fo> list;
        if (!TextUtils.isEmpty(str) && (list = this.f43621g) != null && list.size() != 0) {
            for (C9711fo c9711fo : this.f43621g) {
                if (str.equals(c9711fo.m46698jq())) {
                    return c9711fo;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: if */
    public int m46607if() {
        return this.f43645s;
    }

    /* JADX INFO: renamed from: c */
    public void m46581c(int i) {
        this.f43645s = i;
    }

    /* JADX INFO: renamed from: jr */
    public int m46610jr() {
        int i = this.f43654xj;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: ot */
    public void m46627ot(int i) {
        this.f43654xj = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m46652vf(JSONObject jSONObject) {
        this.f43632m = jSONObject;
    }

    /* JADX INFO: renamed from: mj */
    public static C9709a m46566mj(String str) {
        if (TextUtils.isEmpty(str)) {
            C8651a.m40009vf("AdsenseRitConfig", "TMe jsonStr is null or empty");
            return null;
        }
        try {
            return m46569vf(new JSONObject(str), true);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9709a m46569vf(JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2;
        C9711fo c9711fo;
        String str;
        String str2 = null;
        if (jSONObject == null) {
            return null;
        }
        C9709a c9709a = new C9709a();
        c9709a.m46652vf(jSONObject);
        c9709a.m46637t(jSONObject.optDouble("bid_floor", 0.0d));
        c9709a.m46590dt(jSONObject.optString("rit_id"));
        c9709a.m46640t(jSONObject.optString("version"));
        c9709a.m46589dt(jSONObject.optLong("waterfall_id", -1L));
        c9709a.m46632qa(jSONObject.optInt("rit_type"));
        c9709a.m46585cz(jSONObject.optInt("look_type", 1));
        c9709a.m46605i(jSONObject.optLong("time_min", m46567p(c9709a.m46577ab()).longValue()));
        c9709a.m46657w(jSONObject.optLong("layer_time_out", 2000L));
        c9709a.m46622mj(jSONObject.optLong("total_time_out", m46565e(c9709a.m46577ab()).longValue()));
        c9709a.m46639t(jSONObject.optLong("multilevel_time_out", 2000L));
        c9709a.m46662y(jSONObject.optLong("cache_time_out", C3774b.f5560a));
        c9709a.m46600h(jSONObject.optInt("req_type", 0));
        C11182dt.m54866vf().m54890vf(c9709a.m46629po(), c9709a.m46591e());
        c9709a.m46616lg(jSONObject.optInt("segment_id"));
        c9709a.m46574a(jSONObject.optString("segment_version"));
        c9709a.m46650vf(jSONObject.optString("waterfall_extra"));
        c9709a.m46611ju(jSONObject.optInt("multilevel_after_p", 1));
        c9709a.m46615l(jSONObject.optInt("refresh_time", 0));
        c9709a.m46661y(jSONObject.optInt("is_refresh", 0));
        c9709a.m46598g(jSONObject.optInt("refresh_num", 2));
        c9709a.m46581c(jSONObject.optInt("parallel_type", 1));
        c9709a.m46656w(jSONObject.optInt("is_adprime", 0));
        c9709a.m46627ot(jSONObject.optInt("req_parallel_num", 1));
        c9709a.m46609jq(jSONObject.optInt("reward_start_time", 15000));
        c9709a.m46643tn(jSONObject.optInt("reward_callback_type"));
        c9709a.m46573a(jSONObject.optLong("req_interval", 1000L));
        c9709a.m46571a(jSONObject.optDouble("total_time_rate", 0.01d));
        c9709a.m46645vf(jSONObject.optDouble("layer_time_rate", 0.1d));
        c9709a.m46638t(jSONObject.optInt("support_render_control", 0));
        c9709a.m46583cp(jSONObject.optInt("behavior_ttl"));
        c9709a.m46647vf(jSONObject.optLong("save_time"));
        int iOptInt = jSONObject.optInt("ad_count", 0);
        if (iOptInt < 0) {
            iOptInt = 0;
        } else if (iOptInt > 3) {
            iOptInt = 3;
        }
        c9709a.m46596fo(iOptInt);
        c9709a.m46588dt(jSONObject.optInt("group_type"));
        c9709a.m46604i(jSONObject.optInt("bidding_time_out", 1000));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("waterfall_abtest");
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("waterfall_ab_version");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString.trim()) || TextUtils.equals(strOptString.trim(), "null")) {
                jSONObjectOptJSONObject.remove("waterfall_ab_version");
            }
            c9709a.m46606i(jSONObjectOptJSONObject.toString());
        }
        int iOptInt2 = jSONObject.optInt("waterfall_timing_mode");
        c9709a.m46621mj(iOptInt2);
        if (c9709a.m46612ju()) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("waterfall_show_pacing_rule");
            if (jSONObjectOptJSONObject2 != null) {
                str = "waterfall_show_rules_version";
                c9709a.m46648vf(new C9111g(c9709a.m46629po(), "", jSONObject.optString("waterfall_show_rules_version"), "", iOptInt2, jSONObjectOptJSONObject2.optString("waterfall_show_pacing"), jSONObjectOptJSONObject2.optString("waterfall_show_pacing_rule_id")));
            } else {
                str = "waterfall_show_rules_version";
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("waterfall_show_freqctl_rules");
            c9709a.m46649vf(new C9116mj(c9709a.m46629po(), "", jSONObject.optString(str), "", iOptInt2, jSONArrayOptJSONArray == null ? "[]" : jSONArrayOptJSONArray.toString()));
        }
        c9709a.m46572a(jSONObject.optInt("is_smaste", 0));
        c9709a.m46646vf(jSONObject.optInt("fill_strategy", 0));
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("adn_rit_conf");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            int i = 0;
            while (i < jSONArrayOptJSONArray2.length()) {
                try {
                    jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i);
                    c9711fo = new C9711fo();
                    c9711fo.m46718t(jSONObject2.optString(MediationConstant.EXTRA_ADN_NAME));
                    if (C8155a.m36855a().m41512t(jSONObject2.optString(MediationConstant.EXTRA_ADN_NAME))) {
                        c9711fo.m46682dt(jSONObject2.optString("custom_adn_name"));
                    } else {
                        c9711fo.m46682dt(str2);
                    }
                    c9711fo.m46736y(c9709a.m46592em());
                    String strOptString2 = jSONObject2.optString("adn_slot_id");
                    c9711fo.m46697i(strOptString2);
                    if (!z && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(c9709a.m46629po())) {
                        C8509dt.f37486a.put(strOptString2, c9709a.m46629po());
                    }
                    c9711fo.m46723vf(jSONObject2.optInt("is_refresh", 0));
                    int iOptInt3 = jSONObject2.optInt("freqctl_timing_mode");
                    c9711fo.m46675a(iOptInt3);
                    if (c9711fo.m46683dt()) {
                        JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("show_pacing_rule");
                        if (jSONObjectOptJSONObject3 != null) {
                            c9711fo.m46724vf(new C9111g(c9709a.m46629po(), strOptString2, "", "", iOptInt3, jSONObjectOptJSONObject3.optString(C4813k.f14624F), jSONObjectOptJSONObject3.optString(C4576a.a.f12003o)));
                        }
                        JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("show_freqctl_rules");
                        c9711fo.m46725vf(new C9116mj(c9709a.m46629po(), strOptString2, "", jSONObject2.optString("show_freqctl_rules_version"), iOptInt3, jSONArrayOptJSONArray3 == null ? "[]" : jSONArrayOptJSONArray3.toString()));
                    }
                    c9711fo.m46688fo(jSONObject2.optInt("req_bidding_type"));
                    c9711fo.m46706mj(jSONObject2.optString("slot_cpm", "0"));
                    c9711fo.m46731w(jSONObject2.optString("discount"));
                    c9711fo.m46676a(jSONObject2.optString("exchange_rate"));
                    c9711fo.m46739z(jSONObject2.optInt("load_sort"));
                    c9711fo.m46701l(jSONObject2.optInt("show_sort"));
                    c9711fo.m46681dt(jSONObject2.optInt("ad_expired_time", 1800000));
                    C11182dt.m54866vf().m50342vf(c9709a.m46629po(), c9711fo.m46698jq(), c9711fo.m46734y());
                    C10954vf.m53508vf().m50342vf(c9709a.m46629po(), c9711fo.m46698jq(), c9711fo.m46734y());
                    c9711fo.m46735y(jSONObject2.optInt("if_is_ready", 1));
                    C11182dt.m54866vf().m50339a(c9709a.m46629po(), c9711fo.m46698jq(), c9711fo.m46700l());
                    C10954vf.m53508vf().m50339a(c9709a.m46629po(), c9711fo.m46698jq(), c9711fo.m46700l());
                    c9711fo.m46696i(jSONObject2.optInt("if_reuse_ads", 0));
                    C10954vf.m53508vf().m53522t(c9709a.m46629po(), c9711fo.m46698jq(), c9711fo.m46690g());
                    c9711fo.m46705mj(jSONObject2.optInt("if_pre_request", 0));
                    C10954vf.m53508vf().m53531w(c9709a.m46629po(), c9711fo.m46698jq(), c9711fo.m46738z());
                    c9711fo.m46691g(c9709a.m46577ab());
                    c9711fo.m46727vf("%1$s%2$sAdapter");
                    c9711fo.m46730w(jSONObject2.optInt("origin_type"));
                    c9711fo.m46717t(jSONObject2.optInt("sub_adtype"));
                    c9711fo.m46728vf(m46563a(jSONObject2.optJSONObject("multilevel_slot_cpm")));
                } catch (JSONException e) {
                    e = e;
                }
                if (c9711fo.m46720tn() == 1) {
                    c9709a.m46576a(true);
                } else if (c9711fo.m46720tn() == 2) {
                    try {
                        c9709a.m46653vf(true);
                    } catch (JSONException e2) {
                        e = e2;
                        C8826qa.m41139vf(e);
                    }
                } else {
                    if (c9711fo.m46720tn() == 3) {
                        try {
                            c9709a.m46576a(true);
                        } catch (JSONException e3) {
                            e = e3;
                            C8826qa.m41139vf(e);
                        }
                    } else if (c9711fo.m46720tn() != 100) {
                        if (c9709a.m46658ww() == -1.0d || c9709a.m46658ww() < c9711fo.m46684e()) {
                            c9709a.m46587dt(c9711fo.m46684e());
                        }
                        if (c9709a.m46641td() == -1.0d || c9709a.m46641td() > c9711fo.m46684e()) {
                            c9709a.m46603i(c9711fo.m46684e());
                        }
                    }
                    c9711fo.m46689fo(jSONObject2.optString("customer_adapter_json"));
                    arrayList.add(c9711fo);
                    i++;
                    str2 = null;
                }
                c9711fo.m46689fo(jSONObject2.optString("customer_adapter_json"));
                arrayList.add(c9711fo);
                i++;
                str2 = null;
            }
        }
        Collections.sort(arrayList);
        if (c9709a.m46601h()) {
            c9709a.m46575a(arrayList);
        } else {
            c9709a.m46651vf(arrayList);
        }
        return c9709a;
    }

    /* JADX INFO: renamed from: p */
    private static Long m46567p(int i) {
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 5) {
                    if (i != 7 && i != 8) {
                        return 0L;
                    }
                }
            }
            return 0L;
        }
        return 1000L;
    }

    /* JADX INFO: renamed from: e */
    private static Long m46565e(int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                return 5000L;
            }
            if (i != 5) {
                if (i == 7 || i == 8) {
                    return 600000L;
                }
                return 10000L;
            }
        }
        return 10000L;
    }

    /* JADX INFO: renamed from: a */
    private static Map<String, String> m46563a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys == null) {
                return null;
            }
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                    map.put(next, strOptString);
                }
            }
            if (map.size() == 0) {
                return null;
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m46578b() {
        return this.f43609b;
    }

    /* JADX INFO: renamed from: cp */
    public void m46583cp(int i) {
        this.f43609b = i;
    }

    public String toString() {
        return "AdsenseRitConfig{mRitId='" + this.f43651vf + DinamicTokenizer.TokenSQ + ", mIsSpeed=" + m46601h() + ", mHasServerbidding=" + this.f43648td + ", mHasClientOrMultiLevel=" + this.f43657yz + ", mRitType=" + this.f43606a + ", mLookType=" + this.f43647t + ", mMinWaitTime=" + this.f43615dt + ", mLayerTimeOut=" + this.f43624i + ", mTotalTimeOut=" + this.f43652w + ", mWaterFallConfigList=" + this.f43621g + ", mWaterFallConfMap=" + this.f43620fo + ", mLoadSortLevelList=" + this.f43630l + ", mCurrentCommonAdMaxCpm=" + this.f43628ju + ", mTotalLoadLevelCount=" + this.f43631lg + ", mTotalWaterFallCount=" + this.f43643qa + ", mWaterfallAbTestParam=" + this.f43611c + ", mServerSideVerifyPreRequestTime=" + this.f43636n + ", mServerSideVerifyRewardType=" + this.f43644r + DinamicTokenizer.TokenRBR;
    }
}
