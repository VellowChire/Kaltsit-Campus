package com.tmall.campus.webview.holder;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.extra.p001uc.WVUCWebChromeClient;
import android.taobao.windvane.util.WVContextUtil;
import android.taobao.windvane.webview.IWVWebView;
import android.taobao.windvane.webview.WVWebChromeClient;
import android.webkit.JsPromptResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.p1574uc.webview.export.WebChromeClient;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.webview.monitor.WVBridgeMonitor;
import com.tmall.campus.webview.monitor.WVMethodContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebChromeClientHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 02\u00020\u0001:\u00010B\u0011\b\u0016\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b.\u0010/J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0016\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u0016\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010%\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/webview/holder/WebChromeClientHolder;", "", "Landroid/taobao/windvane/webview/IWVWebView;", "webView", "", "s", "", "onReceivedTitle", "(Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;)V", "Landroid/taobao/windvane/webview/WVWebChromeClient;", "getWVWebChromeClient", "()Landroid/taobao/windvane/webview/WVWebChromeClient;", "Landroid/taobao/windvane/extra/uc/WVUCWebChromeClient;", "getWVUCWebChromeClient", "()Landroid/taobao/windvane/extra/uc/WVUCWebChromeClient;", "Lcom/uc/webview/export/WebView;", "url", "message", "defaultValue", "Lcom/uc/webview/export/JsPromptResult;", "jsPromptResult", "", "onJsPrompt", "(Lcom/uc/webview/export/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/uc/webview/export/JsPromptResult;)Z", "Landroid/webkit/WebView;", "view", "Landroid/webkit/JsPromptResult;", "result", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)Z", "", "newProgress", "onProgressChanged", "(Landroid/taobao/windvane/webview/IWVWebView;I)V", "Landroid/webkit/PermissionRequest;", "request", "Lcom/uc/webview/export/PermissionRequest;", "request1", "onPermissionRequest", "(Landroid/taobao/windvane/webview/IWVWebView;Landroid/webkit/PermissionRequest;Lcom/uc/webview/export/PermissionRequest;)V", "wvWebChromeClient", "Landroid/taobao/windvane/webview/WVWebChromeClient;", "wvUCWebChromeClient", "Landroid/taobao/windvane/extra/uc/WVUCWebChromeClient;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "Companion", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWebChromeClientHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebChromeClientHolder.kt\ncom/tmall/campus/webview/holder/WebChromeClientHolder\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,267:1\n37#2,2:268\n*S KotlinDebug\n*F\n+ 1 WebChromeClientHolder.kt\ncom/tmall/campus/webview/holder/WebChromeClientHolder\n*L\n240#1:268,2\n*E\n"})
public class WebChromeClientHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public Context context;

    @NotNull
    public WVUCWebChromeClient wvUCWebChromeClient;

    @NotNull
    public WVWebChromeClient wvWebChromeClient;

    /* JADX INFO: compiled from: WebChromeClientHolder.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionState.values().length];
            try {
                iArr[PermissionState.ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionState.DENY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionState.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public void onProgressChanged(@NotNull IWVWebView view, int newProgress) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public WebChromeClientHolder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.wvWebChromeClient = new WVWebChromeClient(context);
        this.wvUCWebChromeClient = new WVUCWebChromeClient(context);
        this.context = context;
    }

    /* JADX INFO: compiled from: WebChromeClientHolder.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/webview/holder/WebChromeClientHolder$Companion;", "", "()V", "getMethodContext", "Lcom/tmall/campus/webview/monitor/WVMethodContext;", "url", "", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Nullable
        public final WVMethodContext getMethodContext(@Nullable String url) {
            if (url != null && StringsKt__StringsJVMKt.startsWith$default(url, "hybrid://", false, 2, null)) {
                try {
                    WVMethodContext wVMethodContext = new WVMethodContext();
                    wVMethodContext.setUrl(url);
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) url, ':', 9, false, 4, (Object) null);
                    String strSubstring = url.substring(9, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    wVMethodContext.objectName = strSubstring;
                    int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) url, DXTemplateNamePathUtil.DIR, iIndexOf$default, false, 4, (Object) null);
                    String strSubstring2 = url.substring(iIndexOf$default + 1, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    wVMethodContext.token = strSubstring2;
                    int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) url, '?', iIndexOf$default2, false, 4, (Object) null);
                    if (iIndexOf$default3 > 0) {
                        String strSubstring3 = url.substring(iIndexOf$default2 + 1, iIndexOf$default3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        wVMethodContext.methodName = strSubstring3;
                        String strSubstring4 = url.substring(iIndexOf$default3 + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        wVMethodContext.params = strSubstring4;
                    } else {
                        String strSubstring5 = url.substring(iIndexOf$default2 + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        wVMethodContext.methodName = strSubstring5;
                    }
                    String objectName = wVMethodContext.objectName;
                    Intrinsics.checkNotNullExpressionValue(objectName, "objectName");
                    if (objectName.length() > 0) {
                        String token = wVMethodContext.token;
                        Intrinsics.checkNotNullExpressionValue(token, "token");
                        if (token.length() > 0) {
                            String methodName = wVMethodContext.methodName;
                            Intrinsics.checkNotNullExpressionValue(methodName, "methodName");
                            if (methodName.length() > 0) {
                                return wVMethodContext;
                            }
                        }
                    }
                } catch (StringIndexOutOfBoundsException unused) {
                }
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTitle(@Nullable IWVWebView webView, @Nullable String s) {
        if (webView instanceof WebView) {
            this.wvWebChromeClient.onReceivedTitle((WebView) webView, s);
        } else if (webView instanceof com.p1574uc.webview.export.WebView) {
            this.wvUCWebChromeClient.onReceivedTitle((com.p1574uc.webview.export.WebView) webView, s);
        }
    }

    @NotNull
    public final WVWebChromeClient getWVWebChromeClient() {
        return new WVWebChromeClient(this.context) { // from class: com.tmall.campus.webview.holder.WebChromeClientHolder.getWVWebChromeClient.1
            @Override // android.taobao.windvane.webview.WVWebChromeClient, android.webkit.WebChromeClient
            public boolean onJsPrompt(@Nullable WebView view, @Nullable String url, @Nullable String message, @Nullable String defaultValue, @Nullable JsPromptResult result) {
                return WebChromeClientHolder.this.onJsPrompt(view, url, message, defaultValue, result);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(@Nullable WebView view, @Nullable String title) {
                WebChromeClientHolder webChromeClientHolder = WebChromeClientHolder.this;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.taobao.windvane.webview.IWVWebView");
                webChromeClientHolder.onReceivedTitle((IWVWebView) view, title);
            }

            @Override // android.webkit.WebChromeClient
            public void onPermissionRequest(@Nullable PermissionRequest request) {
                WebChromeClientHolder.this.onPermissionRequest(this.mWebView, request, null);
            }
        };
    }

    @NotNull
    public final WVUCWebChromeClient getWVUCWebChromeClient() {
        return new WVUCWebChromeClient(this.context) { // from class: com.tmall.campus.webview.holder.WebChromeClientHolder.getWVUCWebChromeClient.1
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebChromeClient, com.p1574uc.webview.export.WebChromeClient
            public boolean onJsPrompt(@Nullable com.p1574uc.webview.export.WebView webView, @Nullable String url, @Nullable String message, @Nullable String defaultValue, @Nullable com.p1574uc.webview.export.JsPromptResult result) {
                return WebChromeClientHolder.this.onJsPrompt(webView, url, message, defaultValue, result);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebChromeClient, com.p1574uc.webview.export.WebChromeClient
            public void onReceivedTitle(@Nullable com.p1574uc.webview.export.WebView view, @Nullable String title) {
                WebChromeClientHolder webChromeClientHolder = WebChromeClientHolder.this;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.taobao.windvane.webview.IWVWebView");
                webChromeClientHolder.onReceivedTitle((IWVWebView) view, title);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebChromeClient, com.p1574uc.webview.export.WebChromeClient
            public void onProgressChanged(@Nullable com.p1574uc.webview.export.WebView view, int newProgress) {
                WebChromeClientHolder webChromeClientHolder = WebChromeClientHolder.this;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.taobao.windvane.webview.IWVWebView");
                webChromeClientHolder.onProgressChanged((IWVWebView) view, newProgress);
            }

            @Override // android.taobao.windvane.extra.p001uc.WVUCWebChromeClient, com.p1574uc.webview.export.WebChromeClient
            public boolean onShowFileChooser(@Nullable com.p1574uc.webview.export.WebView webView, @Nullable ValueCallback<Uri[]> filePathCallback, @Nullable WebChromeClient.FileChooserParams fileChooserParams) {
                Context context = null;
                Intent intentCreateIntent = fileChooserParams != null ? fileChooserParams.createIntent() : null;
                if (intentCreateIntent != null && filePathCallback != null) {
                    intentCreateIntent.setType("*/*");
                    String[] acceptTypes = fileChooserParams.getAcceptTypes();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    if (acceptTypes != null) {
                        for (String str : acceptTypes) {
                            Intrinsics.checkNotNull(str);
                            Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null).iterator();
                            while (it.hasNext()) {
                                String string = StringsKt__StringsKt.trim((CharSequence) it.next()).toString();
                                if (string.length() > 0) {
                                    linkedHashSet.add(string);
                                }
                            }
                        }
                    }
                    if (!linkedHashSet.isEmpty()) {
                        intentCreateIntent.putExtra("android.intent.extra.MIME_TYPES", (String[]) linkedHashSet.toArray(new String[0]));
                    }
                    this.mFilePathCallback = filePathCallback;
                    if (webView != null) {
                        try {
                            context = webView.getContext();
                        } catch (Throwable unused) {
                        }
                    }
                    Context realContext = WVContextUtil.getRealContext(context);
                    if (realContext instanceof Activity) {
                        ((Activity) realContext).startActivityForResult(Intent.createChooser(intentCreateIntent, "choose"), 15);
                        return true;
                    }
                    return false;
                }
                return super.onShowFileChooser(webView, filePathCallback, fileChooserParams);
            }

            @Override // com.p1574uc.webview.export.WebChromeClient
            public void onPermissionRequest(@Nullable com.p1574uc.webview.export.PermissionRequest request) {
                WebChromeClientHolder.this.onPermissionRequest(this.mWebView, null, request);
            }
        };
    }

    public final boolean onJsPrompt(@Nullable com.p1574uc.webview.export.WebView webView, @Nullable String url, @Nullable String message, @Nullable String defaultValue, @Nullable com.p1574uc.webview.export.JsPromptResult jsPromptResult) {
        if (defaultValue != null && Intrinsics.areEqual(defaultValue, "wv_hybrid:")) {
            WVBridgeMonitor.INSTANCE.onBridgeRequest(INSTANCE.getMethodContext(message));
        }
        return this.wvUCWebChromeClient.onJsPrompt(webView, url, message, defaultValue, jsPromptResult);
    }

    public final boolean onJsPrompt(@Nullable WebView view, @Nullable String url, @Nullable String message, @Nullable String defaultValue, @Nullable JsPromptResult result) {
        if (defaultValue != null && Intrinsics.areEqual(defaultValue, "wv_hybrid:")) {
            WVBridgeMonitor.INSTANCE.onBridgeRequest(INSTANCE.getMethodContext(message));
        }
        return this.wvWebChromeClient.onJsPrompt(view, url, message, defaultValue, result);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPermissionRequest(@Nullable IWVWebView webView, @Nullable final PermissionRequest request, @Nullable final com.p1574uc.webview.export.PermissionRequest request1) {
        String[] resources;
        if (request == null && request1 == null) {
            return;
        }
        if (webView instanceof WebView) {
            resources = request != null ? request.getResources() : null;
        } else if (request1 != null) {
            resources = request1.getResources();
        }
        if (resources == null || resources.length == 0) {
            if (request != null) {
                request.deny();
            }
            if (request1 != null) {
                request1.deny();
                return;
            }
            return;
        }
        Context context = this.context;
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null) {
            Activity top2 = ActivityStack.INSTANCE.getTop();
            fragmentActivity = top2 instanceof FragmentActivity ? (FragmentActivity) top2 : null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ArrayIteratorKt.iterator(resources);
        while (it.hasNext()) {
            String str = (String) it.next();
            if (Intrinsics.areEqual(str, com.p1574uc.webview.export.PermissionRequest.RESOURCE_AUDIO_CAPTURE)) {
                arrayList.add("android.permission.RECORD_AUDIO");
                Intrinsics.checkNotNull(str);
                arrayList2.add(str);
            } else if (Intrinsics.areEqual(str, com.p1574uc.webview.export.PermissionRequest.RESOURCE_PROTECTED_MEDIA_ID)) {
                Intrinsics.checkNotNull(str);
                arrayList2.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                if (request != null) {
                    request.grant(request.getResources());
                }
                if (request1 != null) {
                    request1.grant(request1.getResources());
                    return;
                }
                return;
            }
            if (request != null) {
                request.deny();
            }
            if (request1 != null) {
                request1.deny();
                return;
            }
            return;
        }
        if (fragmentActivity == null) {
            if (request != null) {
                request.deny();
            }
            if (request1 != null) {
                request1.deny();
                return;
            }
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(fragmentActivity, (String[]) arrayList.toArray(new String[0])).ordinal()];
        if (i == 1) {
            if (request != null) {
                request.grant(request.getResources());
            }
            if (request1 != null) {
                request1.grant(request1.getResources());
                return;
            }
            return;
        }
        if (i == 2) {
            ToastUtils.showToast$default("请同意录音权限~", 0, 2, null);
        } else {
            if (i != 3) {
                return;
            }
            RTPermissions.requestRecordAudio(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.webview.holder.WebChromeClientHolder.onPermissionRequest.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    if (z) {
                        PermissionRequest permissionRequest = request;
                        if (permissionRequest != null) {
                            permissionRequest.grant(permissionRequest.getResources());
                        }
                        com.p1574uc.webview.export.PermissionRequest permissionRequest2 = request1;
                        if (permissionRequest2 != null) {
                            permissionRequest2.grant(permissionRequest2.getResources());
                            return;
                        }
                        return;
                    }
                    PermissionRequest permissionRequest3 = request;
                    if (permissionRequest3 != null) {
                        permissionRequest3.deny();
                    }
                    com.p1574uc.webview.export.PermissionRequest permissionRequest4 = request1;
                    if (permissionRequest4 != null) {
                        permissionRequest4.deny();
                    }
                }
            });
        }
    }
}
