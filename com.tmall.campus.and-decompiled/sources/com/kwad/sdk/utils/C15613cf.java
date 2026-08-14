package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.p1172c.C15605d;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.utils.cf */
/* JADX INFO: loaded from: classes5.dex */
public final class C15613cf {
    private static boolean brE = false;
    private static final List<a> brF = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: o */
    public static List<a> m71328o(Context context, int i) {
        if (C15579be.useNetworkStateDisable()) {
            return new ArrayList();
        }
        if (!brE && ServiceProvider.getSDKConfig().canReadNearbyWifiList()) {
            List<a> list = brF;
            if (list.isEmpty() && context != null) {
                if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(32L)) {
                    return list;
                }
                try {
                    if (m71327eG(context)) {
                        return list;
                    }
                    List<a> listM71308p = C15605d.m71308p(context, i);
                    if (listM71308p != null) {
                        list.addAll(listM71308p);
                    }
                } catch (Exception e) {
                    brE = true;
                    C14994c.printStackTraceOnly(e);
                }
                return brF;
            }
        }
        return brF;
    }

    /* JADX INFO: renamed from: eG */
    public static boolean m71327eG(Context context) {
        return (context.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) ? ContextCompat.checkSelfPermission(context, C12995g.f54646g) == -1 && ContextCompat.checkSelfPermission(context, C12995g.f54647h) == -1 : ContextCompat.checkSelfPermission(context, C12995g.f54646g) == -1;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.cf$a */
    public static class a implements InterfaceC14555b {
        public String brG;
        public String brH;
        public int level;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject != null) {
                this.level = jSONObject.optInt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, 0);
                this.brG = jSONObject.optString("ssid", "");
                this.brH = jSONObject.optString("bssid", "");
            }
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, this.level);
            C15548ac.putValue(jSONObject, "ssid", this.brG);
            C15548ac.putValue(jSONObject, "bssid", this.brH);
            return jSONObject;
        }
    }
}
