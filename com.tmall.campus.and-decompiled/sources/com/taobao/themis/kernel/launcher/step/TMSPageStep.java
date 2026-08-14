package com.taobao.themis.kernel.launcher.step;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSPageStep.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSPageStep extends TMSBasePageStep {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSPageStep(@NotNull TMSInstance instance, @NotNull TMSBaseLauncher launcher) {
        super(instance, launcher);
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    @NotNull
    public String getName() {
        return "TMSPageStep";
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBasePageStep
    @Nullable
    public ITMSPage generateHomePage() {
        ITMSPageFactory pageFactory = this.mInstance.getPageFactory();
        Intrinsics.checkNotNullExpressionValue(pageFactory, "mInstance.pageFactory");
        String url = this.mInstance.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "mInstance.url");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isHomePage", Boolean.TRUE);
        Unit unit = Unit.INSTANCE;
        ITMSPage iTMSPageCreatePageByUrl$default = ITMSPageFactory.DefaultImpls.createPageByUrl$default(pageFactory, url, null, jSONObject, null, 8, null);
        this.mInstance.getPageManager().pushPage(iTMSPageCreatePageByUrl$default);
        return iTMSPageCreatePageByUrl$default;
    }
}
