package com.alibaba.ability;

import com.alibaba.ability.base.AbsBaseAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ExecuteResult;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.abilityidl.IAbilityLifecycle;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbsAbilityWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, m86443d2 = {"Lcom/alibaba/ability/AbsAbilityWrapper;", "T", "Lcom/taobao/android/abilityidl/IAbilityLifecycle;", "Lcom/alibaba/ability/base/AbsBaseAbility;", "abilityImpl", "(Lcom/taobao/android/abilityidl/IAbilityLifecycle;)V", "getAbilityImpl", "()Lcom/taobao/android/abilityidl/IAbilityLifecycle;", "Lcom/taobao/android/abilityidl/IAbilityLifecycle;", MessageID.onDestroy, "", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public abstract class AbsAbilityWrapper<T extends IAbilityLifecycle> extends AbsBaseAbility {

    @NotNull
    private final T abilityImpl;

    @Override // com.alibaba.ability.IAbility
    @Nullable
    public abstract /* synthetic */ ExecuteResult execute(@NotNull String str, @NotNull IAbilityContext iAbilityContext, @NotNull Map map, @NotNull AbilityCallback abilityCallback);

    public AbsAbilityWrapper(@NotNull T abilityImpl) {
        Intrinsics.checkNotNullParameter(abilityImpl, "abilityImpl");
        this.abilityImpl = abilityImpl;
    }

    @NotNull
    public final T getAbilityImpl() {
        return this.abilityImpl;
    }

    @Override // com.alibaba.ability.base.AbsBaseAbility
    public void onDestroy() {
        super.onDestroy();
        this.abilityImpl.onDestroy();
    }
}
