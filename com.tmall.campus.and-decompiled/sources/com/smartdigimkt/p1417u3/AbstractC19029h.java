package com.smartdigimkt.p1417u3;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1343i3.C18078g;
import com.smartdigimkt.p1344i4.C18084b;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.AbstractC19212g;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1441y3.C19233c;
import com.smartdigimkt.p1442y4.AbstractC19235a0;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.u3.h */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19029h {

    /* JADX INFO: renamed from: a */
    public static String f70195a = "";

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m77939a(C18240c c18240c, C19181a c19181a) {
        Map map;
        if (!C19229g.m78213f().m78230j()) {
            String str = c19181a.f70639J;
            if (!TextUtils.isEmpty(str)) {
                String str2 = c18240c.f67750H;
                if (TextUtils.isEmpty(str2)) {
                    map = c19181a.f70683w;
                    if (map != null) {
                    }
                } else {
                    try {
                        JSONArray jSONArray = new JSONArray(str);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (TextUtils.equals(str2, jSONArray.optString(i))) {
                                break;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    map = c19181a.f70683w;
                    if (map != null) {
                        return false;
                    }
                    if (TextUtils.isEmpty(c18240c.f67749G)) {
                        return map.containsKey(c18240c.f67763a);
                    }
                    if (!map.containsKey(c18240c.f67763a)) {
                        return false;
                    }
                    String str3 = (String) map.get(c18240c.f67763a);
                    if (TextUtils.isEmpty(str3) || !str3.contains(c18240c.f67749G)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m77942b(C18240c c18240c, C19181a c19181a) {
        if (!"3000008".equals(c18240c.f67763a)) {
            if (TextUtils.isEmpty(c18240c.f67763a) || TextUtils.isEmpty(c18240c.f67750H) || TextUtils.isEmpty(c18240c.f67749G)) {
                return false;
            }
            String str = c18240c.f67763a;
            Map map = c19181a.f70685y;
            Map map2 = map != null ? (Map) map.get(str) : null;
            if (map2 == null) {
                return false;
            }
            if (map2.containsKey("0")) {
                String str2 = (String) map2.get("0");
                if (TextUtils.isEmpty(str2) || !str2.contains(c18240c.f67749G)) {
                    return false;
                }
            } else {
                if (!map2.containsKey(c18240c.f67750H)) {
                    return false;
                }
                String str3 = (String) map2.get(c18240c.f67750H);
                if (TextUtils.isEmpty(str3) || !str3.contains(c18240c.f67749G)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static void m77943c(int i, C18016a c18016a, AbstractC18074c abstractC18074c) {
        try {
            C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
            c18240c.f67763a = "1004679";
            c18240c.m77297a(c18016a);
            if (abstractC18074c instanceof C18073b) {
                c18240c.f67774l = ((C18073b) abstractC18074c).f67010o0;
            }
            c18240c.f67775m = c18016a.f66592e;
            c18240c.f67776n = abstractC18074c.f66765a;
            c18240c.f67777o = String.valueOf(abstractC18074c.mo76847e());
            c18240c.f67778p = abstractC18074c.f66741C;
            c18240c.f67779q = abstractC18074c.f66742D;
            c18240c.f67780r = String.valueOf(i);
            m77931a(c18240c);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77931a(C18240c c18240c) {
        if (C19229g.m78213f().m78225d() != null && C19229g.m78213f().f70870e) {
            C19202e.m78157a().m78159a(8, (Runnable) new RunnableC19026e(c18240c));
            return;
        }
        if (!AbstractC19244h.m78255C() || TextUtils.isEmpty("dq|wklqn")) {
            return;
        }
        String strM78242a = AbstractC19235a0.m78242a("dq|wklqn");
        Context context = C19233c.m78233a().f70912i;
        if (context == null) {
            return;
        }
        String str = c18240c.f67763a;
        str.getClass();
        if (str.equals("3000012")) {
            c18240c.f67781s = "1";
            C19202e.m78157a().m78162a(new RunnableC19027f(context, strM78242a, c18240c.m77296a().toString()));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m77941b(C18016a c18016a, AbstractC18074c abstractC18074c, String str, String str2, String str3, String str4) {
        if (c18016a == null || abstractC18074c == null) {
            return;
        }
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004648";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        c18240c.f67775m = String.valueOf(abstractC18074c.mo76847e());
        c18240c.f67776n = str;
        c18240c.f67777o = str2;
        c18240c.f67778p = str3;
        c18240c.f67779q = str4;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: b */
    public static void m77940b(int i, C18016a c18016a, AbstractC18074c abstractC18074c) {
        if (abstractC18074c == null || c18016a == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004768";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        if (abstractC18074c instanceof C18073b) {
            C18073b c18073b = (C18073b) abstractC18074c;
            c18240c.f67775m = c18073b.f67010o0;
            c18240c.f67776n = String.valueOf(c18073b.f67014s0);
        }
        c18240c.f67777o = String.valueOf(i);
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77937a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004616";
        c18240c.f67765c = str5;
        c18240c.f67774l = str;
        c18240c.f67775m = str2;
        c18240c.f67776n = str3;
        c18240c.f67777o = str4;
        c18240c.f67778p = str6;
        c18240c.f67779q = str7;
        c18240c.f67780r = String.valueOf(AbstractC19247k.m78341g(C19229g.m78213f().m78225d()) ? 1 : 0);
        C18084b c18084b = C19111d.m78055c().m78058a().f70669i0;
        c18240c.f67781s = String.valueOf(c18084b != null ? c18084b.f67093a : 1);
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77921a(AbstractC18074c abstractC18074c, C18016a c18016a) {
        if (abstractC18074c == null || c18016a == null || !(abstractC18074c instanceof AbstractC18079h)) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004697";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        c18240c.f67775m = abstractC18074c.f66767b;
        c18240c.f67776n = ((AbstractC18079h) abstractC18074c).f67010o0;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77915a(C18016a c18016a, AbstractC18074c abstractC18074c, int i, String str) {
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004706";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = String.valueOf(c18016a.f66597j);
        c18240c.f67775m = c18016a.f66592e;
        c18240c.f67776n = String.valueOf(c18016a.f66589b);
        if (abstractC18074c instanceof C18073b) {
            C18073b c18073b = (C18073b) abstractC18074c;
            c18240c.f67777o = c18073b.f67010o0;
            c18240c.f67778p = c18073b.f66765a;
        }
        c18240c.f67779q = String.valueOf(i);
        c18240c.f67780r = str;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77932a(String str, AbstractC18074c abstractC18074c, C18016a c18016a) {
        if (c18016a == null || abstractC18074c == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), "66");
        c18240c.f67763a = "1004737";
        c18240c.m77297a(c18016a);
        if (abstractC18074c instanceof C18073b) {
            C18073b c18073b = (C18073b) abstractC18074c;
            c18240c.f67774l = String.valueOf(c18073b.f67010o0);
            c18240c.f67775m = String.valueOf(c18073b.f66765a);
        }
        c18240c.f67776n = abstractC18074c.f66758T;
        c18240c.f67777o = abstractC18074c.f66759U;
        c18240c.f67778p = abstractC18074c.f66760V;
        c18240c.f67779q = str;
        c18240c.f67780r = String.valueOf(c18016a.f66589b);
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77926a(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, long j, int i, String str, long j2, String str2) {
        if (abstractC18074c == null || c18016a == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004761";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        if (abstractC18074c instanceof C18073b) {
            c18240c.f67775m = ((C18073b) abstractC18074c).f67010o0;
        }
        c18240c.f67776n = z ? "1" : "2";
        c18240c.f67777o = String.valueOf(j);
        AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
        c18240c.f67778p = abstractC18075d != null ? abstractC18075d.f66936v1 : "";
        c18240c.f67779q = abstractC18075d != null ? AbstractC19212g.m78189a(new StringBuilder(), abstractC18074c.f66791w.f66933u1, "") : "";
        c18240c.f67780r = abstractC18074c.f66791w != null ? AbstractC19212g.m78189a(new StringBuilder(), abstractC18074c.f66791w.f66945y1, "") : "";
        c18240c.f67781s = abstractC18074c.f66791w != null ? AbstractC19212g.m78189a(new StringBuilder(), abstractC18074c.f66791w.f66948z1, "") : "";
        if (!z) {
            c18240c.f67782t = String.valueOf(i);
            c18240c.f67783u = str;
        }
        if (j2 > 0) {
            c18240c.f67784v = String.valueOf(j2);
        }
        c18240c.f67785w = str2;
        c18240c.f67786x = abstractC18074c.f66791w != null ? AbstractC19212g.m78189a(new StringBuilder(), abstractC18074c.f66791w.f66797A1, "") : "";
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77922a(AbstractC18074c abstractC18074c, C18016a c18016a, int i, int i2) {
        if (abstractC18074c == null || c18016a == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004747";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        if (abstractC18074c instanceof C18073b) {
            c18240c.f67775m = ((C18073b) abstractC18074c).f67010o0;
        }
        c18240c.f67776n = String.valueOf(i);
        if (i2 > 0) {
            c18240c.f67777o = String.valueOf(i2);
        }
        c18240c.f67778p = String.valueOf(abstractC18074c.f66783o);
        c18240c.f67779q = abstractC18074c.f66779k;
        c18240c.f67780r = abstractC18074c.f66780l;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77923a(AbstractC18074c abstractC18074c, C18016a c18016a, int i, boolean z, int i2, String str) {
        if (abstractC18074c == null || c18016a == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004748";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        if (abstractC18074c instanceof C18073b) {
            c18240c.f67775m = ((C18073b) abstractC18074c).f67010o0;
        }
        if (TextUtils.isEmpty(str)) {
            c18240c.f67776n = abstractC18074c.f66779k;
        } else {
            c18240c.f67776n = str;
        }
        c18240c.f67777o = abstractC18074c.f66780l;
        c18240c.f67778p = String.valueOf(i);
        if (i != 1 && z) {
            c18240c.f67779q = z ? "1" : "2";
        }
        if (i == 3 && i2 > 0) {
            c18240c.f67780r = String.valueOf(i2);
        }
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77925a(AbstractC18074c abstractC18074c, C18016a c18016a, String str, String str2) {
        AbstractC18075d abstractC18075d;
        if (c18016a != null) {
            try {
                C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
                c18240c.f67763a = "3000015";
                c18240c.m77297a(c18016a);
                c18240c.f67774l = abstractC18074c.f66765a;
                c18240c.f67775m = c18016a.f66592e;
                c18240c.f67776n = str;
                if (str2 != null && !str2.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str2);
                    c18240c.f67777o = new JSONArray((Collection<?>) arrayList).toString();
                }
                if (str == "3" && (abstractC18075d = abstractC18074c.f66791w) != null) {
                    c18240c.f67778p = String.valueOf(abstractC18075d.f66869Z);
                }
                m77931a(c18240c);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77929a(AbstractC18079h abstractC18079h, C18016a c18016a, int i, ArrayList arrayList, ArrayList arrayList2, LinkedHashMap linkedHashMap) {
        if (c18016a == null) {
            return;
        }
        if (i == 8 || i == 9 || i == 24 || i == 10 || i == 36) {
            try {
                if (!arrayList.isEmpty() && arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = i == 8 ? 1 : i == 9 ? 2 : i == 24 ? 3 : i == 10 ? 4 : 5;
                    C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
                    c18240c.f67763a = "3000016";
                    c18240c.m77297a(c18016a);
                    c18240c.f67774l = abstractC18079h instanceof C18073b ? String.valueOf(((C18073b) abstractC18079h).f67010o0) : "";
                    c18240c.f67775m = abstractC18079h.f66765a;
                    c18240c.f67776n = String.valueOf(i2);
                    c18240c.f67777o = new JSONArray((Collection<?>) arrayList).toString();
                    c18240c.f67778p = new JSONArray((Collection<?>) arrayList2).toString();
                    String string = (linkedHashMap == null || linkedHashMap.isEmpty()) ? "{}" : new JSONObject((Map<?, ?>) linkedHashMap).toString();
                    if (i2 == 1) {
                        c18240c.f67779q = string;
                    } else if (i2 == 2) {
                        c18240c.f67780r = string;
                    } else if (i2 == 3) {
                        c18240c.f67781s = string;
                    } else if (i2 == 4) {
                        c18240c.f67782t = string;
                    } else {
                        c18240c.f67783u = string;
                    }
                    m77931a(c18240c);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77912a(int i, C18016a c18016a, AbstractC18074c abstractC18074c) {
        if (abstractC18074c == null || c18016a == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004749";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        if (abstractC18074c instanceof C18073b) {
            c18240c.f67775m = ((C18073b) abstractC18074c).f67010o0;
        }
        c18240c.f67776n = abstractC18074c.f66779k;
        c18240c.f67777o = String.valueOf(i);
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77914a(C18016a c18016a, int i, String str, LinkedHashMap linkedHashMap, int i2, int i3, int i4, String str2, int i5, int i6, long j, String str3, int i7, boolean z) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004675";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = str;
        c18240c.f67775m = String.valueOf(i);
        c18240c.f67777o = String.valueOf(i2);
        c18240c.f67778p = String.valueOf(i3);
        c18240c.f67779q = String.valueOf(i4);
        c18240c.f67780r = str2;
        c18240c.f67781s = String.valueOf(i5);
        if (i6 >= 0) {
            c18240c.f67782t = String.valueOf(i6);
        }
        if (j > 0) {
            c18240c.f67783u = String.valueOf(j);
        }
        if (!TextUtils.isEmpty(str3)) {
            c18240c.f67784v = str3;
        }
        if (i7 > 0) {
            c18240c.f67785w = String.valueOf(i7);
        }
        if (linkedHashMap != null && linkedHashMap.size() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    jSONObject.put((String) entry.getKey(), (JSONArray) entry.getValue());
                }
                c18240c.f67786x = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        if (z) {
            c18240c.f67787y = "1";
        }
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77924a(AbstractC18074c abstractC18074c, C18016a c18016a, int i, boolean z, int i2, String str, int i3, int i4) {
        AbstractC18075d abstractC18075d;
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004719";
        c18240c.m77297a(c18016a);
        if (abstractC18074c instanceof C18073b) {
            C18073b c18073b = (C18073b) abstractC18074c;
            c18240c.f67774l = c18073b.f67010o0;
            c18240c.f67775m = c18073b.f66765a;
        }
        c18240c.f67776n = z ? "2" : "1";
        if (i2 > 0) {
            c18240c.f67777o = String.valueOf(i2);
            if (!TextUtils.isEmpty(str)) {
                c18240c.f67778p = str;
            }
            if (i3 > 0) {
                c18240c.f67779q = String.valueOf(i3);
            }
        } else {
            c18240c.f67777o = "1";
        }
        c18240c.f67780r = String.valueOf(c18016a.f66589b);
        if (abstractC18074c != null && (abstractC18075d = abstractC18074c.f66791w) != null) {
            c18240c.f67781s = abstractC18075d.f66937w;
        }
        c18240c.f67782t = String.valueOf(i);
        c18240c.f67783u = String.valueOf(i4);
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77934a(String str, String str2, String str3, int i, String str4, long j, long j2, AbstractC18074c abstractC18074c, int i2, long j3) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004642";
        c18240c.f67764b = str;
        if (abstractC18074c != null) {
            c18240c.f67759Q = abstractC18074c.f66761W;
            c18240c.f67760R = abstractC18074c.f66762X;
            c18240c.f67783u = abstractC18074c.f66781m;
            c18240c.f67785w = abstractC18074c.f66779k;
            if (abstractC18074c instanceof C18073b) {
                c18240c.f67784v = ((C18073b) abstractC18074c).f67010o0;
            }
        }
        c18240c.f67774l = str2;
        c18240c.f67775m = str3;
        c18240c.f67776n = String.valueOf(i);
        if (i == 3 || i == 10) {
            c18240c.f67777o = str4;
        } else if (i == 2) {
            c18240c.f67778p = String.valueOf(j);
            c18240c.f67779q = String.valueOf(j2 / 1024.0f);
        }
        if (i == 11) {
            c18240c.f67780r = "" + i2;
        }
        if (i == 13) {
            if (abstractC18074c != null && TextUtils.isEmpty(abstractC18074c.f66781m) && TextUtils.isEmpty(abstractC18074c.f66779k)) {
                c18240c.f67781s = "1";
            } else {
                c18240c.f67781s = "0";
            }
        }
        if (i == 6 || i == 9 || i == 12) {
            c18240c.f67782t = String.valueOf(System.currentTimeMillis() - j3);
        }
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77930a(AbstractC18079h abstractC18079h, ArrayList arrayList, ArrayList arrayList2) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004771";
        c18240c.f67764b = abstractC18079h.f66792x;
        c18240c.f67759Q = abstractC18079h.f66761W;
        c18240c.f67760R = abstractC18079h.f66762X;
        c18240c.f67774l = abstractC18079h.f66765a;
        c18240c.f67775m = abstractC18079h.f66781m;
        if (abstractC18079h instanceof C18073b) {
            c18240c.f67776n = ((C18073b) abstractC18079h).f67010o0;
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray((Collection<?>) arrayList);
                JSONArray jSONArray2 = new JSONArray((Collection<?>) arrayList2);
                jSONObject.put("success", jSONArray);
                jSONObject.put("fail", jSONArray2);
                c18240c.f67777o = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77917a(C18016a c18016a, AbstractC18074c abstractC18074c, String str, String str2, int i, int i2, String str3) {
        if (c18016a == null || abstractC18074c == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004650";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        c18240c.f67775m = String.valueOf(abstractC18074c.mo76847e());
        c18240c.f67776n = str;
        c18240c.f67777o = str2;
        c18240c.f67778p = String.valueOf(i);
        if (abstractC18074c instanceof C18073b) {
            c18240c.f67780r = String.valueOf(((C18073b) abstractC18074c).f67010o0);
        }
        c18240c.f67781s = String.valueOf(c18016a.f66589b);
        if (i2 > 0) {
            c18240c.f67782t = String.valueOf(i2);
        }
        c18240c.f67783u = str3;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77916a(C18016a c18016a, AbstractC18074c abstractC18074c, String str, String str2, int i) {
        if (c18016a == null || abstractC18074c == null) {
            return;
        }
        boolean z = i == 0;
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "1004728";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        c18240c.f67775m = String.valueOf(c18016a.f66605r.f66894h1);
        c18240c.f67776n = String.valueOf(z ? 1 : 2);
        c18240c.f67777o = str;
        c18240c.f67778p = str2;
        if (!z) {
            c18240c.f67779q = String.valueOf(i);
        }
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77919a(C18016a c18016a, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, String str8, String str9, String str10) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004715";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = str;
        c18240c.f67775m = str2;
        c18240c.f67776n = str3;
        c18240c.f67777o = str4;
        c18240c.f67778p = "" + j;
        c18240c.f67779q = str5;
        c18240c.f67780r = str6;
        c18240c.f67781s = str7;
        c18240c.f67782t = str8;
        c18240c.f67783u = str9;
        c18240c.f67784v = str10;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77927a(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, String str, double d, double d2, long j, long j2, long j3, int i) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004764";
        c18240c.m77297a(c18016a);
        if (abstractC18074c != null) {
            c18240c.f67774l = String.valueOf(abstractC18074c.mo76847e());
            if (abstractC18074c instanceof C18073b) {
                c18240c.f67776n = ((C18073b) abstractC18074c).f67010o0;
                c18240c.f67777o = abstractC18074c.f66765a;
            }
            c18240c.f67778p = abstractC18074c.f66777i;
        }
        if (c18016a != null) {
            c18240c.f67775m = String.valueOf(c18016a.f66589b);
            AbstractC18075d abstractC18075d = c18016a.f66605r;
            if (abstractC18075d != null) {
                c18240c.f67783u = String.valueOf(abstractC18075d.f66852T);
            }
        }
        c18240c.f67779q = z ? "1" : "2";
        if (!TextUtils.isEmpty(str)) {
            c18240c.f67780r = str;
        }
        if (d > 0.0d) {
            c18240c.f67781s = String.valueOf(Math.round(d / 1024.0d));
        }
        if (d2 > 0.0d) {
            c18240c.f67782t = String.valueOf(Math.round(d2 / 1024.0d));
        }
        if (j > 0) {
            c18240c.f67784v = String.valueOf(j);
        }
        if (j2 > 0) {
            c18240c.f67785w = String.valueOf(j2);
        }
        if (j3 > 0) {
            c18240c.f67786x = String.valueOf(j3);
        }
        if (i > 0) {
            c18240c.f67787y = String.valueOf(i);
        }
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77920a(C18073b c18073b, C18016a c18016a, String str, C18078g c18078g, boolean z, int i) {
        String str2;
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(66));
        c18240c.f67763a = "1004704";
        c18240c.m77297a(c18016a);
        if (c18073b != null) {
            str2 = c18073b.f66765a;
        } else {
            str2 = "";
        }
        c18240c.f67774l = str2;
        c18240c.f67775m = "2";
        c18240c.f67776n = String.valueOf(c18016a.f66589b);
        if (!TextUtils.isEmpty(str)) {
            c18240c.f67777o = str;
        }
        c18240c.f67778p = String.valueOf(c18078g.f66994b - c18078g.f66993a);
        c18240c.f67779q = String.valueOf(c18078g.f66995c - c18078g.f66993a);
        if (c18073b != null) {
            c18240c.f67780r = c18073b.f66738w0 == 1 ? "1" : "0";
        } else {
            c18240c.f67780r = "0";
        }
        c18240c.f67781s = String.valueOf(c18078g.f66997e - c18078g.f66996d);
        c18240c.f67782t = c18016a.f66607t ? "1" : "0";
        c18240c.f67783u = String.valueOf(c18078g.f66994b - c18078g.f66995c);
        c18240c.f67784v = z ? "1" : "0";
        long j = c18078g.f66998f;
        if (j > 0) {
            long j2 = c18078g.f66999g;
            if (j2 > 0) {
                c18240c.f67785w = String.valueOf(j2 - j);
            }
        }
        c18240c.f67786x = String.valueOf(i);
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77933a(String str, String str2) {
        boolean z = !str.isEmpty();
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004729";
        c18240c.f67774l = Build.MANUFACTURER;
        c18240c.f67775m = z ? "1" : "2";
        if (z) {
            c18240c.f67776n = str;
        } else {
            c18240c.f67777o = str2;
        }
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77911a(int i, int i2, String str, long j) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004769";
        try {
            c18240c.f67774l = Build.MANUFACTURER;
        } catch (Throwable unused) {
        }
        c18240c.f67775m = String.valueOf(i);
        c18240c.f67776n = String.valueOf(i2);
        if (!TextUtils.isEmpty(str)) {
            c18240c.f67777o = str;
        }
        c18240c.f67778p = String.valueOf(j);
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77918a(C18016a c18016a, AbstractC18074c abstractC18074c, String str, String str2, String str3, String str4) {
        if (c18016a == null || abstractC18074c == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(66));
        c18240c.f67763a = "1004743";
        c18240c.f67764b = c18016a.f66593f;
        c18240c.f67765c = c18016a.f66588a;
        c18240c.m77297a(c18016a);
        c18240c.f67774l = str;
        if (abstractC18074c instanceof C18073b) {
            C18073b c18073b = (C18073b) abstractC18074c;
            c18240c.f67775m = String.valueOf(c18073b.f67010o0);
            c18240c.f67776n = String.valueOf(c18073b.f66765a);
        }
        c18240c.f67777o = String.valueOf(c18016a.f66589b);
        c18240c.f67778p = str2;
        c18240c.f67779q = "2";
        c18240c.f67780r = str3;
        c18240c.f67781s = str4;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77938a(boolean z, String str, AbstractC17852f abstractC17852f, long j, int i) {
        C18240c c18240c = new C18240c("", null);
        c18240c.f67763a = "3000003";
        if (abstractC17852f != null) {
            C18238a c18238a = abstractC17852f.f66037l;
            if (c18238a != null) {
                c18240c.m77298a(c18238a);
            }
            C18073b c18073b = abstractC17852f.f66030e;
            if (c18073b instanceof C18073b) {
                c18240c.f67777o = c18073b.f67010o0;
            }
            c18240c.f67778p = c18073b != null ? c18073b.f66765a : "";
        }
        c18240c.f67774l = z ? "1" : "0";
        c18240c.f67775m = String.valueOf(i);
        c18240c.f67776n = String.valueOf(j);
        c18240c.f67765c = str;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77913a(long j, long j2, String str, String str2) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "3000009";
        if (!TextUtils.isEmpty(str2)) {
            c18240c.f67765c = str2;
        }
        c18240c.f67774l = str;
        c18240c.f67775m = String.valueOf(j);
        c18240c.f67776n = String.valueOf(j2);
        c18240c.f67777o = String.valueOf(j2 - j);
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77935a(String str, String str2, String str3, String str4) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "3000010";
        c18240c.f67766d = str3;
        c18240c.f67774l = str2;
        c18240c.f67775m = str;
        c18240c.f67776n = str4;
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77928a(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, boolean z2) {
        String string;
        if (abstractC18074c == null || c18016a == null) {
            return;
        }
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
        c18240c.f67763a = "3000011";
        c18240c.m77297a(c18016a);
        c18240c.f67774l = abstractC18074c.f66765a;
        if (abstractC18074c instanceof C18073b) {
            c18240c.f67775m = ((C18073b) abstractC18074c).f67010o0;
        }
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        if (abstractC18075d != null) {
            c18240c.f67776n = String.valueOf(abstractC18075d.f66921q1);
            c18240c.f67779q = String.valueOf(c18016a.f66605r.f66839O1);
            AbstractC18075d abstractC18075d2 = c18016a.f66605r;
            if (abstractC18075d2.f66839O1 == 2) {
                string = String.valueOf(abstractC18075d2.f66848R1);
            } else {
                List list = abstractC18075d2.f66845Q1;
                if (list == null) {
                    string = "";
                } else {
                    string = list.toString();
                }
            }
            c18240c.f67780r = string;
            c18240c.f67781s = String.valueOf(c18016a.f66605r.f66924r1);
        }
        c18240c.f67777o = z ? "1" : "2";
        c18240c.f67778p = z2 ? "1" : "2";
        m77931a(c18240c);
    }

    /* JADX INFO: renamed from: a */
    public static void m77936a(String str, String str2, String str3, String str4, String str5, long j) {
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "3000012";
        c18240c.f67774l = str;
        c18240c.f67775m = str2;
        c18240c.f67776n = str3;
        c18240c.f67777o = str4;
        c18240c.f67778p = str5;
        c18240c.f67780r = String.valueOf(SystemClock.elapsedRealtime() - j);
        m77931a(c18240c);
    }
}
