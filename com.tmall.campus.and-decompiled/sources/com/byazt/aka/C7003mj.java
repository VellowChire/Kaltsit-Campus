package com.byazt.aka;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.hft.C8123vf;
import com.byazt.hpr.C8149vf;
import com.byazt.p284bn.C7255t;
import com.byazt.p288bt.InterfaceC7274dt;
import com.byazt.p291bw.C7301i;
import com.byazt.p299cf.C7340vf;
import com.byazt.p354eq.C7682l;
import com.byazt.p354eq.C7689z;
import com.byazt.p364fe.C7762a;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p457je.C8508a;
import com.byazt.p457je.C8509dt;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9404mg;
import com.byazt.p575oy.C9420y;
import com.byazt.p622rc.C9709a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10161fo;
import com.byazt.p695ud.C10201vf;
import com.byazt.p701ul.C10233vf;
import com.byazt.p710uy.C10290a;
import com.byazt.p724vo.C10346t;
import com.byazt.p786yd.C10885vf;
import com.byazt.p801yy.C11025t;
import com.byazt.p824zu.InterfaceC11205vf;
import com.byazt.vog.C10349dt;
import com.byazt.xjb.C10735vf;
import com.byazt.xzp.C10867a;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aka.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, 120})
public class C7003mj implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public Context f28444a;

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> f28445vf;

    public C7003mj(Context context, Function<SparseArray<Object>, Object> function) {
        this.f28445vf = function;
        this.f28444a = context;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m26917vf(PluginValueSet pluginValueSet) {
        JSONArray jSONArray;
        if (pluginValueSet == null) {
            return null;
        }
        String strMo28808cp = new C7762a(pluginValueSet.sparseArray(), C10735vf.m52725a()).mo28808cp();
        try {
            if (TextUtils.isEmpty(strMo28808cp)) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(strMo28808cp);
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && TextUtils.equals("personal_ads_type", jSONObjectOptJSONObject.optString("name"))) {
                    return pluginValueSet;
                }
            }
            JSONObject jSONObject = new JSONObject();
            C7255t c7255tM36869a = C8157vf.m36867l().m36869a();
            if (c7255tM36869a != null) {
                String str = c7255tM36869a.m30045mj() ? "0" : "1";
                jSONObject.put("name", "personal_ads_type");
                jSONObject.put("value", str);
                jSONArray.put(jSONObject);
                return C10885vf.m53103vf(pluginValueSet, jSONArray.toString());
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return pluginValueSet;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        m26921vf(sparseArray);
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m26921vf(final SparseArray<Object> sparseArray) {
        final PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        final int iIntValue = pluginValueSetM33673a.intValue(-99999982);
        final String strStringValue = pluginValueSetM33673a.stringValue(260004);
        final Function<SparseArray<Object>, Object> function = (Function) pluginValueSetM33673a.objectValue(1, Function.class);
        if (!C8149vf.m36815vf().m36823t()) {
            if (this.f28445vf instanceof C9404mg) {
                C8651a.m40000a("TMe", "load csj 代码位未开启聚合开关");
                ((C9404mg) this.f28445vf).loadAdByType(iIntValue, pluginValueSetM33673a, function);
                return;
            }
            return;
        }
        C7005vf.m26935vf().m26941vf(new InterfaceC7274dt() { // from class: com.byazt.aka.mj.1
            @Override // com.byazt.p288bt.InterfaceC7274dt
            /* JADX INFO: renamed from: vf */
            public void mo26926vf(boolean z, Map<String, Object> map) {
                C7003mj.this.m26919vf(iIntValue, sparseArray, pluginValueSetM33673a, function, map, z);
            }

            @Override // com.byazt.p288bt.InterfaceC7274dt
            /* JADX INFO: renamed from: vf */
            public int mo26925vf() {
                return iIntValue;
            }

            @Override // com.byazt.p288bt.InterfaceC7274dt
            /* JADX INFO: renamed from: a */
            public String mo26924a() {
                return strStringValue;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008a  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m26919vf(int i, SparseArray<Object> sparseArray, PluginValueSet pluginValueSet, Function<SparseArray<Object>, Object> function, Map<String, Object> map, boolean z) {
        boolean z2;
        PluginValueSet pluginValueSetM53101vf;
        C8651a.m40000a(MediationConstant.TAG, "CSJM_loadAD Type:".concat(String.valueOf(i)));
        final C8123vf c8123vf = new C8123vf(sparseArray);
        C7762a.vf vfVar = new C7762a.vf(new C7762a(sparseArray, C10735vf.m52725a()));
        if (map != null && !map.isEmpty()) {
            vfVar.m34138vf(map);
        }
        C8149vf.m36815vf().m36827vf(c8123vf.m36528y());
        C7762a.vf vfVar2 = new C7762a.vf(new C7762a(sparseArray, C10735vf.m52725a()));
        m26923vf(c8123vf, vfVar2);
        float fM36525t = c8123vf.m36525t();
        float fM36521dt = c8123vf.m36521dt();
        if (c8123vf.m36526vf() == 0 || !(fM36525t == 0.0f || c8123vf.m36526vf() == fM36525t)) {
            z2 = false;
        } else {
            vfVar.m34134vf(C7301i.m30559a(this.f28444a, c8123vf.m36526vf()));
            if (c8123vf.m36526vf() == fM36525t) {
                z2 = true;
            }
        }
        if (c8123vf.m36520a() != 0 && ((fM36525t == 0.0f && fM36521dt == 0.0f) || fM36521dt == c8123vf.m36520a())) {
            vfVar.m34118a(C7301i.m30559a(this.f28444a, c8123vf.m36520a()));
        }
        if (c8123vf.m36526vf() == 0 && fM36525t != 0.0f) {
            vfVar.m34135vf(C7301i.m30561vf(this.f28444a, fM36525t));
        }
        if (c8123vf.m36520a() == 0 && fM36521dt != 0.0f) {
            vfVar.m34119a(C7301i.m30561vf(this.f28444a, fM36521dt));
        }
        if (C9420y.m44864qa().m44929r()) {
            pluginValueSetM53101vf = C8509dt.m38989vf(c8123vf.m36523i(), vfVar, i);
        } else {
            pluginValueSetM53101vf = C10885vf.m53101vf(vfVar.m34141vf());
        }
        final C10885vf c10885vf = new C10885vf(pluginValueSetM53101vf != null ? pluginValueSetM53101vf.sparseArray() : new SparseArray<>(), C10735vf.m52725a());
        PluginValueSet pluginValueSetM26918vf = m26918vf(pluginValueSet, vfVar2.m34141vf());
        boolean z3 = !TextUtils.isEmpty(c10885vf.m53106mg());
        if (i == 1) {
            if (C8149vf.m36815vf().m36829vf(c10885vf.mo28810dt(), 1, z3)) {
                C10233vf c10233vf = new C10233vf(function);
                if (!C9400jq.f41844vf) {
                    C8826qa.m41125dt("TMe", C9404mg.NOT_INIT_TIPS_MSG);
                    c10233vf.mo39118vf(10000, C9404mg.NOT_INIT_TIPS_MSG);
                    return;
                } else {
                    if (z) {
                        c10233vf.mo39118vf(10089, C9404mg.GET_CONFIG_TIME_OUT_MSG);
                        return;
                    }
                    C8651a.m40000a("TMe", "load m banner 广告位 = " + c8123vf.m36523i() + ",ritId:" + c10885vf.mo28810dt());
                    C8508a.m38984vf(this.f28444a, c10885vf, c10233vf, z2);
                    return;
                }
            }
            C8651a.m40000a("TMe", "load csj banner 代码位 = " + c8123vf.m36523i());
            m26920vf(i, pluginValueSetM26918vf);
            return;
        }
        if (i == 3) {
            if (C8149vf.m36815vf().m36829vf(c10885vf.mo28810dt(), 3, z3)) {
                C8651a.m40000a("TMe", "load m splash 广告位 = " + c8123vf.m36523i() + ",ritId:" + c10885vf.mo28810dt());
            } else if (C10349dt.m50545vf().m50553t() && c8123vf.m36524mj() != null && !TextUtils.isEmpty(c8123vf.m36524mj().m34283vf()) && !TextUtils.isEmpty(c8123vf.m36524mj().m34282t()) && !TextUtils.isEmpty(c8123vf.m36524mj().m34280a())) {
                C8651a.m40000a("TMe", "load m splash 开屏兜底代码位 = " + c8123vf.m36524mj().m34280a());
            } else {
                C8651a.m40000a("TMe", "load csj splash 代码位 = " + c8123vf.m36523i());
                m26920vf(i, pluginValueSetM26918vf);
                return;
            }
            final C10290a c10290a = new C10290a(function);
            if (!C9400jq.f41844vf) {
                C8826qa.m41125dt("TMe", C9404mg.NOT_INIT_TIPS_MSG);
                c10290a.mo39210vf(new C7340vf(10000, C9404mg.NOT_INIT_TIPS_MSG));
                return;
            } else {
                final boolean z4 = z2;
                C10161fo.m49543vf(new InterfaceC11205vf() { // from class: com.byazt.aka.mj.2
                    @Override // com.byazt.p824zu.InterfaceC11205vf
                    /* JADX INFO: renamed from: vf */
                    public void mo26927vf() {
                        C8508a.m38978vf(C7003mj.this.f28444a, c10885vf, c8123vf, c10290a, z4);
                    }
                });
                return;
            }
        }
        if (i == 5) {
            boolean zBooleanValue = pluginValueSetM26918vf.booleanValue(2);
            if (C8149vf.m36815vf().m36829vf(c10885vf.mo28810dt(), 5, z3)) {
                C8651a.m40000a("TMe", "load m feed 广告位 = " + c8123vf.m36523i() + ",ritId:" + c10885vf.mo28810dt() + ", isExpress: " + zBooleanValue);
                if (zBooleanValue) {
                    C7689z c7689z = new C7689z(function);
                    if (!C9400jq.f41844vf) {
                        C8826qa.m41125dt("TMe", C9404mg.NOT_INIT_TIPS_MSG);
                        c7689z.mo39118vf(10000, C9404mg.NOT_INIT_TIPS_MSG);
                        return;
                    } else {
                        if (z) {
                            c7689z.mo39118vf(10089, C9404mg.GET_CONFIG_TIME_OUT_MSG);
                            return;
                        }
                        Context context = this.f28444a;
                        if (context != null) {
                            C8508a.m38983vf(context, c10885vf, c7689z, z2);
                            return;
                        } else {
                            c7689z.mo39118vf(81005, "context is null");
                            return;
                        }
                    }
                }
                C7682l c7682l = new C7682l(function);
                if (!C9400jq.f41844vf) {
                    C8826qa.m41125dt("TMe", C9404mg.NOT_INIT_TIPS_MSG);
                    c7682l.mo39254vf(10000, C9404mg.NOT_INIT_TIPS_MSG);
                    return;
                } else {
                    if (z) {
                        c7682l.mo39254vf(10089, C9404mg.GET_CONFIG_TIME_OUT_MSG);
                        return;
                    }
                    Context context2 = this.f28444a;
                    if (context2 != null) {
                        C8508a.m38982vf(context2, c10885vf, c7682l, z2);
                        return;
                    } else {
                        c7682l.mo39254vf(81005, "context is null");
                        return;
                    }
                }
            }
            C8651a.m40000a("TMe", "load csj feed 代码位 = " + c8123vf.m36523i() + ", isExpress: " + zBooleanValue);
            m26920vf(i, pluginValueSetM26918vf);
            return;
        }
        if (i == 7) {
            if (C8149vf.m36815vf().m36829vf(c10885vf.mo28810dt(), 7, z3)) {
                C10867a c10867a = new C10867a(function);
                if (!C9400jq.f41844vf) {
                    C8826qa.m41125dt("TMe", C9404mg.NOT_INIT_TIPS_MSG);
                    c10867a.mo36139vf(10000, C9404mg.NOT_INIT_TIPS_MSG);
                    return;
                } else {
                    if (z) {
                        c10867a.mo36139vf(10089, C9404mg.GET_CONFIG_TIME_OUT_MSG);
                        return;
                    }
                    C8651a.m40000a("TMe", "load m reward video 广告位 = " + c8123vf.m36523i() + ",ritId:" + c10885vf.mo28810dt());
                    C8508a.m38981vf(this.f28444a, c10885vf, c10867a);
                    return;
                }
            }
            m26920vf(i, pluginValueSetM26918vf);
            return;
        }
        if (i != 8) {
            if (i == 9) {
                if (C8149vf.m36815vf().m36829vf(c10885vf.mo28810dt(), 9, z3)) {
                    C8651a.m40000a("TMe", "load m draw 广告位 = " + c8123vf.m36523i() + ",ritId:" + c10885vf.mo28810dt());
                    C10346t c10346t = new C10346t(function);
                    if (!C9400jq.f41844vf) {
                        C8826qa.m41125dt("TMe", C9404mg.NOT_INIT_TIPS_MSG);
                        c10346t.mo39224vf(10000, C9404mg.NOT_INIT_TIPS_MSG);
                        return;
                    } else {
                        if (z) {
                            c10346t.mo39224vf(10089, C9404mg.GET_CONFIG_TIME_OUT_MSG);
                            return;
                        }
                        Context context3 = this.f28444a;
                        if (context3 != null) {
                            C8508a.m38979vf(context3, c10885vf, c10346t);
                            return;
                        } else {
                            c10346t.mo39224vf(81005, "context is null");
                            return;
                        }
                    }
                }
                C8651a.m40000a("TMe", "load csj draw 代码位 = " + c8123vf.m36523i());
                m26920vf(i, pluginValueSetM26918vf);
                return;
            }
            C8651a.m40003dt(MediationConstant.TAG, "CSJM_loadAD load default mCSJLoader = " + this.f28445vf);
            m26920vf(i, pluginValueSetM26918vf);
            return;
        }
        if (C8149vf.m36815vf().m36829vf(c10885vf.mo28810dt(), 8, z3) || C8149vf.m36815vf().m36829vf(c10885vf.mo28810dt(), 10, z3)) {
            C10201vf c10201vf = new C10201vf(function);
            if (!C9400jq.f41844vf) {
                C8826qa.m41125dt("TMe", C9404mg.NOT_INIT_TIPS_MSG);
                c10201vf.mo39309vf(10000, C9404mg.NOT_INIT_TIPS_MSG);
                return;
            }
            if (z) {
                c10201vf.mo39309vf(10089, C9404mg.GET_CONFIG_TIME_OUT_MSG);
                return;
            }
            C9709a c9709aM41518vf = C8155a.m36855a().m41518vf(c10885vf.mo28810dt(), 8, 101);
            if (c9709aM41518vf == null) {
                c9709aM41518vf = C8155a.m36855a().m41518vf(c10885vf.mo28810dt(), 10, 101);
            }
            if (c9709aM41518vf != null && c9709aM41518vf.m46577ab() == 8) {
                C8651a.m40000a("TMe", "load m full 广告位 = " + c8123vf.m36523i() + ",ritId:" + c10885vf.mo28810dt());
                C8508a.m38980vf(this.f28444a, c10885vf, c10201vf);
                return;
            }
            C8651a.m40000a("TMe", "load m interstitial full 广告位 = " + c8123vf.m36523i() + ",ritId:" + c10885vf.mo28810dt());
            C8508a.m38977a(this.f28444a, c10885vf, c10201vf);
            return;
        }
        C8651a.m40000a("TMe", "load csj full");
        m26920vf(i, pluginValueSetM26918vf);
    }

    /* JADX INFO: renamed from: vf */
    private void m26920vf(int i, PluginValueSet pluginValueSet) {
        if (this.f28445vf instanceof C9404mg) {
            Object objObjectValue = m26917vf(pluginValueSet).objectValue(1, Object.class);
            if (objObjectValue == null) {
                C8826qa.m41126t("apply->load with null callback");
            } else {
                ((C9404mg) this.f28445vf).loadAdByType(i, pluginValueSet, C11025t.m53818vf(objObjectValue));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m26923vf(C8123vf c8123vf, C7762a.vf vfVar) {
        vfVar.m34123dt(c8123vf.m36523i());
        vfVar.m34134vf(c8123vf.m36525t());
        vfVar.m34118a(c8123vf.m36521dt());
        vfVar.m34119a(c8123vf.m36520a());
        vfVar.m34135vf(c8123vf.m36526vf());
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m26918vf(PluginValueSet pluginValueSet, C7762a c7762a) {
        C7715vf c7715vfM33672vf = C7715vf.m33672vf(pluginValueSet);
        c7715vfM33672vf.m33675vf(260009, c7762a.mo28813g());
        c7715vfM33672vf.m33675vf(260008, c7762a.mo28830y());
        c7715vfM33672vf.m33676vf(260007, c7762a.mo28820mj());
        c7715vfM33672vf.m33676vf(260006, c7762a.mo28828w());
        c7715vfM33672vf.m33678vf(260004, c7762a.mo28810dt());
        return c7715vfM33672vf.m33673a();
    }
}
