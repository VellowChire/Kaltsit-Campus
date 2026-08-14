package com.fluid.afm.markdown;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import com.fluid.afm.C11538R;
import com.fluid.afm.MarkdownAwareMovementMethod;
import com.fluid.afm.func.IImageClickCallback;
import com.fluid.afm.markdown.code.CodeBlockPlugin;
import com.fluid.afm.markdown.html.CustomHtmlPlugin;
import com.fluid.afm.markdown.html.HtmlMarkTagHandler;
import com.fluid.afm.markdown.html.HtmlParaTagHandler;
import com.fluid.afm.markdown.html.HtmlSpanTagHandler;
import com.fluid.afm.markdown.icon.IconSpanHandler;
import com.fluid.afm.markdown.iconlink.IconLinkSpanHandler;
import com.fluid.afm.markdown.list.DefinitionListPlugin;
import com.fluid.afm.markdown.span.LinkClickSpan;
import com.fluid.afm.markdown.text.AfmTextPlugin;
import com.fluid.afm.markdown.widget.PrinterMarkDownTextView;
import com.fluid.afm.network.ImageLoaderSchemeHandler;
import com.fluid.afm.styles.MarkdownStyles;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CorePlugin;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.ext.latex.JLatexMathPlugin;
import io.noties.markwon.ext.strikethrough.StrikethroughPlugin;
import io.noties.markwon.ext.tables.TablePlugin;
import io.noties.markwon.ext.tasklist.TaskListPlugin;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.DefaultDownScalingMediaDecoder;
import io.noties.markwon.image.ImagesPlugin;
import io.noties.markwon.inlineparser.MarkwonInlineParser;
import io.noties.markwon.inlineparser.MarkwonInlineParserPlugin;
import io.noties.markwon.movement.MovementMethodPlugin;
import io.noties.markwon.syntax.SyntaxHighlightPlugin;
import java.util.ArrayList;
import org.commonmark.node.Link;

/* JADX INFO: loaded from: classes4.dex */
public class MarkdownParserFactory {
    public static final String TAG = "MarkdownPluginsCreator";

    public static MarkdownParser create(Context context, PrinterMarkDownTextView printerMarkDownTextView) {
        return create(context, printerMarkDownTextView, MarkdownStyles.getDefaultStyles(), null);
    }

    public static void bindMarkdownParser(Context context, PrinterMarkDownTextView printerMarkDownTextView, MarkdownStyles markdownStyles, ElementClickEventCallback elementClickEventCallback) {
        create(context, printerMarkDownTextView, markdownStyles, elementClickEventCallback);
    }

    public static MarkdownParser create(Context context, PrinterMarkDownTextView printerMarkDownTextView, MarkdownStyles markdownStyles, ElementClickEventCallback elementClickEventCallback) {
        return new MarkdownParser(context, getDefaultPlugins(context, printerMarkDownTextView, elementClickEventCallback), printerMarkDownTextView, markdownStyles);
    }

    public static ArrayList<AbstractMarkwonPlugin> getPlugins(Context context, PrinterMarkDownTextView printerMarkDownTextView, TablePlugin tablePlugin) {
        ArrayList<AbstractMarkwonPlugin> defaultPlugins = getDefaultPlugins(context, printerMarkDownTextView, null);
        defaultPlugins.add(tablePlugin);
        defaultPlugins.add(CorePlugin.create(context));
        defaultPlugins.add(MarkwonInlineParserPlugin.create(MarkwonInlineParser.factoryBuilder()));
        defaultPlugins.add(CodeBlockPlugin.create(context, false));
        return defaultPlugins;
    }

    public static ArrayList<AbstractMarkwonPlugin> getDefaultPlugins(Context context, PrinterMarkDownTextView printerMarkDownTextView, ElementClickEventCallback elementClickEventCallback) {
        ArrayList<AbstractMarkwonPlugin> arrayList = new ArrayList<>();
        arrayList.add(linkPlugin(elementClickEventCallback));
        arrayList.add(imagePlugin(context, elementClickEventCallback));
        if (printerMarkDownTextView != null) {
            arrayList.add(htmlPlugin(context, printerMarkDownTextView, elementClickEventCallback));
        }
        arrayList.add(MovementMethodPlugin.create(MarkdownAwareMovementMethod.create()));
        arrayList.add(createJLatexMathPlugin(context));
        arrayList.add(createSyntaxHighlightPlugin());
        arrayList.add(createStrikethroughPlugin());
        arrayList.add(printStreamPlugin(context, elementClickEventCallback));
        arrayList.add(createTaskListPlugin(context));
        arrayList.add(definitationPlugin());
        arrayList.add(TablePlugin.create(context));
        return arrayList;
    }

    public static AbstractMarkwonPlugin createJLatexMathPlugin(Context context) {
        JLatexMathPlugin.init(context);
        return JLatexMathPlugin.create(Utils.dpToPx(context, 16.0f), new JLatexMathPlugin.BuilderConfigure() { // from class: com.fluid.afm.markdown.MarkdownParserFactory$$ExternalSyntheticLambda1
            @Override // io.noties.markwon.ext.latex.JLatexMathPlugin.BuilderConfigure
            public final void configureBuilder(JLatexMathPlugin.Builder builder) {
                MarkdownParserFactory.lambda$createJLatexMathPlugin$0(builder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createJLatexMathPlugin$0(JLatexMathPlugin.Builder builder) {
        builder.blocksEnabled(true);
        builder.inlinesEnabled(true);
        builder.blocksLegacy(true);
        builder.errorHandler(new JLatexMathPlugin.ErrorHandler() { // from class: com.fluid.afm.markdown.MarkdownParserFactory.1
            @Override // io.noties.markwon.ext.latex.JLatexMathPlugin.ErrorHandler
            @Nullable
            public Drawable handleError(@NonNull String str, @NonNull Throwable th) {
                MDLogger.m55714e(MarkdownParserFactory.TAG, "latex error:" + str, th);
                return null;
            }
        });
    }

    public static AbstractMarkwonPlugin createTaskListPlugin(Context context) {
        return TaskListPlugin.create(context);
    }

    public static AbstractMarkwonPlugin createSyntaxHighlightPlugin() {
        return SyntaxHighlightPlugin.createDefault();
    }

    public static AbstractMarkwonPlugin createStrikethroughPlugin() {
        return StrikethroughPlugin.create();
    }

    public static AbstractMarkwonPlugin definitationPlugin() {
        return DefinitionListPlugin.create();
    }

    public static AbstractMarkwonPlugin linkPlugin(final ElementClickEventCallback elementClickEventCallback) {
        return new AbstractMarkwonPlugin() { // from class: com.fluid.afm.markdown.MarkdownParserFactory.2
            @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
            public void configureSpansFactory(@NonNull MarkwonSpansFactory.Builder builder) {
                builder.setFactory(Link.class, new SpanFactory() { // from class: com.fluid.afm.markdown.MarkdownParserFactory.2.1
                    @Override // io.noties.markwon.SpanFactory
                    @Nullable
                    public Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
                        return new LinkClickSpan(CoreProps.LINK_DESTINATION.require(renderProps), renderProps, markwonConfiguration.theme(), elementClickEventCallback);
                    }
                });
            }
        };
    }

    public static ImagesPlugin imagePlugin(final Context context, final ElementClickEventCallback elementClickEventCallback) {
        return ImagesPlugin.create(new IImageClickCallback() { // from class: com.fluid.afm.markdown.MarkdownParserFactory$$ExternalSyntheticLambda0
            @Override // com.fluid.afm.func.IImageClickCallback
            public final void imageClicked(String str, String str2) {
                MarkdownParserFactory.lambda$imagePlugin$1(elementClickEventCallback, str, str2);
            }
        }).addSchemeHandler(ImageLoaderSchemeHandler.create(context)).addMediaDecoder(DefaultDownScalingMediaDecoder.create(Utils.getScreenWidth(context) - (Utils.dpToPx(context, 16.0f) * 2), 0)).placeholderProvider(new ImagesPlugin.PlaceholderProvider() { // from class: com.fluid.afm.markdown.MarkdownParserFactory.3
            @Override // io.noties.markwon.image.ImagesPlugin.PlaceholderProvider
            @Nullable
            public Drawable providePlaceholder(@NonNull AsyncDrawable asyncDrawable) {
                return AppCompatResources.getDrawable(context, C11538R.drawable.default_placeholderdefault);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$imagePlugin$1(ElementClickEventCallback elementClickEventCallback, String str, String str2) {
        if (elementClickEventCallback != null) {
            elementClickEventCallback.onImageClicked(str, str2);
        }
    }

    public static AbstractMarkwonPlugin htmlPlugin(Context context, TextView textView, ElementClickEventCallback elementClickEventCallback) {
        return CustomHtmlPlugin.create().addHandler(new HtmlSpanTagHandler(context, elementClickEventCallback)).addHandler(new HtmlMarkTagHandler()).addHandler(new HtmlParaTagHandler(context)).addHandler(new IconLinkSpanHandler(textView, elementClickEventCallback)).addHandler(new IconSpanHandler(textView));
    }

    public static AbstractMarkwonPlugin printStreamPlugin(Context context, ElementClickEventCallback elementClickEventCallback) {
        return new AfmTextPlugin(context).setCustomClickListener(elementClickEventCallback);
    }
}
