package io.noties.markwon;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import io.noties.markwon.Markwon;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactoryImpl;
import io.noties.markwon.MarkwonVisitorImpl;
import io.noties.markwon.core.MarkwonTheme;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.commonmark.parser.Parser;

/* JADX INFO: loaded from: classes8.dex */
class MarkwonBuilderImpl implements Markwon.Builder {
    private TextView.BufferType bufferType;
    private final Context context;
    private boolean fallbackToRawInputWhenEmpty;
    private final CopyOnWriteArrayList<MarkwonPlugin> plugins;
    private Markwon.TextSetter textSetter;
    private MarkwonTheme theme;

    public MarkwonBuilderImpl(@NonNull Context context) {
        this.bufferType = TextView.BufferType.SPANNABLE;
        this.fallbackToRawInputWhenEmpty = true;
        this.context = context;
        this.plugins = new CopyOnWriteArrayList<>();
    }

    public MarkwonBuilderImpl(@NonNull Context context, List<MarkwonPlugin> list) {
        this.bufferType = TextView.BufferType.SPANNABLE;
        this.fallbackToRawInputWhenEmpty = true;
        this.context = context;
        if (list != null) {
            this.plugins = new CopyOnWriteArrayList<>(list);
        } else {
            this.plugins = new CopyOnWriteArrayList<>();
        }
    }

    @Override // io.noties.markwon.Markwon.Builder
    @NonNull
    public Markwon.Builder bufferType(@NonNull TextView.BufferType bufferType) {
        this.bufferType = bufferType;
        return this;
    }

    @Override // io.noties.markwon.Markwon.Builder
    @NonNull
    public Markwon.Builder textSetter(@NonNull Markwon.TextSetter textSetter) {
        this.textSetter = textSetter;
        return this;
    }

    @Override // io.noties.markwon.Markwon.Builder
    @NonNull
    public Markwon.Builder usePlugin(@NonNull MarkwonPlugin markwonPlugin) {
        this.plugins.add(markwonPlugin);
        return this;
    }

    @Override // io.noties.markwon.Markwon.Builder
    @NonNull
    public Markwon.Builder usePlugins(@NonNull Iterable<? extends MarkwonPlugin> iterable) {
        for (MarkwonPlugin markwonPlugin : iterable) {
            markwonPlugin.getClass();
            this.plugins.add(markwonPlugin);
        }
        return this;
    }

    @Override // io.noties.markwon.Markwon.Builder
    @NonNull
    public Markwon.Builder fallbackToRawInputWhenEmpty(boolean z) {
        this.fallbackToRawInputWhenEmpty = z;
        return this;
    }

    @Override // io.noties.markwon.Markwon.Builder
    public Markwon.Builder setMarkdownTheme(MarkwonTheme markwonTheme) {
        this.theme = markwonTheme;
        return this;
    }

    @Override // io.noties.markwon.Markwon.Builder
    @NonNull
    public Markwon build() {
        if (this.plugins.isEmpty()) {
            throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
        }
        List<MarkwonPlugin> listPreparePlugins = preparePlugins(this.plugins);
        Parser.Builder builder = new Parser.Builder();
        MarkwonConfiguration.Builder builder2 = new MarkwonConfiguration.Builder();
        MarkwonVisitorImpl.BuilderImpl builderImpl = new MarkwonVisitorImpl.BuilderImpl();
        MarkwonSpansFactoryImpl.BuilderImpl builderImpl2 = new MarkwonSpansFactoryImpl.BuilderImpl();
        for (MarkwonPlugin markwonPlugin : listPreparePlugins) {
            markwonPlugin.configureParser(builder);
            markwonPlugin.configureConfiguration(builder2);
            markwonPlugin.configureVisitor(builderImpl);
            markwonPlugin.configureSpansFactory(builderImpl2);
        }
        MarkwonConfiguration markwonConfigurationBuild = builder2.build(this.theme, builderImpl2.build());
        return new MarkwonImpl(this.bufferType, this.textSetter, builder.build(), MarkwonVisitorFactory.create(builderImpl, markwonConfigurationBuild), markwonConfigurationBuild, Collections.unmodifiableList(listPreparePlugins), this.fallbackToRawInputWhenEmpty);
    }

    @NonNull
    private static List<MarkwonPlugin> preparePlugins(@NonNull List<MarkwonPlugin> list) {
        return new RegistryImpl(list).process();
    }
}
