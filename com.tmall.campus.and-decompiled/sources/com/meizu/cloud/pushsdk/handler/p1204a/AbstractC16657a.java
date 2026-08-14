package com.meizu.cloud.pushsdk.handler.p1204a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.SparseArray;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.C16563b;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.InterfaceC16690c;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.handler.p1204a.p1205a.C16658a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16667e;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.notification.model.C16716a;
import com.meizu.cloud.pushsdk.notification.p1213c.C16702b;
import com.meizu.cloud.pushsdk.p1182b.C16571c;
import com.meizu.cloud.pushsdk.p1186c.C16582a;
import com.meizu.cloud.pushsdk.platform.p1214a.C16725b;
import com.meizu.cloud.pushsdk.util.C16735b;
import com.meizu.cloud.pushsdk.util.C16736c;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16657a<T> implements InterfaceC16690c {

    /* JADX INFO: renamed from: a */
    public AbstractC16656a f62027a;

    /* JADX INFO: renamed from: b */
    public Context f62028b;

    /* JADX INFO: renamed from: c */
    public SparseArray<String> f62029c;

    public AbstractC16657a(Context context, AbstractC16656a abstractC16656a) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        this.f62028b = context.getApplicationContext();
        this.f62027a = abstractC16656a;
        SparseArray<String> sparseArray = new SparseArray<>();
        this.f62029c = sparseArray;
        sparseArray.put(2, "MESSAGE_TYPE_PUSH_SERVICE_V2");
        this.f62029c.put(4, "MESSAGE_TYPE_PUSH_SERVICE_V3");
        this.f62029c.put(16, "MESSAGE_TYPE_REGISTER");
        this.f62029c.put(32, "MESSAGE_TYPE_UNREGISTER");
        this.f62029c.put(8, "MESSAGE_TYPE_THROUGH");
        this.f62029c.put(64, "MESSAGE_TYPE_NOTIFICATION_CLICK");
        this.f62029c.put(128, "MESSAGE_TYPE_NOTIFICATION_DELETE");
        this.f62029c.put(256, "MESSAGE_TYPE_PUSH_SWITCH_STATUS");
        this.f62029c.put(512, "MESSAGE_TYPE_PUSH_REGISTER_STATUS");
        this.f62029c.put(2048, "MESSAGE_TYPE_PUSH_SUBTAGS_STATUS");
        this.f62029c.put(1024, "MESSAGE_TYPE_PUSH_UNREGISTER_STATUS");
        this.f62029c.put(4096, "MESSAGE_TYPE_PUSH_SUBALIAS_STATUS");
        this.f62029c.put(8192, "MESSAGE_TYPE_SCHEDULE_NOTIFICATION");
        this.f62029c.put(16384, "MESSAGE_TYPE_RECEIVE_NOTIFY_MESSAGE");
        this.f62029c.put(32768, "MESSAGE_TYPE_NOTIFICATION_STATE");
        this.f62029c.put(65536, "MESSAGE_TYPE_UPLOAD_FILE_LOG");
        this.f62029c.put(131072, "MESSAGE_TYPE_NOTIFICATION_ARRIVED");
        this.f62029c.put(262144, "MESSAGE_TYPE_NOTIFICATION_WITHDRAW");
        this.f62029c.put(524288, "MESSAGE_TYPE_BRIGHT_NOTIFICATION");
        this.f62029c.put(1048576, "MESSAGE_TYPE_NOTIFICATION_CLOSE");
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC16700c mo72942a(T t) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final String m72943a(int i) {
        return this.f62029c.get(i);
    }

    /* JADX INFO: renamed from: a */
    public void m72944a(Context context, MessageV3 messageV3) {
        C16658a c16658aM72381c;
        C16716a c16716aM73191a;
        if (messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage()) || (c16658aM72381c = C16563b.m72373a(context).m72381c()) == null || (c16716aM73191a = C16716a.m73191a(messageV3)) == null) {
            return;
        }
        c16658aM72381c.m72977a(c16716aM73191a.m73196a());
    }

    /* JADX INFO: renamed from: a */
    public void m72945a(MessageV3 messageV3) {
        if (messageV3 == null || messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            if (!MinSdkChecker.isSupportSetDrawableSmallIcon()) {
                m72958c().mo72320b(m72963d(), MzPushMessage.fromMessageV3(messageV3));
                return;
            }
            if (MzSystemUtils.isRunningProcess(m72963d(), messageV3.getUploadDataPackageName())) {
                DebugLogger.m72307i("AbstractMessageHandler", "send notification arrived message to " + messageV3.getUploadDataPackageName());
                Intent intent = new Intent();
                intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
                intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_ARRIVED);
                MzSystemUtils.sendMessageFromBroadcast(m72963d(), intent, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, messageV3.getUploadDataPackageName());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo72946a(T t, InterfaceC16700c interfaceC16700c);

    /* JADX INFO: renamed from: a */
    public boolean m72947a(int i, String str) {
        boolean zM73350h;
        if (i == 0) {
            zM73350h = C16735b.m73343e(m72963d(), str);
        } else {
            zM73350h = true;
            if (i == 1) {
                zM73350h = C16735b.m73350h(m72963d(), str);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i == 0 ? " canNotificationMessage " : " canThroughMessage ");
        sb.append(zM73350h);
        DebugLogger.m72307i("AbstractMessageHandler", sb.toString());
        return zM73350h;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72948a(MessageV3 messageV3, String str) {
        String strM73036a = C16667e.m73036a(messageV3);
        if (TextUtils.isEmpty(strM73036a)) {
            DebugLogger.m72307i("AbstractMessageHandler", "message does not contain signature field");
            return false;
        }
        String strM73355k = C16735b.m73355k(m72963d(), messageV3.getPackageName());
        DebugLogger.m72307i("AbstractMessageHandler", "local public key is: " + strM73355k);
        if (m72951a(strM73355k, messageV3, str)) {
            DebugLogger.m72307i("AbstractMessageHandler", "message special approval no check");
            return true;
        }
        if (m72957b(strM73355k, messageV3, strM73036a)) {
            DebugLogger.m72307i("AbstractMessageHandler", "security check passed");
            return true;
        }
        String strM72965e = m72965e();
        DebugLogger.m72307i("AbstractMessageHandler", "network request public key: " + strM72965e);
        if (!m72957b(strM72965e, messageV3, strM73036a)) {
            DebugLogger.m72305e("AbstractMessageHandler", "security check fail");
            return false;
        }
        C16735b.m73356k(m72963d(), messageV3.getPackageName(), strM72965e);
        DebugLogger.m72307i("AbstractMessageHandler", "security check passed");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo72949a(T t, String str) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m72950a(String str) {
        try {
            return m72963d().getPackageName().equals(new JSONObject(str).getString("appId"));
        } catch (Exception unused) {
            DebugLogger.m72305e("AbstractMessageHandler", "parse notification error");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72951a(String str, MessageV3 messageV3, String str2) {
        String str3;
        if (!TextUtils.isEmpty(str)) {
            str3 = "sa, public key not empty";
        } else if (!"private".equals(str2)) {
            str3 = "sa, message not click method";
        } else {
            if (C16735b.m73357l(m72963d(), messageV3.getPackageName())) {
                C16735b.m73340c(m72963d(), messageV3.getPackageName(), false);
                return true;
            }
            str3 = "sa, not first request";
        }
        DebugLogger.m72307i("AbstractMessageHandler", str3);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public String m72952b() {
        return new C16667e.a((String) C16582a.m72450a(PushConstants.GET_PUBLIC_KEY).m72506a().m72460a().m72543a()).m73051a();
    }

    /* JADX INFO: renamed from: b */
    public String m72953b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("launcher");
            return (!jSONObject.has("pkg") || TextUtils.isEmpty(jSONObject.getString("pkg"))) ? "" : jSONObject.getString("pkg");
        } catch (Exception unused) {
            DebugLogger.m72305e("AbstractMessageHandler", "parse desk top json error");
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public void m72954b(MessageV3 messageV3) {
        if (!MinSdkChecker.isSupportSetDrawableSmallIcon()) {
            m72960c(messageV3);
            return;
        }
        C16716a c16716aM73191a = C16716a.m73191a(messageV3);
        if (c16716aM73191a != null) {
            DebugLogger.m72305e("AbstractMessageHandler", "delete notifyId " + c16716aM73191a.m73196a() + " notifyKey " + c16716aM73191a.m73199b());
            if (TextUtils.isEmpty(c16716aM73191a.m73199b())) {
                C16725b.m73227a(m72963d()).m73237a(messageV3.getUploadDataPackageName(), c16716aM73191a.m73196a());
            } else {
                C16725b.m73227a(m72963d()).m73231a(messageV3.getUploadDataPackageName(), c16716aM73191a.m73199b());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo72955b(T t) {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[ADDED_TO_REGION] */
    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo72956b(Intent intent) {
        String str;
        String str2;
        boolean z = false;
        if (!mo72985a(intent)) {
            return false;
        }
        DebugLogger.m72307i("AbstractMessageHandler", "current message Type " + m72943a(mo72983a()));
        T tMo72959c = mo72959c(intent);
        if (!mo72949a(tMo72959c, m72975k(intent))) {
            DebugLogger.m72305e("AbstractMessageHandler", "invalid push message");
            return false;
        }
        DebugLogger.m72307i("AbstractMessageHandler", "current Handler message " + tMo72959c);
        mo72955b(tMo72959c);
        int iMo72962d = mo72962d(tMo72959c);
        boolean z2 = true;
        if (iMo72962d != 0) {
            if (iMo72962d != 1) {
                if (iMo72962d != 2) {
                    if (iMo72962d == 3) {
                        DebugLogger.m72307i("AbstractMessageHandler", "schedule notification");
                        mo72967e(tMo72959c);
                    } else {
                        if (iMo72962d != 4) {
                            str2 = iMo72962d == 5 ? "ad cannot show message" : "expire notification, don't show message";
                            z2 = false;
                            boolean zMo72971g = mo72971g(tMo72959c);
                            DebugLogger.m72307i("AbstractMessageHandler", "can send message " + zMo72971g);
                            if (z && z2 && zMo72971g) {
                                mo72946a(tMo72959c, mo72942a(tMo72959c));
                                mo72961c(tMo72959c);
                                DebugLogger.m72307i("AbstractMessageHandler", "send message end ");
                            }
                            return z;
                        }
                        DebugLogger.m72307i("AbstractMessageHandler", "bright notification");
                        mo72969f(tMo72959c);
                    }
                    z2 = false;
                    z = true;
                    boolean zMo72971g2 = mo72971g(tMo72959c);
                    DebugLogger.m72307i("AbstractMessageHandler", "can send message " + zMo72971g2);
                    if (z) {
                        mo72946a(tMo72959c, mo72942a(tMo72959c));
                        mo72961c(tMo72959c);
                        DebugLogger.m72307i("AbstractMessageHandler", "send message end ");
                    }
                    return z;
                }
                str = "notification on time ,show message";
            }
            DebugLogger.m72307i("AbstractMessageHandler", str2);
            z2 = false;
            boolean zMo72971g22 = mo72971g(tMo72959c);
            DebugLogger.m72307i("AbstractMessageHandler", "can send message " + zMo72971g22);
            if (z) {
            }
            return z;
        }
        str = "schedule send message off, send message directly";
        DebugLogger.m72307i("AbstractMessageHandler", str);
        z = true;
        boolean zMo72971g222 = mo72971g(tMo72959c);
        DebugLogger.m72307i("AbstractMessageHandler", "can send message " + zMo72971g222);
        if (z) {
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m72957b(String str, MessageV3 messageV3, String str2) {
        if (TextUtils.isEmpty(str)) {
            DebugLogger.m72305e("AbstractMessageHandler", "security check fail, public key is null");
            return false;
        }
        String strM73360a = C16736c.m73360a(str, str2);
        DebugLogger.m72307i("AbstractMessageHandler", "decrypt sign: " + strM73360a);
        boolean zM73037a = C16667e.m73037a(strM73360a, messageV3);
        DebugLogger.m72307i("AbstractMessageHandler", "check public key result: " + zM73037a);
        return zM73037a;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC16656a m72958c() {
        return this.f62027a;
    }

    /* JADX INFO: renamed from: c */
    public abstract T mo72959c(Intent intent);

    /* JADX INFO: renamed from: c */
    public void m72960c(MessageV3 messageV3) {
        C16716a c16716aM73191a = C16716a.m73191a(messageV3);
        if (c16716aM73191a != null) {
            DebugLogger.m72307i("AbstractMessageHandler", "delete notifyKey " + c16716aM73191a.m73199b() + " notifyId " + c16716aM73191a.m73196a());
            if (TextUtils.isEmpty(c16716aM73191a.m73199b())) {
                C16702b.m73152c(m72963d(), messageV3.getUploadDataPackageName(), c16716aM73191a.m73196a());
            } else {
                C16702b.m73148a(m72963d(), messageV3.getUploadDataPackageName(), c16716aM73191a.m73199b());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo72961c(T t) {
    }

    /* JADX INFO: renamed from: d */
    public int mo72962d(T t) {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public Context m72963d() {
        return this.f62028b;
    }

    /* JADX INFO: renamed from: d */
    public String m72964d(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY) : null;
        if (!TextUtils.isEmpty(stringExtra)) {
            return stringExtra;
        }
        String strM72422a = C16571c.m72422a(m72963d());
        DebugLogger.m72305e("AbstractMessageHandler", "force get deviceId " + strM72422a);
        return strM72422a;
    }

    /* JADX INFO: renamed from: e */
    public final String m72965e() {
        String strM72952b = null;
        for (int i = 0; i < 2; i++) {
            strM72952b = m72952b();
            if (!TextUtils.isEmpty(strM72952b)) {
                break;
            }
        }
        return strM72952b;
    }

    /* JADX INFO: renamed from: e */
    public String m72966e(Intent intent) {
        return intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_TASK_ID);
    }

    /* JADX INFO: renamed from: e */
    public void mo72967e(T t) {
    }

    /* JADX INFO: renamed from: f */
    public String m72968f(Intent intent) {
        return intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_SEQ_ID);
    }

    /* JADX INFO: renamed from: f */
    public void mo72969f(T t) {
    }

    /* JADX INFO: renamed from: g */
    public String m72970g(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_SERVICE_DEFAULT_PACKAGE_NAME);
        return TextUtils.isEmpty(stringExtra) ? m72963d().getPackageName() : stringExtra;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo72971g(T t) {
        return true;
    }

    /* JADX INFO: renamed from: h */
    public String m72972h(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_TASK_TIMES_TAMP);
        DebugLogger.m72307i("AbstractMessageHandler", "receive push timestamp from pushservice " + stringExtra);
        return TextUtils.isEmpty(stringExtra) ? String.valueOf(System.currentTimeMillis() / 1000) : stringExtra;
    }

    /* JADX INFO: renamed from: i */
    public boolean m72973i(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra(PushConstants.MZ_PUSH_WHITE_LIST, false);
        DebugLogger.m72307i("AbstractMessageHandler", "receive push whiteList from pushservice " + booleanExtra);
        return booleanExtra;
    }

    /* JADX INFO: renamed from: j */
    public long m72974j(Intent intent) {
        long longExtra = intent.getLongExtra(PushConstants.MZ_PUSH_DELAYED_REPORT_MILLIS, 0L);
        DebugLogger.m72307i("AbstractMessageHandler", "receive push delayedReportMillis from pushservice " + longExtra);
        return longExtra;
    }

    /* JADX INFO: renamed from: k */
    public String m72975k(Intent intent) {
        return intent.getStringExtra("method");
    }
}
