package com.byazt.p302ci;

import android.graphics.PointF;
import com.byazt.p297cd.C7333vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10680h;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ci.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1097, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7351g implements InterfaceC7354ju<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    public final C7348a f31035a;

    /* JADX INFO: renamed from: vf */
    public final C7348a f31036vf;

    public C7351g(C7348a c7348a, C7348a c7348a2) {
        this.f31036vf = c7348a;
        this.f31035a = c7348a2;
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: t */
    public List<C7333vf<PointF>> mo31023t() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: a */
    public boolean mo31022a() {
        return this.f31036vf.mo31022a() && this.f31035a.mo31022a();
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: vf */
    public AbstractC10688vf<PointF, PointF> mo31024vf() {
        return new C10680h(this.f31036vf.mo31024vf(), this.f31035a.mo31024vf());
    }
}
