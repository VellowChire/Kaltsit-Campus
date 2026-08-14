package com.tmall.campus.user.intercepter;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserCenter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LocalTBBindInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/LocalTBBindInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "handle", "", "request", "Lcom/didi/drouter/router/Request;", "showBindTipDialog", "activity", "Landroidx/fragment/app/FragmentActivity;", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LocalTBBindInterceptor implements IRouterInterceptor {
    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context context = request.getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (UserCenter.INSTANCE.isBindTB()) {
            request.getInterceptor().onContinue();
        } else if (fragmentActivity == null) {
            request.getInterceptor().onInterrupt();
        } else {
            showBindTipDialog(fragmentActivity, request);
        }
    }

    public final void showBindTipDialog(final FragmentActivity activity, final Request request) {
        ConfirmDialog onDismissListener = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.user_bind_taobao_title), Resource.getString(R$string.user_bind_taobao_content), Resource.getString(R$string.user_to_bind), Resource.getString(R$string.user_cancel)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.user.intercepter.LocalTBBindInterceptor$showBindTipDialog$dialog$1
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
                    UserCenter userCenter = UserCenter.INSTANCE;
                    FragmentActivity fragmentActivity = activity;
                    final Request request2 = request;
                    userCenter.bindTaoBao(fragmentActivity, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.user.intercepter.LocalTBBindInterceptor$showBindTipDialog$dialog$1.1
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
                                request2.getInterceptor().onContinue();
                            } else {
                                request2.getInterceptor().onInterrupt();
                            }
                        }
                    });
                }
            }
        });
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDismissListener.show(supportFragmentManager, (String) null);
    }
}
