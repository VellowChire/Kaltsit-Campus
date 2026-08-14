package p007cj.mobile.p013jt.core;

import android.content.Context;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2310e1;

/* JADX INFO: renamed from: cj.mobile.jt.core.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2410a {

    /* JADX INFO: renamed from: a */
    public boolean f3523a = false;

    /* JADX INFO: renamed from: b */
    public boolean f3524b = false;

    /* JADX INFO: renamed from: a */
    public final void m1620a(Context context, JuTuiAdSlot juTuiAdSlot) {
        if (!JuTuiAdSdk.isInitComplete()) {
            C2168a.m1338b("请初始化广告SDK");
            return;
        }
        if (this.f3524b) {
            C2168a.m1344f("广告管理器已销毁，无法初始化");
            return;
        }
        if (this.f3523a) {
            C2168a.m1344f("一个广告对象不允许多次加载广告");
        } else if (juTuiAdSlot == null || C2310e1.m1476a(juTuiAdSlot.getSlotId()) || C2310e1.m1476a(AdSettings.getAppId())) {
            C2168a.m1344f("初始化参数错误");
        } else {
            mo1622b(context, juTuiAdSlot);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1622b(Context context, JuTuiAdSlot juTuiAdSlot);

    /* JADX INFO: renamed from: a */
    public final boolean m1621a() {
        if (this.f3524b) {
            return false;
        }
        return this.f3523a;
    }
}
