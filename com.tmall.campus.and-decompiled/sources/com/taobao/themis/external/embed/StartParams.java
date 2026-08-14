package com.taobao.themis.external.embed;

import com.taobao.themis.kernel.extension.page.rum.TMSEmbedPresentModeType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSStartParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m86443d2 = {"Lcom/taobao/themis/external/embed/StartParams;", "Ljava/io/Serializable;", "()V", "customUserAgent", "", "getCustomUserAgent", "()Ljava/lang/String;", "setCustomUserAgent", "(Ljava/lang/String;)V", "embedType", "Lcom/taobao/themis/kernel/extension/page/rum/TMSEmbedPresentModeType;", "getEmbedType", "()Lcom/taobao/themis/kernel/extension/page/rum/TMSEmbedPresentModeType;", "setEmbedType", "(Lcom/taobao/themis/kernel/extension/page/rum/TMSEmbedPresentModeType;)V", "safeArea", "Lcom/taobao/themis/external/embed/SafeAreaConfig;", "getSafeArea", "()Lcom/taobao/themis/external/embed/SafeAreaConfig;", "setSafeArea", "(Lcom/taobao/themis/external/embed/SafeAreaConfig;)V", "url", "getUrl", "setUrl", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public class StartParams implements Serializable {

    @Nullable
    private String customUserAgent;

    @NotNull
    private TMSEmbedPresentModeType embedType = TMSEmbedPresentModeType.CARD;

    @Nullable
    private SafeAreaConfig safeArea;

    @Nullable
    private String url;

    @Nullable
    public SafeAreaConfig getSafeArea() {
        return null;
    }

    public void setSafeArea(@Nullable SafeAreaConfig safeAreaConfig) {
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }

    public void setUrl(@Nullable String str) {
        this.url = str;
    }

    @NotNull
    public TMSEmbedPresentModeType getEmbedType() {
        return this.embedType;
    }

    public void setEmbedType(@NotNull TMSEmbedPresentModeType tMSEmbedPresentModeType) {
        Intrinsics.checkNotNullParameter(tMSEmbedPresentModeType, "<set-?>");
        this.embedType = tMSEmbedPresentModeType;
    }

    @Nullable
    public String getCustomUserAgent() {
        return this.customUserAgent;
    }

    public void setCustomUserAgent(@Nullable String str) {
        this.customUserAgent = str;
    }
}
