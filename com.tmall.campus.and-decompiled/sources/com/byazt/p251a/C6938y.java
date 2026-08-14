package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import com.byazt.p425hx.C8187vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.C11042i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.a.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C6938y extends AbstractC6936vf {
    public C6938y(Context context, C8187vf c8187vf, String str) {
        super(context, c8187vf, str);
    }

    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    public Intent mo26484a() {
        Intent intent = new Intent(C11042i.f50595t + ".intent.action.OPEN_FILEMANAGER");
        intent.putExtra("CurrentDir", this.f28120t);
        intent.putExtra("first_position", 1);
        intent.putExtra("CurrentMode", 1);
        intent.putExtra("com.iqoo.secure", true);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(1073741824);
        return intent;
    }
}
