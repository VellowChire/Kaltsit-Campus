package p007cj.mobile.p012fw.activity;

import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PtgRewardVideoLandscapeActivity extends PtgRewardVideoPortraitActivity {
    @Override // p007cj.mobile.p012fw.activity.PtgRewardVideoPortraitActivity
    /* JADX INFO: renamed from: _a */
    public final void mo1243_a(boolean z) {
        setRequestedOrientation(0);
        setContentView(z ? C1244R.layout.fw_activity_reward_video_web : C1244R.layout.fw_activity_reward_video_landscape);
    }
}
