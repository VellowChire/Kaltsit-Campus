package com.taobao.agoo.control.data;

import android.text.TextUtils;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class SwitchDO extends BaseDO {
    public String appKey;
    public String deviceId;
    public String utdid;

    public byte[] buildData() {
        try {
            JsonUtility.JsonObjectBuilder jsonObjectBuilder = new JsonUtility.JsonObjectBuilder();
            jsonObjectBuilder.put("cmd", this.cmd).put("appKey", this.appKey);
            if (TextUtils.isEmpty(this.deviceId)) {
                jsonObjectBuilder.put("utdid", this.utdid);
            } else {
                jsonObjectBuilder.put("deviceId", this.deviceId);
            }
            if (OrangeAdapter.isRegIdSwitchEnableAndValid(GlobalClientInfo.getContext())) {
                jsonObjectBuilder.put("regId", OrangeAdapter.getRegId(GlobalClientInfo.getContext()));
                jsonObjectBuilder.put("utdid", UtilityImpl.getDeviceId(GlobalClientInfo.getContext()));
            }
            String string = jsonObjectBuilder.build().toString();
            ALog.m78457i("SwitchDO", "buildData", "data", string);
            return string.getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            ALog.m78455e("SwitchDO", "buildData", th, new Object[0]);
            return null;
        }
    }

    public static byte[] buildSwitchDO(String str, String str2, String str3, boolean z) {
        SwitchDO switchDO = new SwitchDO();
        switchDO.appKey = str;
        switchDO.deviceId = str2;
        switchDO.utdid = str3;
        if (z) {
            switchDO.cmd = "enablePush";
        } else {
            switchDO.cmd = "disablePush";
        }
        return switchDO.buildData();
    }
}
