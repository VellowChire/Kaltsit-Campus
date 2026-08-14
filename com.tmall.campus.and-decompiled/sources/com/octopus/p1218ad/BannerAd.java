package com.octopus.p1218ad;

import android.content.Context;
import androidx.annotation.RequiresPermission;
import com.kuaishou.weapon.p887p0.C12995g;
import com.octopus.p1218ad.AdRequest;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.p1259b.C17227c;

/* JADX INFO: loaded from: classes6.dex */
public final class BannerAd implements AdLifeControl, IBidding {

    /* JADX INFO: renamed from: a */
    private final C17227c f62260a;

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onCreateLifeCycle() {
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onDestroyLifeCycle() {
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onPauseLifeCycle() {
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onRestartLifeCycle() {
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onResumeLifeCycle() {
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onStartLifeCycle() {
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onStopLifeCycle() {
    }

    @RequiresPermission(C12995g.f54640a)
    public BannerAd(Context context, String str, BannerAdListener bannerAdListener) {
        this(context, str, bannerAdListener, "");
    }

    @RequiresPermission(C12995g.f54640a)
    public BannerAd(Context context, String str, NativeAdListener nativeAdListener, String str2) {
        C17227c c17227c = new C17227c(context == null ? C17306q.m75560a().m75598l() : context, str, EnumC17305p.BANNER, str2);
        this.f62260a = c17227c;
        c17227c.m74754a(nativeAdListener);
    }

    public int getPrice() {
        C17227c c17227c = this.f62260a;
        if (c17227c == null) {
            return 0;
        }
        return c17227c.m74763e();
    }

    public String getTagId() {
        C17227c c17227c = this.f62260a;
        if (c17227c == null) {
            return null;
        }
        return c17227c.m74765f();
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendWinNotice(int i) {
        C17227c c17227c = this.f62260a;
        if (c17227c == null) {
            return;
        }
        c17227c.sendWinNotice(i);
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendLossNotice(int i, String str, String str2) {
        C17227c c17227c = this.f62260a;
        if (c17227c == null) {
            return;
        }
        c17227c.sendLossNotice(i, str, str2);
    }

    @RequiresPermission(C12995g.f54640a)
    public void loadAd() {
        this.f62260a.m74756a(new AdRequest.Builder().build().m73422a());
    }

    public boolean isLoaded() {
        return this.f62260a.m74767g();
    }

    public boolean isValid() {
        return isLoaded() && this.f62260a.m74768h();
    }

    public String getAdSlotId() {
        return this.f62260a.m74761d();
    }

    public void setAdSlotId(String str) {
        this.f62260a.m74757b(str);
    }

    public void setChannel(String str) {
        this.f62260a.m74762d(str);
    }

    public String getRequestId() {
        return this.f62260a.m74769i();
    }

    public void setRequestId(String str) {
        this.f62260a.m74764e(str);
    }

    public void openAdInNativeBrowser(boolean z) {
        this.f62260a.m74758b(z);
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void cancel() {
        C17227c c17227c = this.f62260a;
        if (c17227c != null) {
            c17227c.m74773m();
            this.f62260a.f63318b.m75040a();
        }
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void destroy() {
        cancel();
    }
}
