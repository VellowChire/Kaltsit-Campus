package com.taobao.login4android.membercenter.security;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.taobao.login4android.Login;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginEnvType;

/* JADX INFO: loaded from: classes6.dex */
public class SecurityEntranceActivity extends Activity {
    public static final int DEFAULT_PERCENT = 10000;
    public static final String OLD_SCHEME = "http://m.taobao.com/go/mytaobaoaccountsettings";
    public static final String WEEX_DAILY = "https://market.waptest.taobao.com/app/vip/member4weex/pages/account_securty?wh_weex=true";
    public static final String WEEX_PRE = "https://market.wapa.taobao.com/app/vip/member4weex/pages/account_securty?wh_weex=true";
    public static final String WEEX_URL = "http://market.m.taobao.com/app/vip/member4weex/pages/account_securty?wh_weex=true";

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        ColorDrawable colorDrawable = new ColorDrawable(-1);
        colorDrawable.setAlpha(160);
        getWindow().setBackgroundDrawable(colorDrawable);
        super.onCreate(bundle);
        initUrl();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    private void initUrl() {
        try {
            if (Long.parseLong(Login.getUserId()) % 10000 < LoginSwitch.getSwitch(LoginSwitch.SECURITY_SETTING_PERCENT, 10000)) {
                if (DataProviderFactory.getDataProvider().getEnvType() == LoginEnvType.ONLINE.getSdkEnvType()) {
                    NavUtil.navTo(this, WEEX_URL);
                } else if (DataProviderFactory.getDataProvider().getEnvType() == LoginEnvType.PRE.getSdkEnvType()) {
                    NavUtil.navTo(this, WEEX_PRE);
                } else {
                    NavUtil.navTo(this, WEEX_DAILY);
                }
            } else {
                NavUtil.navTo(this, OLD_SCHEME);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            NavUtil.navTo(this, OLD_SCHEME);
        }
        finish();
    }
}
