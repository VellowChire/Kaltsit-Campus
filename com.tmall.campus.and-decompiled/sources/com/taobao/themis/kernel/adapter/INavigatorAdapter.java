package com.taobao.themis.kernel.adapter;

import android.content.Context;
import android.os.Bundle;
import com.taobao.themis.kernel.basic.TMSAdapter;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: INavigatorAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface INavigatorAdapter extends TMSAdapter {
    boolean openURL(@NotNull Context context, @NotNull String str, @Nullable Bundle bundle, @Nullable Bundle bundle2, @Nullable Map<String, ? extends Object> map);
}
