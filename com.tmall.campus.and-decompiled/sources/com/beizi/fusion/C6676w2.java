package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.beizi.fusion.C6087bf;
import com.beizi.fusion.InterfaceC6170ef;
import com.beizi.fusion.InterfaceC6462ob;
import com.beizi.fusion.asnp.adn.p237ad.publish.p244ad.unified.view.ASNPUnifiedExpressContainer;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.UnifiedAdDownloadAppInfo;
import com.beizi.p235ad.internal.activity.DownloadAppInfoActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.w2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6676w2 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: U */
    private Context f26917U;

    /* JADX INFO: renamed from: V */
    private String f26918V;

    /* JADX INFO: renamed from: W */
    private long f26919W;

    /* JADX INFO: renamed from: X */
    private long f26920X;

    /* JADX INFO: renamed from: Y */
    private C6348kp f26921Y;

    /* JADX INFO: renamed from: a0 */
    private AdSpacesBean.UniteControlBean f26923a0;

    /* JADX INFO: renamed from: b0 */
    private int f26924b0;

    /* JADX INFO: renamed from: e0 */
    private boolean f26927e0;

    /* JADX INFO: renamed from: f0 */
    private long f26928f0;

    /* JADX INFO: renamed from: g0 */
    private InterfaceC6115cf f26929g0;

    /* JADX INFO: renamed from: h0 */
    private NativeUnifiedAdResponse f26930h0;

    /* JADX INFO: renamed from: i0 */
    protected FrameLayout f26931i0;

    /* JADX INFO: renamed from: Z */
    protected String f26922Z = null;

    /* JADX INFO: renamed from: c0 */
    private boolean f26925c0 = false;

    /* JADX INFO: renamed from: d0 */
    private boolean f26926d0 = false;

    /* JADX INFO: renamed from: com.beizi.fusion.w2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements BeiZiInitCallBack {
        public a() {
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void fail(int i, String str) {
            C6676w2.this.m20854a(String.valueOf(10160), 10160);
        }

        @Override // com.beizi.fusion.BeiZiInitCallBack
        public void success() {
            C6676w2.this.m25153P0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.w2$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements NativeUnifiedAdResponse {

        /* JADX INFO: renamed from: com.beizi.fusion.w2$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6631ud {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6631ud
            /* JADX INFO: renamed from: b */
            public void mo20658b() {
                Log.d("BeiZis", "showAsnpNativeUnifiedAd onAdShown()");
                C6676w2.this.f23745j = EnumC6102c2.ADSHOW;
                if (C6676w2.this.f26927e0) {
                    C6676w2.this.f23737b.setIsCacheAd("1");
                    if (C6676w2.this.f26928f0 > 0) {
                        C6676w2.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6676w2.this.f26928f0));
                    }
                    C6676w2.this.m20822I0();
                }
                if (C6676w2.this.f23739d != null && C6676w2.this.f23739d.m23277z() != 2) {
                    C6676w2.this.f23739d.m23256d(C6676w2.this.mo20402x());
                    C6676w2.this.m20829M0();
                }
                C6676w2.this.m20876j0();
                C6676w2.this.m20902z0();
                C6676w2.this.m20868e0();
            }

            @Override // com.beizi.fusion.InterfaceC6631ud
            public void onAdClosed() {
                Log.d("BeiZis", "showAsnpNativeUnifiedAd onAdClosed()");
                if (C6676w2.this.f23739d != null && C6676w2.this.f23739d.m23277z() != 2) {
                    C6676w2.this.f23739d.m23243a(C6676w2.this.mo20402x(), C6676w2.this.f26931i0);
                }
                C6676w2.this.m20863c0();
            }

            @Override // com.beizi.fusion.InterfaceC6631ud
            public void onAdShown() {
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.w2$c$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements InterfaceC6659vd {
            public b() {
            }

            @Override // com.beizi.fusion.InterfaceC6659vd
            public void onAdClicked() {
                Log.d("BeiZis", "showAsnpNativeUnifiedAd onAdClick()");
                if (C6676w2.this.f26925c0 && C6676w2.this.f23740e != null) {
                    C6676w2.this.f23737b.setCallBackStrategyUuid(C6676w2.this.f23740e.getCallBackStrategyUuid());
                    C6676w2.this.m20822I0();
                }
                C6676w2.this.m20856a0();
                if (!C6676w2.this.f26925c0 || C6676w2.this.f26926d0) {
                    if (C6676w2.this.f23739d != null && C6676w2.this.f23739d.m23277z() != 2) {
                        C6676w2.this.f23739d.m23250b(C6676w2.this.mo20402x());
                    }
                    C6676w2.this.m20839Z();
                    C6676w2.this.m20824J0();
                }
            }
        }

        public c() {
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getActionText() {
            if (C6676w2.this.f26929g0 != null) {
                return C6676w2.this.f26929g0.mo20446g();
            }
            return null;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getAdLogoUrl() {
            if (C6676w2.this.f26929g0 != null) {
                return C6676w2.this.f26929g0.getAdLogoUrl();
            }
            return null;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getDescription() {
            if (C6676w2.this.f26929g0 != null) {
                return C6676w2.this.f26929g0.getDesc();
            }
            return null;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public UnifiedAdDownloadAppInfo getDownloadAppInfo() {
            InterfaceC6170ef interfaceC6170efMo20445d;
            try {
                if (C6676w2.this.f26929g0 == null || (interfaceC6170efMo20445d = C6676w2.this.f26929g0.mo20445d()) == null) {
                    return null;
                }
                UnifiedAdDownloadAppInfo unifiedAdDownloadAppInfo = new UnifiedAdDownloadAppInfo();
                unifiedAdDownloadAppInfo.setAppName(interfaceC6170efMo20445d.getName());
                unifiedAdDownloadAppInfo.setAppVersion(interfaceC6170efMo20445d.mo21053c());
                unifiedAdDownloadAppInfo.setAppDeveloper(interfaceC6170efMo20445d.mo21055e());
                String strMo21052b = interfaceC6170efMo20445d.mo21052b();
                if (TextUtils.isEmpty(strMo21052b)) {
                    List<InterfaceC6170ef.a> listMo21051a = interfaceC6170efMo20445d.mo21051a();
                    if (listMo21051a != null && !listMo21051a.isEmpty()) {
                        HashMap map = new HashMap();
                        for (InterfaceC6170ef.a aVar : listMo21051a) {
                            if (aVar != null) {
                                map.put(aVar.getTitle(), aVar.mo21057a());
                            }
                        }
                        unifiedAdDownloadAppInfo.setAppPermission(map.toString());
                    }
                } else {
                    unifiedAdDownloadAppInfo.setAppPermission(strMo21052b);
                }
                String strMo21056f = interfaceC6170efMo20445d.mo21056f();
                if (!TextUtils.isEmpty(strMo21056f)) {
                    unifiedAdDownloadAppInfo.setAppPrivacy(strMo21056f);
                }
                unifiedAdDownloadAppInfo.setAppIntro(interfaceC6170efMo20445d.mo21054d());
                return null;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public int getECPM() {
            String strMo20401s = C6676w2.this.mo20401s();
            if (strMo20401s == null) {
                return -1;
            }
            try {
                return Integer.parseInt(strMo20401s);
            } catch (Exception unused) {
                return -1;
            }
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getIconUrl() {
            if (C6676w2.this.f26929g0 != null) {
                return C6676w2.this.f26929g0.getIconUrl();
            }
            return null;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getImageUrl() {
            if (C6676w2.this.f26929g0 != null) {
                return C6676w2.this.f26929g0.mo20447h();
            }
            return null;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public List getImgList() {
            if (C6676w2.this.f26929g0 != null) {
                return C6676w2.this.f26929g0.mo20444c();
            }
            return null;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public int getMaterialType() {
            if (C6676w2.this.f26929g0 == null) {
                return 0;
            }
            int iOrdinal = C6676w2.this.f26929g0.mo20448i().ordinal();
            return (iOrdinal == 0 || iOrdinal == 1) ? 1 : 0;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getTitle() {
            if (C6676w2.this.f26929g0 != null) {
                return C6676w2.this.f26929g0.getTitle();
            }
            return null;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public View getVideoView() {
            return null;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public ViewGroup getViewContainer() {
            return C6676w2.this.f26931i0;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public boolean isVideo() {
            return false;
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public void registerDownloadAppInfoClickEvent(View view) {
            C6676w2.this.m25191a(view);
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public void registerViewForInteraction(List list) {
            try {
                if (C6676w2.this.f26917U != null) {
                    C6676w2 c6676w2 = C6676w2.this;
                    if (c6676w2.f26931i0 != null && c6676w2.f26929g0 != null && (C6676w2.this.f26917U instanceof Activity)) {
                        ASNPUnifiedExpressContainer aSNPUnifiedExpressContainer = new ASNPUnifiedExpressContainer(C6676w2.this.f26917U);
                        C6676w2 c6676w22 = C6676w2.this;
                        c6676w22.m25157a(c6676w22.f26931i0, aSNPUnifiedExpressContainer);
                        C6676w2.this.f26929g0.mo22722a(new a());
                        C6676w2.this.f26929g0.mo22723a(new b());
                        C6676w2.this.f26929g0.mo20443a((Activity) C6676w2.this.f26917U, aSNPUnifiedExpressContainer, list);
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.w2$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC6170ef interfaceC6170efMo20445d;
            try {
                if (C6676w2.this.f26917U == null || C6676w2.this.f26929g0 == null || (interfaceC6170efMo20445d = C6676w2.this.f26929g0.mo20445d()) == null) {
                    return;
                }
                String name = interfaceC6170efMo20445d.getName();
                String string = "";
                String strMo21052b = interfaceC6170efMo20445d.mo21052b();
                if (TextUtils.isEmpty(strMo21052b)) {
                    List<InterfaceC6170ef.a> listMo21051a = interfaceC6170efMo20445d.mo21051a();
                    if (listMo21051a != null && !listMo21051a.isEmpty()) {
                        HashMap map = new HashMap();
                        for (InterfaceC6170ef.a aVar : listMo21051a) {
                            if (aVar != null) {
                                map.put(aVar.getTitle(), aVar.mo21057a());
                            }
                        }
                        string = map.toString();
                    }
                } else {
                    string = strMo21052b;
                }
                String strMo21056f = interfaceC6170efMo20445d.mo21056f();
                String strMo21054d = interfaceC6170efMo20445d.mo21054d();
                Intent intent = new Intent(C6676w2.this.f26917U, (Class<?>) DownloadAppInfoActivity.class);
                intent.putExtra("title_content_key", name);
                intent.putExtra("privacy_content_key", strMo21056f);
                intent.putExtra("permission_content_key", string);
                intent.putExtra("intro_content_key", strMo21054d);
                intent.setFlags(268435456);
                C6676w2.this.f26917U.startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C6676w2(Context context, String str, long j, long j2, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3) {
        this.f26917U = context;
        this.f26918V = str;
        this.f26919W = j;
        this.f26920X = j2;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        m20810C();
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m25151N0() {
        try {
            AdSpacesBean.UniteControlBean uniteControlBean = this.f26923a0;
            if (uniteControlBean == null) {
                return true;
            }
            int random = uniteControlBean.getRandom();
            long duration = this.f26923a0.getDuration();
            long jLongValue = ((Long) AbstractC6236go.m21583a(this.f26917U, "uniteTime", (Object) 0L)).longValue();
            if (jLongValue > 0 && duration > 0 && System.currentTimeMillis() - jLongValue < duration) {
                if (random < this.f26924b0 && random != 100) {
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
    public void m25152O0() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", "splashWorkers:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            m25154Q0();
            this.f23739d.m23251b(mo20402x(), (View) null);
        } else if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public void m25153P0() {
        C6087bf.a aVar = new C6087bf.a();
        aVar.m20705a(m20875j());
        aVar.m20138b(this.f26919W);
        String strM20891t = m20891t();
        if (!TextUtils.isEmpty(strM20891t)) {
            aVar.m20708b(strM20891t);
        }
        Map mapM20873i = m20873i();
        if (mapM20873i != null) {
            aVar.m20706a(mapM20873i);
        }
        C6348kp c6348kp = new C6348kp(this.f26917U, (C6087bf) aVar.m20707a(this.f23744i));
        this.f26921Y = c6348kp;
        c6348kp.m22619a((InterfaceC6143df) new b());
    }

    /* JADX INFO: renamed from: Q0 */
    private void m25154Q0() {
        try {
            this.f26931i0 = new FrameLayout(this.f26917U);
            this.f26930h0 = new c();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        C6620u2.m24708b().m24710a(this.f26917U, this.f23743h, new a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        r6.f26926d0 = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r3.getRate()));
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
        this.f26922Z = "complain_config_" + this.f23744i;
        AdSpacesBean.FilterBean filter = this.f23740e.getFilter();
        if (filter != null) {
            this.f26923a0 = filter.getUniteControl();
        }
        this.f26924b0 = AbstractC6555rl.m24189b(100);
        if (!m25151N0()) {
            m20854a(String.valueOf(10170), 10170);
            return;
        }
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && callBackStrategy.size() > 0) {
                this.f26925c0 = true;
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
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f26920X);
        long j = this.f26920X;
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
        InterfaceC6115cf interfaceC6115cf = this.f26929g0;
        if (interfaceC6115cf == null) {
            return false;
        }
        return interfaceC6115cf.mo19427j();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        InterfaceC6115cf interfaceC6115cf = this.f26929g0;
        if (interfaceC6115cf != null) {
            interfaceC6115cf.mo19424b();
            this.f26929g0 = null;
        }
        this.f26921Y = null;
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
        InterfaceC6115cf interfaceC6115cf = this.f26929g0;
        if (interfaceC6115cf == null) {
            return null;
        }
        return m20840a(interfaceC6115cf.mo19425e());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        InterfaceC6115cf interfaceC6115cf = this.f26929g0;
        if (interfaceC6115cf == null) {
            return null;
        }
        return m20857b(interfaceC6115cf.mo19425e());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: q */
    public NativeUnifiedAdResponse mo20886q() {
        return this.f26930h0;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        InterfaceC6462ob interfaceC6462obMo19426f;
        InterfaceC6115cf interfaceC6115cf = this.f26929g0;
        if (interfaceC6115cf == null || (interfaceC6462obMo19426f = interfaceC6115cf.mo19426f()) == null) {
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
        if (!m20826L() || this.f26921Y == null) {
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
            if (this.f26921Y == null) {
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
            InterfaceC6115cf interfaceC6115cf = this.f26929g0;
            if (interfaceC6115cf != null && (interfaceC6462obMo19426f = interfaceC6115cf.mo19426f()) != null) {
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
            if (this.f26921Y == null) {
                return;
            }
            InterfaceC6115cf interfaceC6115cf = this.f26929g0;
            int i = 0;
            String str3 = null;
            if (interfaceC6115cf != null) {
                interfaceC6462obMo19426f = interfaceC6115cf.mo19426f();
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25191a(View view) {
        if (view == null) {
            return;
        }
        try {
            view.setOnClickListener(new d());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25157a(FrameLayout frameLayout, ViewGroup viewGroup) {
        if (frameLayout == null || viewGroup == null) {
            return;
        }
        try {
            int childCount = frameLayout.getChildCount();
            if (childCount <= 0) {
                return;
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = frameLayout.getChildAt(i);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                frameLayout.removeView(childAt);
                viewGroup.addView(childAt, layoutParams);
            }
            frameLayout.addView(viewGroup, new FrameLayout.LayoutParams(-1, -1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.w2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6143df {
        public b() {
        }

        @Override // com.beizi.fusion.InterfaceC6143df
        /* JADX INFO: renamed from: a */
        public void mo20711a(List list) {
            Log.d("BeiZis", "showAsnpNativeUnifiedAd onAdLoaded()");
            C6676w2.this.f23745j = EnumC6102c2.ADLOAD;
            if (list == null || list.isEmpty()) {
                C6676w2.this.m20854a("3", 3);
                return;
            }
            C6676w2.this.f26929g0 = (InterfaceC6115cf) list.get(0);
            if (C6676w2.this.f26929g0 == null) {
                C6676w2.this.m20854a("3", 3);
                return;
            }
            try {
                if (C6676w2.this.f26929g0.mo19426f() != null) {
                    C6676w2.this.m20841a(r5.getECPM());
                }
                if (C6676w2.this.f26921Y != null) {
                    C6676w2 c6676w2 = C6676w2.this;
                    c6676w2.m20867e(c6676w2.f26921Y.m21183c());
                }
            } catch (Exception unused) {
            }
            C6676w2.this.m20871g0();
            if (C6676w2.this.m20837W()) {
                C6676w2.this.m25152O0();
            } else {
                C6676w2.this.m20808A();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6222ga
        /* JADX INFO: renamed from: a */
        public void mo21478a(int i, String str) {
            Log.d("BeiZis", "showAsnpNativeUnifiedAd onAdFailedToLoad: " + i);
            try {
                if (C6676w2.this.f26921Y != null) {
                    C6676w2 c6676w2 = C6676w2.this;
                    c6676w2.m20867e(c6676w2.f26921Y.m21183c());
                }
            } catch (Exception unused) {
            }
            C6676w2.this.m20854a(str, i);
        }
    }
}
