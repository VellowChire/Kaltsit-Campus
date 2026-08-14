package com.tmall.campus.community.post;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.tmall.campus.community.CommunityUserUtils;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.GuideAuthenticationBottomDialog;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.CertificationResult;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocalStudentAuthInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/post/LocalStudentAuthInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "handle", "", "request", "Lcom/didi/drouter/router/Request;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LocalStudentAuthInterceptor implements IRouterInterceptor {
    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context context = request.getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        UserCenter userCenter = UserCenter.INSTANCE;
        String studentAuthStatus = userCenter.getStudentAuthStatus();
        if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.NOT_AUTHENTICATE.getValue()) || Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTHENTICATE_FAILED.getValue()) || Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTH_EXPIRE.getValue())) {
            if (fragmentActivity == null) {
                request.getInterceptor().onInterrupt();
                return;
            }
            CertificationResult value = userCenter.getCommunityUserAuthInfo().getValue();
            if (CommunityUserUtils.INSTANCE.isInNewStudentAuthWay() && value != null) {
                CommunityUtils.INSTANCE.showStudentAuthDialog(value, fragmentActivity);
            } else {
                GuideAuthenticationBottomDialog guideAuthenticationBottomDialogNewInstance = GuideAuthenticationBottomDialog.INSTANCE.newInstance(Resource.getString(R$string.guided_authentication_title));
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                guideAuthenticationBottomDialogNewInstance.show(supportFragmentManager, (String) null);
            }
            request.getInterceptor().onInterrupt();
            return;
        }
        if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.UNDER_REVIEW.getValue())) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.community.R$string.authenticate_under_review), 0, 2, null);
            request.getInterceptor().onInterrupt();
            return;
        }
        if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTHENTICATED.getValue())) {
            String studentCampus = userCenter.getStudentCampus();
            if (studentCampus != null && !StringsKt__StringsJVMKt.isBlank(studentCampus)) {
                request.getInterceptor().onContinue();
            } else if (fragmentActivity == null) {
                request.getInterceptor().onInterrupt();
            } else {
                CommunityUserUtils.INSTANCE.showAuthExpiredDialog(fragmentActivity);
                request.getInterceptor().onInterrupt();
            }
        }
    }
}
