package com.taobao.themis.ability.basic.prerender;

import android.taobao.windvane.export.prerender.IPrerenderAttachListener;
import android.taobao.windvane.export.prerender.TMSPrerenderService;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.view.View;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.ability.AbsClientPrerenderAbility;
import com.taobao.android.abilityidl.ability.ClientPrerenderPrerenderAttachDetail;
import com.taobao.android.abilityidl.ability.ClientPrerenderReportPrerenderStatusParams;
import com.taobao.android.abilityidl.ability.IClientPrerenderAddPrerenderAttachEvents;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSClientPrerenderAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/taobao/themis/ability/basic/prerender/TMSClientPrerenderAbility;", "Lcom/taobao/android/abilityidl/ability/AbsClientPrerenderAbility;", "()V", "addPrerenderAttachEventListener", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "callback", "Lcom/taobao/android/abilityidl/ability/IClientPrerenderAddPrerenderAttachEvents;", "removePrerenderAttachEventListener", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", "reportPrerenderStatus", "params", "Lcom/taobao/android/abilityidl/ability/ClientPrerenderReportPrerenderStatusParams;", "start", "themis_ability_basic_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSClientPrerenderAbility extends AbsClientPrerenderAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsClientPrerenderAbility
    public void addPrerenderAttachEventListener(@NotNull IAbilityContext context, @NotNull final IClientPrerenderAddPrerenderAttachEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        View invokeView = context.getInvokeView();
        if (invokeView instanceof WVUCWebView) {
            ((WVUCWebView) invokeView).getWebViewContext().addPrerenderAttachEventListener(new IPrerenderAttachListener() { // from class: com.taobao.themis.ability.basic.prerender.TMSClientPrerenderAbility.addPrerenderAttachEventListener.1
                @Override // android.taobao.windvane.export.prerender.IPrerenderAttachListener
                public void onAttach(@Nullable String url) {
                    ClientPrerenderPrerenderAttachDetail clientPrerenderPrerenderAttachDetail = new ClientPrerenderPrerenderAttachDetail();
                    if (url != null) {
                        clientPrerenderPrerenderAttachDetail.url = url;
                        callback.onPrerenderAttach(clientPrerenderPrerenderAttachDetail);
                    }
                }
            });
        } else {
            callback.onError(ErrorResult.StandardError.paramsInvalid("failed to addPrerenderAttachEventListener"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsClientPrerenderAbility
    public void removePrerenderAttachEventListener(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        View invokeView = context.getInvokeView();
        if (invokeView instanceof WVUCWebView) {
            ((WVUCWebView) invokeView).getWebViewContext().removePrerenderAttachEventListener();
        } else {
            callback.onError(ErrorResult.StandardError.paramsInvalid("failed to removePrerenderAttachEventListener"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsClientPrerenderAbility
    public void reportPrerenderStatus(@NotNull IAbilityContext context, @NotNull ClientPrerenderReportPrerenderStatusParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        View invokeView = context.getInvokeView();
        if ((invokeView instanceof WVUCWebView) && params.success) {
            ((WVUCWebView) invokeView).getWebViewContext().notifyPrerenderSuccess();
        } else {
            callback.onError(ErrorResult.StandardError.paramsInvalid("failed to reportPrerenderStatus"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsClientPrerenderAbility
    public void start(@NotNull IAbilityContext context, @NotNull final IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSPrerenderService.INSTANCE.start(new Function1<Boolean, Unit>() { // from class: com.taobao.themis.ability.basic.prerender.TMSClientPrerenderAbility.start.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    return;
                }
                callback.onError(ErrorResult.StandardError.paramsInvalid("start prerender failed"));
            }
        });
    }
}
