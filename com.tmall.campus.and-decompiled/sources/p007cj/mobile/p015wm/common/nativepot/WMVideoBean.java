package p007cj.mobile.p015wm.common.nativepot;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class WMVideoBean {
    public WMVideoControl videoControl;
    public View videoView;

    public WMVideoBean(WMVideoControl wMVideoControl, View view) {
        this.videoControl = wMVideoControl;
        this.videoView = view;
    }

    public WMVideoControl getVideoControl() {
        return this.videoControl;
    }

    public View getVideoView() {
        return this.videoView;
    }

    public WMVideoBean setVideoControl(WMVideoControl wMVideoControl) {
        this.videoControl = wMVideoControl;
        return this;
    }

    public WMVideoBean setVideoView(View view) {
        this.videoView = view;
        return this;
    }
}
