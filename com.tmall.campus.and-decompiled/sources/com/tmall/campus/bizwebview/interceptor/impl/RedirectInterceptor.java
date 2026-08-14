package com.tmall.campus.bizwebview.interceptor.impl;

import android.app.Activity;
import android.taobao.windvane.webview.IWVWebView;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.utils.Base64Utils;
import com.tmall.campus.webview.base.IHistoryCleaner;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RedirectInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u00012\u00020\u0004:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\n¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/RedirectInterceptor;", "Lcom/tmall/campus/bizwebview/interceptor/BaseUrlInterceptor;", "", "Lcom/tmall/campus/bizwebview/interceptor/impl/RedirectInterceptor$RedirectInfo;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "getConfigKey", "()Ljava/lang/String;", WeexContainerFragment.KEY_CONFIG, "parseConfigData", "(Ljava/lang/String;)Ljava/util/List;", "Landroid/app/Activity;", "activity", "Landroid/taobao/windvane/webview/IWVWebView;", "webview", "url", "rootUrl", "", "process", "(Landroid/app/Activity;Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;Ljava/lang/String;)Z", AtomString.ATOM_EXT_parse, "<init>", "()V", "RedirectInfo", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRedirectInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectInterceptor.kt\ncom/tmall/campus/bizwebview/interceptor/impl/RedirectInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1855#2,2:66\n*S KotlinDebug\n*F\n+ 1 RedirectInterceptor.kt\ncom/tmall/campus/bizwebview/interceptor/impl/RedirectInterceptor\n*L\n29#1:66,2\n*E\n"})
public final class RedirectInterceptor extends BaseUrlInterceptor<List<? extends RedirectInfo>> implements IConfigListener {

    @NotNull
    public static final RedirectInterceptor INSTANCE = new RedirectInterceptor();

    @Override // com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor
    @NotNull
    public String getConfigKey() {
        return "web_redirect_rules";
    }

    @Override // com.tmall.campus.bizwebview.interceptor.BaseUrlInterceptor
    @Nullable
    public List<? extends RedirectInfo> parseConfigData(@Nullable String config) {
        return parse(config);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public boolean process(@Nullable Activity activity, @NotNull IWVWebView webview, @NotNull String url, @Nullable String rootUrl) {
        RedirectInfo redirectInfo;
        String rule;
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        List<? extends RedirectInfo> configInfo = getConfigInfo();
        if (configInfo != null && !configInfo.isEmpty()) {
            try {
                List<? extends RedirectInfo> configInfo2 = getConfigInfo();
                if (configInfo2 != null) {
                    Iterator<T> it = configInfo2.iterator();
                    while (it.hasNext() && (redirectInfo = (RedirectInfo) it.next()) != null && (rule = redirectInfo.getRule()) != null) {
                        if (new Regex(rule).matches(url)) {
                            String target = redirectInfo.getTarget();
                            if (Intrinsics.areEqual(target, ProtocolConst.KEY_ROOT)) {
                                IHistoryCleaner iHistoryCleaner = activity instanceof IHistoryCleaner ? (IHistoryCleaner) activity : null;
                                if (iHistoryCleaner != null) {
                                    iHistoryCleaner.clean();
                                }
                                webview.loadUrl(rootUrl);
                                return true;
                            }
                            if (target.length() > 0 && StringsKt__StringsJVMKt.startsWith$default(target, "http", false, 2, null)) {
                                webview.loadUrl(target);
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: RedirectInterceptor.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/impl/RedirectInterceptor$RedirectInfo;", "", "rule", "", "target", "(Ljava/lang/String;Ljava/lang/String;)V", "getRule", "()Ljava/lang/String;", "getTarget", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class RedirectInfo {

        @NotNull
        private final String rule;

        @NotNull
        private final String target;

        public static /* synthetic */ RedirectInfo copy$default(RedirectInfo redirectInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = redirectInfo.rule;
            }
            if ((i & 2) != 0) {
                str2 = redirectInfo.target;
            }
            return redirectInfo.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRule() {
            return this.rule;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        @NotNull
        public final RedirectInfo copy(@NotNull String rule, @NotNull String target) {
            Intrinsics.checkNotNullParameter(rule, "rule");
            Intrinsics.checkNotNullParameter(target, "target");
            return new RedirectInfo(rule, target);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RedirectInfo)) {
                return false;
            }
            RedirectInfo redirectInfo = (RedirectInfo) other;
            return Intrinsics.areEqual(this.rule, redirectInfo.rule) && Intrinsics.areEqual(this.target, redirectInfo.target);
        }

        public int hashCode() {
            return (this.rule.hashCode() * 31) + this.target.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedirectInfo(rule=" + this.rule + ", target=" + this.target + DinamicTokenizer.TokenRPR;
        }

        public RedirectInfo(@NotNull String rule, @NotNull String target) {
            Intrinsics.checkNotNullParameter(rule, "rule");
            Intrinsics.checkNotNullParameter(target, "target");
            this.rule = rule;
            this.target = target;
        }

        @NotNull
        public final String getRule() {
            return this.rule;
        }

        @NotNull
        public final String getTarget() {
            return this.target;
        }
    }

    public final List<RedirectInfo> parse(String config) {
        if (config == null || config.length() == 0) {
            return null;
        }
        try {
            return JSON.parseArray(Base64Utils.INSTANCE.decodeToString(config), RedirectInfo.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
