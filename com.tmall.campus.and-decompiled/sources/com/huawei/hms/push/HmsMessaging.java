package com.huawei.hms.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.encrypt.PushEncrypter;
import com.huawei.hms.aaid.init.AutoInitHelper;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.task.BaseVoidTask;
import com.huawei.hms.push.task.IntentCallable;
import com.huawei.hms.push.task.SendUpStreamTask;
import com.huawei.hms.push.task.SubscribeTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.EnableNotifyReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.api.entity.push.SubscribeReq;
import com.huawei.hms.support.api.entity.push.UpSendMsgReq;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import com.huawei.hms.utils.NetWorkUtil;
import com.vivo.push.PushClientConstants;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class HmsMessaging {
    public static final String DEFAULT_TOKEN_SCOPE = "HCM";

    /* JADX INFO: renamed from: a */
    public static final Pattern f53500a = Pattern.compile("[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");

    /* JADX INFO: renamed from: b */
    public Context f53501b;

    /* JADX INFO: renamed from: c */
    public HuaweiApi<Api.ApiOptions.NoOptions> f53502c;

    public HmsMessaging(Context context) {
        Preconditions.checkNotNull(context);
        this.f53501b = context;
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.f53502c = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.f53502c = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.f53502c.setKitSdkVersion(50101300);
    }

    public static synchronized HmsMessaging getInstance(Context context) {
        return new HmsMessaging(context);
    }

    /* JADX INFO: renamed from: a */
    public final Task<Void> m57164a(String str, String str2) {
        String strReportEntry = PushBiUtil.reportEntry(this.f53501b, PushNaming.SUBSCRIBE);
        if (str == null || !f53500a.matcher(str).matches()) {
            PushBiUtil.reportExit(this.f53501b, PushNaming.SUBSCRIBE, strReportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
            HMSLog.m57337e("HmsMessaging", "Invalid topic: topic should match the format:[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
            throw new IllegalArgumentException("Invalid topic: topic should match the format:[\\u4e00-\\u9fa5\\w-_.~%]{1,900}");
        }
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m57339i("HmsMessaging", "use proxy subscribe.");
            return TextUtils.equals(str2, "Sub") ? ProxyCenter.getProxy().subscribe(this.f53501b, str, strReportEntry) : ProxyCenter.getProxy().unsubscribe(this.f53501b, str, strReportEntry);
        }
        try {
            ErrorEnum errorEnumM57182a = C12702d.m57182a(this.f53501b);
            if (errorEnumM57182a != ErrorEnum.SUCCESS) {
                throw errorEnumM57182a.toApiException();
            }
            if (NetWorkUtil.getNetworkType(this.f53501b) == 0) {
                HMSLog.m57337e("HmsMessaging", "no network");
                throw ErrorEnum.ERROR_NO_NETWORK.toApiException();
            }
            SubscribeReq subscribeReq = new SubscribeReq(this.f53501b, str2, str);
            subscribeReq.setToken(BaseUtils.getLocalToken(this.f53501b, null));
            return AbstractC12717s.m57282b() ? this.f53502c.doWrite(new BaseVoidTask(PushNaming.SUBSCRIBE, JsonUtil.createJsonString(subscribeReq), strReportEntry)) : this.f53502c.doWrite(new SubscribeTask(PushNaming.SUBSCRIBE, JsonUtil.createJsonString(subscribeReq), strReportEntry));
        } catch (ApiException e) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            taskCompletionSource.setException(e);
            PushBiUtil.reportExit(this.f53501b, PushNaming.SUBSCRIBE, strReportEntry, e.getStatusCode());
            return taskCompletionSource.getTask();
        } catch (Exception unused) {
            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            taskCompletionSource2.setException(errorEnum.toApiException());
            PushBiUtil.reportExit(this.f53501b, PushNaming.SUBSCRIBE, strReportEntry, errorEnum);
            return taskCompletionSource2.getTask();
        }
    }

    public boolean isAutoInitEnabled() {
        return AutoInitHelper.isAutoInitEnabled(this.f53501b);
    }

    public void send(RemoteMessage remoteMessage) {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m57337e("HmsMessaging", "Operation(send) unsupported");
            throw new UnsupportedOperationException("Operation(send) unsupported");
        }
        HMSLog.m57339i("HmsMessaging", "send upstream message");
        m57166a(remoteMessage);
    }

    public void setAutoInitEnabled(boolean z) {
        AutoInitHelper.setAutoInitEnabled(this.f53501b, z);
    }

    public Task<Void> subscribe(String str) {
        HMSLog.m57339i("HmsMessaging", "invoke subscribe");
        return m57164a(str, "Sub");
    }

    public Task<Void> turnOffPush() {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m57339i("HmsMessaging", "turn off for proxy");
            return ProxyCenter.getProxy().turnOff(this.f53501b, null);
        }
        HMSLog.m57339i("HmsMessaging", "invoke turnOffPush");
        return m57165a(false);
    }

    public Task<Void> turnOnPush() {
        if (ProxyCenter.getProxy() != null) {
            HMSLog.m57339i("HmsMessaging", "turn on for proxy");
            return ProxyCenter.getProxy().turnOn(this.f53501b, null);
        }
        HMSLog.m57339i("HmsMessaging", "invoke turnOnPush");
        return m57165a(true);
    }

    public Task<Void> unsubscribe(String str) {
        HMSLog.m57339i("HmsMessaging", "invoke unsubscribe");
        return m57164a(str, "UnSub");
    }

    /* JADX INFO: renamed from: a */
    public final void m57166a(RemoteMessage remoteMessage) {
        String strReportEntry = PushBiUtil.reportEntry(this.f53501b, PushNaming.UPSEND_MSG);
        ErrorEnum errorEnumM57182a = C12702d.m57182a(this.f53501b);
        if (errorEnumM57182a == ErrorEnum.SUCCESS) {
            if (!TextUtils.isEmpty(remoteMessage.getTo())) {
                if (!TextUtils.isEmpty(remoteMessage.getMessageId())) {
                    if (!TextUtils.isEmpty(remoteMessage.getData())) {
                        UpSendMsgReq upSendMsgReq = new UpSendMsgReq();
                        upSendMsgReq.setPackageName(this.f53501b.getPackageName());
                        upSendMsgReq.setMessageId(remoteMessage.getMessageId());
                        upSendMsgReq.setTo(remoteMessage.getTo());
                        upSendMsgReq.setData(remoteMessage.getData());
                        upSendMsgReq.setMessageType(remoteMessage.getMessageType());
                        upSendMsgReq.setTtl(remoteMessage.getTtl());
                        upSendMsgReq.setCollapseKey(remoteMessage.getCollapseKey());
                        upSendMsgReq.setSendMode(remoteMessage.getSendMode());
                        upSendMsgReq.setReceiptMode(remoteMessage.getReceiptMode());
                        if (AbstractC12717s.m57282b()) {
                            this.f53502c.doWrite(new BaseVoidTask(PushNaming.UPSEND_MSG, JsonUtil.createJsonString(upSendMsgReq), strReportEntry));
                            return;
                        } else {
                            m57167a(upSendMsgReq, strReportEntry);
                            return;
                        }
                    }
                    HMSLog.m57337e("HmsMessaging", "Mandatory parameter 'data' missing");
                    PushBiUtil.reportExit(this.f53501b, PushNaming.UPSEND_MSG, strReportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
                    throw new IllegalArgumentException("Mandatory parameter 'data' missing");
                }
                HMSLog.m57337e("HmsMessaging", "Mandatory parameter 'message_id' missing");
                PushBiUtil.reportExit(this.f53501b, PushNaming.UPSEND_MSG, strReportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
                throw new IllegalArgumentException("Mandatory parameter 'message_id' missing");
            }
            HMSLog.m57337e("HmsMessaging", "Mandatory parameter 'to' missing");
            PushBiUtil.reportExit(this.f53501b, PushNaming.UPSEND_MSG, strReportEntry, ErrorEnum.ERROR_ARGUMENTS_INVALID);
            throw new IllegalArgumentException("Mandatory parameter 'to' missing");
        }
        HMSLog.m57337e("HmsMessaging", "Message sent failed:" + errorEnumM57182a.getExternalCode() + ':' + errorEnumM57182a.getMessage());
        PushBiUtil.reportExit(this.f53501b, PushNaming.UPSEND_MSG, strReportEntry, errorEnumM57182a);
        throw new UnsupportedOperationException(errorEnumM57182a.getMessage());
    }

    /* JADX INFO: renamed from: a */
    public final Task<Void> m57165a(boolean z) {
        String strReportEntry = PushBiUtil.reportEntry(this.f53501b, PushNaming.SET_NOTIFY_FLAG);
        if (AbstractC12717s.m57285d(this.f53501b) && !AbstractC12717s.m57282b()) {
            if (HwBuildEx.VERSION.EMUI_SDK_INT < 12) {
                HMSLog.m57337e("HmsMessaging", "operation not available on Huawei device with EMUI lower than 5.1");
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ErrorEnum errorEnum = ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED;
                taskCompletionSource.setException(errorEnum.toApiException());
                PushBiUtil.reportExit(this.f53501b, PushNaming.SET_NOTIFY_FLAG, strReportEntry, errorEnum);
                return taskCompletionSource.getTask();
            }
            if (AbstractC12717s.m57281b(this.f53501b) < 90101310) {
                HMSLog.m57339i("HmsMessaging", "turn on/off with broadcast v1");
                Intent intentPutExtra = new Intent("com.huawei.intent.action.SELF_SHOW_FLAG").putExtra("enalbeFlag", PushEncrypter.encrypterOld(this.f53501b, this.f53501b.getPackageName() + "#" + z));
                intentPutExtra.setPackage("android");
                return Tasks.callInBackground(new IntentCallable(this.f53501b, intentPutExtra, strReportEntry));
            }
            HMSLog.m57339i("HmsMessaging", "turn on/off with broadcast v2");
            new PushPreferences(this.f53501b, "push_notify_flag").saveBoolean("notify_msg_enable", !z);
            Uri uri = Uri.parse("content://" + this.f53501b.getPackageName() + ".huawei.push.provider/push_notify_flag.xml");
            Intent intent = new Intent("com.huawei.android.push.intent.SDK_COMMAND");
            intent.putExtra("type", "enalbeFlag");
            intent.putExtra(PushClientConstants.TAG_PKG_NAME, this.f53501b.getPackageName());
            intent.putExtra("url", uri);
            intent.setPackage("android");
            return Tasks.callInBackground(new IntentCallable(this.f53501b, intent, strReportEntry));
        }
        HMSLog.m57339i("HmsMessaging", "turn on/off with AIDL");
        EnableNotifyReq enableNotifyReq = new EnableNotifyReq();
        enableNotifyReq.setPackageName(this.f53501b.getPackageName());
        enableNotifyReq.setEnable(z);
        return this.f53502c.doWrite(new BaseVoidTask(PushNaming.SET_NOTIFY_FLAG, JsonUtil.createJsonString(enableNotifyReq), strReportEntry));
    }

    /* JADX INFO: renamed from: a */
    public final void m57167a(UpSendMsgReq upSendMsgReq, String str) {
        upSendMsgReq.setToken(BaseUtils.getLocalToken(this.f53501b, null));
        try {
            this.f53502c.doWrite(new SendUpStreamTask(PushNaming.UPSEND_MSG, JsonUtil.createJsonString(upSendMsgReq), str, upSendMsgReq.getPackageName(), upSendMsgReq.getMessageId()));
        } catch (Exception e) {
            if (e.getCause() instanceof ApiException) {
                PushBiUtil.reportExit(this.f53501b, PushNaming.UPSEND_MSG, str, ((ApiException) e.getCause()).getStatusCode());
            } else {
                PushBiUtil.reportExit(this.f53501b, PushNaming.UPSEND_MSG, str, ErrorEnum.ERROR_INTERNAL_ERROR);
            }
        }
    }
}
