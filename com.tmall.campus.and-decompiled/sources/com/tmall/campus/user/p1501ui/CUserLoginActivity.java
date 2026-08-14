package com.tmall.campus.user.p1501ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.ali.user.mobile.base.UIBaseConstants;
import com.ali.user.mobile.helper.ActivityUIHelper;
import com.ali.user.mobile.helper.IDialogHelper;
import com.ali.user.mobile.login.LoginApi;
import com.ali.user.mobile.login.p022ui.UserLoginActivity;
import com.ali.user.mobile.model.LoginParam;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1580ut.mini.UTAnalytics;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import com.taobao.login4android.Login;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.biz.UserApiManager;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.user.invite.UserInviter;
import com.tmall.campus.user.preference.UserPreferences;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CUserLoginActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0014J\b\u0010\f\u001a\u00020\u0006H\u0002J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0015J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\nH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/user/ui/CUserLoginActivity;", "Lcom/ali/user/mobile/login/ui/UserLoginActivity;", "()V", "dialogHelper", "Lcom/ali/user/mobile/helper/IDialogHelper;", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", DXAtomicFTData.FT_ACTION_FINISH, "", "finishWhenLoginSuccess", "getInviteSwitch", "hideKeyboard", "token", "Landroid/os/IBinder;", "isShouldHideKeyboard", "v", "Landroid/view/View;", "event", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onUserInfoUpdateFinish", "isServerUpdate", "processInviteCode", "Lcom/tmall/campus/user/biz/UserInfo;", "processToken", "setStatusBarMode", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CUserLoginActivity extends UserLoginActivity {
    public IDialogHelper dialogHelper;

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity, com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UTAnalytics.getInstance().getDefaultTracker().skipPage(this);
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C230241(null), 3, (Object) null);
        this.dialogHelper = new ActivityUIHelper(this);
        this.supportTaobaoOrAlipay = true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.ui.CUserLoginActivity$onCreate$1 */
    /* JADX INFO: compiled from: CUserLoginActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.ui.CUserLoginActivity$onCreate$1", m86453f = "CUserLoginActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C230241(Continuation<? super C230241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserApiManager.INSTANCE.clearUserCache();
            return Unit.INSTANCE;
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void setStatusBarMode() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity, com.ali.user.mobile.base.p020ui.BaseActivity
    public void finishWhenLoginSuccess() {
        IDialogHelper iDialogHelper = this.dialogHelper;
        if (iDialogHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogHelper");
            iDialogHelper = null;
        }
        iDialogHelper.showProgressDialog(this, getString(R$string.user_update_tooltips), true);
        UserApiManager userApiManager = UserApiManager.INSTANCE;
        userApiManager.registerCallback(new UserCallback() { // from class: com.tmall.campus.user.ui.CUserLoginActivity.finishWhenLoginSuccess.1
            @Override // com.tmall.campus.user.UserCallback
            public void callback(boolean result) {
                CUserLoginActivity.this.onUserInfoUpdateFinish(result);
            }
        });
        userApiManager.updateUserInfo();
        UserPreferences.INSTANCE.updateUserPreference();
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity, android.app.Activity
    public void finish() {
        IDialogHelper iDialogHelper = this.dialogHelper;
        if (iDialogHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogHelper");
            iDialogHelper = null;
        }
        iDialogHelper.dismissProgressDialog();
        super.finish();
    }

    public final void onUserInfoUpdateFinish(boolean isServerUpdate) {
        IDialogHelper iDialogHelper = null;
        if (isServerUpdate) {
            processInviteCode();
            super.finishWhenLoginSuccess();
        } else {
            String string = getString(R$string.user_update_fail_tooltip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
            Login.logout();
        }
        IDialogHelper iDialogHelper2 = this.dialogHelper;
        if (iDialogHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogHelper");
        } else {
            iDialogHelper = iDialogHelper2;
        }
        iDialogHelper.dismissProgressDialog();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (isShouldHideKeyboard(currentFocus, ev)) {
                if (currentFocus != null) {
                    currentFocus.clearFocus();
                }
                hideKeyboard(currentFocus != null ? currentFocus.getWindowToken() : null);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    private final boolean isShouldHideKeyboard(View v, MotionEvent event) {
        if (v == null || !(v instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        EditText editText = (EditText) v;
        editText.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int height = editText.getHeight() + i2;
        int width = editText.getWidth() + i;
        if (event != null) {
            return event.getRawX() <= ((float) i) || event.getRawX() >= ((float) width) || event.getRawY() <= ((float) i2) || event.getRawY() >= ((float) height);
        }
        return false;
    }

    private final void hideKeyboard(IBinder token) {
        if (token != null) {
            Object systemService = getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(token, 2);
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.UserLoginActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        processToken(intent);
    }

    public final void processToken(Intent intent) {
        String stringExtra = intent.getStringExtra(UIBaseConstants.IntentExtrasNamesConstants.PARAM_LOGIN_PARAM);
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        LoginApi.tokenLogin((LoginParam) JSON.parseObject(stringExtra, LoginParam.class), null, null, null);
    }

    public final UserInfo processInviteCode() {
        UserInfo value = UserApiManager.INSTANCE.getCurrentUserInfo().getValue();
        if (value == null) {
            return null;
        }
        if (value.getInvitationCode() != null || ActivityStack.INSTANCE.getTop() == null) {
            return value;
        }
        if (getInviteSwitch()) {
            UserInviter.INSTANCE.openInviteCodeBindPage(null);
        }
        Unit unit = Unit.INSTANCE;
        return value;
    }

    public final boolean getInviteSwitch() {
        return ConfigUtils.readBoolConfig("show_invite_code_after_login", true);
    }
}
