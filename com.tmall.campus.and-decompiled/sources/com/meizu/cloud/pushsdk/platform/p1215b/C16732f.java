package com.meizu.cloud.pushsdk.platform.p1215b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.p1214a.C16724a;
import com.meizu.cloud.pushsdk.util.C16735b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.b.f */
/* JADX INFO: loaded from: classes5.dex */
public class C16732f extends AbstractC16729c<PushSwitchStatus> {

    /* JADX INFO: renamed from: h */
    public String f62161h;

    /* JADX INFO: renamed from: i */
    public int f62162i;

    /* JADX INFO: renamed from: j */
    public boolean f62163j;

    /* JADX INFO: renamed from: k */
    public final Map<String, Boolean> f62164k;

    public C16732f(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, null, c16724a, scheduledExecutorService);
    }

    public C16732f(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this(context, c16724a, scheduledExecutorService);
        this.f62150g = z;
    }

    public C16732f(Context context, String str, String str2, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c16724a, scheduledExecutorService);
        this.f62162i = 0;
        this.f62164k = new HashMap();
    }

    public C16732f(Context context, String str, String str2, String str3, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this(context, str, str2, c16724a, scheduledExecutorService);
        this.f62161h = str3;
    }

    /* JADX INFO: renamed from: p */
    private boolean m73298p() {
        return C16735b.m73343e(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName());
    }

    /* JADX INFO: renamed from: q */
    private boolean m73299q() {
        return C16735b.m73345f(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName());
    }

    /* JADX INFO: renamed from: a */
    public void m73300a(int i) {
        this.f62162i = i;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo73248a(PushSwitchStatus pushSwitchStatus) {
        PlatformMessageSender.m73204a(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), pushSwitchStatus);
    }

    /* JADX INFO: renamed from: a */
    public void m73302a(String str) {
        this.f62161h = str;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a */
    public boolean mo73251a() {
        return (TextUtils.isEmpty(this.f62145b) || TextUtils.isEmpty(this.f62146c) || TextUtils.isEmpty(this.f62161h)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final C16585c<String> m73303b(PushSwitchStatus pushSwitchStatus) {
        boolean zM73298p;
        boolean zM73313r;
        boolean zM73298p2;
        int i = this.f62162i;
        if (i != 0) {
            if (i == 1) {
                pushSwitchStatus.setMessage("SWITCH_THROUGH_MESSAGE");
                if (m73313r() != this.f62163j || m73315t()) {
                    m73308f(true);
                    m73306d(this.f62163j);
                    return this.f62148e.m73216a(this.f62145b, this.f62146c, this.f62161h, this.f62162i, this.f62163j);
                }
                zM73298p2 = m73298p();
            } else {
                if (i != 2) {
                    if (i == 3) {
                        pushSwitchStatus.setMessage("SWITCH_ALL");
                        if (m73298p() != this.f62163j || m73313r() != this.f62163j || m73315t()) {
                            m73308f(true);
                            m73307e(this.f62163j);
                            return this.f62148e.m73219a(this.f62145b, this.f62146c, this.f62161h, this.f62163j);
                        }
                        zM73298p2 = this.f62163j;
                    }
                    return null;
                }
                pushSwitchStatus.setMessage("CHECK_PUSH");
                if (!m73299q() || !m73314s() || m73315t()) {
                    m73308f(true);
                    return this.f62148e.m73222c(this.f62145b, this.f62146c, this.f62161h);
                }
                zM73298p = m73298p();
                pushSwitchStatus.setSwitchNotificationMessage(zM73298p);
                zM73313r = m73313r();
            }
            pushSwitchStatus.setSwitchNotificationMessage(zM73298p2);
            zM73313r = this.f62163j;
        } else {
            pushSwitchStatus.setMessage("SWITCH_NOTIFICATION");
            if (m73298p() != this.f62163j || m73315t()) {
                m73308f(true);
                m73305c(this.f62163j);
                return this.f62148e.m73216a(this.f62145b, this.f62146c, this.f62161h, this.f62162i, this.f62163j);
            }
            zM73298p = this.f62163j;
            pushSwitchStatus.setSwitchNotificationMessage(zM73298p);
            zM73313r = m73313r();
        }
        pushSwitchStatus.setSwitchThroughMessage(zM73313r);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m73304b(boolean z) {
        this.f62163j = z;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: c */
    public Intent mo73253c() {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f62145b);
        intent.putExtra("app_key", this.f62146c);
        intent.putExtra("strategy_package_name", this.f62144a.getPackageName());
        intent.putExtra("push_id", this.f62161h);
        intent.putExtra("strategy_type", mo73257g());
        intent.putExtra("strategy_child_type", this.f62162i);
        intent.putExtra("strategy_params", this.f62163j ? "1" : "0");
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public final void m73305c(boolean z) {
        C16735b.m73331a(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), z);
    }

    /* JADX INFO: renamed from: d */
    public final void m73306d(boolean z) {
        C16735b.m73336b(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), z);
    }

    /* JADX INFO: renamed from: e */
    public final void m73307e(boolean z) {
        C16735b.m73331a(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), z);
        C16735b.m73336b(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), z);
    }

    /* JADX INFO: renamed from: f */
    public final void m73308f(boolean z) {
        this.f62164k.put(this.f62147d + "_" + this.f62162i, Boolean.valueOf(z));
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: g */
    public int mo73257g() {
        return 16;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus mo73252b() {
        String str;
        PushSwitchStatus pushSwitchStatus = new PushSwitchStatus();
        pushSwitchStatus.setCode(C4691b.f13849d);
        if (TextUtils.isEmpty(this.f62145b)) {
            str = "appId not empty";
        } else {
            if (!TextUtils.isEmpty(this.f62146c)) {
                if (TextUtils.isEmpty(this.f62161h)) {
                    str = "pushId not empty";
                }
                return pushSwitchStatus;
            }
            str = "appKey not empty";
        }
        pushSwitchStatus.setMessage(str);
        return pushSwitchStatus;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus mo73255e() {
        PushSwitchStatus pushSwitchStatus = new PushSwitchStatus();
        pushSwitchStatus.setPushId(this.f62161h);
        pushSwitchStatus.setCode(BasicPushStatus.SUCCESS_CODE);
        C16585c<String> c16585cM73303b = m73303b(pushSwitchStatus);
        if (c16585cM73303b != null) {
            if (c16585cM73303b.m72545b()) {
                PushSwitchStatus pushSwitchStatus2 = new PushSwitchStatus(c16585cM73303b.m72543a());
                DebugLogger.m72305e("Strategy", "network pushSwitchStatus " + pushSwitchStatus2);
                if (BasicPushStatus.SUCCESS_CODE.equals(pushSwitchStatus.getCode())) {
                    m73308f(false);
                    DebugLogger.m72305e("Strategy", "update local switch preference");
                    pushSwitchStatus.setSwitchNotificationMessage(pushSwitchStatus2.isSwitchNotificationMessage());
                    pushSwitchStatus.setSwitchThroughMessage(pushSwitchStatus2.isSwitchThroughMessage());
                    m73305c(pushSwitchStatus2.isSwitchNotificationMessage());
                    m73306d(pushSwitchStatus2.isSwitchThroughMessage());
                }
            } else {
                C16588a c16588aM72546c = c16585cM73303b.m72546c();
                if (c16588aM72546c.m72547a() != null) {
                    DebugLogger.m72305e("Strategy", "status code=" + c16588aM72546c.m72550b() + " data=" + c16588aM72546c.m72547a());
                }
                pushSwitchStatus.setCode(String.valueOf(c16588aM72546c.m72550b()));
                pushSwitchStatus.setMessage(c16588aM72546c.m72552c());
                DebugLogger.m72305e("Strategy", "pushSwitchStatus " + pushSwitchStatus);
            }
        }
        DebugLogger.m72305e("Strategy", "enableRpc " + this.f62150g + " isSupportRemoteInvoke " + this.f62149f);
        if (this.f62150g && !this.f62149f) {
            m73312o();
        }
        return pushSwitchStatus;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus mo73256f() {
        int i = this.f62162i;
        if (i == 0) {
            m73305c(this.f62163j);
            return null;
        }
        if (i == 1) {
            m73306d(this.f62163j);
            return null;
        }
        if (i != 2 && i != 3) {
            return null;
        }
        m73307e(this.f62163j);
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final void m73312o() {
        int i = this.f62162i;
        if (i == 0 || i == 1) {
            PlatformMessageSender.m73202a(this.f62144a, i, this.f62163j, this.f62147d);
        } else {
            if (i != 3) {
                return;
            }
            PlatformMessageSender.m73202a(this.f62144a, 0, this.f62163j, this.f62147d);
            PlatformMessageSender.m73202a(this.f62144a, 1, this.f62163j, this.f62147d);
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m73313r() {
        return C16735b.m73350h(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName());
    }

    /* JADX INFO: renamed from: s */
    public final boolean m73314s() {
        return C16735b.m73352i(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName());
    }

    /* JADX INFO: renamed from: t */
    public final boolean m73315t() {
        Boolean bool = this.f62164k.get(this.f62147d + "_" + this.f62162i);
        boolean z = bool == null || bool.booleanValue();
        DebugLogger.m72305e("Strategy", "isSyncPushStatus " + this.f62147d + " switch type->" + this.f62162i + " flag->" + z);
        return z;
    }
}
