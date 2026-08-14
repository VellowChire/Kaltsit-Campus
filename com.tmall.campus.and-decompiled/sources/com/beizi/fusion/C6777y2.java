package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.beizi.fusion.C6632ue;
import com.beizi.fusion.InterfaceC6462ob;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.y2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6777y2 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: U */
    private Context f27757U;

    /* JADX INFO: renamed from: V */
    private String f27758V;

    /* JADX INFO: renamed from: W */
    private long f27759W;

    /* JADX INFO: renamed from: X */
    private long f27760X;

    /* JADX INFO: renamed from: Y */
    private C6317jm f27761Y;

    /* JADX INFO: renamed from: a0 */
    private AdSpacesBean.UniteControlBean f27763a0;

    /* JADX INFO: renamed from: b0 */
    private int f27764b0;

    /* JADX INFO: renamed from: e0 */
    private boolean f27767e0;

    /* JADX INFO: renamed from: f0 */
    private long f27768f0;

    /* JADX INFO: renamed from: g0 */
    private String f27769g0;

    /* JADX INFO: renamed from: h0 */
    private String f27770h0;

    /* JADX INFO: renamed from: Z */
    protected String f27762Z = null;

    /* JADX INFO: renamed from: c0 */
    private boolean f27765c0 = false;

    /* JADX INFO: renamed from: d0 */
    private boolean f27766d0 = false;

    /* JADX INFO: renamed from: com.beizi.fusion.y2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements BeiZiInitCallBack {
        public a() {
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void fail(int i, String str) {
            C6777y2.this.m20854a(String.valueOf(10160), 10160);
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void success() {
            C6777y2.this.m26075P0();
        }
    }

    public C6777y2(Context context, String str, long j, long j2, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, String str2, String str3, AbstractC6426n3 abstractC6426n3) {
        this.f27757U = context;
        this.f27758V = str;
        this.f27759W = j;
        this.f27760X = j2;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        this.f27769g0 = str2;
        this.f27770h0 = str3;
        m20810C();
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m26071N0() {
        try {
            AdSpacesBean.UniteControlBean uniteControlBean = this.f27763a0;
            if (uniteControlBean == null) {
                return true;
            }
            int random = uniteControlBean.getRandom();
            long duration = this.f27763a0.getDuration();
            long jLongValue = ((Long) AbstractC6236go.m21583a(this.f27757U, "uniteTime", (Object) 0L)).longValue();
            if (jLongValue > 0 && duration > 0 && System.currentTimeMillis() - jLongValue < duration) {
                if (random < this.f27764b0 && random != 100) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public void m26073O0() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", "splashWorkers:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            this.f23739d.m23251b(mo20402x(), (View) null);
            return;
        }
        if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public void m26075P0() {
        C6632ue.b bVar = new C6632ue.b();
        bVar.m20705a(m20875j());
        bVar.m24731b(this.f27759W);
        String strM20891t = m20891t();
        if (!TextUtils.isEmpty(strM20891t)) {
            bVar.m20708b(strM20891t);
        }
        Map mapM20873i = m20873i();
        if (mapM20873i != null) {
            bVar.m20706a(mapM20873i);
        }
        C6317jm c6317jm = new C6317jm(this.f27757U, (C6632ue) bVar.m20707a(this.f23744i));
        this.f27761Y = c6317jm;
        c6317jm.m22440a((InterfaceC6660ve) new b());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        C6620u2.m24708b().m24710a(this.f27757U, this.f23743h, new a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        r6.f27766d0 = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r3.getRate()));
     */
    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: B0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo20390B0() {
        if (this.f23739d == null) {
            return;
        }
        this.f23743h = this.f23740e.getAppId();
        this.f23744i = this.f23740e.getSpaceId();
        this.f23738c = this.f23740e.getBuyerSpaceUuId();
        this.f27762Z = "complain_config_" + this.f23744i;
        AdSpacesBean.FilterBean filter = this.f23740e.getFilter();
        if (filter != null) {
            this.f27763a0 = filter.getUniteControl();
        }
        this.f27764b0 = AbstractC6555rl.m24189b(100);
        if (!m26071N0()) {
            m20854a(String.valueOf(10170), 10170);
            return;
        }
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && callBackStrategy.size() > 0) {
                this.f27765c0 = true;
                int i = 0;
                while (true) {
                    if (i >= callBackStrategy.size()) {
                        break;
                    }
                    AdSpacesBean.CallBackStrategyBean callBackStrategyBean = callBackStrategy.get(i);
                    if ("290.300".equalsIgnoreCase(callBackStrategyBean.getEventCode())) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                m20896v0();
                m20898w0();
            }
        }
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f27760X);
        long j = this.f27760X;
        if (j > 0) {
            this.f23727L.sendEmptyMessageDelayed(1, j);
            return;
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null || abstractC6426n3.m23266n() >= 1 || this.f23739d.m23277z() == 2) {
            return;
        }
        mo20389A0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: H0 */
    public void mo20391H0() {
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6317jm c6317jm = this.f27761Y;
        if (c6317jm == null) {
            return false;
        }
        return c6317jm.m24635f();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6660ve {
        public b() {
        }

        @Override // com.beizi.fusion.InterfaceC6660ve
        /* JADX INFO: renamed from: a */
        public void mo24990a() {
            if (C6777y2.this.f23739d != null) {
                C6777y2.this.f23739d.m23225N();
            }
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        /* JADX INFO: renamed from: b */
        public void mo19477b() {
            Log.d("BeiZis", "showAsnpRewardedVideoAd onAdExposure()");
            C6777y2.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6777y2.this.f27767e0) {
                C6777y2.this.f23737b.setIsCacheAd("1");
                if (C6777y2.this.f27768f0 > 0) {
                    C6777y2.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6777y2.this.f27768f0));
                }
                C6777y2.this.m20822I0();
            }
            if (C6777y2.this.f23739d != null && C6777y2.this.f23739d.m23277z() != 2) {
                C6777y2.this.f23739d.m23256d(C6777y2.this.mo20402x());
                C6777y2.this.m20829M0();
            }
            C6777y2.this.m20876j0();
            C6777y2.this.m20902z0();
            C6777y2.this.m20868e0();
        }

        @Override // com.beizi.fusion.InterfaceC6660ve
        /* JADX INFO: renamed from: c */
        public void mo24991c() {
            Log.d("BeiZis", "showAsnpRewardedVideoAd onReward()");
            C6777y2.this.m20874i0();
            if (C6777y2.this.f23739d != null) {
                C6777y2.this.f23739d.m23224M();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6660ve
        /* JADX INFO: renamed from: d */
        public void mo24992d() {
            if (C6777y2.this.f23739d != null) {
                C6777y2.this.f23739d.m23227P();
            }
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        /* JADX INFO: renamed from: e */
        public void mo19478e() {
            Log.d("BeiZis", "showAsnpRewardedVideoAd onAdLoaded()");
            C6777y2.this.f23745j = EnumC6102c2.ADLOAD;
            try {
                if (C6777y2.this.f27761Y != null) {
                    C6777y2.this.m20841a(r0.f27761Y.getECPM());
                    C6777y2 c6777y2 = C6777y2.this;
                    c6777y2.m20867e(c6777y2.f27761Y.m21183c());
                }
            } catch (Exception unused) {
            }
            C6777y2.this.m20871g0();
            if (C6777y2.this.m20837W()) {
                C6777y2.this.m26073O0();
            } else {
                C6777y2.this.m20808A();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6660ve
        /* JADX INFO: renamed from: f */
        public void mo24993f() {
            if (C6777y2.this.f23739d != null) {
                C6777y2.this.f23739d.m23226O();
            }
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        public void onAdClicked() {
            Log.d("BeiZis", "showAsnpRewardedVideoAd onAdClick()");
            if (C6777y2.this.f27765c0 && C6777y2.this.f23740e != null) {
                C6777y2.this.f23737b.setCallBackStrategyUuid(C6777y2.this.f23740e.getCallBackStrategyUuid());
                C6777y2.this.m20822I0();
            }
            C6777y2.this.m20856a0();
            if (!C6777y2.this.f27765c0 || C6777y2.this.f27766d0) {
                if (C6777y2.this.f23739d != null && C6777y2.this.f23739d.m23277z() != 2) {
                    C6777y2.this.f23739d.m23250b(C6777y2.this.mo20402x());
                }
                C6777y2.this.m20839Z();
                C6777y2.this.m20824J0();
            }
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        public void onAdClosed() {
            Log.d("BeiZis", "showAsnpRewardedVideoAd onAdClosed()");
            if (C6777y2.this.f23739d != null && C6777y2.this.f23739d.m23277z() != 2) {
                C6777y2.this.f23739d.m23254c(C6777y2.this.mo20402x());
            }
            C6777y2.this.m20863c0();
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        public void onAdLoaded() {
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        public void onAdShown() {
            Log.d("BeiZis", "showAsnpRewardedVideoAd onAdShown()");
        }

        @Override // com.beizi.fusion.InterfaceC6222ga
        /* JADX INFO: renamed from: a */
        public void mo21478a(int i, String str) {
            Log.d("BeiZis", "showAsnpRewardedVideoAd onAdFailedToLoad: " + i);
            C6777y2.this.m20854a(str, i);
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        String str;
        String str2;
        int i;
        Object obj;
        Object obj2;
        Object obj3;
        try {
            if (this.f27761Y == null) {
                return;
            }
            String str3 = null;
            if (map.containsKey("winPrice") && (obj3 = map.get("winPrice")) != null && (obj3 instanceof String)) {
                str = (String) obj3;
                if (!TextUtils.isEmpty(str)) {
                    this.f23737b.setWinPrice(str);
                }
            } else {
                str = null;
            }
            if (map.containsKey("adnId") && (obj2 = map.get("adnId")) != null && (obj2 instanceof String)) {
                str2 = (String) obj2;
                if (!TextUtils.isEmpty(str2)) {
                    this.f23737b.setAdnId(str2);
                }
            } else {
                str2 = null;
            }
            if (map.containsKey("lossReason") && (obj = map.get("lossReason")) != null && (obj instanceof String)) {
                str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    this.f23737b.setLossReason(str3);
                }
            }
            if (TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                try {
                    i = Integer.parseInt(str);
                } catch (Exception unused) {
                    i = 0;
                }
            }
            this.f27761Y.mo23498b(InterfaceC6462ob.a.m23500a(i, -1, str2, str3, -1));
            m20822I0();
            m20890s0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: d */
    public void mo20395d(Map map) {
        String str;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        try {
            C6317jm c6317jm = this.f27761Y;
            if (c6317jm == null) {
                return;
            }
            int ecpm = c6317jm.getECPM();
            if (map.containsKey("winPrice") && (obj4 = map.get("winPrice")) != null && (obj4 instanceof String)) {
                String str3 = (String) obj4;
                if (!TextUtils.isEmpty(str3)) {
                    this.f23737b.setWinPrice(str3);
                }
            }
            String str4 = null;
            if (map.containsKey("adnId") && (obj3 = map.get("adnId")) != null && (obj3 instanceof String)) {
                str = (String) obj3;
                if (!TextUtils.isEmpty(str)) {
                    this.f23737b.setAdnId(str);
                }
            } else {
                str = null;
            }
            if (map.containsKey("highestLossPrice") && (obj2 = map.get("highestLossPrice")) != null && (obj2 instanceof String)) {
                str2 = (String) obj2;
                if (!TextUtils.isEmpty(str2)) {
                    this.f23737b.setHighestLossPrice(str2);
                }
            } else {
                str2 = null;
            }
            if (map.containsKey("auctionExt") && (obj = map.get("auctionExt")) != null && (obj instanceof String)) {
                str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    this.f23737b.setSecondPrice(str4);
                }
            }
            int i = !TextUtils.isEmpty(str2) ? Integer.parseInt(str2) : 0;
            Map mapM23499a = InterfaceC6462ob.a.m23499a(ecpm, i, str, -1);
            if (mapM23499a != null && !TextUtils.isEmpty(str4)) {
                mapM23499a.put("auctionPrice", str4);
            }
            this.f27761Y.mo23497a(mapM23499a);
            m20822I0();
            m20892t0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        C6317jm c6317jm = this.f27761Y;
        if (c6317jm != null) {
            c6317jm.m24633d();
        }
        this.f27757U = null;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: h */
    public EnumC6102c2 mo20397h() {
        return this.f23745j;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: m */
    public AdSpacesBean.BuyerBean mo20398m() {
        return this.f23740e;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: n */
    public String mo20399n() {
        C6317jm c6317jm = this.f27761Y;
        if (c6317jm == null) {
            return null;
        }
        return m20840a(c6317jm.m24634e());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6317jm c6317jm = this.f27761Y;
        if (c6317jm == null) {
            return null;
        }
        return m20857b(c6317jm.m24634e());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6317jm c6317jm = this.f27761Y;
        if (c6317jm == null) {
            return null;
        }
        return String.valueOf(c6317jm.getECPM());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f27761Y == null) {
            return;
        }
        m20819G0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20393a(Activity activity) {
        Log.d("BeiZis", mo20402x() + " out make show ad");
        try {
            if (!m26071N0()) {
                m20854a(String.valueOf(10170), 10170);
                return;
            }
            C6317jm c6317jm = this.f27761Y;
            if (c6317jm == null || !c6317jm.m24635f()) {
                return;
            }
            this.f27761Y.m22441b(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
