package com.tmall.campus.bizwebview.interceptor;

import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseUrlInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/interceptor/BaseUrlInterceptor;", "T", "Lcom/tmall/campus/bizwebview/interceptor/IUrlInterceptor;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "init", "()V", "", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfigKey", "()Ljava/lang/String;", "parseConfigData", "(Ljava/lang/String;)Ljava/lang/Object;", "configInfo", "Ljava/lang/Object;", "getConfigInfo", "()Ljava/lang/Object;", "setConfigInfo", "(Ljava/lang/Object;)V", "<init>", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public abstract class BaseUrlInterceptor<T> implements IUrlInterceptor, IConfigListener {

    @Nullable
    public T configInfo;

    @Nullable
    public String getConfigKey() {
        return null;
    }

    @Nullable
    public T parseConfigData(@Nullable String config) {
        return null;
    }

    @Nullable
    public final T getConfigInfo() {
        return this.configInfo;
    }

    @Override // com.tmall.campus.bizwebview.interceptor.IUrlInterceptor
    public void init() {
        String configKey = getConfigKey();
        if (configKey == null || configKey.length() == 0) {
            return;
        }
        this.configInfo = parseConfigData(ConfigUtils.readStringConfig(configKey, ""));
        Configuration.INSTANCE.observe(configKey, this);
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        String configKey = getConfigKey();
        if (configKey != null && Intrinsics.areEqual(config, configKey)) {
            this.configInfo = parseConfigData(value);
        }
    }
}
