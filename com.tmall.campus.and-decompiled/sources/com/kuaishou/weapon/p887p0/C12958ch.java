package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import androidx.room.RoomMasterTable;
import com.kuaishou.weapon.p887p0.jni.Engine;
import com.kwad.sdk.p1147e.C15333b;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ch */
/* JADX INFO: loaded from: classes5.dex */
public class C12958ch {

    /* JADX INFO: renamed from: a */
    private Context f54361a;

    public C12958ch(Context context) {
        this.f54361a = context;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58395a() {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            C12996h c12996hM58591a = C12996h.m58591a(this.f54361a, "re_po_rt");
            boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
            boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            if (c12996hM58591a.m58601b(C12981dd.f54492G, 1) != 1) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c12996hM58591a.m58601b(C12981dd.f54496K, 0) == 1 && Engine.loadSuccess) {
                C12912ap c12912ap = new C12912ap(this.f54361a);
                jSONObject.put("0", c12912ap.m58144b("0"));
                jSONObject.put("1", c12912ap.m58144b("1"));
                jSONObject.put("2", c12912ap.m58144b("2"));
                jSONObject.put("4", c12912ap.m58144b("4"));
                jSONObject.put("5", c12912ap.m58144b("5"));
                jSONObject.put("6", c12912ap.m58144b("6"));
                jSONObject.put("7", c12912ap.m58144b("7"));
                jSONObject.put("8", c12912ap.m58144b("8"));
                jSONObject.put("9", c12912ap.m58144b("9"));
                jSONObject.put("10", c12912ap.m58144b("10"));
                jSONObject.put(AgooConstants.ACK_BODY_NULL, c12912ap.m58144b(AgooConstants.ACK_BODY_NULL));
                jSONObject.put(AgooConstants.ACK_PACK_NULL, c12912ap.m58144b(AgooConstants.ACK_PACK_NULL));
                jSONObject.put(AgooConstants.ACK_FLAG_NULL, c12912ap.m58144b(AgooConstants.ACK_FLAG_NULL));
                jSONObject.put(AgooConstants.ACK_PACK_NOBIND, c12912ap.m58144b(AgooConstants.ACK_PACK_NOBIND));
                jSONObject.put(AgooConstants.ACK_PACK_ERROR, c12912ap.m58144b(AgooConstants.ACK_PACK_ERROR));
                jSONObject.put("16", c12912ap.m58144b("16"));
                jSONObject.put("17", c12912ap.m58144b("17"));
                jSONObject.put("18", c12912ap.m58144b("18"));
                jSONObject.put("19", c12912ap.m58144b("19"));
                jSONObject.put("20", c12912ap.m58144b("20"));
                jSONObject.put(AgooConstants.REPORT_MESSAGE_NULL, c12912ap.m58144b(AgooConstants.REPORT_MESSAGE_NULL));
                jSONObject.put(AgooConstants.REPORT_ENCRYPT_FAIL, c12912ap.m58144b(AgooConstants.REPORT_ENCRYPT_FAIL));
                jSONObject.put(AgooConstants.REPORT_DUPLICATE_FAIL, c12912ap.m58144b(AgooConstants.REPORT_DUPLICATE_FAIL));
                jSONObject.put(AgooConstants.REPORT_NOT_ENCRYPT, c12912ap.m58144b(AgooConstants.REPORT_NOT_ENCRYPT));
                jSONObject.put("25", c12912ap.m58144b("25"));
                jSONObject.put("26", c12912ap.m58144b("26"));
                jSONObject.put("27", c12912ap.m58144b("27"));
                jSONObject.put("28", c12912ap.m58144b("28"));
                jSONObject.put("29", c12912ap.m58144b("29"));
                jSONObject.put("30", c12912ap.m58144b("30"));
                jSONObject.put("31", c12912ap.m58144b("31"));
                jSONObject.put("32", c12912ap.m58144b("32"));
                jSONObject.put("33", c12912ap.m58144b("33"));
                jSONObject.put("34", c12912ap.m58144b("34"));
                jSONObject.put("35", c12912ap.m58144b("35"));
                jSONObject.put("36", c12912ap.m58144b("36"));
                jSONObject.put("37", c12912ap.m58144b("37"));
                jSONObject.put("38", c12912ap.m58144b("38"));
                jSONObject.put("39", c12912ap.m58144b("39"));
                jSONObject.put("40", c12912ap.m58144b("40"));
                jSONObject.put("41", c12912ap.m58144b("41"));
                jSONObject.put(RoomMasterTable.DEFAULT_ID, c12912ap.m58144b(RoomMasterTable.DEFAULT_ID));
                jSONObject.put("43", c12912ap.m58143a("43"));
                jSONObject.put("44", c12912ap.m58143a("44"));
                jSONObject.put("101", c12912ap.m58144b("101"));
                jSONObject.put("102", c12912ap.m58144b("102"));
                jSONObject.put("105", c12912ap.m58144b("105"));
                jSONObject.put("106", c12912ap.m58144b("106"));
            }
            if (c12996hM58591a.m58601b(C12981dd.f54495J, 1) == 1 && Engine.loadSuccess) {
                C12916at c12916at = new C12916at(this.f54361a);
                jSONObject.put("45", c12916at.m58162d("45"));
                if (c12916at.m58158a()) {
                    i = 1;
                    jSONObject.put("93", 1);
                } else {
                    i = 1;
                }
                if (c12916at.m58160b()) {
                    jSONObject.put("94", i);
                }
                jSONObject.put("46", c12916at.m58162d("46"));
                jSONObject.put("48", c12916at.m58155a("48"));
                jSONObject.put("51", c12916at.m58159b("51"));
                jSONObject.put("52", c12916at.m58157a(this.f54361a, "52", 0));
                jSONObject.put("55", c12916at.m58161c("55"));
                jSONObject.put("66", c12916at.m58155a("66"));
                jSONObject.put("67", C12984dg.m58520d());
                jSONObject.put("78", c12916at.m58155a("78"));
                jSONObject.put("79", c12916at.m58155a("79"));
                C12921ay c12921ay = new C12921ay(this.f54361a, 200);
                jSONObject.put("70", c12921ay.m58174a("70"));
                jSONObject.put("71", c12921ay.m58174a("71"));
                jSONObject.put("72", c12921ay.m58174a("72"));
                jSONObject.put("73", c12921ay.m58174a("73"));
                jSONObject.put("74", c12921ay.m58174a("74"));
            }
            if (c12996hM58591a.m58601b(C12981dd.f54498M, 1) == 1) {
                C12919aw c12919aw = new C12919aw(this.f54361a);
                jSONObject.put("53", c12919aw.m58169a(this.f54361a, "53", 1));
                jSONObject.put("56", c12919aw.m58167a("56"));
                jSONObject.put("57", c12919aw.m58167a("57"));
                jSONObject.put("64", C12984dg.m58515a());
            }
            if (c12996hM58591a.m58601b(C12981dd.f54499N, 1) == 1) {
                C12967cq c12967cq = new C12967cq();
                jSONObject.put("98", c12967cq.m58440a());
                jSONObject.put(BiddingConst.ADN_ID.VIVO, c12967cq.m58441b());
                String strM58120d = C12909am.m58120d();
                if (!TextUtils.isEmpty(strM58120d)) {
                    jSONObject.put("77", strM58120d);
                }
                jSONObject.put("104", C12909am.m58119c());
                jSONObject.put(BiddingConst.ADN_ID.MINTEGRAL, C12987dj.m58537e(this.f54361a));
                C12906aj c12906aj = new C12906aj(this.f54361a);
                jSONObject.put("82", c12906aj.m58085h());
                String strM58086i = c12906aj.m58086i();
                if (!TextUtils.isEmpty(strM58086i)) {
                    jSONObject.put("83", strM58086i);
                }
                String strM58087j = c12906aj.m58087j();
                if (!TextUtils.isEmpty(strM58087j)) {
                    jSONObject.put("84", strM58087j);
                }
                String strM58088k = c12906aj.m58088k();
                if (!TextUtils.isEmpty(strM58088k)) {
                    jSONObject.put("86", strM58088k);
                }
            }
            if (c12996hM58591a.m58601b(C12981dd.f54497L, 1) == 1) {
                C12917au c12917au = new C12917au(this.f54361a);
                jSONObject.put("95", c12917au.m58165b("95"));
                jSONObject.put("96", c12917au.m58164a() ? 1 : 0);
                jSONObject.put("97", C12984dg.m58521e());
                try {
                    jSONObject.put("11301", C12929bf.m58223c(C15333b.m69903QY().mo69902QX()));
                    jSONObject.put("11302", C12929bf.m58223c(C15333b.m69903QY().getSdkVersion()));
                    jSONObject.put("11303", C12929bf.m58223c(C15333b.m69903QY().getAppId()));
                } catch (Throwable unused) {
                }
            }
            jSONObject.put("11006", zM58613e ? 1 : 0);
            jSONObject.put("11029", zM58613e2 ? 1 : 0);
            jSONObject.put("11002", Engine.soVersion);
            jSONObject.put("11007", System.currentTimeMillis() - jCurrentTimeMillis);
            jSONObject.put("11017", jSONObject.toString().length());
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58394a(String str) {
        JSONObject jSONObjectM58395a;
        try {
            JSONObject jSONObjectM58402a = new C12961ck(str, C12959ci.f54372j).m58402a(this.f54361a);
            if (jSONObjectM58402a == null || (jSONObjectM58395a = m58395a()) == null) {
                return null;
            }
            jSONObjectM58402a.put("module_section", jSONObjectM58395a);
            return jSONObjectM58402a.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
