package p007cj.mobile;

import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: renamed from: cj.mobile._0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1439_0 {

    /* JADX INFO: renamed from: cj.mobile._0$_a */
    public static class _a {

        /* JADX INFO: renamed from: _a */
        public final boolean f195_a;

        /* JADX INFO: renamed from: _b */
        public final C1691_r f196_b;

        /* JADX INFO: renamed from: _c */
        public final AdError f197_c;

        public _a(boolean z, C1691_r c1691_r, AdErrorImpl adErrorImpl) {
            this.f195_a = z;
            this.f196_b = c1691_r;
            this.f197_c = adErrorImpl;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static _ig m364_a(JSONObject jSONObject) {
        ArrayList arrayList;
        int length;
        _kv _kvVar = null;
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1145_c("1"));
        if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                String strOptString = jSONObjectOptJSONObject.optString(C1699_z.m1146_d("1"));
                if (!TextUtils.isEmpty(strOptString)) {
                    _jw _jwVar = new _jw();
                    _jwVar.f1547_a = strOptString;
                    _jwVar.f1548_b = jSONObjectOptJSONObject.optInt(C1699_z.m1146_d("2"));
                    _jwVar.f1549_c = jSONObjectOptJSONObject.optInt(C1699_z.m1146_d("3"));
                    jSONObjectOptJSONObject.optString(C1699_z.m1146_d("5"));
                    arrayList.add(_jwVar);
                }
            }
            if (arrayList.isEmpty()) {
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C1699_z.m1145_c("2"));
        if (jSONObjectOptJSONObject2 != null) {
            String strOptString2 = jSONObjectOptJSONObject2.optString(C1699_z.m1146_d("1"));
            if (!TextUtils.isEmpty(strOptString2)) {
                _kvVar = new _kv();
                _kvVar.f1716_a = strOptString2;
                _kvVar.f1718_c = jSONObjectOptJSONObject2.optInt(C1699_z.m1146_d("2"));
                _kvVar.f1719_d = jSONObjectOptJSONObject2.optInt(C1699_z.m1146_d("3"));
                _kvVar.f1720_e = jSONObjectOptJSONObject2.optInt(C1699_z.m1146_d("4"));
                jSONObjectOptJSONObject2.optString(C1699_z.m1146_d("5"));
                _kvVar.f1717_b = jSONObjectOptJSONObject2.optString(C1699_z.m1146_d("6"));
            }
        }
        _ig _igVar = new _ig();
        _igVar.f1396_a = jSONObject.optString(C1699_z.m1145_c("3"));
        _igVar.f1397_b = jSONObject.optString(C1699_z.m1145_c("4"));
        _igVar.f1398_c = jSONObject.optString(C1699_z.m1145_c("5"));
        _igVar.f1399_d = jSONObject.optString(C1699_z.m1145_c("6"));
        _igVar.f1402_g = jSONObject.optString(C1699_z.m1145_c("7"));
        _igVar.f1403_h = jSONObject.optString(C1699_z.m1145_c("8"));
        _igVar.f1404_i = jSONObject.optString(C1699_z.m1145_c("9"));
        _igVar.f1400_e = arrayList;
        _igVar.f1401_f = _kvVar;
        return _igVar;
    }

    /* JADX INFO: renamed from: _b */
    public static AppInfo m366_b(JSONObject jSONObject) {
        _p5 _p5Var = null;
        if (jSONObject == null) {
            return null;
        }
        AppInfo appInfo = new AppInfo();
        appInfo.setIcon_url(jSONObject.optString(C1699_z.m1147_e("1")));
        appInfo.setName(jSONObject.optString(C1699_z.m1147_e("2")));
        appInfo.setPackage_name(jSONObject.optString(C1699_z.m1147_e("3")));
        appInfo.setAppVersion(jSONObject.optString(C1699_z.m1147_e("4")));
        appInfo.setDevelopers(jSONObject.optString(C1699_z.m1147_e("5")));
        appInfo.setPrivacyProtocolUrl(jSONObject.optString(C1699_z.m1147_e("6")));
        appInfo.setPermissionProtocolUrl(jSONObject.optString(C1699_z.m1147_e("7")));
        appInfo.setFunctionDescUrl(jSONObject.optString(C1699_z.m1147_e("8")));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C1699_z.m1147_e("9"));
        if (jSONObjectOptJSONObject != null) {
            _p5Var = new _p5();
            LinkedHashMap linkedHashMap = C1699_z.f2445_g;
            int iOptInt = jSONObjectOptJSONObject.optInt(C1973_a.m1212_a((String) linkedHashMap.get("1")));
            String strOptString = jSONObjectOptJSONObject.optString(C1973_a.m1212_a((String) linkedHashMap.get("2")));
            String strOptString2 = jSONObjectOptJSONObject.optString(C1973_a.m1212_a((String) linkedHashMap.get("3")));
            String strOptString3 = jSONObjectOptJSONObject.optString(C1973_a.m1212_a((String) linkedHashMap.get("4")));
            String strOptString4 = jSONObjectOptJSONObject.optString(C1973_a.m1212_a((String) linkedHashMap.get("5")));
            _p5Var.f2340_a = iOptInt;
            _p5Var.f2341_b = strOptString;
            _p5Var.f2342_c = strOptString2;
            _p5Var.f2343_d = strOptString3;
            _p5Var.f2344_e = strOptString4;
        }
        appInfo.setWechatExt(_p5Var);
        return appInfo;
    }

    /* JADX INFO: renamed from: _b */
    public static HashMap m367_b(String str) {
        HashMap map = new HashMap();
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("sundryParams");
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.optString(next));
                    }
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: _a */
    public static C1587_i m363_a(String str) {
        ArrayList arrayList;
        try {
            str = C1973_a.m1214_a(_oa.m1014_a(), Base64.decode(str, 2));
        } catch (Exception unused) {
        }
        try {
            C1587_i c1587_i = new C1587_i();
            JSONObject jSONObject = new JSONObject(str);
            c1587_i.f1341_a = jSONObject.optInt(C1699_z.m1148_f("1"));
            c1587_i.f1342_b = jSONObject.optInt(C1699_z.m1148_f("2"), 1501);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1148_f("19"));
            HashMap map = null;
            if (jSONArrayOptJSONArray == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                }
            }
            c1587_i.f1347_g = arrayList;
            c1587_i.f1348_h = jSONObject.optInt(C1699_z.m1148_f("3"), 1501);
            c1587_i.f1344_d = jSONObject.optBoolean(C1699_z.m1148_f("4"));
            c1587_i.f1345_e = jSONObject.optInt(C1699_z.m1148_f("5"));
            c1587_i.f1346_f = jSONObject.optInt(C1699_z.m1148_f("6"));
            c1587_i.f1343_c = jSONObject.optInt(C1699_z.m1148_f("7"), 1);
            c1587_i.f1354_n = jSONObject.optBoolean(C1699_z.m1148_f("25"), false);
            c1587_i.f1349_i = jSONObject.optBoolean(C1699_z.m1148_f("8"));
            c1587_i.f1350_j = jSONObject.optInt(C1699_z.m1148_f("9"));
            c1587_i.f1351_k = jSONObject.optLong(C1699_z.m1148_f("10"));
            c1587_i.f1352_l = jSONObject.optInt(C1699_z.m1148_f(AgooConstants.ACK_BODY_NULL));
            c1587_i.f1353_m = jSONObject.optBoolean(C1699_z.m1148_f(AgooConstants.ACK_PACK_NULL));
            c1587_i.f1355_o = jSONObject.optBoolean(C1699_z.m1148_f(AgooConstants.ACK_FLAG_NULL));
            c1587_i.f1356_p = jSONObject.optBoolean(C1699_z.m1148_f(AgooConstants.ACK_PACK_NOBIND));
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(C1699_z.m1148_f(AgooConstants.ACK_PACK_ERROR));
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
                }
            }
            c1587_i.f1357_q = arrayList2;
            c1587_i.f1358_r = (float) jSONObject.optDouble(C1699_z.m1148_f("17"), 36.0d);
            c1587_i.f1359_s = (float) jSONObject.optDouble(C1699_z.m1148_f("18"), 36.0d);
            c1587_i.f1360_t = (float) jSONObject.optDouble(C1699_z.m1148_f(AgooConstants.REPORT_DUPLICATE_FAIL), 3.0d);
            c1587_i.f1361_u = (float) jSONObject.optDouble(C1699_z.m1148_f(AgooConstants.REPORT_NOT_ENCRYPT), 3.0d);
            c1587_i.f1362_v = jSONObject.optBoolean(C1699_z.m1148_f("20"), false);
            c1587_i.f1363_w = jSONObject.optBoolean(C1699_z.m1148_f(AgooConstants.REPORT_MESSAGE_NULL), false);
            String strOptString = jSONObject.optString(C1699_z.m1148_f(AgooConstants.REPORT_ENCRYPT_FAIL));
            try {
                if (!TextUtils.isEmpty(strOptString)) {
                    HashMap map2 = new HashMap();
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.optString(next));
                    }
                    map = map2;
                }
            } catch (Exception unused2) {
            }
            c1587_i.f1364_x = map;
            return c1587_i;
        } catch (Exception unused3) {
            return new C1587_i();
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m365_a(JSONObject jSONObject, C1522_f c1522_f) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("imp");
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("0");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
            }
            c1522_f.f906_o = arrayList;
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (TextUtils.isDigitsOnly(next) && Long.parseLong(next) != 0) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(next);
                    ArrayList arrayList2 = new ArrayList();
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
                        }
                    }
                    map.put(Long.valueOf(next), arrayList2);
                }
            }
            c1522_f.f907_p = map;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static _a m361_a(C1691_r c1691_r, AdSlot adSlot) {
        String strM647_k;
        boolean zM656_t;
        if (adSlot == null) {
            AdErrorImpl adErrorImpl = new AdErrorImpl();
            adErrorImpl.f2470_a = 10010;
            adErrorImpl.f2471_b = PtgErrorCode.AD_SLOT_ERROR();
            return new _a(false, null, adErrorImpl);
        }
        List<C1522_f> list = c1691_r.f2358_a;
        if (list == null || list.isEmpty()) {
            AdErrorImpl adErrorImpl2 = new AdErrorImpl();
            adErrorImpl2.f2470_a = 10002;
            adErrorImpl2.f2471_b = PtgErrorCode.AD_DATA_ERROR();
            return new _a(false, null, adErrorImpl2);
        }
        int iMo1140_w = adSlot.mo1140_w();
        C1522_f c1522_f = list.get(0);
        if (c1522_f != null) {
            strM647_k = c1522_f.m647_k();
            zM656_t = c1522_f.m656_t();
        } else {
            strM647_k = "";
            zM656_t = false;
        }
        if (adSlot.isSelfRender()) {
            return new _a(true, c1691_r, null);
        }
        if (6 == iMo1140_w) {
            if ("101".equals(strM647_k)) {
                return new _a(true, c1691_r, null);
            }
            AdErrorImpl adErrorImpl3 = new AdErrorImpl();
            adErrorImpl3.f2470_a = 10027;
            adErrorImpl3.f2471_b = PtgErrorCode.AD_STYLE_ERROR();
            return new _a(false, null, adErrorImpl3);
        }
        if (8 == iMo1140_w) {
            int[] iArrM788_b = _ii.m788_b(6);
            int length = iArrM788_b.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                int i2 = iArrM788_b[i];
                if (_ij.m789_a(i2).equals(strM647_k)) {
                    if (zM656_t ? _ij.m791_c(i2) : _ij.m790_b(i2)) {
                        return new _a(true, c1691_r, null);
                    }
                } else {
                    i++;
                }
            }
            AdErrorImpl adErrorImpl4 = new AdErrorImpl();
            adErrorImpl4.f2470_a = 10027;
            adErrorImpl4.f2471_b = PtgErrorCode.AD_STYLE_ERROR();
            return new _a(false, null, adErrorImpl4);
        }
        if (5 == iMo1140_w) {
            int[] iArrM788_b2 = _ii.m788_b(7);
            int length2 = iArrM788_b2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                int i4 = iArrM788_b2[i3];
                if (_ih.m784_a(i4).equals(strM647_k)) {
                    if (zM656_t ? _ih.m786_c(i4) : _ih.m785_b(i4)) {
                        return new _a(true, c1691_r, null);
                    }
                } else {
                    i3++;
                }
            }
            AdErrorImpl adErrorImpl5 = new AdErrorImpl();
            adErrorImpl5.f2470_a = 10027;
            adErrorImpl5.f2471_b = PtgErrorCode.AD_STYLE_ERROR();
            return new _a(false, null, adErrorImpl5);
        }
        if (7 == iMo1140_w) {
            if ("201".equals(strM647_k)) {
                return new _a(true, c1691_r, null);
            }
            AdErrorImpl adErrorImpl6 = new AdErrorImpl();
            adErrorImpl6.f2470_a = 10027;
            adErrorImpl6.f2471_b = PtgErrorCode.AD_STYLE_ERROR();
            return new _a(false, null, adErrorImpl6);
        }
        if (100 != iMo1140_w) {
            AdErrorImpl adErrorImpl7 = new AdErrorImpl();
            adErrorImpl7.f2470_a = 10027;
            adErrorImpl7.f2471_b = PtgErrorCode.AD_STYLE_ERROR();
            return new _a(false, null, adErrorImpl7);
        }
        if ("401".equals(strM647_k)) {
            return new _a(true, c1691_r, null);
        }
        AdErrorImpl adErrorImpl8 = new AdErrorImpl();
        adErrorImpl8.f2470_a = 10027;
        adErrorImpl8.f2471_b = PtgErrorCode.AD_STYLE_ERROR();
        return new _a(false, null, adErrorImpl8);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02c7 A[Catch: Exception -> 0x0082, TryCatch #18 {Exception -> 0x0082, blocks: (B:3:0x001b, B:5:0x0074, B:8:0x0085, B:10:0x00a5, B:14:0x00ac, B:99:0x02b6, B:101:0x02c7, B:103:0x02d9, B:105:0x02f2, B:111:0x035e, B:113:0x037d, B:115:0x03ac, B:118:0x03d0, B:120:0x03d6, B:121:0x03e0, B:124:0x03f2, B:126:0x03f8, B:127:0x0402, B:130:0x0416, B:132:0x041c, B:133:0x0426, B:136:0x043a, B:138:0x0440, B:139:0x044a, B:141:0x045e, B:142:0x0462, B:144:0x0468, B:147:0x0482, B:149:0x0488, B:150:0x0492, B:151:0x049e, B:154:0x04d2, B:156:0x04d8, B:157:0x04e2, B:160:0x04f6, B:162:0x04fc, B:163:0x0506, B:169:0x0567, B:172:0x0578, B:174:0x0591, B:176:0x0597, B:179:0x05bc, B:171:0x056e, B:110:0x0357, B:180:0x05e8, B:182:0x05f4, B:184:0x05fb, B:186:0x05ff, B:188:0x0610), top: B:237:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x037d A[Catch: Exception -> 0x0082, TryCatch #18 {Exception -> 0x0082, blocks: (B:3:0x001b, B:5:0x0074, B:8:0x0085, B:10:0x00a5, B:14:0x00ac, B:99:0x02b6, B:101:0x02c7, B:103:0x02d9, B:105:0x02f2, B:111:0x035e, B:113:0x037d, B:115:0x03ac, B:118:0x03d0, B:120:0x03d6, B:121:0x03e0, B:124:0x03f2, B:126:0x03f8, B:127:0x0402, B:130:0x0416, B:132:0x041c, B:133:0x0426, B:136:0x043a, B:138:0x0440, B:139:0x044a, B:141:0x045e, B:142:0x0462, B:144:0x0468, B:147:0x0482, B:149:0x0488, B:150:0x0492, B:151:0x049e, B:154:0x04d2, B:156:0x04d8, B:157:0x04e2, B:160:0x04f6, B:162:0x04fc, B:163:0x0506, B:169:0x0567, B:172:0x0578, B:174:0x0591, B:176:0x0597, B:179:0x05bc, B:171:0x056e, B:110:0x0357, B:180:0x05e8, B:182:0x05f4, B:184:0x05fb, B:186:0x05ff, B:188:0x0610), top: B:237:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x045e A[Catch: Exception -> 0x0082, TryCatch #18 {Exception -> 0x0082, blocks: (B:3:0x001b, B:5:0x0074, B:8:0x0085, B:10:0x00a5, B:14:0x00ac, B:99:0x02b6, B:101:0x02c7, B:103:0x02d9, B:105:0x02f2, B:111:0x035e, B:113:0x037d, B:115:0x03ac, B:118:0x03d0, B:120:0x03d6, B:121:0x03e0, B:124:0x03f2, B:126:0x03f8, B:127:0x0402, B:130:0x0416, B:132:0x041c, B:133:0x0426, B:136:0x043a, B:138:0x0440, B:139:0x044a, B:141:0x045e, B:142:0x0462, B:144:0x0468, B:147:0x0482, B:149:0x0488, B:150:0x0492, B:151:0x049e, B:154:0x04d2, B:156:0x04d8, B:157:0x04e2, B:160:0x04f6, B:162:0x04fc, B:163:0x0506, B:169:0x0567, B:172:0x0578, B:174:0x0591, B:176:0x0597, B:179:0x05bc, B:171:0x056e, B:110:0x0357, B:180:0x05e8, B:182:0x05f4, B:184:0x05fb, B:186:0x05ff, B:188:0x0610), top: B:237:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0591 A[Catch: Exception -> 0x0082, TryCatch #18 {Exception -> 0x0082, blocks: (B:3:0x001b, B:5:0x0074, B:8:0x0085, B:10:0x00a5, B:14:0x00ac, B:99:0x02b6, B:101:0x02c7, B:103:0x02d9, B:105:0x02f2, B:111:0x035e, B:113:0x037d, B:115:0x03ac, B:118:0x03d0, B:120:0x03d6, B:121:0x03e0, B:124:0x03f2, B:126:0x03f8, B:127:0x0402, B:130:0x0416, B:132:0x041c, B:133:0x0426, B:136:0x043a, B:138:0x0440, B:139:0x044a, B:141:0x045e, B:142:0x0462, B:144:0x0468, B:147:0x0482, B:149:0x0488, B:150:0x0492, B:151:0x049e, B:154:0x04d2, B:156:0x04d8, B:157:0x04e2, B:160:0x04f6, B:162:0x04fc, B:163:0x0506, B:169:0x0567, B:172:0x0578, B:174:0x0591, B:176:0x0597, B:179:0x05bc, B:171:0x056e, B:110:0x0357, B:180:0x05e8, B:182:0x05f4, B:184:0x05fb, B:186:0x05ff, B:188:0x0610), top: B:237:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05f4 A[Catch: Exception -> 0x0082, TryCatch #18 {Exception -> 0x0082, blocks: (B:3:0x001b, B:5:0x0074, B:8:0x0085, B:10:0x00a5, B:14:0x00ac, B:99:0x02b6, B:101:0x02c7, B:103:0x02d9, B:105:0x02f2, B:111:0x035e, B:113:0x037d, B:115:0x03ac, B:118:0x03d0, B:120:0x03d6, B:121:0x03e0, B:124:0x03f2, B:126:0x03f8, B:127:0x0402, B:130:0x0416, B:132:0x041c, B:133:0x0426, B:136:0x043a, B:138:0x0440, B:139:0x044a, B:141:0x045e, B:142:0x0462, B:144:0x0468, B:147:0x0482, B:149:0x0488, B:150:0x0492, B:151:0x049e, B:154:0x04d2, B:156:0x04d8, B:157:0x04e2, B:160:0x04f6, B:162:0x04fc, B:163:0x0506, B:169:0x0567, B:172:0x0578, B:174:0x0591, B:176:0x0597, B:179:0x05bc, B:171:0x056e, B:110:0x0357, B:180:0x05e8, B:182:0x05f4, B:184:0x05fb, B:186:0x05ff, B:188:0x0610), top: B:237:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x05fb A[Catch: Exception -> 0x0082, TryCatch #18 {Exception -> 0x0082, blocks: (B:3:0x001b, B:5:0x0074, B:8:0x0085, B:10:0x00a5, B:14:0x00ac, B:99:0x02b6, B:101:0x02c7, B:103:0x02d9, B:105:0x02f2, B:111:0x035e, B:113:0x037d, B:115:0x03ac, B:118:0x03d0, B:120:0x03d6, B:121:0x03e0, B:124:0x03f2, B:126:0x03f8, B:127:0x0402, B:130:0x0416, B:132:0x041c, B:133:0x0426, B:136:0x043a, B:138:0x0440, B:139:0x044a, B:141:0x045e, B:142:0x0462, B:144:0x0468, B:147:0x0482, B:149:0x0488, B:150:0x0492, B:151:0x049e, B:154:0x04d2, B:156:0x04d8, B:157:0x04e2, B:160:0x04f6, B:162:0x04fc, B:163:0x0506, B:169:0x0567, B:172:0x0578, B:174:0x0591, B:176:0x0597, B:179:0x05bc, B:171:0x056e, B:110:0x0357, B:180:0x05e8, B:182:0x05f4, B:184:0x05fb, B:186:0x05ff, B:188:0x0610), top: B:237:0x001b }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static _a m362_a(AdSlot adSlot, String str) {
        String str2;
        C1691_r c1691_r;
        double d;
        String str3;
        String str4;
        String strOptString;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        boolean zOptBoolean3;
        int iOptInt;
        float f;
        int i;
        _f0 _f0Var;
        String strOptString2;
        double d2;
        String str5;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        float f2;
        int i3;
        _f0 _f0Var2;
        _ba _baVar;
        String str6;
        _fi _fiVar;
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        HashMap map;
        float f3;
        String str12;
        String str13;
        String str14;
        _fi _fiVar2;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        String strDecode;
        JSONObject jSONObjectOptJSONObject;
        C1634_l c1634_l;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONArray jSONArrayOptJSONArray4;
        JSONArray jSONArrayOptJSONArray5;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray6;
        JSONArray jSONArrayOptJSONArray7;
        double d3;
        String str15;
        float fOptDouble;
        int iOptInt2;
        JSONObject jSONObjectOptJSONObject3;
        _ba _baVar2;
        String str16 = "9";
        String str17 = "10";
        String str18 = "8";
        String str19 = "7";
        String str20 = "5";
        C1691_r c1691_r2 = new C1691_r();
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString3 = jSONObject.optString(C1699_z.m1143_a("1"));
            c1691_r2.f2361_d = strOptString3;
            c1691_r2.f2362_e = jSONObject.optInt(C1699_z.m1143_a("2"));
            c1691_r2.f2363_f = jSONObject.optString(C1699_z.m1143_a("3"));
            c1691_r2.f2360_c = jSONObject.optLong(C1699_z.m1143_a("4"));
            c1691_r2.f2359_b = jSONObject.optString(C1699_z.m1143_a("5"));
            c1691_r2.f2365_h = jSONObject.optLong(C1699_z.m1143_a("6"));
            c1691_r2.f2366_i = jSONObject.optString(C1699_z.m1143_a("7"));
            if (c1691_r2.f2365_h == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1691_r2.f2365_h = jCurrentTimeMillis;
                jSONObject.put(C1699_z.m1143_a("6"), jCurrentTimeMillis);
            }
            c1691_r2.f2364_g = jSONObject.toString();
            C1587_i c1587_iM363_a = m363_a(jSONObject.optString(C1699_z.m1143_a("8")));
            HashMap mapM367_b = m367_b(c1691_r2.f2366_i);
            mapM367_b.put("iReportM", String.valueOf(c1587_iM363_a.m769_d() && c1587_iM363_a.f1353_m));
            try {
                String strOptString4 = jSONObject.optString(C1699_z.m1143_a("10"));
                if (TextUtils.isEmpty(strOptString4)) {
                    str2 = "";
                    c1691_r = c1691_r2;
                    d2 = 0.3d;
                    str5 = str2;
                    strOptString2 = str5;
                    str6 = strOptString2;
                    _baVar = null;
                    _f0Var2 = null;
                    _fiVar = null;
                    f2 = 0.1f;
                    z = false;
                    z2 = false;
                    z3 = false;
                    i2 = 0;
                    i3 = 0;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strOptString4);
                    String strOptString5 = jSONObject2.optString(C1973_a.m1212_a("bGlua01vZGU="));
                    str2 = "";
                    try {
                        strOptString2 = jSONObject2.optString(C1973_a.m1212_a("bGlua1NpZ24="));
                        try {
                            strOptString = jSONObject2.optString("pms");
                            str15 = strOptString5;
                            try {
                                zOptBoolean = jSONObject2.optBoolean("reportDpState", false);
                            } catch (Exception unused) {
                                c1691_r = c1691_r2;
                                d = 0.3d;
                                str3 = strOptString2;
                                str4 = str15;
                                zOptBoolean = false;
                                zOptBoolean2 = false;
                                zOptBoolean3 = false;
                                iOptInt = 0;
                                f = 0.1f;
                                i = 0;
                                _f0Var = null;
                                strOptString2 = str3;
                                d2 = d;
                                str5 = strOptString;
                                z = zOptBoolean;
                                z2 = zOptBoolean2;
                                z3 = zOptBoolean3;
                                i2 = iOptInt;
                                f2 = f;
                                i3 = i;
                                _f0Var2 = _f0Var;
                                _baVar = null;
                                str6 = str4;
                                _fiVar = null;
                                ArrayList arrayList2 = new ArrayList();
                                jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
                                if (jSONArrayOptJSONArray != null) {
                                }
                                arrayList = arrayList2;
                                C1691_r c1691_r3 = c1691_r;
                                c1691_r3.f2358_a = arrayList;
                                if (!arrayList.isEmpty()) {
                                }
                            }
                            try {
                                zOptBoolean2 = jSONObject2.optBoolean("applyConfig", false);
                                try {
                                    zOptBoolean3 = jSONObject2.optBoolean("reportAcs", false);
                                    c1691_r = c1691_r2;
                                    double dOptDouble = 0.3d;
                                    try {
                                        dOptDouble = jSONObject2.optDouble("blurThreshold", 0.3d);
                                        d = dOptDouble;
                                    } catch (Exception unused2) {
                                        d = dOptDouble;
                                    }
                                } catch (Exception unused3) {
                                    c1691_r = c1691_r2;
                                    d = 0.3d;
                                    str3 = strOptString2;
                                    str4 = str15;
                                    zOptBoolean3 = false;
                                    iOptInt = 0;
                                    f = 0.1f;
                                    i = 0;
                                    _f0Var = null;
                                    strOptString2 = str3;
                                    d2 = d;
                                    str5 = strOptString;
                                    z = zOptBoolean;
                                    z2 = zOptBoolean2;
                                    z3 = zOptBoolean3;
                                    i2 = iOptInt;
                                    f2 = f;
                                    i3 = i;
                                    _f0Var2 = _f0Var;
                                    _baVar = null;
                                    str6 = str4;
                                    _fiVar = null;
                                    ArrayList arrayList22 = new ArrayList();
                                    jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
                                    if (jSONArrayOptJSONArray != null) {
                                    }
                                    arrayList = arrayList22;
                                    C1691_r c1691_r32 = c1691_r;
                                    c1691_r32.f2358_a = arrayList;
                                    if (!arrayList.isEmpty()) {
                                    }
                                }
                            } catch (Exception unused4) {
                                c1691_r = c1691_r2;
                                d = 0.3d;
                                str3 = strOptString2;
                                str4 = str15;
                                zOptBoolean2 = false;
                                zOptBoolean3 = false;
                                iOptInt = 0;
                                f = 0.1f;
                                i = 0;
                                _f0Var = null;
                                strOptString2 = str3;
                                d2 = d;
                                str5 = strOptString;
                                z = zOptBoolean;
                                z2 = zOptBoolean2;
                                z3 = zOptBoolean3;
                                i2 = iOptInt;
                                f2 = f;
                                i3 = i;
                                _f0Var2 = _f0Var;
                                _baVar = null;
                                str6 = str4;
                                _fiVar = null;
                                ArrayList arrayList222 = new ArrayList();
                                jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
                                if (jSONArrayOptJSONArray != null) {
                                }
                                arrayList = arrayList222;
                                C1691_r c1691_r322 = c1691_r;
                                c1691_r322.f2358_a = arrayList;
                                if (!arrayList.isEmpty()) {
                                }
                            }
                            try {
                                iOptInt = jSONObject2.optInt("loadExpose", 0);
                                try {
                                    fOptDouble = (float) jSONObject2.optDouble("exposureArea", 0.1d);
                                    try {
                                        iOptInt2 = jSONObject2.optInt("hideAdFeedBack", 0);
                                    } catch (Exception unused5) {
                                        f = fOptDouble;
                                        str3 = strOptString2;
                                        str4 = str15;
                                        i = 0;
                                        _f0Var = null;
                                        strOptString2 = str3;
                                        d2 = d;
                                        str5 = strOptString;
                                        z = zOptBoolean;
                                        z2 = zOptBoolean2;
                                        z3 = zOptBoolean3;
                                        i2 = iOptInt;
                                        f2 = f;
                                        i3 = i;
                                        _f0Var2 = _f0Var;
                                        _baVar = null;
                                        str6 = str4;
                                        _fiVar = null;
                                        ArrayList arrayList2222 = new ArrayList();
                                        jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
                                        if (jSONArrayOptJSONArray != null) {
                                        }
                                        arrayList = arrayList2222;
                                        C1691_r c1691_r3222 = c1691_r;
                                        c1691_r3222.f2358_a = arrayList;
                                        if (!arrayList.isEmpty()) {
                                        }
                                    }
                                } catch (Exception unused6) {
                                    str3 = strOptString2;
                                    str4 = str15;
                                    f = 0.1f;
                                    i = 0;
                                    _f0Var = null;
                                    strOptString2 = str3;
                                    d2 = d;
                                    str5 = strOptString;
                                    z = zOptBoolean;
                                    z2 = zOptBoolean2;
                                    z3 = zOptBoolean3;
                                    i2 = iOptInt;
                                    f2 = f;
                                    i3 = i;
                                    _f0Var2 = _f0Var;
                                    _baVar = null;
                                    str6 = str4;
                                    _fiVar = null;
                                    ArrayList arrayList22222 = new ArrayList();
                                    jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
                                    if (jSONArrayOptJSONArray != null) {
                                    }
                                    arrayList = arrayList22222;
                                    C1691_r c1691_r32222 = c1691_r;
                                    c1691_r32222.f2358_a = arrayList;
                                    if (!arrayList.isEmpty()) {
                                    }
                                }
                                try {
                                    _f0 _f0VarM657_a = _f0.m657_a(jSONObject2.optJSONObject("incentiveVideoConfig"));
                                    f = fOptDouble;
                                    try {
                                        jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("interstitialConfig");
                                        i = iOptInt2;
                                    } catch (Exception unused7) {
                                        i = iOptInt2;
                                    }
                                    try {
                                        _fi _fiVar3 = new _fi();
                                        if (jSONObjectOptJSONObject3 != null) {
                                            _f0Var = _f0VarM657_a;
                                            try {
                                                _fiVar3.f993_a = jSONObjectOptJSONObject3.optInt("screenType");
                                                _fiVar3.f994_b = jSONObjectOptJSONObject3.optInt("screenMode");
                                            } catch (Exception unused8) {
                                                str3 = strOptString2;
                                                str4 = str15;
                                                strOptString2 = str3;
                                                d2 = d;
                                                str5 = strOptString;
                                                z = zOptBoolean;
                                                z2 = zOptBoolean2;
                                                z3 = zOptBoolean3;
                                                i2 = iOptInt;
                                                f2 = f;
                                                i3 = i;
                                                _f0Var2 = _f0Var;
                                                _baVar = null;
                                                str6 = str4;
                                                _fiVar = null;
                                            }
                                        } else {
                                            _f0Var = _f0VarM657_a;
                                        }
                                        try {
                                            _ba _baVarM450_a = _ba.m450_a(jSONObject2.optJSONObject("commonConfig"));
                                            try {
                                                _i7.m775_a(C1694_u.m1103_a(jSONObject2.optJSONObject("pre")));
                                            } catch (Exception unused9) {
                                            }
                                            if ("1".equals(jSONObject2.optString("updateConfig"))) {
                                                _fn _fnVar = _fn.f1027_b;
                                                C1617_k c1617_k = new C1617_k();
                                                _baVar2 = _baVarM450_a;
                                                try {
                                                    CopyOnWriteArrayList<_hl<C1617_k>> copyOnWriteArrayList = _fnVar.f1028_a.get("configUpdate");
                                                    if (!TextUtil.isEmpty(copyOnWriteArrayList)) {
                                                        Iterator<_hl<C1617_k>> it = copyOnWriteArrayList.iterator();
                                                        while (it.hasNext()) {
                                                            it.next().mo754_a(c1617_k);
                                                        }
                                                    }
                                                } catch (Exception unused10) {
                                                }
                                            } else {
                                                _baVar2 = _baVarM450_a;
                                            }
                                        } catch (Exception unused11) {
                                            _baVar2 = null;
                                        }
                                        _fiVar = _fiVar3;
                                        d2 = d;
                                        str5 = strOptString;
                                        str6 = str15;
                                        z = zOptBoolean;
                                        z2 = zOptBoolean2;
                                        z3 = zOptBoolean3;
                                        i2 = iOptInt;
                                        f2 = f;
                                        i3 = i;
                                        _f0Var2 = _f0Var;
                                        _baVar = _baVar2;
                                    } catch (Exception unused12) {
                                        _f0Var = _f0VarM657_a;
                                        str3 = strOptString2;
                                        str4 = str15;
                                        strOptString2 = str3;
                                        d2 = d;
                                        str5 = strOptString;
                                        z = zOptBoolean;
                                        z2 = zOptBoolean2;
                                        z3 = zOptBoolean3;
                                        i2 = iOptInt;
                                        f2 = f;
                                        i3 = i;
                                        _f0Var2 = _f0Var;
                                        _baVar = null;
                                        str6 = str4;
                                        _fiVar = null;
                                        ArrayList arrayList222222 = new ArrayList();
                                        jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
                                        if (jSONArrayOptJSONArray != null) {
                                        }
                                        arrayList = arrayList222222;
                                        C1691_r c1691_r322222 = c1691_r;
                                        c1691_r322222.f2358_a = arrayList;
                                        if (!arrayList.isEmpty()) {
                                        }
                                    }
                                } catch (Exception unused13) {
                                    f = fOptDouble;
                                    i = iOptInt2;
                                    str3 = strOptString2;
                                    str4 = str15;
                                    _f0Var = null;
                                    strOptString2 = str3;
                                    d2 = d;
                                    str5 = strOptString;
                                    z = zOptBoolean;
                                    z2 = zOptBoolean2;
                                    z3 = zOptBoolean3;
                                    i2 = iOptInt;
                                    f2 = f;
                                    i3 = i;
                                    _f0Var2 = _f0Var;
                                    _baVar = null;
                                    str6 = str4;
                                    _fiVar = null;
                                    ArrayList arrayList2222222 = new ArrayList();
                                    jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
                                    if (jSONArrayOptJSONArray != null) {
                                    }
                                    arrayList = arrayList2222222;
                                    C1691_r c1691_r3222222 = c1691_r;
                                    c1691_r3222222.f2358_a = arrayList;
                                    if (!arrayList.isEmpty()) {
                                    }
                                }
                            } catch (Exception unused14) {
                                str3 = strOptString2;
                                str4 = str15;
                                iOptInt = 0;
                                f = 0.1f;
                                i = 0;
                                _f0Var = null;
                                strOptString2 = str3;
                                d2 = d;
                                str5 = strOptString;
                                z = zOptBoolean;
                                z2 = zOptBoolean2;
                                z3 = zOptBoolean3;
                                i2 = iOptInt;
                                f2 = f;
                                i3 = i;
                                _f0Var2 = _f0Var;
                                _baVar = null;
                                str6 = str4;
                                _fiVar = null;
                                ArrayList arrayList22222222 = new ArrayList();
                                jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
                                if (jSONArrayOptJSONArray != null) {
                                }
                                arrayList = arrayList22222222;
                                C1691_r c1691_r32222222 = c1691_r;
                                c1691_r32222222.f2358_a = arrayList;
                                if (!arrayList.isEmpty()) {
                                }
                            }
                        } catch (Exception unused15) {
                            c1691_r = c1691_r2;
                            str15 = strOptString5;
                            d = 0.3d;
                            str3 = strOptString2;
                            strOptString = str2;
                        }
                    } catch (Exception unused16) {
                        c1691_r = c1691_r2;
                        str15 = strOptString5;
                        d = 0.3d;
                        str3 = str2;
                        strOptString = str3;
                    }
                }
            } catch (Exception unused17) {
                str2 = "";
                c1691_r = c1691_r2;
                d = 0.3d;
                str3 = str2;
                str4 = str3;
                strOptString = str4;
            }
            ArrayList arrayList222222222 = new ArrayList();
            jSONArrayOptJSONArray = jSONObject.optJSONArray(C1699_z.m1143_a("9"));
            if (jSONArrayOptJSONArray != null) {
                _f0 _f0Var3 = _f0Var2;
                _fi _fiVar4 = _fiVar;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                _f0 _f0Var4 = _f0Var3;
                int length = jSONArrayOptJSONArray.length();
                _ba _baVar3 = _baVar;
                int i6 = 0;
                while (i6 < length) {
                    int i7 = length;
                    C1522_f c1522_f = new C1522_f();
                    c1522_f.f914_w = strOptString3;
                    c1522_f.f917_z = jCurrentTimeMillis2;
                    long j = jCurrentTimeMillis2;
                    c1522_f.f870_B = adSlot.mo1140_w();
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i6);
                    if (jSONObjectOptJSONObject4 != null) {
                        c1522_f.f892_a = jSONObjectOptJSONObject4.optInt(C1699_z.m1144_b("1"));
                        c1522_f.f893_b = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b("2"));
                        c1522_f.f905_n = jSONObjectOptJSONObject4.optInt(C1699_z.m1144_b("3"));
                        jSONObjectOptJSONObject4.optString(C1699_z.m1144_b("4"));
                        c1522_f.f904_m = jSONObjectOptJSONObject4.optInt(C1699_z.m1144_b(str20));
                        c1522_f.f895_d = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b("6"));
                        c1522_f.f896_e = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b(str19));
                        c1522_f.f900_i = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b(str18));
                        jSONObjectOptJSONObject4.optString(C1699_z.m1144_b(str16));
                        String strOptString6 = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b(str17));
                        if (strOptString6 == null) {
                            str7 = str16;
                        } else {
                            str7 = str16;
                            try {
                                strDecode = URLDecoder.decode(strOptString6, SymbolExpUtil.CHARSET_UTF8);
                            } catch (UnsupportedEncodingException unused18) {
                                strDecode = str2;
                            }
                            c1522_f.f909_r = strDecode;
                            c1522_f.f910_s = c1587_iM363_a;
                            c1522_f.f911_t = mapM367_b;
                            str8 = str17;
                            c1522_f.f916_y = jSONObjectOptJSONObject4.optLong(C1699_z.m1144_b(AgooConstants.ACK_BODY_NULL));
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(C1699_z.m1144_b(AgooConstants.ACK_PACK_NULL));
                            if (jSONObjectOptJSONObject == null) {
                                c1634_l = new C1634_l();
                                str9 = str18;
                                c1634_l.f1736_d = jSONObjectOptJSONObject.optString("enprice");
                                str10 = str19;
                                c1634_l.f1733_a = jSONObjectOptJSONObject.optLong("mlt");
                                c1634_l.f1734_b = jSONObjectOptJSONObject.optLong("ae");
                                c1634_l.f1735_c = jSONObjectOptJSONObject.optLong("ie");
                            } else {
                                str9 = str18;
                                str10 = str19;
                                c1634_l = null;
                            }
                            c1522_f.f908_q = c1634_l;
                            c1522_f.f894_c = m366_b(jSONObjectOptJSONObject4.optJSONObject(C1699_z.m1144_b(AgooConstants.ACK_FLAG_NULL)));
                            jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b(AgooConstants.ACK_PACK_NOBIND));
                            ArrayList arrayList3 = new ArrayList();
                            if (jSONArrayOptJSONArray2 != null) {
                                for (int i8 = 0; i8 < jSONArrayOptJSONArray2.length(); i8++) {
                                    arrayList3.add(jSONArrayOptJSONArray2.optString(i8));
                                }
                            }
                            jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b(AgooConstants.ACK_PACK_ERROR));
                            ArrayList arrayList4 = new ArrayList();
                            if (jSONArrayOptJSONArray3 != null) {
                                for (int i9 = 0; i9 < jSONArrayOptJSONArray3.length(); i9++) {
                                    arrayList4.add(jSONArrayOptJSONArray3.optString(i9));
                                }
                            }
                            c1522_f.f897_f = arrayList4;
                            jSONArrayOptJSONArray4 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b("16"));
                            ArrayList arrayList5 = new ArrayList();
                            if (jSONArrayOptJSONArray4 != null) {
                                for (int i10 = 0; i10 < jSONArrayOptJSONArray4.length(); i10++) {
                                    arrayList5.add(jSONArrayOptJSONArray4.optString(i10));
                                }
                            }
                            c1522_f.f898_g = arrayList5;
                            jSONArrayOptJSONArray5 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b("17"));
                            ArrayList arrayList6 = new ArrayList();
                            if (jSONArrayOptJSONArray5 != null) {
                                for (int i11 = 0; i11 < jSONArrayOptJSONArray5.length(); i11++) {
                                    arrayList6.add(jSONArrayOptJSONArray5.optString(i11));
                                }
                            }
                            m365_a(jSONObjectOptJSONObject4, c1522_f);
                            jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject(C1699_z.m1144_b("18"));
                            HashMap map2 = new HashMap();
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    Iterator<String> it2 = itKeys;
                                    JSONArray jSONArrayOptJSONArray8 = jSONObjectOptJSONObject2.optJSONArray(next);
                                    JSONObject jSONObject3 = jSONObjectOptJSONObject2;
                                    ArrayList arrayList7 = new ArrayList();
                                    String str21 = str20;
                                    HashMap map3 = mapM367_b;
                                    if (jSONArrayOptJSONArray8 != null) {
                                        for (int i12 = 0; i12 < jSONArrayOptJSONArray8.length(); i12++) {
                                            arrayList7.add(jSONArrayOptJSONArray8.optString(i12));
                                        }
                                    }
                                    map2.put(next, arrayList7);
                                    itKeys = it2;
                                    jSONObjectOptJSONObject2 = jSONObject3;
                                    str20 = str21;
                                    mapM367_b = map3;
                                }
                            }
                            str11 = str20;
                            map = mapM367_b;
                            c1522_f.f899_h = map2;
                            c1522_f.f871_C = m364_a(jSONObjectOptJSONObject4.optJSONObject(C1699_z.m1144_b("19")));
                            c1522_f.f872_D = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b("20"));
                            jSONArrayOptJSONArray6 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b(AgooConstants.REPORT_MESSAGE_NULL));
                            ArrayList arrayList8 = new ArrayList();
                            if (jSONArrayOptJSONArray6 != null) {
                                for (int i13 = 0; i13 < jSONArrayOptJSONArray6.length(); i13++) {
                                    arrayList8.add(jSONArrayOptJSONArray6.optString(i13));
                                }
                            }
                            c1522_f.f876_H = arrayList8;
                            jSONArrayOptJSONArray7 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b(AgooConstants.REPORT_ENCRYPT_FAIL));
                            ArrayList arrayList9 = new ArrayList();
                            if (jSONArrayOptJSONArray7 != null) {
                                for (int i14 = 0; i14 < jSONArrayOptJSONArray7.length(); i14++) {
                                    arrayList9.add(jSONArrayOptJSONArray7.optString(i14));
                                }
                            }
                            c1522_f.f877_I = arrayList9;
                            c1522_f.f881_M = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b(AgooConstants.REPORT_DUPLICATE_FAIL));
                            c1522_f.f901_j = jSONObjectOptJSONObject4.optInt(C1699_z.m1144_b(AgooConstants.REPORT_NOT_ENCRYPT), 3000);
                            _ba _baVar4 = _baVar3;
                            c1522_f.f875_G = _baVar4;
                            _f0 _f0Var5 = _f0Var4;
                            c1522_f.f873_E = _f0Var5;
                            _fiVar2 = _fiVar4;
                            c1522_f.f874_F = _fiVar2;
                            str14 = str6;
                            c1522_f.f882_N = str14;
                            str13 = strOptString2;
                            c1522_f.f883_O = str13;
                            str12 = str5;
                            c1522_f.f891_W = str12;
                            _baVar3 = _baVar4;
                            boolean z7 = z;
                            c1522_f.f884_P = z7;
                            z4 = z7;
                            boolean z8 = z2;
                            c1522_f.f885_Q = z8;
                            z5 = z8;
                            boolean z9 = z3;
                            c1522_f.f886_R = z9;
                            z6 = z9;
                            _f0Var4 = _f0Var5;
                            d3 = d2;
                            c1522_f.f887_S = d3;
                            if (f2 >= 0.0f && f2 <= 1.0f) {
                                d2 = d3;
                                f3 = f2;
                                c1522_f.f889_U = f3;
                            } else {
                                d2 = d3;
                                c1522_f.f889_U = 0.1f;
                                f3 = f2;
                            }
                            int i15 = i3;
                            c1522_f.f890_V = i15;
                            i5 = i15;
                            int i16 = i2;
                            c1522_f.f888_T = i16;
                            i4 = i16;
                            c1522_f.f903_l = jSONObjectOptJSONObject4.optString("sid");
                            c1522_f.f880_L = !adSlot.isSelfRender() ? c1587_iM363_a.m767_c() : false;
                        }
                        strDecode = str2;
                        c1522_f.f909_r = strDecode;
                        c1522_f.f910_s = c1587_iM363_a;
                        c1522_f.f911_t = mapM367_b;
                        str8 = str17;
                        c1522_f.f916_y = jSONObjectOptJSONObject4.optLong(C1699_z.m1144_b(AgooConstants.ACK_BODY_NULL));
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(C1699_z.m1144_b(AgooConstants.ACK_PACK_NULL));
                        if (jSONObjectOptJSONObject == null) {
                        }
                        c1522_f.f908_q = c1634_l;
                        c1522_f.f894_c = m366_b(jSONObjectOptJSONObject4.optJSONObject(C1699_z.m1144_b(AgooConstants.ACK_FLAG_NULL)));
                        jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b(AgooConstants.ACK_PACK_NOBIND));
                        ArrayList arrayList32 = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null) {
                        }
                        jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b(AgooConstants.ACK_PACK_ERROR));
                        ArrayList arrayList42 = new ArrayList();
                        if (jSONArrayOptJSONArray3 != null) {
                        }
                        c1522_f.f897_f = arrayList42;
                        jSONArrayOptJSONArray4 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b("16"));
                        ArrayList arrayList52 = new ArrayList();
                        if (jSONArrayOptJSONArray4 != null) {
                        }
                        c1522_f.f898_g = arrayList52;
                        jSONArrayOptJSONArray5 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b("17"));
                        ArrayList arrayList62 = new ArrayList();
                        if (jSONArrayOptJSONArray5 != null) {
                        }
                        m365_a(jSONObjectOptJSONObject4, c1522_f);
                        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject(C1699_z.m1144_b("18"));
                        HashMap map22 = new HashMap();
                        if (jSONObjectOptJSONObject2 != null) {
                        }
                        str11 = str20;
                        map = mapM367_b;
                        c1522_f.f899_h = map22;
                        c1522_f.f871_C = m364_a(jSONObjectOptJSONObject4.optJSONObject(C1699_z.m1144_b("19")));
                        c1522_f.f872_D = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b("20"));
                        jSONArrayOptJSONArray6 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b(AgooConstants.REPORT_MESSAGE_NULL));
                        ArrayList arrayList82 = new ArrayList();
                        if (jSONArrayOptJSONArray6 != null) {
                        }
                        c1522_f.f876_H = arrayList82;
                        jSONArrayOptJSONArray7 = jSONObjectOptJSONObject4.optJSONArray(C1699_z.m1144_b(AgooConstants.REPORT_ENCRYPT_FAIL));
                        ArrayList arrayList92 = new ArrayList();
                        if (jSONArrayOptJSONArray7 != null) {
                        }
                        c1522_f.f877_I = arrayList92;
                        c1522_f.f881_M = jSONObjectOptJSONObject4.optString(C1699_z.m1144_b(AgooConstants.REPORT_DUPLICATE_FAIL));
                        c1522_f.f901_j = jSONObjectOptJSONObject4.optInt(C1699_z.m1144_b(AgooConstants.REPORT_NOT_ENCRYPT), 3000);
                        _ba _baVar42 = _baVar3;
                        c1522_f.f875_G = _baVar42;
                        _f0 _f0Var52 = _f0Var4;
                        c1522_f.f873_E = _f0Var52;
                        _fiVar2 = _fiVar4;
                        c1522_f.f874_F = _fiVar2;
                        str14 = str6;
                        c1522_f.f882_N = str14;
                        str13 = strOptString2;
                        c1522_f.f883_O = str13;
                        str12 = str5;
                        c1522_f.f891_W = str12;
                        _baVar3 = _baVar42;
                        boolean z72 = z;
                        c1522_f.f884_P = z72;
                        z4 = z72;
                        boolean z82 = z2;
                        c1522_f.f885_Q = z82;
                        z5 = z82;
                        boolean z92 = z3;
                        c1522_f.f886_R = z92;
                        z6 = z92;
                        _f0Var4 = _f0Var52;
                        d3 = d2;
                        c1522_f.f887_S = d3;
                        if (f2 >= 0.0f) {
                            d2 = d3;
                            f3 = f2;
                            c1522_f.f889_U = f3;
                            int i152 = i3;
                            c1522_f.f890_V = i152;
                            i5 = i152;
                            int i162 = i2;
                            c1522_f.f888_T = i162;
                            i4 = i162;
                            c1522_f.f903_l = jSONObjectOptJSONObject4.optString("sid");
                            c1522_f.f880_L = !adSlot.isSelfRender() ? c1587_iM363_a.m767_c() : false;
                        }
                    } else {
                        str7 = str16;
                        str8 = str17;
                        str9 = str18;
                        str10 = str19;
                        str11 = str20;
                        map = mapM367_b;
                        f3 = f2;
                        str12 = str5;
                        str13 = strOptString2;
                        str14 = str6;
                        _fiVar2 = _fiVar4;
                        z4 = z;
                        z5 = z2;
                        z6 = z3;
                        i4 = i2;
                        i5 = i3;
                    }
                    ArrayList arrayList10 = arrayList222222222;
                    arrayList10.add(c1522_f);
                    i6++;
                    arrayList222222222 = arrayList10;
                    i3 = i5;
                    z = z4;
                    z2 = z5;
                    z3 = z6;
                    i2 = i4;
                    length = i7;
                    str16 = str7;
                    f2 = f3;
                    _fiVar4 = _fiVar2;
                    str6 = str14;
                    strOptString2 = str13;
                    str5 = str12;
                    str17 = str8;
                    jCurrentTimeMillis2 = j;
                    str18 = str9;
                    str19 = str10;
                    str20 = str11;
                    mapM367_b = map;
                }
            }
            arrayList = arrayList222222222;
            C1691_r c1691_r322222222 = c1691_r;
            c1691_r322222222.f2358_a = arrayList;
            if (!arrayList.isEmpty()) {
                return m361_a(c1691_r322222222, adSlot);
            }
            if (c1691_r322222222.f2362_e != 0) {
                return new _a(false, null, new AdErrorImpl(c1691_r322222222.f2362_e, c1691_r322222222.f2363_f, (Object) null));
            }
            return new _a(false, null, new AdErrorImpl(10001, AdError.ERROR_NO_AD_STR, (Object) null));
        } catch (Exception e) {
            return new _a(false, null, new AdErrorImpl(1004, e.getMessage(), (Object) null));
        }
    }
}
