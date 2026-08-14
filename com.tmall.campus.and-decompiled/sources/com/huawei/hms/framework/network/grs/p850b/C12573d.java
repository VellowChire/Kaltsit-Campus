package com.huawei.hms.framework.network.grs.p850b;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.local.model.C12606a;
import com.huawei.hms.framework.network.grs.local.model.C12607b;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.b.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12573d extends AbstractC12570a {
    public C12573d(Context context, boolean z) {
        this.f53148e = z;
        String appConfigName = GrsApp.getInstance().getAppConfigName();
        Logger.m56457i("LocalManagerV2", "appConfigName is" + appConfigName);
        if (m56506a(TextUtils.isEmpty(appConfigName) ? "grs_app_global_route_config.json" : appConfigName, context, true) == 0) {
            this.f53147d = true;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.p850b.AbstractC12570a
    /* JADX INFO: renamed from: a */
    public int mo56505a(String str) {
        this.f53144a = new C12606a();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONArray("applications").getJSONObject(0);
            this.f53144a.m56658b(jSONObject.getString("name"));
            JSONArray jSONArray = jSONObject.getJSONArray("services");
            if (jSONArray != null && jSONArray.length() != 0) {
                if (jSONObject.has("customservices")) {
                    m56514b(jSONObject.getJSONArray("customservices"));
                }
                return 0;
            }
            return -1;
        } catch (JSONException e) {
            Logger.m56462w("LocalManagerV2", "parse appbean failed maybe json style is wrong.", e);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[Catch: JSONException -> 0x002d, TryCatch #0 {JSONException -> 0x002d, blocks: (B:3:0x0014, B:8:0x0028, B:16:0x0039, B:19:0x0041, B:21:0x0047, B:23:0x0052, B:25:0x005b, B:27:0x0064, B:33:0x007a, B:37:0x0085, B:39:0x008c, B:43:0x0094, B:45:0x009a, B:46:0x00a6, B:30:0x0073, B:36:0x0081, B:6:0x0022, B:13:0x0032), top: B:52:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a A[Catch: JSONException -> 0x002d, LOOP:1: B:43:0x0094->B:45:0x009a, LOOP_END, TryCatch #0 {JSONException -> 0x002d, blocks: (B:3:0x0014, B:8:0x0028, B:16:0x0039, B:19:0x0041, B:21:0x0047, B:23:0x0052, B:25:0x005b, B:27:0x0064, B:33:0x007a, B:37:0x0085, B:39:0x008c, B:43:0x0094, B:45:0x009a, B:46:0x00a6, B:30:0x0073, B:36:0x0081, B:6:0x0022, B:13:0x0032), top: B:52:0x0014 }] */
    @Override // com.huawei.hms.framework.network.grs.p850b.AbstractC12570a
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo56512b(String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        String str2;
        HashSet hashSet;
        int i;
        String str3 = "countryGroups";
        this.f53145b = new ArrayList(16);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("countryOrAreaGroups")) {
                if (!jSONObject.has("countryGroups")) {
                    Logger.m56454e("LocalManagerV2", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    return -1;
                }
                if (jSONArray.length() != 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        C12607b c12607b = new C12607b();
                        c12607b.m56663b(jSONObject2.getString("id"));
                        c12607b.m56664c(jSONObject2.getString("name"));
                        c12607b.m56660a(jSONObject2.getString("description"));
                        if (jSONObject2.has("countriesOrAreas")) {
                            str2 = "countriesOrAreas";
                        } else {
                            if (!jSONObject2.has("countries")) {
                                Logger.m56461w("LocalManagerV2", "current country or area group has not config countries or areas.");
                                jSONArray2 = null;
                                hashSet = new HashSet(16);
                                if (jSONArray2 != null && jSONArray2.length() != 0) {
                                    for (i = 0; i < jSONArray2.length(); i++) {
                                        hashSet.add((String) jSONArray2.get(i));
                                    }
                                    c12607b.m56661a(hashSet);
                                    this.f53145b.add(c12607b);
                                }
                                return -1;
                            }
                            str2 = "countries";
                        }
                        jSONArray2 = jSONObject2.getJSONArray(str2);
                        hashSet = new HashSet(16);
                        if (jSONArray2 != null) {
                            while (i < jSONArray2.length()) {
                            }
                            c12607b.m56661a(hashSet);
                            this.f53145b.add(c12607b);
                        }
                        return -1;
                    }
                }
                return 0;
            }
            str3 = "countryOrAreaGroups";
            jSONArray = jSONObject.getJSONArray(str3);
            if (jSONArray != null) {
            }
        } catch (JSONException e) {
            Logger.m56462w("LocalManagerV2", "parse countrygroup failed maybe json style is wrong.", e);
            return -1;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.p850b.AbstractC12570a
    /* JADX INFO: renamed from: e */
    public int mo56518e(String str) {
        return m56517d(str);
    }
}
