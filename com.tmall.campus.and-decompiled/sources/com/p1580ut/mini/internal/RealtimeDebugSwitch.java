package com.p1580ut.mini.internal;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.utils.Logger;
import com.anythink.core.common.p157m.C4902f;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class RealtimeDebugSwitch implements UTAppStatusCallbacks {
    private static final String DEBUG_DATE = "debug_date";
    private static final String TAG = "RealtimeDebugSwitch";
    private static final String UTRTD_NAME = "UTRealTimeDebug";

    /* JADX INFO: renamed from: i */
    private static int f75511i;

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchBackground() {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        String scheme;
        if (f75511i == 0) {
            Intent intent = activity.getIntent();
            if (intent == null) {
                Logger.m1873w(TAG, "i", Integer.valueOf(f75511i));
                return;
            }
            Uri data = intent.getData();
            if (data == null || (scheme = data.getScheme()) == null || !scheme.startsWith("ut.")) {
                return;
            }
            Logger.m1873w(TAG, NativeModel.JSON_KEY_SCHEME, scheme);
            String queryParameter = data.getQueryParameter("debugkey");
            String queryParameter2 = data.getQueryParameter("from");
            if (scheme.startsWith("ut.")) {
                HashMap map = new HashMap();
                map.put("debug_api_url", "https://muvp.alibaba-inc.com/online/UploadRecords.do");
                if (queryParameter == null) {
                    map.put(C4902f.f15219bp, "");
                } else {
                    map.put(C4902f.f15219bp, queryParameter);
                }
                if (queryParameter2 == null) {
                    map.put("from", "");
                } else {
                    map.put("from", queryParameter2);
                }
                if (!TextUtils.isEmpty(data.getQueryParameter("store"))) {
                    storeRealTimeDebugSharePreference(map, true);
                    map.put("debug_store", "true");
                } else {
                    storeRealTimeDebugSharePreference(map, false);
                }
                map.put("debug_sampling_option", "true");
                UTTeamWork.getInstance().turnOnRealTimeDebug(map);
            }
        }
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
        f75511i--;
    }

    @Override // com.p1580ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
        f75511i++;
    }

    private void storeRealTimeDebugSharePreference(Map<String, String> map, boolean z) {
        try {
            SharedPreferences.Editor editorEdit = ClientVariables.getInstance().getContext().getSharedPreferences(UTRTD_NAME, 0).edit();
            if (map != null && z) {
                editorEdit.putString("debug_api_url", map.get("debug_api_url"));
                editorEdit.putString(C4902f.f15219bp, map.get(C4902f.f15219bp));
                editorEdit.putLong(DEBUG_DATE, System.currentTimeMillis());
            } else {
                editorEdit.putLong(DEBUG_DATE, 0L);
            }
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
