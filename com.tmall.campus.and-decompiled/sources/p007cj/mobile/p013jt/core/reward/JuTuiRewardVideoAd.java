package p007cj.mobile.p013jt.core.reward;

import android.app.Activity;
import android.content.Context;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2358y;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiRewardVideoAd {

    /* JADX INFO: renamed from: a */
    public final JuTuiAdSlot f3856a;

    /* JADX INFO: renamed from: b */
    public final JuTuiRewardVideoAdListener f3857b;

    /* JADX INFO: renamed from: c */
    public C2532e f3858c;

    public JuTuiRewardVideoAd(Context context, JuTuiAdSlot juTuiAdSlot, JuTuiRewardVideoAdListener juTuiRewardVideoAdListener) {
        this.f3856a = juTuiAdSlot;
        this.f3857b = juTuiRewardVideoAdListener;
        m1728a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m1728a(Context context) {
        C2532e c2532e = new C2532e();
        this.f3858c = c2532e;
        c2532e.m1620a(context, this.f3856a);
    }

    public final void destroy() {
        C2168a.m1335a("Destroying reward ad");
        C2532e c2532e = this.f3858c;
        if (c2532e != null) {
            c2532e.m1732b();
        }
    }

    public final boolean isValid() {
        C2532e c2532e = this.f3858c;
        if (c2532e != null) {
            return c2532e.m1733c();
        }
        return false;
    }

    public void loadAd() {
        if (!this.f3858c.m1621a()) {
            C2168a.m1338b("Reward Ad manager not initialized");
            return;
        }
        C2168a.m1335a("Loading reward ad");
        RunnableC2521a runnableC2521a = new RunnableC2521a(this);
        if (C2358y.m1559a()) {
            runnableC2521a.run();
        } else {
            C2358y.f3345a.post(runnableC2521a);
        }
    }

    public void show(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            C2168a.m1338b("Activity无效或已销毁");
            AdErrorCode adErrorCode = AdErrorCode.RENDER_INVALID_CONTAINER;
            JuTuiRewardVideoAdListener juTuiRewardVideoAdListener = this.f3857b;
            if (juTuiRewardVideoAdListener != null) {
                juTuiRewardVideoAdListener.onNoAd(new AdError.Builder().fromAdErrorCode(adErrorCode).build());
                return;
            }
            return;
        }
        C2532e c2532e = this.f3858c;
        if (c2532e != null && c2532e.m1621a()) {
            RunnableC2529b runnableC2529b = new RunnableC2529b(this, activity);
            if (C2358y.m1559a()) {
                runnableC2529b.run();
                return;
            } else {
                C2358y.f3345a.post(runnableC2529b);
                return;
            }
        }
        C2168a.m1338b("展示广告前请先初始化SDK");
        AdErrorCode adErrorCode2 = AdErrorCode.INIT_FAIL;
        JuTuiRewardVideoAdListener juTuiRewardVideoAdListener2 = this.f3857b;
        if (juTuiRewardVideoAdListener2 != null) {
            juTuiRewardVideoAdListener2.onNoAd(new AdError.Builder().fromAdErrorCode(adErrorCode2).build());
        }
    }
}
