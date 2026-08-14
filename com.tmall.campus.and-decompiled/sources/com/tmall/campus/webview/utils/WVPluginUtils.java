package com.tmall.campus.webview.utils;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.webview.IWVWebView;
import com.tmall.campus.webview.annotations.Version;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WVPluginUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/webview/utils/WVPluginUtils;", "", "Landroid/taobao/windvane/webview/IWVWebView;", "webView", "", "", "", "getPluginList", "(Landroid/taobao/windvane/webview/IWVWebView;)Ljava/util/Map;", "<init>", "()V", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWVPluginUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WVPluginUtils.kt\ncom/tmall/campus/webview/utils/WVPluginUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1855#2,2:43\n*S KotlinDebug\n*F\n+ 1 WVPluginUtils.kt\ncom/tmall/campus/webview/utils/WVPluginUtils\n*L\n23#1:43,2\n*E\n"})
public final class WVPluginUtils {

    @NotNull
    public static final WVPluginUtils INSTANCE = new WVPluginUtils();

    @Nullable
    public final Map<String, Integer> getPluginList(@NotNull IWVWebView webView) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(webView, "webView");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, WVApiPlugin> map = WVPluginManager.objPlugins;
            Field declaredField = WVPluginManager.class.getDeclaredField("plugins");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            ConcurrentHashMap concurrentHashMap = obj instanceof ConcurrentHashMap ? (ConcurrentHashMap) obj : null;
            if (concurrentHashMap != null && (setKeySet = concurrentHashMap.keySet()) != null) {
                for (String str : setKeySet) {
                    Version version = (Version) webView.getJsObject(str).getClass().getAnnotation(Version.class);
                    if (version != null) {
                        Intrinsics.checkNotNull(str);
                        linkedHashMap.put(str, Integer.valueOf(version.value()));
                    }
                }
            }
            return linkedHashMap;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
            return null;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
