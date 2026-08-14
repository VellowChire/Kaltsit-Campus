package com.anythink.rewardvideo.p227a;

import com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener;

/* JADX INFO: renamed from: com.anythink.rewardvideo.a.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5582e extends AbstractC5581d implements CustomRewardedVideoEventListener {
    public C5582e(C5583f c5583f, boolean z, int i) {
        super(c5583f, z, i);
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdPlayStart() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdPlayStart();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdPlayEnd() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdPlayEnd();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdPlayFailed(String str, String str2) {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdPlayFailed(str, str2);
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdClosed() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdClosed();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdPlayClicked() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdPlayClicked();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onReward() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onReward();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardFailed() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardFailed();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdAgainPlayStart() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdAgainPlayStart();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdAgainPlayEnd() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdAgainPlayEnd();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdAgainPlayFailed(String str, String str2) {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdAgainPlayFailed(str, str2);
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onRewardedVideoAdAgainPlayClicked() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onRewardedVideoAdAgainPlayClicked();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onAgainReward() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onAgainReward();
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardedVideoEventListener
    public void onAgainRewardFailed() {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onAgainRewardFailed();
        }
    }
}
