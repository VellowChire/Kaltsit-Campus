package com.ubix.ssp.open.manager;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.taobao.android.tlog.protocol.Constants;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.video.UBiXRewardVideoAdListener;
import com.ubix.ssp.open.video.UBiXRewardVideoManager;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g;
import com.ubix.ssp.p1504ad.p1572k.C23449b;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: renamed from: com.ubix.ssp.open.manager.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23458f implements UBiXRewardVideoManager, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public static final String f73769a = "f";

    /* JADX INFO: renamed from: b */
    private String f73770b;

    /* JADX INFO: renamed from: c */
    private C23449b f73771c;

    /* JADX INFO: renamed from: d */
    private Activity f73772d;

    /* JADX INFO: renamed from: e */
    private int f73773e = 0;

    /* JADX INFO: renamed from: com.ubix.ssp.open.manager.f$a */
    public class a implements InterfaceC23410g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXRewardVideoAdListener f73774a;

        public a(UBiXRewardVideoAdListener uBiXRewardVideoAdListener) {
            this.f73774a = uBiXRewardVideoAdListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onAdClosed() {
            if (C23458f.this.f73772d != null) {
                C23458f.this.f73772d.finish();
            }
            if (this.f73774a != null) {
                C23329t.m80223e(C23458f.f73769a, "onAdClosed in");
                this.f73774a.onAdClosed();
            }
            C23329t.m80223e(C23458f.f73769a, "onAdClosed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onAdExposed() {
            if (this.f73774a != null) {
                C23329t.m80223e(C23458f.f73769a, "onAdExposed in");
                this.f73774a.onAdExposed();
            }
            C23329t.m80223e(C23458f.f73769a, "onAdExposed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onAdLoadSucceed() {
            if (this.f73774a != null) {
                C23329t.m80223e(C23458f.f73769a, "onAdLoadSucceed in");
                this.f73774a.onAdLoadSucceed();
            }
            C23329t.m80223e(C23458f.f73769a, "onAdLoadSucceed out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onError(AdError adError) {
            if (this.f73774a != null) {
                C23329t.m80219c(C23458f.f73769a, "onError in");
                this.f73774a.onError(adError);
            }
            C23329t.m80219c(C23458f.f73769a, "onError out: ErrorCode:" + adError.getErrorCode() + "   ErrorMessage:" + adError.getErrorMessage());
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onVideoCached() {
            if (this.f73774a != null) {
                C23329t.m80223e(C23458f.f73769a, "onVideoCached in");
                this.f73774a.onVideoCached();
            }
            C23329t.m80223e(C23458f.f73769a, "onVideoCached out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onVideoClicked() {
            if (this.f73774a != null) {
                C23329t.m80223e(C23458f.f73769a, "onVideoClicked in");
                this.f73774a.onVideoClicked();
            }
            C23329t.m80223e(C23458f.f73769a, "onVideoClicked out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onVideoPlayCompleted() {
            if (this.f73774a != null) {
                C23329t.m80223e(C23458f.f73769a, "onVideoPlayCompleted in");
                this.f73774a.onVideoPlayCompleted();
            }
            C23329t.m80223e(C23458f.f73769a, "onVideoPlayCompleted out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onVideoPlayStarted() {
            if (this.f73774a != null) {
                C23329t.m80223e(C23458f.f73769a, "onVideoPlayStarted in");
                this.f73774a.onVideoPlayStarted();
            }
            C23329t.m80223e(C23458f.f73769a, "onVideoPlayStarted out");
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23410g
        public void onVideoRewarded() {
            if (this.f73774a != null) {
                C23329t.m80223e(C23458f.f73769a, "onVideoRewarded in");
                this.f73774a.onVideoRewarded();
            }
            C23329t.m80223e(C23458f.f73769a, "onVideoRewarded out");
        }
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public void destroy() {
        C23449b c23449b = this.f73771c;
        if (c23449b != null) {
            c23449b.mo78734d();
            C23329t.m80223e(f73769a, "destroy");
        }
        this.f73772d = null;
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public String getBiddingToken() {
        if (this.f73771c == null) {
            C23329t.m80223e(f73769a, "getBiddingToken:null");
            return null;
        }
        C23329t.m80223e(f73769a, "getBiddingToken:" + this.f73771c.mo80875u());
        return this.f73771c.mo80875u();
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public ParamsReview getParamsReview() {
        if (this.f73771c == null) {
            C23329t.m80223e(f73769a, "getParamsReview: return null");
            return null;
        }
        C23329t.m80223e(f73769a, "getParamsReview:" + this.f73771c.mo80876v());
        return this.f73771c.mo80876v();
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public long getPrice() {
        if (this.f73771c == null) {
            C23329t.m80223e(f73769a, "getPrice: return 0");
            return 0L;
        }
        C23329t.m80223e(f73769a, "getPrice:" + this.f73771c.mo80877w());
        return this.f73771c.mo80877w();
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public boolean isValid() {
        if (this.f73771c == null) {
            C23329t.m80223e(f73769a, "isValid: return false");
            return false;
        }
        C23329t.m80223e(f73769a, "isValid:" + this.f73771c.m80959D());
        return this.f73771c.m80959D();
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public boolean isVideoAd() {
        if (this.f73771c == null) {
            C23329t.m80223e(f73769a, "isVideoAd: return false");
            return false;
        }
        C23329t.m80223e(f73769a, "isVideoAd:" + this.f73771c.m80960E());
        return this.f73771c.m80960E();
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public void loadAd() {
        C23449b c23449b = this.f73771c;
        if (c23449b != null) {
            c23449b.mo80863F();
            C23329t.m80223e(f73769a, "loadAd");
        }
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public void loadBiddingAd(String str) {
        if (this.f73771c != null) {
            C23329t.m80223e(f73769a, "loadBiddingAd adm:" + str);
            this.f73771c.mo80871f(str);
        }
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public void loadRewardVideoAd(Context context, String str, UBiXRewardVideoAdListener uBiXRewardVideoAdListener) {
        if (C23329t.m80214a()) {
            String str2 = f73769a;
            StringBuilder sb = new StringBuilder();
            sb.append("slot id:");
            sb.append(str);
            sb.append("   listener is null:");
            sb.append(uBiXRewardVideoAdListener == null);
            sb.append("   context is null:");
            sb.append(context == null);
            C23329t.m80223e(str2, sb.toString());
            if (context != null) {
                C23329t.m80223e(str2, "context is activity:" + (context instanceof Activity));
            }
        }
        C23449b c23449b = new C23449b(context, str);
        this.f73771c = c23449b;
        c23449b.m80962a((InterfaceC23410g) new a(uBiXRewardVideoAdListener));
        this.f73770b = UUID.randomUUID().toString();
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public void lossNotice(UBiXAdLossInfo uBiXAdLossInfo) {
        if (uBiXAdLossInfo == null) {
            C23329t.m80223e(f73769a, "lossInfo is empty");
            return;
        }
        C23449b c23449b = this.f73771c;
        if (c23449b != null) {
            c23449b.mo80869b(uBiXAdLossInfo.getInfo());
            C23329t.m80223e(f73769a, "lossNotice");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getComponentName().getClassName().equals("com.ubix.ssp.open.comm.UBiXVideoActivity") && this.f73770b.equals(activity.getIntent().getStringExtra("uniqueId"))) {
            this.f73772d = activity;
            try {
                this.f73771c.m80961a(activity);
                if (this.f73771c.m80965y().getParent() != null) {
                    ((ViewGroup) this.f73771c.m80965y().getParent()).removeView(this.f73771c.m80965y());
                }
                LinearLayout linearLayout = new LinearLayout(activity);
                activity.setContentView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
                int i = this.f73773e;
                if (i == 0) {
                    this.f73772d.setRequestedOrientation(1);
                } else if (i == 1) {
                    this.f73772d.setRequestedOrientation(0);
                } else if (i == 2) {
                    this.f73772d.setRequestedOrientation(9);
                } else if (i == 3) {
                    this.f73772d.setRequestedOrientation(8);
                }
                linearLayout.addView(this.f73771c.m80965y());
                activity.getWindow().setFlags(1024, 1024);
            } catch (Exception e) {
                e.printStackTrace();
                Activity activity2 = this.f73772d;
                if (activity2 != null) {
                    activity2.finish();
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        try {
            if (activity == this.f73772d) {
                C23449b c23449b = this.f73771c;
                if (c23449b != null) {
                    c23449b.mo78734d();
                    C23329t.m80223e(f73769a, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_DESTROYED);
                }
                this.f73772d.getApplication().unregisterActivityLifecycleCallbacks(this);
                this.f73772d = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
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

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public void setExtraInfo(HashMap<String, String> map) {
        C23449b c23449b = this.f73771c;
        if (c23449b != null) {
            c23449b.mo78711a(map);
            C23329t.m80223e(f73769a, "setExtraInfo");
        }
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public void showRewardVideo(Activity activity) {
        C23449b c23449b = this.f73771c;
        if (c23449b != null) {
            c23449b.mo78756s();
            C23329t.m80223e(f73769a, "showRewardVideo:ShowStart");
        }
        if (activity != null) {
            this.f73773e = activity.getWindowManager().getDefaultDisplay().getRotation();
            activity.getApplication().registerActivityLifecycleCallbacks(this);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(activity.getPackageName(), "com.ubix.ssp.open.comm.UBiXVideoActivity"));
            intent.putExtra("uniqueId", this.f73770b);
            activity.startActivity(intent);
            return;
        }
        AdError adErrorM80312a = C23353a.m80312a(4, "Activity/Context为空");
        this.f73771c.m80963e(adErrorM80312a);
        C23329t.m80219c(f73769a, "showRewardVideo:ShowError:ErrorCode:" + adErrorM80312a.getErrorCode() + "   ErrorMessage:" + adErrorM80312a.getErrorMessage());
    }

    @Override // com.ubix.ssp.open.video.UBiXRewardVideoManager
    public void winNotice(long j) {
        C23449b c23449b = this.f73771c;
        if (c23449b != null) {
            c23449b.mo80865a(j);
            C23329t.m80223e(f73769a, "winNotice");
        }
    }
}
