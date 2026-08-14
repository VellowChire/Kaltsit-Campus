package com.anythink.core.p212d.p214b;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5175af;
import com.anythink.core.p212d.p214b.C5255e;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.d.b.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5256f {

    /* JADX INFO: renamed from: a */
    public static final double f18121a = -1.0d;

    /* JADX INFO: renamed from: b */
    private static final String f18122b = "UserValueCalculator";

    /* JADX INFO: renamed from: c */
    private static final String[] f18123c = {"MAX", "MIN", "AVG", "SUM", "COUNT"};

    /* JADX INFO: renamed from: d */
    private static final String[] f18124d = {"=", ">", "<", "!=", ">=", "<="};

    /* JADX INFO: renamed from: e */
    private static final String[] f18125e = {"OR", "AND"};

    /* JADX INFO: renamed from: f */
    private static final String[] f18126f = {"DESC", "ASC"};

    /* JADX INFO: renamed from: g */
    private final C5255e f18127g;

    public C5256f(C5255e c5255e) {
        this.f18127g = c5255e;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103 A[Catch: Exception -> 0x0130, TRY_LEAVE, TryCatch #0 {Exception -> 0x0130, blocks: (B:49:0x00f7, B:51:0x0103), top: B:101:0x00f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0119 A[Catch: Exception -> 0x0132, TRY_LEAVE, TryCatch #4 {Exception -> 0x0132, blocks: (B:54:0x0110, B:56:0x0119), top: B:109:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156 A[Catch: Exception -> 0x002f, TryCatch #1 {Exception -> 0x002f, blocks: (B:4:0x0020, B:6:0x0026, B:11:0x0038, B:12:0x003c, B:15:0x0046, B:17:0x004b, B:19:0x004f, B:24:0x0077, B:59:0x0132, B:61:0x0138, B:63:0x013e, B:65:0x014b, B:67:0x0156, B:68:0x0176, B:70:0x017c, B:72:0x0182, B:73:0x0185, B:74:0x0188, B:76:0x018e, B:78:0x0194, B:79:0x0197, B:80:0x019a, B:82:0x01b7, B:83:0x01c9), top: B:103:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017c A[Catch: Exception -> 0x002f, TryCatch #1 {Exception -> 0x002f, blocks: (B:4:0x0020, B:6:0x0026, B:11:0x0038, B:12:0x003c, B:15:0x0046, B:17:0x004b, B:19:0x004f, B:24:0x0077, B:59:0x0132, B:61:0x0138, B:63:0x013e, B:65:0x014b, B:67:0x0156, B:68:0x0176, B:70:0x017c, B:72:0x0182, B:73:0x0185, B:74:0x0188, B:76:0x018e, B:78:0x0194, B:79:0x0197, B:80:0x019a, B:82:0x01b7, B:83:0x01c9), top: B:103:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018e A[Catch: Exception -> 0x002f, TryCatch #1 {Exception -> 0x002f, blocks: (B:4:0x0020, B:6:0x0026, B:11:0x0038, B:12:0x003c, B:15:0x0046, B:17:0x004b, B:19:0x004f, B:24:0x0077, B:59:0x0132, B:61:0x0138, B:63:0x013e, B:65:0x014b, B:67:0x0156, B:68:0x0176, B:70:0x017c, B:72:0x0182, B:73:0x0185, B:74:0x0188, B:76:0x018e, B:78:0x0194, B:79:0x0197, B:80:0x019a, B:82:0x01b7, B:83:0x01c9), top: B:103:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b7 A[Catch: Exception -> 0x002f, TryCatch #1 {Exception -> 0x002f, blocks: (B:4:0x0020, B:6:0x0026, B:11:0x0038, B:12:0x003c, B:15:0x0046, B:17:0x004b, B:19:0x004f, B:24:0x0077, B:59:0x0132, B:61:0x0138, B:63:0x013e, B:65:0x014b, B:67:0x0156, B:68:0x0176, B:70:0x017c, B:72:0x0182, B:73:0x0185, B:74:0x0188, B:76:0x018e, B:78:0x0194, B:79:0x0197, B:80:0x019a, B:82:0x01b7, B:83:0x01c9), top: B:103:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final double m15053a(int i, String str) {
        String str2;
        String str3;
        String strConcat;
        String strConcat2;
        String strConcat3;
        String string;
        String str4;
        double d;
        int iOptInt;
        int iOptInt2;
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null) {
            try {
                JSONObject jSONObjectM15189P = c5263bM15374b.m15189P();
                JSONObject jSONObject = jSONObjectM15189P != null ? jSONObjectM15189P.getJSONObject(String.valueOf(i)) : null;
                if (jSONObject == null) {
                    jSONObject = m15052a();
                }
                int i2 = jSONObject.getInt("f");
                String str5 = "";
                if (i2 >= 0) {
                    String[] strArr = f18123c;
                    if (i2 >= strArr.length) {
                        str2 = "";
                    } else {
                        str2 = strArr[i2];
                    }
                    String string2 = jSONObject.getString("q_f");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("w_c_f");
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("w_c_o");
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("w_c_v");
                    JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("w_o");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray.length() > 0) {
                        try {
                            StringBuilder sb = new StringBuilder();
                            int i3 = 0;
                            while (i3 < jSONArrayOptJSONArray.length()) {
                                String string3 = jSONArrayOptJSONArray.getString(i3);
                                int i4 = jSONArrayOptJSONArray2.getInt(i3);
                                str3 = str5;
                                try {
                                    String string4 = jSONArrayOptJSONArray3.getString(i3);
                                    sb.append(string3);
                                    sb.append(f18124d[i4]);
                                    if (C5175af.m14326a((CharSequence) string4) || string4.startsWith("strftime")) {
                                        sb.append(string4);
                                    } else {
                                        sb.append(DXBindingXConstant.SINGLE_QUOTE);
                                        sb.append(string4);
                                        sb.append(DXBindingXConstant.SINGLE_QUOTE);
                                    }
                                    if (i3 != jSONArrayOptJSONArray.length() - 1 && jSONArrayOptJSONArray4 != null && i3 < jSONArrayOptJSONArray4.length()) {
                                        int i5 = jSONArrayOptJSONArray4.getInt(i3);
                                        sb.append(TextNode.PADDING_TEXT);
                                        sb.append(f18125e[i5]);
                                        sb.append(TextNode.PADDING_TEXT);
                                    }
                                    i3++;
                                    str5 = str3;
                                } catch (Exception unused) {
                                }
                            }
                            str3 = str5;
                            strConcat = "WHERE ".concat(String.valueOf(sb));
                        } catch (Exception unused2) {
                            str3 = str5;
                        }
                        String strOptString = jSONObject.optString("o_f");
                        if (TextUtils.isEmpty(strOptString)) {
                        }
                        iOptInt2 = jSONObject.optInt("o", -1);
                        if (iOptInt2 != -1) {
                        }
                        if (jSONObject.isNull("l")) {
                            StringBuilder sb2 = new StringBuilder();
                            if (!TextUtils.isEmpty(strConcat)) {
                            }
                            if (!TextUtils.isEmpty(strConcat2)) {
                            }
                            if (!TextUtils.isEmpty(strConcat3)) {
                            }
                            string = sb2.toString();
                            str4 = "SELECT " + string2 + " FROM user_value_placement";
                            if (!TextUtils.isEmpty(string)) {
                            }
                            double[] dArrM15051a = this.f18127g.m15051a(new String[]{str2 + "(" + string2 + ")", "count(*)"}, "(" + str4 + ")");
                            d = dArrM15051a[1];
                            if (d > 0.0d) {
                            }
                            return -1.0d;
                        }
                    } else {
                        str3 = str5;
                        strConcat = str3;
                        try {
                            String strOptString2 = jSONObject.optString("o_f");
                            strConcat2 = TextUtils.isEmpty(strOptString2) ? "ORDER BY ".concat(String.valueOf(strOptString2)) : str3;
                            try {
                                iOptInt2 = jSONObject.optInt("o", -1);
                                if (iOptInt2 != -1) {
                                    strConcat2 = strConcat2 + TextNode.PADDING_TEXT + f18126f[iOptInt2];
                                }
                            } catch (Exception unused3) {
                            }
                        } catch (Exception unused4) {
                            strConcat2 = str3;
                        }
                        strConcat3 = (!jSONObject.isNull("l") || (iOptInt = jSONObject.optInt("l")) <= 0) ? str3 : "LIMIT ".concat(String.valueOf(iOptInt));
                        StringBuilder sb22 = new StringBuilder();
                        if (!TextUtils.isEmpty(strConcat)) {
                            sb22.append(strConcat);
                            sb22.append(TextNode.PADDING_TEXT);
                            sb22.append("AND ");
                            sb22.append("placement_id");
                            sb22.append("=");
                            sb22.append(DXBindingXConstant.SINGLE_QUOTE);
                            sb22.append(str);
                            sb22.append(DXBindingXConstant.SINGLE_QUOTE);
                        }
                        if (!TextUtils.isEmpty(strConcat2)) {
                            if (sb22.length() > 0) {
                                sb22.append(TextNode.PADDING_TEXT);
                            }
                            sb22.append(strConcat2);
                        }
                        if (!TextUtils.isEmpty(strConcat3)) {
                            if (sb22.length() > 0) {
                                sb22.append(TextNode.PADDING_TEXT);
                            }
                            sb22.append(strConcat3);
                        }
                        string = sb22.toString();
                        str4 = "SELECT " + string2 + " FROM user_value_placement";
                        if (!TextUtils.isEmpty(string)) {
                            str4 = str4 + TextNode.PADDING_TEXT + string;
                        }
                        try {
                            double[] dArrM15051a2 = this.f18127g.m15051a(new String[]{str2 + "(" + string2 + ")", "count(*)"}, "(" + str4 + ")");
                            d = dArrM15051a2[1];
                            if (d > 0.0d || (!jSONObject.isNull("l") && d < jSONObject.optInt("l"))) {
                                return -1.0d;
                            }
                            double d2 = dArrM15051a2[0];
                            return d2;
                        } catch (Exception unused5) {
                        }
                    }
                }
            } catch (Exception unused6) {
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m15052a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("f", 2);
            jSONObject.put("q_f", C5255e.a.f18114h);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("type");
            jSONObject.put("w_c_f", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0);
            jSONObject.put("w_c_o", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put("4");
            jSONObject.put("w_c_v", jSONArray3);
            jSONObject.put("o_f", C5255e.a.f18115i);
            jSONObject.put("o", 0);
            jSONObject.put("l", 3);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
