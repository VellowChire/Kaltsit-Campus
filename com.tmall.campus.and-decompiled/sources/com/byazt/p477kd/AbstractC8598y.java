package com.byazt.p477kd;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.byazt.p459jg.InterfaceC8518mj;
import com.byazt.p459jg.InterfaceC8521w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.kd.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 322, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public abstract class AbstractC8598y<R extends InterfaceC8521w, W extends InterfaceC8518mj> {

    /* JADX INFO: renamed from: fo */
    public int f38140fo;

    /* JADX INFO: renamed from: g */
    public int f38141g;

    /* JADX INFO: renamed from: l */
    public int f38144l;

    /* JADX INFO: renamed from: mj */
    public final R f38145mj;

    /* JADX INFO: renamed from: y */
    public int f38146y;

    /* JADX INFO: renamed from: z */
    public int f38147z;

    /* JADX INFO: renamed from: ju */
    public final Rect f38143ju = new Rect();

    /* JADX INFO: renamed from: h */
    public final Rect f38142h = new Rect();

    /* JADX INFO: renamed from: vf */
    public abstract Bitmap mo39793vf(Canvas canvas, Paint paint, int i, Bitmap bitmap, W w);

    public AbstractC8598y(R r) {
        this.f38145mj = r;
    }
}
