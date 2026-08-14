package com.tmall.campus.webview.inspect;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.webview.IWVWebView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.util.MD5Util;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__IndentKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JSIInspector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/webview/inspect/JSIInspector;", "Lcom/tmall/campus/configcenter/IConfigListener;", "Landroid/taobao/windvane/webview/IWVWebView;", "webview", "", "inject", "(Landroid/taobao/windvane/webview/IWVWebView;)V", "loadLatestJs", "()V", "", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isInspectEnable", "()Z", "loadPreset", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "readAssetFile", "(Landroid/content/Context;)Ljava/lang/String;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "inspectJs", "Ljava/lang/String;", "<init>", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class JSIInspector implements IConfigListener {

    @NotNull
    public static final JSIInspector INSTANCE = new JSIInspector();

    @NotNull
    public static final Handler handler = new Handler(Looper.getMainLooper());

    @Nullable
    public static volatile String inspectJs;

    public final void inject(@Nullable final IWVWebView webview) {
        String str;
        if (!isInspectEnable() || (str = inspectJs) == null || str.length() == 0 || webview == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.tmall.campus.webview.inspect.JSIInspector$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                JSIInspector.inject$lambda$0(webview);
            }
        });
    }

    public static final void inject$lambda$0(IWVWebView iWVWebView) {
        iWVWebView.evaluateJavascript(inspectJs);
    }

    public final boolean isInspectEnable() {
        return ConfigUtils.readBoolConfig("disable_web_inspect_js", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void loadLatestJs() {
        try {
            try {
            } catch (Exception e) {
                e.printStackTrace();
                String str = inspectJs;
                if (str == null || str.length() == 0) {
                }
            }
            if (isInspectEnable()) {
                String stringConfig = ConfigUtils.readStringConfig("web_inspect_js_url", "");
                if (stringConfig.length() == 0) {
                    Logger.d$default(Logger.INSTANCE, "JSIInspector", "inspect.js url is null!", null, 4, null);
                    String str2 = inspectJs;
                    if (str2 == null || str2.length() == 0) {
                    }
                } else {
                    KVPreferences kVPreferences = KVPreferences.INSTANCE;
                    String str3 = (String) kVPreferences.get("web_inspect_url_recent", "");
                    String strMd5 = MD5Util.md5(stringConfig);
                    if (Intrinsics.areEqual(str3, strMd5)) {
                        Intrinsics.checkNotNull(strMd5);
                        String str4 = (String) kVPreferences.get(strMd5, "");
                        if (str4.length() > 0) {
                            Logger.d$default(Logger.INSTANCE, "JSIInspector", "inspect js hit cache", null, 4, null);
                            inspectJs = str4;
                            String str5 = inspectJs;
                            if (str5 == null || str5.length() == 0) {
                            }
                        }
                    }
                    kVPreferences.remove(str3);
                    String remoteFile2Str = FileUtils.INSTANCE.readRemoteFile2Str(stringConfig);
                    if (remoteFile2Str != null && remoteFile2Str.length() != 0) {
                        inspectJs = remoteFile2Str;
                        Intrinsics.checkNotNull(strMd5);
                        kVPreferences.put(strMd5, inspectJs);
                        kVPreferences.put("web_inspect_url_recent", strMd5);
                        String str6 = inspectJs;
                        if (str6 == null || str6.length() == 0) {
                            loadPreset();
                        }
                        Configuration.INSTANCE.observe("web_inspect_js_url", this);
                        return;
                    }
                    Logger.d$default(Logger.INSTANCE, "JSIInspector", "get remote js failed", null, 4, null);
                    String str7 = inspectJs;
                    if (str7 == null || str7.length() == 0) {
                    }
                }
            } else {
                inspectJs = null;
            }
        } finally {
            String str8 = inspectJs;
            if (str8 == null || str8.length() == 0) {
                loadPreset();
            }
            Configuration.INSTANCE.observe("web_inspect_js_url", this);
        }
    }

    public final void loadPreset() {
        try {
            inspectJs = StringsKt__IndentKt.trimIndent(readAssetFile(AppInfo.getAppContext()));
            Logger.d$default(Logger.INSTANCE, "JSIInspector", "load preset inspect.js success!", null, 4, null);
        } catch (Exception e) {
            Logger.d$default(Logger.INSTANCE, "JSIInspector", "load preset inspect.js failed: " + e.getMessage(), null, 4, null);
        }
    }

    public final String readAssetFile(Context context) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open("inspect.js");
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        byte[] bArr = new byte[inputStreamOpen.available()];
        inputStreamOpen.read(bArr);
        inputStreamOpen.close();
        return new String(bArr, Charsets.UTF_8);
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "web_inspect_js_url")) {
            loadLatestJs();
        }
    }
}
