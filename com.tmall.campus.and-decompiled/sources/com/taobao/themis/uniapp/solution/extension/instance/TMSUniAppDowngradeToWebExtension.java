package com.taobao.themis.uniapp.solution.extension.instance;

import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.TMSBaseDowngradeToWebExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSUniAppDowngradeToWebExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/instance/TMSUniAppDowngradeToWebExtension;", "Lcom/taobao/themis/kernel/extension/instance/TMSBaseDowngradeToWebExtension;", "Lcom/taobao/themis/kernel/TMSInstance;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "getInstance", "()Lcom/taobao/themis/kernel/TMSInstance;", "<init>", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSUniAppDowngradeToWebExtension extends TMSBaseDowngradeToWebExtension {

    @NotNull
    public final TMSInstance instance;

    public TMSUniAppDowngradeToWebExtension(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.instance = instance;
    }
}
