package io.unicorn.plugin.image;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public interface ExternalAdapterImageProvider {

    @Keep
    public interface AnimatedBitmap {
        Bitmap getBufferBitmap();

        double getDuration();

        int getFrameCount();

        void pause();

        void resume();

        void start();

        void stop();
    }

    @Keep
    public interface Request {
        void cancel();
    }

    @Keep
    public interface Response {
        void finish(Image image);
    }

    void dispatchAsyncThread(long j);

    void log(String str);

    @Keep
    Request request(@NonNull String str, int i, int i2, Map<String, String> map, Map<String, String> map2, @NonNull Response response);

    @Keep
    public static final class Image {
        private final AnimatedBitmap animatedBitmap;
        private final Vector<Bitmap> bitmaps;
        private int cacheType;
        private final double duration;
        private final int frameCount;
        private final boolean isAnimatedEnd;
        private final boolean isSingleBitmapAnimated;

        public Image(@NonNull Bitmap bitmap) {
            Vector<Bitmap> vector = new Vector<>();
            this.bitmaps = vector;
            vector.add(bitmap);
            this.duration = 0.0d;
            this.frameCount = 1;
            this.isSingleBitmapAnimated = false;
            this.animatedBitmap = null;
            this.isAnimatedEnd = false;
            this.cacheType = 0;
        }

        public Image(@NonNull Bitmap bitmap, boolean z) {
            Vector<Bitmap> vector = new Vector<>();
            this.bitmaps = vector;
            vector.add(bitmap);
            this.duration = 0.0d;
            this.frameCount = 1;
            this.isSingleBitmapAnimated = false;
            this.animatedBitmap = null;
            this.isAnimatedEnd = z;
            this.cacheType = 0;
        }

        public Image(@NonNull Vector<Bitmap> vector, double d) {
            this.bitmaps = vector;
            this.duration = d < 0.0d ? 1.0d : d;
            this.frameCount = vector.size();
            this.isSingleBitmapAnimated = false;
            this.animatedBitmap = null;
            this.isAnimatedEnd = false;
            this.cacheType = 0;
        }

        public Image(@NonNull AnimatedBitmap animatedBitmap) {
            Vector<Bitmap> vector = new Vector<>();
            this.bitmaps = vector;
            vector.add(animatedBitmap.getBufferBitmap());
            this.duration = animatedBitmap.getDuration();
            this.frameCount = animatedBitmap.getFrameCount();
            this.isSingleBitmapAnimated = true;
            this.animatedBitmap = animatedBitmap;
            this.isAnimatedEnd = false;
            this.cacheType = 0;
        }

        public double getDuration() {
            return this.duration;
        }

        public int getFrameCount() {
            return this.frameCount;
        }

        public int getBitmapCount() {
            return this.bitmaps.size();
        }

        public boolean isMultiframe() {
            return this.frameCount > 1;
        }

        public boolean isSingleBitmapAnimated() {
            return this.isSingleBitmapAnimated;
        }

        public boolean isAnimatedEnd() {
            return this.isAnimatedEnd;
        }

        public void setCacheType(int i) {
            this.cacheType = i;
        }

        public int getCacheType() {
            return this.cacheType;
        }

        public Bitmap getBitmap() {
            if (this.bitmaps.size() > 0) {
                return this.bitmaps.firstElement();
            }
            return null;
        }

        public Bitmap getBitmap(int i) {
            if (i < this.bitmaps.size()) {
                return this.bitmaps.elementAt(i);
            }
            return null;
        }

        public Bitmap[] getBitmaps() {
            Object[] array = this.bitmaps.toArray();
            return (Bitmap[]) Arrays.copyOf(array, array.length, Bitmap[].class);
        }

        public void start() {
            AnimatedBitmap animatedBitmap = this.animatedBitmap;
            if (animatedBitmap != null) {
                animatedBitmap.start();
            }
        }

        public void stop() {
            AnimatedBitmap animatedBitmap = this.animatedBitmap;
            if (animatedBitmap != null) {
                animatedBitmap.stop();
            }
        }

        public void resume() {
            AnimatedBitmap animatedBitmap = this.animatedBitmap;
            if (animatedBitmap != null) {
                animatedBitmap.resume();
            }
        }

        public void pause() {
            AnimatedBitmap animatedBitmap = this.animatedBitmap;
            if (animatedBitmap != null) {
                animatedBitmap.pause();
            }
        }
    }
}
