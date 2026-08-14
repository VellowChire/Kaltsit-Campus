package com.anythink.core.common.p202v;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.common.C4572e;
import com.anythink.core.common.C5071q;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4617ap;
import com.anythink.core.common.p121h.C4627az;
import com.anythink.core.common.p121h.C4644bp;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4659cd;
import com.anythink.core.common.p121h.C4662d;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.p102a.C4439a;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.anythink.core.p217mg.api.MgPreLoadAdRequest;
import com.anythink.network.baidu.BaiduATConst;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.ah */
/* JADX INFO: loaded from: classes2.dex */
public class C5177ah {

    /* JADX INFO: renamed from: a */
    private static final String f17571a = "ah";

    /* JADX INFO: renamed from: a */
    public static C4672n m14331a(String str, String str2, C5273l c5273l, int i, int i2, Map<String, Object> map, C4662d c4662d, int i3, ATAdRequest aTAdRequest) {
        C4672n c4672n = new C4672n();
        c4672n.m9514J(str2);
        c4672n.m9515K(str);
        c4672n.m10129C(i);
        c4672n.m10132D(i);
        c4672n.m10135E(C5125t.m13864a().m13884e(str2) ? 1 : 2);
        c4672n.f13470u = 0;
        c4672n.f13469t = 2;
        c4672n.f13471v = 0;
        m14339a(c4672n, c5273l);
        c4672n.m9527aJ();
        c4672n.m9539as(C4569s.m8182b().m8322j());
        c4672n.m9540at(i2);
        if (c5273l != null) {
            c4672n.m9537aq(c5273l.m15732p());
        } else {
            c4672n.m9537aq(2);
        }
        m14343a(map, c4672n);
        c4672n.m10189a(c4662d);
        c4672n.m10253c(ATAdxSetting.getInstance().isAdxNetworkMode(str2));
        c4672n.m10207ae(i3);
        c4672n.m10182a(aTAdRequest);
        return c4672n;
    }

    /* JADX INFO: renamed from: a */
    public static void m14343a(Map<String, Object> map, C4672n c4672n) {
        if (map != null) {
            Object obj = map.get(ATAdConst.KEY.CP_PLACEMENT_ID);
            if (obj != null) {
                c4672n.m9511G(obj.toString());
            }
            Object obj2 = map.get(ATAdConst.KEY.CP_LOAD_MODE);
            if (obj2 instanceof Integer) {
                c4672n.m9538ar(Integer.parseInt(obj2.toString()));
            }
            Object obj3 = map.get(C4572e.f11894b);
            if (obj3 != null) {
                c4672n.m9519a(obj3);
            }
            JSONObject jSONObjectM14329a = C5176ag.m14329a(map);
            if (jSONObjectM14329a != null) {
                c4672n.m9520a(jSONObjectM14329a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14342a(String str, C5273l c5273l, C4672n c4672n) {
        if (c5273l == null || c4672n == null) {
            return;
        }
        C4662d c4662d = new C4662d();
        c4662d.m9976a(str, c5273l.m15676aw(), c5273l.m15660ag());
        c4672n.m10189a(c4662d);
    }

    /* JADX INFO: renamed from: a */
    public static void m14341a(String str, C4672n c4672n) {
        C5273l c5273lM15749a;
        if (c4672n == null || TextUtils.isEmpty(str) || (c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(str)) == null || !c5273lM15749a.m15705bm()) {
            return;
        }
        m14342a(str, c5273lM15749a, c4672n);
    }

    /* JADX INFO: renamed from: a */
    public static C4672n m14330a(ATBaseAdAdapter aTBaseAdAdapter, C4672n c4672n, C4652bx c4652bx) {
        C4605ad c4605adM9612Y;
        int i;
        C4605ad c4605adM9612Y2 = c4652bx.m9612Y();
        if (c4605adM9612Y2 != null) {
            c4672n.m10298l(c4652bx.m9659aY());
            c4672n.m10303m(c4605adM9612Y2.originPrice);
        }
        aTBaseAdAdapter.setUnitGroupInfo(c4652bx);
        aTBaseAdAdapter.setRefresh(c4672n.m10165U() == 1);
        try {
            c4672n.f13474y = aTBaseAdAdapter.getInternalNetworkSDKVersion();
            c4672n.f13473x = String.valueOf(aTBaseAdAdapter.internalBaseOnAdapterBridgeVersion());
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(c4672n.m9529aL())) {
            c4672n.m9512H(aTBaseAdAdapter.getInternalNetworkName());
        }
        c4672n.m10296k(aTBaseAdAdapter.getClass().getName());
        if (c4652bx.m9795n() == 66 && (c4605adM9612Y = c4652bx.m9612Y()) != null) {
            try {
                i = Integer.parseInt(c4672n.m9534aQ());
            } catch (Throwable unused2) {
                i = -2;
            }
            c4672n.m10203ac(c4605adM9612Y.m8854a(i));
        }
        aTBaseAdAdapter.setTrackingInfo(c4672n);
        c4652bx.m9623a(aTBaseAdAdapter);
        return c4672n;
    }

    /* JADX INFO: renamed from: a */
    private static void m14336a(C4672n c4672n, C4652bx c4652bx) {
        C4605ad c4605adM9612Y;
        int i;
        if (c4652bx == null || c4672n == null || c4652bx.m9795n() != 66 || (c4605adM9612Y = c4652bx.m9612Y()) == null) {
            return;
        }
        try {
            i = Integer.parseInt(c4672n.m9534aQ());
        } catch (Throwable unused) {
            i = -2;
        }
        c4672n.m10203ac(c4605adM9612Y.m8854a(i));
    }

    /* JADX INFO: renamed from: a */
    public static void m14335a(C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter) {
        Map<String, Object> adExtraInfoMap;
        if (c4672n == null || c4672n.m10173Y() != 66 || (adExtraInfoMap = aTBaseAdAdapter.getAdExtraInfoMap()) == null || adExtraInfoMap.isEmpty()) {
            return;
        }
        c4672n.m10151M(C5202p.m14642a(adExtraInfoMap, C4489a.b.f10530a, 0));
    }

    /* JADX INFO: renamed from: b */
    public static void m14344b(C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter) {
        Map<String, Object> adExtraInfoMap;
        if (c4672n == null || c4672n.m10173Y() != 66 || (adExtraInfoMap = aTBaseAdAdapter.getAdExtraInfoMap()) == null || adExtraInfoMap.isEmpty()) {
            return;
        }
        c4672n.m10168V(C5202p.m14642a(adExtraInfoMap, C4489a.b.f10531b, 0));
        c4672n.m10172X(C5202p.m14642a(adExtraInfoMap, C4489a.b.f10532c, 0));
        String strM9534aQ = c4672n.m9534aQ();
        strM9534aQ.hashCode();
        if (strM9534aQ.equals("1")) {
            c4672n.m10334t(C5202p.m14642a(adExtraInfoMap, C4489a.b.f10533d, 0));
            c4672n.m10201ab(C5202p.m14642a(adExtraInfoMap, C4489a.b.f10534e, 0));
        } else if (strM9534aQ.equals("3")) {
            c4672n.m10201ab(C5202p.m14642a(adExtraInfoMap, C4489a.b.f10534e, 0));
            c4672n.m10263e(C5202p.m14642a(adExtraInfoMap, C4489a.b.f10535f, 0));
            c4672n.m10199aa(C5202p.m14642a(adExtraInfoMap, C4489a.b.f10536g, 0));
        }
        C5071q.m13335a(C4569s.m8182b().m8317g()).m13339a(adExtraInfoMap, c4672n, 4);
    }

    /* JADX INFO: renamed from: c */
    public static void m14346c(C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter) {
        if (c4672n == null || aTBaseAdAdapter == null || c4672n.m10173Y() != 66) {
            return;
        }
        m14340a(c4672n, aTBaseAdAdapter.getAdExtraInfoMap());
    }

    /* JADX INFO: renamed from: a */
    public static void m14340a(C4672n c4672n, Map<String, Object> map) {
        if (c4672n == null || map == null || map.isEmpty() || c4672n.m10173Y() != 66 || map.isEmpty()) {
            return;
        }
        c4672n.m10143I(C5202p.m14642a(map, C4489a.b.f10537h, 0));
        c4672n.m10145J(C5202p.m14642a(map, C4489a.b.f10538i, 0));
        c4672n.m10172X(C5202p.m14642a(map, C4489a.b.f10532c, 0));
        int iM14642a = C5202p.m14642a(map, C4489a.b.f10539j, 6);
        c4672n.m10260d(iM14642a == 28);
        if (iM14642a != 28) {
            C5071q.m13335a(C4569s.m8182b().m8317g()).m13339a(map, c4672n, 6);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14337a(C4672n c4672n, C4652bx c4652bx, int i, boolean z) {
        C4605ad c4605adM9612Y;
        C4627az c4627azM15681b;
        String str;
        C4644bp.a aVarM7311a = z ? C4439a.m7307a(C4569s.m8182b().m8317g()).m7311a(c4672n.m9532aO(), c4652bx.m9576G(), Integer.parseInt(c4672n.m9534aQ())) : null;
        c4672n.m10289j(c4652bx.m9783k());
        c4672n.m10284i(c4652bx.m9830y());
        c4672n.m10137F(c4652bx.m9795n());
        c4672n.m10328r(c4652bx.m9576G());
        c4672n.m10338u(c4652bx.m9594P());
        c4672n.m10342v(c4652bx.m9596Q());
        c4672n.m10304m(c4652bx.m9675ah());
        c4672n.m10350x(i);
        c4672n.m10336t(c4652bx.m9811r());
        c4672n.m10358z(aVarM7311a != null ? aVarM7311a.f12862e : 0);
        c4672n.m10123A(aVarM7311a != null ? aVarM7311a.f12861d : 0);
        if (c4652bx.m9611X()) {
            c4672n.m10288j(c4652bx.m9584K());
            c4672n.m10268f(c4652bx.m9636aB());
            c4672n.m10293k(c4652bx.m9778j());
        } else {
            c4672n.m10288j(0.0d);
            c4672n.m10268f(0.0d);
            c4672n.m10293k(0.0d);
        }
        c4672n.m10194a(c4652bx.m9643aI());
        if (c4652bx.m9827w()) {
            if (c4652bx.m9677ai() != 2) {
                C4605ad c4605adM9612Y2 = c4652bx.m9612Y();
                if (c4605adM9612Y2 == null) {
                    str = "";
                } else if (c4605adM9612Y2.m8878s() == 3) {
                    str = "ecpm_api";
                } else {
                    str = c4605adM9612Y2.f12467q;
                }
                if (TextUtils.isEmpty(str)) {
                    str = "exact";
                }
                c4672n.m10316o(str);
                if (!c4652bx.m9691av()) {
                    c4672n.m10273g(c4652bx.m9584K() * c4672n.m10337u());
                    c4672n.m10278h(c4652bx.m9778j());
                } else if (c4605adM9612Y2 != null) {
                    c4672n.m10273g(c4605adM9612Y2.f12465o * c4672n.m10337u());
                    c4672n.m10278h(c4605adM9612Y2.getRmbPrice());
                }
            }
            c4672n.m10248c(c4652bx.m9695az() * c4672n.m10337u());
        } else {
            c4672n.m10273g(c4652bx.m9606V());
            c4672n.m10278h(c4652bx.m9778j());
            String strM9600S = c4652bx.m9600S();
            if (TextUtils.isEmpty(strM9600S)) {
                strM9600S = "publisher_defined";
            }
            c4672n.m10316o(strM9600S);
        }
        c4672n.m10346w(c4652bx.m9823v());
        c4672n.m10301l(c4652bx.m9586L());
        c4672n.f12948ba = c4652bx.m9578H();
        c4672n.f12949bb = c4652bx.m9580I();
        c4672n.f12950bc = c4652bx.m9582J();
        c4672n.m10330s(c4652bx.m9598R());
        c4672n.m10299l(c4652bx.m9677ai());
        try {
            Map<String, Object> mapM9814s = c4652bx.m9814s();
            JSONObject jSONObject = new JSONObject();
            if (35 == c4652bx.m9795n()) {
                String strM14645a = C5202p.m14645a(mapM9814s, "my_oid");
                C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(c4672n.m9532aO());
                if (c5273lM15749a != null && (c4627azM15681b = c5273lM15749a.m15681b(strM14645a)) != null) {
                    jSONObject.put("o_id", strM14645a);
                    jSONObject.put("c_id", c4627azM15681b.m10498j());
                }
            }
            if ("0".equals(c4672n.m9534aQ()) && (3 == c4652bx.m9830y() || 7 == c4652bx.m9830y())) {
                String strM14645a2 = C5202p.m14645a(mapM9814s, "layout_type");
                if (TextUtils.isEmpty(strM14645a2) || strM14645a2.equals("0")) {
                    strM14645a2 = "2";
                }
                jSONObject.put("tpl_type", strM14645a2);
            }
            if (28 == c4652bx.m9795n()) {
                C4605ad c4605adM9612Y3 = c4652bx.m9612Y();
                if (c4605adM9612Y3 != null) {
                    jSONObject.put("origin_price", c4605adM9612Y3.originPrice);
                }
            } else if (22 == c4652bx.m9795n() && (c4605adM9612Y = c4652bx.m9612Y()) != null) {
                jSONObject.put(BaiduATConst.EN_P_KEY, c4605adM9612Y.getExtra());
            }
            c4672n.m10344v(jSONObject.toString());
            c4672n.m10174Y(C5202p.m14642a(mapM9814s, "render_type", 0));
            c4672n.m10176Z(C5202p.m14642a(mapM9814s, "template_type", 0));
        } catch (Throwable unused) {
        }
        C4605ad c4605adM9612Y4 = c4652bx.m9612Y();
        c4672n.m10271f(c4605adM9612Y4 != null ? c4605adM9612Y4.f12457g : "");
        c4672n.m10141H(c4652bx.m9680ak());
        c4672n.m9512H(c4652bx.m9799o());
        c4672n.m10256d(c4652bx.m9655aU());
        C4617ap c4617apM9717be = c4652bx.m9717be();
        if (c4617apM9717be != null) {
            c4672n.m10276g(c4617apM9717be.m9059b());
            c4672n.m10281h(c4617apM9717be.m9067f());
            if (c4652bx.m9715bc()) {
                c4672n.m10309n(c4617apM9717be.m9066e());
            } else {
                c4672n.m10309n(c4617apM9717be.m9064d());
            }
            c4672n.m10286i(c4617apM9717be.m9056a());
        }
        c4672n.m10185a(c4652bx.m9722bj());
        c4672n.m10209af(c4652bx.m9642aH());
        c4672n.m10211ag(c4652bx.m9724bl());
        c4672n.m10308n(c4652bx.m9736bx());
        c4672n.m10359z(c4652bx.m9737by());
        if (c4605adM9612Y4 != null) {
            if (c4605adM9612Y4.m8878s() > 0) {
                c4672n.m10127B(c4605adM9612Y4.m8879t());
            }
            c4672n.m10130C(c4605adM9612Y4.m8880u());
            c4672n.m9509E(c4605adM9612Y4.m8882w());
            c4672n.m9517M(c4605adM9612Y4.getOriginRequestId());
        }
        c4672n.m10221al(c4652bx.m9687ar());
    }

    /* JADX INFO: renamed from: a */
    public static void m14339a(C4672n c4672n, C5273l c5273l) {
        if (c4672n == null || c5273l == null) {
            return;
        }
        if (c5273l.m15668ao() == Integer.parseInt("1")) {
            c4672n.m10340u("1");
        } else {
            c4672n.m10340u("0");
        }
        c4672n.m9541au(c5273l.m15660ag());
        c4672n.m9513I(c5273l.m15665al());
        c4672n.m10139G(c5273l.m15676aw());
        c4672n.m9516L(String.valueOf(c5273l.m15668ao()));
        c4672n.m10320p(c5273l.m15656ac());
        c4672n.m10324q(c5273l.m15655ab());
        c4672n.m10283i(c5273l.m15618T());
        c4672n.m10291j(c5273l.m15619U());
        c4672n.m10252c(c5273l.m15654aa());
        c4672n.m10184a(c5273l.m15657ad());
        c4672n.m10259d(c5273l.m15658ae());
        c4672n.m10274g(c5273l.m15605G());
        c4672n.m10279h(c5273l.m15606H());
        c4672n.m9510F(c5273l.m15599A());
        JSONObject jSONObjectM15643aM = c5273l.m15643aM();
        if (jSONObjectM15643aM != null) {
            c4672n.m9543b(jSONObjectM15643aM);
        }
        c4672n.m9537aq(c5273l.m15732p());
        if (C5162v.m14189a().m14240a(c4672n.m9532aO())) {
            c4672n.m10269f(2);
        } else {
            c4672n.m10269f(1);
        }
        c4672n.m10160R(c5273l.m15695bc());
        c4672n.m10218ak(c5273l.m15684bB());
    }

    /* JADX INFO: renamed from: a */
    public static void m14338a(C4672n c4672n, C4659cd c4659cd) {
        if (c4672n != null) {
            c4672n.m10274g(c4659cd.m9911e());
            c4672n.m10279h(c4659cd.m9912f());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14332a(Context context, C4672n c4672n) {
        System.currentTimeMillis();
        int i = Integer.parseInt(c4672n.m9534aQ());
        int[] iArrM7314a = C4439a.m7307a(context).m7314a(Integer.parseInt(c4672n.m9534aQ()));
        int i2 = iArrM7314a[0];
        int i3 = iArrM7314a[1];
        C4644bp c4644bpM7312a = C4439a.m7307a(context).m7312a(c4672n.m9532aO(), i);
        c4672n.m10314o(i2 + 1);
        c4672n.m10318p(i3 + 1);
        c4672n.m10322q((c4644bpM7312a != null ? c4644bpM7312a.f12852c : 0) + 1);
        c4672n.m10326r((c4644bpM7312a != null ? c4644bpM7312a.f12853d : 0) + 1);
    }

    /* JADX INFO: renamed from: b */
    private static void m14345b(C4672n c4672n, C4652bx c4652bx) {
        C4617ap c4617apM9717be = c4652bx.m9717be();
        if (c4617apM9717be == null) {
            return;
        }
        c4672n.m10276g(c4617apM9717be.m9059b());
        c4672n.m10281h(c4617apM9717be.m9067f());
        if (c4652bx.m9715bc()) {
            c4672n.m10309n(c4617apM9717be.m9066e());
        } else {
            c4672n.m10309n(c4617apM9717be.m9064d());
        }
        c4672n.m10286i(c4617apM9717be.m9056a());
    }

    /* JADX INFO: renamed from: a */
    public static void m14334a(C4672n c4672n) {
        if (c4672n != null) {
            c4672n.m10288j(0.0d);
            c4672n.m10268f(0.0d);
            c4672n.m10273g(0.0d);
            c4672n.m10278h(0.0d);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14333a(ATAdRequest aTAdRequest, C4672n c4672n) {
        if (aTAdRequest == null || c4672n == null) {
            return;
        }
        try {
            ATAdRequest aTAdRequestM10177a = c4672n.m10177a();
            if (aTAdRequestM10177a != null) {
                MgPreLoadAdRequest preLoadInfo = aTAdRequest.getPreLoadInfo();
                MgPreLoadAdRequest preLoadInfo2 = aTAdRequestM10177a.getPreLoadInfo();
                if (preLoadInfo == null || preLoadInfo2 == null) {
                    return;
                }
                preLoadInfo2.requestId = preLoadInfo.getRequestId();
            }
        } catch (Throwable unused) {
        }
    }
}
