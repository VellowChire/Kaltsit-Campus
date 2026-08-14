package io.noties.markwon.ext.latex;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.VisibleForTesting;
import com.fluid.afm.StreamOutStateObserver;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonPlugin;
import io.noties.markwon.MarkwonVisitor;
import io.noties.markwon.ext.latex.JLatexMathBlockParser;
import io.noties.markwon.ext.latex.JLatexMathBlockParserLegacy;
import io.noties.markwon.ext.latex.JLatexMathTheme;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableLoader;
import io.noties.markwon.image.AsyncDrawableScheduler;
import io.noties.markwon.image.AsyncDrawableSpan;
import io.noties.markwon.image.DrawableUtils;
import io.noties.markwon.image.ImageSizeResolver;
import io.noties.markwon.inlineparser.MarkwonInlineParserPlugin;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.commonmark.parser.Parser;
import ru.noties.jlatexmath.JLatexMathAndroid;
import ru.noties.jlatexmath.JLatexMathDrawable;

/* JADX INFO: loaded from: classes8.dex */
public class JLatexMathPlugin extends AbstractMarkwonPlugin implements StreamOutStateObserver {

    @VisibleForTesting
    final Config config;
    private final JLatextAsyncDrawableLoader jLatextAsyncDrawableLoader;
    private boolean mIsStreamingOutput = false;
    public ConcurrentHashMap<String, AsyncDrawableSpan> mLatexDesCache = new ConcurrentHashMap<>();
    private final JLatexBlockImageSizeResolver jLatexBlockImageSizeResolver = new JLatexBlockImageSizeResolver(false);
    private final ImageSizeResolver inlineImageSizeResolver = new InlineImageSizeResolver();

    public interface BuilderConfigure {
        void configureBuilder(@NonNull Builder builder);
    }

    public interface ErrorHandler {
        @Nullable
        Drawable handleError(@NonNull String str, @NonNull Throwable th);
    }

    public static void init(Context context) {
        JLatexMathAndroid.init(context);
    }

    @Override // com.fluid.afm.StreamOutStateObserver
    public void onStreamOutStateChanged(boolean z) {
        this.mIsStreamingOutput = z;
        if (z) {
            return;
        }
        this.mLatexDesCache.clear();
    }

    @NonNull
    public static JLatexMathPlugin create(float f) {
        return new JLatexMathPlugin(builder(f).build());
    }

    @NonNull
    public static JLatexMathPlugin create(@Px float f, @Px float f2) {
        return new JLatexMathPlugin(builder(f, f2).build());
    }

    @NonNull
    public static JLatexMathPlugin create(@NonNull Config config) {
        return new JLatexMathPlugin(config);
    }

    @NonNull
    public static JLatexMathPlugin create(@Px float f, @NonNull BuilderConfigure builderConfigure) {
        Builder builder = builder(f);
        builderConfigure.configureBuilder(builder);
        return new JLatexMathPlugin(builder.build());
    }

    @NonNull
    public static JLatexMathPlugin create(@Px float f, @Px float f2, @NonNull BuilderConfigure builderConfigure) {
        Builder builder = builder(f, f2);
        builderConfigure.configureBuilder(builder);
        return new JLatexMathPlugin(builder.build());
    }

    @NonNull
    public static Builder builder(@Px float f) {
        return new Builder(JLatexMathTheme.builder(f));
    }

    @NonNull
    public static Builder builder(@Px float f, @Px float f2) {
        return new Builder(JLatexMathTheme.builder(f, f2));
    }

    @VisibleForTesting
    public static class Config {
        final boolean blocksEnabled;
        final boolean blocksLegacy;
        final ErrorHandler errorHandler;
        final ExecutorService executorService;
        final boolean inlinesEnabled;
        final JLatexMathTheme theme;

        public Config(@NonNull Builder builder) {
            this.theme = builder.theme.build();
            this.blocksEnabled = builder.blocksEnabled;
            this.blocksLegacy = builder.blocksLegacy;
            this.inlinesEnabled = builder.inlinesEnabled;
            this.errorHandler = builder.errorHandler;
            ExecutorService executorService = builder.executorService;
            this.executorService = executorService == null ? Executors.newCachedThreadPool() : executorService;
        }
    }

    public JLatexMathPlugin(@NonNull Config config) {
        this.config = config;
        this.jLatextAsyncDrawableLoader = new JLatextAsyncDrawableLoader(config);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configure(@NonNull MarkwonPlugin.Registry registry) {
        if (this.config.inlinesEnabled) {
            ((MarkwonInlineParserPlugin) registry.require(MarkwonInlineParserPlugin.class)).factoryBuilder().addInlineProcessor(new JLatexMathInlineProcessor());
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureParser(@NonNull Parser.Builder builder) {
        Config config = this.config;
        if (config.blocksEnabled) {
            if (config.blocksLegacy) {
                builder.customBlockParserFactory(new JLatexMathBlockParserLegacy.Factory());
            } else {
                builder.customBlockParserFactory(new JLatexMathBlockParser.Factory());
            }
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureVisitor(@NonNull MarkwonVisitor.Builder builder) {
        addBlockVisitor(builder);
        addInlineVisitor(builder);
    }

    private void addBlockVisitor(@NonNull MarkwonVisitor.Builder builder) {
        if (this.config.blocksEnabled) {
            builder.mo86420on(JLatexMathBlock.class, new MarkwonVisitor.NodeVisitor<JLatexMathBlock>() { // from class: io.noties.markwon.ext.latex.JLatexMathPlugin.1
                @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
                public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull JLatexMathBlock jLatexMathBlock) {
                    markwonVisitor.blockStart(jLatexMathBlock);
                    String strLatex = jLatexMathBlock.latex();
                    int length = markwonVisitor.length();
                    markwonVisitor.builder().append(JLatexMathPlugin.prepareLatexTextPlaceholder(strLatex));
                    JLatexMathPlugin.this.handleVisitorAndJLatex(markwonVisitor, strLatex, length, "BlockVisitor");
                    markwonVisitor.blockEnd(jLatexMathBlock);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleVisitorAndJLatex(MarkwonVisitor markwonVisitor, String str, int i, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AsyncDrawableSpan jLatexAsyncDrawableSpan = this.mLatexDesCache.get(str);
        if (isStreamingOutput() && jLatexAsyncDrawableSpan != null) {
            markwonVisitor.setSpans(i, jLatexAsyncDrawableSpan);
            return;
        }
        MarkwonConfiguration markwonConfigurationConfiguration = markwonVisitor.configuration();
        if (jLatexAsyncDrawableSpan == null || !jLatexAsyncDrawableSpan.getDrawable().hasResult()) {
            jLatexAsyncDrawableSpan = new JLatexAsyncDrawableSpan(markwonConfigurationConfiguration.theme(), new JLatextAsyncDrawable(str, this.jLatextAsyncDrawableLoader, "BlockVisitor".equals(str2) ? this.jLatexBlockImageSizeResolver : this.inlineImageSizeResolver, null, true), this.config.theme.blockTextColor());
            if (isStreamingOutput()) {
                this.mLatexDesCache.put(str, jLatexAsyncDrawableSpan);
            }
        }
        markwonVisitor.setSpans(i, jLatexAsyncDrawableSpan);
        if (isStreamingOutput()) {
            return;
        }
        this.mLatexDesCache.put(str, jLatexAsyncDrawableSpan);
    }

    private boolean isStreamingOutput() {
        return this.mIsStreamingOutput;
    }

    private void addInlineVisitor(@NonNull MarkwonVisitor.Builder builder) {
        if (this.config.inlinesEnabled) {
            builder.mo86420on(JLatexMathNode.class, new MarkwonVisitor.NodeVisitor<JLatexMathNode>() { // from class: io.noties.markwon.ext.latex.JLatexMathPlugin.2
                @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
                public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull JLatexMathNode jLatexMathNode) {
                    String strLatex = jLatexMathNode.latex();
                    int length = markwonVisitor.length();
                    markwonVisitor.builder().append(JLatexMathPlugin.prepareLatexTextPlaceholder(strLatex));
                    JLatexMathPlugin.this.handleVisitorAndJLatex(markwonVisitor, strLatex, length, "InlineVisitor");
                }
            });
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void beforeSetText(@NonNull TextView textView, @NonNull Spanned spanned) {
        AsyncDrawableScheduler.unschedule(textView);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void afterSetText(@NonNull TextView textView) {
        AsyncDrawableScheduler.schedule(textView);
    }

    @NonNull
    @VisibleForTesting
    public static String prepareLatexTextPlaceholder(@NonNull String str) {
        return str.replace('\n', ' ').trim();
    }

    public static class Builder {
        private boolean blocksEnabled = true;
        private boolean blocksLegacy;
        private ErrorHandler errorHandler;
        private ExecutorService executorService;
        private boolean inlinesEnabled;
        private final JLatexMathTheme.Builder theme;

        public Builder(@NonNull JLatexMathTheme.Builder builder) {
            this.theme = builder;
        }

        @NonNull
        public JLatexMathTheme.Builder theme() {
            return this.theme;
        }

        @NonNull
        public Builder blocksEnabled(boolean z) {
            this.blocksEnabled = z;
            return this;
        }

        @NonNull
        public Builder blocksLegacy(boolean z) {
            this.blocksLegacy = z;
            return this;
        }

        @NonNull
        public Builder inlinesEnabled(boolean z) {
            this.inlinesEnabled = z;
            return this;
        }

        @NonNull
        public Builder errorHandler(@Nullable ErrorHandler errorHandler) {
            this.errorHandler = errorHandler;
            return this;
        }

        @NonNull
        public Builder executorService(@NonNull ExecutorService executorService) {
            this.executorService = executorService;
            return this;
        }

        @NonNull
        public Config build() {
            return new Config(this);
        }
    }

    public static class JLatextAsyncDrawableLoader extends AsyncDrawableLoader {
        private final Config config;
        private final Handler handler = new Handler(Looper.getMainLooper());
        private final Map<AsyncDrawable, Future<?>> cache = new HashMap(3);

        @Override // io.noties.markwon.image.AsyncDrawableLoader
        @Nullable
        public Drawable placeholder(@NonNull AsyncDrawable asyncDrawable) {
            return null;
        }

        public JLatextAsyncDrawableLoader(@NonNull Config config) {
            this.config = config;
        }

        @Override // io.noties.markwon.image.AsyncDrawableLoader
        public void load(@NonNull final AsyncDrawable asyncDrawable) {
            if (this.cache.get(asyncDrawable) == null) {
                this.cache.put(asyncDrawable, this.config.executorService.submit(new Runnable() { // from class: io.noties.markwon.ext.latex.JLatexMathPlugin.JLatextAsyncDrawableLoader.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            execute();
                        } catch (Throwable th) {
                            ErrorHandler errorHandler = JLatextAsyncDrawableLoader.this.config.errorHandler;
                            if (errorHandler == null) {
                                MDLogger.m55714e("JLatexMathPlugin", "Error displaying latex: `" + asyncDrawable.getDestination() + "`", th);
                                return;
                            }
                            Drawable drawableHandleError = errorHandler.handleError(asyncDrawable.getDestination(), th);
                            if (drawableHandleError != null) {
                                DrawableUtils.applyIntrinsicBoundsIfEmpty(drawableHandleError);
                                JLatextAsyncDrawableLoader.this.setResult(asyncDrawable, drawableHandleError);
                            }
                        }
                    }

                    private void execute() {
                        JLatextAsyncDrawable jLatextAsyncDrawable = (JLatextAsyncDrawable) asyncDrawable;
                        JLatextAsyncDrawableLoader.this.setResult(asyncDrawable, jLatextAsyncDrawable.isBlock() ? JLatextAsyncDrawableLoader.this.createBlockDrawable(jLatextAsyncDrawable) : JLatextAsyncDrawableLoader.this.createInlineDrawable(jLatextAsyncDrawable));
                    }
                }));
            }
        }

        @Override // io.noties.markwon.image.AsyncDrawableLoader
        public void cancel(@NonNull AsyncDrawable asyncDrawable) {
            Future<?> futureRemove = this.cache.remove(asyncDrawable);
            if (futureRemove != null) {
                futureRemove.cancel(true);
            }
            this.handler.removeCallbacksAndMessages(asyncDrawable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public JLatexMathDrawable createBlockDrawable(@NonNull JLatextAsyncDrawable jLatextAsyncDrawable) {
            String destination = jLatextAsyncDrawable.getDestination();
            JLatexMathTheme jLatexMathTheme = this.config.theme;
            JLatexMathTheme.BackgroundProvider backgroundProviderBlockBackgroundProvider = jLatexMathTheme.blockBackgroundProvider();
            JLatexMathTheme.Padding paddingBlockPadding = jLatexMathTheme.blockPadding();
            int iBlockTextColor = jLatexMathTheme.blockTextColor();
            JLatexMathDrawable.Builder builderAlign = JLatexMathDrawable.builder(destination).textSize(jLatexMathTheme.blockTextSize()).align(jLatexMathTheme.blockHorizontalAlignment());
            if (backgroundProviderBlockBackgroundProvider != null) {
                builderAlign.background(backgroundProviderBlockBackgroundProvider.provide());
            }
            if (paddingBlockPadding != null) {
                builderAlign.padding(paddingBlockPadding.left, paddingBlockPadding.f79132top, paddingBlockPadding.right, paddingBlockPadding.bottom);
            }
            if (iBlockTextColor != 0) {
                builderAlign.color(iBlockTextColor);
            }
            return builderAlign.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public JLatexMathDrawable createInlineDrawable(@NonNull JLatextAsyncDrawable jLatextAsyncDrawable) {
            String destination = jLatextAsyncDrawable.getDestination();
            JLatexMathTheme jLatexMathTheme = this.config.theme;
            JLatexMathTheme.BackgroundProvider backgroundProviderInlineBackgroundProvider = jLatexMathTheme.inlineBackgroundProvider();
            JLatexMathTheme.Padding paddingInlinePadding = jLatexMathTheme.inlinePadding();
            int iInlineTextColor = jLatexMathTheme.inlineTextColor();
            JLatexMathDrawable.Builder builderTextSize = JLatexMathDrawable.builder(destination).textSize(jLatexMathTheme.inlineTextSize());
            if (backgroundProviderInlineBackgroundProvider != null) {
                builderTextSize.background(backgroundProviderInlineBackgroundProvider.provide());
            }
            if (paddingInlinePadding != null) {
                builderTextSize.padding(paddingInlinePadding.left, paddingInlinePadding.f79132top, paddingInlinePadding.right, paddingInlinePadding.bottom);
            }
            if (iInlineTextColor != 0) {
                builderTextSize.color(iInlineTextColor);
            }
            return builderTextSize.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResult(@NonNull final AsyncDrawable asyncDrawable, @NonNull final Drawable drawable) {
            this.handler.postAtTime(new Runnable() { // from class: io.noties.markwon.ext.latex.JLatexMathPlugin.JLatextAsyncDrawableLoader.2
                @Override // java.lang.Runnable
                public void run() {
                    if (JLatextAsyncDrawableLoader.this.cache.remove(asyncDrawable) == null || !asyncDrawable.isAttached()) {
                        return;
                    }
                    asyncDrawable.setResult(drawable);
                }
            }, asyncDrawable, SystemClock.uptimeMillis());
        }
    }

    public static class InlineImageSizeResolver extends ImageSizeResolver {
        private InlineImageSizeResolver() {
        }

        @Override // io.noties.markwon.image.ImageSizeResolver
        @NonNull
        public Rect resolveImageSize(@NonNull AsyncDrawable asyncDrawable) {
            Rect bounds = asyncDrawable.getResult().getBounds();
            int lastKnownCanvasWidth = asyncDrawable.getLastKnownCanvasWidth();
            int iWidth = bounds.width();
            if (iWidth <= lastKnownCanvasWidth) {
                return bounds;
            }
            return new Rect(0, 0, lastKnownCanvasWidth, (int) ((lastKnownCanvasWidth / (iWidth / bounds.height())) + 0.5f));
        }
    }
}
