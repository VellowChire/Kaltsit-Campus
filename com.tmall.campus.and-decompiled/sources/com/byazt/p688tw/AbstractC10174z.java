package com.byazt.p688tw;

import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.byazt.tw.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 845, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public abstract class AbstractC10174z {

    /* JADX INFO: renamed from: a */
    public String f45991a;

    /* JADX INFO: renamed from: dt */
    public String f45992dt;

    /* JADX INFO: renamed from: t */
    public String f45993t;

    /* JADX INFO: renamed from: vf */
    public int f45994vf;

    /* JADX INFO: renamed from: vf */
    public int mo27506vf() {
        return this.f45994vf;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String mo27503a() {
        return this.f45991a;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public String mo27505t() {
        return this.f45993t;
    }

    @Nullable
    /* JADX INFO: renamed from: dt */
    public String mo27504dt() {
        return this.f45992dt;
    }

    /* JADX INFO: renamed from: i */
    public String m49661i() {
        switch (this.f45994vf) {
            case 1:
                return MediationConstant.ADN_PANGLE;
            case 2:
            default:
                return "";
            case 3:
                return "gdt";
            case 4:
                return MediationConstant.ADN_MINTEGRAL;
            case 5:
                return MediationConstant.ADN_UNITY;
            case 6:
                return "baidu";
            case 7:
                return "ks";
            case 8:
                return "sigmob";
            case 9:
                return MediationConstant.ADN_KLEVIN;
            case 10:
                return "xiaomi";
        }
    }
}
