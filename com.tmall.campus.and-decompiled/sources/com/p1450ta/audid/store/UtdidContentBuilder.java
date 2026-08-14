package com.p1450ta.audid.store;

import android.content.Context;
import com.p1450ta.audid.Variables;
import com.p1450ta.audid.upload.UtdidKeyFile;
import com.p1450ta.utdid2.android.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class UtdidContentBuilder {
    public static String buildUDID(String str) {
        Context context = Variables.getInstance().getContext();
        if (context == null) {
            return "";
        }
        return StringUtils.getStringWithoutBlank(String.format("{\"type\":\"%s\",\"timestamp\":%s,\"data\":%s}", "audid", Variables.getInstance().getCurrentTimeMillisString(), buildAudidDataJsonString(str, UtdidKeyFile.readAudidFile(), "", context.getPackageName())));
    }

    public static String buildAudidDataJsonString(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("audid", str2);
        map.put("utdid", str);
        map.put("appkey", str3);
        map.put("appName", str4);
        return new JSONObject((Map<?, ?>) StringUtils.sortMapByKey(map)).toString();
    }
}
