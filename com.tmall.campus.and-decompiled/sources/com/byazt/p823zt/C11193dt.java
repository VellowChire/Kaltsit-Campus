package com.byazt.p823zt;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.zt.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 71})
public class C11193dt {
    /* JADX INFO: renamed from: vf */
    public static Drawable m54929vf(Context context, C7043mj c7043mj) {
        if (context == null || c7043mj == null) {
            return null;
        }
        return m54928vf(context, (int) C11201y.m54956vf(context, c7043mj.m27131cz()), c7043mj.m27172qa(), c7043mj.m27193yz());
    }

    /* JADX INFO: renamed from: vf */
    public static Drawable m54928vf(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i, i2);
        }
        gradientDrawable.setColor(i3);
        return gradientDrawable;
    }
}
