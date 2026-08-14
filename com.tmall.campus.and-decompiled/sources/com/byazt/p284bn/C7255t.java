package com.byazt.p284bn;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p364fe.C7765vf;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p562oh.C9291t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bn.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1231, 15})
public class C7255t {

    /* JADX INFO: renamed from: a */
    public PluginValueSet f30448a;

    /* JADX INFO: renamed from: dt */
    public C7765vf f30449dt = new C7765vf(C8157vf.m36867l().m36931xj().sparseArray());

    /* JADX INFO: renamed from: i */
    public Function<SparseArray<Object>, Object> f30450i;

    /* JADX INFO: renamed from: t */
    public PluginValueSet f30451t;

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f30452vf;

    private C7255t(SparseArray<Object> sparseArray) {
        this.f30450i = null;
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        this.f30452vf = pluginValueSetM33673a;
        if (pluginValueSetM33673a != null) {
            this.f30451t = C11189dt.m54923vf(8457, pluginValueSetM33673a);
            PluginValueSet pluginValueSetM54923vf = C11189dt.m54923vf(8475, this.f30452vf);
            this.f30448a = pluginValueSetM54923vf;
            if (pluginValueSetM54923vf != null) {
                this.f30450i = (Function) pluginValueSetM54923vf.objectValue(8311, Function.class);
            }
        }
        m30017em();
    }

    /* JADX INFO: renamed from: em */
    private void m30017em() {
        m30019jr();
        m30016b();
        m30018if();
    }

    /* JADX INFO: renamed from: if */
    private void m30018if() {
        C8651a.m39999a("---------  sdk 聚合信息 start ----");
        C8651a.m39999a("getHttps：" + m30032fj());
        C8651a.m39999a("getWxAppId：" + m30051po());
        C8651a.m39999a("getPublisherDid：" + m30024ab());
        C8651a.m39999a("isOpenAdnTest：" + m30046mp());
        C8651a.m39999a("getMediationConfigUserInfoForSegment：" + m30031f());
        C8651a.m39999a("getLocalExtra：" + m30043m());
        C8651a.m39999a("getCustomLocalConfig：" + m30040k());
        C8651a.m39999a("getOpensdkVer：" + m30025bp());
        C8651a.m39999a("isWxInstalled：" + m30048oi());
        C8651a.m39999a("isSupportH265：" + m30056sh());
        C8651a.m39999a("isSupportSplashZoomout：" + m30065yq());
        C8651a.m39999a("---------  sdk 聚合信息 end ----");
    }

    /* JADX INFO: renamed from: jr */
    private void m30019jr() {
        C8651a.m39999a("---------  sdk 初始化信息 start ----");
        C8651a.m39999a("isDebug：" + m30054r());
        C8651a.m39999a("getClassName：" + m30060vf());
        C8651a.m39999a("getAppId：" + m30022a());
        C8651a.m39999a("getAppName：" + m30057t());
        C8651a.m39999a("getADNName：" + m30029dt());
        C8651a.m39999a("getAppKey：" + m30037i());
        C8651a.m39999a("getInitCallback：" + m30061w());
        C8651a.m39999a("getAgeGroup：" + m30066yz());
        C8651a.m39999a("isCustom：" + m30044mg());
        C8651a.m39999a("getCustomInitMap：" + m30035gn());
        C8651a.m39999a("getCustomGMConfiguration：" + m30047n());
        C8651a.m39999a("getGromoreVersion：" + m30055s());
        C8651a.m39999a("getMap：" + m30063xj());
        C8651a.m39999a("---------  sdk 初始化信息 end ----");
    }

    /* JADX INFO: renamed from: b */
    private void m30016b() {
        C8651a.m39999a("---------  sdk 隐私设置 start ----");
        C8651a.m39999a("isCanUseLocation：" + m30034g());
        InterfaceC7254dt interfaceC7254dtM30042lg = m30042lg();
        C8651a.m39999a("getLocation：".concat(String.valueOf(interfaceC7254dtM30042lg)));
        if (interfaceC7254dtM30042lg != null) {
            C8651a.m39999a("getLocation getLatitude：" + interfaceC7254dtM30042lg.mo30015vf());
            C8651a.m39999a("getLocation getLongitude：" + interfaceC7254dtM30042lg.mo30014a());
        }
        C8651a.m39999a("appList：" + m30067z());
        C8651a.m39999a("isCanUsePhoneState：" + m30064y());
        C8651a.m39999a("isLimitPersonalAds：" + m30045mj());
        C8651a.m39999a("getDevImei：" + m30038jq());
        C8651a.m39999a("isCanUseWifiState：" + m30052pw());
        C8651a.m39999a("getMacAddress：" + m30050p());
        C8651a.m39999a("userPrivacyConfig：" + m30030e());
        C8651a.m39999a("isCanUseWriteExternal：" + m30033fo());
        C8651a.m39999a("isCanUseAndroidId：" + m30039ju());
        C8651a.m39999a("getAndroidId：" + m30026c());
        List<String> listM30058td = m30058td();
        C8651a.m39999a("getAppList：".concat(String.valueOf(listM30058td)));
        if (listM30058td != null) {
            Iterator<String> it = listM30058td.iterator();
            while (it.hasNext()) {
                C8651a.m39999a("getAppList item: ".concat(String.valueOf(it.next())));
            }
        }
        List<String> listM30059tn = m30059tn();
        C8651a.m39999a("getDevImeis：".concat(String.valueOf(listM30059tn)));
        if (listM30059tn != null) {
            Iterator<String> it2 = listM30059tn.iterator();
            while (it2.hasNext()) {
                C8651a.m39999a("getDevImeis item: ".concat(String.valueOf(it2.next())));
            }
        }
        C8651a.m39999a("getDevOaid：" + m30027cp());
        C8651a.m39999a("isCanUseOaid：" + m30049ot());
        C8651a.m39999a("isCanUseMacAddress：" + m30041l());
        C8651a.m39999a("isProgrammaticRecommend：" + m30036h());
        C8651a.m39999a("---------  sdk 隐私设置 end ----");
    }

    /* JADX INFO: renamed from: vf */
    public static C7255t m30021vf(SparseArray<Object> sparseArray) {
        return new C7255t(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void m30023a(SparseArray<Object> sparseArray) {
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        this.f30448a = pluginValueSetM33673a;
        if (pluginValueSetM33673a != null) {
            this.f30450i = (Function) pluginValueSetM33673a.objectValue(8311, Function.class);
        }
        m30016b();
    }

    /* JADX INFO: renamed from: o */
    private boolean m30020o() {
        PluginValueSet pluginValueSet = this.f30452vf;
        return (pluginValueSet == null || pluginValueSet.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public String m30060vf() {
        return m30020o() ? this.f30452vf.stringValue(AVMDLDataLoader.KeyIsLiveMobileUploadAllow) : "";
    }

    /* JADX INFO: renamed from: a */
    public String m30022a() {
        if (m30020o()) {
            return this.f30452vf.stringValue(3);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public String m30057t() {
        return m30020o() ? this.f30452vf.stringValue(8) : "";
    }

    /* JADX INFO: renamed from: dt */
    public String m30029dt() {
        return m30020o() ? this.f30452vf.stringValue(8003) : "";
    }

    /* JADX INFO: renamed from: i */
    public String m30037i() {
        return m30020o() ? this.f30452vf.stringValue(AVMDLDataLoader.KeyIsLiveWatchDurationThreshold) : "";
    }

    /* JADX INFO: renamed from: w */
    public Function<SparseArray<Object>, Object> m30061w() {
        if (m30020o()) {
            return (Function) this.f30452vf.objectValue(JosStatusCodes.RNT_CODE_NETWORK_ERROR, Function.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m30045mj() {
        PluginValueSet pluginValueSetM43897a;
        Function<SparseArray<Object>, Object> function = this.f30450i;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return false;
        }
        return pluginValueSetM43897a.booleanValue(8027);
    }

    /* JADX INFO: renamed from: y */
    public boolean m30064y() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8023);
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public boolean m30034g() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8024);
        }
        return true;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m30033fo() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8025);
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public boolean m30067z() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8026);
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public boolean m30041l() {
        return m30052pw();
    }

    /* JADX INFO: renamed from: ju */
    public boolean m30039ju() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8479);
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public boolean m30036h() {
        PluginValueSet pluginValueSetM43897a;
        Function<SparseArray<Object>, Object> function = this.f30450i;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return true;
        }
        return pluginValueSetM43897a.booleanValue(8028);
    }

    /* JADX INFO: renamed from: lg */
    public InterfaceC7254dt m30042lg() {
        if (m30053qa() == -1.0d || m30053qa() == -1.0d) {
            return null;
        }
        return new InterfaceC7254dt() { // from class: com.byazt.bn.t.1
            @Override // com.byazt.p284bn.InterfaceC7254dt
            /* JADX INFO: renamed from: vf */
            public double mo30015vf() {
                return C7255t.this.m30053qa();
            }

            @Override // com.byazt.p284bn.InterfaceC7254dt
            /* JADX INFO: renamed from: a */
            public double mo30014a() {
                return C7255t.this.m30028cz();
            }
        };
    }

    /* JADX INFO: renamed from: qa */
    public double m30053qa() {
        Function function;
        PluginValueSet pluginValueSetM43897a;
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet == null || (function = (Function) pluginValueSet.objectValue(8312, Function.class)) == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return -1.0d;
        }
        return pluginValueSetM43897a.doubleValue(8481);
    }

    /* JADX INFO: renamed from: cz */
    public double m30028cz() {
        Function function;
        PluginValueSet pluginValueSetM43897a;
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet == null || (function = (Function) pluginValueSet.objectValue(8312, Function.class)) == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return -1.0d;
        }
        return pluginValueSetM43897a.doubleValue(8482);
    }

    /* JADX INFO: renamed from: jq */
    public String m30038jq() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.stringValue(8484);
        }
        return "";
    }

    /* JADX INFO: renamed from: tn */
    public List<String> m30059tn() {
        PluginValueSet pluginValueSetM43897a;
        Function<SparseArray<Object>, Object> function = this.f30450i;
        if (function != null && (pluginValueSetM43897a = C9291t.m43897a(function)) != null) {
            return (List) pluginValueSetM43897a.objectValue(8477, List.class);
        }
        return new LinkedList();
    }

    /* JADX INFO: renamed from: c */
    public String m30026c() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.stringValue(8485);
        }
        return "";
    }

    /* JADX INFO: renamed from: ot */
    public boolean m30049ot() {
        PluginValueSet pluginValueSetM43897a;
        Function<SparseArray<Object>, Object> function = this.f30450i;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return true;
        }
        return pluginValueSetM43897a.booleanValue(8478);
    }

    /* JADX INFO: renamed from: cp */
    public String m30027cp() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.stringValue(8486);
        }
        return "";
    }

    /* JADX INFO: renamed from: p */
    public String m30050p() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.stringValue(8487);
        }
        return "";
    }

    /* JADX INFO: renamed from: e */
    public Map<String, Object> m30030e() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return (Map) pluginValueSet.objectValue(8554, Map.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: pw */
    public boolean m30052pw() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8480);
        }
        return true;
    }

    /* JADX INFO: renamed from: ww */
    public boolean m30062ww() {
        PluginValueSet pluginValueSet = this.f30448a;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8549);
        }
        return true;
    }

    /* JADX INFO: renamed from: td */
    public List<String> m30058td() {
        PluginValueSet pluginValueSetM43897a;
        Function<SparseArray<Object>, Object> function = this.f30450i;
        if (function != null && (pluginValueSetM43897a = C9291t.m43897a(function)) != null) {
            return (List) pluginValueSetM43897a.objectValue(8476, List.class);
        }
        return new LinkedList();
    }

    /* JADX INFO: renamed from: yz */
    public int m30066yz() {
        return this.f30449dt.m34172ju();
    }

    /* JADX INFO: renamed from: mg */
    public boolean m30044mg() {
        if (m30020o()) {
            return this.f30452vf.booleanValue(8098);
        }
        return false;
    }

    /* JADX INFO: renamed from: gn */
    public Map m30035gn() {
        if (m30020o()) {
            return (Map) this.f30452vf.objectValue(8400, Map.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public Function<SparseArray<Object>, Object> m30047n() {
        if (m30020o()) {
            return (Function) this.f30452vf.objectValue(8401, Function.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public boolean m30054r() {
        PluginValueSet pluginValueSet = this.f30452vf;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(1);
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public String m30055s() {
        PluginValueSet pluginValueSet = this.f30452vf;
        if (pluginValueSet != null) {
            return pluginValueSet.stringValue(8411);
        }
        return "";
    }

    /* JADX INFO: renamed from: xj */
    public Map m30063xj() {
        PluginValueSet pluginValueSet = this.f30452vf;
        if (pluginValueSet != null) {
            return (Map) pluginValueSet.objectValue(8425, Map.class);
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: fj */
    public boolean m30032fj() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8458);
        }
        return false;
    }

    /* JADX INFO: renamed from: po */
    public String m30051po() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return pluginValueSet.stringValue(8459);
        }
        return "";
    }

    /* JADX INFO: renamed from: ab */
    public String m30024ab() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return pluginValueSet.stringValue(8460);
        }
        return "";
    }

    /* JADX INFO: renamed from: mp */
    public boolean m30046mp() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8461);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Function<SparseArray<Object>, Object> m30031f() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return (Function) pluginValueSet.objectValue(8310, Function.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public Map m30043m() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return (Map) pluginValueSet.objectValue(8462, Map.class);
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: k */
    public JSONObject m30040k() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return (JSONObject) pluginValueSet.objectValue(8463, JSONObject.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: bp */
    public String m30025bp() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return pluginValueSet.stringValue(8464);
        }
        return "";
    }

    /* JADX INFO: renamed from: oi */
    public boolean m30048oi() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8465);
        }
        return false;
    }

    /* JADX INFO: renamed from: sh */
    public boolean m30056sh() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8466);
        }
        return false;
    }

    /* JADX INFO: renamed from: yq */
    public boolean m30065yq() {
        PluginValueSet pluginValueSet = this.f30451t;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8467);
        }
        return false;
    }
}
