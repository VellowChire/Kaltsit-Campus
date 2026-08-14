package com.taobao.themis.kernel.runtime;

import android.content.Intent;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSBaseRender.kt */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TMSBaseRender implements TMSRenderProtocol {

    @JvmField
    public volatile boolean isDestroyed;

    @JvmField
    @NotNull
    public final TMSInstance mInstance;

    @JvmField
    @NotNull
    public final ITMSPage mPage;

    @JvmField
    @NotNull
    public final TMSRenderListener mRenderListener;

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onPause() {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onResume() {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onStart() {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onStop() {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onViewAppear() {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onViewDisappear() {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void reload(@Nullable TMSRenderOptions tMSRenderOptions) {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void render() {
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void updateEnv(@Nullable String str, @Nullable Object obj) {
    }

    public TMSBaseRender(@NotNull ITMSPage mPage, @NotNull TMSRenderListener mRenderListener) {
        Intrinsics.checkNotNullParameter(mPage, "mPage");
        Intrinsics.checkNotNullParameter(mRenderListener, "mRenderListener");
        this.mPage = mPage;
        this.mRenderListener = mRenderListener;
        this.mInstance = mPage.getInstance();
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void destroy() {
        this.isDestroyed = true;
    }
}
