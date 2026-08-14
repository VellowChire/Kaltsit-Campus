package com.fluid.afm.network;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.image.ImageItem;
import io.noties.markwon.image.SchemeHandler;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class ImageLoaderSchemeHandler extends SchemeHandler {
    public static final String SCHEME_HTTP = "http";
    public static final String SCHEME_HTTPS = "https";
    private WeakReference<Context> mContextRef;

    @NonNull
    public static ImageLoaderSchemeHandler create(Context context) {
        return new ImageLoaderSchemeHandler(context);
    }

    public ImageLoaderSchemeHandler(Context context) {
        this.mContextRef = new WeakReference<>(context);
    }

    @Override // io.noties.markwon.image.SchemeHandler
    @NonNull
    public ImageItem handle(@NonNull String str, @NonNull Uri uri, int i, int i2) {
        try {
            Context context = this.mContextRef.get();
            Drawable drawableLoadImageSync = null;
            if (context != null) {
                drawableLoadImageSync = Utils.loadImageSync(context, str, i, i2, null);
            }
            if (drawableLoadImageSync != null) {
                return ImageItem.withResult(drawableLoadImageSync);
            }
            throw new IOException("loadImageSync: null, url: " + str);
        } catch (IOException e) {
            e = e;
            throw new IllegalStateException("Exception obtaining network resource: " + str, e);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IllegalStateException("Exception obtaining network resource: " + str, e);
        }
    }

    @Override // io.noties.markwon.image.SchemeHandler
    @NonNull
    public Collection<String> supportedSchemes() {
        return Arrays.asList("http", "https");
    }

    @Nullable
    public static String contentType(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(59);
        return iIndexOf > -1 ? str.substring(0, iIndexOf) : str;
    }
}
