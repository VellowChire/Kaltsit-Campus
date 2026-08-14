package com.smartdigimkt.p1320e5;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.mobile.auth.gatewayauth.Constant;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1297b3.RunnableC17533a;
import com.smartdigimkt.p1306c5.AbstractC17622c;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1323f1.C17847a;
import com.smartdigimkt.p1323f1.C17848b;
import com.smartdigimkt.p1323f1.C17849c;
import com.smartdigimkt.p1323f1.C17850d;
import com.smartdigimkt.p1323f1.C17851e;
import com.smartdigimkt.p1323f1.C17853g;
import com.smartdigimkt.p1323f1.C17854h;
import com.smartdigimkt.p1323f1.C17855i;
import com.smartdigimkt.p1323f1.C17856j;
import com.smartdigimkt.p1323f1.C17858l;
import com.smartdigimkt.p1329g1.C17944i;
import com.smartdigimkt.p1329g1.RunnableC17939d;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1353k1.AbstractC18142a;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1417u3.C19023b;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1430w4.C19183c;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1435x3.C19199b;
import com.smartdigimkt.p1435x3.C19201d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.SDMSDK;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.e5.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17800b extends AbstractC17622c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010d  */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v4, types: [com.smartdigimkt.f1.f] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:230:0x060e -> B:246:0x0547). Please report as a decompilation issue!!! */
    @Override // com.smartdigimkt.p1306c5.AbstractC17622c
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo76590b(C17620a c17620a) {
        C19186f c19186f;
        C18147b c18147b;
        String str;
        Map map;
        JSONObject jSONObject;
        C19186f c19186f2;
        String str2;
        Map<String, Object> map2;
        C17853g c17853g;
        JSONArray jSONArrayM77863a;
        C17853g c17853g2;
        int iM78278i;
        int iM78280j;
        int adHeight;
        int i;
        Object obj;
        int iIntValue;
        String str3 = "";
        AbstractC19259w.m78359a(c17620a.f65338s, "request", "start", "");
        SDMAdRequest sDMAdRequest = c17620a.f65321b;
        int i2 = c17620a.f65322c;
        C18016a c18016a = c17620a.f65333n;
        C18147b c18147b2 = c17620a.f65335p;
        if (c18147b2 == null) {
            str3 = "bidding result is null";
        } else if (c17620a.f65331l == null) {
            str3 = "place strategy is null";
        } else if (c17620a.f65332m == null) {
            str3 = "unit group info is null";
        } else if (c18016a == null) {
            str3 = "ad request info is null";
        }
        if (!TextUtils.isEmpty(str3)) {
            c17620a.m76588a(AbstractC17996b.m77003a("10010", "load fail:".concat(str3)));
            return false;
        }
        if (c18147b2 != null && !c18147b2.f67433a) {
            c17620a.m76588a(AbstractC17996b.m77003a("10008", "bidding fail:" + c18147b2.f67438f));
            return false;
        }
        C17539f c17539fM76507a = C17539f.m76507a();
        String str4 = c17620a.f65324e;
        c17539fM76507a.getClass();
        C19202e.m78157a().m78165c(new RunnableC17533a(c17539fM76507a, str4, c18147b2));
        C18238a c18238a = c17620a.f65338s;
        if (c18238a == null || c17620a.f65331l == null || (c19186f = c17620a.f65332m) == null || (c18147b = c19186f.f70731a) == null) {
            str = "layout_type";
        } else {
            c18238a.f67706a0 = c19186f.f70753w;
            c18238a.f67708b0 = c18147b.f67434b;
            try {
                c18238a.f67689K = SDMSDK.getInstance().getSDKVersion();
            } catch (Throwable unused) {
            }
            c18238a.f67691M = c19186f.f70745o;
            c18238a.f67693O = c19186f.f70732b;
            c18238a.f67694P = c19186f.f70741k;
            c18238a.f67692N = c19186f.f70734d;
            if (c19186f.f70743m == 2) {
                c18238a.f67695Q = c19186f.f70736f;
                c18238a.f67697S = c19186f.f70749s;
                c18238a.f67696R = c19186f.f70729B;
            } else {
                c18238a.f67695Q = 0.0d;
                c18238a.f67697S = 0.0d;
                c18238a.f67696R = 0.0d;
            }
            if (c19186f.f70737g != 1) {
                TextUtils.isEmpty(c19186f.f70742l);
            } else if (c19186f.f70746p != 2) {
                TextUtils.isEmpty(c18147b.f67457M == 3 ? "ecpm_api" : c18147b.f67448D);
            }
            c18238a.f67703Y = c19186f.f70737g;
            try {
                map = c19186f.f70735e;
                jSONObject = new JSONObject();
            } catch (Throwable unused2) {
                str = "layout_type";
            }
            if ("0".equals(c18238a.f67709c)) {
                int i3 = c19186f.f70744n;
                if (3 == i3 || 7 == i3) {
                    str = "layout_type";
                    try {
                        String strM78326a = AbstractC19247k.m78326a(str, map);
                        if (TextUtils.isEmpty(strM78326a) || strM78326a.equals("0")) {
                            strM78326a = "2";
                        }
                        jSONObject.put("tpl_type", strM78326a);
                    } catch (Throwable unused3) {
                    }
                } else {
                    str = "layout_type";
                }
                jSONObject.toString();
                c18238a.f67681C = ((Integer) AbstractC19247k.m78325a(map, "render_type", (Object) 0)).intValue();
                c18238a.f67682D = ((Integer) AbstractC19247k.m78325a(map, "template_type", (Object) 0)).intValue();
                c18238a.f67701W = c18147b.f67468s;
                c18238a.f67690L = c19186f.f70733c;
                c18238a.f67702X = c19186f.f70752v;
                C19183c c19183c = c19186f.f70730C;
                if (c19183c != null) {
                    c18238a.f67698T = c19183c.f70692b;
                    c18238a.f67699U = c19183c.f70696f;
                    c18238a.f67700V = c19183c.f70694d;
                    c18238a.f67704Z = c19183c.f70691a;
                }
                if (c18147b.f67457M > 0) {
                    c18238a.f67687I = c18147b.f67456L;
                }
                c18238a.f67688J = c18147b.f67458N;
                c18238a.f67726m = c18147b.f67460P;
                c18238a.f67730q = c18147b.f67442j;
            }
        }
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(1, c17620a.f65338s);
        C19186f c19186f3 = c17620a.f65332m;
        if (!TextUtils.equals(c18147b2.f67475z, c19186f3.f70741k)) {
            c17620a.m76588a(AbstractC17996b.m77003a("10008", "bidding fail:bid result adsource(" + c18147b2.f67475z + ") id not match unitgroup adsource(" + c19186f3.f70741k + ")"));
            return false;
        }
        Map<String, Object> extraMap = c17620a.f65330k ? sDMAdRequest != null ? sDMAdRequest.getExtraMap() : null : c19186f3.f70735e;
        Context context = c17620a.f65320a;
        int i4 = c17620a.f65322c;
        if (extraMap == null || extraMap.isEmpty()) {
            c19186f2 = c19186f3;
            str2 = "10010";
            map2 = null;
            c17853g = null;
        } else {
            if (i4 != 0) {
                if (i4 == 1) {
                    int iIntValue2 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, "v_m", (Object) 0)).intValue();
                    int iIntValue3 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, "s_c_t", (Object) (-1))).intValue();
                    c17853g2 = new C17853g();
                    c17853g2.f66039a = iIntValue2;
                    c17853g2.f66040b = iIntValue3;
                    c17853g2.f66041c = 0;
                    c17853g2.f66042d = null;
                    c17853g2.f66043e = 0;
                    c17853g2.f66044f = 0;
                    c17853g2.f66045g = 0;
                    c17853g2.f66047i = 0;
                    c17853g2.f66046h = 0;
                    c17853g2.f66048j = null;
                    c17853g2.f66049k = false;
                    c17853g2.f66050l = 0;
                    c17853g2.f66051m = null;
                    c17853g2.f66052n = null;
                    c19186f2 = c19186f3;
                    map2 = null;
                } else if (i4 == 2) {
                    String str5 = (String) AbstractC19247k.m78325a(extraMap, "size", AbstractC4683y.f13662a);
                    int iIntValue4 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, C4813k.f14658aM, (Object) 0)).intValue();
                    if (sDMAdRequest != null) {
                        int adWidth = sDMAdRequest.getAdWidth();
                        adHeight = sDMAdRequest.getAdHeight();
                        i = adWidth;
                    } else {
                        adHeight = 0;
                        i = 0;
                    }
                    C17853g c17853g3 = new C17853g();
                    c17853g3.f66039a = 0;
                    c17853g3.f66040b = 0;
                    c17853g3.f66041c = iIntValue4;
                    c17853g3.f66042d = str5;
                    c17853g3.f66043e = 0;
                    c17853g3.f66044f = 0;
                    c17853g3.f66045g = 0;
                    c17853g3.f66047i = adHeight;
                    c17853g3.f66046h = i;
                    map2 = null;
                    c17853g3.f66048j = null;
                    c17853g3.f66049k = false;
                    c17853g3.f66050l = 0;
                    c17853g3.f66051m = null;
                    c17853g3.f66052n = null;
                    c19186f2 = c19186f3;
                    str2 = "10010";
                    c17853g2 = c17853g3;
                } else if (i4 != 3) {
                    if (i4 == 4) {
                        int iIntValue5 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, Constant.PROTOCOL_WEB_VIEW_ORIENTATION, (Object) 1)).intValue();
                        int iIntValue6 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, "countdown", (Object) 5)).intValue();
                        int iIntValue7 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, "end_cls", (Object) 1)).intValue();
                        int i5 = (extraMap.containsKey("allows_skip") && (iIntValue = ((Integer) AbstractC19247k.m78325a((Map) extraMap, "allows_skip", (Object) 0)).intValue()) != 0 && iIntValue == 1) ? 0 : 1;
                        c17853g2 = new C17853g();
                        c17853g2.f66039a = 0;
                        c17853g2.f66040b = 0;
                        c17853g2.f66041c = 0;
                        c17853g2.f66042d = null;
                        c17853g2.f66043e = iIntValue5;
                        c17853g2.f66044f = iIntValue6 * 1000;
                        c17853g2.f66045g = i5;
                        c17853g2.f66047i = 0;
                        c17853g2.f66046h = 0;
                        c17853g2.f66048j = null;
                        c17853g2.f66049k = false;
                        c17853g2.f66050l = iIntValue7;
                        c17853g2.f66051m = null;
                        c17853g2.f66052n = null;
                        c19186f2 = c19186f3;
                        str2 = "10010";
                        map2 = null;
                    }
                    c19186f2 = c19186f3;
                    str2 = "10010";
                    map2 = null;
                    c17853g = null;
                } else {
                    int iIntValue8 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, "v_m", (Object) 0)).intValue();
                    int iIntValue9 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, "s_c_t", (Object) (-1))).intValue();
                    String str6 = (String) AbstractC19247k.m78325a(extraMap, C4813k.f14651aF, "1");
                    char c = (c18016a == null || c18016a.f66597j != 67) ? (char) 0 : (!extraMap.containsKey("unit_type") || (obj = extraMap.get("unit_type")) == null || Integer.parseInt(obj.toString()) == 0) ? (char) 2 : (char) 1;
                    boolean z = c > 0 && c == 1;
                    c17853g2 = new C17853g();
                    c17853g2.f66039a = iIntValue8;
                    c17853g2.f66040b = iIntValue9;
                    c17853g2.f66041c = 0;
                    map2 = null;
                    c17853g2.f66042d = null;
                    c17853g2.f66043e = 0;
                    c17853g2.f66044f = 0;
                    c17853g2.f66045g = 0;
                    c17853g2.f66047i = 0;
                    c17853g2.f66046h = 0;
                    c17853g2.f66048j = str6;
                    c17853g2.f66049k = z;
                    c17853g2.f66050l = 0;
                    c17853g2.f66051m = null;
                    c17853g2.f66052n = null;
                    c19186f2 = c19186f3;
                }
                str2 = "10010";
            } else {
                int iIntValue10 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, C4813k.f14658aM, (Object) 0)).intValue();
                int iIntValue11 = ((Integer) AbstractC19247k.m78325a((Map) extraMap, "v_m", (Object) 0)).intValue();
                String nativeVideoAutoPlay = (String) AbstractC19247k.m78325a(extraMap, "video_autoplay", "1");
                boolean zEquals = TextUtils.equals("1", AbstractC19247k.m78326a(str, extraMap));
                if (zEquals) {
                    C18932l.m77862a().getClass();
                    jSONArrayM77863a = C18932l.m77863a(extraMap);
                } else {
                    jSONArrayM77863a = null;
                }
                if (!zEquals) {
                    if (sDMAdRequest != null && !TextUtils.isEmpty(sDMAdRequest.getNativeVideoAutoPlay())) {
                        nativeVideoAutoPlay = sDMAdRequest.getNativeVideoAutoPlay();
                    }
                    iIntValue11 = 0;
                }
                int adHeight2 = -2;
                if (sDMAdRequest != null) {
                    adWidth = sDMAdRequest.getAdWidth() != 0 ? sDMAdRequest.getAdWidth() : -1;
                    if (sDMAdRequest.getAdHeight() != 0) {
                        adHeight2 = sDMAdRequest.getAdHeight();
                    }
                }
                int i6 = adWidth;
                str2 = "10010";
                int i7 = i6;
                c19186f2 = c19186f3;
                if (i7 > 0 && i7 > (iM78280j = AbstractC19244h.m78280j(context))) {
                    i7 = iM78280j;
                }
                if (adHeight2 > 0 && adHeight2 > (iM78278i = AbstractC19244h.m78278i(context))) {
                    adHeight2 = iM78278i;
                }
                C17853g c17853g4 = new C17853g();
                c17853g4.f66039a = iIntValue11;
                c17853g4.f66040b = 0;
                c17853g4.f66041c = iIntValue10;
                map2 = null;
                c17853g4.f66042d = null;
                c17853g4.f66043e = 0;
                c17853g4.f66044f = 0;
                c17853g4.f66045g = 0;
                c17853g4.f66047i = adHeight2;
                c17853g4.f66046h = i7;
                c17853g4.f66048j = null;
                c17853g4.f66049k = false;
                c17853g4.f66050l = 0;
                c17853g4.f66051m = jSONArrayM77863a;
                c17853g4.f66052n = nativeVideoAutoPlay;
                c17853g2 = c17853g4;
            }
            c17853g = c17853g2;
        }
        c17620a.f65334o = c17853g;
        if (c18016a != null) {
            if (i2 == 0) {
                c18016a.f66608u = TextUtils.equals("1", AbstractC19247k.m78326a(str, extraMap));
                C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                if (c19181aM78058a != null) {
                    c18016a.f66607t = c19181aM78058a.f70645P;
                }
            } else if (i2 == 4) {
                Integer num = (Integer) AbstractC19247k.m78325a((Map) extraMap, Constant.PROTOCOL_WEB_VIEW_ORIENTATION, (Object) 1);
                num.getClass();
                HashMap map3 = new HashMap();
                map3.put(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, num);
                if (sDMAdRequest != null) {
                    map3.put(ATAdConst.KEY.AD_WIDTH, Integer.valueOf(sDMAdRequest.getAdWidth()));
                    map3.put(ATAdConst.KEY.AD_HEIGHT, Integer.valueOf(sDMAdRequest.getAdHeight()));
                }
                c18016a.f66606s = map3;
            }
        }
        if (c18016a == null) {
            String str7 = str2;
            StringBuilder sb = new StringBuilder("loadContext is not valid param1:true,param2:");
            sb.append(c18016a != null);
            c17620a.m76588a(AbstractC17996b.m77003a(str7, sb.toString()));
            return false;
        }
        ?? c17858l = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? map2 : new C17858l(c17620a.f65320a, c18016a, c19186f2) : new C17854h(c17620a.f65320a, c18016a, c19186f2) : new C17847a(c17620a.f65320a, c18016a, c19186f2) : new C17856j(c17620a.f65320a, c18016a, c19186f2) : new C17855i(c17620a.f65320a, c18016a, c19186f2);
        if (c17858l == 0) {
            c17620a.m76588a(AbstractC17996b.m77003a(str2, "not support format:" + c18016a.f66589b));
            return false;
        }
        Map<String, Object> customEventMap = sDMAdRequest != null ? sDMAdRequest.getCustomEventMap() : map2;
        if (customEventMap == null) {
            customEventMap = new HashMap<>();
        }
        c17858l.f66033h = customEventMap;
        c17858l.mo76830a(c17620a.f65334o);
        c17858l.f66037l = c17620a.f65338s;
        C17848b c17848b = new C17848b(c17858l, new C17799a(this, c17858l, c17620a));
        Map map4 = c17858l.f66033h;
        if (map4 == null || map4.isEmpty() || ((Integer) AbstractC19247k.m78325a(c17858l.f66033h, SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, (Object) 0)).intValue() != 1) {
            try {
                C18016a c18016a2 = c17858l.f66028c;
                if (c18016a2 == null || TextUtils.isEmpty(c18016a2.f66588a) || TextUtils.isEmpty(c17858l.f66028c.f66596i)) {
                    c17848b.mo76785a(new C17633f(C4691b.f13854i, C4691b.f13814B));
                } else {
                    C19023b c19023bM77905a = C19023b.m77905a();
                    C18016a c18016a3 = c17858l.f66028c;
                    c19023bM77905a.getClass();
                    String str8 = c18016a3.f66593f + "_ " + c18016a3.f66592e;
                    C19023b.m77905a().m77906a(str8).f66993a = System.currentTimeMillis();
                    C17944i.m76924a(c17858l.f66027b).m76926a(c17858l.f66028c, c17858l.f66036k, c17858l.f66029d, new C17851e(c17858l, str8, c17848b));
                }
            } catch (Throwable th) {
                th.printStackTrace();
                c17848b.mo76785a(new C17633f("-9999", th.getMessage()));
            }
            return false;
        }
        C17849c c17849c = new C17849c(c17848b);
        boolean zM76829a = AbstractC17852f.m76829a(c17858l.m76831b());
        AbstractC18142a.m77235a(c17858l.f66028c, c17858l.f66030e, c17858l.f66029d);
        if (zM76829a) {
            c17848b.mo76786b();
            return false;
        }
        if (c17858l.f66028c == null) {
            return false;
        }
        C17944i c17944iM76924a = C17944i.m76924a(c17858l.f66027b);
        C18073b c18073b = c17858l.f66030e;
        C18016a c18016a4 = c17858l.f66028c;
        C17853g c17853g5 = c17858l.f66029d;
        C17850d c17850d = new C17850d(c17849c);
        c17944iM76924a.getClass();
        C19202e c19202eM78157a = C19202e.m78157a();
        RunnableC17939d runnableC17939d = new RunnableC17939d(c17944iM76924a, c18073b, c18016a4, c17853g5, c17850d);
        c19202eM78157a.getClass();
        String name = Thread.currentThread().getName();
        c19202eM78157a.f70787a.getClass();
        if (TextUtils.equals(name, C19199b.m78150a(6))) {
            runnableC17939d.run();
            return false;
        }
        C19201d c19201d = new C19201d(runnableC17939d);
        Long.valueOf(System.currentTimeMillis() / 1000).intValue();
        c19202eM78157a.m78161a(c19201d, 6);
        return false;
    }
}
