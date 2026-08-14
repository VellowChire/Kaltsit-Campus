package com.anythink.network.toutiao;

import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATSDK;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTATCustomAdSlotBuilder extends AdSlot.Builder {

    /* JADX INFO: renamed from: a */
    private final String f20058a;

    private TTATCustomAdSlotBuilder() {
        this.f20058a = getClass().getSimpleName();
    }

    public TTATCustomAdSlotBuilder(String str, Map<String, Object> map, Map<String, Object> map2) {
        String simpleName = getClass().getSimpleName();
        this.f20058a = simpleName;
        setCodeId(str);
        try {
            if (map.containsKey(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_LOAD_SEQ)) {
                int iIntValue = ((Integer) map.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_LOAD_SEQ)).intValue();
                if (ATSDK.isNetworkLogDebug()) {
                    Log.i(simpleName, "adLoadSeq: " + iIntValue);
                }
                setAdloadSeq(iIntValue);
            }
        } catch (Throwable unused) {
        }
        try {
            if (map.containsKey(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.CONTENT)) {
                String strOptString = new JSONObject((String) map.get(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.CONTENT)).optString("slot_id", "");
                if (!TextUtils.isEmpty(strOptString)) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f20058a, "primeRit: " + strOptString);
                    }
                    setPrimeRit(strOptString);
                }
            }
        } catch (Throwable unused2) {
        }
        if (map2 != null && map2.containsKey(TTATConst.AD_LOAD_TYPE)) {
            Object obj = map2.get(TTATConst.AD_LOAD_TYPE);
            if (obj instanceof TTAdLoadType) {
                setAdLoadType((TTAdLoadType) obj);
            }
        }
        if (map2 != null) {
            try {
                String string = map2.get(ATAdConst.KEY.USER_CUSTOM_DATA) != null ? map2.get(ATAdConst.KEY.USER_CUSTOM_DATA).toString() : "";
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                setUserData(string);
            } catch (Exception unused3) {
            }
        }
    }
}
