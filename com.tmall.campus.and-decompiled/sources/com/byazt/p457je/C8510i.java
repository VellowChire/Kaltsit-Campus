package com.byazt.p457je;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.je.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 936, 73})
public class C8510i {

    /* JADX INFO: renamed from: vf */
    public static final Map<String, vf> f37490vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.byazt.je.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 936, 304})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f37491a;

        /* JADX INFO: renamed from: dt */
        public Set<String> f37492dt;

        /* JADX INFO: renamed from: i */
        public int f37493i;

        /* JADX INFO: renamed from: t */
        public Set<String> f37494t;

        /* JADX INFO: renamed from: vf */
        public String f37495vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m38998vf(JSONArray jSONArray) {
        int iOptInt;
        if (jSONArray == null || jSONArray.length() <= 0) {
            f37490vf.clear();
            return;
        }
        f37490vf.clear();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("id");
                if (!TextUtils.isEmpty(strOptString)) {
                    vf vfVar = new vf();
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("t");
                    vfVar.f37495vf = strOptString;
                    vfVar.f37491a = iOptInt2;
                    if (iOptInt2 == 1) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("a");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            vfVar.f37492dt = new HashSet();
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                vfVar.f37492dt.add(jSONArrayOptJSONArray.optString(i2));
                            }
                            f37490vf.put(strOptString, vfVar);
                        }
                    } else if (iOptInt2 == 2) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(C13009t.f54750k);
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                            vfVar.f37494t = new HashSet();
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                vfVar.f37494t.add(jSONArrayOptJSONArray2.optString(i3));
                            }
                            f37490vf.put(strOptString, vfVar);
                        }
                    } else if ((iOptInt2 == 3 || iOptInt2 == 4) && (iOptInt = jSONObjectOptJSONObject.optInt("c", -1)) != -1) {
                        vfVar.f37493i = iOptInt;
                        f37490vf.put(strOptString, vfVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static vf m38996vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f37490vf.get(str);
    }

    /* JADX INFO: renamed from: a */
    private static String m38994a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        str.hashCode();
        switch (str) {
            case "pangle":
                return "376434";
            case "sigmob":
                return "476747";
            case "ks":
                return "575683";
            case "gdt":
                return "384735";
            case "baidu":
                return "476385";
            case "unity":
                return "846469";
            case "mintegral":
                return "765380";
            default:
                return str;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m38999vf(vf vfVar, double d, String str, String str2) {
        if (!f37490vf.isEmpty() && vfVar != null) {
            int i = vfVar.f37491a;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && d > 0.0d && d <= vfVar.f37493i) {
                            return true;
                        }
                    } else if (d > 0.0d && d >= vfVar.f37493i) {
                        return true;
                    }
                } else if (vfVar.f37494t.contains(str2)) {
                    return true;
                }
            } else if (vfVar.f37492dt.contains(m38994a(str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static vf m38995vf(C10105a c10105a, C9711fo c9711fo) {
        if (f37490vf.isEmpty()) {
            return null;
        }
        Map<String, Object> mapMo49233xj = c10105a.mo49233xj();
        Object obj = mapMo49233xj.get("on_shield");
        Object obj2 = mapMo49233xj.get("id_list");
        if ((obj instanceof Integer) && (obj2 instanceof List) && c9711fo != null && ((Integer) obj).intValue() == 1) {
            ArrayList<vf> arrayList = new ArrayList();
            try {
                Iterator it = ((List) obj2).iterator();
                boolean z = false;
                boolean z2 = false;
                while (it.hasNext()) {
                    vf vfVarM38996vf = m38996vf((String) it.next());
                    if (vfVarM38996vf != null) {
                        int i = vfVarM38996vf.f37491a;
                        if (i == 3) {
                            if (!z) {
                                arrayList.add(vfVarM38996vf);
                                z = true;
                            }
                        } else if (i != 4) {
                            arrayList.add(vfVarM38996vf);
                        } else if (!z2) {
                            arrayList.add(vfVarM38996vf);
                            z2 = true;
                        }
                    }
                }
                Collections.sort(arrayList, new Comparator<vf>() { // from class: com.byazt.je.i.1
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                    public int compare(vf vfVar, vf vfVar2) {
                        return vfVar.f37491a - vfVar2.f37491a;
                    }
                });
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
            if (!arrayList.isEmpty()) {
                m38997vf(arrayList);
                for (vf vfVar : arrayList) {
                    if (m38999vf(vfVar, c9711fo.m46684e(), c9711fo.m46680cz(), c9711fo.m46698jq())) {
                        return vfVar;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static void m38997vf(List<vf> list) {
        if (list.size() >= 2) {
            int size = list.size();
            int i = size - 1;
            if (list.get(i).f37491a != 4) {
                return;
            }
            int i2 = size - 2;
            if (list.get(i2).f37491a == 3 && list.get(i2).f37493i <= list.get(i).f37493i) {
                list.remove(list.size() - 1);
                list.remove(list.size() - 1);
            }
        }
    }
}
