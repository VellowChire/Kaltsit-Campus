package com.ubixnow.ooooo;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.ubixnow.ooooo.o0O000Oo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ActLifecycle.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00OOOO0 implements Application.ActivityLifecycleCallbacks {
    private static final List<String> OooO00o;
    private List<Activity> OooO0O0 = new ArrayList();
    private OooO0O0 OooO0OO;
    private OooO00o OooO0Oo;
    private o0O000Oo.OooOO0 OooO0o0;

    /* JADX INFO: compiled from: ActLifecycle.java */
    public interface OooO00o {
        void OooO00o(Activity activity);

        void onActivityResumed(Activity activity);
    }

    /* JADX INFO: compiled from: ActLifecycle.java */
    public interface OooO0O0 {
        void onActivityPaused(Activity activity);

        void onActivityResumed(Activity activity);
    }

    static {
        ArrayList arrayList = new ArrayList();
        OooO00o = arrayList;
        arrayList.add("MobRewardVideoActivity");
        arrayList.add("UBiXVideoActivity");
        arrayList.add("Stub_Standard_Portrait_Activity");
        arrayList.add("Stub_Standard_Landscape_Activity");
        arrayList.add("common.AdActivity");
        arrayList.add("mobad.activity.VideoActivity");
        arrayList.add("com.qq.e.ads.PortraitADActivity");
        arrayList.add("com.qq.e.ads.LandscapeADActivity");
        arrayList.add("KSRewardLandScapeVideoActivity");
        arrayList.add("InciteADActivity");
        arrayList.add("HRRewardVideoPlayerActivity");
        arrayList.add("HRNativeInterstitialActivity");
        arrayList.add("ATPortraitActivity");
        arrayList.add("ATLandscapeActivity");
        arrayList.add("ATPortraitTranslucentActivity");
        arrayList.add("ATLandscapeTranslucentActivity");
        arrayList.add("app.FeedDownloadActivity");
        arrayList.add("KsRewardVideoActivity");
        arrayList.add("PtgInteractionActivity");
        arrayList.add("PtgRewardVideoPortraitActivity");
        arrayList.add("PtgRewardVideoLandscapeActivity");
    }

    public List<Activity> OooO00o() {
        return this.OooO0O0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            oO00o00O.OooO0O0("-------ActLifecycle", "---onActivityCreated-name " + activity.getLocalClassName());
            Iterator<String> it = OooO00o.iterator();
            while (it.hasNext()) {
                if (activity.getLocalClassName().contains(it.next())) {
                    oO00o00O.OooO0O0("-------ActLifecycle", "---onActivityCreated-add list ");
                    this.OooO0O0.add(activity);
                    OooO00o oooO00o = this.OooO0Oo;
                    if (oooO00o != null) {
                        oooO00o.OooO00o(activity);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.OooO0O0.remove(activity);
        if (this.OooO0OO != null) {
            this.OooO0OO = null;
        }
        o0O000Oo.OooOO0 oooOO0 = this.OooO0o0;
        if (oooOO0 != null) {
            oooOO0.OooO00o(activity);
            this.OooO0o0 = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.OooO0OO != null) {
            oO00o00O.OooO0O0("-------ActLifecycle", "---onActivityPaused--name " + activity.getLocalClassName());
            this.OooO0OO.onActivityPaused(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.OooO0OO != null) {
            oO00o00O.OooO0O0("-------ActLifecycle", "---onActivityResumed--name " + activity.getLocalClassName());
            this.OooO0OO.onActivityResumed(activity);
        }
        OooO00o oooO00o = this.OooO0Oo;
        if (oooO00o != null) {
            oooO00o.onActivityResumed(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public void OooO00o(OooO00o oooO00o) {
        this.OooO0Oo = oooO00o;
    }

    public void OooO00o(OooO0O0 oooO0O0) {
        this.OooO0OO = oooO0O0;
    }

    public void OooO00o(o0O000Oo.OooOO0 oooOO0) {
        this.OooO0o0 = oooOO0;
    }
}
