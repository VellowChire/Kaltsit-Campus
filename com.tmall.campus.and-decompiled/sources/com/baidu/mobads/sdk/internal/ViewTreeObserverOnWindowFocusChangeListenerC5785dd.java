package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.dd */
/* JADX INFO: loaded from: classes2.dex */
class ViewTreeObserverOnWindowFocusChangeListenerC5785dd implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ RelativeLayout f21549a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5780cz f21550b;

    public ViewTreeObserverOnWindowFocusChangeListenerC5785dd(C5780cz c5780cz, RelativeLayout relativeLayout) {
        this.f21550b = c5780cz;
        this.f21549a = relativeLayout;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("novel_activity", (Activity) this.f21550b.f21274i);
            map.put("banner_container", this.f21549a);
            map.put("entry", Integer.valueOf(this.f21550b.f21539G));
            map.put("channelId", Integer.valueOf(this.f21550b.f21540H));
            map.put("novel_id", this.f21550b.f21541I);
            map.put("isnight", Boolean.valueOf(this.f21550b.m18459x()));
            this.f21550b.m18186a(C5780cz.f21532x, map);
        }
    }
}
