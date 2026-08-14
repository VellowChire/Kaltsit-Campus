package com.meizu.cloud.pushsdk.platform.p1215b;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.p1182b.C16571c;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.p1198a.C16631b;
import com.meizu.cloud.pushsdk.platform.C16723a;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.p1214a.C16724a;
import com.meizu.cloud.pushsdk.util.C16735b;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16728b extends AbstractC16729c<RegisterStatus> {

    /* JADX INFO: renamed from: h */
    public Handler f62139h;

    /* JADX INFO: renamed from: i */
    public ScheduledExecutorService f62140i;

    /* JADX INFO: renamed from: j */
    public int f62141j;

    public C16728b(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, c16724a, scheduledExecutorService);
        this.f62140i = (ScheduledExecutorService) C16631b.m72825a();
        this.f62139h = new Handler(context.getMainLooper()) { // from class: com.meizu.cloud.pushsdk.platform.b.b.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 0) {
                    C16728b.this.m73277m();
                }
            }
        };
    }

    public C16728b(Context context, C16724a c16724a, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this(context, c16724a, scheduledExecutorService);
        this.f62150g = z;
    }

    public C16728b(Context context, String str, String str2, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c16724a, scheduledExecutorService);
        this.f62141j = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m73259a(long j) {
        this.f62140i.schedule(new Runnable() { // from class: com.meizu.cloud.pushsdk.platform.b.b.2
            @Override // java.lang.Runnable
            public void run() {
                C16571c.m72422a(C16728b.this.f62144a);
                C16728b.this.f62139h.sendEmptyMessage(0);
            }
        }, j, TimeUnit.SECONDS);
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo73248a(RegisterStatus registerStatus) {
        PlatformMessageSender.m73205a(this.f62144a, !TextUtils.isEmpty(this.f62147d) ? this.f62147d : this.f62144a.getPackageName(), registerStatus);
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a */
    public boolean mo73251a() {
        DebugLogger.m72305e("Strategy", "isBrandMeizu " + MzSystemUtils.isBrandMeizu(this.f62144a));
        return (TextUtils.isEmpty(this.f62145b) || TextUtils.isEmpty(this.f62146c)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m73261a(String str, int i) {
        String strM72422a = C16571c.m72422a(this.f62144a);
        boolean zM73262a = m73262a(strM72422a, str, i);
        return zM73262a ? m73262a(strM72422a, C16723a.m73212a(str), i) : zM73262a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m73262a(String str, String str2, int i) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str2.startsWith(str) || System.currentTimeMillis() / 1000 > ((long) i);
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
        return 2;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public RegisterStatus mo73252b() {
        String str;
        RegisterStatus registerStatus = new RegisterStatus();
        registerStatus.setCode(C4691b.f13849d);
        if (!TextUtils.isEmpty(this.f62145b)) {
            str = TextUtils.isEmpty(this.f62146c) ? "appKey not empty" : "appId not empty";
            return registerStatus;
        }
        registerStatus.setMessage(str);
        return registerStatus;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public RegisterStatus mo73256f() {
        return null;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public RegisterStatus mo73255e() {
        RegisterStatus registerStatus = new RegisterStatus();
        String strM73322a = C16735b.m73322a(this.f62144a, this.f62147d);
        int iM73332b = C16735b.m73332b(this.f62144a, this.f62147d);
        if (m73261a(strM73322a, iM73332b)) {
            C16735b.m73348g(this.f62144a, "", this.f62147d);
            String strM72422a = C16571c.m72422a(this.f62144a);
            if (!TextUtils.isEmpty(strM72422a) || this.f62141j >= 3) {
                this.f62141j = 0;
                C16585c c16585cM73215a = this.f62148e.m73215a(this.f62145b, this.f62146c, strM72422a);
                if (c16585cM73215a.m72545b()) {
                    registerStatus = new RegisterStatus((String) c16585cM73215a.m72543a());
                    DebugLogger.m72305e("Strategy", "registerStatus " + registerStatus);
                    if (!TextUtils.isEmpty(registerStatus.getPushId())) {
                        C16735b.m73348g(this.f62144a, registerStatus.getPushId(), this.f62147d);
                        C16735b.m73324a(this.f62144a, (int) ((System.currentTimeMillis() / 1000) + ((long) registerStatus.getExpireTime())), this.f62147d);
                    }
                } else {
                    C16588a c16588aM72546c = c16585cM73215a.m72546c();
                    if (c16588aM72546c.m72547a() != null) {
                        DebugLogger.m72305e("Strategy", "status code=" + c16588aM72546c.m72550b() + " data=" + c16588aM72546c.m72547a());
                    }
                    registerStatus.setCode(String.valueOf(c16588aM72546c.m72550b()));
                    registerStatus.setMessage(c16588aM72546c.m72552c());
                    DebugLogger.m72305e("Strategy", "registerStatus " + registerStatus);
                }
            } else {
                DebugLogger.m72307i("Strategy", "after " + (this.f62141j * 10) + " seconds start register");
                m73259a((long) (this.f62141j * 10));
                this.f62141j = this.f62141j + 1;
                registerStatus.setCode("20000");
                registerStatus.setMessage("deviceId is empty");
            }
        } else {
            registerStatus.setCode(BasicPushStatus.SUCCESS_CODE);
            registerStatus.setMessage("already register PushId,don't register frequently");
            registerStatus.setPushId(strM73322a);
            registerStatus.setExpireTime((int) (((long) iM73332b) - (System.currentTimeMillis() / 1000)));
        }
        return registerStatus;
    }
}
