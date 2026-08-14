package com.tmall.campus.user.intercepter;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.tmall.campus.route.LocalUrls;
import com.tmall.campus.user.UserCenter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StudentAuthInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/user/intercepter/StudentAuthInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "checkStudentAuth", "", "request", "Lcom/didi/drouter/router/Request;", "handle", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nStudentAuthInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudentAuthInterceptor.kt\ncom/tmall/campus/user/intercepter/StudentAuthInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class StudentAuthInterceptor implements IRouterInterceptor {
    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(request, "request");
        Context context = request.getContext();
        Unit unit = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String string = request.extra.getString("url");
        if (string == null || (queryParameter = Uri.parse(string).getQueryParameter("studentAuthRequired")) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter), Boolean.TRUE)) {
            request.getInterceptor().onContinue();
            return;
        }
        if (activity != null) {
            checkStudentAuth(request);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            request.getInterceptor().onInterrupt();
        }
    }

    public final void checkStudentAuth(Request request) {
        if (UserCenter.INSTANCE.isStudentAuthSuccess()) {
            request.getInterceptor().onContinue();
            return;
        }
        String studentAuthUrl = LocalUrls.INSTANCE.getStudentAuthUrl();
        request.setRedirect("/web/open");
        request.putExtra("url", studentAuthUrl);
        request.getInterceptor().onContinue();
    }
}
