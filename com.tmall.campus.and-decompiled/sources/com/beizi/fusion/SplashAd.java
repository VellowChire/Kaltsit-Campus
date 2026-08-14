package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RequiresPermission;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class SplashAd {

    /* JADX INFO: renamed from: a */
    private C6291io f22699a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f22700b;

    /* JADX INFO: renamed from: c */
    private boolean f22701c = false;

    @RequiresPermission(C12995g.f54640a)
    public SplashAd(Context context, View view, String str, AdListener adListener, long j) {
        Log.d("BeiZis", " request SplashAd adUnitId:" + str);
        this.f22699a = new C6291io(context, str, view, adListener, j);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f22700b = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    public void cancel(Context context) {
        C6291io c6291io = this.f22699a;
        if (c6291io != null) {
            c6291io.m23253c();
        }
    }

    public String getCustomExtraData() {
        C6291io c6291io = this.f22699a;
        if (c6291io == null) {
            return null;
        }
        return c6291io.m23270r();
    }

    public String getCustomExtraJsonData() {
        C6291io c6291io = this.f22699a;
        if (c6291io == null) {
            return null;
        }
        return c6291io.m23271s();
    }

    public int getECPM() {
        C6291io c6291io = this.f22699a;
        if (c6291io != null) {
            return c6291io.m22156Y();
        }
        return -1;
    }

    public Map getExtraData() {
        C6291io c6291io = this.f22699a;
        if (c6291io == null) {
            return null;
        }
        return c6291io.m22157Z();
    }

    public boolean isValid() {
        C6291io c6291io = this.f22699a;
        if (c6291io == null) {
            return false;
        }
        return c6291io.m23223J();
    }

    public void loadAd(int i, int i2) {
        C6291io c6291io = this.f22699a;
        if (c6291io == null || this.f22700b == null) {
            return;
        }
        c6291io.m22163d(i);
        this.f22699a.m22161c(i2);
        this.f22699a.m23236a(this.f22700b);
    }

    public void reportNotShow() {
        C6291io c6291io = this.f22699a;
        if (c6291io != null) {
            c6291io.m22162c0();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        C6291io c6291io = this.f22699a;
        if (c6291io == null || map == null) {
            return;
        }
        c6291io.m23248a(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        C6291io c6291io = this.f22699a;
        if (c6291io == null || map == null) {
            return;
        }
        c6291io.m23252b(map);
    }

    public void setBidResponse(String str) {
        C6291io c6291io = this.f22699a;
        if (c6291io == null) {
            return;
        }
        c6291io.m23265m(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        C6291io c6291io = this.f22699a;
        if (c6291io == null) {
            return;
        }
        c6291io.m23255c(map);
    }

    public void setSupportRegionClick(boolean z) {
        C6291io c6291io = this.f22699a;
        if (c6291io != null) {
            c6291io.m23249a(z);
        }
    }

    public void show(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (this.f22701c) {
            return;
        }
        if (viewGroup == null) {
            Log.e("BeiZis", "parent can't be null !");
            return;
        }
        if (this.f22699a == null || (viewGroup2 = this.f22700b) == null) {
            return;
        }
        try {
            if (!(viewGroup2.getContext() instanceof Activity)) {
                this.f22699a.m22158a(viewGroup.getContext());
            }
        } catch (Throwable unused) {
        }
        viewGroup.addView(this.f22700b);
        this.f22699a.m22164d0();
        this.f22701c = true;
    }

    @Deprecated
    public void loadAd() {
        ViewGroup viewGroup;
        C6291io c6291io = this.f22699a;
        if (c6291io == null || (viewGroup = this.f22700b) == null) {
            return;
        }
        c6291io.m23236a(viewGroup);
    }
}
