package com.byazt.p328dm;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p690ty.InterfaceC10178vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.dm.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.f51878xb03d8a96, 15})
public class C7529t implements InterfaceC10178vf {
    @Override // com.byazt.p690ty.InterfaceC10178vf
    /* JADX INFO: renamed from: vf */
    public Object mo32203vf(Class cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return ' ';
        }
        return Character.valueOf(str.charAt(0));
    }
}
