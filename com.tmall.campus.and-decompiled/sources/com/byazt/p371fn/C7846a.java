package com.byazt.p371fn;

import com.byazt.p323dg.C7505vf;
import com.byazt.p388gh.C7973t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10794mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fn.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 63})
public class C7846a implements InterfaceC7849g {

    /* JADX INFO: renamed from: a */
    public InterfaceC10794mj f33645a;

    /* JADX INFO: renamed from: vf */
    public byte[] f33646vf;

    public C7846a(byte[] bArr, InterfaceC10794mj interfaceC10794mj) {
        this.f33646vf = bArr;
        this.f33645a = interfaceC10794mj;
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        InterfaceC7849g c7858y;
        int iM35592i = c7973t.m35592i();
        c7973t.m35600vf(this.f33646vf.length);
        if (iM35592i != 2) {
            if (iM35592i == 3) {
                byte[] bArr = this.f33646vf;
                c7858y = new C7850h(bArr, bArr, this.f33645a, C7505vf.m32103a(bArr));
            } else {
                boolean zM32103a = C7505vf.m32103a(this.f33646vf);
                if (zM32103a) {
                    byte[] bArr2 = this.f33646vf;
                    c7858y = new C7850h(bArr2, bArr2, this.f33645a, zM32103a);
                } else if (C7505vf.m32104vf(this.f33646vf)) {
                    c7858y = new C7851i(this.f33646vf, this.f33645a);
                } else {
                    byte[] bArr3 = this.f33646vf;
                    c7858y = new C7850h(bArr3, bArr3, this.f33645a, zM32103a);
                }
            }
        } else if (C7505vf.m32104vf(this.f33646vf)) {
            c7858y = new C7851i(this.f33646vf, this.f33645a);
        } else if (this.f33645a == null && !c7973t.m35590g()) {
            c7858y = new C7859z();
        } else {
            c7858y = new C7858y(1001, "not image format", null);
        }
        c7973t.m35605vf(c7858y);
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "image_type";
    }
}
