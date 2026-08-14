package com.byazt.p764xe;

import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7332t;
import com.byazt.p297cd.C7333vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.xe.cz */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C10676cz<K, A> extends AbstractC10688vf<K, A> {

    /* JADX INFO: renamed from: dt */
    public final A f48934dt;

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: w */
    public float mo52451w() {
        return 1.0f;
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: vf */
    public void mo52450vf(float f) {
        this.f48973a = f;
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: a */
    public void mo52448a() {
        if (this.f48977t != null) {
            super.mo52448a();
        }
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: mj */
    public A mo52449mj() {
        C7332t<A> c7332t = this.f48977t;
        A a = this.f48934dt;
        return c7332t.m30950vf(0.0f, 0.0f, a, a, m52483y(), m52483y(), m52483y());
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: vf */
    public A mo52447vf(C7333vf<K> c7333vf, float f) {
        return mo52449mj();
    }
}
