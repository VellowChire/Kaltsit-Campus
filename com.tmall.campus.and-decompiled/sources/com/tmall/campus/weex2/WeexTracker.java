package com.tmall.campus.weex2;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex.WeexErrorType;
import com.tmall.campus.logger.Logger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeexTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u0006J+\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0006J+\u0010\u0010\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ\u0017\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0006¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/weex2/WeexTracker;", "", "", "url", "", "logInitSuccess", "(Ljava/lang/String;)V", "Lcom/taobao/android/weex/WeexErrorType;", "type", MediationConstant.KEY_ERROR_MSG, "logInitFailed", "(Ljava/lang/String;Lcom/taobao/android/weex/WeexErrorType;Ljava/lang/String;)V", "logDowngrade", "logRenderSuccess", "logRenderFailed", "logExecuteSuccess", "logExecuteFailed", "logScriptException", "logEngineException", "logDestroyed", "<init>", "()V", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WeexTracker {

    @NotNull
    public static final WeexTracker INSTANCE = new WeexTracker();

    public final void logInitSuccess(@Nullable String url) {
        Logger.info(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onInitSuccess", String.valueOf(url));
    }

    public final void logInitFailed(@Nullable String url, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        Logger.error(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onInitFailed", String.valueOf(url), String.valueOf(type), String.valueOf(errorMsg));
    }

    public final void logDowngrade(@Nullable String url) {
        Logger.info(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onDowngrade", String.valueOf(url));
    }

    public final void logRenderSuccess(@Nullable String url) {
        Logger.info(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onRenderSuccess", String.valueOf(url));
    }

    public final void logRenderFailed(@Nullable String url, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        Logger.error(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onRenderFailed", String.valueOf(url), String.valueOf(type), String.valueOf(errorMsg));
    }

    public final void logExecuteSuccess(@Nullable String url) {
        Logger.info(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onExecuteSuccess", String.valueOf(url));
    }

    public final void logExecuteFailed(@Nullable String url, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        Logger.error(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onExecuteFailed", String.valueOf(url), String.valueOf(type), String.valueOf(errorMsg));
    }

    public final void logScriptException(@Nullable String url, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        Logger.error(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onScriptException", String.valueOf(url), String.valueOf(type), String.valueOf(errorMsg));
    }

    public final void logEngineException(@Nullable String url, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        Logger.error(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onEngineException", String.valueOf(url), String.valueOf(type), String.valueOf(errorMsg));
    }

    public final void logDestroyed(@Nullable String url) {
        Logger.info(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "onDestroyed", String.valueOf(url));
    }
}
