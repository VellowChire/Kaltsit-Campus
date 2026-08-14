package com.byazt.p354eq;

import com.byazt.p299cf.InterfaceC7337dt;
import com.byazt.p627rh.AbstractC9756a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.eq.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 27, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7688y extends AbstractC9756a {

    /* JADX INFO: renamed from: vf */
    public InterfaceC7337dt f32737vf;

    public C7688y(InterfaceC7337dt interfaceC7337dt) {
        this.f32737vf = interfaceC7337dt;
    }

    @Override // com.byazt.p627rh.AbstractC9756a
    public String getMediationRit() {
        InterfaceC7337dt interfaceC7337dt = this.f32737vf;
        if (interfaceC7337dt != null) {
            return interfaceC7337dt.mo31003vf();
        }
        return "";
    }

    @Override // com.byazt.p627rh.AbstractC9756a
    public String getAdnName() {
        InterfaceC7337dt interfaceC7337dt = this.f32737vf;
        if (interfaceC7337dt != null) {
            return interfaceC7337dt.mo30999a();
        }
        return "";
    }

    @Override // com.byazt.p627rh.AbstractC9756a
    public String getAdType() {
        InterfaceC7337dt interfaceC7337dt = this.f32737vf;
        if (interfaceC7337dt != null) {
            return interfaceC7337dt.mo31002t();
        }
        return "";
    }

    @Override // com.byazt.p627rh.AbstractC9756a
    public int getErrCode() {
        InterfaceC7337dt interfaceC7337dt = this.f32737vf;
        if (interfaceC7337dt != null) {
            return interfaceC7337dt.mo31000dt();
        }
        return -1;
    }

    @Override // com.byazt.p627rh.AbstractC9756a
    public String getErrMsg() {
        InterfaceC7337dt interfaceC7337dt = this.f32737vf;
        if (interfaceC7337dt != null) {
            return interfaceC7337dt.mo31001i();
        }
        return "";
    }
}
