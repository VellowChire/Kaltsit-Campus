package com.tmall.campus.user.intercepter;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TBBindInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/TBBindInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "checkTaoBaoBind", "", "request", "Lcom/didi/drouter/router/Request;", "handle", "showBindTipDialog", "toBindTaoBao", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTBBindInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TBBindInterceptor.kt\ncom/tmall/campus/user/intercepter/TBBindInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
public final class TBBindInterceptor implements IRouterInterceptor {
    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(request, "request");
        Context context = request.getContext();
        Unit unit = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String string = request.extra.getString("url");
        if (string == null || (queryParameter = Uri.parse(string).getQueryParameter("taobaoIdRequired")) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter), Boolean.TRUE)) {
            request.getInterceptor().onContinue();
            return;
        }
        if (activity != null) {
            checkTaoBaoBind(request);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            request.getInterceptor().onInterrupt();
        }
    }

    public final void checkTaoBaoBind(Request request) {
        UserInfo value = UserCenter.INSTANCE.getUserLiveData().getValue();
        if ((value != null ? value.getTaobaoInfo() : null) == null) {
            showBindTipDialog(request);
        } else {
            request.getInterceptor().onContinue();
        }
    }

    public final void showBindTipDialog(final Request request) {
        FragmentManager supportFragmentManager;
        Context context = request.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        NormalConfirmDialog.Companion companion = NormalConfirmDialog.INSTANCE;
        String string = activity.getResources().getString(R$string.user_bind_taobao_title);
        String string2 = activity.getResources().getString(R$string.user_bind_taobao_content);
        String string3 = activity.getResources().getString(R$string.user_to_bind);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        ConfirmDialog onDismissListener = companion.newInstance(string, string2, string3, activity.getResources().getString(R$string.user_cancel)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.user.intercepter.TBBindInterceptor$showBindTipDialog$dialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    this.this$0.toBindTaoBao(request);
                }
            }
        });
        Context context2 = request.getContext();
        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
            return;
        }
        onDismissListener.show(supportFragmentManager, "bind");
    }

    public final void toBindTaoBao(final Request request) {
        Context context = request.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        UserCenter.INSTANCE.bindTaoBao((Activity) context, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.user.intercepter.TBBindInterceptor.toBindTaoBao.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, String str) {
                invoke(num.intValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, @Nullable String str) {
                if (i == 0) {
                    request.getInterceptor().onContinue();
                } else if (i == 1403 || i == 10004) {
                    request.getInterceptor().onInterrupt();
                } else {
                    request.getInterceptor().onInterrupt();
                }
            }
        });
    }
}
