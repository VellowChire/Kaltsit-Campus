package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.beizi.fusion.C6520qd;
import com.beizi.fusion.InterfaceC6462ob;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.x2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6749x2 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: U */
    private Context f27517U;

    /* JADX INFO: renamed from: V */
    private String f27518V;

    /* JADX INFO: renamed from: W */
    private long f27519W;

    /* JADX INFO: renamed from: X */
    private long f27520X;

    /* JADX INFO: renamed from: Y */
    private C6341ki f27521Y;

    /* JADX INFO: renamed from: a0 */
    private AdSpacesBean.UniteControlBean f27523a0;

    /* JADX INFO: renamed from: b0 */
    private int f27524b0;

    /* JADX INFO: renamed from: e0 */
    private boolean f27527e0;

    /* JADX INFO: renamed from: f0 */
    private long f27528f0;

    /* JADX INFO: renamed from: g0 */
    private InterfaceC6547rd f27529g0;

    /* JADX INFO: renamed from: h0 */
    private float f27530h0;

    /* JADX INFO: renamed from: i0 */
    private float f27531i0;

    /* JADX INFO: renamed from: Z */
    protected String f27522Z = null;

    /* JADX INFO: renamed from: c0 */
    private boolean f27525c0 = false;

    /* JADX INFO: renamed from: d0 */
    private boolean f27526d0 = false;

    /* JADX INFO: renamed from: com.beizi.fusion.x2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements BeiZiInitCallBack {
        public a() {
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void fail(int i, String str) {
            C6749x2.this.m20854a(String.valueOf(10160), 10160);
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void success() {
            C6749x2.this.m25639P0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x2$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6659vd {
        public c() {
        }

        @Override // com.beizi.fusion.InterfaceC6659vd
        public void onAdClicked() {
            Log.d("BeiZis", "showAsnpNativeAd onAdClick()");
            if (C6749x2.this.f27525c0 && C6749x2.this.f23740e != null) {
                C6749x2.this.f23737b.setCallBackStrategyUuid(C6749x2.this.f23740e.getCallBackStrategyUuid());
                C6749x2.this.m20822I0();
            }
            C6749x2.this.m20856a0();
            if (!C6749x2.this.f27525c0 || C6749x2.this.f27526d0) {
                if (C6749x2.this.f23739d != null && C6749x2.this.f23739d.m23277z() != 2) {
                    C6749x2.this.f23739d.m23250b(C6749x2.this.mo20402x());
                }
                C6749x2.this.m20839Z();
                C6749x2.this.m20824J0();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x2$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements InterfaceC6631ud {
        public d() {
        }

        @Override // com.beizi.fusion.InterfaceC6631ud
        /* JADX INFO: renamed from: b */
        public void mo20658b() {
            Log.d("BeiZis", "showAsnpNativeAd onAdShown()");
            C6749x2.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6749x2.this.f27527e0) {
                C6749x2.this.f23737b.setIsCacheAd("1");
                if (C6749x2.this.f27528f0 > 0) {
                    C6749x2.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6749x2.this.f27528f0));
                }
                C6749x2.this.m20822I0();
            }
            if (C6749x2.this.f23739d != null && C6749x2.this.f23739d.m23277z() != 2) {
                C6749x2.this.f23739d.m23256d(C6749x2.this.mo20402x());
                C6749x2.this.m20829M0();
            }
            C6749x2.this.m20876j0();
            C6749x2.this.m20902z0();
            C6749x2.this.m20868e0();
        }

        @Override // com.beizi.fusion.InterfaceC6631ud
        public void onAdClosed() {
            Log.d("BeiZis", "showAsnpNativeAd onAdClosed()");
            if (C6749x2.this.f23739d != null && C6749x2.this.f23739d.m23277z() != 2) {
                C6749x2.this.f23739d.m23243a(C6749x2.this.mo20402x(), C6749x2.this.mo20888r());
            }
            C6749x2.this.m20863c0();
        }

        @Override // com.beizi.fusion.InterfaceC6631ud
        public void onAdShown() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x2$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements InterfaceC6687wd {
        public e() {
        }

        @Override // com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: a */
        public void mo20657a(View view) {
            Log.d("BeiZis", "showAsnpNativeAd renderSuccess()");
            C6749x2.this.f23739d.m23251b(C6749x2.this.mo20402x(), view);
        }

        @Override // com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: f */
        public void mo20661f() {
            Log.d("BeiZis", "showAsnpNativeAd renderFailed()");
            C6749x2.this.f23739d.m23233a(10190);
        }
    }

    public C6749x2(Context context, String str, long j, long j2, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, float f, float f2, AbstractC6426n3 abstractC6426n3) {
        this.f27517U = context;
        this.f27518V = str;
        this.f27519W = j;
        this.f27520X = j2;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        this.f27530h0 = f;
        this.f27531i0 = f2;
        m20810C();
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m25637N0() {
        try {
            AdSpacesBean.UniteControlBean uniteControlBean = this.f27523a0;
            if (uniteControlBean == null) {
                return true;
            }
            int random = uniteControlBean.getRandom();
            long duration = this.f27523a0.getDuration();
            long jLongValue = ((Long) AbstractC6236go.m21583a(this.f27517U, "uniteTime", (Object) 0L)).longValue();
            if (jLongValue > 0 && duration > 0 && System.currentTimeMillis() - jLongValue < duration) {
                if (random < this.f27524b0 && random != 100) {
                    return false;
                }
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public void m25638O0() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", "splashWorkers:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            this.f27529g0.mo22723a(new c());
            this.f27529g0.mo22722a(new d());
            this.f27529g0.mo24127a(new e());
        } else if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public void m25639P0() {
        C6520qd.b bVar = new C6520qd.b();
        bVar.m23976b(this.f27519W);
        float f = this.f27530h0;
        bVar.m23975b(f > 0.0f ? AbstractC6670vo.m25097a(this.f27517U, f) : 0, this.f27531i0 > 0.0f ? AbstractC6670vo.m25097a(this.f27517U, r3) : 0);
        String strM20891t = m20891t();
        if (!TextUtils.isEmpty(strM20891t)) {
            bVar.m20708b(strM20891t);
        }
        Map mapM20873i = m20873i();
        if (mapM20873i != null) {
            bVar.m20706a(mapM20873i);
        }
        bVar.m20705a(m20875j());
        C6341ki c6341ki = new C6341ki(this.f27517U, (C6520qd) bVar.m20707a(this.f23744i));
        this.f27521Y = c6341ki;
        c6341ki.m22576a((InterfaceC6575sd) new b());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        C6620u2.m24708b().m24710a(this.f27517U, this.f23743h, new a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        r6.f27526d0 = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r3.getRate()));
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
        this.f27522Z = "complain_config_" + this.f23744i;
        AdSpacesBean.FilterBean filter = this.f23740e.getFilter();
        if (filter != null) {
            this.f27523a0 = filter.getUniteControl();
        }
        this.f27524b0 = AbstractC6555rl.m24189b(100);
        if (!m25637N0()) {
            m20854a(String.valueOf(10170), 10170);
            return;
        }
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && !callBackStrategy.isEmpty()) {
                this.f27525c0 = true;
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
        } catch (Exception e2) {
            e2.printStackTrace();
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
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f27520X);
        long j = this.f27520X;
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
        InterfaceC6547rd interfaceC6547rd = this.f27529g0;
        if (interfaceC6547rd == null) {
            return false;
        }
        return interfaceC6547rd.mo19427j();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        InterfaceC6547rd interfaceC6547rd = this.f27529g0;
        if (interfaceC6547rd != null) {
            interfaceC6547rd.mo19424b();
            this.f27529g0 = null;
        }
        this.f27521Y = null;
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
        InterfaceC6547rd interfaceC6547rd = this.f27529g0;
        if (interfaceC6547rd == null) {
            return null;
        }
        return m20840a(interfaceC6547rd.mo19425e());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        InterfaceC6547rd interfaceC6547rd = this.f27529g0;
        if (interfaceC6547rd == null) {
            return null;
        }
        return m20857b(interfaceC6547rd.mo19425e());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: r */
    public View mo20888r() {
        InterfaceC6547rd interfaceC6547rd = this.f27529g0;
        if (interfaceC6547rd != null) {
            return interfaceC6547rd.mo24126a();
        }
        return null;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        InterfaceC6462ob interfaceC6462obMo19426f;
        InterfaceC6547rd interfaceC6547rd = this.f27529g0;
        if (interfaceC6547rd == null || (interfaceC6462obMo19426f = interfaceC6547rd.mo19426f()) == null) {
            return null;
        }
        return String.valueOf(interfaceC6462obMo19426f.getECPM());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f27521Y == null) {
            return;
        }
        m20819G0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        String str;
        String str2;
        int i;
        InterfaceC6462ob interfaceC6462obMo19426f;
        Object obj;
        Object obj2;
        Object obj3;
        try {
            if (this.f27521Y == null) {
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
            Map mapM23500a = InterfaceC6462ob.a.m23500a(i, -1, str2, str3, -1);
            InterfaceC6547rd interfaceC6547rd = this.f27529g0;
            if (interfaceC6547rd != null && (interfaceC6462obMo19426f = interfaceC6547rd.mo19426f()) != null) {
                interfaceC6462obMo19426f.mo23498b(mapM23500a);
            }
            m20822I0();
            m20890s0();
        } catch (Exception unused2) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: d */
    public void mo20395d(Map map) {
        int ecpm;
        InterfaceC6462ob interfaceC6462obMo19426f;
        String str;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        try {
            if (this.f27521Y == null) {
                return;
            }
            InterfaceC6547rd interfaceC6547rd = this.f27529g0;
            int i = 0;
            String str3 = null;
            if (interfaceC6547rd != null) {
                interfaceC6462obMo19426f = interfaceC6547rd.mo19426f();
                ecpm = interfaceC6462obMo19426f != null ? interfaceC6462obMo19426f.getECPM() : 0;
            } else {
                ecpm = 0;
                interfaceC6462obMo19426f = null;
            }
            if (map.containsKey("winPrice") && (obj4 = map.get("winPrice")) != null && (obj4 instanceof String)) {
                String str4 = (String) obj4;
                if (!TextUtils.isEmpty(str4)) {
                    this.f23737b.setWinPrice(str4);
                }
            }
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
                str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    this.f23737b.setSecondPrice(str3);
                }
            }
            try {
                if (!TextUtils.isEmpty(str2)) {
                    i = Integer.parseInt(str2);
                }
            } catch (Exception unused) {
            }
            Map mapM23499a = InterfaceC6462ob.a.m23499a(ecpm, i, str, -1);
            if (mapM23499a != null && !TextUtils.isEmpty(str3)) {
                mapM23499a.put("auctionPrice", str3);
            }
            if (interfaceC6462obMo19426f != null) {
                interfaceC6462obMo19426f.mo23497a(mapM23499a);
            }
            m20822I0();
            m20892t0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6575sd {
        public b() {
        }

        @Override // com.beizi.fusion.InterfaceC6575sd
        /* JADX INFO: renamed from: a */
        public void mo24483a(List list) {
            Log.d("BeiZis", "showAsnpNativeAd onAdLoaded()");
            C6749x2.this.f23745j = EnumC6102c2.ADLOAD;
            if (list == null || list.isEmpty()) {
                C6749x2.this.m20854a("3", 3);
                return;
            }
            C6749x2.this.f27529g0 = (InterfaceC6547rd) list.get(0);
            if (C6749x2.this.f27529g0 == null) {
                C6749x2.this.m20854a("3", 3);
                return;
            }
            try {
                if (C6749x2.this.f27529g0.mo19426f() != null) {
                    C6749x2.this.m20841a(r5.getECPM());
                }
                if (C6749x2.this.f27521Y != null) {
                    C6749x2 c6749x2 = C6749x2.this;
                    c6749x2.m20867e(c6749x2.f27521Y.m21183c());
                }
            } catch (Exception unused) {
            }
            C6749x2.this.m20871g0();
            if (C6749x2.this.m20837W()) {
                C6749x2.this.m25638O0();
            } else {
                C6749x2.this.m20808A();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6222ga
        /* JADX INFO: renamed from: a */
        public void mo21478a(int i, String str) {
            Log.d("BeiZis", "showAsnpNativeAd onAdFailedToLoad: " + i);
            try {
                if (C6749x2.this.f27521Y != null) {
                    C6749x2 c6749x2 = C6749x2.this;
                    c6749x2.m20867e(c6749x2.f27521Y.m21183c());
                }
            } catch (Exception unused) {
            }
            C6749x2.this.m20854a(str, i);
        }
    }
}
