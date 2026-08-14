package com.huawei.hms.support.api.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.AbstractC12717s;
import com.huawei.hms.push.AbstractC12723v;
import com.huawei.hms.push.C12706h;
import com.huawei.hms.push.C12719u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class PushReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: com.huawei.hms.support.api.push.PushReceiver$a */
    public static class RunnableC12740a implements Runnable {

        /* JADX INFO: renamed from: a */
        public Context f53645a;

        /* JADX INFO: renamed from: b */
        public Intent f53646b;

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
            intent.setPackage(this.f53646b.getPackage());
            JSONObject jSONObjectM57319b = PushReceiver.m57319b(this.f53646b);
            String string = JsonUtil.getString(jSONObjectM57319b, "moduleName", "");
            int i = JsonUtil.getInt(jSONObjectM57319b, "msgType", 0);
            int internalCode = JsonUtil.getInt(jSONObjectM57319b, "status", 0);
            if (ErrorEnum.SUCCESS.getInternalCode() != internalCode) {
                internalCode = ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode();
            }
            Bundle bundle = new Bundle();
            if ("Push".equals(string) && i == 1) {
                bundle.putString(RemoteMessageConst.MSGTYPE, "delivery");
                bundle.putString("message_id", JsonUtil.getString(jSONObjectM57319b, RemoteMessageConst.MSGID, ""));
                bundle.putInt("error", internalCode);
                bundle.putString(CommonCode.MapKey.TRANSACTION_ID, JsonUtil.getString(jSONObjectM57319b, "transactionId", ""));
            } else {
                if (this.f53646b.getExtras() != null) {
                    bundle.putAll(this.f53646b.getExtras());
                }
                bundle.putString(RemoteMessageConst.MSGTYPE, "received_message");
                bundle.putString("message_id", this.f53646b.getStringExtra("msgIdStr"));
                bundle.putByteArray(RemoteMessageConst.MSGBODY, this.f53646b.getByteArrayExtra("msg_data"));
                bundle.putString(RemoteMessageConst.DEVICE_TOKEN, AbstractC12723v.m57297a(this.f53646b.getByteArrayExtra(RemoteMessageConst.DEVICE_TOKEN)));
                bundle.putInt(RemoteMessageConst.INPUT_TYPE, 1);
                bundle.putString("message_proxy_type", this.f53646b.getStringExtra("message_proxy_type"));
            }
            if (new C12706h().m57188a(this.f53645a, bundle, intent)) {
                HMSLog.m57339i("PushReceiver", "receive " + this.f53646b.getAction() + " and start service success");
                return;
            }
            HMSLog.m57337e("PushReceiver", "receive " + this.f53646b.getAction() + " and start service failed");
        }

        public RunnableC12740a(Context context, Intent intent) {
            this.f53645a = context;
            this.f53646b = intent;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.support.api.push.PushReceiver$b */
    public static class RunnableC12741b implements Runnable {

        /* JADX INFO: renamed from: a */
        public Context f53647a;

        /* JADX INFO: renamed from: b */
        public Intent f53648b;

        @Override // java.lang.Runnable
        public void run() {
            try {
                byte[] byteArrayExtra = this.f53648b.getByteArrayExtra(RemoteMessageConst.DEVICE_TOKEN);
                if (byteArrayExtra != null && byteArrayExtra.length != 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("receive a push token: ");
                    sb.append(this.f53647a.getPackageName());
                    HMSLog.m57339i("PushReceiver", sb.toString());
                    Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
                    intent.setPackage(this.f53648b.getPackage());
                    Bundle bundle = new Bundle();
                    bundle.putString(RemoteMessageConst.MSGTYPE, "new_token");
                    bundle.putString(RemoteMessageConst.DEVICE_TOKEN, AbstractC12723v.m57297a(byteArrayExtra));
                    bundle.putString(CommonCode.MapKey.TRANSACTION_ID, this.f53648b.getStringExtra(CommonCode.MapKey.TRANSACTION_ID));
                    bundle.putString("subjectId", this.f53648b.getStringExtra("subjectId"));
                    bundle.putInt("error", this.f53648b.getIntExtra("error", ErrorEnum.SUCCESS.getInternalCode()));
                    bundle.putString("belongId", this.f53648b.getStringExtra("belongId"));
                    if (new C12706h().m57188a(this.f53647a, bundle, intent)) {
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("receive ");
                    sb2.append(this.f53648b.getAction());
                    sb2.append(" and start service failed");
                    HMSLog.m57337e("PushReceiver", sb2.toString());
                    return;
                }
                HMSLog.m57339i("PushReceiver", "get a deviceToken, but it is null or empty");
            } catch (RejectedExecutionException unused) {
                HMSLog.m57337e("PushReceiver", "execute task error");
            } catch (Exception unused2) {
                HMSLog.m57337e("PushReceiver", "handle push token error");
            }
        }

        public RunnableC12741b(Context context, Intent intent) {
            this.f53647a = context;
            this.f53648b = intent;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m57322b(Context context, Intent intent) {
        try {
            if (intent.hasExtra(RemoteMessageConst.DEVICE_TOKEN)) {
                C12719u.m57289a().execute(new RunnableC12741b(context, intent));
            } else {
                HMSLog.m57339i("PushReceiver", "This message dose not sent by hwpush.");
            }
        } catch (RuntimeException unused) {
            HMSLog.m57337e("PushReceiver", "handlePushMessageEvent execute task runtime exception.");
        } catch (Exception unused2) {
            HMSLog.m57337e("PushReceiver", "handlePushTokenEvent execute task error");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        HMSLog.m57339i("PushReceiver", "push receive broadcast message, Intent:" + intent.getAction() + " pkgName:" + context.getPackageName());
        try {
            intent.getStringExtra("TestIntent");
            String action = intent.getAction();
            if (ResourceLoaderUtil.getmContext() == null) {
                ResourceLoaderUtil.setmContext(context.getApplicationContext());
            }
            if ("com.huawei.android.push.intent.REGISTRATION".equals(action)) {
                m57322b(context, intent);
                return;
            }
            if ("com.huawei.android.push.intent.RECEIVE".equals(action)) {
                m57321a(context, intent);
                return;
            }
            HMSLog.m57339i("PushReceiver", "message can't be recognised:" + intent.toUri(0));
        } catch (Exception unused) {
            HMSLog.m57337e("PushReceiver", "intent has some error");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m57321a(Context context, Intent intent) {
        try {
            if (intent.hasExtra("msg_data")) {
                C12719u.m57289a().execute(new RunnableC12740a(context, intent));
            } else {
                HMSLog.m57339i("PushReceiver", "This push message dose not sent by hwpush.");
            }
        } catch (RuntimeException unused) {
            HMSLog.m57337e("PushReceiver", "handlePushMessageEvent execute task runtime exception.");
        } catch (Exception unused2) {
            HMSLog.m57337e("PushReceiver", "handlePushMessageEvent execute task error");
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m57320b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m57318a(byte[] bArr) {
        try {
            return new JSONObject(AbstractC12723v.m57297a(bArr));
        } catch (JSONException unused) {
            HMSLog.m57340w("PushReceiver", "JSONException:parse message body failed.");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m57319b(Intent intent) {
        JSONObject jSONObjectM57318a = m57318a(intent.getByteArrayExtra("msg_data"));
        JSONObject jSONObjectM57317a = m57317a(jSONObjectM57318a);
        String string = JsonUtil.getString(jSONObjectM57317a, "data", null);
        if (AbstractC12717s.m57280a(jSONObjectM57317a, m57320b(jSONObjectM57317a), string)) {
            return jSONObjectM57318a;
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m57317a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
        }
        return null;
    }
}
