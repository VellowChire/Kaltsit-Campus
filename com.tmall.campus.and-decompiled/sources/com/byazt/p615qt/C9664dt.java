package com.byazt.p615qt;

import android.webkit.JavascriptInterface;
import com.byazt.p429ia.C8227pw;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.qt.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 71})
public class C9664dt {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C8227pw> f43324vf;

    public C9664dt(C8227pw c8227pw) {
        this.f43324vf = new WeakReference<>(c8227pw);
    }

    /* JADX INFO: renamed from: vf */
    public void m46182vf(C8227pw c8227pw) {
        this.f43324vf = new WeakReference<>(c8227pw);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<C8227pw> weakReference = this.f43324vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f43324vf.get().invokeMethod(str);
    }
}
