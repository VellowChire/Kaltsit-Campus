package com.smartdigimkt.p1361l3;

import android.text.TextUtils;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.l3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18190a extends AbstractC18074c {

    /* JADX INFO: renamed from: e0 */
    public String f67589e0;

    /* JADX INFO: renamed from: f0 */
    public String f67590f0;

    /* JADX INFO: renamed from: g0 */
    public String f67591g0;

    /* JADX INFO: renamed from: h0 */
    public String f67592h0;

    /* JADX INFO: renamed from: i0 */
    public String f67593i0;

    /* JADX INFO: renamed from: j0 */
    public String f67594j0;

    /* JADX INFO: renamed from: k0 */
    public String f67595k0;

    /* JADX INFO: renamed from: l0 */
    public String f67596l0;

    /* JADX INFO: renamed from: m0 */
    public String f67597m0;

    /* JADX INFO: renamed from: n0 */
    public String f67598n0;

    /* JADX INFO: renamed from: o0 */
    public int f67599o0;

    /* JADX INFO: renamed from: p0 */
    public long f67600p0;

    /* JADX INFO: renamed from: q0 */
    public long f67601q0;

    /* JADX INFO: renamed from: r0 */
    public int f67602r0;

    /* JADX INFO: renamed from: s0 */
    public String f67603s0;

    /* JADX INFO: renamed from: t0 */
    public String f67604t0;

    /* JADX INFO: renamed from: u0 */
    public String f67605u0;

    /* JADX INFO: renamed from: v0 */
    public String f67606v0;

    /* JADX INFO: renamed from: w0 */
    public String f67607w0;

    /* JADX INFO: renamed from: x0 */
    public String f67608x0 = "";

    @Override // com.smartdigimkt.p1343i3.AbstractC18074c
    /* JADX INFO: renamed from: b */
    public final ArrayList mo77077b(AbstractC18075d abstractC18075d) {
        C18191b c18191b = (C18191b) abstractC18075d;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(String.valueOf(c18191b.f66871a), "2")) {
            String strMo77072a = mo77072a(c18191b);
            if (!TextUtils.isEmpty(strMo77072a) && TextUtils.equals(strMo77072a, this.f66774f) && !TextUtils.isEmpty(this.f66773e)) {
                arrayList.add(this.f66773e);
            }
        }
        return arrayList;
    }

    @Override // com.smartdigimkt.p1343i3.AbstractC18074c
    /* JADX INFO: renamed from: e */
    public final int mo76847e() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // com.smartdigimkt.p1343i3.AbstractC18074c
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList mo77073a(AbstractC18075d abstractC18075d, boolean z) {
        boolean z2;
        C18191b c18191b = (C18191b) abstractC18075d;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(c18191b.f66871a), "0") && !TextUtils.isEmpty(this.f66777i)) {
            arrayList.add(this.f66777i);
        }
        if (TextUtils.equals(String.valueOf(c18191b.f66871a), "2")) {
            String str = c18191b.f66910n;
            if (!TextUtils.isEmpty(this.f66777i)) {
                arrayList.add(this.f66777i);
            }
            String strMo77072a = mo77072a(c18191b);
            if (!TextUtils.isEmpty(strMo77072a)) {
                arrayList.add(strMo77072a);
            }
            if (arrayList.size() == 0) {
                stringBuffer.append(str);
                stringBuffer.append(" url,");
            }
        }
        if (TextUtils.equals(String.valueOf(c18191b.f66871a), "1")) {
            if (TextUtils.isEmpty(this.f66773e)) {
                stringBuffer.append("icon_u,");
                z2 = false;
            } else {
                arrayList.add(this.f66773e);
                z2 = true;
            }
            if (TextUtils.isEmpty(this.f66774f)) {
                stringBuffer.append("full_u,");
                z2 = false;
            } else {
                arrayList.add(this.f66774f);
            }
            if (TextUtils.isEmpty(this.f66777i)) {
                stringBuffer.append("video_u,");
                z2 = false;
            } else {
                arrayList.add(this.f66777i);
            }
        } else {
            z2 = true;
        }
        if (TextUtils.equals(c18191b.f66871a + "", "3")) {
            if (TextUtils.isEmpty(this.f66773e)) {
                stringBuffer.append("icon_u,");
                z2 = false;
            } else {
                arrayList.add(this.f66773e);
            }
            if (TextUtils.isEmpty(this.f66774f)) {
                stringBuffer.append("full_u,");
                z2 = false;
            } else {
                arrayList.add(this.f66774f);
            }
            if (this.f66782n == 1) {
                if (TextUtils.isEmpty(this.f66777i)) {
                    stringBuffer.append("video_u,");
                    z2 = false;
                } else {
                    arrayList.add(this.f66777i);
                }
            }
        }
        if (TextUtils.equals(String.valueOf(c18191b.f66871a), "4")) {
            if (!TextUtils.isEmpty(this.f66777i)) {
                arrayList.add(this.f66777i);
                if (!TextUtils.isEmpty(this.f66774f)) {
                    arrayList.add(this.f66774f);
                }
            } else if (TextUtils.isEmpty(this.f66774f)) {
                stringBuffer.append("full_u,");
            } else {
                arrayList.add(this.f66774f);
            }
            if (z2) {
            }
        } else if (z2) {
            return arrayList;
        }
        this.f67608x0 = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m77264b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(this.f67607w0);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                str = str.replaceAll("\\{" + next + "\\}", jSONObject.optString(next));
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    @Override // com.smartdigimkt.p1343i3.AbstractC18074c
    /* JADX INFO: renamed from: a */
    public final String mo76846a() {
        return this.f67608x0;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m77262a(String str, String str2, long j, C18191b c18191b) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                C18190a c18190a = new C18190a();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                c18190a.f66765a = jSONObjectOptJSONObject.optString("o_id");
                c18190a.f66767b = jSONObjectOptJSONObject.optString("c_id");
                c18190a.f66769c = jSONObjectOptJSONObject.optString("t");
                c18190a.f66781m = jSONObjectOptJSONObject.optString("p_g");
                c18190a.f66771d = jSONObjectOptJSONObject.optString("d");
                c18190a.f66773e = jSONObjectOptJSONObject.optString("ic_u");
                jSONObjectOptJSONObject.optString("im_u");
                c18190a.f66774f = jSONObjectOptJSONObject.optString("f_i_u");
                c18190a.f66775g = jSONObjectOptJSONObject.optString("a_c_u");
                c18190a.f66776h = jSONObjectOptJSONObject.optString("c_t");
                c18190a.f66777i = jSONObjectOptJSONObject.optString("v_u");
                c18190a.f66783o = jSONObjectOptJSONObject.optInt("l_t");
                c18190a.f66778j = jSONObjectOptJSONObject.optString("p_u");
                c18190a.f66779k = jSONObjectOptJSONObject.optString("dl");
                c18190a.f66780l = jSONObjectOptJSONObject.optString("c_u");
                c18190a.f67589e0 = jSONObjectOptJSONObject.optString("ip_u");
                c18190a.f67590f0 = jSONObjectOptJSONObject.optString("t_u");
                c18190a.f67591g0 = jSONObjectOptJSONObject.optString("t_u_25");
                c18190a.f67592h0 = jSONObjectOptJSONObject.optString("t_u_50");
                c18190a.f67593i0 = jSONObjectOptJSONObject.optString("t_u_75");
                c18190a.f67594j0 = jSONObjectOptJSONObject.optString("t_u_100");
                c18190a.f67595k0 = jSONObjectOptJSONObject.optString("s_e_c_t_u");
                c18190a.f67596l0 = jSONObjectOptJSONObject.optString("c_t_u");
                c18190a.f67597m0 = jSONObjectOptJSONObject.optString("ip_n_u");
                c18190a.f67598n0 = jSONObjectOptJSONObject.optString("c_n_u");
                c18190a.f67599o0 = jSONObjectOptJSONObject.optInt("o_a_d_c");
                c18190a.f67600p0 = jSONObjectOptJSONObject.optLong("o_a_p");
                c18190a.f67601q0 = j;
                c18190a.f66782n = jSONObjectOptJSONObject.optInt("unit_type");
                c18190a.f67602r0 = jSONObjectOptJSONObject.optInt("c_m");
                c18190a.f67603s0 = jSONObjectOptJSONObject.optString("ext_h_pic");
                c18190a.f67604t0 = jSONObjectOptJSONObject.optString("ext_big_h_pic");
                c18190a.f67605u0 = jSONObjectOptJSONObject.optString("ext_rect_h_pic");
                c18190a.f67606v0 = jSONObjectOptJSONObject.optString("ext_home_h_pic");
                c18190a.f67607w0 = str2;
                c18190a.f66786r = jSONObjectOptJSONObject.optString("pub");
                c18190a.f66787s = jSONObjectOptJSONObject.optString("app_vc");
                c18190a.f66788t = jSONObjectOptJSONObject.optString("pvc");
                c18190a.f66789u = jSONObjectOptJSONObject.optString("pms");
                c18190a.f66791w = c18191b;
                arrayList.add(c18190a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    @Override // com.smartdigimkt.p1343i3.AbstractC18074c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String mo77072a(C18191b c18191b) {
        byte b;
        if (TextUtils.equals(String.valueOf(c18191b.f66871a), "2")) {
            String str = c18191b.f66910n;
            int iHashCode = str.hashCode();
            if (iHashCode != -559799608) {
                if (iHashCode != 1507809730) {
                    if (iHashCode != 1507809854) {
                        b = (iHashCode == 1622564786 && str.equals(AbstractC4683y.f13665d)) ? (byte) 2 : (byte) -1;
                    } else if (str.equals(AbstractC4683y.f13663b)) {
                        b = 0;
                    }
                } else if (str.equals(AbstractC4683y.f13662a)) {
                    b = 3;
                }
            } else if (str.equals(AbstractC4683y.f13664c)) {
                b = 1;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (!TextUtils.isEmpty(this.f67603s0)) {
                            return this.f67603s0;
                        }
                    } else if (!TextUtils.isEmpty(this.f67606v0)) {
                        return this.f67606v0;
                    }
                } else if (!TextUtils.isEmpty(this.f67605u0)) {
                    return this.f67605u0;
                }
            } else if (!TextUtils.isEmpty(this.f67604t0)) {
                return this.f67604t0;
            }
            return this.f66774f;
        }
        return "";
    }
}
