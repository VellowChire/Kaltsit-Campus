package com.taobao.android.uilike.p1465dx;

import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRootView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IDxViewWrapperCallback.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface IDxViewWrapperCallback {

    /* JADX INFO: compiled from: IDxViewWrapperCallback.kt */
    public static final class DefaultImpls {
        public static void onCreateView(@NotNull IDxViewWrapperCallback iDxViewWrapperCallback, @NotNull DXRootView dxRootView) {
            Intrinsics.checkNotNullParameter(dxRootView, "dxRootView");
        }

        public static void onError(@NotNull IDxViewWrapperCallback iDxViewWrapperCallback, @NotNull String msg, @Nullable DXError dXError) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    void onCreateView(@NotNull DXRootView dXRootView);

    void onError(@NotNull String str, @Nullable DXError dXError);
}
