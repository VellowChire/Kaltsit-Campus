package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.text.TextUtils;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23247g;
import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.o */
/* JADX INFO: loaded from: classes7.dex */
public class C23324o {

    /* JADX INFO: renamed from: a */
    private static String[] f72923a = null;

    /* JADX INFO: renamed from: b */
    private static String[] f72924b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f72925c = false;

    /* JADX INFO: renamed from: d */
    public static int f72926d = -1;

    /* JADX INFO: renamed from: e */
    public static long f72927e = 600000;

    /* JADX INFO: renamed from: f */
    public static boolean f72928f = false;

    /* JADX INFO: renamed from: g */
    public static List<C23247g.c> f72929g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public static List<C23247g.c> f72930h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public static long f72931i = 600000;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.o$a */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            C23324o.m80153b();
        }
    }

    /* JADX INFO: renamed from: a */
    private static HashMap<String, ArrayList<String>> m80148a(C23247g.c[] cVarArr) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        if (cVarArr != null && cVarArr.length > 0) {
            for (C23247g.c cVar : cVarArr) {
                if (m80151a(cVar.ubixAskName)) {
                    arrayList.add(cVar.ubixInstallTag + "");
                } else {
                    arrayList2.add(cVar.ubixNotInstallTag + "");
                }
            }
        }
        map.put("positive", arrayList);
        map.put("negative", arrayList2);
        return map;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m80150a(File file, String str) {
        File parentFile;
        if (file == null || (parentFile = file.getParentFile()) == null || !parentFile.exists()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(parentFile.getAbsoluteFile());
        sb.append(File.separator);
        sb.append(str);
        return new File(sb.toString()).exists();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80151a(String str) {
        return !TextUtils.isEmpty(str) && (m80150a(C23319j.m80103b(C23312c.m80008e()).getParentFile(), str) || m80150a(C23319j.m80106d(C23312c.m80008e()).getParentFile(), str));
    }

    /* JADX INFO: renamed from: a */
    public static String[][] m80152a(Context context) {
        Object objNewInstance;
        if (f72928f) {
            long jM80233c = C23330u.m80233c(context, "ubix_sp_castle", "analysis_detect_last_time");
            boolean zBooleanValue = C23330u.m80226a(context, "ubix_sp_castle", "analysis_detect_insert_list").booleanValue();
            if (System.currentTimeMillis() - jM80233c >= f72931i || !zBooleanValue) {
                C23330u.m80227a(context, "ubix_sp_castle", "analysis_detect_last_time", System.currentTimeMillis());
                try {
                    HashMap<String, ArrayList<String>> mapM80148a = m80148a((C23247g.c[]) f72930h.toArray(new C23247g.c[0]));
                    if (mapM80148a != null) {
                        String[] strArr = mapM80148a.get("positive") != null ? (String[]) mapM80148a.get("positive").toArray(new String[0]) : new String[0];
                        C23330u.m80232b(context, "ubix_sp_guarder", "analysis_install_tag_list", Arrays.toString(strArr));
                        return new String[][]{strArr, new String[0]};
                    }
                    objNewInstance = Array.newInstance((Class<?>) String.class, 2, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                    objNewInstance = Array.newInstance((Class<?>) String.class, 2, 0);
                }
            } else {
                try {
                    return new String[][]{m80155b(C23330u.m80234d(context, "ubix_sp_guarder", "analysis_install_tag_list")), new String[0]};
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    objNewInstance = Array.newInstance((Class<?>) String.class, 2, 0);
                }
            }
        } else {
            objNewInstance = Array.newInstance((Class<?>) String.class, 2, 0);
        }
        return (String[][]) objNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m80153b() {
        try {
            HashMap<String, ArrayList<String>> mapM80148a = m80148a((C23247g.c[]) f72929g.toArray(new C23247g.c[0]));
            if (mapM80148a != null) {
                ArrayList<String> arrayList = mapM80148a.get("positive");
                ArrayList<String> arrayList2 = mapM80148a.get("negative");
                if (arrayList != null) {
                    f72923a = (String[]) arrayList.toArray(new String[0]);
                    C23330u.m80232b(C23312c.m80008e(), "ubix_sp_villager", "install_result_array", Arrays.toString(f72923a));
                }
                if (arrayList2 != null) {
                    f72924b = (String[]) arrayList2.toArray(new String[0]);
                    C23330u.m80232b(C23312c.m80008e(), "ubix_sp_villager", "not_install_result_array", Arrays.toString(f72924b));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m80154b(Context context) {
        if (f72925c) {
            if (f72926d == 1) {
                m80156c(context);
            } else {
                m80158d(context);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static String[] m80155b(String str) {
        String[] strArr;
        if (TextUtils.isEmpty(str)) {
            return new String[0];
        }
        JSONArray jSONArray = new JSONArray(str);
        if (jSONArray.length() > 0) {
            strArr = new String[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                strArr[i] = jSONArray.get(i) + "";
            }
        } else {
            strArr = null;
        }
        return strArr == null ? new String[0] : strArr;
    }

    /* JADX INFO: renamed from: c */
    private static void m80156c(Context context) {
        String[] strArr;
        if (System.currentTimeMillis() - C23330u.m80233c(context, "ubix_sp_village", "install_chk_inr_last_time") < f72927e) {
            C23329t.m80216b("packages checked interval less than " + f72927e + ", skip ");
            if (f72923a == null || f72924b == null) {
                f72923a = m80155b(C23330u.m80234d(context, "ubix_sp_villager", "install_result_array"));
                f72924b = m80155b(C23330u.m80234d(context, "ubix_sp_villager", "not_install_result_array"));
                return;
            }
            return;
        }
        C23330u.m80227a(context, "ubix_sp_village", "install_chk_inr_last_time", System.currentTimeMillis());
        List<C23247g.c> list = f72929g;
        if (list == null || list.isEmpty()) {
            return;
        }
        String[] strArr2 = f72923a;
        if (strArr2 == null || (strArr = f72924b) == null || (strArr2.length == 0 && strArr.length == 0)) {
            m80153b();
            return;
        }
        if (C23312c.f72765d == null) {
            C23312c.f72765d = Executors.newFixedThreadPool(1);
        }
        C23312c.f72765d.execute(new a());
    }

    /* JADX INFO: renamed from: c */
    public static String[] m80157c() {
        String[] strArr = f72923a;
        return strArr != null ? strArr : new String[0];
    }

    /* JADX INFO: renamed from: d */
    private static void m80158d(Context context) {
        if (System.currentTimeMillis() - C23330u.m80233c(context, "ubix_sp_village", "install_chk_inr_last_time") < f72927e) {
            C23329t.m80216b("scheme checked interval less than " + f72927e + ", skip ");
            if (f72923a == null || f72924b == null) {
                f72923a = m80155b(C23330u.m80234d(context, "ubix_sp_villager", "install_result_array"));
                f72924b = m80155b(C23330u.m80234d(context, "ubix_sp_villager", "not_install_result_array"));
                return;
            }
            return;
        }
        C23330u.m80227a(context, "ubix_sp_village", "install_chk_inr_last_time", System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < f72929g.size(); i++) {
            String str = f72929g.get(i).ubixAskName;
            if (!TextUtils.isEmpty(str.trim()) && str.trim().contains("://") && C23312c.m79987a(context, C23312c.m79999c(str))) {
                C23329t.m80217b("initConfig", "默认扫包已安装: " + str);
                arrayList.add(f72929g.get(i).ubixInstallTag);
            } else {
                C23329t.m80217b("initConfig", "默认扫包未安装: " + str);
                arrayList2.add(f72929g.get(i).ubixNotInstallTag);
            }
        }
        f72923a = (String[]) arrayList.toArray(new String[0]);
        f72924b = (String[]) arrayList2.toArray(new String[0]);
        C23330u.m80232b(context, "ubix_sp_villager", "install_result_array", Arrays.toString(f72923a));
        C23330u.m80232b(context, "ubix_sp_villager", "not_install_result_array", Arrays.toString(f72924b));
    }

    /* JADX INFO: renamed from: d */
    public static String[] m80159d() {
        String[] strArr = f72924b;
        return strArr != null ? strArr : new String[0];
    }
}
