package com.byazt.p371fn;

import android.graphics.Bitmap;
import com.byazt.eyz.C7725vf;
import com.byazt.p388gh.C7973t;
import com.byazt.p388gh.C7975w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10778c;
import com.byazt.p772xn.InterfaceC10794mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fn.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 73})
public class C7851i extends AbstractC7856vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC10794mj f33651a;

    /* JADX INFO: renamed from: vf */
    public byte[] f33652vf;

    public C7851i(byte[] bArr, InterfaceC10794mj interfaceC10794mj) {
        this.f33652vf = bArr;
        this.f33651a = interfaceC10794mj;
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        C7975w c7975wM35593ju = c7973t.m35593ju();
        C7725vf c7725vfM35655vf = c7975wM35593ju.m35655vf(c7973t);
        try {
            InterfaceC10778c interfaceC10778cM35597qa = c7973t.m35597qa();
            if (interfaceC10778cM35597qa != null) {
                interfaceC10778cM35597qa.onStep(10, null);
            }
            Bitmap bitmapM33742vf = c7725vfM35655vf.m33742vf(this.f33652vf);
            if (bitmapM33742vf != null) {
                c7973t.m35605vf(new C7850h(bitmapM33742vf, this.f33652vf, this.f33651a, false));
                String memoryCacheKey = c7973t.getMemoryCacheKey();
                if (!c7973t.m35590g() || c7973t.m35591h().isMemoryCache()) {
                    c7975wM35593ju.m35657vf(c7973t.m35591h()).mo41684vf(memoryCacheKey, bitmapM33742vf);
                }
            } else {
                m34658vf(1002, "decode failed bitmap null", null, c7973t);
            }
            if (interfaceC10778cM35597qa != null) {
                interfaceC10778cM35597qa.onStep(11, bitmapM33742vf);
            }
        } catch (Throwable th) {
            m34658vf(1002, "decode failed:" + th.getMessage(), th, c7973t);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34658vf(int i, String str, Throwable th, C7973t c7973t) {
        if (this.f33651a == null) {
            c7973t.m35605vf(new C7859z());
        } else {
            c7973t.m35605vf(new C7858y(i, str, th));
        }
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "decode";
    }
}
