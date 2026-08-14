package com.smartdigimkt.p1424v4;

import android.text.TextUtils;
import android.util.Pair;
import com.ali.user.mobile.app.constant.UTConstant;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.p212d.p214b.C5255e;
import com.anythink.core.p215e.C5273l;
import com.smartdigimkt.p1320e5.C17802d;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.sdk.api.AdError;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v4.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19112e implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final C17802d f70399a;

    public C19112e(String str, C17802d c17802d) {
        this.f70399a = c17802d;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
        this.f70399a.getClass();
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        try {
            Pair pairM78061a = m78061a(obj);
            C17995a c17995a = (C17995a) pairM78061a.first;
            if (c17995a != null) {
                this.f70399a.m76787a(c17995a);
            } else {
                this.f70399a.m76788a((List) pairM78061a.second);
            }
        } catch (Throwable th) {
            this.f70399a.m76787a(AbstractC17996b.m77003a("10008", "onLoadFinish in error." + th));
        }
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        this.f70399a.m76787a(AbstractC17996b.m77003a("10008", adError.getErrorInfo()));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020b A[Catch: all -> 0x014f, TryCatch #4 {all -> 0x014f, blocks: (B:29:0x0144, B:31:0x014a, B:33:0x0152, B:35:0x015a, B:39:0x0162, B:41:0x016f, B:43:0x0178, B:44:0x017e, B:46:0x018e, B:48:0x0194, B:49:0x01ac, B:75:0x0201, B:79:0x020d, B:76:0x0205, B:77:0x0208, B:78:0x020b, B:58:0x01d3, B:61:0x01dd, B:64:0x01e7, B:67:0x01f1), top: B:116:0x0144 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m78061a(Object obj) {
        Pair pair;
        String string;
        JSONArray jSONArray;
        String str;
        boolean z;
        C18147b c18147b;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        byte b;
        ArrayList arrayList = new ArrayList();
        String str2 = "10008";
        if (obj instanceof JSONObject) {
            JSONObject jSONObject3 = (JSONObject) obj;
            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("data");
            boolean z2 = false;
            int iOptInt = jSONObject3.optInt("code", 0);
            String strOptString = jSONObject3.optString("msg", "");
            if (iOptInt == 0 && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                int i = 0;
                while (true) {
                    C18147b c18147b2 = null;
                    if (i >= jSONArrayOptJSONArray.length()) {
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    try {
                        c18147b = new C18147b(jSONObjectOptJSONObject.optInt(UTConstant.Args.UT_PROPERTY_SUCCESS) == 1 ? true : z2, jSONObjectOptJSONObject.has(C5255e.a.f18114h) ? jSONObjectOptJSONObject.optDouble(C5255e.a.f18114h, 0.0d) : 0.0d, jSONObjectOptJSONObject.optString(C4591p.a.f12161c), jSONObjectOptJSONObject.optString("nurl"), jSONObjectOptJSONObject.optString("lurl"), jSONObjectOptJSONObject.optString("burl"), jSONObjectOptJSONObject.optString("err_msg"));
                        c18147b.f67463n = jSONObjectOptJSONObject.optString("cur");
                        c18147b.f67464o = jSONObjectOptJSONObject.optString("unit_id");
                        c18147b.f67465p = jSONObjectOptJSONObject.optInt("nw_firm_id");
                        c18147b.f67462m = jSONObjectOptJSONObject.optInt("err_code");
                        c18147b.f67466q = jSONObjectOptJSONObject.optLong("expire");
                        c18147b.f67467r = jSONObjectOptJSONObject.optLong("out_data_time");
                        c18147b.f67470u = jSONObjectOptJSONObject.optBoolean("is_send_winurl");
                        c18147b.f67473x = jSONObjectOptJSONObject.optString(C4591p.a.f12165g);
                        c18147b.f67468s = jSONObjectOptJSONObject.optString("tp_bid_id");
                        c18147b.f67474y = jSONObjectOptJSONObject.optString("burl_win");
                        c18147b.f67475z = jSONObjectOptJSONObject.optString("ad_source_id");
                        jSONArray = jSONArrayOptJSONArray;
                        str = str2;
                    } catch (Throwable unused) {
                        jSONArray = jSONArrayOptJSONArray;
                        str = str2;
                    }
                    try {
                        c18147b.f67445A = jSONObjectOptJSONObject.optDouble("cur_rate", 0.0d);
                        c18147b.f67446B = jSONObjectOptJSONObject.optDouble("ecpm_api", 0.0d);
                        c18147b.f67447C = jSONObjectOptJSONObject.optDouble("cny_ecpm_api", 0.0d);
                        c18147b.f67448D = jSONObjectOptJSONObject.optString(C4813k.f14638T);
                        c18147b.f67469t = jSONObjectOptJSONObject.optString("req_url", "");
                        c18147b.f67443k = jSONObjectOptJSONObject.optInt("bd_type", 1);
                        double dOptDouble = jSONObjectOptJSONObject.optDouble(C4813k.f14687ap, c18147b.f67435c);
                        c18147b.f67436d = dOptDouble;
                        c18147b.f67434b = jSONObjectOptJSONObject.optDouble("origin_price", dOptDouble);
                        c18147b.f67444l = jSONObjectOptJSONObject.optDouble("cny_price", 0.0d);
                        int i2 = c18147b.f67465p;
                        if (i2 == 1) {
                            jSONObject = jSONObjectOptJSONObject;
                            try {
                                double d = c18147b.f67446B;
                                if (d > 0.0d) {
                                    c18147b.f67435c = d;
                                    c18147b.f67436d = d;
                                }
                                double d2 = c18147b.f67447C;
                                if (d2 > 0.0d) {
                                    c18147b.f67444l = d2;
                                }
                            } catch (Throwable unused2) {
                                z = false;
                            }
                        } else {
                            jSONObject = jSONObjectOptJSONObject;
                        }
                        if (i2 == 66) {
                            jSONObject2 = jSONObject;
                            c18147b.f67450F = jSONObject2.optDouble("a_r", 0.0d);
                        } else {
                            jSONObject2 = jSONObject;
                        }
                        Object objOpt = jSONObject2.opt("request_id");
                        if (objOpt != null) {
                            c18147b.f67449E = objOpt.toString();
                        }
                        c18147b.f67451G = jSONObject2.optJSONObject("adx_ctrl");
                        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(C5273l.a.f18660aB);
                        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                            c18147b.f67452H = jSONObjectOptJSONObject2.optString(C4813k.f14665aT);
                            c18147b.f67454J = jSONObjectOptJSONObject2.optString("cny_e_c");
                            c18147b.f67453I = jSONObjectOptJSONObject2.optInt("id");
                        }
                        c18147b.f67455K = jSONObject2.optInt("adx_mtg_mix_type", -1);
                        String strOptString2 = jSONObject2.optString("deal_type", "");
                        c18147b.f67456L = strOptString2;
                        int iHashCode = strOptString2.hashCode();
                        if (iHashCode == 0) {
                            if (strOptString2.equals("")) {
                                b = 3;
                            }
                            if (b != 0) {
                            }
                            c18147b.f67458N = jSONObject2.optString("deal_id", "");
                            z = false;
                            c18147b.f67459O = jSONObject2.optInt("deal_pri", 0);
                            c18147b.f67442j = jSONObject2.optString("origin_request_id", "");
                            c18147b.f67460P = jSONObject2.optString("x_c", "");
                            c18147b.f67461Q = jSONObject2.optJSONObject(C4591p.a.f12165g);
                            c18147b2 = c18147b;
                        } else if (iHashCode == 2545) {
                            if (strOptString2.equals(C4605ad.f12424A)) {
                                b = 2;
                            }
                            if (b != 0) {
                            }
                            c18147b.f67458N = jSONObject2.optString("deal_id", "");
                            z = false;
                            c18147b.f67459O = jSONObject2.optInt("deal_pri", 0);
                            c18147b.f67442j = jSONObject2.optString("origin_request_id", "");
                            c18147b.f67460P = jSONObject2.optString("x_c", "");
                            c18147b.f67461Q = jSONObject2.optJSONObject(C4591p.a.f12165g);
                            c18147b2 = c18147b;
                        } else if (iHashCode != 2548) {
                            b = (iHashCode == 79054 && strOptString2.equals(C4605ad.f12430y)) ? (byte) 0 : (byte) -1;
                            if (b != 0) {
                                c18147b.f67457M = 3;
                            } else if (b == 1) {
                                c18147b.f67457M = 2;
                            } else if (b != 2) {
                                c18147b.f67457M = 0;
                            } else {
                                c18147b.f67457M = 1;
                            }
                            c18147b.f67458N = jSONObject2.optString("deal_id", "");
                            z = false;
                            try {
                                c18147b.f67459O = jSONObject2.optInt("deal_pri", 0);
                                c18147b.f67442j = jSONObject2.optString("origin_request_id", "");
                                c18147b.f67460P = jSONObject2.optString("x_c", "");
                                c18147b.f67461Q = jSONObject2.optJSONObject(C4591p.a.f12165g);
                                c18147b2 = c18147b;
                            } catch (Throwable unused3) {
                            }
                        } else {
                            if (strOptString2.equals(C4605ad.f12431z)) {
                                b = 1;
                            }
                            if (b != 0) {
                            }
                            c18147b.f67458N = jSONObject2.optString("deal_id", "");
                            z = false;
                            c18147b.f67459O = jSONObject2.optInt("deal_pri", 0);
                            c18147b.f67442j = jSONObject2.optString("origin_request_id", "");
                            c18147b.f67460P = jSONObject2.optString("x_c", "");
                            c18147b.f67461Q = jSONObject2.optJSONObject(C4591p.a.f12165g);
                            c18147b2 = c18147b;
                        }
                    } catch (Throwable unused4) {
                        z = z2;
                    }
                    if (c18147b2 != null) {
                        if (!TextUtils.isEmpty(c18147b2.f67438f)) {
                            if (!TextUtils.isEmpty(c18147b2.f67464o)) {
                                JSONObject jSONObject4 = new JSONObject();
                                try {
                                    jSONObject4.put("unit_id", c18147b2.f67464o);
                                    jSONObject4.put(MUSAppMonitor.ERROR_MSG, c18147b2.f67438f);
                                    jSONArray2.put(jSONObject4);
                                } catch (Throwable unused5) {
                                }
                            }
                        } else {
                            arrayList.add(c18147b2);
                        }
                    }
                    i++;
                    z2 = z;
                    str2 = str;
                    jSONArrayOptJSONArray = jSONArray;
                }
                String str3 = str2;
                if (!arrayList.isEmpty()) {
                    return new Pair(null, arrayList);
                }
                if (jSONArray2.length() <= 0) {
                    string = "parse bidding result failed.";
                } else {
                    string = jSONArray2.toString();
                }
                pair = new Pair(AbstractC17996b.m77003a(str3, string), arrayList);
            } else {
                pair = new Pair(AbstractC17996b.m77003a("10008", iOptInt + TextNode.PADDING_TEXT + strOptString), arrayList);
            }
            return pair;
        }
        return new Pair(AbstractC17996b.m77003a("10008", "The result is not a JSONObject."), arrayList);
    }
}
