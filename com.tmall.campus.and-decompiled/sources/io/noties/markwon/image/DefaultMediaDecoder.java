package io.noties.markwon.image;

import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultMediaDecoder extends MediaDecoder {
    public static final String TAG = "DefaultMediaDecoder";
    private final Resources resources;

    @NonNull
    public static DefaultMediaDecoder create() {
        return new DefaultMediaDecoder(Resources.getSystem());
    }

    @NonNull
    public static DefaultMediaDecoder create(@NonNull Resources resources) {
        return new DefaultMediaDecoder(resources);
    }

    public DefaultMediaDecoder(Resources resources) {
        this.resources = resources;
    }

    @Override // io.noties.markwon.image.MediaDecoder
    @NonNull
    public Drawable decode(@Nullable String str, @NonNull InputStream inputStream) {
        Log.d(TAG, "DefaultMediaDecoder decode");
        try {
            return new BitmapDrawable(this.resources, BitmapFactory.decodeStream(inputStream));
        } catch (Throwable th) {
            throw new IllegalStateException("Exception decoding input-stream", th);
        }
    }

    @Override // io.noties.markwon.image.MediaDecoder
    @NonNull
    public Collection<String> supportedTypes() {
        return Collections.emptySet();
    }
}
