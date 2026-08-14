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
public final class FullScreenVideoAd implements AdLifeControl, IBidding {

    /* JADX INFO: renamed from: a */
    private final C17292f f62275a;

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onCreateLifeCycle() {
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
    public FullScreenVideoAd(Context context, String str, FullScreenVideoAdListener fullScreenVideoAdListener) {
        this(context, str, fullScreenVideoAdListener, "");
    }

    @RequiresPermission(C12995g.f54640a)
    public FullScreenVideoAd(Context context, String str, FullScreenVideoAdListener fullScreenVideoAdListener, String str2) {
        C17292f c17292f = new C17292f(context == null ? C17306q.m75560a().m75598l() : context, EnumC17305p.FULLSCREEN, false, str2);
        this.f62275a = c17292f;
        c17292f.setAdSlotId(str);
        c17292f.setFullScreenVideoAdListener(fullScreenVideoAdListener);
    }

    public int getPrice() {
        return this.f62275a.getPrice();
    }

    public String getTagId() {
        return this.f62275a.getTagId();
    }

    public ShakeValue getShakeValue() {
        C17292f c17292f = this.f62275a;
        if (c17292f != null) {
            return c17292f.getShakeValue();
        }
        return null;
    }

    public Map<String, Object> getMediaExtraInfo() {
        C17292f c17292f = this.f62275a;
        if (c17292f != null) {
            return c17292f.getMediaExtraInfo();
        }
        return Collections.emptyMap();
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendWinNotice(int i) {
        C17292f c17292f = this.f62275a;
        if (c17292f == null) {
            return;
        }
        c17292f.sendWinNotice(i);
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendLossNotice(int i, String str, String str2) {
        C17292f c17292f = this.f62275a;
        if (c17292f == null) {
            return;
        }
        c17292f.sendLossNotice(i, str, str2);
    }

    public String getAdSlotId() {
        return this.f62275a.getAdSlotId();
    }

    public boolean isLoaded() {
        return this.f62275a.m75449f();
    }

    public boolean isLoading() {
        return this.f62275a.m75453j();
    }

    @RequiresPermission(C12995g.f54640a)
    public void loadAd() {
        this.f62275a.mo75435a(new AdRequest.Builder().build().m73422a());
    }

    @RequiresPermission(C12995g.f54640a)
    public void loadAd(AdRequest adRequest) {
        this.f62275a.mo75435a(adRequest.m73422a());
    }

    public boolean isValid() {
        return isLoaded() && this.f62275a.m75450g();
    }

    public void show(Activity activity) {
        this.f62275a.mo75422a(activity);
    }

    public void setOnSensorListener(OnSensorListener onSensorListener) {
        C17292f c17292f = this.f62275a;
        if (c17292f == null) {
            return;
        }
        c17292f.setOnSensorListener(onSensorListener);
    }

    public void setOnCpaListener(OnCpaListener onCpaListener) {
        C17292f c17292f = this.f62275a;
        if (c17292f == null) {
            return;
        }
        c17292f.setOnCpaListener(onCpaListener);
    }

    public void setVideoStateListener(VideoStateListener videoStateListener) {
        C17292f c17292f = this.f62275a;
        if (c17292f == null) {
            return;
        }
        c17292f.setVideoStateListener(videoStateListener);
    }

    public void setChannel(String str) {
        this.f62275a.setChannel(str);
    }

    public String getRequestId() {
        return this.f62275a.getRequestId();
    }

    public void setRequestId(String str) {
        this.f62275a.setRequestId(str);
    }

    public void openAdInNativeBrowser(boolean z) {
        this.f62275a.setOpensNativeBrowser(z);
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onDestroyLifeCycle() {
        this.f62275a.onDestroyLifeCycle();
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void cancel() {
        this.f62275a.cancel();
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void destroy() {
        onDestroyLifeCycle();
        cancel();
    }
}
