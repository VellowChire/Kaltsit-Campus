package com.huawei.hms.aaid;

import android.app.Activity;
import android.content.Context;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.opendevice.C12688l;
import com.huawei.hms.opendevice.C12691o;
import com.huawei.hms.opendevice.C12693q;
import com.huawei.hms.support.log.HMSLog;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class HmsInstanceIdEx {
    public static final String TAG = "HmsInstanceIdEx";

    /* JADX INFO: renamed from: a */
    public Context f52908a;

    /* JADX INFO: renamed from: b */
    public PushPreferences f52909b;

    /* JADX INFO: renamed from: c */
    public HuaweiApi<Api.ApiOptions.NoOptions> f52910c;

    public HmsInstanceIdEx(Context context) {
        this.f52909b = null;
        this.f52908a = context;
        this.f52909b = new PushPreferences(context, "aaid");
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f52910c = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f52910c = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f52910c.setKitSdkVersion(50101300);
    }

    public static HmsInstanceIdEx getInstance(Context context) {
        Preconditions.checkNotNull(context);
        return new HmsInstanceIdEx(context);
    }

    /* JADX INFO: renamed from: a */
    public final String m56197a(String str) {
        return "creationTime" + str;
    }

    public void deleteAAID(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (this.f52909b.containsKey(str)) {
                this.f52909b.removeKey(str);
                this.f52909b.removeKey(m56197a(str));
            }
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public String getAAId(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (this.f52909b.containsKey(str)) {
                return this.f52909b.getString(str);
            }
            String string = UUID.randomUUID().toString();
            this.f52909b.saveString(str, string);
            this.f52909b.saveLong(m56197a(str), Long.valueOf(System.currentTimeMillis()));
            return string;
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public long getCreationTime(String str) throws ApiException {
        if (str == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        try {
            if (!this.f52909b.containsKey(m56197a(str))) {
                getAAId(str);
            }
            return this.f52909b.getLong(m56197a(str));
        } catch (RuntimeException unused) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        } catch (Exception unused2) {
            throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
        }
    }

    public Task<TokenResult> getToken() {
        if (ProxyCenter.getProxy() != null) {
            try {
                HMSLog.m57339i(TAG, "use proxy get token, please check HmsMessageService.onNewToken receive result.");
                ProxyCenter.getProxy().getToken(this.f52908a, null, null);
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                taskCompletionSource.setResult(new TokenResult());
                return taskCompletionSource.getTask();
            } catch (ApiException e) {
                return m56196a(e);
            } catch (Exception unused) {
                return m56196a(ErrorEnum.ERROR_INTERNAL_ERROR.toApiException());
            }
        }
        String strM57143a = C12693q.m57143a(this.f52908a, "push.gettoken");
        try {
            TokenReq tokenReqM57134b = C12691o.m57134b(this.f52908a, null, null);
            tokenReqM57134b.setAaid(HmsInstanceId.getInstance(this.f52908a).getId());
            return this.f52910c.doWrite(new C12688l("push.gettoken", tokenReqM57134b, this.f52908a, strM57143a));
        } catch (RuntimeException unused2) {
            Context context = this.f52908a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            C12693q.m57146a(context, "push.gettoken", strM57143a, errorEnum);
            return m56196a(errorEnum.toApiException());
        } catch (Exception unused3) {
            Context context2 = this.f52908a;
            ErrorEnum errorEnum2 = ErrorEnum.ERROR_INTERNAL_ERROR;
            C12693q.m57146a(context2, "push.gettoken", strM57143a, errorEnum2);
            return m56196a(errorEnum2.toApiException());
        }
    }

    /* JADX INFO: renamed from: a */
    public final Task<TokenResult> m56196a(Exception exc) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setException(exc);
        return taskCompletionSource.getTask();
    }
}
