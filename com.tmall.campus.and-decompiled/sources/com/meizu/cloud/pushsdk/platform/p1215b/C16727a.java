package com.meizu.cloud.pushsdk.platform.p1215b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.notification.p1213c.C16702b;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.p1214a.C16724a;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.b.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16727a extends AbstractC16729c {

    /* JADX INFO: renamed from: h */
    public int[] f62136h;

    /* JADX INFO: renamed from: i */
    public int f62137i;

    /* JADX INFO: renamed from: j */
    public String f62138j;

    public C16727a(Context context, String str, String str2, C16724a c16724a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c16724a, scheduledExecutorService);
        this.f62149f = MinSdkChecker.isSupportSetDrawableSmallIcon();
    }

    public C16727a(Context context, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this(context, null, null, null, scheduledExecutorService);
        this.f62150g = z;
    }

    /* JADX INFO: renamed from: a */
    public void m73247a(int i) {
        this.f62137i = i;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a */
    public void mo73248a(BasicPushStatus basicPushStatus) {
    }

    /* JADX INFO: renamed from: a */
    public void m73249a(String str) {
        this.f62138j = str;
    }

    /* JADX INFO: renamed from: a */
    public void m73250a(int... iArr) {
        this.f62136h = iArr;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: a */
    public boolean mo73251a() {
        int i = this.f62137i;
        if (i == 0) {
            return true;
        }
        int[] iArr = this.f62136h;
        if (iArr == null || iArr.length <= 0 || i != 1) {
            return i == 2 && !TextUtils.isEmpty(this.f62138j);
        }
        return true;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: b */
    public BasicPushStatus mo73252b() {
        return null;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: c */
    public Intent mo73253c() {
        Intent intent = new Intent();
        intent.putExtra("strategy_package_name", this.f62144a.getPackageName());
        intent.putExtra("strategy_type", mo73257g());
        intent.putExtra("strategy_child_type", this.f62137i);
        int i = this.f62137i;
        if (i == 2) {
            intent.putExtra("strategy_params", this.f62138j);
            return intent;
        }
        if (i == 1) {
            return null;
        }
        return intent;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: d */
    public Intent[] mo73254d() {
        int[] iArr = this.f62136h;
        if (iArr == null) {
            return null;
        }
        Intent[] intentArr = new Intent[iArr.length];
        for (int i = 0; i < this.f62136h.length; i++) {
            DebugLogger.m72307i("Strategy", "send notifyId " + this.f62136h[i] + " to PushManagerService");
            Intent intent = new Intent();
            intent.putExtra("strategy_package_name", this.f62144a.getPackageName());
            intent.putExtra("strategy_type", mo73257g());
            intent.putExtra("strategy_child_type", this.f62137i);
            intent.putExtra("strategy_params", "" + this.f62136h[i]);
            intentArr[i] = intent;
        }
        return intentArr;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: e */
    public BasicPushStatus mo73255e() {
        int i = this.f62137i;
        if (i == 0) {
            if (!MinSdkChecker.isSupportSetDrawableSmallIcon()) {
                DebugLogger.m72305e("Strategy", "android 6.0 blow so cancel all by context");
                C16702b.m73145a(this.f62144a);
            }
            C16702b.m73146a(this.f62144a, this.f62147d);
            return null;
        }
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            C16702b.m73148a(this.f62144a, this.f62147d, this.f62138j);
            return null;
        }
        int[] iArr = this.f62136h;
        if (iArr == null) {
            return null;
        }
        for (int i2 : iArr) {
            DebugLogger.m72305e("Strategy", "clear notifyId " + i2);
            C16702b.m73147a(this.f62144a, this.f62147d, i2);
        }
        return null;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: f */
    public BasicPushStatus mo73256f() {
        return null;
    }

    @Override // com.meizu.cloud.pushsdk.platform.p1215b.AbstractC16729c
    /* JADX INFO: renamed from: g */
    public int mo73257g() {
        return 64;
    }
}
