package com.taobao.mass;

import android.content.Context;
import com.p1450ta.utdid2.device.UTDevice;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MassData {
    public static final String TAG = "MassData";

    public static byte[] buildMassData(Context context, String str, String str2, String str3) {
        byte[] bytes = null;
        try {
            JSONObject jSONObjectBuild = new JsonUtility.JsonObjectBuilder().put("deviceId", OrangeAdapter.isRegIdSwitchEnableAndValid(context) ? OrangeAdapter.getRegId(context) : UTDevice.getUtdid(context)).put("appKey", str).put("serviceName", str2).put("operation", str3).put("version", "1.0").put("appVersion", context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName).build();
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = MassClient.getInstance().getTopicsByService(str2).iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObjectBuild.put("topic", jSONArray);
            bytes = jSONObjectBuild.toString().getBytes(SymbolExpUtil.CHARSET_UTF8);
            ALog.m78457i(TAG, "buildMassData", "data", jSONObjectBuild.toString());
            return bytes;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "buildMassData", th, new Object[0]);
            return bytes;
        }
    }
}
