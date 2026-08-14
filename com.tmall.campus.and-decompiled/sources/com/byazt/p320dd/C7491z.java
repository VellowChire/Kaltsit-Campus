package com.byazt.p320dd;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.byazt.p266as.C7048vf;
import com.byazt.p433if.C8318y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.dd.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7491z extends AbstractC7487t {

    /* JADX INFO: renamed from: fo */
    public final Path f31782fo;

    /* JADX INFO: renamed from: g */
    public final float[] f31783g;

    /* JADX INFO: renamed from: l */
    public AbstractC10688vf<ColorFilter, ColorFilter> f31784l;

    /* JADX INFO: renamed from: mj */
    public final RectF f31785mj;

    /* JADX INFO: renamed from: y */
    public final Paint f31786y;

    /* JADX INFO: renamed from: z */
    public final C7490y f31787z;

    public C7491z(C8318y c8318y, C7490y c7490y) {
        super(c8318y, c7490y);
        this.f31785mj = new RectF();
        C7048vf c7048vf = new C7048vf();
        this.f31786y = c7048vf;
        this.f31783g = new float[8];
        this.f31782fo = new Path();
        this.f31787z = c7490y;
        c7048vf.setAlpha(0);
        c7048vf.setStyle(Paint.Style.FILL);
        c7048vf.setColor(c7490y.m32030qa());
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        super.mo31892a(canvas, matrix, i);
        int iAlpha = Color.alpha(this.f31787z.m32030qa());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.f31680dt.m52470vf() == null ? 100 : this.f31680dt.m52470vf().mo52449mj().intValue())) / 100.0f) * 255.0f);
        this.f31786y.setAlpha(iIntValue);
        AbstractC10688vf<ColorFilter, ColorFilter> abstractC10688vf = this.f31784l;
        if (abstractC10688vf != null) {
            this.f31786y.setColorFilter(abstractC10688vf.mo52449mj());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f31783g;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f31787z.m32023jq();
            float[] fArr2 = this.f31783g;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f31787z.m32023jq();
            this.f31783g[5] = this.f31787z.m32016cz();
            float[] fArr3 = this.f31783g;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f31787z.m32016cz();
            matrix.mapPoints(this.f31783g);
            this.f31782fo.reset();
            Path path = this.f31782fo;
            float[] fArr4 = this.f31783g;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f31782fo;
            float[] fArr5 = this.f31783g;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f31782fo;
            float[] fArr6 = this.f31783g;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f31782fo;
            float[] fArr7 = this.f31783g;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f31782fo;
            float[] fArr8 = this.f31783g;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f31782fo.close();
            canvas.drawPath(this.f31782fo, this.f31786y);
        }
    }

    @Override // com.byazt.p320dd.AbstractC7487t, com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        super.mo31896vf(rectF, matrix, z);
        this.f31785mj.set(0.0f, 0.0f, this.f31787z.m32023jq(), this.f31787z.m32016cz());
        this.f31703vf.mapRect(this.f31785mj);
        rectF.set(this.f31785mj);
    }
}
