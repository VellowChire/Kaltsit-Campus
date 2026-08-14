package com.tmall.campus.user;

import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.user.biz.UserApiManager;
import com.tmall.campus.user.preference.CommonPreferences;
import com.tmall.campus.user.preference.UserPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AutoLoginAfterProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0001j\u0002`\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/user/AutoLoginAfterProcessor;", "Lkotlin/Function2;", "Lcom/taobao/login4android/broadcast/LoginAction;", "", "", "Lcom/tmall/campus/user/LoginGlobalHandler;", "()V", "invoke", "action", "isAutoLogin", "loadCommonPreference", "loadUserPreference", "onAutoLoginSuccess", "setup", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AutoLoginAfterProcessor implements Function2<LoginAction, Boolean, Unit> {

    @NotNull
    public static final AutoLoginAfterProcessor INSTANCE = new AutoLoginAfterProcessor();

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
        invoke(loginAction, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void setup() {
        LoginManager.INSTANCE.registerGlobalHandler(this);
    }

    public void invoke(@NotNull LoginAction action, boolean isAutoLogin) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == LoginAction.NOTIFY_LOGIN_SUCCESS && isAutoLogin) {
            onAutoLoginSuccess();
        }
    }

    public final void onAutoLoginSuccess() {
        UserApiManager.INSTANCE.updateUserInfo();
        loadUserPreference();
        loadCommonPreference();
    }

    public final void loadUserPreference() {
        UserPreferences.INSTANCE.loadUserPreference();
    }

    public final void loadCommonPreference() {
        CommonPreferences.loadCommonPreference$default(CommonPreferences.INSTANCE, null, 1, null);
    }
}
