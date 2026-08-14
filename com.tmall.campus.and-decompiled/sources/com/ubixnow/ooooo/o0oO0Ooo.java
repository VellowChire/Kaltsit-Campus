package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.ubixnow.core.api.UbixDefaultConstants;
import com.ubixnow.ooooo.o0OO000;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: compiled from: InitManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0oO0Ooo {
    public static oO0OOo0o OooO00o = null;
    public static int OooO0O0 = 1;
    private static long OooO0OO;

    /* JADX INFO: compiled from: InitManager.java */
    public static class OooO00o implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            o0OO000o.OooO0O0();
        }
    }

    public static synchronized void OooO00o(String str) {
        try {
            String strOooO0o0 = oO00OOOo.OooO0o0(String.format(o0OO000.o000000O.OooO00o, str));
            if (!TextUtils.isEmpty(strOooO0o0)) {
                OooO00o = oO0OOo0o.OooO00o(oO00O0oO.OooO00o().OooO00o(strOooO0o0.getBytes()));
                OooO0O0();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public static synchronized void OooO0O0() {
        try {
            oO0OOo0o oo0ooo0o = OooO00o;
            if (oo0ooo0o != null) {
                try {
                    OooO0O0(oo0ooo0o.OooOo0O);
                    o0OO000.o000oOoO.OooO00o = OooO00o.Oooo00O;
                    oO0OOo0o oo0ooo0o2 = OooO00o;
                    if (oo0ooo0o2.Oooo00O != 0) {
                        oO00o00O.OooO0O0(oO00o00O.OooO0O0, "sdk close!");
                        return;
                    }
                    o0OO000.o000oOoO.OooO0O0 = oo0ooo0o2.OooO0Oo.OooO0OO;
                    String[] strArr = OooO00o.OooO0Oo.OooO0o0;
                    if (strArr == null || strArr.length <= 0) {
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO, o0OO000.OooO00o.OooO);
                    } else {
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO, OooO00o.OooO0Oo.OooO0o0[0]);
                    }
                    UbixDefaultConstants.monitorCacheInterval = OooO00o.OooOoO0;
                    o0OO000.o000oOoO.OooO0OO = OooO00o.OooO0Oo.OooO0Oo.OooO0OO * 1000;
                    o0OO000.o000oOoO.OooO0Oo = OooO00o.OooO0Oo.OooO0Oo.OooO0Oo;
                    oO00OOOo.OooO0O0(o0OO000.o000000O.OooOOOO, o0OO000.o000oOoO.OooO0Oo);
                    oO00OOOo.OooO0O0(o0OO000.o000000O.OooOOOo, o0OO000.o000oOoO.OooO0OO);
                    String[] strArr2 = OooO00o.OooOOO0;
                    if (strArr2 == null || strArr2.length <= 0) {
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooOo00, "none");
                        o0OO000.o000oOoO.OooO0o0 = "none";
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (String str : OooO00o.OooOOO0) {
                            sb.append(str);
                            sb.append("&");
                        }
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooOo00, sb.toString());
                        o0OO000.o000oOoO.OooO0o0 = sb.toString();
                    }
                    if (oO00o00O.OooO00o) {
                        oO00o00O.OooO0O0("【----ubix_埋点】", o0OO000.o000oOoO.OooO0o0 + "");
                    }
                    oO00OOOo.OooO00o(o0OO000.o000000O.OooOo0O, Boolean.valueOf(OooO00o.OooOOO));
                    oO00OOOo.OooO00o(o0OO000.o000000O.OooOoO0, Boolean.valueOf(OooO00o.OooOOo0));
                    oO00OOOo.OooO00o(o0OO000.o000000O.OooOoO, Boolean.valueOf(OooO00o.OooOOo));
                    oO00OOOo.OooO00o(o0OO000.o000000O.OooOoo0, Boolean.valueOf(OooO00o.OooOo00));
                    oO00OOOo.OooO00o(o0OO000.o000000O.OooOo, Boolean.valueOf(OooO00o.OooOOOo));
                    oO00OOOo.OooO00o(o0OO000.o000000O.OooOoOO, Boolean.valueOf(OooO00o.OooOOoo));
                    oO00OOOo.OooO00o(o0OO000.o000000O.OooOo0o, Boolean.valueOf(OooO00o.OooOOOO));
                    int i = OooO00o.OooOo0o;
                    if (i >= 0) {
                        oO00OOOo.OooO0O0(o0OO000.o000000O.Oooo00o, OooO00o.OooOo0o);
                        UbixDefaultConstants.cacheLimitCount = OooO00o.OooOo0o;
                    } else if (i == -1) {
                        oO00OOOo.OooO0O0(o0OO000.o000000O.Oooo00o, 0);
                        UbixDefaultConstants.cacheLimitCount = 0;
                    }
                    if (OooO00o.OooOo >= 0) {
                        oO00OOOo.OooO0O0(o0OO000.o000000O.Oooo0, OooO00o.OooOo);
                        UbixDefaultConstants.cacheLimitTime = OooO00o.OooOo;
                    }
                    if (OooO00o.OooOoO >= 0) {
                        oO00OOOo.OooO0O0(o0OO000.o000000O.Oooo0OO, OooO00o.OooOoO);
                        UbixDefaultConstants.strategyCacheExpireTime = OooO00o.OooOoO;
                    }
                    int i2 = OooO00o.OooOoOO;
                    if (i2 >= 0) {
                        oO00OOOo.OooO0O0(o0OO000.o000000O.Oooo0o0, i2);
                        UbixDefaultConstants.requestStrategyInterval = OooO00o.OooOoOO;
                    }
                    int i3 = OooO00o.OooOooo;
                    if (i3 >= 0) {
                        oO00OOOo.OooO0O0(o0OO000.o000000O.Oooo0o, i3);
                        UbixDefaultConstants.s2sStrategyInterval = OooO00o.OooOooo;
                    }
                    o0OO000.o000oOoO.OooO0o = OooO00o.OooO0o0;
                    o0OO000.o000oOoO.OooO0oO = OooO00o.OooO0o;
                    o0OO000.o000oOoO.OooO0oo = OooO00o.OooO0oO;
                    int i4 = OooO00o.OooO0oo;
                    if (i4 > 0) {
                        o0OO000.o000oOoO.OooO = i4;
                    }
                    int i5 = OooO00o.OooO;
                    o0OO000.o000oOoO.OooOO0 = i5;
                    UbixDefaultConstants.adParamsReloadTime = i5;
                    o0OO000.o000oOoO.OooOO0O = OooO00o.OooOO0;
                    o0OO000.o000oOoO.OooOO0o = OooO00o.OooOO0O;
                    String[] strArr3 = OooO00o.OooOO0o;
                    if (strArr3 == null || strArr3.length <= 0) {
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO0oO, o0OO000.OooO00o.OooO0oO);
                    } else {
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO0oO, OooO00o.OooOO0o[0]);
                    }
                    String[] strArr4 = OooO00o.Oooo000;
                    if (strArr4 == null || strArr4.length <= 0) {
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO0oo, o0OO000.OooO00o.OooO0oo);
                    } else {
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO0oo, OooO00o.Oooo000[0]);
                    }
                    o0OO000.OooO00o.OooO0O0();
                    try {
                        OooO0OO();
                    } catch (Exception e) {
                        oO00o00O.OooO0O0(oO00o00O.OooO0O0, "---sApp---Exception " + e.getMessage());
                        oO00o00O.OooO00o(e);
                    }
                } catch (Throwable th) {
                    oO00o00O.OooO00o(th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void OooO0OO() {
        try {
            oO0OOo0o oo0ooo0o = OooO00o;
            if (oo0ooo0o != null && oo0ooo0o.OooO0oO) {
                if (OooO0OO <= 0) {
                    OooO0OO = oO00OOOo.OooO0Oo(o0OO000.o000000O.OooO0o);
                }
                long j = o0OO000.o000oOoO.OooO;
                oO00o00O.OooO0O0(oO00o00O.OooO0O0, oO00o00O.OooO0OO("a7") + j + " ：" + OooO0OO);
                if (System.currentTimeMillis() - OooO0OO < j * 1000) {
                    List<String> list = o0000O0O.OooO0OO;
                    if (list != null && list.size() <= 0) {
                        String strOooO0o0 = oO00OOOo.OooO0o0(o0OO000.o000000O.OooOOO0);
                        String strOooO0o02 = oO00OOOo.OooO0o0(o0OO000.o000000O.OooOOO);
                        if (!TextUtils.isEmpty(strOooO0o0) && strOooO0o0.length() > 1) {
                            ArrayList arrayList = new ArrayList(Arrays.asList(strOooO0o0.substring(1, strOooO0o0.length() - 1).split(SymbolExpUtil.SYMBOL_COMMA)));
                            if (!arrayList.isEmpty()) {
                                o0000O0O.OooO0OO = arrayList;
                            }
                        }
                        if (!TextUtils.isEmpty(strOooO0o02) && strOooO0o02.length() > 1) {
                            ArrayList arrayList2 = new ArrayList(Arrays.asList(strOooO0o02.substring(1, strOooO0o02.length() - 1).split(SymbolExpUtil.SYMBOL_COMMA)));
                            if (!arrayList2.isEmpty()) {
                                o0000O0O.OooO0Oo = arrayList2;
                            }
                        }
                    }
                } else {
                    o0000O0O.OooO0OO.clear();
                    o0000O0O.OooO0Oo.clear();
                    OooO0OO = System.currentTimeMillis();
                    oO00OOOo.OooO00o(o0OO000.o000000O.OooO0o, OooO0OO);
                    if (OooO00o.OooOoo0 == 1) {
                        OooO00o();
                    } else if (C23663x.OooO0oo) {
                        oO00o00O.OooO0O0(oO00o00O.OooO0O0, "----sApp-dp");
                        o0OO000o.OooO0OO();
                    } else {
                        oO00o00O.OooO0O0(oO00o00O.OooO0O0, oO00o00O.OooO0OO("a9") + oO000Oo0.OooO0OO(C23663x.OooOOOo));
                        if (C23663x.OooOOOo != null && o0OO000.o000oOoO.OooOO0O != null) {
                            for (String str : C23663x.OooOOOo) {
                                if (o0OO000.o000oOoO.OooOO0O.containsKey(str) && !TextUtils.isEmpty(o0OO000.o000oOoO.OooOO0O.get(str))) {
                                    oO00o00O.OooO00o(oO00o00O.OooO0O0, "匹配：" + str);
                                    o0000O0O.OooO0OO.add(o0OO000.o000oOoO.OooOO0O.get(str));
                                    o0000O0O.OooO0Oo.add(str);
                                }
                            }
                            oO00OOOo.OooO00o(o0OO000.o000000O.OooOOO0, o0000O0O.OooO0OO.toString());
                            oO00OOOo.OooO00o(o0OO000.o000000O.OooOOO, o0000O0O.OooO0Oo.toString());
                        }
                    }
                }
                return;
            }
            oO00o00O.OooO0O0(oO00o00O.OooO0O0, oO00o00O.OooO0OO("a8"));
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void OooO00o() {
        String str = oO00o00O.OooO0O0;
        StringBuilder sb = new StringBuilder();
        sb.append("--sApp ");
        sb.append(o0OO000.o000oOoO.OooOO0O != null);
        oO00o00O.OooO0O0(str, sb.toString());
        if (o0OO000.o000oOoO.OooOO0O != null) {
            C23660u.OooO0Oo().OooO0OO(new OooO00o());
        }
    }

    public static void OooO0O0(String str) {
        try {
            oO00o00O.OooO0O0("-----parseExt", "---json: " + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("monitor_crash_filtration");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        o0OO000.o000oOoO.OooOOO.add(next);
                        o0OO000.o000oOoO.OooOOOO.put(next, jSONObject2.optString(next));
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
            String strOptString2 = jSONObject.optString("sensor_type");
            boolean z = !"0".equals(o0000O0O.OooO0oO);
            if (!TextUtils.isEmpty(strOptString2) && !"1".equals(strOptString2)) {
                if ("0".equals(strOptString2)) {
                    o0OO000.o000oOoO.OooOOOo = false;
                    return;
                } else {
                    if ("2".equals(strOptString2)) {
                        o0OO000.o000oOoO.OooOOOo = true;
                        return;
                    }
                    return;
                }
            }
            o0OO000.o000oOoO.OooOOOo = z;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
