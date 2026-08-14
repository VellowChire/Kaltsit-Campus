package com.taobao.themis.kernel.render_factory;

import com.taobao.themis.kernel.TMSInstance;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSBaseRenderFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TMSBaseRenderFactory implements ITMSRenderFactory {

    @NotNull
    private final TMSInstance mInstance;

    @Override // com.taobao.themis.kernel.render_factory.ITMSRenderFactory
    public void onDestroy() {
    }

    public TMSBaseRenderFactory(@NotNull TMSInstance mInstance) {
        Intrinsics.checkNotNullParameter(mInstance, "mInstance");
        this.mInstance = mInstance;
    }

    @NotNull
    public final TMSInstance getMInstance() {
        return this.mInstance;
    }
}
