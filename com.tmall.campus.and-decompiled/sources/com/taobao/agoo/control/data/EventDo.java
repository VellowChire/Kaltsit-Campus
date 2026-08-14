package com.taobao.agoo.control.data;

import android.content.Context;
import com.p1450ta.utdid2.device.UTDevice;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class EventDo {
    public static final String TAG = "EventDo";

    public static byte[] buildEventData(Context context, int i, long j) {
        try {
            if (OrangeAdapter.normalChangesEnabled()) {
                return new JsonUtility.JsonObjectBuilder().put("id", Integer.valueOf(i)).put("utdid", UTDevice.getUtdid(context)).put("appKey", ACCSManager.mDefaultAppkey).put("regId", OrangeAdapter.isRegIdSwitchEnableAndValid(context) ? OrangeAdapter.getRegId(context) : "").put("happenTime", Long.valueOf(j)).put("type", "device").build().toString().getBytes(SymbolExpUtil.CHARSET_UTF8);
            }
            JSONObject jSONObjectBuild = new JsonUtility.JsonObjectBuilder().put("id", Integer.valueOf(i)).put("utdid", UTDevice.getUtdid(context)).put("appKey", ACCSManager.mDefaultAppkey).put("regId", OrangeAdapter.isRegIdSwitchEnableAndValid(context) ? OrangeAdapter.getRegId(context) : "").put("aaid", UtilityImpl.getAaid(context)).put("happenTime", Long.valueOf(j)).put("type", "device").build();
            byte[] bytes = jSONObjectBuild.toString().getBytes(SymbolExpUtil.CHARSET_UTF8);
            ALog.m78457i(TAG, "buildEventData", "data", jSONObjectBuild.toString());
            return bytes;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "buildEventData", th, new Object[0]);
            return null;
        }
    }
}
