package android.taobao.windvane.extra.p001uc;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.adapter.IZCacheAdapter;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.localization.WVLocalizationHelper;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.runtimepermission.PermissionProposer;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.thread.ThreadPoolProvider;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVContextUtil;
import android.taobao.windvane.util.WVNativeCallbackUtil;
import android.taobao.windvane.util.WVUrlUtil;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.p1574uc.webview.export.GeolocationPermissions;
import com.p1574uc.webview.export.JsPromptResult;
import com.p1574uc.webview.export.JsResult;
import com.p1574uc.webview.export.WebChromeClient;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.extension.StorageUtils;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class WVUCWebChromeClient extends WebChromeClient {
    public static final int FilePathCallbackID = 15;
    private static final String KEY_CANCEL;
    private static final String KEY_CONFIRM;
    private static final String KEY_FROM;
    private static final String TAG = "WVUCWebChromeClient";
    protected Context mContext;
    public IWVWebView mWebView = null;
    public ValueCallback<Uri[]> mFilePathCallback = null;

    static {
        KEY_FROM = EnvUtil.isCN() ? "来自于：" : "From: ";
        KEY_CONFIRM = WVLocalizationHelper.getLocalizedString("确定");
        KEY_CANCEL = WVLocalizationHelper.getLocalizedString("取消");
    }

    @Override // com.p1574uc.webview.export.WebChromeClient
    public void openFileChooser(final ValueCallback<Uri> valueCallback) {
        String[] strArr;
        TaoLog.m17d(TAG, " openFileChooser");
        if (this.mWebView == null) {
            TaoLog.m19e(TAG, "context is null");
            return;
        }
        Context realContext = WVContextUtil.getRealContext(this.mContext);
        if (realContext instanceof Application) {
            TaoLog.m19e(TAG, "context can not be application");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 33) {
                strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"};
            } else {
                strArr = new String[]{PermissionConfig.READ_MEDIA_IMAGES, PermissionConfig.READ_MEDIA_VIDEO, "android.permission.CAMERA"};
            }
            PermissionProposer.buildPermissionTask(realContext, strArr).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.2
                @Override // java.lang.Runnable
                public void run() {
                    TaoLog.m17d(WVUCWebChromeClient.TAG, " openFileChooser permission granted");
                    WVUCWebChromeClient.super.openFileChooser(valueCallback);
                }
            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.1
                @Override // java.lang.Runnable
                public void run() {
                    TaoLog.m17d(WVUCWebChromeClient.TAG, " openFileChooser permission denied");
                }
            }).execute();
        } catch (Exception e) {
            TaoLog.m19e(TAG, e.getMessage());
        }
    }

    @Override // com.p1574uc.webview.export.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        TaoLog.m17d(TAG, " onShowFileChooser");
        if (fileChooserParams != null && valueCallback != null) {
            this.mFilePathCallback = valueCallback;
            try {
                Intent intentCreateIntent = fileChooserParams.createIntent();
                Context realContext = WVContextUtil.getRealContext(webView.getContext());
                if (!(realContext instanceof Activity)) {
                    return true;
                }
                ((Activity) realContext).startActivityForResult(Intent.createChooser(intentCreateIntent, "choose"), 15);
                return true;
            } catch (Throwable th) {
                TaoLog.m19e(TAG, th.getMessage());
                th.printStackTrace();
            }
        }
        return false;
    }

    public WVUCWebChromeClient() {
    }

    public WVUCWebChromeClient(Context context) {
        this.mContext = context;
    }

    @Override // com.p1574uc.webview.export.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        callback.invoke(str, true, false);
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // com.p1574uc.webview.export.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        if (webView.isDestroied()) {
            TaoLog.m19e(TAG, "cannot call [onJsAlert], for webview has been destroyed");
            return true;
        }
        Context realContext = WVContextUtil.getRealContext(webView.getContext());
        if ((realContext instanceof Activity) && ((Activity) realContext).isFinishing()) {
            jsResult.confirm();
            return true;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(realContext);
            builder.setTitle(KEY_FROM + Uri.parse(str).getHost()).setMessage(str2).setPositiveButton(KEY_CONFIRM, new DialogInterface.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    jsResult.confirm();
                }
            });
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.4
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    jsResult.cancel();
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Throwable th) {
            TaoLog.m19e(TAG, th.getMessage());
            jsResult.confirm();
        }
        return true;
    }

    @Override // com.p1574uc.webview.export.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        if (webView.isDestroied()) {
            TaoLog.m19e(TAG, "cannot call [onJsConfirm], for webview has been destroyed");
            return true;
        }
        Context realContext = WVContextUtil.getRealContext(webView.getContext());
        if ((realContext instanceof Activity) && ((Activity) realContext).isFinishing()) {
            jsResult.confirm();
            return true;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(realContext);
            builder.setTitle(KEY_FROM + Uri.parse(str).getHost()).setMessage(str2).setPositiveButton(KEY_CONFIRM, new DialogInterface.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    jsResult.confirm();
                }
            }).setNeutralButton(KEY_CANCEL, new DialogInterface.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    jsResult.cancel();
                }
            });
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.7
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    jsResult.cancel();
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Throwable th) {
            TaoLog.m19e(TAG, th.getMessage());
            jsResult.confirm();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p1574uc.webview.export.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, final JsPromptResult jsPromptResult) {
        if (webView.isDestroied()) {
            TaoLog.m19e(TAG, "cannot call [onJsPrompt], for webview has been destroyed");
            return true;
        }
        Context realContext = WVContextUtil.getRealContext(webView.getContext());
        if ((realContext instanceof Activity) && ((Activity) realContext).isFinishing()) {
            jsPromptResult.confirm();
            return true;
        }
        if (str3 != null && str3.equals("wv_hybrid:")) {
            TaoLog.m19e(TAG, "Call from console.prompt");
            WVJsBridge.getInstance().callMethod((IWVWebView) webView, str2, (WVUCWebView) webView);
            jsPromptResult.confirm("");
            return true;
        }
        try {
            final EditText editText = new EditText(realContext);
            editText.setText(str3);
            String host = Uri.parse(str).getHost();
            AlertDialog alertDialogCreate = new AlertDialog.Builder(realContext).setTitle(KEY_FROM + host).setView(editText).setMessage(str2).setPositiveButton(KEY_CONFIRM, new DialogInterface.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.10
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (editText.getText() != null) {
                        jsPromptResult.confirm(editText.getText().toString());
                    } else {
                        jsPromptResult.confirm();
                    }
                }
            }).setNegativeButton(KEY_CANCEL, new DialogInterface.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.9
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    jsPromptResult.cancel();
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.8
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    jsPromptResult.cancel();
                }
            }).create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Throwable th) {
            TaoLog.m19e(TAG, th.getMessage());
            jsPromptResult.confirm();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0149  */
    @Override // com.p1574uc.webview.export.WebChromeClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String str;
        if (WVEventService.getInstance().onEvent(2001).isSuccess) {
            return true;
        }
        String strMessage = consoleMessage.message();
        if (strMessage != null) {
            if (!TextUtils.isEmpty(strMessage) && strMessage.startsWith("hybrid://")) {
                TaoLog.m19e(TAG, "Call from console.log");
                if (this.mWebView != null) {
                    WVJsBridge wVJsBridge = WVJsBridge.getInstance();
                    IWVWebView iWVWebView = this.mWebView;
                    wVJsBridge.callMethod(iWVWebView, strMessage, (WVUCWebView) iWVWebView);
                    return true;
                }
            }
            if (strMessage.startsWith("wvNativeCallback")) {
                String strSubstring = strMessage.substring(strMessage.indexOf("/") + 1);
                int iIndexOf = strSubstring.indexOf("/");
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                String strSubstring3 = strSubstring.substring(iIndexOf + 1);
                ValueCallback<String> nativeCallback = WVNativeCallbackUtil.getNativeCallback(strSubstring2);
                if (nativeCallback != null) {
                    nativeCallback.onReceiveValue(strSubstring3);
                    WVNativeCallbackUtil.clearNativeCallback(strSubstring2);
                } else {
                    TaoLog.m19e(TAG, "NativeCallback failed: " + strSubstring3);
                }
                return true;
            }
            if (tryToUploadTimeout(strMessage)) {
                return true;
            }
        }
        int i = C008612.$SwitchMap$android$webkit$ConsoleMessage$MessageLevel[consoleMessage.messageLevel().ordinal()];
        if (i == 1) {
            TaoLog.m21e(TAG, "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            IWVWebView iWVWebView2 = this.mWebView;
            if (iWVWebView2 != null && (iWVWebView2 instanceof WVUCWebView)) {
                WVUCWebView wVUCWebView = (WVUCWebView) iWVWebView2;
                boolean z = wVUCWebView.getUCExtension() != null;
                String strSourceId = consoleMessage.sourceId();
                String strMessage2 = consoleMessage.message();
                clearCorruptedCacheFromConsole(wVUCWebView, strMessage2, strSourceId);
                if (z && strMessage2 != null) {
                    String[] strArrSplit = strMessage2.split("\\+\\+BT\\+\\+");
                    if (strArrSplit.length == 2) {
                        strMessage2 = strArrSplit[0];
                        str = strArrSplit[1];
                    }
                    String str2 = strMessage2;
                    ((WVUCWebView) this.mWebView).wvErrorManager.reportJSError(strSourceId, str2, str, String.valueOf(consoleMessage.lineNumber()), z);
                    IWVWebView iWVWebView3 = this.mWebView;
                    ((WVUCWebView) iWVWebView3).wpData.jsError = str2;
                    ((WVUCWebView) iWVWebView3).wpData.stack = str;
                    ((WVUCWebView) iWVWebView3).pageTracker.onPageReceivedJSError();
                    if (WVMonitorService.getWvJsErrorMonitorInterface() != null) {
                    }
                } else {
                    str = "";
                    String str22 = strMessage2;
                    ((WVUCWebView) this.mWebView).wvErrorManager.reportJSError(strSourceId, str22, str, String.valueOf(consoleMessage.lineNumber()), z);
                    IWVWebView iWVWebView32 = this.mWebView;
                    ((WVUCWebView) iWVWebView32).wpData.jsError = str22;
                    ((WVUCWebView) iWVWebView32).wpData.stack = str;
                    ((WVUCWebView) iWVWebView32).pageTracker.onPageReceivedJSError();
                    if (WVMonitorService.getWvJsErrorMonitorInterface() != null) {
                        if (z) {
                            if (!TextUtils.isEmpty("onConsoleMessage: %s at %s: %s") && !TextUtils.isEmpty(str)) {
                                WVMonitorService.getWvJsErrorMonitorInterface().onOccurJsError(strSourceId, str22, str);
                            }
                        } else {
                            WVMonitorService.getWvJsErrorMonitorInterface().onOccurJsError(strSourceId, str22, str);
                        }
                    }
                }
            }
        } else if (i == 2) {
            TaoLog.m27w(TAG, "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
        } else {
            TaoLog.m18d(TAG, "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
        }
        return super.onConsoleMessage(consoleMessage);
    }

    /* JADX INFO: renamed from: android.taobao.windvane.extra.uc.WVUCWebChromeClient$12 */
    public static /* synthetic */ class C008612 {
        public static final /* synthetic */ int[] $SwitchMap$android$webkit$ConsoleMessage$MessageLevel;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            $SwitchMap$android$webkit$ConsoleMessage$MessageLevel = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$webkit$ConsoleMessage$MessageLevel[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$webkit$ConsoleMessage$MessageLevel[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$webkit$ConsoleMessage$MessageLevel[ConsoleMessage.MessageLevel.LOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$webkit$ConsoleMessage$MessageLevel[ConsoleMessage.MessageLevel.TIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void clearCorruptedCacheFromConsole(@NonNull WVUCWebView wVUCWebView, @Nullable String str, @Nullable String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str2.endsWith(".js") && str.contains("Uncaught SyntaxError:")) {
            int i = WVCommonConfig.commonConfig.clearModeOnJSError;
            TaoLog.m19e(TAG, "clearCorruptedCacheFromConsole, clearMode=" + i + ", url = " + str2);
            if (i == 1) {
                reportRuntimeUnexpectedError(str2, str);
                return;
            }
            if (i == 2) {
                clearCache(wVUCWebView, str2, str);
            } else {
                if (i != 3) {
                    return;
                }
                reportRuntimeUnexpectedError(str2, str);
                clearCache(wVUCWebView, str2, str);
            }
        }
    }

    private void reportRuntimeUnexpectedError(@NonNull String str, @NonNull String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", (Object) str);
        jSONObject.put(ErrorMessageInfo.KEY, (Object) str2);
        AppMonitorUtil.commitSuccess("wv_runtime_unexpected_error", jSONObject);
    }

    private void clearCache(@NonNull WVUCWebView wVUCWebView, @NonNull final String str, @NonNull final String str2) {
        final IZCacheAdapter iZCacheAdapter = (IZCacheAdapter) WVAdapterManager.getInstance().getAdapter(IZCacheAdapter.class);
        if (iZCacheAdapter != null) {
            ThreadPoolProvider.getThreadPool().submit(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebChromeClient.11
                @Override // java.lang.Runnable
                public void run() {
                    iZCacheAdapter.clearResource(str, "WindVane", str2);
                }
            });
        }
        if (wVUCWebView.isCurrentU4()) {
            StorageUtils.removeResourcesFromHttpCache(new String[]{str}, null);
        }
    }

    private boolean tryToUploadTimeout(String str) {
        if (!str.startsWith("{\"WVReport.HY_TIMEOUT\":\"")) {
            return false;
        }
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            if (WVMonitorService.getJsBridgeMonitor() != null) {
                String strOptString = jSONObject.optString("name");
                String strOptString2 = jSONObject.optString(RemoteMessageConst.MessageBody.PARAM);
                WVMonitorService.getJsBridgeMonitor().onJsBridgeReturn(strOptString, jSONObject.optString("WVReport.HY_TIMEOUT"), "WVReport.HY_TIMEOUT", strOptString2, jSONObject.optString("url"));
            }
            TaoLog.m19e(TAG, jSONObject.toString());
            return true;
        } catch (JSONException e) {
            TaoLog.m19e(TAG, CommonUtils.getStackTrace(e));
            return false;
        }
    }

    @Override // com.p1574uc.webview.export.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
    }

    @Override // com.p1574uc.webview.export.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        if (!WVUrlUtil.isCommonUrl(str)) {
            super.onReceivedTitle(webView, str);
            return;
        }
        TaoLog.m22i(TAG, "ignore default title : " + str);
    }
}
