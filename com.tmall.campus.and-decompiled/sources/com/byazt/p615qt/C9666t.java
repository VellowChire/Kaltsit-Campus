package com.byazt.p615qt;

import android.webkit.JavascriptInterface;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.qt.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 15})
public class C9666t {

    /* JADX INFO: renamed from: vf */
    public WeakReference<InterfaceC9663a> f43341vf;

    public C9666t(InterfaceC9663a interfaceC9663a) {
        this.f43341vf = new WeakReference<>(interfaceC9663a);
    }

    /* JADX INFO: renamed from: vf */
    public void m46200vf(InterfaceC9663a interfaceC9663a) {
        if (interfaceC9663a == null) {
            this.f43341vf = null;
        } else {
            this.f43341vf = new WeakReference<>(interfaceC9663a);
        }
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference != null && weakReference.get() != null) {
            return this.f43341vf.get().adInfo();
        }
        return "";
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference != null && weakReference.get() != null) {
            return this.f43341vf.get().appInfo();
        }
        return "";
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference != null && weakReference.get() != null) {
            return this.f43341vf.get().getTemplateInfo();
        }
        return "";
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().renderDidFinish(str);
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().adAnalysisData(str);
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().muteVideo(str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().dynamicTrack(str);
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().changeVideoState(str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().clickEvent(str);
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().skipVideo();
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference != null && weakReference.get() != null) {
            return this.f43341vf.get().getCurrentVideoState();
        }
        return "";
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().initRenderFinish();
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43341vf.get().requestPauseVideo(str);
    }

    @JavascriptInterface
    public String getData(String str) {
        WeakReference<InterfaceC9663a> weakReference = this.f43341vf;
        if (weakReference != null && weakReference.get() != null) {
            return this.f43341vf.get().getData(str);
        }
        return "";
    }
}
