package com.byazt.p668sz;

import android.util.Pair;
import android.util.SparseArray;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p795yr.C10954vf;
import com.byazt.vog.C10349dt;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.dinamicx.DXError;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sz.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 893, 63})
public class C10076a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public Function<SparseArray<Object>, Object> f45508a;

    /* JADX INFO: renamed from: vf */
    public final Map<String, Supplier<?>> f45509vf;

    /* JADX INFO: renamed from: com.byazt.sz.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 893, 108})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C10076a f45510vf = new C10076a();
    }

    private C10076a() {
        HashMap map = new HashMap();
        this.f45509vf = map;
        map.put("PluginInitConfig.isCanUseLocation", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49094yq();
            }
        });
        map.put("PluginInitConfig.isCanUsePhoneState", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda11
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49084sh();
            }
        });
        map.put("PluginInitConfig.isCanUseWriteExternal", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda22
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49076oi();
            }
        });
        map.put("PluginInitConfig.appList", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda33
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49053bp();
            }
        });
        map.put("PluginInitConfig.isCanUseMacAddress", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda39
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49068k();
            }
        });
        map.put("PluginInitConfig.isCanUseAndroidId", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda40
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49071m();
            }
        });
        map.put("PluginInitConfig.isProgrammaticRecommend", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda41
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49059f();
            }
        });
        map.put("PluginInitConfig.getDevImei", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda42
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49074mp();
            }
        });
        map.put("PluginInitConfig.getDevImeis", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda43
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49052ab();
            }
        });
        map.put("PluginInitConfig.getAndroidId", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda44
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49079po();
            }
        });
        map.put("PluginInitConfig.isCanUseOaid", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda1
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49060fj();
            }
        });
        map.put("PluginInitConfig.getDevOaid", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda2
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49092xj();
            }
        });
        map.put("PluginInitConfig.getMacAddress", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda3
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49083s();
            }
        });
        map.put("PluginInitConfig.isCanUseWifiState", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda4
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49082r();
            }
        });
        map.put("PluginInitConfig.getAppList", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda5
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49075n();
            }
        });
        map.put("PluginInitConfig.getAgeGroup", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda6
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49063gn();
            }
        });
        map.put("PluginInitConfig.isCustom", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda7
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49072mg();
            }
        });
        map.put("PluginInitConfig.isLimitPersonalAds", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda8
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49095yz();
            }
        });
        map.put("PluginInitConfig.getLatitude", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda9
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49086td();
            }
        });
        map.put("PluginInitConfig.getLongitude", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda10
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49091ww();
            }
        });
        map.put("PluginInitConfig.isWxInstalled", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda12
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49080pw();
            }
        });
        map.put("PluginInitConfig.isSupportH265", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda13
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49058e();
            }
        });
        map.put("PluginInitConfig.isSupportSplashZoomout", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda14
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49078p();
            }
        });
        map.put("PluginInitConfig.getAppId", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda15
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49055cp();
            }
        });
        map.put("PluginInitConfig.getAppName", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda16
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49077ot();
            }
        });
        map.put("PluginInitConfig.getLocalExtra", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda17
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49054c();
            }
        });
        map.put("PluginInitConfig.getHttps", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda18
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49087tn();
            }
        });
        map.put("PluginInitConfig.getCustomLocalConfig", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda19
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49066jq();
            }
        });
        map.put("PluginInitConfig.getOpensdkVer", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda20
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49056cz();
            }
        });
        map.put("PluginInitConfig.getWxAppId", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda21
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49081qa();
            }
        });
        map.put("PluginInitConfig.getPublisherDid", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda23
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49070lg();
            }
        });
        map.put("PluginInitConfig.isOpenAdnTest", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda24
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49064h();
            }
        });
        map.put("PluginInitConfig.getMediationConfigUserInfoForSegment", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda25
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49067ju();
            }
        });
        map.put("PluginInitConfig.isCanUsePermissionRecordAudio", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda26
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49069l();
            }
        });
        map.put("GMConfigUserInfoForSegment.getUserId", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda27
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49096z();
            }
        });
        map.put("GMConfigUserInfoForSegment.getChannel", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda28
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49061fo();
            }
        });
        map.put("GMConfigUserInfoForSegment.getSubChannel", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda29
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49062g();
            }
        });
        map.put("GMConfigUserInfoForSegment.getAge", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda30
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49093y();
            }
        });
        map.put("GMConfigUserInfoForSegment.getGender", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda31
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49073mj();
            }
        });
        map.put("GMConfigUserInfoForSegment.getUserValueGroup", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda32
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49090w();
            }
        });
        map.put("GMConfigUserInfoForSegment.getCustomInfos", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda34
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49065i();
            }
        });
        map.put("AdCacheManager.clearCache", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda35
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49057dt();
            }
        });
        map.put("TTSdkSettings.getIsLimitPersonalAds", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda36
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49085t();
            }
        });
        map.put("TTSdkSettings.getIsLimitProgrammaticRecommend", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda37
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49051a();
            }
        });
        map.put("TTSdkSettings.getEtag", new Supplier() { // from class: com.byazt.sz.a$$ExternalSyntheticLambda38
            @Override // java.util.function.Supplier
            public final Object get() {
                return C10076a.m49088vf();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: yq */
    public static /* synthetic */ Object m49094yq() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30034g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sh */
    public static /* synthetic */ Object m49084sh() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30064y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: oi */
    public static /* synthetic */ Object m49076oi() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30033fo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bp */
    public static /* synthetic */ Object m49053bp() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30067z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Object m49068k() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30041l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m49071m() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30039ju());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m49059f() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30036h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mp */
    public static /* synthetic */ Object m49074mp() {
        return C8157vf.m36867l().m36869a().m30038jq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ab */
    public static /* synthetic */ Object m49052ab() {
        return C8157vf.m36867l().m36869a().m30059tn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: po */
    public static /* synthetic */ Object m49079po() {
        return C8157vf.m36867l().m36869a().m30026c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fj */
    public static /* synthetic */ Object m49060fj() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30049ot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: xj */
    public static /* synthetic */ Object m49092xj() {
        return C8157vf.m36867l().m36869a().m30027cp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ Object m49083s() {
        return C8157vf.m36867l().m36869a().m30050p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ Object m49082r() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30052pw());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Object m49075n() {
        return C8157vf.m36867l().m36869a().m30058td();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gn */
    public static /* synthetic */ Object m49063gn() {
        return Integer.valueOf(C8157vf.m36867l().m36869a().m30066yz());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mg */
    public static /* synthetic */ Object m49072mg() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30044mg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: yz */
    public static /* synthetic */ Object m49095yz() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30045mj());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: td */
    public static /* synthetic */ Object m49086td() {
        return Double.valueOf(C8157vf.m36867l().m36869a().m30053qa());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ww */
    public static /* synthetic */ Object m49091ww() {
        return Double.valueOf(C8157vf.m36867l().m36869a().m30028cz());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: pw */
    public static /* synthetic */ Object m49080pw() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30048oi());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m49058e() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30056sh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Object m49078p() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30065yq());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cp */
    public static /* synthetic */ Object m49055cp() {
        return C8157vf.m36867l().m36869a().m30022a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ot */
    public static /* synthetic */ Object m49077ot() {
        return C8157vf.m36867l().m36869a().m30057t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m49054c() {
        return C8157vf.m36867l().m36869a().m30043m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tn */
    public static /* synthetic */ Object m49087tn() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30032fj());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public static /* synthetic */ Object m49066jq() {
        return C8157vf.m36867l().m36869a().m30040k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public static /* synthetic */ Object m49056cz() {
        return C8157vf.m36867l().m36869a().m30025bp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qa */
    public static /* synthetic */ Object m49081qa() {
        return C8157vf.m36867l().m36869a().m30051po();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public static /* synthetic */ Object m49070lg() {
        return C8157vf.m36867l().m36869a().m30024ab();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m49064h() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30046mp());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ju */
    public static /* synthetic */ Object m49067ju() {
        return C8157vf.m36867l().m36869a().m30031f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object m49069l() {
        return Boolean.valueOf(C8157vf.m36867l().m36869a().m30062ww());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static /* synthetic */ Object m49096z() {
        return C8157vf.m36867l().m36899ot().m49634a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fo */
    public static /* synthetic */ Object m49061fo() {
        return C8157vf.m36867l().m36899ot().m49641t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m49062g() {
        return C8157vf.m36867l().m36899ot().m49636dt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static /* synthetic */ Object m49093y() {
        return Integer.valueOf(C8157vf.m36867l().m36899ot().m49638i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public static /* synthetic */ Object m49073mj() {
        return C8157vf.m36867l().m36899ot().m49647w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static /* synthetic */ Object m49090w() {
        return C8157vf.m36867l().m36899ot().m49640mj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Object m49065i() {
        return C8157vf.m36867l().m36899ot().m49643vf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static /* synthetic */ Object m49057dt() {
        C10954vf.m53508vf().m53521t();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ Object m49085t() {
        return Integer.valueOf(C8155a.m36855a().m41541yf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m49051a() {
        return Integer.valueOf(C8155a.m36855a().m41467d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public static /* synthetic */ Object m49088vf() {
        return C8155a.m36855a().m41481h();
    }

    public static C10076a getInstance() {
        return vf.f45510vf;
    }

    public void setQATool(Function<SparseArray<Object>, Object> function) {
        this.f45508a = function;
    }

    public void reportRequestResult(String str, Object obj, boolean z) {
        if (this.f45508a != null) {
            C9289dt c9289dtM43885vf = C9289dt.m43885vf();
            c9289dtM43885vf.m43888vf(10012).m43890vf(Void.class);
            c9289dtM43885vf.m43889vf(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION_TEMPLATE_NULL, new Pair(str, obj));
            c9289dtM43885vf.m43889vf(20017, Boolean.valueOf(z));
            this.f45508a.apply(c9289dtM43885vf.m43887a());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        int iIntValue = ((Integer) m49089vf(sparseArray.get(-99999987), Integer.class, 0)).intValue();
        m49089vf(sparseArray.get(-99999985), Class.class, null);
        if (iIntValue == 10007) {
            Supplier<?> supplier = this.f45509vf.get((String) m49089vf(sparseArray.get(DXError.DXERROR_ROUTER_FETCH_TEMPLATE_EXCEPTION), String.class, ""));
            if (supplier != null) {
                return supplier.get();
            }
        } else if (iIntValue == 10011) {
            JSONArray jSONArray = (JSONArray) m49089vf(sparseArray.get(DXError.DXERROR_ROUTER_TRASFORM_TEMPLATE_TOV3_EXCEPTION), JSONArray.class, null);
            if (jSONArray != null) {
                C10349dt.m50545vf().m50556vf(jSONArray, false, false);
            }
        } else {
            switch (iIntValue) {
                case 10013:
                    JSONObject jSONObject = (JSONObject) m49089vf(sparseArray.get(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION_V2_FAIL), JSONObject.class, null);
                    if (jSONObject != null) {
                        C8155a.m36855a().mo41525vf(jSONObject);
                    }
                    break;
                case 10014:
                    return C10349dt.m50545vf().m50555vf(((Integer) m49089vf(sparseArray.get(20015), Integer.class, -1)).intValue(), (String) m49089vf(sparseArray.get(20016), String.class, ""));
                case AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR /* 10015 */:
                    return Integer.valueOf(C10954vf.m53508vf().m53515a((String) m49089vf(sparseArray.get(20018), String.class, "")));
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    private <T> T m49089vf(Object obj, Class<T> cls, T t) {
        return cls.isInstance(obj) ? obj : t;
    }
}
