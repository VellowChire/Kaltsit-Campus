package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.at */
/* JADX INFO: loaded from: classes2.dex */
public class C4621at {

    /* JADX INFO: renamed from: a */
    public static final String f12605a = "at";

    /* JADX INFO: renamed from: b */
    public static final int f12606b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f12607c = 0;

    /* JADX INFO: renamed from: d */
    String f12608d;

    /* JADX INFO: renamed from: e */
    int f12609e;

    /* JADX INFO: renamed from: f */
    List<String> f12610f;

    /* JADX INFO: renamed from: g */
    Set<String> f12611g;

    /* JADX INFO: renamed from: h */
    int f12612h = 0;

    /* JADX INFO: renamed from: com.anythink.core.common.h.at$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final String f12619a = "token";

        /* JADX INFO: renamed from: b */
        public static final String f12620b = "code";

        /* JADX INFO: renamed from: c */
        public static final String f12621c = "pl_ids";

        /* JADX INFO: renamed from: d */
        public static final String f12622d = "status";
    }

    /* JADX INFO: renamed from: com.anythink.core.common.h.at$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final int f12613a = 1;

        /* JADX INFO: renamed from: b */
        public static final int f12614b = 2;

        /* JADX INFO: renamed from: c */
        public static final int f12615c = 3;

        /* JADX INFO: renamed from: d */
        public static final int f12616d = 4;

        /* JADX INFO: renamed from: e */
        public static final int f12617e = 5;

        /* JADX INFO: renamed from: f */
        public static final List<Integer> f12618f = new ArrayList(Arrays.asList(1, 2, 3, 4, 5));

        /* JADX INFO: renamed from: a */
        public static boolean m9100a(int i) {
            return f12618f.contains(Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9090a() {
        return this.f12612h == 1;
    }

    private C4621at() {
    }

    /* JADX INFO: renamed from: a */
    public static C4621at m9085a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = null;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("code", 0);
        String strOptString = jSONObject.optString("token");
        if (!a.m9100a(iOptInt) || TextUtils.isEmpty(strOptString)) {
            return null;
        }
        if ((iOptInt == 1 || iOptInt == 2) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(b.f12621c)) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString2 = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(strOptString2);
                }
            }
        }
        int iOptInt2 = jSONObject.optInt("status", 0);
        C4621at c4621at = new C4621at();
        c4621at.f12608d = strOptString;
        c4621at.f12609e = iOptInt;
        c4621at.f12610f = arrayList;
        c4621at.f12612h = iOptInt2;
        return c4621at;
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m9092b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", this.f12609e);
            jSONObject.put("token", this.f12608d);
            List<String> list = this.f12610f;
            if (list != null) {
                jSONObject.put(b.f12621c, new JSONArray((Collection<?>) list));
            }
            jSONObject.put("status", this.f12612h);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9093b(JSONObject jSONObject) {
        List<String> list;
        try {
            jSONObject.put("code", this.f12609e);
            jSONObject.put("token", this.f12608d);
            int i = this.f12609e;
            if ((i == 1 || i == 2) && (list = this.f12610f) != null) {
                jSONObject.put(b.f12621c, new JSONArray((Collection<?>) list));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m9094c() {
        return this.f12608d;
    }

    /* JADX INFO: renamed from: a */
    private void m9087a(String str) {
        this.f12608d = str;
    }

    /* JADX INFO: renamed from: d */
    public final int m9095d() {
        return this.f12609e;
    }

    /* JADX INFO: renamed from: a */
    private void m9086a(int i) {
        this.f12609e = i;
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m9096e() {
        return this.f12610f;
    }

    /* JADX INFO: renamed from: a */
    private void m9088a(List<String> list) {
        this.f12610f = list;
    }

    /* JADX INFO: renamed from: f */
    public final Set<String> m9097f() {
        return this.f12611g;
    }

    /* JADX INFO: renamed from: a */
    public final void m9089a(Set<String> set) {
        this.f12611g = set;
    }

    /* JADX INFO: renamed from: g */
    public final int m9098g() {
        return this.f12612h;
    }

    /* JADX INFO: renamed from: h */
    public final void m9099h() {
        this.f12612h = 1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9091a(C4621at c4621at) {
        return this.f12609e == c4621at.f12609e && TextUtils.equals(this.f12608d, c4621at.f12608d);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("HeartBeatActionInfo{token='");
        sb.append(this.f12608d);
        sb.append(DinamicTokenizer.TokenSQ);
        sb.append(", actionCode=");
        sb.append(this.f12609e);
        if (this.f12610f != null) {
            str = ", placementIdList=" + this.f12610f;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", status=");
        sb.append(this.f12612h);
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }
}
