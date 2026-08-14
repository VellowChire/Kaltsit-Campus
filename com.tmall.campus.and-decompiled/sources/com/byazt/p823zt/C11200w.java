package com.byazt.p823zt;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1;
import com.byazt.eyz.C7725vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8818l;
import com.byazt.p505ln.C8826qa;
import com.byazt.p588pm.C9500vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p797yu.GifView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.zt.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 80})
public class C11200w {

    /* JADX INFO: renamed from: vf */
    public static final byte[] f51313vf = m54949vf("VP8X");

    /* JADX INFO: renamed from: vf */
    private static byte[] m54949vf(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m54944t(final ImageView imageView, byte[] bArr, int i, int i2) {
        if (m54946vf(bArr)) {
            final C9500vf c9500vfM45433vf = C9500vf.m45433vf(ByteBuffer.wrap(bArr));
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.zt.w.1
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageDrawable(c9500vfM45433vf);
                }
            });
        } else {
            m54943dt(imageView, bArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54946vf(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        return C11199vf.m54940vf(bArr);
    }

    /* JADX INFO: renamed from: dt */
    private static void m54943dt(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap bitmapM33742vf = new C7725vf(i, i2, imageView.getScaleType(), Bitmap.Config.RGB_565, i, i2).m33742vf(bArr);
        if (bitmapM33742vf != null) {
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.zt.w.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapM33742vf);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54945vf(final ImageView imageView, byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
                C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.zt.w.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(drawableDecodeDrawable)) {
                            AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(drawableDecodeDrawable).start();
                        }
                        imageView.setImageDrawable(drawableDecodeDrawable);
                    }
                });
                return;
            } catch (IOException e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        m54943dt(imageView, bArr, i, i2);
    }

    /* JADX INFO: renamed from: a */
    public static void m54942a(ImageView imageView, byte[] bArr, int i, int i2) {
        try {
            if (imageView instanceof GifView) {
                ((GifView) imageView).m53632vf(bArr, false);
                return;
            }
            if (TextUtils.equals("png", C8818l.m41031vf(Arrays.copyOfRange(bArr, 0, C8818l.m41030vf())))) {
                m54944t(imageView, bArr, i, i2);
            } else if (m54947vf(bArr, 0)) {
                m54945vf(imageView, bArr, i, i2);
            } else {
                m54943dt(imageView, bArr, i, i2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54947vf(byte[] bArr, int i) {
        try {
            boolean zM54948vf = m54948vf(bArr, i + 12, f51313vf);
            int i2 = i + 20;
            if (bArr.length <= i2) {
                return false;
            }
            return zM54948vf && ((bArr[i2] & 2) == 2);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m54948vf(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
