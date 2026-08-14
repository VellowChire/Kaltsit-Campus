package com.tmall.campus.p1490dx.impl;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.taobao.android.abilityidl.ability.AbsAlertAbility;
import com.taobao.android.abilityidl.ability.AlertConfirmInfo;
import com.taobao.android.abilityidl.ability.AlertParams;
import com.taobao.android.abilityidl.ability.IAlertEvents;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AlertAbility.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/dx/impl/AlertAbility;", "Lcom/taobao/android/abilityidl/ability/AbsAlertAbility;", "()V", "show", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "Lcom/taobao/android/abilityidl/ability/AlertParams;", "callback", "Lcom/taobao/android/abilityidl/ability/IAlertEvents;", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AlertAbility extends AbsAlertAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsAlertAbility
    public void show(@NotNull IAbilityContext context, @NotNull AlertParams params, @NotNull final IAlertEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context2 = context.getAbilityEnv().getContext();
        if (context2 == null) {
            callback.onError(new ErrorResult("500", "env.getContext is null", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        if (!(context2 instanceof AppCompatActivity)) {
            callback.onError(new ErrorResult("500", "env.getContext is invalid", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        NormalConfirmDialog.Companion companion = NormalConfirmDialog.INSTANCE;
        String str = params.title;
        String str2 = params.content;
        String string = params.confirmButtonText;
        if (string == null) {
            string = Resource.getString(R$string.dialog_confirm);
        }
        Intrinsics.checkNotNull(string);
        String string2 = params.cancelButtonText;
        if (string2 == null) {
            string2 = Resource.getString(R$string.dialog_cancel);
        }
        NormalConfirmDialog normalConfirmDialogNewInstance = companion.newInstance(str, str2, string, string2);
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.dx.impl.AlertAbility.show.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                AlertConfirmInfo alertConfirmInfo = new AlertConfirmInfo();
                alertConfirmInfo.confirm = Boolean.valueOf(z);
                if (z) {
                    callback.onConfirm(alertConfirmInfo);
                } else {
                    callback.onCancel(alertConfirmInfo);
                }
            }
        });
        FragmentManager supportFragmentManager = ((AppCompatActivity) context2).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }
}
