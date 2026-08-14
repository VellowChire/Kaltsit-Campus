package com.taobao.android.tbabilitykit.pop;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomContext.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class CustomContext extends ContextWrapper {

    @Nullable
    private Context parentBase;

    public CustomContext(@Nullable Context context) {
        super(context);
    }

    @Nullable
    public final Context getParentBase() {
        return this.parentBase;
    }

    public final void setParentBase(@Nullable Context context) {
        this.parentBase = context;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean bindService(@Nullable Intent intent, @NotNull ServiceConnection conn, int i) {
        Intrinsics.checkNotNullParameter(conn, "conn");
        Context context = this.parentBase;
        return context != null ? context.bindService(intent, conn, i) : super.bindService(intent, conn, i);
    }
}
