package com.ali.user.mobile.common.api;

import android.content.Context;
import android.content.SharedPreferences;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.filter.LoginFilter;
import com.ali.user.mobile.filter.PreOpenLoginPageFilter;
import com.ali.user.mobile.filter.PreSdkLoginFilter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AliUserLogin {
    private static volatile AliUserLogin aliUserLogin;
    public static LoginApprearanceExtensions mAppreanceExtentions;
    public static OnLoginCaller mLoginCaller;
    public static LoginFilter mLoginFilter;
    private static Map<Integer, LoginFilter> mLoginFilterMap = new HashMap();
    public static PreSdkLoginFilter mPreSdkLoginFilter;
    private PreOpenLoginPageFilter mPreOpenLoginPageFiler;
    private Class<?> mWebViewProxyClass;

    public static LoginApprearanceExtensions getAppreanceExtentions() {
        if (mAppreanceExtentions == null && DataProviderFactory.getDataProvider().getLoginExtension() != null) {
            mAppreanceExtentions = DataProviderFactory.getDataProvider().getLoginExtension();
        }
        return mAppreanceExtentions;
    }

    private AliUserLogin() {
    }

    public static AliUserLogin getInstance() {
        if (aliUserLogin == null) {
            synchronized (AliUserLogin.class) {
                try {
                    if (aliUserLogin == null) {
                        aliUserLogin = new AliUserLogin();
                    }
                } finally {
                }
            }
        }
        return aliUserLogin;
    }

    public static void registOnLoginCaller(Context context, OnLoginCaller onLoginCaller) {
        if (mLoginCaller == null) {
            mLoginCaller = onLoginCaller;
        }
    }

    public static void setLoginFilter(LoginFilter loginFilter) {
        mLoginFilter = loginFilter;
    }

    public static void setLoginFilter(int i, LoginFilter loginFilter) {
        mLoginFilterMap.put(Integer.valueOf(i), loginFilter);
    }

    public static LoginFilter getLoginFilter(int i) {
        if (mLoginFilterMap.containsKey(Integer.valueOf(i))) {
            return mLoginFilterMap.get(Integer.valueOf(i));
        }
        return mLoginFilter;
    }

    public static void setLoginAppreanceExtions(LoginApprearanceExtensions loginApprearanceExtensions) {
        mAppreanceExtentions = loginApprearanceExtensions;
    }

    public PreOpenLoginPageFilter getPreOpenLoginPageFiler() {
        return this.mPreOpenLoginPageFiler;
    }

    public void setPreOpenLoginPageFiler(PreOpenLoginPageFilter preOpenLoginPageFilter) {
        this.mPreOpenLoginPageFiler = preOpenLoginPageFilter;
    }

    public static void setPreSdkLoginFiler(PreSdkLoginFilter preSdkLoginFilter) {
        mPreSdkLoginFilter = preSdkLoginFilter;
    }

    public static void clearCacheData(String str) {
        try {
            SharedPreferences sharedPreferences = DataProviderFactory.getApplicationContext().getSharedPreferences(str, 0);
            if (sharedPreferences != null) {
                sharedPreferences.edit().clear().apply();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setCustomWebViewClass(Class<?> cls) {
        this.mWebViewProxyClass = cls;
    }

    public Class<?> getCustomWebViewClass() {
        return this.mWebViewProxyClass;
    }
}
