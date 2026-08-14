package com.p1574uc.webview.export.media;

import android.view.Surface;
import android.view.View;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public interface MediaController {

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface MediaPlayerControl {
        Object execute(String str, int i, int i2, Object obj);

        void notify(String str, long j, long j2, Object obj);

        void setSurface(Surface surface);
    }

    View asView();

    View getExtendView(int i, Object obj);

    View getSuperToolbar();

    void onMessage(String str, long j, long j2, Object obj);

    void setMediaPlayerControl(MediaPlayerControl mediaPlayerControl);
}
