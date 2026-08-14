package com.fluid.afm.markdown.code;

import android.content.Context;
import androidx.annotation.NonNull;
import com.fluid.afm.CodeBlockLineSpacingSpan;
import com.fluid.afm.CodeBlockTitleSpan;
import com.fluid.afm.markdown.text.RoundedBackgroundSpan;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.MarkwonVisitor;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.MarkwonTheme;
import org.commonmark.node.Code;
import org.commonmark.node.FencedCodeBlock;

/* JADX INFO: loaded from: classes4.dex */
public class CodeBlockPlugin extends AbstractMarkwonPlugin {
    private static final String TAG = "CodeBlockPlugin";
    private final Context context;
    private final Boolean showCodeBlockHeader;

    public CodeBlockPlugin(@NonNull Context context, boolean z) {
        this.context = context;
        this.showCodeBlockHeader = Boolean.valueOf(z);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    @NonNull
    public String processMarkdown(@NonNull String str) {
        return super.processMarkdown(str);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(@NonNull MarkwonSpansFactory.Builder builder) {
        if (this.showCodeBlockHeader.booleanValue()) {
            builder.appendFactory(FencedCodeBlock.class, new SpanFactory() { // from class: com.fluid.afm.markdown.code.CodeBlockPlugin$$ExternalSyntheticLambda0
                @Override // io.noties.markwon.SpanFactory
                public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                    return this.f$0.lambda$configureSpansFactory$0(markwonConfiguration, renderProps);
                }
            });
            builder.appendFactory(FencedCodeBlock.class, new SpanFactory() { // from class: com.fluid.afm.markdown.code.CodeBlockPlugin$$ExternalSyntheticLambda1
                @Override // io.noties.markwon.SpanFactory
                public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                    return CodeBlockPlugin.lambda$configureSpansFactory$1(markwonConfiguration, renderProps);
                }
            });
            builder.appendFactory(Code.class, new SpanFactory() { // from class: com.fluid.afm.markdown.code.CodeBlockPlugin$$ExternalSyntheticLambda2
                @Override // io.noties.markwon.SpanFactory
                public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                    return CodeBlockPlugin.lambda$configureSpansFactory$2(markwonConfiguration, renderProps);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$configureSpansFactory$0(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        return new CodeBlockTitleSpan(this.context, markwonConfiguration.theme(), MarkwonTheme.CODE_BLOCK_HEADER_HEIGHT, markwonConfiguration.theme().codeStyle().titleFontSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$configureSpansFactory$1(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        return new CodeBlockLineSpacingSpan(MarkwonTheme.CODE_BLOCK_HEADER_HEIGHT, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$configureSpansFactory$2(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        return new RoundedBackgroundSpan(markwonConfiguration.theme(), r1.getCodeBackgroundRadius());
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureVisitor(MarkwonVisitor.Builder builder) {
        builder.blockHandler(new BlockHandlerNoAdditionalNewLines());
    }

    public static CodeBlockPlugin create(Context context, boolean z) {
        return new CodeBlockPlugin(context, z);
    }
}
