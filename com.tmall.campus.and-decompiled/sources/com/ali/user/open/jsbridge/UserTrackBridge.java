package com.ali.user.open.jsbridge;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.service.UserTrackerService;
import com.p1580ut.mini.UTHitBuilders;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UserTrackBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("commitEvent".equals(str)) {
            commitEvent(str2, wVCallBackContext);
            return true;
        }
        wVCallBackContext.error();
        return false;
    }

    private void commitEvent(String str, WVCallBackContext wVCallBackContext) {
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
            if (iOptInt == 19999) {
                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send(strOptString, strOptString2, map);
            } else if (iOptInt == 2101) {
                ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).sendControl(strOptString, strOptString2, strOptString3, map);
            }
        } catch (Throwable unused2) {
        }
    }
}
