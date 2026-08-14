package io.noties.markwon.image;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.util.Collection;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MediaDecoder {
    @NonNull
    public abstract Drawable decode(@Nullable String str, @NonNull InputStream inputStream);

    @NonNull
    public abstract Collection<String> supportedTypes();
}
