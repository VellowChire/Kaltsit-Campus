package com.octopus.p1218ad;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.RequiresPermission;
import com.kuaishou.weapon.p887p0.C12995g;
import com.octopus.p1218ad.AdRequest;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.p1264e.C17292f;
import com.octopus.p1218ad.internal.video.VideoStateListener;
import com.octopus.p1218ad.listener.OnCpaListener;
import com.octopus.p1218ad.model.ShakeValue;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class RewardVideoAd implements IBidding, IRewardVideoAd {

    /* JADX INFO: renamed from: a */
    private final C17292f f62288a;

    @RequiresPermission(C12995g.f54640a)
    public RewardVideoAd(Context context, String str, RewardVideoAdListener rewardVideoAdListener) {
        this(context, str, rewardVideoAdListener, "");
    }

    @RequiresPermission(C12995g.f54640a)
    public RewardVideoAd(Context context, String str, RewardVideoAdListener rewardVideoAdListener, String str2) {
        C17292f c17292f = new C17292f(context == null ? C17306q.m75560a().m75598l() : context, EnumC17305p.REWARD, false, str2);
        this.f62288a = c17292f;
        c17292f.setAdSlotId(str);
        c17292f.setRewardVideoAdListener(rewardVideoAdListener);
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    public void destroy() {
        this.f62288a.destroy();
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    public int getPrice() {
        return this.f62288a.getPrice();
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    public String getTagId() {
        return this.f62288a.getTagId();
    }

    public ShakeValue getShakeValue() {
        C17292f c17292f = this.f62288a;
        if (c17292f != null) {
            return c17292f.getShakeValue();
        }
        return null;
    }

    public Map<String, Object> getMediaExtraInfo() {
        C17292f c17292f = this.f62288a;
        if (c17292f != null) {
            return c17292f.getMediaExtraInfo();
        }
        return Collections.emptyMap();
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendWinNotice(int i) {
        C17292f c17292f = this.f62288a;
        if (c17292f == null) {
            return;
        }
        c17292f.sendWinNotice(i);
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendLossNotice(int i, String str, String str2) {
        C17292f c17292f = this.f62288a;
        if (c17292f == null) {
            return;
        }
        c17292f.sendLossNotice(i, str, str2);
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    public boolean isLoaded() {
        return this.f62288a.m75449f();
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    public void setAdSlotId(String str) {
        this.f62288a.setAdSlotId(str);
    }

    public void openAdInNativeBrowser(boolean z) {
        this.f62288a.m75442c(z);
    }

    public void setExtraData(String str) {
        this.f62288a.setExtraData(str);
    }

    public void setUserId(String str) {
        this.f62288a.setUserId(str);
    }

    public void setChannel(String str) {
        this.f62288a.setChannel(str);
    }

    public String getRequestId() {
        return this.f62288a.getRequestId();
    }

    public void setRequestId(String str) {
        this.f62288a.setRequestId(str);
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    @RequiresPermission(C12995g.f54640a)
    public void loadAd() {
        this.f62288a.mo75435a(new AdRequest.Builder().build().m73422a());
    }

    public void setOnSensorListener(OnSensorListener onSensorListener) {
        C17292f c17292f = this.f62288a;
        if (c17292f == null) {
            return;
        }
        c17292f.setOnSensorListener(onSensorListener);
    }

    public void setOnCpaListener(OnCpaListener onCpaListener) {
        C17292f c17292f = this.f62288a;
        if (c17292f == null) {
            return;
        }
        c17292f.setOnCpaListener(onCpaListener);
    }

    public void setVideoStateListener(VideoStateListener videoStateListener) {
        C17292f c17292f = this.f62288a;
        if (c17292f == null) {
            return;
        }
        c17292f.setVideoStateListener(videoStateListener);
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    public void pause() {
        this.f62288a.m75502t();
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    public void resume() {
        this.f62288a.m75503u();
    }

    public boolean isValid() {
        return isLoaded() && this.f62288a.m75450g();
    }

    @Override // com.octopus.p1218ad.IRewardVideoAd
    public void show(Activity activity) {
        if (isLoaded()) {
            this.f62288a.mo75422a(activity);
        }
    }
}
