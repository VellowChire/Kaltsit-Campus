package com.byazt.p448iu;

import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8973l;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.iu.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8433g implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final vf f37090a;

    /* JADX INFO: renamed from: t */
    public final boolean f37091t;

    /* JADX INFO: renamed from: vf */
    public final String f37092vf;

    /* JADX INFO: renamed from: com.byazt.iu.g$vf */
    public enum vf {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        /* JADX INFO: renamed from: vf */
        public static vf m38544vf(int i) {
            if (i == 1) {
                return MERGE;
            }
            if (i == 2) {
                return ADD;
            }
            if (i == 3) {
                return SUBTRACT;
            }
            if (i == 4) {
                return INTERSECT;
            }
            if (i == 5) {
                return EXCLUDE_INTERSECTIONS;
            }
            return MERGE;
        }
    }

    public C8433g(String str, vf vfVar, boolean z) {
        this.f37092vf = str;
        this.f37090a = vfVar;
        this.f37091t = z;
    }

    /* JADX INFO: renamed from: vf */
    public String m38543vf() {
        return this.f37092vf;
    }

    /* JADX INFO: renamed from: a */
    public vf m38541a() {
        return this.f37090a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m38542t() {
        return this.f37091t;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8973l(this);
    }

    public String toString() {
        return "MergePaths{mode=" + this.f37090a + DinamicTokenizer.TokenRBR;
    }
}
