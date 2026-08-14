package p007cj.mobile;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.interf.PtgCustomController;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryManger;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1974_b;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _av {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: _a */
    public static LinkedHashMap m423_a(AdSlot adSlot) {
        String strM849_d;
        String str;
        boolean z;
        String str2;
        String string;
        int iIntValue;
        Double dValueOf;
        Double d;
        Long lM970_b;
        int iMo1140_w = adSlot.mo1140_w();
        String codeId = adSlot.getCodeId();
        long basePrice = adSlot.getBasePrice();
        _c7 _c7VarMo1131_m = adSlot.mo1131_m();
        String ptgSlotID = adSlot.getPtgSlotID();
        String strMo1130_l = adSlot.mo1130_l();
        boolean zIsCountdownVisibility = adSlot.isCountdownVisibility();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strM377_a = _a2.m377_a("2");
        _c7VarMo1131_m.getClass();
        linkedHashMap.put(strM377_a, "client");
        String strM377_a2 = _a2.m377_a("3");
        if (TextUtils.isEmpty(_c7VarMo1131_m.f474_z)) {
            strM849_d = _op.f2288_c;
            if (TextUtils.isEmpty(strM849_d)) {
                strM849_d = _kj.m849_d(PtgAdSdk.getContext(), "ptg_ua");
                Context context = PtgAdSdk.getContext();
                if (context != null && _op.f2287_b.get() <= 3 && _op.f2286_a.compareAndSet(false, true)) {
                    C1976_d.m1230_b(new _oo(context, null));
                } else {
                    _op.m1059_a(null, "");
                }
            }
            if (TextUtils.isEmpty(strM849_d)) {
                strM849_d = "";
            }
            _c7VarMo1131_m.f474_z = strM849_d;
        } else {
            strM849_d = _c7VarMo1131_m.f474_z;
        }
        linkedHashMap.put(strM377_a2, strM849_d);
        linkedHashMap.put(_a2.m377_a("4"), String.valueOf(_c7VarMo1131_m.f473_y));
        linkedHashMap.put(_a2.m377_a("5"), "1");
        linkedHashMap.put(_a2.m377_a("6"), "icon,mp4,img,video-icon");
        String strM377_a3 = _a2.m377_a("7");
        _c7 _c7Var = _ca.f476_a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oaid", _c7VarMo1131_m.f449_a);
            jSONObject.put("gaid", _c7VarMo1131_m.f450_b);
            jSONObject.put("imei", _c7VarMo1131_m.f451_c);
            jSONObject.put("android_id", _c7VarMo1131_m.f452_d);
            jSONObject.put("mac", _c7VarMo1131_m.f453_e);
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, _c7VarMo1131_m.f454_f);
            jSONObject.put("model", _c7VarMo1131_m.f455_g);
            jSONObject.put("os", _c7VarMo1131_m.f456_h);
            jSONObject.put("os_version", _c7VarMo1131_m.f457_i);
            jSONObject.put("network", _c7VarMo1131_m.f458_j);
            jSONObject.put(ProtocolConst.KEY_OPERATOR, _c7VarMo1131_m.f459_k);
            jSONObject.put("operator_code", _c7VarMo1131_m.f460_l);
            jSONObject.put("width", _c7VarMo1131_m.f462_n);
            jSONObject.put("height", _c7VarMo1131_m.f463_o);
            _dz _dzVar = _c7VarMo1131_m.f461_m;
            if (_dzVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                str = strMo1130_l;
                z = zIsCountdownVisibility;
                try {
                    jSONObject2.put("lat", _dzVar.f781_a);
                    str2 = "";
                    try {
                        jSONObject2.put("lng", _dzVar.f782_b);
                        jSONObject2.put("timestamp", _dzVar.f783_c);
                        jSONObject.put(GeocodeSearch.GPS, jSONObject2);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    str2 = "";
                }
            } else {
                str = strMo1130_l;
                z = zIsCountdownVisibility;
                str2 = "";
            }
            jSONObject.put("boot_mark", _c7VarMo1131_m.f469_u);
            jSONObject.put("update_mark", _c7VarMo1131_m.f470_v);
            jSONObject.put("vercode_of_hms", _c7VarMo1131_m.f471_w);
            jSONObject.put("vercode_of_ag", _c7VarMo1131_m.f472_x);
            jSONObject.put("hajs", C1973_a.m1219_c());
            jSONObject.put("abiArr", _ca.m494_a());
            jSONObject.put("procBit", _ca.m499_e());
            if (PtgAdSdk.getConfig().getMediaStatus() == 1) {
                Long lM971_c = _mp.m971_c();
                if (lM971_c != null) {
                    jSONObject.put("physicalMemoryKBytes", lM971_c);
                }
                PtgCustomController ptgCustomController = PtgAdSdk.tempPtgCustomController;
                if (ptgCustomController == null) {
                    ptgCustomController = PtgAdSdk.getConfig().getPtgCustomController();
                }
                if (ptgCustomController != null && ptgCustomController.isAllowHardDiskSizeKBytes() && (lM970_b = _mp.m970_b()) != null) {
                    jSONObject.put("hardDiskSizeKBytes", lM970_b);
                }
                String strM969_a = _mp.m969_a();
                if (strM969_a != null) {
                    jSONObject.put(DistrictSearchQuery.KEYWORDS_COUNTRY, strM969_a);
                }
                String strM972_d = _mp.m972_d();
                if (strM972_d != null) {
                    jSONObject.put("timeZone", strM972_d);
                }
                if (_mp.f2013_i) {
                    d = _mp.f2014_j;
                } else {
                    try {
                        dValueOf = Double.valueOf(Resources.getSystem().getDisplayMetrics().density);
                    } catch (Throwable unused3) {
                        dValueOf = null;
                    }
                    _mp.f2014_j = dValueOf;
                    _mp.f2013_i = true;
                    d = dValueOf;
                }
                if (d != null) {
                    jSONObject.put("density", d);
                }
            }
        } catch (Exception unused4) {
            str = strMo1130_l;
            z = zIsCountdownVisibility;
        }
        linkedHashMap.put(strM377_a3, jSONObject.toString());
        linkedHashMap.put(_a2.m377_a("8"), codeId);
        linkedHashMap.put(_a2.m377_a("9"), String.valueOf(iMo1140_w));
        linkedHashMap.put(_a2.m377_a("10"), _c7VarMo1131_m.f465_q);
        linkedHashMap.put(_a2.m377_a(AgooConstants.ACK_BODY_NULL), _c7VarMo1131_m.f464_p);
        linkedHashMap.put(_a2.m377_a(AgooConstants.ACK_PACK_NULL), _c7VarMo1131_m.f466_r);
        linkedHashMap.put(_a2.m377_a(AgooConstants.ACK_FLAG_NULL), _c7VarMo1131_m.f467_s);
        linkedHashMap.put(_a2.m377_a(AgooConstants.ACK_PACK_NOBIND), PtgAdSdk.getConfig().getSdkVersionName());
        linkedHashMap.put(_a2.m377_a(AgooConstants.ACK_PACK_ERROR), PtgAdSdk.getConfig().getSdkVersionCode());
        linkedHashMap.put(_a2.m377_a("16"), String.valueOf(PtgAdSdk.getConfig().isSupport()));
        linkedHashMap.put(_a2.m377_a("17"), _c7VarMo1131_m.f449_a);
        linkedHashMap.put(_a2.m377_a("18"), _c7VarMo1131_m.f450_b);
        String strM377_a4 = _a2.m377_a("19");
        AtomicBoolean atomicBoolean = _ou.f2292_a;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("gender", 0);
            jSONObject3.put("age", 0);
            jSONObject3.put("tag", new JSONArray((Collection<?>) _ou.f2297_f));
            string = jSONObject3.toString();
        } catch (Exception unused5) {
            string = str2;
        }
        linkedHashMap.put(strM377_a4, string);
        linkedHashMap.put(_a2.m377_a(AgooConstants.REPORT_MESSAGE_NULL), String.valueOf(basePrice));
        linkedHashMap.put(_a2.m377_a(AgooConstants.REPORT_ENCRYPT_FAIL), ptgSlotID);
        linkedHashMap.put(_a2.m377_a(AgooConstants.REPORT_DUPLICATE_FAIL), str);
        linkedHashMap.put(_a2.m377_a(AgooConstants.REPORT_NOT_ENCRYPT), PtgAdSdk.getConfig().getChannel());
        linkedHashMap.put(_a2.m377_a("25"), String.valueOf(PtgAdSdk.getConfig().isSensorStatus()));
        linkedHashMap.put(_a2.m377_a("26"), String.valueOf(_c7VarMo1131_m.f447_B));
        linkedHashMap.put(_a2.m377_a("27"), String.valueOf(_c7VarMo1131_m.f448_C));
        linkedHashMap.put(_a2.m377_a("28"), String.valueOf(z));
        linkedHashMap.put(_a2.m377_a("29"), String.valueOf(System.currentTimeMillis()));
        String strM377_a5 = _a2.m377_a("30");
        Boolean supportHttp = PtgAdSdk.getConfig().getSupportHttp();
        if (supportHttp != null) {
            iIntValue = supportHttp.booleanValue();
        } else {
            if (C1974_b.f2669_a == null) {
                C1974_b.m1227_a();
            }
            iIntValue = C1974_b.f2669_a.intValue();
        }
        linkedHashMap.put(strM377_a5, String.valueOf(iIntValue));
        if (8 == iMo1140_w) {
            linkedHashMap.put(_a2.m377_a("31"), String.valueOf(adSlot.isSelfRender()));
        }
        linkedHashMap.put(_a2.m377_a("32"), String.valueOf(PtgAdSdk.getConfig().isPersonalizedState()));
        linkedHashMap.put(_a2.m377_a("33"), String.valueOf(PtgAdSdk.getConfig().isProgrammaticRecommendState()));
        linkedHashMap.put(_a2.m377_a("34"), PtgAdSdk.getConfig().getPolicyVersion());
        linkedHashMap.put(_a2.m377_a("40"), ArbitraryManger.getPlatformList());
        return linkedHashMap;
    }
}
