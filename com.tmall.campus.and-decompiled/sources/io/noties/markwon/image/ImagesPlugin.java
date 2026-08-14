package io.noties.markwon.image;

import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.fluid.afm.StreamOutStateObserver;
import com.fluid.afm.func.IImageClickCallback;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.commonmark.node.Image;

/* JADX INFO: loaded from: classes8.dex */
public class ImagesPlugin extends AbstractMarkwonPlugin implements StreamOutStateObserver {
    public static final String TAG = "MD_ImagesPlugin";
    private final AsyncDrawableLoaderBuilder builder;
    public ImageSpanFactory imageSpanFactory;

    public interface ErrorHandler {
        @Nullable
        Drawable handleError(@NonNull String str, @NonNull Throwable th);
    }

    public interface ImagesConfigure {
        void configureImages(@NonNull ImagesPlugin imagesPlugin);
    }

    public interface PlaceholderProvider {
        @Nullable
        Drawable providePlaceholder(@NonNull AsyncDrawable asyncDrawable);
    }

    @Override // com.fluid.afm.StreamOutStateObserver
    public void onStreamOutStateChanged(boolean z) {
        this.imageSpanFactory.onStreamOutStateChanged(z);
    }

    @NonNull
    public static ImagesPlugin create() {
        return new ImagesPlugin();
    }

    @NonNull
    public static ImagesPlugin create(IImageClickCallback iImageClickCallback) {
        return new ImagesPlugin(iImageClickCallback);
    }

    @NonNull
    public static ImagesPlugin create(@NonNull ImagesConfigure imagesConfigure) {
        ImagesPlugin imagesPlugin = new ImagesPlugin();
        imagesConfigure.configureImages(imagesPlugin);
        return imagesPlugin;
    }

    public ImagesPlugin() {
        this(new AsyncDrawableLoaderBuilder());
        this.imageSpanFactory = new ImageSpanFactory();
    }

    public ImagesPlugin(IImageClickCallback iImageClickCallback) {
        this(new AsyncDrawableLoaderBuilder());
        ImageSpanFactory imageSpanFactory = new ImageSpanFactory();
        this.imageSpanFactory = imageSpanFactory;
        imageSpanFactory.setImageCallback(iImageClickCallback);
    }

    @VisibleForTesting
    public ImagesPlugin(@NonNull AsyncDrawableLoaderBuilder asyncDrawableLoaderBuilder) {
        this.builder = asyncDrawableLoaderBuilder;
    }

    @NonNull
    public ImagesPlugin executorService(@NonNull ExecutorService executorService) {
        this.builder.executorService(executorService);
        return this;
    }

    @NonNull
    public ImagesPlugin addSchemeHandler(@NonNull SchemeHandler schemeHandler) {
        this.builder.addSchemeHandler(schemeHandler);
        return this;
    }

    @NonNull
    public ImagesPlugin addMediaDecoder(@NonNull MediaDecoder mediaDecoder) {
        this.builder.addMediaDecoder(mediaDecoder);
        return this;
    }

    @NonNull
    public ImagesPlugin defaultMediaDecoder(@Nullable MediaDecoder mediaDecoder) {
        this.builder.defaultMediaDecoder(mediaDecoder);
        return this;
    }

    @NonNull
    public ImagesPlugin removeSchemeHandler(@NonNull String str) {
        this.builder.removeSchemeHandler(str);
        return this;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    @NonNull
    public String processMarkdown(@NonNull String str) {
        return Pattern.compile("!\\[.*?\\]\\([^)]*$|!\\[[^\\]]*$|!\\[[^\\]]*\\]$").matcher(str).replaceAll("![]()");
    }

    @NonNull
    public ImagesPlugin removeMediaDecoder(@NonNull String str) {
        this.builder.removeMediaDecoder(str);
        return this;
    }

    @NonNull
    public ImagesPlugin placeholderProvider(@NonNull PlaceholderProvider placeholderProvider) {
        this.builder.placeholderProvider(placeholderProvider);
        return this;
    }

    @NonNull
    public ImagesPlugin errorHandler(@NonNull ErrorHandler errorHandler) {
        this.builder.errorHandler(errorHandler);
        return this;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureConfiguration(@NonNull MarkwonConfiguration.Builder builder) {
        Log.d(TAG, "configureConfiguration");
        builder.asyncDrawableLoader(this.builder.build());
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(@NonNull MarkwonSpansFactory.Builder builder) {
        Log.d(TAG, "configureSpansFactory");
        builder.setFactory(Image.class, this.imageSpanFactory);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void beforeSetText(@NonNull TextView textView, @NonNull Spanned spanned) {
        AsyncDrawableScheduler.unschedule(textView);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void afterSetText(@NonNull TextView textView) {
        AsyncDrawableScheduler.schedule(textView);
    }
}
