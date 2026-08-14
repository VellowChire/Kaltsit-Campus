package com.byazt.oev;

import com.byazt.mxq.C9024vf;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p304ck.C7383vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p584ph.C9472a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oev.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 16})
public abstract class AbstractC9279vf implements InterfaceC9277a {
    /* JADX INFO: renamed from: vf */
    public abstract String mo31123vf(C7088k c7088k, int i, int i2);

    @Override // com.byazt.oev.InterfaceC9277a
    /* JADX INFO: renamed from: vf */
    public String mo43839vf(C7088k c7088k) {
        int iM43844i = m43844i(c7088k);
        int iM43843dt = m43843dt(c7088k);
        if (iM43844i <= 0 || iM43844i > 9 || iM43843dt == -1) {
            return null;
        }
        return mo31123vf(c7088k, iM43844i, iM43843dt);
    }

    /* JADX INFO: renamed from: dt */
    private int m43843dt(C7088k c7088k) {
        if (c7088k == null) {
            return -1;
        }
        return c7088k.m28539zc();
    }

    /* JADX INFO: renamed from: i */
    private static int m43844i(C7088k c7088k) {
        int iM54586z;
        if (c7088k == null) {
            return -1;
        }
        C7762a c7762aM28208fy = c7088k.m28208fy();
        int iMo28807c = c7762aM28208fy != null ? c7762aM28208fy.mo28807c() : -1;
        return ((iMo28807c <= 0 || iMo28807c >= 10) && (iM54586z = C11136po.m54586z(c7088k)) > 0 && iM54586z < 10) ? iM54586z : iMo28807c;
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9277a m43846vf(C7088k c7088k, C10653ju c10653ju) {
        if (c7088k == null || m43844i(c7088k) != 5) {
            return null;
        }
        if ((c10653ju instanceof C9472a) && ((C9472a) c10653ju).m45187xj()) {
            return new C7383vf();
        }
        return new C9024vf();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43842a(C7088k c7088k) {
        return c7088k != null && C7084if.m28059t(c7088k) == 2 && m43845t(c7088k);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m43845t(C7088k c7088k) {
        return m43844i(c7088k) == 5;
    }
}
