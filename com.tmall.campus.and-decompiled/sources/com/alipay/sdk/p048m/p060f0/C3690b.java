package com.alipay.sdk.p048m.p060f0;

import com.alipay.sdk.p048m.p092z.C3799a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.alipay.sdk.m.f0.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3690b {
    /* JADX INFO: renamed from: a */
    public static C3691c m2514a(DataReportResult dataReportResult) {
        C3691c c3691c = new C3691c();
        if (dataReportResult == null) {
            return null;
        }
        c3691c.f4974a = dataReportResult.success;
        c3691c.f4975b = dataReportResult.resultCode;
        Map<String, String> map = dataReportResult.resultData;
        if (map != null) {
            c3691c.f4981c = map.get("apdid");
            c3691c.f4982d = map.get("apdidToken");
            c3691c.f4985g = map.get("dynamicKey");
            c3691c.f4986h = map.get("timeInterval");
            c3691c.f4987i = map.get("webrtcUrl");
            c3691c.f4988j = "";
            String str = map.get("drmSwitch");
            if (C3799a.m3149b(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    c3691c.f4983e = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    c3691c.f4984f = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                c3691c.f4989k = map.get("apse_degrade");
            }
        }
        return c3691c;
    }

    /* JADX INFO: renamed from: a */
    public static DataReportRequest m2515a(C3692d c3692d) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (c3692d == null) {
            return null;
        }
        dataReportRequest.f5746os = c3692d.f4990a;
        dataReportRequest.rpcVersion = c3692d.f4999j;
        dataReportRequest.bizType = "1";
        HashMap map = new HashMap();
        dataReportRequest.bizData = map;
        map.put("apdid", c3692d.f4991b);
        dataReportRequest.bizData.put("apdidToken", c3692d.f4992c);
        dataReportRequest.bizData.put("umidToken", c3692d.f4993d);
        dataReportRequest.bizData.put("dynamicKey", c3692d.f4994e);
        dataReportRequest.deviceData = c3692d.f4995f;
        return dataReportRequest;
    }
}
