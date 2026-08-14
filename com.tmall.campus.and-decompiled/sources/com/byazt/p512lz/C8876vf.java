package com.byazt.p512lz;

import android.text.TextUtils;
import com.baidu.mobads.sdk.api.SplashAd;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p567om.C9313a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1460, 16})
public class C8876vf {

    /* JADX INFO: renamed from: a */
    public static final String[] f39285a;

    /* JADX INFO: renamed from: dt */
    public static final ArrayList<String> f39286dt;

    /* JADX INFO: renamed from: t */
    public static final ArrayList<String> f39287t;

    /* JADX INFO: renamed from: vf */
    public static final ArrayList<vf> f39288vf = new ArrayList<>();

    /* JADX INFO: renamed from: com.byazt.lz.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1460, 303})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f39289a;

        /* JADX INFO: renamed from: t */
        public String f39290t;

        /* JADX INFO: renamed from: vf */
        public String f39291vf;

        public vf(String str, int i, String str2) {
            this.f39291vf = str;
            this.f39289a = i;
            this.f39290t = str2;
        }
    }

    static {
        String[] strArr = {"TTTransparentActivity", "openadsdk", "com.byazt.odb", "com.qq", "com.kwad", "baidu", "mbridge", "sigmob", MediationConstant.ADN_UNITY, MediationConstant.ADN_KLEVIN};
        f39285a = strArr;
        f39287t = new ArrayList<>(Arrays.asList(strArr));
        f39286dt = new ArrayList<>();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m41280vf(String str, int i, int i2) {
        ArrayList<vf> arrayList = f39288vf;
        if (arrayList.size() <= 0) {
            return TextUtils.equals("baidu", str);
        }
        for (vf vfVar : arrayList) {
            if (vfVar != null && TextUtils.equals(vfVar.f39291vf, str) && i2 == vfVar.f39289a) {
                String str2 = vfVar.f39290t;
                InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf(str);
                String networkSdkVersion = interfaceC9133dtM44000vf != null ? interfaceC9133dtM44000vf.getNetworkSdkVersion() : null;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(networkSdkVersion)) {
                    if (str2.startsWith("<=")) {
                        return m41281vf(networkSdkVersion, str2);
                    }
                    if (str2.startsWith(">=")) {
                        return m41276a(networkSdkVersion, str2);
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m41281vf(String str, String str2) {
        return m41277t(str, str2) <= 0;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m41276a(String str, String str2) {
        return m41277t(str, str2) >= 0;
    }

    /* JADX INFO: renamed from: t */
    private static int m41277t(String str, String str2) {
        String strSubstring = str2.substring(2);
        if (str.startsWith("v") || str.startsWith("V")) {
            str = str.substring(1);
        }
        return str.compareTo(strSubstring);
    }

    /* JADX INFO: renamed from: vf */
    public static void m41279vf(String str) {
        ArrayList<String> arrayList;
        List listAsList;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                f39287t.clear();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("act_str");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString)) {
                            f39287t.add(strOptString);
                        }
                    }
                }
                f39286dt.clear();
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("not_act_str");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                        if (!TextUtils.isEmpty(strOptString2)) {
                            f39286dt.add(strOptString2);
                        }
                    }
                }
                f39288vf.clear();
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("not_support");
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray3.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            f39288vf.add(new vf(jSONObjectOptJSONObject.optString(SplashAd.KEY_BIDFAIL_ADN), jSONObjectOptJSONObject.optInt("subtype"), jSONObjectOptJSONObject.optString("versions")));
                        }
                    }
                }
                arrayList = f39287t;
                listAsList = Arrays.asList(f39285a);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
                arrayList = f39287t;
                listAsList = Arrays.asList(f39285a);
            }
            arrayList.addAll(listAsList);
        } catch (Throwable th) {
            f39287t.addAll(Arrays.asList(f39285a));
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m41275a(String str) {
        C8651a.m40000a(MediationConstant.TAG, "--==--- activityStr: ".concat(String.valueOf(str)));
        Iterator<String> it = f39287t.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return m41278t(str);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m41278t(String str) {
        ArrayList<String> arrayList = f39286dt;
        if (arrayList.size() == 0) {
            return true;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return false;
            }
        }
        return true;
    }
}
