package com.taobao.agoo.control.data;

import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AliasDO extends BaseDO {
    public String alias;
    public String appKey;
    public String deviceId;
    public String pushAliasToken;

    public byte[] buildData() {
        try {
            JsonUtility.JsonObjectBuilder jsonObjectBuilderPut = new JsonUtility.JsonObjectBuilder().put("cmd", this.cmd).put("appKey", this.appKey).put("deviceId", this.deviceId).put("alias", this.alias).put("pushAliasToken", this.pushAliasToken);
            if (OrangeAdapter.isRegIdSwitchEnableAndValid(GlobalClientInfo.getContext())) {
                jsonObjectBuilderPut.put("regId", OrangeAdapter.getRegId(GlobalClientInfo.getContext()));
                jsonObjectBuilderPut.put("utdid", UtilityImpl.getDeviceId(GlobalClientInfo.getContext()));
            }
            String string = jsonObjectBuilderPut.build().toString();
            ALog.m78457i("AliasDO", "buildData", "data", string);
            return string.getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            ALog.m78455e("AliasDO", "buildData", th, new Object[0]);
            return null;
        }
    }

    public static byte[] buildsetAlias(String str, String str2, String str3) {
        AliasDO aliasDO = new AliasDO();
        aliasDO.appKey = str;
        aliasDO.deviceId = str2;
        aliasDO.alias = str3;
        aliasDO.cmd = "setAlias";
        return aliasDO.buildData();
    }

    public static byte[] buildRemoveAllAlias(String str, String str2) {
        AliasDO aliasDO = new AliasDO();
        aliasDO.appKey = str;
        aliasDO.deviceId = str2;
        aliasDO.cmd = "unbindAllAlias";
        return aliasDO.buildData();
    }

    public static byte[] buildremoveAlias(String str, String str2, String str3) {
        AliasDO aliasDO = new AliasDO();
        aliasDO.appKey = str;
        aliasDO.deviceId = str2;
        aliasDO.pushAliasToken = str3;
        aliasDO.cmd = "removeAlias";
        return aliasDO.buildData();
    }

    public static byte[] buildremoveAliasByName(String str, String str2, String str3) {
        AliasDO aliasDO = new AliasDO();
        aliasDO.appKey = str;
        aliasDO.deviceId = str2;
        aliasDO.alias = str3;
        aliasDO.cmd = "removeAlias";
        return aliasDO.buildData();
    }
}
