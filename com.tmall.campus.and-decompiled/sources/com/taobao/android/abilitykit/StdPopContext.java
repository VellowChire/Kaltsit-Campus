package com.taobao.android.abilitykit;

import android.content.Intent;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StdPopContext.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class StdPopContext extends AKUIAbilityRuntimeContext {

    @Nullable
    private WeakReference<Object> fromContainer;

    @Nullable
    private Intent originIntent;

    @Nullable
    private Integer requestCode;

    @Nullable
    public final WeakReference<Object> getFromContainer() {
        return this.fromContainer;
    }

    public final void setFromContainer(@Nullable WeakReference<Object> weakReference) {
        this.fromContainer = weakReference;
    }

    @Nullable
    public final Intent getOriginIntent() {
        return this.originIntent;
    }

    public final void setOriginIntent(@Nullable Intent intent) {
        this.originIntent = intent;
    }

    @Nullable
    public final Integer getRequestCode() {
        return this.requestCode;
    }

    public final void setRequestCode(@Nullable Integer num) {
        this.requestCode = num;
    }
}
