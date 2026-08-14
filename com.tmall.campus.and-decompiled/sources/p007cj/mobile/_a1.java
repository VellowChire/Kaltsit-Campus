package p007cj.mobile;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Size;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class _a1 implements _a0 {

    /* JADX INFO: renamed from: _a */
    public static final _a1 f217_a = new _a1();

    /* JADX INFO: renamed from: cj.mobile._a1$_a */
    public class C1450_a implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ int f218_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ int f219_b;

        /* JADX INFO: renamed from: cj.mobile._a1$_a$_a */
        public class _a implements ImageDecoder$OnPartialImageListener {
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        public C1450_a(int i, int i2) {
            this.f218_a = i;
            this.f219_b = i2;
        }

        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            int i;
            int i2;
            imageDecoder.setOnPartialImageListener(new _a());
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            if (width <= 0 || height <= 0 || (i = this.f218_a) <= 0 || (i2 = this.f219_b) <= 0) {
                return;
            }
            if (width > i || height > i2) {
                float f = ((long) width) * ((long) i2) > ((long) i) * ((long) height) ? i / width : i2 / height;
                imageDecoder.setTargetSize(Math.round(size.getWidth() * f), Math.round(f * size.getHeight()));
            }
        }
    }

    @Override // p007cj.mobile._a0
    /* JADX INFO: renamed from: _a */
    public final Object mo372_a(_c2 _c2Var) {
        try {
            if (Build.VERSION.SDK_INT >= 28 && _c2Var.m487_a().m476_c() == 14) {
                int i = _c2Var.f438_a;
                int i2 = _c2Var.f439_b;
                _bz _bzVarM487_a = _c2Var.m487_a();
                if (_bzVarM487_a.f425_f == null) {
                    _bzVarM487_a.f425_f = _bzVarM487_a.f421_b.mo483_b();
                }
                return ImageDecoder.decodeDrawable(ImageDecoder.createSource(ByteBuffer.wrap(_bzVarM487_a.f425_f)), new C1450_a(i, i2));
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
