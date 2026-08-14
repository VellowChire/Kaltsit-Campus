package com.tmall.campus.configcenter;

import com.taobao.android.weex_framework.event.MUSEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/configcenter/IConfig;", "", "", "key", MUSEvent.ON_LOAD, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/configcenter/IConfigListener;", "configListener", "", "observe", "(Ljava/lang/String;Lcom/tmall/campus/configcenter/IConfigListener;)V", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface IConfig {
    @Nullable
    String load(@NotNull String key) throws ConfigNotFoundException;

    void observe(@NotNull String key, @NotNull IConfigListener configListener);
}
