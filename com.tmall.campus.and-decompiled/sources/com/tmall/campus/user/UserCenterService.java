package com.tmall.campus.user;

import android.app.Activity;
import android.content.Context;
import com.didi.drouter.annotation.Service;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.user.biz.UserDataSpace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserCenterService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {IUserCenter.class})
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010\u0010J\n\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016J\u000e\u0010\u0012\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fH\u0016J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\fH\u0016J\u000e\u0010\u0018\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010\u0010¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/user/UserCenterService;", "Lcom/tmall/campus/route/IUserCenter;", "()V", "bindTaoBao", "", "activity", "Landroid/app/Activity;", "listener", "Lkotlin/Function1;", "", "checkBindTaoBao", "getDefaultAvatar", "", "getDefaultNickName", "getLastMobileNetSwitch", "getUID", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUIDSync", "isLogin", "isQRLoginUrl", "url", "qrLogin", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "startLogin", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UserCenterService implements IUserCenter {
    @Override // com.tmall.campus.route.IUserCenter
    @Nullable
    public Object isLogin(@NotNull Continuation<? super Boolean> continuation) {
        return UserCenter.INSTANCE.isLogin(continuation);
    }

    @Override // com.tmall.campus.route.IUserCenter
    @Nullable
    public Object startLogin(@NotNull Continuation<? super Unit> continuation) {
        Object objStartLogin = UserCenter.INSTANCE.startLogin(continuation);
        return objStartLogin == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartLogin : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.route.IUserCenter
    @Nullable
    public Object getUID(@NotNull Continuation<? super String> continuation) {
        return UserCenter.INSTANCE.getUID(continuation);
    }

    @Override // com.tmall.campus.route.IUserCenter
    @Nullable
    public String getUIDSync() {
        return UserCenter.INSTANCE.getUIDSync();
    }

    @Override // com.tmall.campus.route.IUserCenter
    @NotNull
    public String getDefaultAvatar() {
        return UserCenter.INSTANCE.getDefaultAvatar();
    }

    @Override // com.tmall.campus.route.IUserCenter
    @NotNull
    public String getDefaultNickName() {
        return UserCenter.INSTANCE.getDefaultNick();
    }

    @Override // com.tmall.campus.route.IUserCenter
    public boolean isQRLoginUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return UserCenter.INSTANCE.isQRLoginUrl(url);
    }

    @Override // com.tmall.campus.route.IUserCenter
    public void qrLogin(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        UserCenter.INSTANCE.qrLogin(context, url);
    }

    @Override // com.tmall.campus.route.IUserCenter
    public boolean checkBindTaoBao() {
        return UserCenter.INSTANCE.checkBindTaoBao();
    }

    @Override // com.tmall.campus.route.IUserCenter
    public void bindTaoBao(@NotNull Activity activity, @Nullable final Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UserCenter.INSTANCE.bindTaoBao(activity, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.user.UserCenterService.bindTaoBao.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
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
                boolean z = i == 0;
                Function1<Boolean, Unit> function1 = listener;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z));
                }
            }
        });
    }

    @Override // com.tmall.campus.route.IUserCenter
    public boolean getLastMobileNetSwitch() {
        return UserDataSpace.INSTANCE.getLastMobileNetSwitch();
    }
}
