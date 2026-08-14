package p007cj.mobile.p012fw.activity;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class PtgInteractionLandscapeActivity extends PtgInteractionPortraitActivity {
    @Override // p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity
    /* JADX INFO: renamed from: _a */
    public final void mo1241_a() {
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(0);
        }
    }
}
