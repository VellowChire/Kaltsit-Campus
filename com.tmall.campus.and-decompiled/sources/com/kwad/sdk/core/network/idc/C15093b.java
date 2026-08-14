package com.kwad.sdk.core.network.idc;

import android.content.Context;
import com.kwad.sdk.core.network.idc.p1124a.C15092b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15554ai;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.idc.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15093b {
    /* JADX INFO: renamed from: bU */
    public static C15092b m68664bU(Context context) {
        try {
            return C15092b.m68658eS(C15326h.m69873O(context, "ksad_idc.json"));
        } catch (IOException e) {
            C14994c.printStackTraceOnly(e);
            return new C15092b();
        }
    }

    /* JADX INFO: renamed from: bV */
    public static C15092b m68665bV(Context context) {
        return C15092b.m68658eS(C15554ai.m70923b(context, "ksadsdk_idc", "idc_data", ""));
    }

    /* JADX INFO: renamed from: a */
    public static void m68662a(Context context, C15092b c15092b) {
        C15554ai.m70892a(context, "ksadsdk_idc", "idc_data", c15092b == null ? "" : c15092b.toJson().toString());
    }

    /* JADX INFO: renamed from: bW */
    public static Map<String, String> m68666bW(Context context) {
        return C15548ac.parseJSON2MapString(C15554ai.m70923b(context, "ksadsdk_idc", "idc_current", ""));
    }

    /* JADX INFO: renamed from: a */
    public static void m68663a(Context context, Map<String, String> map) {
        String string;
        if (map != null && !map.isEmpty()) {
            string = new JSONObject((Map<?, ?>) map).toString();
        } else {
            string = "";
        }
        C15554ai.m70892a(context, "ksadsdk_idc", "idc_current", string);
    }
}
