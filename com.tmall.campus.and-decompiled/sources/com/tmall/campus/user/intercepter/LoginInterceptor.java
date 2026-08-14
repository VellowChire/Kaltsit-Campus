package com.tmall.campus.user.intercepter;

import android.net.Uri;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.taobao.login4android.Login;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.route.RouteTracker;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LoginInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/LoginInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "autoLogin", "", "request", "Lcom/didi/drouter/router/Request;", "handle", "Companion", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LoginInterceptor implements IRouterInterceptor {
    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) throws InterruptedException {
        String queryParameter;
        Intrinsics.checkNotNullParameter(request, "request");
        String string = request.extra.getString("url");
        if (string == null || (queryParameter = Uri.parse(string).getQueryParameter("loginRequired")) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter), Boolean.TRUE)) {
            boolean z = request.extra.getBoolean("loginRequired");
            String queryParameter2 = request.getUri().getQueryParameter("loginRequired");
            if ((queryParameter2 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter2), Boolean.TRUE)) || z) {
                autoLogin(request);
                return;
            } else {
                request.getInterceptor().onContinue();
                return;
            }
        }
        autoLogin(request);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tmall.campus.user.UserCallback, com.tmall.campus.user.intercepter.LoginInterceptor$autoLogin$callback$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void autoLogin(final Request request) throws InterruptedException {
        if (Login.checkSessionValid()) {
            request.getInterceptor().onContinue();
            return;
        }
        UserCenter userCenter = UserCenter.INSTANCE;
        userCenter.autoLoginSync();
        final ?? r1 = new UserCallback() { // from class: com.tmall.campus.user.intercepter.LoginInterceptor$autoLogin$callback$1
            @Override // com.tmall.campus.user.UserCallback
            public void callback(boolean result) {
                if (result) {
                    request.getInterceptor().onContinue();
                    return;
                }
                request.getInterceptor().onInterrupt();
                String path = request.getUri().getPath();
                if (path != null) {
                    RouteTracker.INSTANCE.report("LoginInterceptor", path);
                }
            }
        };
        userCenter.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.user.intercepter.LoginInterceptor.autoLogin.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                UserCenter.INSTANCE.unregisterUserUpdateHandler(r1);
            }
        });
        userCenter.registerUserUpdateHandler(r1);
    }
}
