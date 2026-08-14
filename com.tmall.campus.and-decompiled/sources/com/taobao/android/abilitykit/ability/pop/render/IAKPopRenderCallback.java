package com.taobao.android.abilitykit.ability.pop.render;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.abilitykit.AKAbilityError;

/* JADX INFO: loaded from: classes6.dex */
public interface IAKPopRenderCallback {
    void onRenderFailed(@NonNull AKAbilityError aKAbilityError, @Nullable View view);

    void onRenderSuccess(@NonNull View view);
}
