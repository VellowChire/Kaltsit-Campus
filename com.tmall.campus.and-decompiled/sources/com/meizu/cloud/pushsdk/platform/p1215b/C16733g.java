package com.meizu.cloud.pushsdk.platform.p1215b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.p1182b.C16571c;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.cloud.pushsdk.platform.p1214a.C16724a;
import com.meizu.cloud.pushsdk.util.C16735b;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.b.g */
/* JADX INFO: loaded from: classes5.dex */
public class C16733g extends AbstractC16729c<UnRegisterStatus> {
    public C16733g(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, c16724a, scheduledExecutorService);
    }

    public C16733g(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this(context, c16724a, scheduledExecutorService);
        this.f62150g = z;
    }

    public C16733g(Context context, String str, String str2, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c16724a, scheduledExecutorService);
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo73248a(UnRegisterStatus unRegisterStatus) {
        PlatformMessageSender.m73208a(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), unRegisterStatus);
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a */
    public boolean mo73251a() {
        return (TextUtils.isEmpty(this.f62145b) || TextUtils.isEmpty(this.f62146c)) ? false : true;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: c */
    public Intent mo73253c() {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f62145b);
        intent.putExtra("app_key", this.f62146c);
        intent.putExtra("strategy_package_name", this.f62144a.getPackageName());
        intent.putExtra("strategy_type", mo73257g());
        return intent;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: g */
    public int mo73257g() {
        return 32;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public UnRegisterStatus mo73252b() {
        String str;
        UnRegisterStatus unRegisterStatus = new UnRegisterStatus();
        unRegisterStatus.setCode(C4691b.f13849d);
        if (!TextUtils.isEmpty(this.f62145b)) {
            str = TextUtils.isEmpty(this.f62146c) ? "appKey not empty" : "appId not empty";
            return unRegisterStatus;
        }
        unRegisterStatus.setMessage(str);
        return unRegisterStatus;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public UnRegisterStatus mo73255e() {
        UnRegisterStatus unRegisterStatus = new UnRegisterStatus();
        if (TextUtils.isEmpty(C16735b.m73322a(this.f62144a, this.f62147d))) {
            unRegisterStatus.setCode(BasicPushStatus.SUCCESS_CODE);
            unRegisterStatus.setMessage("already unRegister PushId,don't unRegister frequently");
            unRegisterStatus.setIsUnRegisterSuccess(true);
        } else {
            C16585c c16585cM73220b = this.f62148e.m73220b(this.f62145b, this.f62146c, C16571c.m72422a(this.f62144a));
            if (c16585cM73220b.m72545b()) {
                unRegisterStatus = new UnRegisterStatus((String) c16585cM73220b.m72543a());
                DebugLogger.m72305e("Strategy", "network unRegisterStatus " + unRegisterStatus);
                if (BasicPushStatus.SUCCESS_CODE.equals(unRegisterStatus.getCode())) {
                    C16735b.m73348g(this.f62144a, "", this.f62147d);
                }
            } else {
                C16588a c16588aM72546c = c16585cM73220b.m72546c();
                if (c16588aM72546c.m72547a() != null) {
                    DebugLogger.m72305e("Strategy", "status code=" + c16588aM72546c.m72550b() + " data=" + c16588aM72546c.m72547a());
                }
                unRegisterStatus.setCode(String.valueOf(c16588aM72546c.m72550b()));
                unRegisterStatus.setMessage(c16588aM72546c.m72552c());
                DebugLogger.m72305e("Strategy", "unRegisterStatus " + unRegisterStatus);
            }
        }
        return unRegisterStatus;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public UnRegisterStatus mo73256f() {
        return null;
    }
}
