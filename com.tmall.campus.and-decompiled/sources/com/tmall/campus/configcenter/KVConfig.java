package com.tmall.campus.configcenter;

import com.taobao.android.weex_framework.event.MUSEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: KVConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/configcenter/KVConfig;", "Lcom/tmall/campus/configcenter/IConfig;", "", "key", MUSEvent.ON_LOAD, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/configcenter/IConfigListener;", "configListener", "", "observe", "(Ljava/lang/String;Lcom/tmall/campus/configcenter/IConfigListener;)V", "<init>", "()V", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class KVConfig implements IConfig {
    @Override // com.tmall.campus.configcenter.IConfig
    public void observe(@NotNull String key, @NotNull IConfigListener configListener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configListener, "configListener");
    }

    @Override // com.tmall.campus.configcenter.IConfig
    @NotNull
    public String load(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) ConfigKV.INSTANCE.get(key, "");
    }
}
