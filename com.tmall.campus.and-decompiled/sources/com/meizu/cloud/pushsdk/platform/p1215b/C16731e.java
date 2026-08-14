package com.meizu.cloud.pushsdk.platform.p1215b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.p1214a.C16724a;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.b.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16731e extends AbstractC16729c<SubTagsStatus> {

    /* JADX INFO: renamed from: h */
    public String f62158h;

    /* JADX INFO: renamed from: i */
    public int f62159i;

    /* JADX INFO: renamed from: j */
    public String f62160j;

    public C16731e(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, null, c16724a, scheduledExecutorService);
    }

    public C16731e(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this(context, c16724a, scheduledExecutorService);
        this.f62150g = z;
    }

    public C16731e(Context context, String str, String str2, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c16724a, scheduledExecutorService);
        this.f62159i = 3;
    }

    public C16731e(Context context, String str, String str2, String str3, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this(context, str, str2, c16724a, scheduledExecutorService);
        this.f62158h = str3;
    }

    /* JADX INFO: renamed from: a */
    public void m73291a(int i) {
        this.f62159i = i;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo73248a(SubTagsStatus subTagsStatus) {
        PlatformMessageSender.m73207a(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), subTagsStatus);
    }

    /* JADX INFO: renamed from: a */
    public void m73293a(String str) {
        this.f62160j = str;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a */
    public boolean mo73251a() {
        return (TextUtils.isEmpty(this.f62145b) || TextUtils.isEmpty(this.f62146c) || TextUtils.isEmpty(this.f62158h)) ? false : true;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: c */
    public Intent mo73253c() {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f62145b);
        intent.putExtra("app_key", this.f62146c);
        intent.putExtra("strategy_package_name", this.f62144a.getPackageName());
        intent.putExtra("push_id", this.f62158h);
        intent.putExtra("strategy_type", mo73257g());
        intent.putExtra("strategy_child_type", this.f62159i);
        intent.putExtra("strategy_params", this.f62160j);
        return intent;
    }

    /* JADX INFO: renamed from: e */
    public void m73294e(String str) {
        this.f62158h = str;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: g */
    public int mo73257g() {
        return 4;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public SubTagsStatus mo73252b() {
        String str;
        SubTagsStatus subTagsStatus = new SubTagsStatus();
        subTagsStatus.setCode(C4691b.f13849d);
        if (TextUtils.isEmpty(this.f62145b)) {
            str = "appId not empty";
        } else {
            if (!TextUtils.isEmpty(this.f62146c)) {
                if (TextUtils.isEmpty(this.f62158h)) {
                    str = "pushId not empty";
                }
                return subTagsStatus;
            }
            str = "appKey not empty";
        }
        subTagsStatus.setMessage(str);
        return subTagsStatus;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public SubTagsStatus mo73255e() {
        StringBuilder sb;
        String str;
        SubTagsStatus subTagsStatus = new SubTagsStatus();
        int i = this.f62159i;
        C16585c c16585cM73226e = i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : this.f62148e.m73226e(this.f62145b, this.f62146c, this.f62158h) : this.f62148e.m73224d(this.f62145b, this.f62146c, this.f62158h) : this.f62148e.m73221b(this.f62145b, this.f62146c, this.f62158h, this.f62160j) : this.f62148e.m73218a(this.f62145b, this.f62146c, this.f62158h, this.f62160j);
        if (c16585cM73226e == null) {
            DebugLogger.m72305e("Strategy", "network anResponse is null");
            return null;
        }
        if (c16585cM73226e.m72545b()) {
            subTagsStatus = new SubTagsStatus((String) c16585cM73226e.m72543a());
            sb = new StringBuilder();
            str = "network subTagsStatus ";
        } else {
            C16588a c16588aM72546c = c16585cM73226e.m72546c();
            if (c16588aM72546c.m72547a() != null) {
                DebugLogger.m72305e("Strategy", "status code=" + c16588aM72546c.m72550b() + " data=" + c16588aM72546c.m72547a());
            }
            subTagsStatus.setCode(String.valueOf(c16588aM72546c.m72550b()));
            subTagsStatus.setMessage(c16588aM72546c.m72552c());
            sb = new StringBuilder();
            str = "subTagsStatus ";
        }
        sb.append(str);
        sb.append(subTagsStatus);
        DebugLogger.m72305e("Strategy", sb.toString());
        return subTagsStatus;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public SubTagsStatus mo73256f() {
        return null;
    }
}
