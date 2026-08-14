package com.smartdigimkt.p1367m3;

import android.text.TextUtils;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5273l;
import com.smartdigimkt.p1440y2.C19229g;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18239b extends AbstractC18242e {

    /* JADX INFO: renamed from: a */
    public int f67740a;

    /* JADX INFO: renamed from: b */
    public C18238a f67741b;

    /* JADX INFO: renamed from: c */
    public long f67742c;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02b7 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:23:0x00a3, B:25:0x00b0, B:28:0x00c4, B:30:0x00cc, B:31:0x00d4, B:33:0x00d8, B:34:0x00dd, B:36:0x00e6, B:37:0x00ec, B:41:0x0133, B:42:0x017d, B:43:0x01ab, B:47:0x01cb, B:46:0x01c4, B:48:0x01e6, B:49:0x0213, B:50:0x0241, B:51:0x0270, B:53:0x027e, B:54:0x0284, B:56:0x0288, B:57:0x028e, B:59:0x02b7, B:61:0x02c9, B:63:0x02cd, B:64:0x02d5, B:66:0x02d9, B:67:0x02df, B:69:0x02e3, B:70:0x02e8, B:72:0x02f1, B:73:0x02f4, B:75:0x030b, B:76:0x0320, B:78:0x0328, B:79:0x032f, B:81:0x0333, B:82:0x0338, B:84:0x033c, B:85:0x0341, B:86:0x0346), top: B:134:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02d9 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:23:0x00a3, B:25:0x00b0, B:28:0x00c4, B:30:0x00cc, B:31:0x00d4, B:33:0x00d8, B:34:0x00dd, B:36:0x00e6, B:37:0x00ec, B:41:0x0133, B:42:0x017d, B:43:0x01ab, B:47:0x01cb, B:46:0x01c4, B:48:0x01e6, B:49:0x0213, B:50:0x0241, B:51:0x0270, B:53:0x027e, B:54:0x0284, B:56:0x0288, B:57:0x028e, B:59:0x02b7, B:61:0x02c9, B:63:0x02cd, B:64:0x02d5, B:66:0x02d9, B:67:0x02df, B:69:0x02e3, B:70:0x02e8, B:72:0x02f1, B:73:0x02f4, B:75:0x030b, B:76:0x0320, B:78:0x0328, B:79:0x032f, B:81:0x0333, B:82:0x0338, B:84:0x033c, B:85:0x0341, B:86:0x0346), top: B:134:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02e3 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:23:0x00a3, B:25:0x00b0, B:28:0x00c4, B:30:0x00cc, B:31:0x00d4, B:33:0x00d8, B:34:0x00dd, B:36:0x00e6, B:37:0x00ec, B:41:0x0133, B:42:0x017d, B:43:0x01ab, B:47:0x01cb, B:46:0x01c4, B:48:0x01e6, B:49:0x0213, B:50:0x0241, B:51:0x0270, B:53:0x027e, B:54:0x0284, B:56:0x0288, B:57:0x028e, B:59:0x02b7, B:61:0x02c9, B:63:0x02cd, B:64:0x02d5, B:66:0x02d9, B:67:0x02df, B:69:0x02e3, B:70:0x02e8, B:72:0x02f1, B:73:0x02f4, B:75:0x030b, B:76:0x0320, B:78:0x0328, B:79:0x032f, B:81:0x0333, B:82:0x0338, B:84:0x033c, B:85:0x0341, B:86:0x0346), top: B:134:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02f1 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:23:0x00a3, B:25:0x00b0, B:28:0x00c4, B:30:0x00cc, B:31:0x00d4, B:33:0x00d8, B:34:0x00dd, B:36:0x00e6, B:37:0x00ec, B:41:0x0133, B:42:0x017d, B:43:0x01ab, B:47:0x01cb, B:46:0x01c4, B:48:0x01e6, B:49:0x0213, B:50:0x0241, B:51:0x0270, B:53:0x027e, B:54:0x0284, B:56:0x0288, B:57:0x028e, B:59:0x02b7, B:61:0x02c9, B:63:0x02cd, B:64:0x02d5, B:66:0x02d9, B:67:0x02df, B:69:0x02e3, B:70:0x02e8, B:72:0x02f1, B:73:0x02f4, B:75:0x030b, B:76:0x0320, B:78:0x0328, B:79:0x032f, B:81:0x0333, B:82:0x0338, B:84:0x033c, B:85:0x0341, B:86:0x0346), top: B:134:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x030b A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:23:0x00a3, B:25:0x00b0, B:28:0x00c4, B:30:0x00cc, B:31:0x00d4, B:33:0x00d8, B:34:0x00dd, B:36:0x00e6, B:37:0x00ec, B:41:0x0133, B:42:0x017d, B:43:0x01ab, B:47:0x01cb, B:46:0x01c4, B:48:0x01e6, B:49:0x0213, B:50:0x0241, B:51:0x0270, B:53:0x027e, B:54:0x0284, B:56:0x0288, B:57:0x028e, B:59:0x02b7, B:61:0x02c9, B:63:0x02cd, B:64:0x02d5, B:66:0x02d9, B:67:0x02df, B:69:0x02e3, B:70:0x02e8, B:72:0x02f1, B:73:0x02f4, B:75:0x030b, B:76:0x0320, B:78:0x0328, B:79:0x032f, B:81:0x0333, B:82:0x0338, B:84:0x033c, B:85:0x0341, B:86:0x0346), top: B:134:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0328 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:23:0x00a3, B:25:0x00b0, B:28:0x00c4, B:30:0x00cc, B:31:0x00d4, B:33:0x00d8, B:34:0x00dd, B:36:0x00e6, B:37:0x00ec, B:41:0x0133, B:42:0x017d, B:43:0x01ab, B:47:0x01cb, B:46:0x01c4, B:48:0x01e6, B:49:0x0213, B:50:0x0241, B:51:0x0270, B:53:0x027e, B:54:0x0284, B:56:0x0288, B:57:0x028e, B:59:0x02b7, B:61:0x02c9, B:63:0x02cd, B:64:0x02d5, B:66:0x02d9, B:67:0x02df, B:69:0x02e3, B:70:0x02e8, B:72:0x02f1, B:73:0x02f4, B:75:0x030b, B:76:0x0320, B:78:0x0328, B:79:0x032f, B:81:0x0333, B:82:0x0338, B:84:0x033c, B:85:0x0341, B:86:0x0346), top: B:134:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0333 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:23:0x00a3, B:25:0x00b0, B:28:0x00c4, B:30:0x00cc, B:31:0x00d4, B:33:0x00d8, B:34:0x00dd, B:36:0x00e6, B:37:0x00ec, B:41:0x0133, B:42:0x017d, B:43:0x01ab, B:47:0x01cb, B:46:0x01c4, B:48:0x01e6, B:49:0x0213, B:50:0x0241, B:51:0x0270, B:53:0x027e, B:54:0x0284, B:56:0x0288, B:57:0x028e, B:59:0x02b7, B:61:0x02c9, B:63:0x02cd, B:64:0x02d5, B:66:0x02d9, B:67:0x02df, B:69:0x02e3, B:70:0x02e8, B:72:0x02f1, B:73:0x02f4, B:75:0x030b, B:76:0x0320, B:78:0x0328, B:79:0x032f, B:81:0x0333, B:82:0x0338, B:84:0x033c, B:85:0x0341, B:86:0x0346), top: B:134:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x033c A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:23:0x00a3, B:25:0x00b0, B:28:0x00c4, B:30:0x00cc, B:31:0x00d4, B:33:0x00d8, B:34:0x00dd, B:36:0x00e6, B:37:0x00ec, B:41:0x0133, B:42:0x017d, B:43:0x01ab, B:47:0x01cb, B:46:0x01c4, B:48:0x01e6, B:49:0x0213, B:50:0x0241, B:51:0x0270, B:53:0x027e, B:54:0x0284, B:56:0x0288, B:57:0x028e, B:59:0x02b7, B:61:0x02c9, B:63:0x02cd, B:64:0x02d5, B:66:0x02d9, B:67:0x02df, B:69:0x02e3, B:70:0x02e8, B:72:0x02f1, B:73:0x02f4, B:75:0x030b, B:76:0x0320, B:78:0x0328, B:79:0x032f, B:81:0x0333, B:82:0x0338, B:84:0x033c, B:85:0x0341, B:86:0x0346), top: B:134:0x00a3 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject m77295a() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        C18238a c18238a = this.f67741b;
        int i8 = this.f67740a;
        c18238a.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", i8);
            jSONObject.put(C4902f.f15217bn, c18238a.f67705a);
            jSONObject.put("req_id", c18238a.f67707b);
            if (!TextUtils.isEmpty(c18238a.f67709c)) {
                jSONObject.put("format", Integer.parseInt(c18238a.f67709c));
            }
            jSONObject.put("ps_id", C19229g.m78213f().m78227g());
            String strM78223b = C19229g.m78213f().m78223b(c18238a.f67705a);
            if (!TextUtils.isEmpty(strM78223b)) {
                jSONObject.put("sessionid", strM78223b);
            }
            jSONObject.put("asid", c18238a.f67711d);
            JSONObject jSONObject2 = c18238a.f67725l;
            if (jSONObject2 != null) {
                jSONObject.put(C5273l.a.f18685aa, jSONObject2);
            }
            jSONObject.put("wf2_mode", 2);
            if (!TextUtils.isEmpty(c18238a.f67726m)) {
                jSONObject.put("x_c", new JSONArray(c18238a.f67726m));
            }
            jSONObject.put("o_r", TextUtils.isEmpty(c18238a.f67730q) ? c18238a.f67707b : c18238a.f67730q);
            try {
                jSONObject.put("nw_ver", c18238a.f67689K);
                int i9 = c18238a.f67717g;
                if (i9 != -1) {
                    jSONObject.put("refresh", i9);
                    jSONObject.put("refresh_v2", c18238a.f67717g);
                }
                if (!TextUtils.isEmpty(c18238a.f67701W)) {
                    jSONObject.put("tp_bid_id", c18238a.f67701W);
                }
                int i10 = c18238a.f67691M;
                if (i10 > 0) {
                    jSONObject.put("ads_list_type", i10);
                }
                jSONObject.put(C4902f.f15211bh, 1);
                int i11 = c18238a.f67724k;
                if (i11 > 0) {
                    jSONObject.put("s_type", i11);
                }
                jSONObject.put("network_pl_id", c18238a.f67705a);
                C19229g.m78213f().getClass();
                jSONObject.put(C4902f.f15179bB, -1);
            } catch (Exception e) {
                e = e;
                i = i8;
            }
            try {
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
            switch (i8) {
                case 1:
                    i = i8;
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice", String.valueOf(c18238a.f67695Q));
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put("unit_type", c18238a.f67702X);
                    c18238a.m77293b(jSONObject);
                    c18238a.m77291a(jSONObject);
                    i2 = i;
                    break;
                case 2:
                    i = i8;
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("status", c18238a.f67719h);
                    jSONObject.put(AgooConstants.MESSAGE_FLAG, c18238a.f67723j);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice", String.valueOf(c18238a.f67695Q));
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put("ft_t", c18238a.f67714e0);
                    jSONObject.put("filled_t", c18238a.f67716f0);
                    jSONObject.put("filledtime", c18238a.f67712d0);
                    jSONObject.put("data_ft", c18238a.f67710c0);
                    int i12 = c18238a.f67718g0;
                    if (i12 > 0) {
                        jSONObject.put("material_type", i12);
                    }
                    jSONObject.put("unit_type", c18238a.f67702X);
                    if (!TextUtils.isEmpty(c18238a.f67698T)) {
                        jSONObject.put(C4813k.f14665aT, c18238a.f67698T);
                        jSONObject.put("e_c_key_id", c18238a.f67700V);
                        jSONObject.put("unique_id", c18238a.f67704Z);
                    }
                    if (!TextUtils.isEmpty(c18238a.f67699U)) {
                        jSONObject.put(C4813k.f14666aU, c18238a.f67699U);
                    }
                    c18238a.m77291a(jSONObject);
                    c18238a.m77293b(jSONObject);
                    i2 = i;
                    break;
                case 3:
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("status", c18238a.f67719h);
                    jSONObject.put(AgooConstants.MESSAGE_FLAG, c18238a.f67723j);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice", String.valueOf(c18238a.f67695Q));
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put("unit_type", c18238a.f67702X);
                    c18238a.m77291a(jSONObject);
                    i2 = i8;
                    break;
                case 4:
                    jSONObject.put("cl_imp", c18238a.f67713e);
                    if (!TextUtils.isEmpty(null)) {
                        jSONObject.put("render_w_h", (Object) null);
                    }
                    int i13 = c18238a.f67736w;
                    if (i13 > 0) {
                        jSONObject.put("offer_install", i13);
                    }
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put(C4813k.f14687ap, String.valueOf(c18238a.f67697S));
                    if (i8 == 6) {
                        jSONObject.put("cl_s_type", c18238a.f67738y);
                        jSONObject.put("cl_area", c18238a.f67739z);
                        if (c18238a.f67680B && !c18238a.f67679A) {
                            jSONObject.put("tk_x_cl_sent", "1");
                        }
                    }
                    i3 = c18238a.f67685G;
                    if (i3 > 0) {
                        jSONObject.put("render_type_video", i3);
                    }
                    i4 = c18238a.f67686H;
                    if (i4 > 0) {
                        jSONObject.put("close_button_m", i4);
                    }
                    jSONObject.put("unit_type", c18238a.f67702X);
                    i5 = c18238a.f67718g0;
                    if (i5 > 0) {
                        jSONObject.put("material_type", i5);
                    }
                    c18238a.m77293b(jSONObject);
                    jSONObject.put("nv_tmpl_id", String.valueOf(c18238a.f67737x));
                    if (!TextUtils.isEmpty(c18238a.f67698T)) {
                        jSONObject.put(C4813k.f14665aT, c18238a.f67698T);
                        jSONObject.put("e_c_key_id", c18238a.f67700V);
                        jSONObject.put("unique_id", c18238a.f67704Z);
                    }
                    if (!TextUtils.isEmpty(c18238a.f67699U)) {
                        jSONObject.put(C4813k.f14666aU, c18238a.f67699U);
                    }
                    i6 = c18238a.f67684F;
                    if (i6 > 0) {
                        jSONObject.put("cls_style", i6);
                    }
                    i7 = c18238a.f67683E;
                    if (i7 > 0) {
                        jSONObject.put("iv_template_id", i7);
                    }
                    c18238a.m77291a(jSONObject);
                    i2 = i8;
                    break;
                case 5:
                default:
                    i2 = i8;
                    break;
                case 6:
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put(C4813k.f14687ap, String.valueOf(c18238a.f67697S));
                    if (i8 == 6) {
                    }
                    i3 = c18238a.f67685G;
                    if (i3 > 0) {
                    }
                    i4 = c18238a.f67686H;
                    if (i4 > 0) {
                    }
                    jSONObject.put("unit_type", c18238a.f67702X);
                    i5 = c18238a.f67718g0;
                    if (i5 > 0) {
                    }
                    c18238a.m77293b(jSONObject);
                    jSONObject.put("nv_tmpl_id", String.valueOf(c18238a.f67737x));
                    if (!TextUtils.isEmpty(c18238a.f67698T)) {
                    }
                    if (!TextUtils.isEmpty(c18238a.f67699U)) {
                    }
                    i6 = c18238a.f67684F;
                    if (i6 > 0) {
                    }
                    i7 = c18238a.f67683E;
                    if (i7 > 0) {
                    }
                    c18238a.m77291a(jSONObject);
                    i2 = i8;
                    break;
                case 7:
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice", String.valueOf(c18238a.f67695Q));
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put("unit_type", c18238a.f67702X);
                    c18238a.m77293b(jSONObject);
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put("unit_type", c18238a.f67702X);
                    c18238a.m77293b(jSONObject);
                    jSONObject.put("network_pl_id", c18238a.f67705a);
                    c18238a.m77291a(jSONObject);
                    i2 = i8;
                    break;
                case 8:
                case 9:
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put("unit_type", c18238a.f67702X);
                    c18238a.m77293b(jSONObject);
                    jSONObject.put("network_pl_id", c18238a.f67705a);
                    c18238a.m77291a(jSONObject);
                    i2 = i8;
                    break;
                case 10:
                    jSONObject.put("isload", 1);
                    jSONObject.put("req_par", 0);
                    jSONObject.put("req_par_num", 1);
                    jSONObject.put("load_start_t", c18238a.f67731r);
                    jSONObject.put("req_st_t", c18238a.f67732s);
                    jSONObject.put("st_succ_t", c18238a.f67733t);
                    jSONObject.put("cache_st_type", c18238a.f67734u);
                    i2 = i8;
                    break;
                case 11:
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("bidrequesttime", c18238a.f67727n);
                    jSONObject.put("bidresponselist", TextUtils.isEmpty(c18238a.f67729p) ? "[]" : new JSONArray(c18238a.f67729p));
                    jSONObject.put("ft_t", c18238a.f67714e0);
                    jSONObject.put("bidresponsetime", c18238a.f67728o);
                    jSONObject.put("data_bidresponsetime", c18238a.f67728o);
                    c18238a.m77291a(jSONObject);
                    i2 = i8;
                    break;
                case 12:
                    jSONObject.put("loadtime", c18238a.f67712d0);
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("bidprice", String.valueOf(c18238a.f67695Q));
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put("load_t", c18238a.f67716f0);
                    jSONObject.put("req_par", 0);
                    jSONObject.put("req_par_num", 1);
                    i2 = i8;
                    break;
                case 13:
                    jSONObject.put("unit_id", c18238a.f67694P);
                    jSONObject.put("nw_firm_id", c18238a.f67693O);
                    jSONObject.put("bidtype", c18238a.f67703Y);
                    jSONObject.put("bidprice", String.valueOf(c18238a.f67695Q));
                    jSONObject.put("bidprice_cny", String.valueOf(c18238a.f67696R));
                    jSONObject.put(C4813k.f14687ap, String.valueOf(c18238a.f67697S));
                    jSONObject.put("new_req_id", c18238a.f67707b);
                    jSONObject.put("auto_req", c18238a.f67721i);
                    jSONObject.put("req_id_match", 0);
                    jSONObject.put("unit_type", c18238a.f67702X);
                    c18238a.m77293b(jSONObject);
                    c18238a.m77291a(jSONObject);
                    i2 = i8;
                    break;
            }
            c18238a.m77292a(jSONObject, i2);
            try {
                if (TextUtils.equals(c18238a.f67709c, "0") && (i2 == 1 || i2 == 4 || i2 == 6)) {
                    int i14 = c18238a.f67681C;
                    if (i14 > 0) {
                        jSONObject.put("render_type", i14);
                    }
                    int i15 = c18238a.f67682D;
                    if (i15 > 0) {
                        jSONObject.put("template_type", i15);
                    }
                }
            } catch (Exception unused) {
            }
            c18238a.m77294b(jSONObject, i2);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            jSONObject.put(C4902f.f15221br, this.f67742c);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return jSONObject;
    }
}
