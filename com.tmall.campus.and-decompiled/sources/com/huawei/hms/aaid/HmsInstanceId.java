package com.huawei.hms.aaid;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.AAIDResult;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.opendevice.AbstractC12679c;
import com.huawei.hms.opendevice.C12685i;
import com.huawei.hms.opendevice.C12687k;
import com.huawei.hms.opendevice.C12688l;
import com.huawei.hms.opendevice.C12691o;
import com.huawei.hms.opendevice.C12692p;
import com.huawei.hms.opendevice.C12693q;
import com.huawei.hms.opendevice.CallableC12686j;
import com.huawei.hms.support.log.HMSLog;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
public class HmsInstanceId {
    public static final String TAG = "HmsInstanceId";

    /* JADX INFO: renamed from: a */
    public Context f52905a;

    /* JADX INFO: renamed from: b */
    public PushPreferences f52906b;

    /* JADX INFO: renamed from: c */
    public HuaweiApi<Api.ApiOptions.NoOptions> f52907c;

    public HmsInstanceId(Context context) {
        this.f52905a = context.getApplicationContext();
        this.f52906b = new PushPreferences(context, "aaid");
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f52907c = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f52907c = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f52907c.setKitSdkVersion(50101300);
    }

    public static HmsInstanceId getInstance(Context context) {
        Preconditions.checkNotNull(context);
        AbstractC12679c.m57093d(context);
        return new HmsInstanceId(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m56194a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!C12692p.m57142c(this.f52905a)) {
            C12685i.m57107a(this.f52905a).removeKey("subjectId");
            return;
        }
        String string = C12685i.m57107a(this.f52905a).getString("subjectId");
        if (TextUtils.isEmpty(string)) {
            C12685i.m57107a(this.f52905a).saveString("subjectId", str);
            return;
        }
        if (string.contains(str)) {
            return;
        }
        C12685i.m57107a(this.f52905a).saveString("subjectId", string + SymbolExpUtil.SYMBOL_COMMA + str);
    }

    /* JADX INFO: renamed from: b */
    public final void m56195b() throws ApiException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw ErrorEnum.ERROR_MAIN_THREAD.toApiException();
        }
    }

    public void deleteAAID() throws ApiException {
        m56195b();
        try {
            if (this.f52906b.containsKey("aaid")) {
                this.f52906b.removeKey("aaid");
                this.f52906b.removeKey("creationTime");
                if (C12691o.m57138e(this.f52905a)) {
                    if (ProxyCenter.getProxy() != null) {
                        HMSLog.m57339i(TAG, "use proxy delete all token after delete AaId.");
                        ProxyCenter.getProxy().deleteAllToken(this.f52905a);
                        return;
                    }
                    DeleteTokenReq deleteTokenReqM57132b = C12691o.m57132b(this.f52905a);
                    deleteTokenReqM57132b.setDeleteType(1);
                    deleteTokenReqM57132b.setMultiSender(false);
                    m56193a(deleteTokenReqM57132b, 1);
                    BaseUtils.deleteAllTokenCache(this.f52905a);
                }
            }
        } catch (ApiException e) {
            throw e;
        } catch (Exception unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public void deleteToken(String str, String str2) throws ApiException {
        m56195b();
        m56192a();
        DeleteTokenReq deleteTokenReqM57129a = C12691o.m57129a(this.f52905a, str, str2);
        deleteTokenReqM57129a.setMultiSender(false);
        m56193a(deleteTokenReqM57129a, 1);
    }

    public Task<AAIDResult> getAAID() {
        try {
            return Tasks.callInBackground(new CallableC12686j(this.f52905a.getApplicationContext()));
        } catch (Exception unused) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.setException(ErrorEnum.ERROR_INTERNAL_ERROR.toApiException());
            return taskCompletionSource.getTask();
        }
    }

    public long getCreationTime() {
        try {
            if (!this.f52906b.containsKey("creationTime")) {
                getAAID();
            }
            return this.f52906b.getLong("creationTime");
        } catch (Exception unused) {
            return 0L;
        }
    }

    public String getId() {
        return C12691o.m57136c(this.f52905a);
    }

    @Deprecated
    public String getToken() {
        try {
            return getToken(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public String getToken(String str, String str2) throws ApiException {
        m56195b();
        m56192a();
        TokenReq tokenReqM57134b = C12691o.m57134b(this.f52905a, str, str2);
        tokenReqM57134b.setAaid(getId());
        tokenReqM57134b.setMultiSender(false);
        C12685i.m57107a(this.f52905a).saveString(this.f52905a.getPackageName(), "1");
        return m56191a(tokenReqM57134b, 1);
    }

    public void deleteToken(String str) throws ApiException {
        m56195b();
        m56192a();
        if (!TextUtils.isEmpty(str)) {
            String strM57137d = C12691o.m57137d(this.f52905a);
            if (!TextUtils.isEmpty(strM57137d)) {
                if (str.equals(strM57137d)) {
                    deleteToken(null, null);
                    return;
                }
                DeleteTokenReq deleteTokenReqM57128a = C12691o.m57128a(this.f52905a, str);
                deleteTokenReqM57128a.setMultiSender(true);
                m56193a(deleteTokenReqM57128a, 2);
                return;
            }
            throw ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
        }
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public String getToken(String str) throws ApiException {
        m56195b();
        m56192a();
        if (!TextUtils.isEmpty(str)) {
            String strM57137d = C12691o.m57137d(this.f52905a);
            if (!TextUtils.isEmpty(strM57137d)) {
                if (str.equals(strM57137d)) {
                    return getToken(null, null);
                }
                TokenReq tokenReqM57133b = C12691o.m57133b(this.f52905a, str);
                tokenReqM57133b.setAaid(getId());
                tokenReqM57133b.setMultiSender(true);
                return m56191a(tokenReqM57133b, 2);
            }
            throw ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException();
        }
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    /* JADX INFO: renamed from: a */
    public final String m56191a(TokenReq tokenReq, int i) throws ApiException {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m57339i(TAG, "use proxy get token, please check HmsMessageService.onNewToken receive result.");
            ProxyCenter.getProxy().getToken(this.f52905a, tokenReq.getSubjectId(), null);
            return null;
        }
        m56194a(tokenReq.getSubjectId());
        String strM57143a = C12693q.m57143a(this.f52905a, "push.gettoken");
        try {
            String str = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("getToken req :");
            sb.append(tokenReq.toString());
            HMSLog.m57334d(str, sb.toString());
            C12688l c12688l = new C12688l("push.gettoken", tokenReq, this.f52905a, strM57143a);
            c12688l.setApiLevel(i);
            return ((TokenResult) Tasks.await(this.f52907c.doWrite(c12688l))).getToken();
        } catch (Exception e) {
            if (e.getCause() instanceof ApiException) {
                ApiException apiException = (ApiException) e.getCause();
                C12693q.m57145a(this.f52905a, "push.gettoken", strM57143a, apiException.getStatusCode());
                throw apiException;
            }
            Context context = this.f52905a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            C12693q.m57146a(context, "push.gettoken", strM57143a, errorEnum);
            throw errorEnum.toApiException();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56193a(DeleteTokenReq deleteTokenReq, int i) throws ApiException {
        String subjectId = deleteTokenReq.getSubjectId();
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m57339i(TAG, "use proxy delete token");
            ProxyCenter.getProxy().deleteToken(this.f52905a, subjectId, null);
            return;
        }
        String strM57143a = C12693q.m57143a(this.f52905a, "push.deletetoken");
        try {
            String strM57111b = C12685i.m57107a(this.f52905a).m57111b(subjectId);
            if (!deleteTokenReq.isMultiSender() || (!TextUtils.isEmpty(strM57111b) && !strM57111b.equals(C12685i.m57107a(this.f52905a).m57111b(null)))) {
                deleteTokenReq.setToken(strM57111b);
                C12687k c12687k = new C12687k("push.deletetoken", deleteTokenReq, strM57143a);
                c12687k.setApiLevel(i);
                Tasks.await(this.f52907c.doWrite(c12687k));
                C12685i.m57107a(this.f52905a).m57113c(subjectId);
                return;
            }
            C12685i.m57107a(this.f52905a).removeKey(subjectId);
            HMSLog.m57339i(TAG, "The local subject token is null");
        } catch (Exception e) {
            if (e.getCause() instanceof ApiException) {
                ApiException apiException = (ApiException) e.getCause();
                C12693q.m57145a(this.f52905a, "push.deletetoken", strM57143a, apiException.getStatusCode());
                throw apiException;
            }
            Context context = this.f52905a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            C12693q.m57146a(context, "push.deletetoken", strM57143a, errorEnum);
            throw errorEnum.toApiException();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56192a() throws ApiException {
        if (BaseUtils.getProxyInit(this.f52905a) && ProxyCenter.getProxy() == null && !BaseUtils.isMainProc(this.f52905a)) {
            HMSLog.m57337e(TAG, "Operations in child processes are not supported.");
            throw ErrorEnum.ERROR_OPER_IN_CHILD_PROCESS.toApiException();
        }
    }
}
