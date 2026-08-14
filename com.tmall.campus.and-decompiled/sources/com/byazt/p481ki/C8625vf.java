package com.byazt.p481ki;

import android.text.TextUtils;
import com.byazt.p327dl.C7524vf;
import com.byazt.p468js.C8566a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11133n;
import com.byazt.rll.C9780vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.ki.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 16})
public class C8625vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C8625vf f38247vf;

    /* JADX INFO: renamed from: a */
    public Map<String, InterfaceC8616a> f38248a = new HashMap();

    private C8625vf() {
        m39968vf(C9780vf.m47147vf());
        m39968vf(C7524vf.m32199vf());
        m39968vf(C8566a.m39445vf());
    }

    /* JADX INFO: renamed from: vf */
    public static C8625vf m39967vf() {
        if (f38247vf == null) {
            synchronized (C8625vf.class) {
                try {
                    if (f38247vf == null) {
                        f38247vf = new C8625vf();
                    }
                } finally {
                }
            }
        }
        return f38247vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m39968vf(InterfaceC8616a interfaceC8616a) {
        this.f38248a.put(interfaceC8616a.mo32200a(), interfaceC8616a);
    }

    /* JADX INFO: renamed from: vf */
    public String m39969vf(String str, String str2, String str3) {
        if (this.f38248a.containsKey(str)) {
            String strMo32201vf = this.f38248a.get(str).mo32201vf(str2, str3);
            return TextUtils.isEmpty(strMo32201vf) ? BiddingConst.ADN_ID.OTHER : strMo32201vf;
        }
        return C11133n.m54445vf(str).get(str2, BiddingConst.ADN_ID.OTHER);
    }

    /* JADX INFO: renamed from: vf */
    public void m39970vf(String str, String str2, String str3, String str4) {
        if (this.f38248a.containsKey(str)) {
            this.f38248a.get(str).mo32202vf(str2, str3, str4);
        } else {
            C11133n.m54445vf(str).put(str2, str3);
        }
    }
}
