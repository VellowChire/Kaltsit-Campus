package android.taobao.windvane.jsbridge;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVUrlMatchUtils;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.webview.IUrlFilter;
import android.taobao.windvane.webview.IWVWebView;

/* JADX INFO: loaded from: classes.dex */
public class WVJsPreprocessor extends WVJSAPIPageAuth {
    public static volatile WVJsPreprocessor INSTANCE;

    @Override // android.taobao.windvane.jsbridge.WVJSAPIAuthCheck
    public boolean apiAuthCheck(String str, String str2, String str3, String str4) {
        if (WVUrlMatchUtils.getInstance().checkJsApiPermission(str, str2, str3)) {
            return true;
        }
        AppMonitorUtil.commitFail("UrlConfigJsApiType", 1, str2 + "." + str3, str);
        return false;
    }

    public static WVJsPreprocessor getInstance() {
        if (INSTANCE == null) {
            synchronized (WVJsPreprocessor.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new WVJsPreprocessor();
                    }
                } finally {
                }
            }
        }
        return INSTANCE;
    }

    @Override // android.taobao.windvane.jsbridge.WVJSAPIPageAuth
    public boolean needAuth(IWVWebView iWVWebView) {
        if (WVCommonConfig.commonConfig.useURLConfig && (iWVWebView instanceof IUrlFilter)) {
            IUrlFilter iUrlFilter = (IUrlFilter) iWVWebView;
            if (iUrlFilter.canUseGlobalUrlConfig() || iUrlFilter.canUseUrlConfig()) {
                return true;
            }
        }
        return false;
    }
}
