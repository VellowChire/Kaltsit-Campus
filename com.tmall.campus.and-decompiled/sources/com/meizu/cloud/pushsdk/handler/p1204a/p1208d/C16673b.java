package com.meizu.cloud.pushsdk.handler.p1204a.p1208d;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16666d;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.notification.MPushMessage;
import com.meizu.cloud.pushsdk.util.C16735b;
import com.meizu.cloud.pushsdk.util.C16737d;
import java.util.Map;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.d.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16673b extends AbstractC16657a<MessageV3> {

    /* JADX INFO: renamed from: a */
    public Context f62076a;

    public C16673b(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
        this.f62076a = context;
    }

    /* JADX INFO: renamed from: e */
    private void m73081e(MessageV3 messageV3) {
        C16735b.m73325a(m72963d(), messageV3.getPackageName(), 0);
        Intent intentM73082b = m73082b(m72963d(), messageV3);
        if (intentM73082b != null) {
            intentM73082b.addFlags(268435456);
            try {
                m72963d().startActivity(intentM73082b);
            } catch (Exception e) {
                DebugLogger.m72305e("AbstractMessageHandler", "Click message StartActivity error " + e.getMessage());
            }
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 64;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(MessageV3 messageV3, InterfaceC16700c interfaceC16700c) {
        if (messageV3 == null) {
            return;
        }
        m73081e(messageV3);
        if (!TextUtils.isEmpty(messageV3.getTitle()) && !TextUtils.isEmpty(messageV3.getContent()) && m72958c() != null) {
            m72958c().mo72310a(m72963d(), MzPushMessage.fromMessageV3(messageV3));
        }
        m72954b(messageV3);
        m72944a(this.f62076a, messageV3);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start NotificationClickMessageHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && "private".equals(m72975k(intent));
    }

    /* JADX INFO: renamed from: b */
    public final Intent m73082b(Context context, MessageV3 messageV3) {
        Intent intent;
        String uriPackageName = messageV3.getUriPackageName();
        if (TextUtils.isEmpty(uriPackageName)) {
            uriPackageName = messageV3.getUploadDataPackageName();
        }
        DebugLogger.m72307i("AbstractMessageHandler", "openClassName is " + uriPackageName);
        if (messageV3.getClickType() == 0) {
            intent = context.getPackageManager().getLaunchIntentForPackage(uriPackageName);
            if (intent != null && messageV3.getParamsMap() != null) {
                for (Map.Entry<String, String> entry : messageV3.getParamsMap().entrySet()) {
                    DebugLogger.m72307i("AbstractMessageHandler", " launcher activity key " + entry.getKey() + " value " + entry.getValue());
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        intent.putExtra(entry.getKey(), entry.getValue());
                    }
                }
            }
        } else if (1 == messageV3.getClickType()) {
            intent = new Intent();
            if (messageV3.getParamsMap() != null) {
                for (Map.Entry<String, String> entry2 : messageV3.getParamsMap().entrySet()) {
                    DebugLogger.m72307i("AbstractMessageHandler", " key " + entry2.getKey() + " value " + entry2.getValue());
                    if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                        intent.putExtra(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            intent.setClassName(uriPackageName, messageV3.getActivity());
            DebugLogger.m72307i("AbstractMessageHandler", intent.toUri(1));
        } else if (2 == messageV3.getClickType()) {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(messageV3.getWebUrl()));
            String uriPackageName2 = messageV3.getUriPackageName();
            if (!TextUtils.isEmpty(uriPackageName2)) {
                intent2.setPackage(uriPackageName2);
                DebugLogger.m72307i("AbstractMessageHandler", "set uri package " + uriPackageName2);
            }
            intent = intent2;
        } else {
            if (3 == messageV3.getClickType()) {
                DebugLogger.m72307i("AbstractMessageHandler", "CLICK_TYPE_SELF_DEFINE_ACTION");
            }
            intent = null;
        }
        if (intent != null) {
            intent.putExtra(PushConstants.MZ_PUSH_PLATFORM_EXTRA, C16666d.m73021a().m73031a(messageV3.getTaskId()).m73032a().m73022b());
        }
        return intent;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo72949a(MessageV3 messageV3, String str) {
        return m72948a(messageV3, str);
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo72955b(MessageV3 messageV3) {
        C16737d.m73383d(m72963d(), messageV3.getUploadDataPackageName(), TextUtils.isEmpty(messageV3.getDeviceId()) ? m72964d((Intent) null) : messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageV3 mo72959c(Intent intent) {
        MPushMessage mPushMessage;
        String strM72970g;
        String strM72964d;
        String taskId;
        try {
            try {
                DebugLogger.m72305e("AbstractMessageHandler", "parse message V3");
                MessageV3 messageV3 = (MessageV3) intent.getParcelableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
                if (messageV3 != null) {
                    return messageV3;
                }
            } catch (Exception unused) {
                DebugLogger.m72305e("AbstractMessageHandler", "cannot get messageV3");
            }
            return MessageV3.parse(strM72970g, strM72964d, taskId, mPushMessage);
        } finally {
            DebugLogger.m72305e("AbstractMessageHandler", "parse MessageV2 to MessageV3");
            mPushMessage = (MPushMessage) intent.getSerializableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            MessageV3.parse(m72970g(intent), m72964d(intent), mPushMessage.getTaskId(), mPushMessage);
        }
    }
}
