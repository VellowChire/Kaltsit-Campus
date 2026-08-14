package com.meizu.cloud.pushsdk.platform.p1215b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.p1214a.C16724a;
import com.meizu.cloud.pushsdk.util.C16735b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.b.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16730d extends AbstractC16729c<SubAliasStatus> {

    /* JADX INFO: renamed from: h */
    public String f62154h;

    /* JADX INFO: renamed from: i */
    public int f62155i;

    /* JADX INFO: renamed from: j */
    public String f62156j;

    /* JADX INFO: renamed from: k */
    public final Map<String, Boolean> f62157k;

    public C16730d(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, null, c16724a, scheduledExecutorService);
    }

    public C16730d(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this(context, c16724a, scheduledExecutorService);
        this.f62150g = z;
    }

    public C16730d(Context context, String str, String str2, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c16724a, scheduledExecutorService);
        this.f62157k = new HashMap();
    }

    public C16730d(Context context, String str, String str2, String str3, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this(context, str, str2, c16724a, scheduledExecutorService);
        this.f62154h = str3;
    }

    /* JADX INFO: renamed from: b */
    private void m73279b(boolean z) {
        this.f62157k.put(this.f62147d + "_" + this.f62155i, Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: a */
    public void m73280a(int i) {
        this.f62155i = i;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo73248a(SubAliasStatus subAliasStatus) {
        PlatformMessageSender.m73206a(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), subAliasStatus);
    }

    /* JADX INFO: renamed from: a */
    public void m73282a(String str) {
        this.f62156j = str;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a */
    public boolean mo73251a() {
        return (TextUtils.isEmpty(this.f62145b) || TextUtils.isEmpty(this.f62146c) || TextUtils.isEmpty(this.f62154h)) ? false : true;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: c */
    public Intent mo73253c() {
        if (this.f62155i == 2) {
            return null;
        }
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f62145b);
        intent.putExtra("app_key", this.f62146c);
        intent.putExtra("strategy_package_name", this.f62144a.getPackageName());
        intent.putExtra("push_id", this.f62154h);
        intent.putExtra("strategy_type", mo73257g());
        intent.putExtra("strategy_child_type", this.f62155i);
        intent.putExtra("strategy_params", this.f62156j);
        return intent;
    }

    /* JADX INFO: renamed from: e */
    public void m73283e(String str) {
        this.f62154h = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m73284f(String str) {
        C16735b.m73349h(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), str);
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: g */
    public int mo73257g() {
        return 8;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public SubAliasStatus mo73252b() {
        String str;
        SubAliasStatus subAliasStatus = new SubAliasStatus();
        subAliasStatus.setCode(C4691b.f13849d);
        if (TextUtils.isEmpty(this.f62145b)) {
            str = "appId not empty";
        } else {
            if (!TextUtils.isEmpty(this.f62146c)) {
                if (TextUtils.isEmpty(this.f62154h)) {
                    str = "pushId not empty";
                }
                return subAliasStatus;
            }
            str = "appKey not empty";
        }
        subAliasStatus.setMessage(str);
        return subAliasStatus;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SubAliasStatus mo73255e() {
        C16585c c16585cM73223c;
        SubAliasStatus subAliasStatus = new SubAliasStatus();
        subAliasStatus.setPushId(this.f62154h);
        String str = "";
        subAliasStatus.setMessage("");
        int i = this.f62155i;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    subAliasStatus.setAlias(m73288o());
                    subAliasStatus.setCode(BasicPushStatus.SUCCESS_CODE);
                }
            } else {
                if (!TextUtils.isEmpty(m73288o()) || m73289p()) {
                    m73279b(true);
                    if (m73290q()) {
                        m73284f("");
                    }
                    c16585cM73223c = this.f62148e.m73225d(this.f62145b, this.f62146c, this.f62154h, this.f62156j);
                    if (c16585cM73223c != null) {
                        if (c16585cM73223c.m72545b()) {
                            subAliasStatus = new SubAliasStatus((String) c16585cM73223c.m72543a());
                            DebugLogger.m72305e("Strategy", "network subAliasStatus " + subAliasStatus);
                            if (BasicPushStatus.SUCCESS_CODE.equals(subAliasStatus.getCode())) {
                                m73279b(false);
                            }
                        } else {
                            C16588a c16588aM72546c = c16585cM73223c.m72546c();
                            if (c16588aM72546c.m72547a() != null) {
                                DebugLogger.m72305e("Strategy", "status code=" + c16588aM72546c.m72550b() + " data=" + c16588aM72546c.m72547a());
                            }
                            subAliasStatus.setCode(String.valueOf(c16588aM72546c.m72550b()));
                            subAliasStatus.setMessage(c16588aM72546c.m72552c());
                            DebugLogger.m72305e("Strategy", "subAliasStatus " + subAliasStatus);
                        }
                    }
                    return subAliasStatus;
                }
                subAliasStatus.setCode(BasicPushStatus.SUCCESS_CODE);
                subAliasStatus.setAlias(str);
            }
        } else {
            if (!this.f62156j.equals(m73288o()) || m73289p()) {
                m73279b(true);
                if (m73290q()) {
                    m73284f(this.f62156j);
                }
                c16585cM73223c = this.f62148e.m73223c(this.f62145b, this.f62146c, this.f62154h, this.f62156j);
                if (c16585cM73223c != null) {
                }
                return subAliasStatus;
            }
            subAliasStatus.setCode(BasicPushStatus.SUCCESS_CODE);
            str = this.f62156j;
            subAliasStatus.setAlias(str);
        }
        c16585cM73223c = null;
        if (c16585cM73223c != null) {
        }
        return subAliasStatus;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public SubAliasStatus mo73256f() {
        if (this.f62155i != 2) {
            return null;
        }
        SubAliasStatus subAliasStatus = new SubAliasStatus();
        subAliasStatus.setCode(BasicPushStatus.SUCCESS_CODE);
        subAliasStatus.setPushId(this.f62154h);
        subAliasStatus.setAlias(m73288o());
        subAliasStatus.setMessage("check alias success");
        return subAliasStatus;
    }

    /* JADX INFO: renamed from: o */
    public final String m73288o() {
        return C16735b.m73347g(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName());
    }

    /* JADX INFO: renamed from: p */
    public final boolean m73289p() {
        Boolean bool = this.f62157k.get(this.f62147d + "_" + this.f62155i);
        return bool == null || bool.booleanValue();
    }

    /* JADX INFO: renamed from: q */
    public final boolean m73290q() {
        return !this.f62149f && PushConstants.PUSH_PACKAGE_NAME.equals(this.f62147d);
    }
}
