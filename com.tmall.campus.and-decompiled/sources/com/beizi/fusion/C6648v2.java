package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.beizi.fusion.C6225gd;
import com.beizi.fusion.InterfaceC6462ob;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.v2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6648v2 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: U */
    private Context f26734U;

    /* JADX INFO: renamed from: V */
    private String f26735V;

    /* JADX INFO: renamed from: W */
    private long f26736W;

    /* JADX INFO: renamed from: X */
    private long f26737X;

    /* JADX INFO: renamed from: Y */
    private C6116cg f26738Y;

    /* JADX INFO: renamed from: a0 */
    private AdSpacesBean.UniteControlBean f26740a0;

    /* JADX INFO: renamed from: b0 */
    private int f26741b0;

    /* JADX INFO: renamed from: e0 */
    private boolean f26744e0;

    /* JADX INFO: renamed from: f0 */
    private long f26745f0;

    /* JADX INFO: renamed from: Z */
    protected String f26739Z = null;

    /* JADX INFO: renamed from: c0 */
    private boolean f26742c0 = false;

    /* JADX INFO: renamed from: d0 */
    private boolean f26743d0 = false;

    /* JADX INFO: renamed from: com.beizi.fusion.v2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements BeiZiInitCallBack {
        public a() {
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void fail(int i, String str) {
            C6648v2.this.m20854a(String.valueOf(10160), 10160);
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void success() {
            C6648v2.this.m24899P0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.v2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC5997aa {
        public b() {
        }

        @Override // com.beizi.fusion.InterfaceC6222ga
        /* JADX INFO: renamed from: a */
        public void mo21478a(int i, String str) {
            Log.d("BeiZis", "showAsnpInterstitialAd onAdFailedToLoad: " + i);
            try {
                if (C6648v2.this.f26738Y != null) {
                    C6648v2 c6648v2 = C6648v2.this;
                    c6648v2.m20867e(c6648v2.f26738Y.m21183c());
                }
            } catch (Exception unused) {
            }
            C6648v2.this.m20854a(str, i);
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        /* JADX INFO: renamed from: b */
        public void mo19477b() {
            Log.d("BeiZis", "showAsnpInterstitialAd onAdShown()");
            C6648v2.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6648v2.this.f26744e0) {
                C6648v2.this.f23737b.setIsCacheAd("1");
                if (C6648v2.this.f26745f0 > 0) {
                    C6648v2.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6648v2.this.f26745f0));
                }
                C6648v2.this.m20822I0();
            }
            if (C6648v2.this.f23739d != null && C6648v2.this.f23739d.m23277z() != 2) {
                C6648v2.this.f23739d.m23256d(C6648v2.this.mo20402x());
                C6648v2.this.m20829M0();
            }
            C6648v2.this.m20876j0();
            C6648v2.this.m20902z0();
            C6648v2.this.m20868e0();
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        /* JADX INFO: renamed from: e */
        public void mo19478e() {
            Log.d("BeiZis", "showAsnpInterstitialAd onRenderSuccess()");
            C6648v2.this.f23745j = EnumC6102c2.ADLOAD;
            try {
                if (C6648v2.this.f26738Y != null) {
                    C6648v2.this.m20841a(r0.f26738Y.getECPM());
                    C6648v2 c6648v2 = C6648v2.this;
                    c6648v2.m20867e(c6648v2.f26738Y.m21183c());
                }
            } catch (Exception unused) {
            }
            C6648v2.this.m20871g0();
            if (C6648v2.this.m20837W()) {
                C6648v2.this.m24898O0();
            } else {
                C6648v2.this.m20808A();
            }
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        public void onAdClicked() {
            Log.d("BeiZis", "showAsnpInterstitialAd onAdClick()");
            if (C6648v2.this.f26742c0 && C6648v2.this.f23740e != null) {
                C6648v2.this.f23737b.setCallBackStrategyUuid(C6648v2.this.f23740e.getCallBackStrategyUuid());
                C6648v2.this.m20822I0();
            }
            C6648v2.this.m20856a0();
            if (!C6648v2.this.f26742c0 || C6648v2.this.f26743d0) {
                if (C6648v2.this.f23739d != null && C6648v2.this.f23739d.m23277z() != 2) {
                    C6648v2.this.f23739d.m23250b(C6648v2.this.mo20402x());
                }
                C6648v2.this.m20839Z();
                C6648v2.this.m20824J0();
            }
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        public void onAdClosed() {
            Log.d("BeiZis", "showAsnpInterstitialAd onAdClosed()");
            if (C6648v2.this.f23739d != null && C6648v2.this.f23739d.m23277z() != 2) {
                C6648v2.this.f23739d.m23254c(C6648v2.this.mo20402x());
            }
            C6648v2.this.m20863c0();
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        public void onAdLoaded() {
            Log.d("BeiZis", "showAsnpInterstitialAd onAdLoaded()");
        }

        @Override // com.beizi.fusion.InterfaceC5997aa
        public void onAdShown() {
        }
    }

    public C6648v2(Context context, String str, long j, long j2, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3) {
        this.f26734U = context;
        this.f26735V = str;
        this.f26736W = j;
        this.f26737X = j2;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        m20810C();
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m24897N0() {
        try {
            AdSpacesBean.UniteControlBean uniteControlBean = this.f26740a0;
            if (uniteControlBean == null) {
                return true;
            }
            int random = uniteControlBean.getRandom();
            long duration = this.f26740a0.getDuration();
            long jLongValue = ((Long) AbstractC6236go.m21583a(this.f26734U, "uniteTime", (Object) 0L)).longValue();
            if (jLongValue > 0 && duration > 0 && System.currentTimeMillis() - jLongValue < duration) {
                if (random < this.f26741b0 && random != 100) {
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
    public void m24898O0() {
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
    public void m24899P0() {
        C6225gd.b bVar = new C6225gd.b();
        bVar.m20705a(m20875j());
        bVar.m21483b(this.f26736W);
        String strM20891t = m20891t();
        if (!TextUtils.isEmpty(strM20891t)) {
            bVar.m20708b(strM20891t);
        }
        Map mapM20873i = m20873i();
        if (mapM20873i != null) {
            bVar.m20706a(mapM20873i);
        }
        C6116cg c6116cg = new C6116cg(this.f26734U, (C6225gd) bVar.m20707a(this.f23744i));
        this.f26738Y = c6116cg;
        c6116cg.m20449a((InterfaceC5997aa) new b());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        C6620u2.m24708b().m24710a(this.f26734U, this.f23743h, new a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        r6.f26743d0 = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r3.getRate()));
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
        this.f26739Z = "complain_config_" + this.f23744i;
        AdSpacesBean.FilterBean filter = this.f23740e.getFilter();
        if (filter != null) {
            this.f26740a0 = filter.getUniteControl();
        }
        this.f26741b0 = AbstractC6555rl.m24189b(100);
        if (!m24897N0()) {
            m20854a(String.valueOf(10170), 10170);
            return;
        }
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && callBackStrategy.size() > 0) {
                this.f26742c0 = true;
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
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f26737X);
        long j = this.f26737X;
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
        C6116cg c6116cg = this.f26738Y;
        if (c6116cg == null) {
            return false;
        }
        return c6116cg.m24635f();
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
            if (this.f26738Y == null) {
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
            this.f26738Y.mo23498b(InterfaceC6462ob.a.m23500a(i, -1, str2, str3, -1));
            m20822I0();
            m20890s0();
        } catch (Exception unused2) {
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
            C6116cg c6116cg = this.f26738Y;
            if (c6116cg == null) {
                return;
            }
            int ecpm = c6116cg.getECPM();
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
            this.f26738Y.mo23497a(mapM23499a);
            m20822I0();
            m20892t0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        C6116cg c6116cg = this.f26738Y;
        if (c6116cg != null) {
            c6116cg.m24633d();
        }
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
        C6116cg c6116cg = this.f26738Y;
        if (c6116cg == null) {
            return null;
        }
        return m20840a(c6116cg.m24634e());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6116cg c6116cg = this.f26738Y;
        if (c6116cg == null) {
            return null;
        }
        return m20857b(c6116cg.m24634e());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6116cg c6116cg = this.f26738Y;
        if (c6116cg == null) {
            return null;
        }
        return String.valueOf(c6116cg.getECPM());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f26738Y == null) {
            return;
        }
        m20819G0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20393a(Activity activity) {
        Log.d("BeiZis", mo20402x() + " out make show ad");
        try {
            if (!m24897N0()) {
                m20854a(String.valueOf(10170), 10170);
                return;
            }
            C6116cg c6116cg = this.f26738Y;
            if (c6116cg != null) {
                c6116cg.m20451b(activity);
            }
        } catch (Throwable unused) {
        }
    }
}
