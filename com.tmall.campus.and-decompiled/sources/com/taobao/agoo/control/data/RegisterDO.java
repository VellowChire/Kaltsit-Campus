package com.taobao.agoo.control.data;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.RomInfoCollecter;
import com.taobao.accs.utl.UtilityImpl;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class RegisterDO extends BaseDO {
    public String appKey;
    public String appVersion;

    /* JADX INFO: renamed from: c0 */
    public String f71170c0;

    /* JADX INFO: renamed from: c1 */
    public String f71171c1;

    /* JADX INFO: renamed from: c2 */
    public String f71172c2;

    /* JADX INFO: renamed from: c3 */
    public String f71173c3;

    /* JADX INFO: renamed from: c4 */
    public String f71174c4;

    /* JADX INFO: renamed from: c5 */
    public String f71175c5;

    /* JADX INFO: renamed from: c6 */
    public String f71176c6;
    public String notifyEnable;
    public String packageName;
    public String romInfo;
    public String sdkVersion = String.valueOf(221);
    public String ttid;
    public String utdid;

    public byte[] buildData() {
        try {
            String string = new JsonUtility.JsonObjectBuilder().put("cmd", this.cmd).put("appKey", this.appKey).put("utdid", this.utdid).put("appVersion", this.appVersion).put("sdkVersion", this.sdkVersion).put("ttid", this.ttid).put("packageName", this.packageName).put("notifyEnable", this.notifyEnable).put("romInfo", this.romInfo).put("c0", this.f71170c0).put("c1", this.f71171c1).put("c2", this.f71172c2).put("c3", this.f71173c3).put("c4", this.f71174c4).put("c5", this.f71175c5).put("c6", this.f71176c6).build().toString();
            ALog.m78457i("RegisterDO", "buildData", "data", string);
            return string.getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            ALog.m78455e("RegisterDO", "buildData", th, new Object[0]);
            return null;
        }
    }

    public static byte[] buildRegister(Context context, String str, String str2) {
        RegisterDO registerDO;
        String deviceId;
        String packageName;
        String str3;
        try {
            deviceId = UtilityImpl.getDeviceId(context);
            packageName = context.getPackageName();
            str3 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
        } catch (Throwable th) {
            th = th;
            registerDO = null;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(deviceId) && !TextUtils.isEmpty(str3)) {
            registerDO = new RegisterDO();
            try {
                registerDO.cmd = "register";
                registerDO.appKey = str;
                registerDO.utdid = deviceId;
                registerDO.appVersion = str3;
                registerDO.ttid = str2;
                registerDO.packageName = packageName;
                registerDO.f71170c0 = Build.BRAND;
                registerDO.f71171c1 = Build.MODEL;
                String strIsNotificationEnabled = AdapterUtilityImpl.isNotificationEnabled(context);
                registerDO.notifyEnable = strIsNotificationEnabled;
                UtilityImpl.saveNotificationState(context, Constants.SP_CHANNEL_FILE_NAME, strIsNotificationEnabled);
                registerDO.romInfo = RomInfoCollecter.getCollecter().collect();
            } catch (Throwable th2) {
                th = th2;
                try {
                    ALog.m78460w("RegisterDO", "buildRegister", th.getMessage());
                    if (registerDO == null) {
                        return null;
                    }
                } finally {
                    if (registerDO != null) {
                        registerDO.buildData();
                    }
                }
            }
            return registerDO.buildData();
        }
        ALog.m78456e("RegisterDO", "buildRegister param null", "appKey", str, "utdid", deviceId, "appVersion", str3);
        return null;
    }
}
