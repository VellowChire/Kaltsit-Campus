package io.noties.markwon.core;

import android.content.Context;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.fluid.afm.span.CodeLanguageSpan;
import com.fluid.afm.span.HeadingTopOrBottomSpacingSpan;
import com.fluid.afm.span.LinkWithIconSpan;
import com.fluid.afm.span.ParagraphSpacingSpan;
import com.fluid.afm.styles.TitleStyle;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.MarkwonVisitor;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.SpannableBuilder;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.core.factory.BlockQuoteSpanFactory;
import io.noties.markwon.core.factory.CodeBlockSpanFactory;
import io.noties.markwon.core.factory.CodeSpanFactory;
import io.noties.markwon.core.factory.EmphasisSpanFactory;
import io.noties.markwon.core.factory.HeadingSpanFactory;
import io.noties.markwon.core.factory.LinkSpanFactory;
import io.noties.markwon.core.factory.ListItemSpanFactory;
import io.noties.markwon.core.factory.StrongEmphasisSpanFactory;
import io.noties.markwon.core.factory.ThematicBreakSpanFactory;
import io.noties.markwon.core.spans.BulletListItemSpan;
import io.noties.markwon.core.spans.CodeBlockSpan;
import io.noties.markwon.core.spans.OrderedListItemSpan;
import io.noties.markwon.core.spans.TextViewSpan;
import io.noties.markwon.image.ImageProps;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;
import org.commonmark.node.Block;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.BulletList;
import org.commonmark.node.Code;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Image;
import org.commonmark.node.IndentedCodeBlock;
import org.commonmark.node.Link;
import org.commonmark.node.ListBlock;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;

/* JADX INFO: loaded from: classes8.dex */
public class CorePlugin extends AbstractMarkwonPlugin {
    private static BulletListItemSpan bulletListItemSpan;
    private static Integer codeBlockStartIndex;
    private static OrderedListItemSpan orderedListItemSpan;
    private final Context context;
    private boolean hasExplicitMovementMethod;
    private final List<OnTextAddedListener> onTextAddedListeners = new ArrayList(0);

    public interface OnTextAddedListener {
        void onTextAdded(@NonNull MarkwonVisitor markwonVisitor, @NonNull String str, int i);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureTheme(@NonNull MarkwonTheme.Builder builder) {
    }

    @NonNull
    public static CorePlugin create(Context context) {
        return new CorePlugin(context);
    }

    @NonNull
    public static Set<Class<? extends Block>> enabledBlockTypes() {
        return new HashSet(Arrays.asList(BlockQuote.class, Heading.class, FencedCodeBlock.class, HtmlBlock.class, ThematicBreak.class, ListBlock.class, IndentedCodeBlock.class));
    }

    public CorePlugin(Context context) {
        this.context = context;
    }

    @NonNull
    public CorePlugin hasExplicitMovementMethod(boolean z) {
        this.hasExplicitMovementMethod = z;
        return this;
    }

    @NonNull
    public CorePlugin addOnTextAddedListener(@NonNull OnTextAddedListener onTextAddedListener) {
        this.onTextAddedListeners.add(onTextAddedListener);
        return this;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureVisitor(@NonNull MarkwonVisitor.Builder builder) {
        text(builder);
        strongEmphasis(builder);
        emphasis(builder);
        blockQuote(builder);
        code(builder);
        fencedCodeBlock(builder);
        indentedCodeBlock(builder);
        image(builder);
        bulletList(builder);
        orderedList(builder);
        listItem(builder);
        thematicBreak(builder);
        heading(builder);
        softLineBreak(builder);
        hardLineBreak(builder);
        paragraph(this.context, builder);
        link(builder);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(@NonNull MarkwonSpansFactory.Builder builder) {
        CodeBlockSpanFactory codeBlockSpanFactory = new CodeBlockSpanFactory();
        builder.setFactory(StrongEmphasis.class, new StrongEmphasisSpanFactory()).setFactory(Emphasis.class, new EmphasisSpanFactory()).setFactory(BlockQuote.class, new BlockQuoteSpanFactory()).setFactory(Code.class, new CodeSpanFactory()).setFactory(FencedCodeBlock.class, codeBlockSpanFactory).setFactory(IndentedCodeBlock.class, codeBlockSpanFactory).setFactory(ListItem.class, new ListItemSpanFactory()).setFactory(Heading.class, new HeadingSpanFactory()).setFactory(Link.class, new LinkSpanFactory()).setFactory(ThematicBreak.class, new ThematicBreakSpanFactory());
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void beforeSetText(@NonNull TextView textView, @NonNull Spanned spanned) {
        OrderedListItemSpan.measure(textView, spanned);
        if (spanned instanceof Spannable) {
            TextViewSpan.applyTo((Spannable) spanned, textView);
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void afterSetText(@NonNull TextView textView) {
        if (this.hasExplicitMovementMethod || textView.getMovementMethod() != null) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void text(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(Text.class, new MarkwonVisitor.NodeVisitor<Text>() { // from class: io.noties.markwon.core.CorePlugin.1
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull Text text) {
                String literal = text.getLiteral();
                markwonVisitor.builder().append(literal);
                if (CorePlugin.this.onTextAddedListeners.isEmpty()) {
                    return;
                }
                int length = markwonVisitor.length() - literal.length();
                Iterator it = CorePlugin.this.onTextAddedListeners.iterator();
                while (it.hasNext()) {
                    ((OnTextAddedListener) it.next()).onTextAdded(markwonVisitor, literal, length);
                }
            }
        });
    }

    private static void strongEmphasis(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(StrongEmphasis.class, new MarkwonVisitor.NodeVisitor<StrongEmphasis>() { // from class: io.noties.markwon.core.CorePlugin.2
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull StrongEmphasis strongEmphasis) {
                int length = markwonVisitor.length();
                markwonVisitor.visitChildren(strongEmphasis);
                markwonVisitor.setSpansForNodeOptional(strongEmphasis, length);
            }
        });
    }

    private static void emphasis(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(Emphasis.class, new MarkwonVisitor.NodeVisitor<Emphasis>() { // from class: io.noties.markwon.core.CorePlugin.3
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull Emphasis emphasis) {
                int length = markwonVisitor.length();
                markwonVisitor.visitChildren(emphasis);
                markwonVisitor.setSpansForNodeOptional(emphasis, length);
            }
        });
    }

    private static void blockQuote(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(BlockQuote.class, new MarkwonVisitor.NodeVisitor<BlockQuote>() { // from class: io.noties.markwon.core.CorePlugin.4
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull BlockQuote blockQuote) {
                markwonVisitor.blockStart(blockQuote);
                int length = markwonVisitor.length();
                markwonVisitor.visitChildren(blockQuote);
                markwonVisitor.setSpansForNodeOptional(blockQuote, length);
                markwonVisitor.blockEnd(blockQuote);
                int iParagraphSpacing = (markwonVisitor.configuration().theme().blockQuoteStyle().paragraphSpacing() + markwonVisitor.configuration().theme().blockQuoteStyle().bottomMargin()) - markwonVisitor.configuration().theme().getParagraphBreakHeight();
                int length2 = markwonVisitor.length();
                markwonVisitor.builder().append('\n').append(Typography.nbsp);
                if (iParagraphSpacing > 0) {
                    markwonVisitor.setSpans(length2, ParagraphSpacingSpan.create(iParagraphSpacing));
                } else {
                    markwonVisitor.setSpans(length2, ParagraphSpacingSpan.create(Utils.dpToPx(8.0f)));
                }
            }
        });
    }

    private static void code(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(Code.class, new MarkwonVisitor.NodeVisitor<Code>() { // from class: io.noties.markwon.core.CorePlugin.5
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull Code code) {
                int length = markwonVisitor.length();
                markwonVisitor.builder().append(code.getLiteral());
                markwonVisitor.setSpansForNodeOptional(code, length);
            }
        });
    }

    private static void fencedCodeBlock(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(FencedCodeBlock.class, new MarkwonVisitor.NodeVisitor<FencedCodeBlock>() { // from class: io.noties.markwon.core.CorePlugin.6
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull FencedCodeBlock fencedCodeBlock) {
                int length = markwonVisitor.length();
                CorePlugin.visitCodeBlock(markwonVisitor, fencedCodeBlock.getInfo(), fencedCodeBlock.getLiteral(), fencedCodeBlock);
                CorePlugin.handleCodeBlockLeftMargin(length, markwonVisitor);
                int length2 = markwonVisitor.length();
                markwonVisitor.builder().append('\n').append(Typography.nbsp);
                markwonVisitor.setSpans(length2 + 1, ParagraphSpacingSpan.create(markwonVisitor.configuration().theme().getParagraphBreakHeight()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleCodeBlockLeftMargin(int i, MarkwonVisitor markwonVisitor) {
        if (bulletListItemSpan != null || orderedListItemSpan != null) {
            List<SpannableBuilder.Span> spans = markwonVisitor.builder().getSpans(i + 1, i + 2);
            if (spans == null) {
                return;
            }
            Iterator<SpannableBuilder.Span> it = spans.iterator();
            while (it.hasNext()) {
                Object obj = it.next().what;
                if (obj instanceof CodeBlockSpan) {
                    MDLogger.m55712d("MYA_CorePlugin", "handleCodeBlockLeftMargin bulletListItemSpan=" + bulletListItemSpan + ", orderedListItemSpan=" + orderedListItemSpan);
                    ((CodeBlockSpan) obj).setListItemSpan(bulletListItemSpan, orderedListItemSpan);
                }
            }
            clear();
            return;
        }
        codeBlockStartIndex = Integer.valueOf(i);
    }

    private static void indentedCodeBlock(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(IndentedCodeBlock.class, new MarkwonVisitor.NodeVisitor<IndentedCodeBlock>() { // from class: io.noties.markwon.core.CorePlugin.7
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull IndentedCodeBlock indentedCodeBlock) {
                CorePlugin.visitCodeBlock(markwonVisitor, null, indentedCodeBlock.getLiteral(), indentedCodeBlock);
            }
        });
    }

    private static void image(MarkwonVisitor.Builder builder) {
        builder.mo86420on(Image.class, new MarkwonVisitor.NodeVisitor<Image>() { // from class: io.noties.markwon.core.CorePlugin.8
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull Image image) {
                SpanFactory spanFactory = markwonVisitor.configuration().spansFactory().get(Image.class);
                if (spanFactory == null) {
                    markwonVisitor.visitChildren(image);
                    return;
                }
                int length = markwonVisitor.length();
                markwonVisitor.visitChildren(image);
                if (length == markwonVisitor.length()) {
                    markwonVisitor.builder().append((char) 65532);
                }
                MarkwonConfiguration markwonConfigurationConfiguration = markwonVisitor.configuration();
                boolean z = image.getParent() instanceof Link;
                String strProcess = markwonConfigurationConfiguration.imageDestinationProcessor().process(image.getDestination());
                RenderProps renderProps = markwonVisitor.renderProps();
                ImageProps.DESTINATION.set(renderProps, strProcess);
                ImageProps.REPLACEMENT_TEXT_IS_LINK.set(renderProps, Boolean.valueOf(z));
                ImageProps.IMAGE_SIZE.set(renderProps, null);
                markwonVisitor.setSpans(length, spanFactory.getSpans(markwonConfigurationConfiguration, renderProps));
            }
        });
    }

    private static void clear() {
        bulletListItemSpan = null;
        orderedListItemSpan = null;
    }

    @VisibleForTesting
    public static void visitCodeBlock(@NonNull MarkwonVisitor markwonVisitor, @Nullable String str, @NonNull String str2, @NonNull Node node) {
        markwonVisitor.blockStart(node);
        int length = markwonVisitor.length();
        StringBuilder sb = new StringBuilder();
        markwonVisitor.builder().append(Typography.nbsp).append('\n').append(markwonVisitor.configuration().syntaxHighlight().highlight(str, str2, sb));
        markwonVisitor.ensureNewLine();
        markwonVisitor.builder().append(Typography.nbsp);
        CoreProps.CODE_BLOCK_INFO.set(markwonVisitor.renderProps(), str);
        markwonVisitor.setSpansForNodeOptional(node, length);
        markwonVisitor.setSpans(length + 2, new CodeLanguageSpan(sb.toString()));
        markwonVisitor.blockEnd(node);
    }

    private static void bulletList(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(BulletList.class, new SimpleBlockNodeVisitor());
    }

    private static void orderedList(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(OrderedList.class, new SimpleBlockNodeVisitor());
    }

    private static void listItem(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(ListItem.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.core.CorePlugin$$ExternalSyntheticLambda0
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                CorePlugin.lambda$listItem$0(markwonVisitor, (ListItem) node);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$listItem$0(MarkwonVisitor markwonVisitor, ListItem listItem) {
        int length = markwonVisitor.length();
        codeBlockStartIndex = null;
        markwonVisitor.visitChildren(listItem);
        Block parent = listItem.getParent();
        if (parent instanceof OrderedList) {
            OrderedList orderedList = (OrderedList) parent;
            int startNumber = orderedList.getStartNumber();
            CoreProps.LIST_ITEM_TYPE.set(markwonVisitor.renderProps(), CoreProps.ListItemType.ORDERED);
            CoreProps.ORDERED_LIST_ITEM_NUMBER.set(markwonVisitor.renderProps(), Integer.valueOf(startNumber));
            CoreProps.BULLET_LIST_ITEM_LEVEL.set(markwonVisitor.renderProps(), Integer.valueOf(listLevel(listItem)));
            orderedList.setStartNumber(orderedList.getStartNumber() + 1);
        } else {
            CoreProps.LIST_ITEM_TYPE.set(markwonVisitor.renderProps(), CoreProps.ListItemType.BULLET);
            CoreProps.BULLET_LIST_ITEM_LEVEL.set(markwonVisitor.renderProps(), Integer.valueOf(listLevel(listItem)));
        }
        markwonVisitor.setSpansForNodeOptional(listItem, length);
        getListItemSpanAndResetCodeBlockLeftMargin(length, markwonVisitor);
        if (markwonVisitor.hasNext(listItem)) {
            markwonVisitor.ensureNewLine();
        }
    }

    private static void getListItemSpanAndResetCodeBlockLeftMargin(int i, MarkwonVisitor markwonVisitor) {
        clear();
        Iterator<SpannableBuilder.Span> it = markwonVisitor.builder().getSpans(i, i + 1).iterator();
        while (it.hasNext()) {
            Object obj = it.next().what;
            if (obj instanceof BulletListItemSpan) {
                bulletListItemSpan = (BulletListItemSpan) obj;
            } else if (obj instanceof OrderedListItemSpan) {
                orderedListItemSpan = (OrderedListItemSpan) obj;
            }
        }
        Integer num = codeBlockStartIndex;
        if (num != null) {
            handleCodeBlockLeftMargin(num.intValue(), markwonVisitor);
            codeBlockStartIndex = null;
        }
        clear();
    }

    private static int listLevel(@NonNull Node node) {
        int i = 0;
        for (Node parent = node.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ListItem) {
                i++;
            }
        }
        if (i < 0) {
            return 0;
        }
        return i;
    }

    private static void thematicBreak(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(ThematicBreak.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.core.CorePlugin$$ExternalSyntheticLambda6
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                CorePlugin.lambda$thematicBreak$1(markwonVisitor, (ThematicBreak) node);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$thematicBreak$1(MarkwonVisitor markwonVisitor, ThematicBreak thematicBreak) {
        markwonVisitor.blockStart(thematicBreak);
        int length = markwonVisitor.length();
        markwonVisitor.builder().append(Typography.nbsp);
        markwonVisitor.setSpansForNodeOptional(thematicBreak, length);
        markwonVisitor.blockEnd(thematicBreak);
    }

    private static void heading(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(Heading.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.core.CorePlugin$$ExternalSyntheticLambda4
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                CorePlugin.lambda$heading$2(markwonVisitor, (Heading) node);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$heading$2(MarkwonVisitor markwonVisitor, Heading heading) {
        TitleStyle titleStyle = markwonVisitor.configuration().theme().getTitleStyle(heading.getLevel());
        if (heading.getPrevious() != null && !(heading.getPrevious() instanceof Heading) && !(heading.getPrevious() instanceof ThematicBreak) && titleStyle != null && titleStyle.paragraphSpacingBefore() > 0) {
            int iParagraphSpacingBefore = titleStyle.paragraphSpacingBefore();
            int length = markwonVisitor.length();
            markwonVisitor.builder().append("\n ");
            markwonVisitor.setSpans(length + 1, new HeadingTopOrBottomSpacingSpan(iParagraphSpacingBefore));
        }
        markwonVisitor.blockStart(heading);
        int length2 = markwonVisitor.length();
        markwonVisitor.visitChildren(heading);
        CoreProps.HEADING_LEVEL.set(markwonVisitor.renderProps(), Integer.valueOf(heading.getLevel()));
        markwonVisitor.setSpansForNodeOptional(heading, length2);
        if (titleStyle != null && titleStyle.paragraph().paragraphSpacing() > 0) {
            int iParagraphSpacing = titleStyle.paragraph().paragraphSpacing();
            int length3 = markwonVisitor.length();
            markwonVisitor.builder().append("\n ");
            markwonVisitor.setSpans(length3 + 1, new HeadingTopOrBottomSpacingSpan(iParagraphSpacing));
        } else if (titleStyle == null) {
            int length4 = markwonVisitor.length();
            markwonVisitor.builder().append("\n ");
            markwonVisitor.setSpans(length4 + 1, new HeadingTopOrBottomSpacingSpan(markwonVisitor.configuration().theme().getParagraphBreakHeight() + Utils.dpToPx(2.0f)));
        }
        markwonVisitor.blockEnd(heading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$softLineBreak$3(MarkwonVisitor markwonVisitor, SoftLineBreak softLineBreak) {
        markwonVisitor.builder().append(' ');
    }

    private static void softLineBreak(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(SoftLineBreak.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.core.CorePlugin$$ExternalSyntheticLambda2
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                CorePlugin.lambda$softLineBreak$3(markwonVisitor, (SoftLineBreak) node);
            }
        });
    }

    private static void hardLineBreak(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(HardLineBreak.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.core.CorePlugin$$ExternalSyntheticLambda3
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                markwonVisitor.ensureNewLine();
            }
        });
    }

    private static void paragraph(final Context context, @NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(Paragraph.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.core.CorePlugin$$ExternalSyntheticLambda1
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                CorePlugin.lambda$paragraph$5(context, markwonVisitor, (Paragraph) node);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$paragraph$5(Context context, MarkwonVisitor markwonVisitor, Paragraph paragraph) {
        if (paragraph.getParent() instanceof BlockQuote) {
            markwonVisitor.ensureNewLine();
            int length = markwonVisitor.length();
            markwonVisitor.builder().append(Typography.nbsp).append('\n');
            markwonVisitor.setSpans(length, ParagraphSpacingSpan.create(Utils.dpToPx(3.0f)));
        }
        int length2 = markwonVisitor.length();
        boolean zIsInTightList = isInTightList(paragraph);
        if (!zIsInTightList) {
            markwonVisitor.blockStart(paragraph);
        }
        int length3 = markwonVisitor.length();
        markwonVisitor.visitChildren(paragraph);
        CoreProps.PARAGRAPH_IS_IN_TIGHT_LIST.set(markwonVisitor.renderProps(), Boolean.valueOf(zIsInTightList));
        markwonVisitor.setSpansForNodeOptional(paragraph, length3);
        int iEnsureParagraphBreakHeight = ensureParagraphBreakHeight(context, markwonVisitor, paragraph);
        if (iEnsureParagraphBreakHeight > 0 && paragraph.getParent() != null && (paragraph.getParent().getParent() != null || paragraph.getParent().getLastChild() != paragraph)) {
            markwonVisitor.ensureNewLine();
            int length4 = markwonVisitor.length();
            markwonVisitor.builder().append(Typography.nbsp);
            markwonVisitor.setSpans(length4, ParagraphSpacingSpan.create(iEnsureParagraphBreakHeight));
        }
        if (!zIsInTightList) {
            markwonVisitor.blockEnd(paragraph);
        }
        if (!(paragraph.getParent() instanceof BlockQuote) || markwonVisitor.configuration().theme().blockQuoteStyle().fontColor() == 0) {
            return;
        }
        markwonVisitor.setSpans(length2, new ForegroundColorSpan(markwonVisitor.configuration().theme().blockQuoteStyle().fontColor()));
    }

    private static int ensureParagraphBreakHeight(Context context, @NonNull MarkwonVisitor markwonVisitor, @NonNull Paragraph paragraph) {
        int paragraphBreakHeight = markwonVisitor.configuration().theme().getParagraphBreakHeight();
        try {
            Node next = paragraph.getNext();
            if (next == null || !(next.getFirstChild() instanceof HtmlInline)) {
                return paragraphBreakHeight;
            }
            Matcher matcher = Pattern.compile("para-space-before\\s*:\\s*(\\d+)rpx").matcher(((HtmlInline) next.getFirstChild()).getLiteral());
            if (!matcher.find()) {
                return paragraphBreakHeight;
            }
            String strGroup = matcher.group(1);
            return (TextUtils.isEmpty(strGroup) || !TextUtils.isDigitsOnly(strGroup)) ? paragraphBreakHeight : (int) Utils.rpxToPx(Float.parseFloat(strGroup), context);
        } catch (Exception e) {
            MDLogger.m55713e("Paragraph", "Parse custom space error: " + e.getMessage());
            return paragraphBreakHeight;
        }
    }

    private static boolean isInTightList(@NonNull Paragraph paragraph) {
        Block parent = paragraph.getParent();
        if (parent == null) {
            return false;
        }
        Node parent2 = parent.getParent();
        if (parent2 instanceof ListBlock) {
            return ((ListBlock) parent2).isTight();
        }
        return false;
    }

    private static void link(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(Link.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.core.CorePlugin$$ExternalSyntheticLambda5
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                CorePlugin.lambda$link$6(markwonVisitor, (Link) node);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$link$6(MarkwonVisitor markwonVisitor, Link link) {
        int length = markwonVisitor.length();
        markwonVisitor.visitChildren(link);
        if (Utils.isInTableNode(link)) {
            return;
        }
        CoreProps.LINK_DESTINATION.set(markwonVisitor.renderProps(), link.getDestination());
        CoreProps.LINK_TEXT_DESCRIPTION.set(markwonVisitor.renderProps(), link.getTitle());
        markwonVisitor.setSpansForNodeOptional(link, length);
        int length2 = markwonVisitor.length();
        if (length >= length2 || TextUtils.isEmpty(markwonVisitor.configuration().theme().linkStyle().icon())) {
            return;
        }
        SpannableBuilder.setSpans(markwonVisitor.builder(), new LinkWithIconSpan(markwonVisitor.configuration().theme()), length2 - 1, length2);
    }
}
