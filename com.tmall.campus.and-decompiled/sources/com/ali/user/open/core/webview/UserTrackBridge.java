package com.ali.user.open.core.webview;

import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.service.UserTrackerService;
import com.p1580ut.mini.UTHitBuilders;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UserTrackBridge {
    @BridgeMethod
    public void commitEvent(BridgeCallbackContext bridgeCallbackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(UTDataCollectorNodeColumn.PAGE);
            int iOptInt = jSONObject.optInt("eventID");
            String strOptString2 = jSONObject.optString("arg1");
            String strOptString3 = jSONObject.optString("arg2");
            String strOptString4 = jSONObject.optString("args");
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(strOptString3)) {
                map.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, strOptString3);
            }
            if (!TextUtils.isEmpty(strOptString4)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString4);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject2.optString(next));
                    }
                } catch (Throwable unused) {
                }
            }
            if (AliMemberSDK.getService(UserTrackerService.class) != null) {
                if (iOptInt == 19999) {
                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send(strOptString, strOptString2, map);
                } else if (iOptInt == 2101) {
                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).sendControl(strOptString, strOptString2, strOptString3, map);
                } else if (iOptInt == 2001) {
                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).updatePageName(bridgeCallbackContext.getActivity(), strOptString, map);
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
