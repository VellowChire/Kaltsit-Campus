package com.anythink.core.basead.p104a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.basead.adx.api.ATAdxAPI;
import com.anythink.core.basead.adx.api.ATAdxAdapterConfig;
import com.anythink.core.basead.adx.api.ATAdxAdapterConfigListener;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4626ay;
import com.anythink.core.p215e.C5271j;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.basead.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4464a {

    /* JADX INFO: renamed from: a */
    private static String f10403a = "anythink_adx_context";

    /* JADX INFO: renamed from: b */
    private static volatile C4464a f10404b;

    /* JADX INFO: renamed from: a */
    public static C4464a m7404a() {
        if (f10404b == null) {
            synchronized (C4569s.class) {
                try {
                    if (f10404b == null) {
                        f10404b = new C4464a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10404b;
    }

    /* JADX INFO: renamed from: a */
    public final void m7405a(Context context, String str, Map<String, Object> map, final ATAdxAdapterConfigListener aTAdxAdapterConfigListener) {
        if (context == null) {
            if (aTAdxAdapterConfigListener != null) {
                aTAdxAdapterConfigListener.onLoadFailed("context = null");
                return;
            }
            return;
        }
        String strM8334p = C4569s.m8182b().m8334p();
        String strM8337q = C4569s.m8182b().m8337q();
        if (C4569s.m8182b().m8317g() == null || TextUtils.isEmpty(strM8334p) || TextUtils.isEmpty(strM8337q)) {
            Log.e(f10403a, "SDK init error!");
            if (aTAdxAdapterConfigListener != null) {
                aTAdxAdapterConfigListener.onLoadFailed("SDK init error!");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (aTAdxAdapterConfigListener != null) {
                aTAdxAdapterConfigListener.onLoadFailed("placementId is empty");
            }
        } else {
            if (map == null) {
                if (aTAdxAdapterConfigListener != null) {
                    aTAdxAdapterConfigListener.onLoadFailed("requestMap = null");
                    return;
                }
                return;
            }
            Object obj = map.get(ATAdxAPI.KEY_A_WF_INFO);
            if (obj instanceof JSONObject) {
                C5271j.m15429a(context).m15432a(new C4626ay(strM8334p, strM8337q, str, C4569s.m8182b().m8305d(str), (JSONObject) obj), new C5271j.a() { // from class: com.anythink.core.basead.a.a.1
                    @Override // com.anythink.core.p215e.C5271j.a
                    /* JADX INFO: renamed from: a */
                    public final void mo7407a(JSONObject jSONObject) {
                        ATAdxAdapterConfigListener aTAdxAdapterConfigListener2 = aTAdxAdapterConfigListener;
                        if (aTAdxAdapterConfigListener2 != null) {
                            aTAdxAdapterConfigListener2.onLoadSuccess(ATAdxAdapterConfig.parse(jSONObject));
                        }
                    }

                    @Override // com.anythink.core.p215e.C5271j.a
                    /* JADX INFO: renamed from: a */
                    public final void mo7406a(String str2) {
                        ATAdxAdapterConfigListener aTAdxAdapterConfigListener2 = aTAdxAdapterConfigListener;
                        if (aTAdxAdapterConfigListener2 != null) {
                            aTAdxAdapterConfigListener2.onLoadFailed(str2);
                        }
                    }
                });
            } else if (aTAdxAdapterConfigListener != null) {
                aTAdxAdapterConfigListener.onLoadFailed("waterfall info = null");
            }
        }
    }
}
