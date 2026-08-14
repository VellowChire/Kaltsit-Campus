package io.noties.markwon.image;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.image.ImagesPlugin;
import io.noties.markwon.image.data.DataUriSchemeHandler;
import io.noties.markwon.image.network.NetworkSchemeHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes8.dex */
class AsyncDrawableLoaderBuilder {
    public static final String TAG = "AsyncDrawableLoader";
    MediaDecoder defaultMediaDecoder;
    ImagesPlugin.ErrorHandler errorHandler;
    ExecutorService executorService;
    boolean isBuilt;
    ImagesPlugin.PlaceholderProvider placeholderProvider;
    final Map<String, SchemeHandler> schemeHandlers = new HashMap(3);
    final Map<String, MediaDecoder> mediaDecoders = new HashMap(3);

    private void checkState() {
    }

    public AsyncDrawableLoaderBuilder() {
        Log.d(TAG, "AsyncDrawableLoaderBuilder construct");
        addSchemeHandler(DataUriSchemeHandler.create());
        addSchemeHandler(NetworkSchemeHandler.create());
        this.defaultMediaDecoder = DefaultMediaDecoder.create();
    }

    public void executorService(@NonNull ExecutorService executorService) {
        checkState();
        this.executorService = executorService;
    }

    public void addSchemeHandler(@NonNull SchemeHandler schemeHandler) {
        checkState();
        Iterator<String> it = schemeHandler.supportedSchemes().iterator();
        while (it.hasNext()) {
            this.schemeHandlers.put(it.next(), schemeHandler);
        }
    }

    public void addMediaDecoder(@NonNull MediaDecoder mediaDecoder) {
        checkState();
        Iterator<String> it = mediaDecoder.supportedTypes().iterator();
        while (it.hasNext()) {
            this.mediaDecoders.put(it.next(), mediaDecoder);
        }
    }

    public void defaultMediaDecoder(@Nullable MediaDecoder mediaDecoder) {
        checkState();
        this.defaultMediaDecoder = mediaDecoder;
    }

    public void removeSchemeHandler(@NonNull String str) {
        checkState();
        this.schemeHandlers.remove(str);
    }

    public void removeMediaDecoder(@NonNull String str) {
        checkState();
        this.mediaDecoders.remove(str);
    }

    public void placeholderProvider(@NonNull ImagesPlugin.PlaceholderProvider placeholderProvider) {
        checkState();
        this.placeholderProvider = placeholderProvider;
    }

    public void errorHandler(@NonNull ImagesPlugin.ErrorHandler errorHandler) {
        checkState();
        this.errorHandler = errorHandler;
    }

    @NonNull
    public AsyncDrawableLoader build() {
        Log.d(TAG, "build");
        checkState();
        this.isBuilt = true;
        if (this.executorService == null) {
            this.executorService = Utils.acquireNormalThreadPoolExecutor();
        }
        return new AsyncDrawableLoaderImpl(this);
    }
}
