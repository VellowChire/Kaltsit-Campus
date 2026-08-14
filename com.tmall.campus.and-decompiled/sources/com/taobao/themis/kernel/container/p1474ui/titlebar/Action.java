package com.taobao.themis.kernel.container.p1474ui.titlebar;

import com.taobao.themis.kernel.container.Window;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Action.kt */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Action {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public int location;

    public void setStyle(@NotNull Window.Theme style) {
        Intrinsics.checkNotNullParameter(style, "style");
    }

    public final int getLocation() {
        return this.location;
    }

    /* JADX INFO: compiled from: Action.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
