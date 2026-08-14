package com.octopus.p1218ad.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.p1232d.p1256b.C17172a;
import com.octopus.p1218ad.p1232d.p1256b.C17175d;
import com.octopus.p1218ad.p1232d.p1256b.C17176e;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.octopus.p1218ad.utils.ThreadUtils;
import com.taobao.android.weex_framework.common.MUSConfig;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.internal.o */
/* JADX INFO: compiled from: LogReportUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17304o {
    /* JADX INFO: renamed from: a */
    public static void m75556a(final C17301l c17301l) {
        ThreadUtils.runOnLogThreadPool(new Runnable() { // from class: com.octopus.ad.internal.o.1
            @Override // java.lang.Runnable
            public void run() {
                byte[] bytes;
                try {
                    Context contextM75598l = C17306q.m75560a().m75598l();
                    if (contextM75598l != null && c17301l != null) {
                        JSONObject jSONObject = new JSONObject();
                        String strM75538a = c17301l.m75538a();
                        if (TextUtils.isEmpty(strM75538a)) {
                            return;
                        }
                        jSONObject.put("type", strM75538a);
                        if (strM75538a.equals("INIT") || strM75538a.equals("CFG")) {
                            jSONObject.put("appId", c17301l.m75539b());
                        } else {
                            jSONObject.put("slotId", c17301l.m75543f());
                            jSONObject.put("reqId", c17301l.m75542e());
                            if (!strM75538a.equals("REQ") && !strM75538a.equals("LOAD") && !strM75538a.equals("DPORULKREPORT")) {
                                jSONObject.put("ptime", c17301l.m75544g());
                            }
                        }
                        if (strM75538a.equals("REQ")) {
                            jSONObject.put("retryReq", c17301l.m75541d());
                        }
                        if (strM75538a.equals("RES")) {
                            jSONObject.put(C4875g.f14994i, c17301l.m75545h());
                        }
                        if (strM75538a.equals("IMP") || strM75538a.equals("CLK")) {
                            jSONObject.put("callback", c17301l.m75546i());
                        }
                        if (strM75538a.equals("INIT") || strM75538a.equals("CFG") || strM75538a.equals("REWARD") || strM75538a.equals("CHANGECONFIG")) {
                            jSONObject.put("result", c17301l.m75540c());
                        }
                        if (!TextUtils.isEmpty(c17301l.m75547j())) {
                            jSONObject.put("extra", c17301l.m75547j());
                        }
                        jSONObject.put("appVersion", C17180i.m74480e(contextM75598l));
                        jSONObject.put("brand", Build.BRAND);
                        jSONObject.put("model", Build.MODEL);
                        jSONObject.put("os", MUSConfig.ANDROID);
                        jSONObject.put("bundle", contextM75598l.getPackageName());
                        jSONObject.put("deviceId", Octopus.getOaid(contextM75598l));
                        jSONObject.put("sdkVersion", "2.6.5.7");
                        jSONObject.put("osv", Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT);
                        StringBuilder sb = new StringBuilder();
                        sb.append(C17306q.m75560a().m75601o());
                        sb.append("/sdk/logReport");
                        String string = sb.toString();
                        Boolean bool = (Boolean) C17247o.m75144c(contextM75598l, "encrypt", Boolean.TRUE);
                        if (bool == null || bool.booleanValue()) {
                            String strM74435a = C17172a.m74435a(C17176e.m74448a(), jSONObject.toString());
                            if (strM74435a == null) {
                                strM74435a = "";
                            }
                            bytes = strM74435a.getBytes();
                        } else {
                            string = string + "?test=1";
                            bytes = jSONObject.toString().getBytes();
                        }
                        C17175d.m74447a(string, bytes);
                    }
                } catch (Exception e) {
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                }
            }
        });
    }
}
