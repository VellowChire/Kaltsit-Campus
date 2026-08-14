package com.taobao.themis.kernel.adapter;

import android.content.Context;
import com.alibaba.ut.abtest.VariationSet;
import com.taobao.themis.kernel.basic.DefaultAdapterImpl;
import com.taobao.themis.kernel.basic.TMSAdapter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IABTestAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@DefaultAdapterImpl("com.taobao.themis.inside.adapter.ABTestAdapter")
public interface IABTestAdapter extends TMSAdapter {
    @Nullable
    VariationSet getExperimentByModule(@NotNull String str, @NotNull String str2);

    @Nullable
    VariationSet getExperimentBySwitch(@NotNull Context context, @NotNull String str);

    boolean isFeatureOpened(@NotNull Context context, @NotNull String str);
}
