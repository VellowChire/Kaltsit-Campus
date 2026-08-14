package com.taobao.login4android.membercenter.security;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.helper.INavHelper;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.ServiceFactory;

/* JADX INFO: loaded from: classes6.dex */
public class NavUtil {
    public static void navTo(Context context, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("?")) {
            str2 = str + "&";
        } else {
            str2 = str + "?";
        }
        String str3 = (str2 + "appcode=") + DataProviderFactory.getDataProvider().getAppkey();
        LoginApprearanceExtensions loginApprearanceExtensions = AliUserLogin.mAppreanceExtentions;
        if (loginApprearanceExtensions != null && loginApprearanceExtensions.getNavHelper() != null) {
            try {
                ((INavHelper) AliUserLogin.mAppreanceExtentions.getNavHelper().newInstance()).navTo(context, str3);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                startUrl(context, str3);
                return;
            }
        }
        startUrl(context, str3);
    }

    public static void startUrl(Context context, String str) {
        try {
            if (ServiceFactory.getService(NavigatorService.class) != null) {
                UrlParam urlParam = new UrlParam();
                urlParam.url = str;
                ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openWebViewPage(context, urlParam);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
