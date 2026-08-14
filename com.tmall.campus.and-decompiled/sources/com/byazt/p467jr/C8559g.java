package com.byazt.p467jr;

import android.app.Activity;
import android.util.SparseArray;
import com.byazt.p505ln.C8826qa;
import com.byazt.p523mj.AbstractC8949a;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jr.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 509, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8559g extends AbstractC8562t {
    public C8559g(AbstractC8949a abstractC8949a, Function<SparseArray<Object>, Object> function) {
        super(abstractC8949a, function);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void showAd(Activity activity, Object obj, String str) {
        try {
            showAd(activity);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    public void showAd(Activity activity) {
        AbstractC8949a abstractC8949a = ((AbstractC8562t) this).f37720y;
        if (abstractC8949a != null) {
            abstractC8949a.mediationCallShow();
        }
        if (((AbstractC8562t) this).f37719g != null) {
            ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8113).m43889vf(20033, activity).m43890vf(Void.class).m43887a());
        }
    }
}
