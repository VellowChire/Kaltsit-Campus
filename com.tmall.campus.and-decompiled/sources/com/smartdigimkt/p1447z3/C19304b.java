package com.smartdigimkt.p1447z3;

import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.common.C4813k;
import com.anythink.core.p215e.C5273l;
import com.smartdigimkt.p1297b3.C17544k;
import com.smartdigimkt.p1297b3.C17549p;
import com.smartdigimkt.p1297b3.C17551r;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1347j1.AbstractC18103a;
import com.smartdigimkt.p1390q1.C18492d;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1407t.InterfaceC18931k;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.ISDMAdManager;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.z3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19304b implements InterfaceC18931k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ISDMAdManager.BidTokenCallBack f71125a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f71126b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18016a f71127c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19305c f71128d;

    public C19304b(C19305c c19305c, ISDMAdManager.BidTokenCallBack bidTokenCallBack, Map map, C18016a c18016a) {
        this.f71128d = c19305c;
        this.f71125a = bidTokenCallBack;
        this.f71126b = map;
        this.f71127c = c18016a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:9|(14:111|10|(2:12|(1:14))|17|(2:19|(1:21))|22|(3:24|90|35)|38|(1:40)(1:41)|42|(1:44)|45|(1:47)|48)|(1:(1:(1:52)(1:53))(4:54|(1:56)|57|(1:59)))(12:60|(6:62|109|63|(1:65)|112|66)|(1:68)|105|79|(1:81)|82|(1:84)|85|(2:103|94)|95|96)|69|107|70|(1:77)|78|105|79|(0)|82|(0)|85|(3:92|103|94)|95|96) */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d4 A[Catch: all -> 0x01f8, TryCatch #2 {all -> 0x01f8, blocks: (B:79:0x01aa, B:81:0x01d4, B:82:0x01da, B:84:0x01f3), top: B:105:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f3 A[Catch: all -> 0x01f8, TRY_LEAVE, TryCatch #2 {all -> 0x01f8, blocks: (B:79:0x01aa, B:81:0x01d4, B:82:0x01da, B:84:0x01f3), top: B:105:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0226  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m78406a() {
        JSONObject jSONObject;
        int i;
        JSONArray jSONArray;
        if (this.f71125a != null) {
            C19305c c19305c = this.f71128d;
            Map map = this.f71126b;
            C18016a c18016a = this.f71127c;
            c19305c.getClass();
            if (c18016a != null) {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("unit_id", c18016a.f66592e);
                    C18932l.m77862a().getClass();
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.SUPPORT_TEMPLATE_VERSION, AbstractC18103a.m77193a() ? 1 : 0);
                    int i2 = c18016a.f66604q;
                    if (i2 > 0) {
                        ArrayList arrayListM76510b = C17544k.m76508a().m76510b(i2);
                        if (arrayListM76510b.size() > 0) {
                            jSONObject.put(C5273l.a.f18647P, C19305c.m78408a(arrayListM76510b));
                        }
                    }
                    int i3 = c18016a.f66603p;
                    if (i3 > 0) {
                        ArrayList arrayListM76509a = C17544k.m76508a().m76509a(i3);
                        if (arrayListM76509a.size() > 0) {
                            jSONObject.put(AbstractC19303a.f71124a, C19305c.m78408a(arrayListM76509a));
                        }
                    }
                    C19305c.m78409a(jSONObject, map, c18016a.f66589b);
                    C17549p c17549pM76513b = C17549p.m76513b();
                    String str = c18016a.f66588a;
                    c17549pM76513b.getClass();
                    if (!TextUtils.isEmpty(str)) {
                        synchronized (c17549pM76513b.f65139e) {
                            try {
                                long jM76514c = C17549p.m76514c();
                                if (c17549pM76513b.f65138d != jM76514c) {
                                    c17549pM76513b.f65137c.clear();
                                    c17549pM76513b.f65138d = jM76514c;
                                }
                                C17551r c17551r = (C17551r) c17549pM76513b.f65137c.get(str);
                                if (c17551r != null) {
                                    c17551r.m76518a(jSONObject);
                                }
                            } finally {
                            }
                        }
                    }
                    C18492d c18492dM77479a = C18492d.m77479a();
                    String omsdkVersion = c18492dM77479a.m77480b() ? c18492dM77479a.f68339a.getOmsdkVersion() : "";
                    if (!TextUtils.isEmpty(omsdkVersion)) {
                        jSONObject.put("om_ver", omsdkVersion);
                    }
                    if (C19229g.m78213f().m78221a("sensor_deny")) {
                        jSONObject.put("sensor_deny", 1);
                    }
                    i = c18016a.f66589b;
                } catch (Throwable th) {
                    if (C19229g.m78213f().m78231k()) {
                        Log.w("SDMAdManager", "createBidTokenJSONObject fail with throwable:" + th.getMessage(), th);
                    }
                    jSONObject = null;
                }
                if (i == 0) {
                    boolean z = !TextUtils.equals("1", AbstractC19247k.m78326a("layout_type", map));
                    if (!z) {
                        C18932l.m77862a().getClass();
                        JSONArray jSONArrayM77863a = C18932l.m77863a(map);
                        try {
                            JSONArray jSONArray2 = new JSONArray();
                            int length = jSONArrayM77863a.length();
                            for (int i4 = 0; i4 < length; i4++) {
                                jSONArray2.put(jSONArrayM77863a.getInt(i4));
                            }
                            jSONObject.put("nv_unit_type", jSONArray2);
                        } catch (Throwable unused) {
                        }
                    }
                    if (z) {
                        jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_TYPE, new JSONArray(ATAdConst.AD_SUPPORT_TYPE_ARRAY_ONLY_PMP_SELF_REDNER));
                    }
                    jSONObject.put("unit_id", c18016a.f66592e);
                    jSONObject.put("ad_source_id", c18016a.f66592e);
                    jSONObject.put("nw_firm_id", c18016a.f66597j);
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, String.valueOf(c18016a.f66589b));
                    if (C19229g.m78213f().f70857C) {
                        jSONObject.put(AtomString.ATOM_EXT_test, 1);
                    }
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BIDDING_FLOOR, c18016a.f66609v);
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.P_BIDFLOOR, c18016a.f66610w);
                    jSONArray = C19229g.m78213f().f70884s.f65167b;
                    if (jSONArray != null) {
                        jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.EXCLUDE_OFFER, jSONArray);
                    }
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.NETWORK_SDK_VERSION, AbstractC19246j.m78316a());
                    if (jSONObject != null && AbstractC19244h.m78255C()) {
                        try {
                            jSONObject.put(C4489a.b.f10540k, C17722m.m76626b().m76630c());
                            jSONObject.put(C4489a.b.f10541l, (Object) C17722m.m76626b().f65598d);
                        } catch (Throwable unused2) {
                        }
                    }
                    this.f71125a.onComplete(jSONObject);
                }
                if (i == 3) {
                    String strM78326a = AbstractC19247k.m78326a("unit_type", map);
                    if (!TextUtils.isEmpty(strM78326a)) {
                        jSONObject.put("unit_type", Integer.parseInt(strM78326a));
                    }
                    String strM78326a2 = AbstractC19247k.m78326a(C4813k.f14651aF, map);
                    if (!TextUtils.isEmpty(strM78326a2)) {
                        jSONObject.put("ir_type", strM78326a2);
                    }
                } else if (i == 4) {
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.GET_OFFER, 2);
                    JSONArray jSONArray3 = new JSONArray();
                    jSONArray3.put(4);
                    jSONArray3.put(5);
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_MTG_DSP_MIX_TYPE, jSONArray3);
                }
                int i5 = c18016a.f66589b;
                JSONArray jSONArray4 = new JSONArray(ATAdConst.AD_SUPPORT_TYPE_ARRAY);
                if ((i5 == 1 || i5 == 3 || i5 == 4) && C18932l.m77862a().m77869b()) {
                    jSONArray4.put(4);
                }
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_TYPE, jSONArray4);
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADP_ACCEPT_VAST_VER, new JSONArray(ATAdConst.AD_SUPPORT_VAST_VERSION_ARRAY));
                jSONObject.put("unit_id", c18016a.f66592e);
                jSONObject.put("ad_source_id", c18016a.f66592e);
                jSONObject.put("nw_firm_id", c18016a.f66597j);
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, String.valueOf(c18016a.f66589b));
                if (C19229g.m78213f().f70857C) {
                }
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BIDDING_FLOOR, c18016a.f66609v);
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.P_BIDFLOOR, c18016a.f66610w);
                jSONArray = C19229g.m78213f().f70884s.f65167b;
                if (jSONArray != null) {
                }
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.NETWORK_SDK_VERSION, AbstractC19246j.m78316a());
                if (jSONObject != null) {
                    jSONObject.put(C4489a.b.f10540k, C17722m.m76626b().m76630c());
                    jSONObject.put(C4489a.b.f10541l, (Object) C17722m.m76626b().f65598d);
                }
                this.f71125a.onComplete(jSONObject);
            }
            if (C19229g.m78213f().m78231k()) {
                Log.w("SDMAdManager", "createBidTokenJSONObject fail with baseAdRequestInfo == null");
            }
            jSONObject = null;
            if (jSONObject != null) {
            }
            this.f71125a.onComplete(jSONObject);
        }
    }
}
