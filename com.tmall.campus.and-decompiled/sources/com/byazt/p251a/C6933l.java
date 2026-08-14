package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import com.byazt.p360f.C7735t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.a.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C6933l extends AbstractC6936vf {
    public C6933l(Context context, C8187vf c8187vf, String str) {
        super(context, c8187vf, str);
    }

    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    public Intent mo26484a() {
        String strM37114t = this.f28119a.m37114t("s");
        String strM33802vf = C7735t.m33802vf(this.f28119a.m37114t("ag"), strM37114t);
        String strM33802vf2 = C7735t.m33802vf(this.f28119a.m37114t("ah"), strM37114t);
        String strM33802vf3 = C7735t.m33802vf(this.f28119a.m37114t("ai"), strM37114t);
        String strM33802vf4 = C7735t.m33802vf(this.f28119a.m37114t("aj"), strM37114t);
        Intent intent = new Intent();
        intent.putExtra(strM33802vf, this.f28120t);
        intent.putExtra(strM33802vf2, "*/*");
        intent.putExtra(strM33802vf3, true);
        intent.setAction(strM33802vf4);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        return intent;
    }
}
