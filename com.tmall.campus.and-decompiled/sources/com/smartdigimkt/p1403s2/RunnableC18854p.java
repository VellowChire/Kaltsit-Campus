package com.smartdigimkt.p1403s2;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4556f;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5273l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.s2.p */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18854p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68849a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WTWebView f68850b;

    public RunnableC18854p(WTWebView wTWebView, String str) {
        this.f68850b = wTWebView;
        this.f68849a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18016a c18016a;
        WTWebView wTWebView = this.f68850b;
        AbstractC18074c abstractC18074c = wTWebView.f69901e;
        C18016a c18016a2 = wTWebView.f69902f;
        String str = this.f68849a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C18240c c18240c = new C18240c();
        if (TextUtils.isEmpty(str)) {
            c18016a = c18016a2;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("key")) {
                    c18240c.f67763a = jSONObject.optString("key", "");
                }
                if (jSONObject.has("requestid")) {
                    c18240c.f67764b = jSONObject.optString("requestid", "");
                }
                if (jSONObject.has("unitid")) {
                    c18240c.f67765c = jSONObject.optString("unitid", "");
                }
                if (jSONObject.has(C4556f.f11235c)) {
                    c18240c.f67766d = jSONObject.optString(C4556f.f11235c, "");
                }
                if (jSONObject.has("sessionid")) {
                    c18240c.f67767e = jSONObject.optString("sessionid", "");
                }
                if (jSONObject.has("groupid")) {
                    c18240c.f67768f = jSONObject.optString("groupid", "");
                }
                if (jSONObject.has("unitgroupid")) {
                    c18240c.f67769g = jSONObject.optString("unitgroupid", "");
                }
                if (jSONObject.has("timestamp")) {
                    c18240c.f67770h = jSONObject.optString("timestamp", "");
                }
                if (jSONObject.has("asid")) {
                    c18240c.f67771i = jSONObject.optString("asid", "");
                }
                if (jSONObject.has("refresh")) {
                    c18240c.f67772j = jSONObject.optString("refresh", "");
                }
                if (jSONObject.has(C4902f.f15211bh)) {
                    c18240c.f67757O = jSONObject.optInt(C4902f.f15211bh, 0);
                }
                if (jSONObject.has("traffic_group_id")) {
                    c18240c.f67773k = jSONObject.optString("traffic_group_id", "");
                }
                if (jSONObject.has("msg")) {
                    c18240c.f67774l = jSONObject.optString("msg", "");
                }
                if (jSONObject.has("msg1")) {
                    c18240c.f67775m = jSONObject.optString("msg1", "");
                }
                if (jSONObject.has("msg2")) {
                    c18240c.f67776n = jSONObject.optString("msg2", "");
                }
                if (jSONObject.has("msg3")) {
                    c18240c.f67777o = jSONObject.optString("msg3", "");
                }
                if (jSONObject.has("msg4")) {
                    c18240c.f67778p = jSONObject.optString("msg4", "");
                }
                if (jSONObject.has("msg5")) {
                    c18240c.f67779q = jSONObject.optString("msg5", "");
                }
                if (jSONObject.has("msg6")) {
                    c18240c.f67780r = jSONObject.optString("msg6", "");
                }
                if (jSONObject.has("msg7")) {
                    c18240c.f67781s = jSONObject.optString("msg7", "");
                }
                if (jSONObject.has("msg8")) {
                    c18240c.f67782t = jSONObject.optString("msg8", "");
                }
                if (jSONObject.has("msg9")) {
                    c18240c.f67783u = jSONObject.optString("msg9", "");
                }
                if (jSONObject.has("msg10")) {
                    c18240c.f67784v = jSONObject.optString("msg10", "");
                }
                if (jSONObject.has("msg11")) {
                    c18240c.f67785w = jSONObject.optString("msg11", "");
                }
                if (jSONObject.has("msg12")) {
                    c18240c.f67786x = jSONObject.optString("msg12", "");
                }
                if (jSONObject.has("msg13")) {
                    c18240c.f67787y = jSONObject.optString("msg13", "");
                }
                if (jSONObject.has("msg14")) {
                    c18240c.f67788z = jSONObject.optString("msg14", "");
                }
                if (jSONObject.has("msg15")) {
                    c18240c.f67743A = jSONObject.optString("msg15", "");
                }
                if (jSONObject.has(C5273l.a.f18651T)) {
                    c18240c.f67751I = jSONObject.optString(C5273l.a.f18651T, "");
                }
                if (jSONObject.has(C4902f.f15160aj)) {
                    c18240c.f67752J = jSONObject.optString(C4902f.f15160aj, "");
                }
                if (jSONObject.has(C5273l.a.f18685aa)) {
                    c18240c.f67753K = jSONObject.optJSONObject(C5273l.a.f18685aa);
                }
                if (jSONObject.has("adap_c")) {
                    c18240c.f67758P = jSONObject.optJSONObject("adap_c");
                }
                c18240c.f67754L = jSONObject.optString("real_p", "");
                c18240c.f67755M = jSONObject.optInt("real_g", -1);
                c18240c.f67756N = jSONObject.optInt("real_t", -1);
                if (jSONObject.has("x_c")) {
                    c18240c.f67759Q = jSONObject.optString("x_c");
                }
                if (jSONObject.has("tp_bid_id_req_id")) {
                    c18240c.f67761S = jSONObject.optString("tp_bid_id_req_id", "");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            c18016a = c18016a2;
        }
        c18240c.m77297a(c18016a);
        AbstractC19029h.m77931a(c18240c);
    }
}
