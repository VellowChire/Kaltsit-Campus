package com.alipay.sdk.p048m.p087u;

import com.alipay.sdk.p048m.p067j.EnumC3714c;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p085s.C3770a;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.l */
/* JADX INFO: loaded from: classes2.dex */
public class C3784l {

    /* JADX INFO: renamed from: a */
    public static final String f5616a = "resultStatus";

    /* JADX INFO: renamed from: b */
    public static final String f5617b = "memo";

    /* JADX INFO: renamed from: c */
    public static final String f5618c = "result";

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m2991a(C3770a c3770a, String str) {
        Map<String, String> mapM2990a = m2990a();
        try {
            return m2992a(str);
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5141q, th);
            return mapM2990a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m2993b(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C3781i.f5608d));
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m2990a() {
        EnumC3714c enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.CANCELED.m2587b());
        HashMap map = new HashMap();
        map.put(f5616a, Integer.toString(enumC3714cM2583b.m2587b()));
        map.put(f5617b, enumC3714cM2583b.m2584a());
        map.put("result", "");
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m2992a(String str) {
        String[] strArrSplit = str.split(";");
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String strSubstring = str2.substring(0, str2.indexOf("={"));
            map.put(strSubstring, m2993b(str2, strSubstring));
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static String m2989a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(^|;)" + str2 + "=\\{([^}]*?)\\}").matcher(str);
            if (matcher.find()) {
                return matcher.group(2);
            }
        } catch (Throwable th) {
            C3777e.m2955a(th);
        }
        return "?";
    }
}
