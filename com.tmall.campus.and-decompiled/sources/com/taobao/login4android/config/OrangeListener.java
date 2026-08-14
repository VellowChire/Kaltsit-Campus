package com.taobao.login4android.config;

import com.taobao.android.AliConfigListener;
import com.taobao.login4android.log.LoginTLogAdapter;
import com.taobao.orange.OConfigListener;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeListener implements OConfigListener {
    public static final String TAG = "login.LoginSwitchListener";

    @Override // com.taobao.orange.OConfigListener
    public void onConfigUpdate(String str, Map<String, String> map) {
        String str2;
        OrangeCacheHelper orangeCacheHelper = OrangeCacheHelper.getInstance();
        String str3 = BiddingConst.ADN_ID.OTHER;
        String string = orangeCacheHelper.getString(LoginSwitch.CONFIG_GROUP_LOGIN_VERSION, BiddingConst.ADN_ID.OTHER);
        if (map == null) {
            str2 = "false";
        } else {
            str3 = map.get(AliConfigListener.CONFIG_VERSION);
            str2 = map.get(AliConfigListener.FROM_CACHE);
            OrangeCacheHelper.getInstance().putString(LoginSwitch.CONFIG_GROUP_LOGIN_VERSION, str3);
        }
        LoginTLogAdapter.m78552e(TAG, "Update namespace: " + str + " lastVersion:" + string + " newVersion:" + str3 + " fromCahe:" + str2);
        if ("login4android".equals(str)) {
            if (string.equals(str3)) {
                LoginTLogAdapter.m78552e(TAG, "No need to refresh");
                return;
            }
            boolean z = LoginSwitch.getSwitch(LoginSwitch.KEY_ENABLE_AUTH_PREFETCH, "true");
            boolean z2 = LoginSwitch.getSwitch(LoginSwitch.KEY_AUTH_PREFETCH_ASYNC, "false");
            LoginTLogAdapter.m78552e(TAG, "Update enablePreFetch:" + z + " asyncPreFetch:" + z2);
            OrangeCacheHelper.getInstance().putBoolean(LoginSwitch.KEY_ENABLE_AUTH_PREFETCH, z);
            OrangeCacheHelper.getInstance().putBoolean(LoginSwitch.KEY_AUTH_PREFETCH_ASYNC, z2);
        }
    }
}
