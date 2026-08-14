package android.taobao.windvane.webview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.taobao.windvane.config.WVUrlMatchUtils;
import android.taobao.windvane.localization.WVLocalizationHelper;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

/* JADX INFO: loaded from: classes.dex */
public class WVURLFilter {
    public static boolean doFilter(final String str, Context context, final IUrlFilter iUrlFilter) {
        Uri uri;
        if (!iUrlFilter.canUseGlobalUrlConfig() && !iUrlFilter.canUseUrlConfig()) {
            return false;
        }
        if (WVUrlMatchUtils.getInstance().isAllowAllOpen(str)) {
            iUrlFilter.setAllowAllOpen(true);
            return false;
        }
        if (iUrlFilter.allowAllOpen()) {
            AppMonitorUtil.commitFail("NewSecurityAllow", 5, "allowAll名单允许", str);
            return false;
        }
        try {
            uri = Uri.parse(str);
        } catch (Throwable th) {
            th.printStackTrace();
            uri = null;
        }
        if (uri == null) {
            return true;
        }
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (!TextUtils.isEmpty(scheme) && !TextUtils.isEmpty(host) && ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))) {
            if (WVUrlMatchUtils.getInstance().isBrowserOpen(str)) {
                if (context instanceof MutableContextWrapper) {
                    context = ((MutableContextWrapper) context).getBaseContext();
                }
                if (!(context instanceof Activity)) {
                    return false;
                }
                final Activity activity = (Activity) context;
                Intent intent = new Intent("NON_WHITELIST_URL_VISIT");
                intent.putExtra("url", str);
                intent.putExtra("whitelistAvailable", 1);
                intent.putExtra("from", "windvane");
                if (context != null) {
                    LocalBroadcastManager.getInstance(context.getApplicationContext()).sendBroadcast(intent);
                }
                new AlertDialog.Builder(context).setTitle(WVLocalizationHelper.getLocalizedString("提示")).setMessage(WVLocalizationHelper.getLocalizedString("下个页面不受我们控制哦，使用时请注意安全") + scheme + "://" + host).setPositiveButton(WVLocalizationHelper.getLocalizedString("浏览器打开"), new DialogInterface.OnClickListener() { // from class: android.taobao.windvane.webview.WVURLFilter.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        try {
                            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            if (iUrlFilter.getPageLoadedCount() > 0) {
                                return;
                            }
                            IUrlFilter iUrlFilter2 = iUrlFilter;
                            if (iUrlFilter2 instanceof IWVWebView) {
                                ((IWVWebView) iUrlFilter2).back();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }).setNegativeButton(WVLocalizationHelper.getLocalizedString("取消"), new DialogInterface.OnClickListener() { // from class: android.taobao.windvane.webview.WVURLFilter.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (iUrlFilter.getPageLoadedCount() > 0) {
                            IUrlFilter iUrlFilter2 = iUrlFilter;
                            if (iUrlFilter2 instanceof IWVWebView) {
                                ((IWVWebView) iUrlFilter2).refresh();
                                return;
                            }
                            return;
                        }
                        activity.finish();
                    }
                }).setCancelable(false).create().show();
                StringBuilder sb = new StringBuilder();
                sb.append("doFilter() called with: url = [");
                sb.append(str);
                sb.append("] block");
                TaoLog.m19e("WVURLFilter", sb.toString());
                return true;
            }
            TaoLog.m17d("WVURLFilter", "doFilter() called with: url = [" + str + "] allow");
        }
        return false;
    }
}
