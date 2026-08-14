package io.noties.markwon.image;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.util.Collection;

/* JADX INFO: loaded from: classes8.dex */
public abstract class SchemeHandler {
    @NonNull
    public abstract ImageItem handle(@NonNull String str, @NonNull Uri uri, int i, int i2);

    @NonNull
    public abstract Collection<String> supportedSchemes();
}
