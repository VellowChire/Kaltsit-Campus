package com.anythink.core.common.p157m.p160b;

import android.text.TextUtils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.anythink.core.api.ATSDK;
import com.anythink.core.common.p164n.p165a.C4929g;
import com.anythink.core.common.p164n.p165a.InterfaceC4931i;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.b.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4871c {

    /* JADX INFO: renamed from: a */
    private int f14968a;

    /* JADX INFO: renamed from: b */
    private a f14969b;

    private C4871c() {
    }

    /* JADX INFO: renamed from: a */
    public static C4871c m11670a(JSONObject jSONObject) {
        int[] iArr = null;
        if (jSONObject == null) {
            return null;
        }
        C4871c c4871c = new C4871c();
        c4871c.f14968a = jSONObject.optInt(HiAnalyticsConstant.BI_KEY_NET_TYPE, 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("net_d");
        if (jSONObjectOptJSONObject != null) {
            long jOptLong = jSONObjectOptJSONObject.optLong("s_timeout", 500L);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("s_i");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("srv");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    iArr[i] = jSONArrayOptJSONArray.optInt(i);
                }
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString(TbAuthConstants.f4322IP);
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList.add(new b(strOptString, jSONObjectOptJSONObject2.optInt("port", 57), jSONObjectOptJSONObject2.optLong("timeout", 500L)));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                c4871c.f14969b = new a(iArr, jOptLong, (b[]) arrayList.toArray(new b[0]));
            }
        }
        return c4871c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11673a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        a aVar = this.f14969b;
        boolean z = (aVar == null || aVar.m11678b() == null || this.f14969b.m11678b().length <= 0 || this.f14969b.m11677a() == null || this.f14969b.m11677a().length <= 0 || ATSDK.isCnSDK()) ? false : true;
        if (!z) {
            return z;
        }
        int[] iArrM11677a = this.f14969b.m11677a();
        try {
            int iM11701a = C4875g.m11701a(str);
            for (int i : iArrM11677a) {
                if (iM11701a == i) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4931i[] m11674a() {
        a aVar = this.f14969b;
        InterfaceC4931i[] interfaceC4931iArr = null;
        b[] bVarArrM11678b = aVar != null ? aVar.m11678b() : null;
        if (bVarArrM11678b != null && bVarArrM11678b.length != 0) {
            interfaceC4931iArr = new InterfaceC4931i[bVarArrM11678b.length];
            for (int i = 0; i < bVarArrM11678b.length; i++) {
                b bVar = bVarArrM11678b[i];
                if (bVar != null) {
                    interfaceC4931iArr[i] = new C4929g(bVar.m11679a(), bVar.m11680b(), bVar.m11681c());
                }
            }
        }
        return interfaceC4931iArr;
    }

    /* JADX INFO: renamed from: b */
    public final int m11675b() {
        return this.f14968a;
    }

    /* JADX INFO: renamed from: a */
    private void m11671a(int i) {
        this.f14968a = i;
    }

    /* JADX INFO: renamed from: a */
    private void m11672a(a aVar) {
        this.f14969b = aVar;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.b.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final int[] f14970a;

        /* JADX INFO: renamed from: b */
        private final long f14971b;

        /* JADX INFO: renamed from: c */
        private final b[] f14972c;

        public a(int[] iArr, long j, b[] bVarArr) {
            this.f14970a = iArr;
            this.f14971b = j;
            this.f14972c = bVarArr;
        }

        /* JADX INFO: renamed from: a */
        public final int[] m11677a() {
            return this.f14970a;
        }

        /* JADX INFO: renamed from: b */
        public final b[] m11678b() {
            return this.f14972c;
        }

        /* JADX INFO: renamed from: c */
        private long m11676c() {
            return this.f14971b;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.b.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final String f14973a;

        /* JADX INFO: renamed from: b */
        private final int f14974b;

        /* JADX INFO: renamed from: c */
        private final long f14975c;

        public b(String str, int i, long j) {
            this.f14973a = str;
            this.f14974b = i;
            this.f14975c = j;
        }

        /* JADX INFO: renamed from: a */
        public final String m11679a() {
            return this.f14973a;
        }

        /* JADX INFO: renamed from: b */
        public final int m11680b() {
            return this.f14974b;
        }

        /* JADX INFO: renamed from: c */
        public final long m11681c() {
            return this.f14975c;
        }
    }
}
