package com.tmall.campus.user.ucc;

import android.app.Activity;
import android.content.Context;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.callback.InitResultCallback;
import com.ali.user.open.core.callback.MemberCallback;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.config.Environment;
import com.ali.user.open.mtop.UccRemoteLogin;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccDataProvider;
import com.ali.user.open.ucc.UccService;
import com.amap.api.services.core.AMapException;
import com.taobao.android.sns4android.SNSAuth;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICallback;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserLogger;
import com.tmall.campus.user.UserTracker;
import com.tmall.campus.user.biz.UserApiManager;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ToastUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: UCCApiManger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b%\u0010\u0013J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072$\b\u0002\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tj\u0004\u0018\u0001`\f¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072$\b\u0002\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R6\u0010#\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tj\u0004\u0018\u0001`\f0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/user/ucc/UCCApiManger;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "init", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "Lkotlin/Function2;", "", "", "Lcom/tmall/campus/user/ucc/PlatformBindCallback;", "callback", "bindTaoBao", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;)V", "trustLogin$campus_user_release", ApiConstants.ApiField.TRUST_LOGIN, "tbLogout", "()V", "", "isTrustTBLogin", "()Z", "Lcom/ali/user/open/core/config/Environment;", "getEnv", "()Lcom/ali/user/open/core/config/Environment;", "code", "message", "callbackTrustLoginResult", "(ILjava/lang/String;)V", "Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "trustLoginLock", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/Vector;", "trustLoginCallbacks", "Ljava/util/Vector;", "<init>", "UCCDataProvider", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nUCCApiManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UCCApiManger.kt\ncom/tmall/campus/user/ucc/UCCApiManger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n1#2:170\n1855#3,2:171\n*S KotlinDebug\n*F\n+ 1 UCCApiManger.kt\ncom/tmall/campus/user/ucc/UCCApiManger\n*L\n131#1:171,2\n*E\n"})
public final class UCCApiManger {
    public static volatile boolean isTrustTBLogin;

    @NotNull
    public static final UCCApiManger INSTANCE = new UCCApiManger();

    @NotNull
    public static final AtomicBoolean trustLoginLock = new AtomicBoolean(false);

    @NotNull
    public static final Vector<Function2<Integer, String, Unit>> trustLoginCallbacks = new Vector<>();

    public final Environment getEnv() {
        int env = AppInfo.INSTANCE.getEnv();
        Environment environment = Environment.PRE;
        return env == environment.ordinal() ? environment : Environment.ONLINE;
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AliMemberSDK.setEnvironment(getEnv());
        ConfigManager.setAppKeyIndex(0, 2);
        ConfigManager.getInstance().setRegisterSidToMtopDefault(false);
        UccRemoteLogin.getUccLoginImplWithSite("taobao");
        AliMemberSDK.init(context, "tmall_campus", new InitResultCallback() { // from class: com.tmall.campus.user.ucc.UCCApiManger.init.1
            @Override // com.ali.user.open.core.callback.InitResultCallback
            public void onSuccess() {
                ((UccService) AliMemberSDK.getService(UccService.class)).setUccDataProvider(new UCCDataProvider());
                SNSAuth.init(SNSPlatform.PLATFORM_TAOBAO, "", "", "");
                UserLogger.INSTANCE.m78665d("ucc sdk init success");
            }

            @Override // com.ali.user.open.core.callback.FailureCallback
            public void onFailure(int code, @Nullable String message) {
                UserLogger.INSTANCE.m78665d("ucc sdk init failed, code: " + code + ", message: " + message);
            }
        });
        UserLogger.INSTANCE.m78665d("ucc sdk init started");
    }

    public final void bindTaoBao(@NotNull final Activity activity, @Nullable Function2<? super Integer, ? super String, Unit> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        UserTracker.INSTANCE.reportBind(AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, true, new String[0]);
        trustLoginCallbacks.add(callback);
        if (!trustLoginLock.compareAndSet(false, true)) {
            UserLogger.INSTANCE.m78665d("trust login is processing...abort");
            return;
        }
        UccService uccService = (UccService) AliMemberSDK.getService(UccService.class);
        if (uccService != null) {
            uccService.bind(activity, "taobao", new UccCallback() { // from class: com.tmall.campus.user.ucc.UCCApiManger.bindTaoBao.2
                @Override // com.ali.user.open.ucc.UccCallback
                public void onSuccess(@Nullable String p0, @Nullable Map<Object, Object> p1) {
                    UCCApiManger.isTrustTBLogin = true;
                    UCCApiManger.INSTANCE.callbackTrustLoginResult(0, "success");
                    UserLogger.INSTANCE.m78665d("taobao bind success");
                    UserTracker.INSTANCE.reportBind(AMapException.CODE_AMAP_SERVICE_ILLEGAL_REQUEST, true, new String[0]);
                    UserApiManager.INSTANCE.updateUserInfo();
                }

                @Override // com.ali.user.open.ucc.UccCallback
                public void onFail(@Nullable String site, int errorCode, @Nullable String errorMsg) {
                    UCCApiManger.isTrustTBLogin = false;
                    UCCApiManger.INSTANCE.callbackTrustLoginResult(errorCode, errorMsg);
                    UserLogger.INSTANCE.m78665d("taobao bind failed, site: " + site + ", errorCode: " + errorCode + ", errorMsg: " + errorMsg);
                    if (errorCode != 10004 && errorCode != 1403) {
                        String string = (errorMsg == null || errorMsg.length() == 0) ? activity.getResources().getString(R$string.user_bind_taobao_error_toast) : errorMsg;
                        Intrinsics.checkNotNull(string);
                        ToastUtils.showToast$default(string, 0, 2, null);
                    }
                    UserTracker.INSTANCE.reportBind(AMapException.CODE_AMAP_SERVICE_UNKNOWN_ERROR, false, String.valueOf(errorCode), String.valueOf(errorMsg));
                }
            });
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            callbackTrustLoginResult(-999, "unknown error");
        }
    }

    public final void trustLogin$campus_user_release(@NotNull Activity activity, @Nullable Function2<? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        trustLoginCallbacks.add(callback);
        if (!trustLoginLock.compareAndSet(false, true)) {
            UserLogger.INSTANCE.m78665d("trust login processing...abort");
        } else {
            UserTracker.INSTANCE.reportLogin(1007, new String[0]);
            ((UccService) AliMemberSDK.getService(UccService.class)).trustLogin(activity, "taobao", new UccCallback() { // from class: com.tmall.campus.user.ucc.UCCApiManger$trustLogin$2
                @Override // com.ali.user.open.ucc.UccCallback
                public void onSuccess(@Nullable String p0, @Nullable Map<Object, Object> p1) {
                    UCCApiManger.isTrustTBLogin = true;
                    UCCApiManger.INSTANCE.callbackTrustLoginResult(0, "success");
                    UserTracker.INSTANCE.reportLogin(1008, new String[0]);
                    UserLogger.INSTANCE.m78665d("taobao trust login success");
                }

                @Override // com.ali.user.open.ucc.UccCallback
                public void onFail(@Nullable String site, int errorCode, @Nullable String errorMsg) {
                    UCCApiManger.isTrustTBLogin = false;
                    UCCApiManger.INSTANCE.callbackTrustLoginResult(errorCode, errorMsg);
                    UserTracker.INSTANCE.reportLogin(1009, errorCode + ", " + errorMsg);
                    UserLogger.INSTANCE.m78665d("taobao trust login failed, site: " + site + ", errorCode: " + errorCode + ", errorMsg: " + errorMsg);
                }
            });
        }
    }

    public final void callbackTrustLoginResult(int code, String message) {
        Iterator<T> it = trustLoginCallbacks.iterator();
        while (it.hasNext()) {
            Function2 function2 = (Function2) it.next();
            if (function2 != null) {
                function2.mo86887invoke(Integer.valueOf(code), message);
            }
        }
        trustLoginCallbacks.clear();
        trustLoginLock.compareAndSet(true, false);
    }

    public final void tbLogout() {
        ((UccService) AliMemberSDK.getService(UccService.class)).logout(AppInfo.getAppContext(), "taobao");
        isTrustTBLogin = false;
    }

    /* JADX INFO: compiled from: UCCApiManger.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/user/ucc/UCCApiManger$UCCDataProvider;", "Lcom/ali/user/open/ucc/UccDataProvider;", "()V", "getUserToken", "", "site", "", "callback", "Lcom/ali/user/open/core/callback/MemberCallback;", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class UCCDataProvider implements UccDataProvider {
        @Override // com.ali.user.open.ucc.UccDataProvider
        public void getUserToken(@Nullable String site, @NotNull final MemberCallback<String> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((UCCTokenService) APICenter.get().create(UCCTokenService.class)).getUccToken().enqueue(new APICallback<JSONObject>() { // from class: com.tmall.campus.user.ucc.UCCApiManger$UCCDataProvider$getUserToken$1
                @Override // com.tmall.campus.apicenter.APICallback
                public void onResponse(@NotNull APICall<JSONObject> call, @NotNull APIResponse<JSONObject> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if ((response.isSuccessful() ? response : null) == null) {
                        callback.onFailure(1002, "request failed!");
                        return;
                    }
                    try {
                        JSONObject jSONObjectBody = response.body();
                        String string = jSONObjectBody != null ? jSONObjectBody.getString("linkToken") : null;
                        if (string != null && string.length() != 0) {
                            callback.onSuccess(string);
                            return;
                        }
                        callback.onFailure(1001, "empty token!");
                    } catch (Exception e) {
                        callback.onFailure(1001, e.getMessage());
                    }
                }

                @Override // com.tmall.campus.apicenter.APICallback
                public void onFailure(@Nullable APICall<JSONObject> call, @Nullable Throwable t) {
                    callback.onFailure(1002, t != null ? t.getMessage() : null);
                }
            });
        }
    }

    public final boolean isTrustTBLogin() {
        return isTrustTBLogin;
    }
}
