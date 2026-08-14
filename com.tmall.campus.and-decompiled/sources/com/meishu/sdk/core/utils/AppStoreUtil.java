package com.meishu.sdk.core.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meishu.sdk.core.safe.SafeBroadcastReceiver;

/* JADX INFO: loaded from: classes5.dex */
public class AppStoreUtil {

    /* JADX INFO: renamed from: a */
    public static String f60034a = "";

    /* JADX INFO: renamed from: b */
    public static String[] f60035b;

    /* JADX INFO: renamed from: c */
    public static String[] f60036c;

    /* JADX INFO: renamed from: d */
    public static String[] f60037d;

    public static class InstallReceiver extends SafeBroadcastReceiver {
        @Override // com.meishu.sdk.core.safe.SafeBroadcastReceiver
        /* JADX INFO: renamed from: a */
        public void mo71691a(Context context, Intent intent) {
            try {
                context.getPackageManager();
                if (intent.getAction().equals("android.intent.action.PACKAGE_ADDED")) {
                    String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                    LogUtil.m71801d("AppStoreUtil", "onReceive:  app_added  " + schemeSpecificPart);
                    int intExtra = intent.getIntExtra("android.content.pm.extra.STATUS", 0);
                    String str = AppStoreUtil.f60034a;
                    if (str == null || !TextUtils.equals(schemeSpecificPart, str)) {
                        return;
                    }
                    try {
                        String[] strArr = AppStoreUtil.f60035b;
                        if (strArr != null) {
                            LogUtil.m71801d("AppStoreUtil", "Report send dn_succ");
                            for (String str2 : strArr) {
                                if (!TextUtils.isEmpty(str2)) {
                                    C16063a0.m71815a((Context) null, str2, new C16087i());
                                }
                            }
                        }
                        LogUtil.m71801d("AppStoreUtil", "onDownloaded: 下载完成");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        String[] strArr2 = AppStoreUtil.f60036c;
                        if (strArr2 != null) {
                            LogUtil.m71801d("AppStoreUtil", "Report send dn_inst_start");
                            for (String str3 : strArr2) {
                                if (!TextUtils.isEmpty(str3)) {
                                    C16063a0.m71815a((Context) null, str3, new C16087i());
                                }
                            }
                        }
                        LogUtil.m71801d("AppStoreUtil", "onInstallStart: 开始安装");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (intExtra == 1) {
                        LogUtil.m71801d("AppStoreUtil", "install fail ");
                    } else {
                        LogUtil.m71801d("AppStoreUtil", "install success ");
                        try {
                            String[] strArr3 = AppStoreUtil.f60037d;
                            if (strArr3 != null) {
                                LogUtil.m71801d("AppStoreUtil", "Report send dn_inst_succ");
                                for (String str4 : strArr3) {
                                    if (!TextUtils.isEmpty(str4)) {
                                        C16063a0.m71815a((Context) null, str4, new C16087i());
                                    }
                                }
                            }
                            LogUtil.m71801d("AppStoreUtil", "onInstallStart: 安装成功");
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    AppStoreUtil.f60034a = null;
                    AppStoreUtil.f60035b = null;
                    AppStoreUtil.f60036c = null;
                    AppStoreUtil.f60037d = null;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }
}
