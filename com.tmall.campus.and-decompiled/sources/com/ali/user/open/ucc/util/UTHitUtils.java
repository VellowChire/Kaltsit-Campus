package com.ali.user.open.ucc.util;

import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.ucc.model.UccParams;
import com.p1580ut.mini.UTHitBuilders;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UTHitUtils {
    public static void send(String str, String str2, UccParams uccParams, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (uccParams == null || TextUtils.isEmpty(uccParams.site)) {
            map2.put("site", AliMemberSDK.getMasterSite());
        } else {
            map2.put("site", uccParams.site);
        }
        if (uccParams != null) {
            map2.put("bindSite", uccParams.bindSite);
            map2.put("userToken", uccParams.userToken);
            if (!TextUtils.isEmpty(uccParams.miniAppId)) {
                map2.put("miniAppId", uccParams.miniAppId);
            }
            map2.put(UTHitBuilders.UTHitBuilder.FIELD_ARG2, uccParams.traceId);
        }
        if (map != null) {
            map2.putAll(map);
        }
        ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send(str, str2, map2);
    }
}
