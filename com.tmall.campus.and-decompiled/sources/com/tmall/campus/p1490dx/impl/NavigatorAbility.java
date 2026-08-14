package com.tmall.campus.p1490dx.impl;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.didi.drouter.api.DRouter;
import com.taobao.android.abilityidl.ability.AbsNavigatorAbility;
import com.taobao.android.abilityidl.ability.INavigatorActionEvents;
import com.taobao.android.abilityidl.ability.INavigatorOpenExternalURLEvents;
import com.taobao.android.abilityidl.ability.INavigatorSystemBackBlockListener;
import com.taobao.android.abilityidl.ability.NavigatorActionResult;
import com.taobao.android.abilityidl.ability.NavigatorCloseParams;
import com.taobao.android.abilityidl.ability.NavigatorFailureResult;
import com.taobao.android.abilityidl.ability.NavigatorOpenURLParams;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.route.INavigator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NavigatorAbility.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u0018\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u001aH\u0016J \u0010\u001b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u001dH\u0016R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/dx/impl/NavigatorAbility;", "Lcom/taobao/android/abilityidl/ability/AbsNavigatorAbility;", "()V", "navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", "close", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "Lcom/taobao/android/abilityidl/ability/NavigatorCloseParams;", "callback", "Lcom/taobao/android/abilityidl/ability/INavigatorActionEvents;", "openExternalURL", "Lcom/taobao/android/abilityidl/ability/NavigatorOpenURLParams;", "Lcom/taobao/android/abilityidl/ability/INavigatorOpenExternalURLEvents;", "openURL", XQRichTextView.E_OPEN_URL, "", "Landroid/content/Context;", "external", "removeSystemBackBlockListener", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", AtomString.ATOM_EXT_replace, "setSystemBackBlockListener", "Lcom/taobao/android/abilityidl/ability/INavigatorSystemBackBlockListener;", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNavigatorAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigatorAbility.kt\ncom/tmall/campus/dx/impl/NavigatorAbility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
public final class NavigatorAbility extends AbsNavigatorAbility {

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.dx.impl.NavigatorAbility$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    public final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavigatorAbility
    public void close(@NotNull IAbilityContext context, @NotNull NavigatorCloseParams params, @NotNull INavigatorActionEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (context2 == null) {
            callback.onError(new ErrorResult("500", "env.getContext is null", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        if (!(context2 instanceof Activity)) {
            callback.onError(new ErrorResult("500", "env.getContext is invalid", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        ((Activity) context2).finish();
        NavigatorActionResult navigatorActionResult = new NavigatorActionResult();
        navigatorActionResult.result = Boolean.TRUE;
        callback.onResult(navigatorActionResult);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavigatorAbility
    public void openExternalURL(@NotNull IAbilityContext context, @NotNull NavigatorOpenURLParams params, @NotNull INavigatorOpenExternalURLEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (context2 == null) {
            callback.onError(new ErrorResult("500", "env.getContext is null", (Map) null, 4, (DefaultConstructorMarker) null));
        } else {
            if (openUrl(params, context2, true)) {
                callback.onSuccess();
                return;
            }
            NavigatorFailureResult navigatorFailureResult = new NavigatorFailureResult();
            navigatorFailureResult.errorMsg = "跳转失败";
            callback.onFailure(navigatorFailureResult);
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavigatorAbility
    public void openURL(@NotNull IAbilityContext context, @NotNull NavigatorOpenURLParams params, @NotNull INavigatorActionEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (context2 == null) {
            callback.onError(new ErrorResult("500", "env.getContext is null", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        NavigatorActionResult navigatorActionResult = new NavigatorActionResult();
        navigatorActionResult.result = Boolean.valueOf(openUrl(params, context2, false));
        callback.onResult(navigatorActionResult);
    }

    public final boolean openUrl(NavigatorOpenURLParams params, Context context, boolean external) {
        try {
            INavigator navigator = getNavigator();
            if (navigator == null) {
                return true;
            }
            Uri uri = Uri.parse(params.url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            navigator.openPage(context, uri);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavigatorAbility
    public void removeSystemBackBlockListener(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onError(new ErrorResult("501", "not support", (Map) null, 4, (DefaultConstructorMarker) null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavigatorAbility
    public void replace(@NotNull IAbilityContext context, @NotNull NavigatorOpenURLParams params, @NotNull INavigatorActionEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (context2 == null) {
            callback.onError(new ErrorResult("500", "env.getContext is null", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        if (!(context2 instanceof Activity)) {
            callback.onError(new ErrorResult("500", "env.getContext is invalid", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        ((Activity) context2).finish();
        NavigatorActionResult navigatorActionResult = new NavigatorActionResult();
        navigatorActionResult.result = Boolean.valueOf(openUrl(params, context2, false));
        callback.onResult(navigatorActionResult);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavigatorAbility
    public void setSystemBackBlockListener(@NotNull IAbilityContext context, @NotNull INavigatorSystemBackBlockListener callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onError(new ErrorResult("501", "not support", (Map) null, 4, (DefaultConstructorMarker) null));
    }
}
