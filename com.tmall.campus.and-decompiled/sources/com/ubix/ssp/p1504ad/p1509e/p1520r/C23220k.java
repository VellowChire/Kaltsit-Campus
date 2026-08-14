package com.ubix.ssp.p1504ad.p1509e.p1520r;

import android.content.Context;
import android.text.TextUtils;
import com.ubix.ssp.open.UBiXInitManger;
import com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23237d;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23240g;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23268a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.k */
/* JADX INFO: loaded from: classes7.dex */
public class C23220k {

    /* JADX INFO: renamed from: a */
    private static C23220k f72484a;

    /* JADX INFO: renamed from: b */
    private Context f72485b;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.k$a */
    public class a extends AbstractC23234a.d {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f72486b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f72487c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f72488d;

        public a(int i, String str, int i2) {
            this.f72486b = i;
            this.f72487c = str;
            this.f72488d = i2;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: b */
        public void mo78721b(C23237d c23237d) {
            if (this.f72486b < 2) {
                C23220k.this.m79551a(this.f72487c, this.f72488d);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo78709a(C23237d c23237d) {
        }
    }

    private C23220k(Context context) {
        this.f72485b = context;
    }

    /* JADX INFO: renamed from: a */
    private float m79540a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return -999.0f;
            }
            return Float.valueOf(str).floatValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -999.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C23220k m79541a(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        if (f72484a == null) {
            synchronized (UBiXInitManger.class) {
                try {
                    if (f72484a == null) {
                        f72484a = new C23220k(applicationContext);
                    }
                } finally {
                }
            }
        }
        return f72484a;
    }

    /* JADX INFO: renamed from: a */
    private String m79542a(int i, int i2, C23241a.a.d dVar, HashMap<String, String> map, String str) {
        if (i == 701 || i == 702) {
            return m79555b(map, str);
        }
        String strM79548a = m79548a(map, "__CLICK_AREA__");
        String strM79553b = m79553b(m79544a(m79547a(str.replace("__TMS__", System.currentTimeMillis() + "").replace("__TMS_END__", System.currentTimeMillis() + "").replace("__TS__", (System.currentTimeMillis() / 1000) + "").replace("__TS_END__", (System.currentTimeMillis() / 1000) + "").replace("__CLICK_XY__", m79548a(map, "__CLICK_XY__")).replace("__CLICK_ID__", m79548a(map, "__CLICK_ID__")).replace("__CLICK_AREA__", m79548a(map, "__CLICK_AREA__")).replace("__DISLIKE_IDS__", m79548a(map, "__DISLIKE_IDS__")).replace("__DURATION__", m79548a(map, "__DURATION__")).replace("__PLAY_TIME__", m79548a(map, "__PLAY_TIME__")).replace("__SKIP_TIME__", m79548a(map, "__SKIP_TIME__")).replace("__DOWN_ERR_ID__", m79548a(map, "__DOWN_ERR_ID__")).replace("__AUCTION_PRICE__", m79548a(map, "__AUCTION_PRICE__")).replace("__TRI_VAL__", m79548a(map, "__TRI_VAL__")).replace("__SLD__", m79543a(dVar, strM79548a)).replace("__MP_RESULT__", m79548a(map, "__MP_RESULT__")).replace("__U_TB_CHECK__", m79548a(map, "__U_TB_CHECK__")), map, m79549a(dVar)), dVar, map), dVar, map);
        if (i2 == 1) {
            return m79554b(strM79548a, map, strM79553b);
        }
        String strM79558c = m79558c(strM79548a, map, strM79553b);
        return i2 == 2 ? m79546a(strM79548a, map, strM79558c) : strM79558c;
    }

    /* JADX INFO: renamed from: a */
    private String m79543a(C23241a.a.d dVar, String str) {
        HashMap<String, String> mapM79556b = m79556b(dVar);
        if (str == null) {
            return "0";
        }
        if (!mapM79556b.containsKey(str)) {
            str = "default";
        }
        return mapM79556b.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m79544a(String str, C23241a.a.d dVar, HashMap<String, String> map) {
        int i;
        int i2;
        int i3;
        float fM79540a = m79540a(map.get("__X_MAX_ACC__"));
        float fM79540a2 = m79540a(map.get("__Y_MAX_ACC__"));
        float fM79540a3 = m79540a(map.get("__Z_MAX_ACC__"));
        float f = fM79540a + fM79540a2 + fM79540a3;
        int i4 = -999;
        if (f == 0.0f || f == -2997.0f) {
            i = -999;
            i2 = -999;
        } else {
            if (dVar == null || (i3 = dVar.ubixAccTimes) <= 0) {
                i3 = 100;
            }
            boolean z = true;
            if (dVar == null || TextUtils.isEmpty(dVar.ubixAccOffset)) {
                i = -999;
                i2 = -999;
                if (z) {
                    float f2 = i3;
                    i4 = (int) (fM79540a * f2);
                    i2 = (int) (fM79540a3 * f2);
                    i = (int) (fM79540a2 * f2);
                }
            } else {
                String[] strArrSplit = dVar.ubixAccOffset.split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit.length == 2 && m79552b(strArrSplit[0]) < m79552b(strArrSplit[1])) {
                    double dRandom = (Math.random() * ((double) (m79552b(strArrSplit[1]) - m79552b(strArrSplit[0])))) + ((double) m79552b(strArrSplit[0]));
                    float fAbs = Math.abs((float) Math.sqrt((fM79540a * fM79540a) + (fM79540a2 * fM79540a2) + (fM79540a3 * fM79540a3)));
                    if (fAbs < m79552b(strArrSplit[0])) {
                        double d = dRandom / ((double) fAbs);
                        double d2 = i3;
                        i4 = (int) (((double) fM79540a) * d * d2);
                        i2 = (int) (((double) fM79540a3) * d * d2);
                        i = (int) (((double) fM79540a2) * d * d2);
                        z = false;
                    }
                    if (z) {
                    }
                }
            }
        }
        return str.replace("__X_MAX_ACC__", i4 + "").replace("__Y_MAX_ACC__", i + "").replace("__Z_MAX_ACC__", i2 + "");
    }

    /* JADX INFO: renamed from: a */
    private String m79545a(String str, HashMap<String, String> map, double d) {
        String strM79548a = m79548a(map, str);
        if (TextUtils.isEmpty(strM79548a)) {
            return strM79548a;
        }
        String[] strArrSplit = strM79548a.split("_");
        int i = 0;
        String string = "";
        while (i < strArrSplit.length) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append((int) (((double) Integer.parseInt(strArrSplit[i])) / d));
            sb.append(i == strArrSplit.length + (-1) ? "" : "_");
            string = sb.toString();
            i++;
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    private String m79546a(String str, HashMap<String, String> map, String str2) {
        if (str.equals("3") || str.equals("6")) {
            return str2;
        }
        return str2.replace("__INT_DOWN_X__", m79552b(m79548a(map, "__DOWN_X__")) + "").replace("__INT_DOWN_Y__", m79552b(m79548a(map, "__DOWN_Y__")) + "").replace("__INT_UP_X__", m79552b(m79548a(map, "__UP_X__")) + "").replace("__INT_UP_Y__", m79552b(m79548a(map, "__UP_Y__")) + "").replace("__RAW_INT_DOWN_X__", m79552b(m79548a(map, "__RAW_DOWN_X__")) + "").replace("__RAW_INT_DOWN_Y__", m79552b(m79548a(map, "__RAW_DOWN_Y__")) + "").replace("__RAW_INT_UP_X__", m79552b(m79548a(map, "__RAW_UP_X__")) + "").replace("__RAW_INT_UP_Y__", m79552b(m79548a(map, "__RAW_UP_Y__")) + "");
    }

    /* JADX INFO: renamed from: a */
    private String m79547a(String str, HashMap<String, String> map, ArrayList<String> arrayList) {
        StringBuilder sb;
        StringBuilder sb2;
        double dM80168a = C23326q.m80161a().m80168a(this.f72485b);
        int iM80174h = C23326q.m80161a().m80174h(this.f72485b);
        int iM80169c = C23326q.m80161a().m80169c(this.f72485b);
        if (arrayList.contains("__REQ_WIDTH__")) {
            sb = new StringBuilder();
            iM80174h = (int) (((double) iM80174h) / dM80168a);
        } else {
            sb = new StringBuilder();
        }
        sb.append(iM80174h);
        sb.append("");
        String strReplace = str.replace("__REQ_WIDTH__", sb.toString());
        if (arrayList.contains("__REQ_HEIGHT__")) {
            sb2 = new StringBuilder();
            iM80169c = (int) (((double) iM80169c) / dM80168a);
        } else {
            sb2 = new StringBuilder();
        }
        sb2.append(iM80169c);
        sb2.append("");
        String strReplace2 = strReplace.replace("__REQ_HEIGHT__", sb2.toString());
        String strM79548a = m79548a(map, "__WIDTH__");
        String strM79548a2 = m79548a(map, "__HEIGHT__");
        if (arrayList.contains("__WIDTH__") && !TextUtils.isEmpty(strM79548a)) {
            strM79548a = ((int) (((double) Integer.parseInt(strM79548a)) / dM80168a)) + "";
        }
        String strReplace3 = strReplace2.replace("__WIDTH__", strM79548a);
        if (arrayList.contains("__HEIGHT__") && !TextUtils.isEmpty(strM79548a2)) {
            strM79548a2 = ((int) (((double) Integer.parseInt(strM79548a2)) / dM80168a)) + "";
        }
        String strReplace4 = strReplace3.replace("__HEIGHT__", strM79548a2);
        if (arrayList.contains("__DOWN_X__")) {
            m79557b("__DOWN_X__", map, dM80168a);
        }
        if (arrayList.contains("__DOWN_Y__")) {
            m79557b("__DOWN_Y__", map, dM80168a);
        }
        if (arrayList.contains("__UP_X__")) {
            m79557b("__UP_X__", map, dM80168a);
        }
        if (arrayList.contains("__UP_Y__")) {
            m79557b("__UP_Y__", map, dM80168a);
        }
        if (arrayList.contains("__RAW_DOWN_X__")) {
            m79557b("__RAW_DOWN_X__", map, dM80168a);
        }
        if (arrayList.contains("__RAW_DOWN_Y__")) {
            m79557b("__RAW_DOWN_Y__", map, dM80168a);
        }
        if (arrayList.contains("__RAW_UP_X__")) {
            m79557b("__RAW_UP_X__", map, dM80168a);
        }
        if (arrayList.contains("__RAW_UP_Y__")) {
            m79557b("__RAW_UP_Y__", map, dM80168a);
        }
        return strReplace4.replace("__IMP_AREA__", arrayList.contains("__IMP_AREA__") ? m79545a("__IMP_AREA__", map, dM80168a) : m79548a(map, "__IMP_AREA__")).replace("__BUTTON_AREA__", arrayList.contains("__BUTTON_AREA__") ? m79545a("__BUTTON_AREA__", map, dM80168a) : m79548a(map, "__BUTTON_AREA__"));
    }

    /* JADX INFO: renamed from: a */
    private String m79548a(HashMap<String, String> map, String str) {
        return map.get(str) == null ? "" : map.get(str);
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<String> m79549a(C23241a.a.d dVar) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (dVar != null && !TextUtils.isEmpty(dVar.ubixLogicalSize)) {
            if (dVar.ubixLogicalSize.contains("reqSize")) {
                arrayList.add("__REQ_WIDTH__");
                arrayList.add("__REQ_HEIGHT__");
            }
            if (dVar.ubixLogicalSize.contains("adSize")) {
                arrayList.add("__WIDTH__");
                arrayList.add("__HEIGHT__");
            }
            if (dVar.ubixLogicalSize.contains("position")) {
                arrayList.add("__DOWN_X__");
                arrayList.add("__DOWN_Y__");
                arrayList.add("__UP_X__");
                arrayList.add("__UP_Y__");
                arrayList.add("__RAW_DOWN_X__");
                arrayList.add("__RAW_DOWN_Y__");
                arrayList.add("__RAW_UP_X__");
                arrayList.add("__RAW_UP_Y__");
                arrayList.add("__INT_DOWN_X__");
                arrayList.add("__INT_DOWN_Y__");
                arrayList.add("__INT_UP_X__");
                arrayList.add("__INT_UP_Y__");
                arrayList.add("__RAW_INT_DOWN_X__");
                arrayList.add("__RAW_INT_DOWN_Y__");
                arrayList.add("__RAW_INT_UP_X__");
                arrayList.add("__RAW_INT_UP_Y__");
            }
            if (dVar.ubixLogicalSize.contains("impress")) {
                arrayList.add("__IMP_AREA__");
                arrayList.add("__BUTTON_AREA__");
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79551a(String str, int i) {
        int i2 = i + 1;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C23240g.m79644b().m79646a(str, (AbstractC23234a.d) new a(i, str, i2));
    }

    /* JADX INFO: renamed from: b */
    private int m79552b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return -999;
            }
            return Float.valueOf(str).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -999;
        }
    }

    /* JADX INFO: renamed from: b */
    private String m79553b(String str, C23241a.a.d dVar, HashMap<String, String> map) {
        String str2;
        int iM79552b = m79552b(map.get("__TURN_X__"));
        int iM79552b2 = m79552b(map.get("__TURN_Y__"));
        int iM79552b3 = m79552b(map.get("__TURN_Z__"));
        int iM79552b4 = m79552b(map.get("__TURN_TIME__"));
        float f = iM79552b + iM79552b2 + iM79552b3;
        if (f == 0.0f || f == -2997.0f) {
            iM79552b = -999;
            iM79552b2 = -999;
            iM79552b3 = -999;
        } else {
            int iM79552b5 = m79552b(map.get("__UBIX_TURN_TARGET__"));
            if (dVar != null && !TextUtils.isEmpty(dVar.ubixAngleOffset)) {
                String[] strArrSplit = dVar.ubixAngleOffset.split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit.length == 2 && m79552b(strArrSplit[0]) < m79552b(strArrSplit[1])) {
                    int iM79552b6 = (int) (((double) m79552b(strArrSplit[0])) + (Math.random() * ((double) (m79552b(strArrSplit[1]) - m79552b(strArrSplit[0])))));
                    if (iM79552b5 != 0) {
                        if (iM79552b5 != 1) {
                            if (iM79552b5 == 2 && Math.abs(iM79552b3) < m79552b(strArrSplit[0])) {
                                iM79552b3 = iM79552b3 > 0 ? iM79552b6 : iM79552b6 * (-1);
                            }
                        } else if (Math.abs(iM79552b2) < m79552b(strArrSplit[0])) {
                            iM79552b2 = iM79552b2 > 0 ? iM79552b6 : iM79552b6 * (-1);
                        }
                    } else if (Math.abs(iM79552b) < m79552b(strArrSplit[0])) {
                        iM79552b = iM79552b > 0 ? iM79552b6 : iM79552b6 * (-1);
                    }
                }
            }
        }
        String strReplace = str.replace("__TURN_X__", iM79552b + "").replace("__TURN_Y__", iM79552b2 + "").replace("__TURN_Z__", iM79552b3 + "");
        if (iM79552b4 == 0) {
            str2 = "-999";
        } else {
            str2 = iM79552b4 + "";
        }
        return strReplace.replace("__TURN_TIME__", str2);
    }

    /* JADX INFO: renamed from: b */
    private String m79554b(String str, HashMap<String, String> map, String str2) {
        if (str.equals("3") || str.equals("6")) {
            return str2;
        }
        return str2.replace("__RAW_DOWN_X__", m79552b(m79548a(map, "__RAW_DOWN_X__")) + "").replace("__RAW_DOWN_Y__", m79552b(m79548a(map, "__RAW_DOWN_Y__")) + "").replace("__RAW_UP_X__", m79552b(m79548a(map, "__RAW_UP_X__")) + "").replace("__RAW_UP_Y__", m79552b(m79548a(map, "__RAW_UP_Y__")) + "").replace("__DOWN_X__", m79552b(m79548a(map, "__DOWN_X__")) + "").replace("__DOWN_Y__", m79552b(m79548a(map, "__DOWN_Y__")) + "").replace("__UP_X__", m79552b(m79548a(map, "__UP_X__")) + "").replace("__UP_Y__", m79552b(m79548a(map, "__UP_Y__")) + "");
    }

    /* JADX INFO: renamed from: b */
    private String m79555b(HashMap<String, String> map, String str) {
        if (map == null || map.isEmpty()) {
            return str;
        }
        if (map.containsKey("__second_price__")) {
            str = str.replace("__second_price__", C23268a.m79837b(map.get("__second_price__").getBytes(Charset.forName("UTF-8"))));
        }
        if (map.containsKey("__win_price__")) {
            str = str.replace("__win_price__", C23268a.m79837b(map.get("__win_price__").getBytes(Charset.forName("UTF-8"))));
        }
        if (map.containsKey("__win_meta__")) {
            str = str.replace("__win_meta__", URLEncoder.encode(map.get("__win_meta__")));
        }
        if (map.containsKey("__loss_reason__")) {
            str = str.replace("__loss_reason__", URLEncoder.encode(map.get("__loss_reason__")));
        }
        return map.containsKey("__win_bidder__") ? str.replace("__win_bidder__", URLEncoder.encode(map.get("__win_bidder__"))) : str;
    }

    /* JADX INFO: renamed from: b */
    private HashMap<String, String> m79556b(C23241a.a.d dVar) {
        C23241a.a.g gVar;
        HashMap<String, String> map = new HashMap<>();
        map.put("4", "1");
        map.put("7", "1");
        map.put(AgooConstants.ACK_BODY_NULL, "1");
        map.put(AgooConstants.ACK_PACK_NULL, "1");
        map.put("3", "2");
        map.put("6", "2");
        map.put("default", "0");
        if (dVar != null && (gVar = dVar.ubixSldConfig) != null && !TextUtils.isEmpty(gVar.ubixMapping)) {
            try {
                C23241a.a.g gVar2 = dVar.ubixSldConfig;
                JSONObject jSONObject = new JSONObject(gVar2.ubixMapping);
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys.hasNext()) {
                    map.clear();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        for (String str : jSONObject.getString(next).split(SymbolExpUtil.SYMBOL_COMMA)) {
                            map.put(str, next);
                        }
                    }
                    if (TextUtils.isEmpty(gVar2.ubixDefault)) {
                        map.put("default", "0");
                    } else {
                        map.put("default", gVar2.ubixDefault);
                    }
                }
                return map;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    private void m79557b(String str, HashMap<String, String> map, double d) {
        if (map.containsKey(str)) {
            float fM79540a = m79540a(map.get(str));
            if (fM79540a != -999.0f) {
                map.put(str, ((float) (((double) fM79540a) / d)) + "");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private String m79558c(String str, HashMap<String, String> map, String str2) {
        if (str.equals("3") || str.equals("6")) {
            map.put("__DOWN_X__", "-999");
            map.put("__DOWN_Y__", "-999");
            map.put("__UP_X__", "-999");
            map.put("__UP_Y__", "-999");
            map.put("__RAW_DOWN_X__", "-999");
            map.put("__RAW_DOWN_Y__", "-999");
            map.put("__RAW_UP_X__", "-999");
            map.put("__RAW_UP_Y__", "-999");
        }
        return str2.replace("__RAW_DOWN_X__", m79548a(map, "__RAW_DOWN_X__")).replace("__RAW_DOWN_Y__", m79548a(map, "__RAW_DOWN_Y__")).replace("__RAW_UP_X__", m79548a(map, "__RAW_UP_X__")).replace("__RAW_UP_Y__", m79548a(map, "__RAW_UP_Y__")).replace("__DOWN_X__", m79548a(map, "__DOWN_X__")).replace("__DOWN_Y__", m79548a(map, "__DOWN_Y__")).replace("__UP_X__", m79548a(map, "__UP_X__")).replace("__UP_Y__", m79548a(map, "__UP_Y__"));
    }

    /* JADX INFO: renamed from: a */
    public void m79559a(C23241a.a aVar, int i) {
        m79560a(aVar, new HashMap<>(), i);
    }

    /* JADX INFO: renamed from: a */
    public void m79560a(C23241a.a aVar, HashMap<String, String> map, int i) {
        if (aVar == null) {
            return;
        }
        if (C23329t.f73006c) {
            C23329t.m80217b("dealTrack getEvent", aVar.ubixCreativeId + " actionId: " + i);
        }
        C23241a.a.d dVar = aVar.ubixMacroStrategy;
        int i2 = 0;
        while (true) {
            C23241a.a.i[] iVarArr = aVar.ubixTrackingEvent;
            if (i2 >= iVarArr.length) {
                return;
            }
            if (iVarArr[i2].ubixEvent == i) {
                int i3 = 0;
                while (true) {
                    String[] strArr = aVar.ubixTrackingEvent[i2].ubixUrls;
                    if (i3 < strArr.length) {
                        String strM79542a = m79542a(i, aVar.ubixReplacementType, dVar, map, strArr[i3]);
                        m79551a(strM79542a, 0);
                        C23329t.m80217b("dealTrack getEvent", "Size=" + aVar.ubixTrackingEvent[i2].ubixUrls.length + " EVENT ID= " + i + " : " + strM79542a);
                        i3++;
                    }
                }
            }
            i2++;
        }
    }
}
