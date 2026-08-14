package com.tmall.campus.webview.utils;

import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.p1574uc.webview.export.WebResourceResponse;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.logger.Logger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebPFixUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\tJ\u0019\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/webview/utils/WebPFixUtils;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "preloadConfig", "()V", "", LiveConfigKey.ORIGIN, "Lcom/uc/webview/export/WebResourceResponse;", "fixWebPUrl", "(Ljava/lang/String;)Lcom/uc/webview/export/WebResourceResponse;", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "processExceptionImg", "processLocalRequest", "url", "startRequest", "configStr", "parseExceptionResourceList", "(Ljava/lang/String;)V", "parseLocalRequestList", "", "exceptionList", "Ljava/util/List;", "localRequestList", "<init>", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWebPFixUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebPFixUtils.kt\ncom/tmall/campus/webview/utils/WebPFixUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class WebPFixUtils implements IConfigListener {

    @NotNull
    public static final WebPFixUtils INSTANCE = new WebPFixUtils();

    @NotNull
    public static List<String> exceptionList = new ArrayList();

    @NotNull
    public static List<String> localRequestList = new ArrayList();

    public final void preloadConfig() {
        parseExceptionResourceList(ConfigUtils.readStringConfig("web_exception_image_rules", ""));
        Configuration configuration = Configuration.INSTANCE;
        configuration.observe("web_exception_image_rules", this);
        parseLocalRequestList(ConfigUtils.readStringConfig("web_use_local_request", ""));
        configuration.observe("web_use_local_request", this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final WebResourceResponse fixWebPUrl(@Nullable String origin) {
        if (origin == 0) {
            return (WebResourceResponse) origin;
        }
        WebResourceResponse webResourceResponseProcessExceptionImg = processExceptionImg(origin);
        return webResourceResponseProcessExceptionImg != null ? webResourceResponseProcessExceptionImg : processLocalRequest(origin);
    }

    public final WebResourceResponse processExceptionImg(String origin) {
        Object next;
        Iterator<T> it = exceptionList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt__StringsKt.contains$default((CharSequence) origin, (CharSequence) next, false, 2, (Object) null)) {
                break;
            }
        }
        if (((String) next) == null) {
            return null;
        }
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) origin, new String[]{DinamicConstant.DINAMIC_PREFIX_AT}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                String str = ((String) listSplit$default.get(0)) + DinamicTokenizer.TokenDLR + ((String) StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{"."}, false, 0, 6, (Object) null).get(0));
                Logger.d$default(Logger.INSTANCE, "WebPFixUtils", "origin: " + origin + ", fixUrl: " + str, null, 4, null);
                return startRequest(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public final WebResourceResponse processLocalRequest(String origin) {
        Object next;
        Iterator<T> it = localRequestList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt__StringsKt.contains$default((CharSequence) origin, (CharSequence) next, false, 2, (Object) null)) {
                break;
            }
        }
        if (((String) next) != null) {
            return startRequest(origin);
        }
        return null;
    }

    public final WebResourceResponse startRequest(String url) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() != 200) {
                return null;
            }
            return new WebResourceResponse(httpURLConnection.getContentType(), "UTF-8", httpURLConnection.getInputStream());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void parseExceptionResourceList(String configStr) {
        if (configStr == null || configStr.length() == 0) {
            return;
        }
        try {
            List<String> array = JSON.parseArray(configStr, String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            exceptionList = array;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void parseLocalRequestList(String configStr) {
        if (configStr == null || configStr.length() == 0) {
            return;
        }
        try {
            List<String> array = JSON.parseArray(configStr, String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            localRequestList = array;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "web_exception_image_rules")) {
            parseExceptionResourceList(value);
        } else if (Intrinsics.areEqual(config, "web_use_local_request")) {
            parseLocalRequestList(value);
        }
    }
}
