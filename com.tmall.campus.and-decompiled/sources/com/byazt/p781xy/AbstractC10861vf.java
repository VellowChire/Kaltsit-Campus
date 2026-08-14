package com.byazt.p781xy;

import android.text.TextUtils;
import com.byazt.p334dt.C7555a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11084a;
import com.byazt.p815zl.C11085dt;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xy.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 16})
public abstract class AbstractC10861vf {

    /* JADX INFO: renamed from: vf */
    public static final HashSet<String> f49411vf = new HashSet<>(Arrays.asList("convert", C7555a.AD_TAG_DISLIKE, "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));

    /* JADX INFO: renamed from: a */
    public C11095w.vf f49412a;

    /* JADX INFO: renamed from: dt */
    public String f49413dt;

    /* JADX INFO: renamed from: i */
    public String f49414i;

    /* JADX INFO: renamed from: mj */
    public String f49415mj;

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC8137t f49416t;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f49417w;

    /* JADX INFO: renamed from: y */
    public String f49418y;

    /* JADX INFO: renamed from: vf */
    public abstract void mo50382vf();

    public AbstractC10861vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        this.f49416t = abstractViewOnTouchListenerC8137t;
        this.f49412a = vfVar;
        this.f49415mj = str;
        m53012i();
    }

    /* JADX INFO: renamed from: i */
    private void m53012i() {
        C11095w.vf vfVar = this.f49412a;
        if (vfVar == null) {
            return;
        }
        this.f49413dt = vfVar.m54137vf();
        this.f49414i = this.f49412a.m54130a();
        Map<String, Object> mapM54135t = this.f49412a.m54135t();
        this.f49417w = mapM54135t;
        if (mapM54135t == null || mapM54135t.isEmpty() || !this.f49417w.containsKey("emitCustomEvent") || !(this.f49417w.get("emitCustomEvent") instanceof String)) {
            return;
        }
        this.f49418y = (String) this.f49417w.get("emitCustomEvent");
    }

    /* JADX INFO: renamed from: a */
    public void mo50381a() {
        m53014t();
    }

    /* JADX INFO: renamed from: t */
    public void m53014t() {
        if (m53013dt()) {
            C11095w.vf vfVar = new C11095w.vf();
            vfVar.m54138vf("custom");
            vfVar.m54131a("emit");
            HashMap map = new HashMap();
            map.put("name", this.f49418y);
            vfVar.m54139vf(map);
            new C10857a(this.f49416t, this.f49414i, vfVar).mo50382vf();
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m53013dt() {
        return !TextUtils.isEmpty(this.f49418y);
    }

    /* JADX INFO: renamed from: com.byazt.xy.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE, 303})
    public static class vf {
        /* JADX INFO: renamed from: vf */
        public static AbstractC10861vf m53015vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
            if (vfVar == null) {
                return null;
            }
            C11084a c11084aM54095vf = C11085dt.m54095vf(vfVar.m54130a());
            if (c11084aM54095vf == null && (TextUtils.isEmpty(vfVar.m54137vf()) || !TextUtils.equals(vfVar.m54137vf(), "global"))) {
                c11084aM54095vf = C11085dt.m54095vf(vfVar.m54134i());
            }
            if (c11084aM54095vf == null) {
                return new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar);
            }
            AbstractC10861vf abstractC10861vfMo45393vf = c11084aM54095vf.mo45393vf(abstractViewOnTouchListenerC8137t, str, vfVar);
            return abstractC10861vfMo45393vf == null ? new C10860t(abstractViewOnTouchListenerC8137t, str, vfVar) : abstractC10861vfMo45393vf;
        }
    }
}
