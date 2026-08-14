package com.byazt.p271az;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.InterfaceC10749i;
import com.p1574uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.s */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, LogType.UNEXP_OTHER})
public class C7110s {

    /* JADX INFO: renamed from: a */
    public static int f29509a;

    /* JADX INFO: renamed from: cz */
    public static int f29510cz;

    /* JADX INFO: renamed from: dt */
    public static int f29511dt;

    /* JADX INFO: renamed from: fo */
    public static int f29512fo;

    /* JADX INFO: renamed from: g */
    public static int f29513g;

    /* JADX INFO: renamed from: h */
    public static int f29514h;

    /* JADX INFO: renamed from: jq */
    public static int f29516jq;

    /* JADX INFO: renamed from: ju */
    public static int f29517ju;

    /* JADX INFO: renamed from: l */
    public static int f29518l;

    /* JADX INFO: renamed from: lg */
    public static int f29519lg;

    /* JADX INFO: renamed from: qa */
    public static int f29522qa;

    /* JADX INFO: renamed from: t */
    public static int f29523t;

    /* JADX INFO: renamed from: vf */
    public static int f29525vf;

    /* JADX INFO: renamed from: z */
    public static int f29530z;

    /* JADX INFO: renamed from: c */
    public final int f29531c;

    /* JADX INFO: renamed from: cp */
    public final int f29532cp;

    /* JADX INFO: renamed from: e */
    public final int f29533e;

    /* JADX INFO: renamed from: ot */
    public final int f29534ot;

    /* JADX INFO: renamed from: p */
    public final int f29535p;

    /* JADX INFO: renamed from: pw */
    public final String f29536pw;

    /* JADX INFO: renamed from: tn */
    public final int f29537tn;

    /* JADX INFO: renamed from: i */
    public static final ArrayList<int[]> f29515i = new ArrayList<>();

    /* JADX INFO: renamed from: w */
    public static final ArrayList<int[]> f29526w = new ArrayList<>();

    /* JADX INFO: renamed from: mj */
    public static final ArrayList<int[]> f29521mj = new ArrayList<>();

    /* JADX INFO: renamed from: y */
    public static final ArrayList<int[]> f29528y = new ArrayList<>();

    /* JADX INFO: renamed from: ww */
    public static String f29527ww = "已为您延迟到奖励下发后再播放下一个";

    /* JADX INFO: renamed from: td */
    public static int f29524td = 3;

    /* JADX INFO: renamed from: yz */
    public static int f29529yz = 0;

    /* JADX INFO: renamed from: mg */
    public static int f29520mg = 0;

    /* JADX INFO: renamed from: vf */
    public static void m28790vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject != null) {
            try {
                int iOptInt = jSONObjectOptJSONObject.optInt("insert_ad_control", 1);
                f29525vf = iOptInt;
                if (iOptInt < 0 || iOptInt > 1) {
                    f29525vf = 1;
                }
                int iOptInt2 = jSONObjectOptJSONObject.optInt("insert_ad_control_fs", 1);
                f29509a = iOptInt2;
                if (iOptInt2 < 0 || iOptInt2 > 1) {
                    f29509a = 1;
                }
                f29523t = jSONObjectOptJSONObject.optInt("insert_ad_req_num", 3);
                f29511dt = jSONObjectOptJSONObject.optInt("insert_ad_req_num_fs", 2);
                f29513g = jSONObjectOptJSONObject.optInt("insert_ad_toast_max_time", 5);
                f29512fo = jSONObjectOptJSONObject.optInt("insert_ad_tip_max_time", 0);
                f29530z = jSONObjectOptJSONObject.optInt("insert_ad_tip_max_time_fs", 3);
                f29518l = jSONObjectOptJSONObject.optInt("refresh_ad_tip_max_time", 3);
                f29517ju = jSONObjectOptJSONObject.optInt("refresh_ad_tip_max_time_fs", 3);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("refresh_ad_control", 1);
                f29514h = iOptInt3;
                if (iOptInt3 < 0 || iOptInt3 > 1) {
                    f29514h = 1;
                }
                f29519lg = jSONObjectOptJSONObject.optInt("refresh_ad_req_num", 3);
                int iOptInt4 = jSONObjectOptJSONObject.optInt("force_refresh_ad_control", 1);
                f29522qa = iOptInt4;
                if (iOptInt4 < 0 || iOptInt4 > 1) {
                    f29522qa = 1;
                }
                f29510cz = jSONObjectOptJSONObject.optInt("force_refresh_ad_pause_over_time", 5000);
                f29516jq = jSONObjectOptJSONObject.optInt("refresh_ad_reduce_time", 0);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("insert_ad_pt_show_time");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    f29515i.clear();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 2) {
                            f29515i.add(new int[]{jSONArrayOptJSONArray2.optInt(0), jSONArrayOptJSONArray2.optInt(1)});
                        }
                    }
                } else {
                    f29515i.add(new int[]{0, 500});
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("insert_ad_vd_show_time");
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    f29526w.clear();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray3.length(); i2++) {
                        JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray3.optJSONArray(i2);
                        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() == 2) {
                            f29526w.add(new int[]{jSONArrayOptJSONArray4.optInt(0), jSONArrayOptJSONArray4.optInt(1)});
                        }
                    }
                } else {
                    f29526w.add(new int[]{0, 500});
                }
                JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("insert_ad_pt_show_time_fs");
                if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 0) {
                    f29521mj.clear();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray5.length(); i3++) {
                        JSONArray jSONArrayOptJSONArray6 = jSONArrayOptJSONArray5.optJSONArray(i3);
                        if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() == 2) {
                            f29521mj.add(new int[]{jSONArrayOptJSONArray6.optInt(0), jSONArrayOptJSONArray6.optInt(1)});
                        }
                    }
                } else {
                    f29521mj.add(new int[]{0, 500});
                }
                JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject.optJSONArray("insert_ad_vd_show_time_fs");
                if (jSONArrayOptJSONArray7 != null && jSONArrayOptJSONArray7.length() > 0) {
                    f29528y.clear();
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray7.length(); i4++) {
                        JSONArray jSONArrayOptJSONArray8 = jSONArrayOptJSONArray7.optJSONArray(i4);
                        if (jSONArrayOptJSONArray8 != null && jSONArrayOptJSONArray8.length() == 2) {
                            f29528y.add(new int[]{jSONArrayOptJSONArray8.optInt(0), jSONArrayOptJSONArray8.optInt(1)});
                        }
                    }
                } else {
                    f29528y.add(new int[]{0, 500});
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("reward_aggregation_config");
                if (jSONObjectOptJSONObject2 != null) {
                    f29527ww = jSONObjectOptJSONObject2.optString("refresh_ad_clickafter_tip_content", "已为您延迟到奖励下发后再播放下一个");
                    f29524td = jSONObjectOptJSONObject2.optInt("refresh_ad_clickafter_tip_content_max_time", 3);
                    f29529yz = jSONObjectOptJSONObject2.optInt("refresh_ad_ifclick_swtich");
                    f29520mg = jSONObjectOptJSONObject2.optInt("refresh_ad_ifclick_swtich_fs");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28791vf() {
        return f29525vf == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28768a() {
        return f29509a == 1;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m28785t() {
        return f29514h == 1;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m28773dt() {
        return f29522qa == 1;
    }

    /* JADX INFO: renamed from: i */
    public static int m28778i() {
        return f29523t;
    }

    /* JADX INFO: renamed from: w */
    public static int m28798w() {
        return f29511dt;
    }

    /* JADX INFO: renamed from: mj */
    public static int m28782mj() {
        return f29519lg;
    }

    /* JADX INFO: renamed from: y */
    public static int m28800y() {
        return f29513g;
    }

    /* JADX INFO: renamed from: vf */
    public static int m28788vf(boolean z) {
        if (z) {
            return f29512fo;
        }
        return f29530z;
    }

    /* JADX INFO: renamed from: a */
    public static int m28766a(boolean z) {
        if (z) {
            return f29518l;
        }
        return f29517ju;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28797vf(boolean z, boolean z2, int i) {
        return z ? m28795vf(z2, i) : m28770a(z2, i);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m28795vf(boolean z, int i) {
        if (z) {
            for (int[] iArr : f29526w) {
                if (i >= iArr[0] && i <= iArr[1]) {
                    return true;
                }
            }
        } else {
            for (int[] iArr2 : f29515i) {
                if (i >= iArr2[0] && i <= iArr2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m28770a(boolean z, int i) {
        if (z) {
            for (int[] iArr : f29528y) {
                if (i >= iArr[0] && i <= iArr[1]) {
                    return true;
                }
            }
        } else {
            for (int[] iArr2 : f29521mj) {
                if (i >= iArr2[0] && i <= iArr2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28793vf(int i, C7088k c7088k, boolean z) {
        return m28779i(c7088k) > 0 && i * 1000 >= m28779i(c7088k) - (m28766a(z) * 1000);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28792vf(int i, C7088k c7088k) {
        return m28779i(c7088k) > 0 && i * 1000 >= m28779i(c7088k);
    }

    /* JADX INFO: renamed from: g */
    public static int m28776g() {
        return f29510cz;
    }

    /* JADX INFO: renamed from: fo */
    public static int m28775fo() {
        return f29516jq / 1000;
    }

    public C7110s(JSONObject jSONObject) {
        this.f29533e = jSONObject.optInt("carousel_pos", -1);
        this.f29537tn = jSONObject.optInt("insert_ad_control", 0);
        this.f29531c = jSONObject.optInt("refresh_ad_control", 0);
        this.f29535p = jSONObject.optInt("refresh_ad_imp_max_time", 0);
        this.f29534ot = jSONObject.optInt("force_refresh_ad_control", 0);
        this.f29532cp = jSONObject.optInt("web_refresh_control", 0);
        this.f29536pw = jSONObject.optString("carousel_tip_content", "秒后将继续播放下一个");
    }

    /* JADX INFO: renamed from: vf */
    public static void m28789vf(InterfaceC10749i interfaceC10749i) {
        try {
            f29525vf = interfaceC10749i.getInt("insert_ad_control", 1);
            f29509a = interfaceC10749i.getInt("insert_ad_control_fs", 1);
            f29523t = interfaceC10749i.getInt("insert_ad_req_num", 3);
            f29511dt = interfaceC10749i.getInt("insert_ad_req_num_fs", 2);
            f29513g = interfaceC10749i.getInt("insert_ad_toast_max_time", 5);
            f29512fo = interfaceC10749i.getInt("insert_ad_tip_max_time", 0);
            f29530z = interfaceC10749i.getInt("insert_ad_tip_max_time_fs", 3);
            f29518l = interfaceC10749i.getInt("refresh_ad_tip_max_time", 3);
            f29517ju = interfaceC10749i.getInt("refresh_ad_tip_max_time_fs", 3);
            f29514h = interfaceC10749i.getInt("refresh_ad_control", 1);
            f29519lg = interfaceC10749i.getInt("refresh_ad_req_num", 3);
            f29522qa = interfaceC10749i.getInt("force_refresh_ad_control", 1);
            f29510cz = interfaceC10749i.getInt("force_refresh_ad_pause_over_time", 5000);
            f29516jq = interfaceC10749i.getInt("refresh_ad_reduce_time", 0);
            Set<String> stringSet = interfaceC10749i.getStringSet("insert_ad_pt_show_time", null);
            if (stringSet != null && !stringSet.isEmpty()) {
                f29515i.clear();
                Iterator<String> it = stringSet.iterator();
                while (it.hasNext()) {
                    String[] strArrSplit = it.next().split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit.length == 2) {
                        f29515i.add(new int[]{Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1])});
                    }
                }
            }
            Set<String> stringSet2 = interfaceC10749i.getStringSet("insert_ad_vd_show_time", null);
            if (stringSet2 != null && !stringSet2.isEmpty()) {
                f29526w.clear();
                Iterator<String> it2 = stringSet2.iterator();
                while (it2.hasNext()) {
                    String[] strArrSplit2 = it2.next().split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit2.length == 2) {
                        f29526w.add(new int[]{Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1])});
                    }
                }
            }
            Set<String> stringSet3 = interfaceC10749i.getStringSet("insert_ad_pt_show_time_fs", null);
            if (stringSet3 != null && !stringSet3.isEmpty()) {
                f29521mj.clear();
                Iterator<String> it3 = stringSet3.iterator();
                while (it3.hasNext()) {
                    String[] strArrSplit3 = it3.next().split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit3.length == 2) {
                        f29521mj.add(new int[]{Integer.parseInt(strArrSplit3[0]), Integer.parseInt(strArrSplit3[1])});
                    }
                }
            }
            Set<String> stringSet4 = interfaceC10749i.getStringSet("insert_ad_vd_show_time_fs", null);
            if (stringSet4 != null && !stringSet4.isEmpty()) {
                f29528y.clear();
                Iterator<String> it4 = stringSet4.iterator();
                while (it4.hasNext()) {
                    String[] strArrSplit4 = it4.next().split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit4.length == 2) {
                        f29528y.add(new int[]{Integer.parseInt(strArrSplit4[0]), Integer.parseInt(strArrSplit4[1])});
                    }
                }
            }
            f29527ww = interfaceC10749i.getString("refresh_ad_clickafter_tip_content", "已为您延迟到奖励下发后再播放下一个");
            f29524td = interfaceC10749i.getInt("refresh_ad_clickafter_tip_content_max_time", 3);
            f29529yz = interfaceC10749i.getInt("refresh_ad_ifclick_swtich", 0);
            f29520mg = interfaceC10749i.getInt("refresh_ad_ifclick_swtich_fs", 0);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28767a(InterfaceC10749i interfaceC10749i) {
        try {
            interfaceC10749i.put("insert_ad_control", f29525vf);
            interfaceC10749i.put("insert_ad_control_fs", f29509a);
            interfaceC10749i.put("insert_ad_req_num", f29523t);
            interfaceC10749i.put("insert_ad_req_num_fs", f29511dt);
            interfaceC10749i.put("insert_ad_toast_max_time", f29513g);
            interfaceC10749i.put("insert_ad_tip_max_time", f29512fo);
            interfaceC10749i.put("insert_ad_tip_max_time_fs", f29530z);
            interfaceC10749i.put("refresh_ad_tip_max_time", f29518l);
            interfaceC10749i.put("refresh_ad_tip_max_time_fs", f29517ju);
            interfaceC10749i.put("refresh_ad_control", f29514h);
            interfaceC10749i.put("refresh_ad_req_num", f29519lg);
            interfaceC10749i.put("force_refresh_ad_control", f29522qa);
            interfaceC10749i.put("force_refresh_ad_pause_over_time", f29510cz);
            interfaceC10749i.put("refresh_ad_reduce_time", f29516jq);
            ArrayList<int[]> arrayList = f29515i;
            if (!arrayList.isEmpty()) {
                HashSet hashSet = new HashSet();
                for (int[] iArr : arrayList) {
                    if (iArr != null && iArr.length == 2) {
                        hashSet.add(iArr[0] + SymbolExpUtil.SYMBOL_COMMA + iArr[1]);
                    }
                }
                interfaceC10749i.put("insert_ad_pt_show_time", hashSet);
            }
            ArrayList<int[]> arrayList2 = f29526w;
            if (!arrayList2.isEmpty()) {
                HashSet hashSet2 = new HashSet();
                for (int[] iArr2 : arrayList2) {
                    if (iArr2 != null && iArr2.length == 2) {
                        hashSet2.add(iArr2[0] + SymbolExpUtil.SYMBOL_COMMA + iArr2[1]);
                    }
                }
                interfaceC10749i.put("insert_ad_vd_show_time", hashSet2);
            }
            ArrayList<int[]> arrayList3 = f29521mj;
            if (!arrayList3.isEmpty()) {
                HashSet hashSet3 = new HashSet();
                for (int[] iArr3 : arrayList3) {
                    if (iArr3 != null && iArr3.length == 2) {
                        hashSet3.add(iArr3[0] + SymbolExpUtil.SYMBOL_COMMA + iArr3[1]);
                    }
                }
                interfaceC10749i.put("insert_ad_pt_show_time_fs", hashSet3);
            }
            ArrayList<int[]> arrayList4 = f29528y;
            if (!arrayList4.isEmpty()) {
                HashSet hashSet4 = new HashSet();
                for (int[] iArr4 : arrayList4) {
                    if (iArr4 != null && iArr4.length == 2) {
                        hashSet4.add(iArr4[0] + SymbolExpUtil.SYMBOL_COMMA + iArr4[1]);
                    }
                }
                interfaceC10749i.put("insert_ad_vd_show_time_fs", hashSet4);
            }
            interfaceC10749i.put("refresh_ad_ifclick_swtich_fs", f29520mg);
            interfaceC10749i.put("refresh_ad_ifclick_swtich", f29529yz);
            interfaceC10749i.put("refresh_ad_clickafter_tip_content", f29527ww);
            interfaceC10749i.put("refresh_ad_clickafter_tip_content_max_time", f29524td);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m28802a(JSONObject jSONObject) {
        try {
            jSONObject.put("carousel_pos", this.f29533e);
            jSONObject.put("insert_ad_control", this.f29537tn);
            jSONObject.put("refresh_ad_control", this.f29531c);
            jSONObject.put("refresh_ad_imp_max_time", this.f29535p);
            jSONObject.put("force_refresh_ad_control", this.f29534ot);
            jSONObject.put("web_refresh_control", this.f29532cp);
            jSONObject.put("carousel_tip_content", this.f29536pw);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: mj */
    private static C7110s m28783mj(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28490wh();
    }

    /* JADX INFO: renamed from: vf */
    public static int m28787vf(C7088k c7088k) {
        C7110s c7110sM28783mj = m28783mj(c7088k);
        if (c7110sM28783mj == null) {
            return 0;
        }
        return c7110sM28783mj.f29537tn;
    }

    /* JADX INFO: renamed from: a */
    public static int m28765a(C7088k c7088k) {
        C7110s c7110sM28783mj = m28783mj(c7088k);
        if (c7110sM28783mj == null) {
            return 0;
        }
        return c7110sM28783mj.f29531c;
    }

    /* JADX INFO: renamed from: t */
    public static int m28784t(C7088k c7088k) {
        C7110s c7110sM28783mj = m28783mj(c7088k);
        if (c7110sM28783mj == null) {
            return 0;
        }
        return c7110sM28783mj.f29534ot;
    }

    /* JADX INFO: renamed from: dt */
    public static int m28772dt(C7088k c7088k) {
        C7110s c7110sM28783mj = m28783mj(c7088k);
        if (c7110sM28783mj == null) {
            return -1;
        }
        return c7110sM28783mj.f29533e;
    }

    /* JADX INFO: renamed from: i */
    public static int m28779i(C7088k c7088k) {
        C7110s c7110sM28783mj = m28783mj(c7088k);
        if (c7110sM28783mj == null) {
            return 0;
        }
        return c7110sM28783mj.f29535p;
    }

    /* JADX INFO: renamed from: w */
    public static String m28799w(C7088k c7088k) {
        C7110s c7110sM28783mj = m28783mj(c7088k);
        if (c7110sM28783mj == null) {
            return "秒后将继续播放下一个";
        }
        return c7110sM28783mj.f29536pw;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28796vf(boolean z, C7088k c7088k, boolean z2) {
        return z ? m28786t(c7088k, z2) : m28774dt(c7088k, z2);
    }

    /* JADX INFO: renamed from: t */
    private static boolean m28786t(C7088k c7088k, boolean z) {
        return (!z || f29525vf == 1) && m28787vf(c7088k) == 1 && m28772dt(c7088k) > 0;
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m28774dt(C7088k c7088k, boolean z) {
        return (!z || f29509a == 1) && m28787vf(c7088k) == 1 && m28772dt(c7088k) > 0;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28794vf(C7088k c7088k, boolean z) {
        return (!z || f29514h == 1) && m28765a(c7088k) == 1 && m28772dt(c7088k) > 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28769a(C7088k c7088k, boolean z) {
        return (!z || f29522qa == 1) && m28784t(c7088k) == 1 && m28772dt(c7088k) > 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28771a(boolean z, C7088k c7088k, boolean z2) {
        return m28796vf(z, c7088k, z2) || m28794vf(c7088k, z2) || m28769a(c7088k, z2);
    }

    /* JADX INFO: renamed from: z */
    public static String m28801z() {
        return f29527ww;
    }

    /* JADX INFO: renamed from: l */
    public static int m28781l() {
        return f29524td;
    }

    /* JADX INFO: renamed from: ju */
    public static int m28780ju() {
        return f29529yz;
    }

    /* JADX INFO: renamed from: h */
    public static int m28777h() {
        return f29520mg;
    }
}
