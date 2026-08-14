package com.octopus.p1218ad;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.RequiresPermission;
import com.kuaishou.weapon.p887p0.C12995g;
import com.octopus.p1218ad.AdRequest;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.p1264e.C17293g;
import com.octopus.p1218ad.internal.video.VideoStateListener;
import com.octopus.p1218ad.listener.OnCpaListener;
import com.octopus.p1218ad.model.ShakeValue;
import com.octopus.p1218ad.utils.ThreadUtils;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class SplashAd implements AdLifeControl, IBidding {

    /* JADX INFO: renamed from: a */
    private final C17293g f62289a;

    @RequiresPermission(C12995g.f54640a)
    public SplashAd(Context context, String str, SplashAdListener splashAdListener) {
        this(context, str, null, splashAdListener, "");
    }

    @RequiresPermission(C12995g.f54640a)
    public SplashAd(Context context, String str, SplashAdListener splashAdListener, String str2) {
        this(context, str, null, splashAdListener, str2);
    }

    @RequiresPermission(C12995g.f54640a)
    public SplashAd(Context context, String str, ViewGroup viewGroup, SplashAdListener splashAdListener) {
        this(context, str, viewGroup, splashAdListener, "");
    }

    @RequiresPermission(C12995g.f54640a)
    public SplashAd(Context context, String str, ViewGroup viewGroup, SplashAdListener splashAdListener, String str2) {
        C17293g c17293g = new C17293g(context == null ? C17306q.m75560a().m75598l() : context, viewGroup, str2);
        this.f62289a = c17293g;
        c17293g.setSplashAdListener(splashAdListener);
        c17293g.setAdSlotId(str);
        c17293g.mo75435a(new AdRequest.Builder().build().m73422a());
    }

    public int getPrice() {
        C17293g c17293g = this.f62289a;
        if (c17293g == null) {
            return 0;
        }
        return c17293g.getPrice();
    }

    public String getTagId() {
        C17293g c17293g = this.f62289a;
        if (c17293g == null) {
            return null;
        }
        return c17293g.getTagId();
    }

    public ShakeValue getShakeValue() {
        C17293g c17293g = this.f62289a;
        if (c17293g != null) {
            return c17293g.getShakeValue();
        }
        return null;
    }

    public Map<String, Object> getMediaExtraInfo() {
        C17293g c17293g = this.f62289a;
        if (c17293g != null) {
            return c17293g.getMediaExtraInfo();
        }
        return Collections.emptyMap();
    }

    public boolean isLoaded() {
        return this.f62289a.m75449f();
    }

    public boolean isValid() {
        return isLoaded() && this.f62289a.m75450g();
    }

    public void showAd() {
        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.SplashAd.1
            @Override // java.lang.Runnable
            public void run() {
                if (SplashAd.this.f62289a != null) {
                    SplashAd.this.f62289a.m75425a((ViewGroup) null);
                }
            }
        });
    }

    public void showAd(final ViewGroup viewGroup) {
        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.SplashAd.2
            @Override // java.lang.Runnable
            public void run() {
                if (SplashAd.this.f62289a == null || viewGroup == null) {
                    return;
                }
                SplashAd.this.f62289a.m75425a(viewGroup);
            }
        });
    }

    public void setOnSensorListener(OnSensorListener onSensorListener) {
        C17293g c17293g = this.f62289a;
        if (c17293g == null) {
            return;
        }
        c17293g.setOnSensorListener(onSensorListener);
    }

    public void setOnCpaListener(OnCpaListener onCpaListener) {
        C17293g c17293g = this.f62289a;
        if (c17293g == null) {
            return;
        }
        c17293g.setOnCpaListener(onCpaListener);
    }

    public void setVideoStateListener(VideoStateListener videoStateListener) {
        C17293g c17293g = this.f62289a;
        if (c17293g == null) {
            return;
        }
        c17293g.setVideoStateListener(videoStateListener);
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendWinNotice(int i) {
        C17293g c17293g = this.f62289a;
        if (c17293g == null) {
            return;
        }
        c17293g.sendWinNotice(i);
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendLossNotice(int i, String str, String str2) {
        C17293g c17293g = this.f62289a;
        if (c17293g == null) {
            return;
        }
        c17293g.sendLossNotice(i, str, str2);
    }

    public String getAdSlotId() {
        return this.f62289a.getAdSlotId();
    }

    public boolean isLoading() {
        return this.f62289a.m75453j();
    }

    public void setAdSlotId(String str) {
        this.f62289a.setAdSlotId(str);
    }

    public void setChannel(String str) {
        this.f62289a.setChannel(str);
    }

    public String getRequestId() {
        return this.f62289a.getRequestId();
    }

    public void setRequestId(String str) {
        this.f62289a.setRequestId(str);
    }

    public void setCountDownTime(int i) {
        this.f62289a.setCountDownTime(i);
    }

    public void openAdInNativeBrowser(boolean z) {
        this.f62289a.m75442c(z);
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onCreateLifeCycle() {
        this.f62289a.onCreateLifeCycle();
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onRestartLifeCycle() {
        this.f62289a.onRestartLifeCycle();
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onStartLifeCycle() {
        this.f62289a.onStartLifeCycle();
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onResumeLifeCycle() {
        this.f62289a.onResumeLifeCycle();
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onPauseLifeCycle() {
        this.f62289a.onPauseLifeCycle();
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onStopLifeCycle() {
        this.f62289a.onStopLifeCycle();
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void onDestroyLifeCycle() {
        C17293g c17293g = this.f62289a;
        if (c17293g != null) {
            c17293g.onDestroyLifeCycle();
        }
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void cancel() {
        onDestroyLifeCycle();
        C17293g c17293g = this.f62289a;
        if (c17293g != null) {
            c17293g.cancel();
        }
    }

    @Override // com.octopus.p1218ad.AdLifeControl
    public void destroy() {
        cancel();
    }
}
