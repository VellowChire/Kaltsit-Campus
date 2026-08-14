package io.noties.markwon.image;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ImageItem {
    @NonNull
    public abstract WithDecodingNeeded getAsWithDecodingNeeded();

    @NonNull
    public abstract WithResult getAsWithResult();

    public abstract boolean hasDecodingNeeded();

    public abstract boolean hasResult();

    @NonNull
    public static ImageItem withResult(@NonNull Drawable drawable) {
        return new WithResult(drawable);
    }

    @NonNull
    public static ImageItem withDecodingNeeded(@Nullable String str, @NonNull InputStream inputStream) {
        return new WithDecodingNeeded(str, inputStream);
    }

    private ImageItem() {
    }

    public static class WithResult extends ImageItem {
        private final Drawable result;

        @Override // io.noties.markwon.image.ImageItem
        @NonNull
        public WithResult getAsWithResult() {
            return this;
        }

        @Override // io.noties.markwon.image.ImageItem
        public boolean hasDecodingNeeded() {
            return false;
        }

        @Override // io.noties.markwon.image.ImageItem
        public boolean hasResult() {
            return true;
        }

        private WithResult(@NonNull Drawable drawable) {
            super();
            this.result = drawable;
        }

        @NonNull
        public Drawable result() {
            return this.result;
        }

        @Override // io.noties.markwon.image.ImageItem
        @NonNull
        public WithDecodingNeeded getAsWithDecodingNeeded() {
            throw new IllegalStateException();
        }
    }

    public static class WithDecodingNeeded extends ImageItem {
        private final String contentType;
        private final InputStream inputStream;

        @Override // io.noties.markwon.image.ImageItem
        @NonNull
        public WithDecodingNeeded getAsWithDecodingNeeded() {
            return this;
        }

        @Override // io.noties.markwon.image.ImageItem
        public boolean hasDecodingNeeded() {
            return true;
        }

        @Override // io.noties.markwon.image.ImageItem
        public boolean hasResult() {
            return false;
        }

        private WithDecodingNeeded(@Nullable String str, @NonNull InputStream inputStream) {
            super();
            this.contentType = str;
            this.inputStream = inputStream;
        }

        @Nullable
        public String contentType() {
            return this.contentType;
        }

        @NonNull
        public InputStream inputStream() {
            return this.inputStream;
        }

        @Override // io.noties.markwon.image.ImageItem
        @NonNull
        public WithResult getAsWithResult() {
            throw new IllegalStateException();
        }
    }
}
