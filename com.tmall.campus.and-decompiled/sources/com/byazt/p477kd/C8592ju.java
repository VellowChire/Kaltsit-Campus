package com.byazt.p477kd;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.byazt.p459jg.C8515a;
import com.byazt.p459jg.C8520vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.kd.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 322, 3})
public class C8592ju extends AbstractC8598y<C8520vf, C8515a> {

    /* JADX INFO: renamed from: vf */
    public static final /* synthetic */ boolean f38111vf = true;

    public C8592ju(C8520vf c8520vf) {
        super(c8520vf);
    }

    @Override // com.byazt.p477kd.AbstractC8598y
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public Bitmap mo39793vf(Canvas canvas, Paint paint, int i, Bitmap bitmap, C8515a c8515a) {
        Bitmap bitmapDecodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap bitmap2 = null;
        try {
            ((C8520vf) this.f38145mj).mo39028d_();
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(((C8520vf) this.f38145mj).mo39030i(), null, options);
            } catch (IllegalArgumentException unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i;
                options2.inMutable = true;
                bitmapDecodeStream = BitmapFactory.decodeStream(((C8520vf) this.f38145mj).mo39030i(), null, options2);
            }
            try {
                if (!f38111vf && bitmapDecodeStream == null) {
                    throw new AssertionError();
                }
                paint.setXfermode(null);
                canvas.drawBitmap(bitmapDecodeStream, 0.0f, 0.0f, paint);
                return bitmapDecodeStream;
            } catch (IOException e) {
                e = e;
                bitmap2 = bitmapDecodeStream;
                C8826qa.m41139vf(e);
                return bitmap2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }
}
