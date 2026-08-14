package com.taobao.android.tbabilitykit.pop;

import android.app.Activity;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ActivityCtnUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface StdPopRunnable {
    @NotNull
    AKPopParams getPopParams();

    @NotNull
    IAKPopPresenter<?, ?> getPopPresenter();

    void run(@NotNull Activity activity);
}
