package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.network.C15094j;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.jn */
/* JADX INFO: loaded from: classes5.dex */
public final class C14813jn implements InterfaceC14990d<C15094j> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67747a((C15094j) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67748b((C15094j) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67747a(C15094j c15094j, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15094j.aTx = jSONObject.optLong("request_prepare_cost");
        c15094j.aTy = jSONObject.optLong("request_add_params_cost");
        c15094j.aTz = jSONObject.optLong("request_create_cost");
        c15094j.aTA = jSONObject.optInt("keep_alive");
        c15094j.aTB = jSONObject.optLong("dns_start");
        c15094j.aTC = jSONObject.optLong("dns_cost");
        c15094j.aTD = jSONObject.optLong("connect_establish_start");
        c15094j.aTE = jSONObject.optLong("connect_establish_cost");
        c15094j.aTF = jSONObject.optLong("request_start");
        c15094j.aTG = jSONObject.optLong("request_cost");
        c15094j.aTH = jSONObject.optLong("request_size");
        c15094j.aTI = jSONObject.optLong("response_start");
        c15094j.aTJ = jSONObject.optLong("response_cost");
        c15094j.aTK = jSONObject.optLong("response_parse_cost");
        c15094j.aTL = jSONObject.optLong("response_size");
        c15094j.aTM = jSONObject.optLong("waiting_response_cost");
        c15094j.aTN = jSONObject.optLong("total_cost");
        c15094j.aTO = jSONObject.optInt("proxy_used");
        c15094j.aTP = jSONObject.optString("request_id");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15094j.aTP)) {
            c15094j.aTP = "";
        }
        c15094j.aTQ = jSONObject.optInt("has_data_v2");
        c15094j.result = jSONObject.optInt("result");
        c15094j.aTR = jSONObject.optLong("response_done_cost");
        c15094j.aTS = jSONObject.optString("host_ip");
        if (obj.toString().equals(c15094j.aTS)) {
            c15094j.aTS = "";
        }
        c15094j.aTT = jSONObject.optInt("ip_type");
        c15094j.aTU = jSONObject.optInt("recommend_ping_time");
        c15094j.aTV = jSONObject.optInt("backup_ping_time");
        c15094j.aTW = jSONObject.optInt("other_ping_time");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67748b(C15094j c15094j, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = c15094j.aTx;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "request_prepare_cost", j);
        }
        long j2 = c15094j.aTy;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, "request_add_params_cost", j2);
        }
        long j3 = c15094j.aTz;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "request_create_cost", j3);
        }
        int i = c15094j.aTA;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "keep_alive", i);
        }
        long j4 = c15094j.aTB;
        if (j4 != 0) {
            C15548ac.putValue(jSONObject, "dns_start", j4);
        }
        long j5 = c15094j.aTC;
        if (j5 != 0) {
            C15548ac.putValue(jSONObject, "dns_cost", j5);
        }
        long j6 = c15094j.aTD;
        if (j6 != 0) {
            C15548ac.putValue(jSONObject, "connect_establish_start", j6);
        }
        long j7 = c15094j.aTE;
        if (j7 != 0) {
            C15548ac.putValue(jSONObject, "connect_establish_cost", j7);
        }
        long j8 = c15094j.aTF;
        if (j8 != 0) {
            C15548ac.putValue(jSONObject, "request_start", j8);
        }
        long j9 = c15094j.aTG;
        if (j9 != 0) {
            C15548ac.putValue(jSONObject, "request_cost", j9);
        }
        long j10 = c15094j.aTH;
        if (j10 != 0) {
            C15548ac.putValue(jSONObject, "request_size", j10);
        }
        long j11 = c15094j.aTI;
        if (j11 != 0) {
            C15548ac.putValue(jSONObject, "response_start", j11);
        }
        long j12 = c15094j.aTJ;
        if (j12 != 0) {
            C15548ac.putValue(jSONObject, "response_cost", j12);
        }
        long j13 = c15094j.aTK;
        if (j13 != 0) {
            C15548ac.putValue(jSONObject, "response_parse_cost", j13);
        }
        long j14 = c15094j.aTL;
        if (j14 != 0) {
            C15548ac.putValue(jSONObject, "response_size", j14);
        }
        long j15 = c15094j.aTM;
        if (j15 != 0) {
            C15548ac.putValue(jSONObject, "waiting_response_cost", j15);
        }
        long j16 = c15094j.aTN;
        if (j16 != 0) {
            C15548ac.putValue(jSONObject, "total_cost", j16);
        }
        int i2 = c15094j.aTO;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "proxy_used", i2);
        }
        String str = c15094j.aTP;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "request_id", c15094j.aTP);
        }
        int i3 = c15094j.aTQ;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "has_data_v2", i3);
        }
        int i4 = c15094j.result;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "result", i4);
        }
        long j17 = c15094j.aTR;
        if (j17 != 0) {
            C15548ac.putValue(jSONObject, "response_done_cost", j17);
        }
        String str2 = c15094j.aTS;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "host_ip", c15094j.aTS);
        }
        int i5 = c15094j.aTT;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "ip_type", i5);
        }
        int i6 = c15094j.aTU;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "recommend_ping_time", i6);
        }
        int i7 = c15094j.aTV;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "backup_ping_time", i7);
        }
        int i8 = c15094j.aTW;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "other_ping_time", i8);
        }
        return jSONObject;
    }
}
