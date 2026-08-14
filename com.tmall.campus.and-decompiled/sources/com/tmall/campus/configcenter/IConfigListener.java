package com.tmall.campus.configcenter;

import com.taobao.android.weex_ability.page.WeexContainerFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IConfigListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/configcenter/IConfigListener;", "", "onConfigChanged", "", WeexContainerFragment.KEY_CONFIG, "", "value", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface IConfigListener {
    void onConfigChanged(@NotNull String config, @Nullable String value);
}
