package io.noties.markwon.ext.tables;

import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.StreamOutStateObserver;
import com.fluid.afm.TableBlockTitleBlockSpan;
import com.fluid.afm.TableLineSpacingSpan;
import com.fluid.afm.TopSpacingSpan;
import com.fluid.afm.span.ParagraphSpacingSpan;
import com.fluid.afm.styles.TableStyle;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonPlugin;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.MarkwonVisitor;
import io.noties.markwon.SpannableBuilder;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.ext.tables.TableRowSpan;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.Typography;
import mtopsdk.common.util.SymbolExpUtil;
import org.commonmark.Extension;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.Block;
import org.commonmark.node.Document;
import org.commonmark.node.Node;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.Parser;
import org.commonmark.parser.block.AbstractBlockParser;
import org.commonmark.parser.block.AbstractBlockParserFactory;
import org.commonmark.parser.block.BlockContinue;
import org.commonmark.parser.block.BlockStart;
import org.commonmark.parser.block.MatchedBlockParser;
import org.commonmark.parser.block.ParserState;
import org.commonmark.renderer.html.HtmlRenderer$Builder;
import org.commonmark.renderer.text.TextContentRenderer$Builder;

/* JADX INFO: loaded from: classes8.dex */
public class TablePlugin extends AbstractMarkwonPlugin implements StreamOutStateObserver {
    private static final String TAG = "MD_TablePlugin";
    private final TableVisitor visitor;

    @NonNull
    public static TablePlugin create(@NonNull Context context, boolean z) {
        return new TablePlugin(context, z);
    }

    @NonNull
    public static TablePlugin create(Context context) {
        return new TablePlugin(context);
    }

    public TablePlugin(Context context) {
        this.visitor = new TableVisitor(context);
    }

    public TablePlugin(Context context, boolean z) {
        this.visitor = new TableVisitor(context, z);
    }

    @Override // com.fluid.afm.StreamOutStateObserver
    public void onStreamOutStateChanged(boolean z) {
        this.visitor.setStreamingOutput(z);
        if (z) {
            return;
        }
        this.visitor.mTableSpanCache.clear();
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configure(@NonNull MarkwonPlugin.Registry registry) {
        super.configure(registry);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureTheme(@NonNull MarkwonTheme.Builder builder) {
        super.configureTheme(builder);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureConfiguration(@NonNull MarkwonConfiguration.Builder builder) {
        super.configureConfiguration(builder);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(@NonNull MarkwonSpansFactory.Builder builder) {
        super.configureSpansFactory(builder);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    @NonNull
    public String processMarkdown(@NonNull String str) {
        this.visitor.originMarkdown = str;
        return super.processMarkdown(str);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void afterRender(@NonNull Node node, @NonNull MarkwonVisitor markwonVisitor) {
        super.afterRender(node, markwonVisitor);
        MDLogger.m55712d(TAG, "afterRender node.getNext = " + node.getNext());
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureParser(@NonNull Parser.Builder builder) {
        builder.extensions(Collections.singleton(MyTablesExtension.create()));
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureVisitor(@NonNull MarkwonVisitor.Builder builder) {
        this.visitor.configure(builder);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void beforeRender(@NonNull Node node) {
        this.visitor.clear();
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void beforeSetText(@NonNull TextView textView, @NonNull Spanned spanned) {
        TableRowsScheduler.unschedule(textView);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void afterSetText(@NonNull TextView textView) {
        TableRowsScheduler.schedule(textView);
    }

    public static class TableVisitor {
        private final WeakReference<Context> contextRef;
        private boolean isHideTitle;
        private String originMarkdown;
        public ConcurrentHashMap<Integer, Integer> mTableIndexMap = new ConcurrentHashMap<>();
        public ConcurrentHashMap<Integer, List<TableRowSpan.Cell>> mPendingTableRow = new ConcurrentHashMap<>();
        public ConcurrentHashMap<Integer, Integer> mTableblockLength = new ConcurrentHashMap<>();
        public ConcurrentHashMap<Integer, Boolean> mTableIsHeader = new ConcurrentHashMap<>();
        public ConcurrentHashMap<Integer, Integer> mTableRows = new ConcurrentHashMap<>();
        public ConcurrentHashMap<Integer, List<TableRowSpan>> mPendingTableRowSpanList = new ConcurrentHashMap<>();
        private final int tableReducedLineHeight = Utils.dpToPx(2.0f);
        public ConcurrentHashMap<Integer, Integer> mTableStartIndex = new ConcurrentHashMap<>();
        public ConcurrentHashMap<Integer, ConcurrentHashMap<String, TableRowSpan>> mTableSpanCache = new ConcurrentHashMap<>();
        private boolean mIsStreamingOutput = false;
        private int tableCount = 0;
        private int maxContentIndex = -1;
        private final ConcurrentHashMap<Integer, TableBlockTitleBlockSpan> mTitleBlockSpans = new ConcurrentHashMap<>();

        public TableVisitor(Context context) {
            this.contextRef = new WeakReference<>(context);
        }

        public TableVisitor(Context context, boolean z) {
            this.isHideTitle = z;
            this.contextRef = new WeakReference<>(context);
        }

        public boolean isStreamingOutput() {
            return this.mIsStreamingOutput;
        }

        public void setStreamingOutput(boolean z) {
            this.mIsStreamingOutput = z;
        }

        public void clear() {
            this.mTableblockLength.clear();
            this.mTableIsHeader.clear();
            this.mTableRows.clear();
            this.mPendingTableRow.clear();
        }

        public void configure(@NonNull MarkwonVisitor.Builder builder) {
            builder.mo86420on(TableBlock.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.ext.tables.TablePlugin$TableVisitor$$ExternalSyntheticLambda0
                @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
                public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                    this.f$0.lambda$configure$0(markwonVisitor, (TableBlock) node);
                }
            }).mo86420on(TableBody.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.ext.tables.TablePlugin$TableVisitor$$ExternalSyntheticLambda1
                @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
                public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                    this.f$0.lambda$configure$1(markwonVisitor, (TableBody) node);
                }
            }).mo86420on(TableRow.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.ext.tables.TablePlugin$TableVisitor$$ExternalSyntheticLambda2
                @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
                public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                    this.f$0.visitRow(markwonVisitor, (TableRow) node);
                }
            }).mo86420on(TableHead.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.ext.tables.TablePlugin$TableVisitor$$ExternalSyntheticLambda3
                @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
                public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                    this.f$0.visitRow(markwonVisitor, (TableHead) node);
                }
            }).mo86420on(TableCell.class, new MarkwonVisitor.NodeVisitor() { // from class: io.noties.markwon.ext.tables.TablePlugin$TableVisitor$$ExternalSyntheticLambda4
                @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
                public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                    this.f$0.lambda$configure$2(markwonVisitor, (TableCell) node);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$configure$0(MarkwonVisitor markwonVisitor, TableBlock tableBlock) {
            markwonVisitor.blockStart(tableBlock);
            int length = markwonVisitor.length();
            if (!this.mTableIndexMap.containsKey(Integer.valueOf(markwonVisitor.length()))) {
                this.mTableblockLength.put(Integer.valueOf(this.tableCount), Integer.valueOf(length));
                this.mTableStartIndex.put(Integer.valueOf(this.tableCount), Integer.valueOf(length));
                ConcurrentHashMap<Integer, Integer> concurrentHashMap = this.mTableIndexMap;
                Integer numValueOf = Integer.valueOf(length);
                int i = this.tableCount;
                this.tableCount = i + 1;
                concurrentHashMap.put(numValueOf, Integer.valueOf(i));
            }
            markwonVisitor.visitChildren(tableBlock);
            markwonVisitor.setSpans(length, new TableSpan());
            markwonVisitor.blockEnd(tableBlock);
            if (tableBlock.getNext() == null && (tableBlock.getParent() instanceof Document)) {
                return;
            }
            int length2 = markwonVisitor.length();
            markwonVisitor.builder().append('\n').append(Typography.nbsp);
            markwonVisitor.setSpans(length2 + 1, new ParagraphSpacingSpan((int) (markwonVisitor.configuration().theme().getParagraphBreakHeight() * 1.6f)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$configure$1(MarkwonVisitor markwonVisitor, TableBody tableBody) {
            int tableIndex = getTableIndex(markwonVisitor.length());
            markwonVisitor.visitChildren(tableBody);
            this.mTableRows.put(Integer.valueOf(tableIndex), 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$configure$2(MarkwonVisitor markwonVisitor, TableCell tableCell) {
            int length = markwonVisitor.length();
            int tableIndex = getTableIndex(length);
            markwonVisitor.visitChildren(tableCell);
            List<TableRowSpan.Cell> arrayList = this.mPendingTableRow.get(Integer.valueOf(tableIndex));
            if (arrayList == null) {
                arrayList = new ArrayList<>(2);
                this.mPendingTableRow.put(Integer.valueOf(tableIndex), arrayList);
            }
            arrayList.add(new TableRowSpan.Cell(tableCellAlignment(tableCell.getAlignment()), markwonVisitor.builder().removeFromEnd(length)));
            this.mTableIsHeader.put(Integer.valueOf(tableIndex), Boolean.valueOf(tableCell.isHeader()));
        }

        private int getTableIndex(int i) {
            int iIntValue = 0;
            if (this.mTableIndexMap.size() <= 1) {
                return 0;
            }
            for (Map.Entry<Integer, Integer> entry : this.mTableIndexMap.entrySet()) {
                if (entry.getKey().intValue() <= i && iIntValue < entry.getValue().intValue()) {
                    iIntValue = entry.getValue().intValue();
                }
            }
            return iIntValue;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:79:0x028d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void visitRow(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node node) {
            boolean z;
            TableRowSpan tableRowSpan;
            TableBlockTitleBlockSpan tableBlockTitleBlockSpan;
            int length = markwonVisitor.length();
            markwonVisitor.visitChildren(node);
            TableStyle tableStyle = markwonVisitor.configuration().theme().getTableStyle();
            SpannableBuilder spannableBuilderBuilder = markwonVisitor.builder();
            int tableIndex = getTableIndex(length);
            List<TableRowSpan.Cell> list = this.mPendingTableRow.get(Integer.valueOf(tableIndex));
            Boolean bool = this.mTableIsHeader.get(Integer.valueOf(tableIndex));
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            Integer num = this.mTableRows.get(Integer.valueOf(tableIndex));
            if (num == null) {
                num = 0;
            }
            Integer num2 = num;
            if (list != null) {
                int length2 = spannableBuilderBuilder.length();
                boolean z2 = length2 > 0 && '\n' != spannableBuilderBuilder.charAt(length2 - 1);
                if (z2) {
                    markwonVisitor.forceNewLine();
                }
                MDLogger.m55712d(TablePlugin.TAG, "===== maxIndex is=" + this.maxContentIndex);
                if (this.maxContentIndex == -1) {
                    this.maxContentIndex = length;
                }
                if (length <= this.maxContentIndex) {
                    z = true;
                } else {
                    this.maxContentIndex = length;
                    MDLogger.m55712d(TablePlugin.TAG, "===== update maxIndex=" + length);
                    z = false;
                }
                spannableBuilderBuilder.append(Typography.nbsp);
                for (TableRowSpan.Cell cell : list) {
                    MDLogger.m55712d(TablePlugin.TAG, "cell.text =" + ((Object) cell.text) + " TextUtils.isEmpty(cell.text) = " + TextUtils.isEmpty(cell.text));
                }
                TableRowSpan cachedSpan = getCachedSpan(tableIndex, length);
                MDLogger.m55712d(TablePlugin.TAG, " isStreamingOutput = " + isStreamingOutput() + " useCachedSpan = " + z + " length = " + length + " tableIndex=" + tableIndex);
                int i = z2 ? length + 1 : length;
                if (z && cachedSpan != null && !this.isHideTitle) {
                    MDLogger.m55712d(TablePlugin.TAG, "get rowSpanCache span = " + cachedSpan);
                    TableRowSpan cachedSpan2 = getCachedSpan(tableIndex, length);
                    cacheAndUpdateTableCurrentMaxNumber(tableIndex, cachedSpan2);
                    updateCachedTableCurrentMaxNumber(tableIndex);
                    this.mTableRows.put(Integer.valueOf(tableIndex), Integer.valueOf(bool.booleanValue() ? 0 : num2.intValue() + 1));
                    if (bool.booleanValue()) {
                        markwonVisitor.setSpans(i, new TopSpacingSpan(tableStyle.titleBarHeight()));
                        if (!this.isHideTitle && (tableBlockTitleBlockSpan = this.mTitleBlockSpans.get(Integer.valueOf(tableIndex))) != null) {
                            markwonVisitor.setSpans(i, tableBlockTitleBlockSpan);
                            TableBlock tableBlock = getTableBlock(node);
                            if (tableBlock != null) {
                                tableBlockTitleBlockSpan.setTableBlock(tableBlock);
                            }
                        }
                    }
                    markwonVisitor.setSpans(i, new TableLineSpacingSpan(bool.booleanValue(), this.tableReducedLineHeight));
                    markwonVisitor.setSpans(i, cachedSpan2);
                } else {
                    int i2 = this.maxContentIndex;
                    if (!isStreamingOutput() || length < i2 || (length == i2 && findCurrentTableEnd(tableIndex))) {
                        Integer numValueOf = this.mTableblockLength.get(Integer.valueOf(tableIndex));
                        if (numValueOf == null) {
                            numValueOf = Integer.valueOf(length);
                        }
                        if (numValueOf.intValue() != length) {
                            bool = Boolean.FALSE;
                            this.mTableIsHeader.put(Integer.valueOf(tableIndex), bool);
                        }
                        Boolean bool2 = bool;
                        TableRowSpan tableRowSpan2 = new TableRowSpan(tableStyle, list, bool2.booleanValue(), this.isHideTitle, num2.intValue() % 2 == 1, num2.intValue());
                        MDLogger.m55712d(TablePlugin.TAG, "new span");
                        cacheAndUpdateTableCurrentMaxNumber(tableIndex, tableRowSpan2);
                        if (!isStreamingOutput()) {
                            updateCachedTableCurrentMaxNumber(tableIndex);
                        }
                        this.mTableRows.put(Integer.valueOf(tableIndex), Integer.valueOf(bool2.booleanValue() ? 0 : num2.intValue() + 1));
                        if (bool2.booleanValue()) {
                            int iTitleBarHeight = tableStyle.titleBarHeight();
                            markwonVisitor.setSpans(i, new TopSpacingSpan(iTitleBarHeight));
                            if (this.isHideTitle) {
                                tableRowSpan = tableRowSpan2;
                            } else {
                                MDLogger.m55712d(TablePlugin.TAG, " tableIndex = " + tableIndex);
                                tableRowSpan = tableRowSpan2;
                                TableBlockTitleBlockSpan tableBlockTitleBlockSpan2 = new TableBlockTitleBlockSpan(this.contextRef.get(), iTitleBarHeight, tableStyle, tableIndex, list.size(), true, getTableBlock(node));
                                this.mTitleBlockSpans.put(Integer.valueOf(tableIndex), tableBlockTitleBlockSpan2);
                                markwonVisitor.setSpans(i, tableBlockTitleBlockSpan2);
                            }
                            markwonVisitor.setSpans(i, new TableLineSpacingSpan(bool2.booleanValue(), this.tableReducedLineHeight));
                            markwonVisitor.setSpans(i, tableRowSpan);
                            if (isStreamingOutput()) {
                                MDLogger.m55712d(TablePlugin.TAG, "rowSpanCache put length = " + length + " span = " + tableRowSpan);
                                cacheSpan(tableIndex, length, tableRowSpan);
                            }
                        }
                    }
                }
                this.mPendingTableRow.remove(Integer.valueOf(tableIndex));
            }
        }

        private TableBlock getTableBlock(Node node) {
            if (node instanceof TableBlock) {
                return (TableBlock) node;
            }
            if (node == null) {
                return null;
            }
            return getTableBlock(node.getParent());
        }

        private void cacheAndUpdateTableCurrentMaxNumber(int i, TableRowSpan tableRowSpan) {
            List<TableRowSpan> arrayList = this.mPendingTableRowSpanList.get(Integer.valueOf(i));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.mPendingTableRowSpanList.put(Integer.valueOf(i), arrayList);
            }
            arrayList.add(tableRowSpan);
            Integer num = this.mTableRows.get(Integer.valueOf(i));
            if (num == null) {
                num = 0;
            }
            for (TableRowSpan tableRowSpan2 : arrayList) {
                if (tableRowSpan2 != null) {
                    tableRowSpan2.updateCurrentMaxRows(num.intValue());
                }
            }
        }

        private void updateCachedTableCurrentMaxNumber(int i) {
            if (getSpanCache(i).isEmpty()) {
                return;
            }
            Integer num = this.mTableRows.get(Integer.valueOf(i));
            if (num == null) {
                num = 0;
            }
            ConcurrentHashMap<String, TableRowSpan> spanCache = getSpanCache(i);
            Integer num2 = this.mTableStartIndex.get(Integer.valueOf(i));
            if (num2 == null) {
                num2 = 0;
            }
            for (Map.Entry<String, TableRowSpan> entry : spanCache.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    try {
                        int i2 = Integer.parseInt(key);
                        if (i2 < num2.intValue()) {
                            MDLogger.m55712d(TablePlugin.TAG, "has render keyLength = " + i2 + " tableStartIndex = " + num2);
                        } else {
                            entry.getValue().updateCurrentMaxRows(num.intValue());
                        }
                    } catch (Throwable th) {
                        MDLogger.m55714e(TablePlugin.TAG, "updateCachedTableCurrentMaxNumber..e:", th);
                    }
                }
            }
        }

        private static int tableCellAlignment(TableCell.Alignment alignment) {
            if (alignment == null) {
                return 0;
            }
            int i = C245981.$SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment[alignment.ordinal()];
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    return 0;
                }
            }
            return i2;
        }

        private boolean findCurrentTableEnd(int i) {
            int iLastIndexOf;
            int iLastIndexOf2;
            try {
                List<TableRowSpan.Cell> list = this.mPendingTableRow.get(Integer.valueOf(i));
                if (list == null || list.isEmpty() || (iLastIndexOf = this.originMarkdown.lastIndexOf("|\n|")) == -1) {
                    return false;
                }
                String strSubstring = this.originMarkdown.substring(iLastIndexOf + 3);
                if (TextUtils.isEmpty(strSubstring) || (iLastIndexOf2 = strSubstring.lastIndexOf("|")) == -1) {
                    return false;
                }
                return list.size() <= strSubstring.substring(0, iLastIndexOf2).split(SymbolExpUtil.SYMBOL_VERTICALBAR).length;
            } catch (Throwable th) {
                MDLogger.m55714e(TablePlugin.TAG, "findCurrentTableEnd..e:", th);
                return false;
            }
        }

        private TableRowSpan getCachedSpan(int i, int i2) {
            return getSpanCache(i).get(String.valueOf(i2));
        }

        private void cacheSpan(int i, int i2, TableRowSpan tableRowSpan) {
            getSpanCache(i).put(String.valueOf(i2), tableRowSpan);
        }

        private ConcurrentHashMap<String, TableRowSpan> getSpanCache(int i) {
            ConcurrentHashMap<String, TableRowSpan> concurrentHashMap = this.mTableSpanCache.get(Integer.valueOf(i));
            if (concurrentHashMap != null) {
                return concurrentHashMap;
            }
            ConcurrentHashMap<String, TableRowSpan> concurrentHashMap2 = new ConcurrentHashMap<>();
            this.mTableSpanCache.put(Integer.valueOf(i), concurrentHashMap2);
            return concurrentHashMap2;
        }
    }

    /* JADX INFO: renamed from: io.noties.markwon.ext.tables.TablePlugin$1 */
    public static /* synthetic */ class C245981 {
        static final /* synthetic */ int[] $SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment;

        static {
            int[] iArr = new int[TableCell.Alignment.values().length];
            $SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment = iArr;
            try {
                iArr[TableCell.Alignment.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment[TableCell.Alignment.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class MyTablesExtension implements Parser.ParserExtension, Extension {
        private MyTablesExtension() {
        }

        public static Extension create() {
            return new MyTablesExtension();
        }

        @Override // org.commonmark.parser.Parser.ParserExtension
        public void extend(Parser.Builder builder) {
            builder.customBlockParserFactory(new MyTableBlockParser.Factory());
        }

        public void extend(HtmlRenderer$Builder htmlRenderer$Builder) {
            new TablePlugin$MyTablesExtension$$ExternalSyntheticLambda0();
            throw null;
        }

        public void extend(TextContentRenderer$Builder textContentRenderer$Builder) {
            new TablePlugin$MyTablesExtension$$ExternalSyntheticLambda0();
            throw null;
        }

        public static class MyTableBlockParser extends AbstractBlockParser {
            private final TableBlock block;
            private final List<CharSequence> bodyLines;
            private List<TableCell.Alignment> columns;
            private List<String> headerCells;
            boolean invalidData;
            private final boolean isInParagraph;
            private int lineCount;
            private boolean nextIsSeparatorLine;

            @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
            public boolean canHaveLazyContinuationLines() {
                return true;
            }

            public /* synthetic */ MyTableBlockParser(List list, List list2, boolean z, C245981 c245981) {
                this(list, list2, z);
            }

            private MyTableBlockParser(List<TableCell.Alignment> list, List<String> list2, boolean z) {
                this.lineCount = 0;
                this.invalidData = false;
                this.block = new TableBlock();
                this.bodyLines = new ArrayList();
                this.nextIsSeparatorLine = true;
                this.columns = list == null ? new ArrayList<>() : list;
                this.headerCells = list2 == null ? new ArrayList<>() : list2;
                this.isInParagraph = z;
            }

            @Override // org.commonmark.parser.block.BlockParser
            public Block getBlock() {
                return this.block;
            }

            @Override // org.commonmark.parser.block.BlockParser
            public BlockContinue tryContinue(ParserState parserState) {
                if (this.invalidData) {
                    return BlockContinue.none();
                }
                return parserState.getLine().toString().contains("|") ? BlockContinue.atIndex(parserState.getIndex()) : BlockContinue.none();
            }

            @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
            public void addLine(CharSequence charSequence) {
                int i = this.lineCount + 1;
                this.lineCount = i;
                if (!this.isInParagraph) {
                    if (this.nextIsSeparatorLine) {
                        this.nextIsSeparatorLine = false;
                        return;
                    }
                    List<TableCell.Alignment> list = this.columns;
                    if (list == null || list.isEmpty()) {
                        this.columns = parseSeparator(charSequence);
                        return;
                    } else {
                        this.bodyLines.add(charSequence);
                        return;
                    }
                }
                if (i == 1) {
                    List<String> listSplit = split(charSequence);
                    this.headerCells = listSplit;
                    if (listSplit.isEmpty()) {
                        this.invalidData = true;
                        MDLogger.m55713e(TablePlugin.TAG, "no header cells:" + ((Object) charSequence));
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    List<TableCell.Alignment> separator = parseSeparator(charSequence);
                    this.columns = separator;
                    if (separator == null) {
                        this.columns = new ArrayList();
                    }
                    List<String> list2 = this.headerCells;
                    int size = list2 != null ? list2.size() : 0;
                    if (this.columns.isEmpty() || this.columns.size() < size) {
                        this.invalidData = true;
                        MDLogger.m55713e(TablePlugin.TAG, "no colum:" + ((Object) charSequence));
                        return;
                    }
                    return;
                }
                this.bodyLines.add(charSequence);
            }

            @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
            public void parseInlines(InlineParser inlineParser) {
                try {
                    int size = this.headerCells.size();
                    TableHead tableHead = new TableHead();
                    this.block.appendChild(tableHead);
                    TableRow tableRow = new TableRow();
                    tableHead.appendChild(tableRow);
                    for (int i = 0; i < size; i++) {
                        TableCell cell = parseCell(this.headerCells.get(i), i, inlineParser);
                        cell.setHeader(true);
                        tableRow.appendChild(cell);
                    }
                    Iterator<CharSequence> it = this.bodyLines.iterator();
                    TableBody tableBody = null;
                    while (it.hasNext()) {
                        List<String> listSplit = split(it.next());
                        TableRow tableRow2 = new TableRow();
                        int i2 = 0;
                        while (i2 < size) {
                            tableRow2.appendChild(parseCell(i2 < listSplit.size() ? listSplit.get(i2) : "", i2, inlineParser));
                            i2++;
                        }
                        if (tableBody == null) {
                            tableBody = new TableBody();
                            this.block.appendChild(tableBody);
                        }
                        tableBody.appendChild(tableRow2);
                    }
                } catch (Exception e) {
                    MDLogger.m55715e(TablePlugin.TAG, e);
                }
            }

            private TableCell parseCell(String str, int i, InlineParser inlineParser) {
                TableCell tableCell = new TableCell();
                if (i < this.columns.size()) {
                    tableCell.setAlignment(this.columns.get(i));
                }
                inlineParser.parse(str.trim(), tableCell);
                return tableCell;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static List<String> split(CharSequence charSequence) {
                String strTrim = charSequence.toString().trim();
                if (strTrim.startsWith("|")) {
                    strTrim = strTrim.substring(1);
                }
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                int i = 0;
                while (i < strTrim.length()) {
                    char cCharAt = strTrim.charAt(i);
                    if (cCharAt == '\\') {
                        int i2 = i + 1;
                        if (i2 < strTrim.length() && strTrim.charAt(i2) == '|') {
                            sb.append('|');
                            i = i2;
                        } else {
                            sb.append(DinamicTokenizer.TokenESC);
                        }
                    } else if (cCharAt == '|') {
                        arrayList.add(sb.toString());
                        sb.setLength(0);
                    } else {
                        sb.append(cCharAt);
                    }
                    i++;
                }
                if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
                return arrayList;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static List<TableCell.Alignment> parseSeparator(CharSequence charSequence) {
                boolean z;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                boolean z2 = false;
                int i2 = 0;
                while (i < charSequence.length()) {
                    char cCharAt = charSequence.charAt(i);
                    if (cCharAt == '\t' || cCharAt == ' ') {
                        i++;
                    } else {
                        boolean z3 = true;
                        if (cCharAt == '-' || cCharAt == ':') {
                            if (i2 == 0 && !arrayList.isEmpty()) {
                                return null;
                            }
                            if (cCharAt == ':') {
                                i++;
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean z4 = false;
                            while (i < charSequence.length() && charSequence.charAt(i) == '-') {
                                i++;
                                z4 = true;
                            }
                            if (!z4) {
                                return null;
                            }
                            if (i >= charSequence.length() || charSequence.charAt(i) != ':') {
                                z3 = false;
                            } else {
                                i++;
                            }
                            arrayList.add(getAlignment(z, z3));
                            i2 = 0;
                        } else {
                            if (cCharAt != '|') {
                                return null;
                            }
                            i++;
                            i2++;
                            if (i2 > 1) {
                                return null;
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    return arrayList;
                }
                return null;
            }

            private static TableCell.Alignment getAlignment(boolean z, boolean z2) {
                if (z && z2) {
                    return TableCell.Alignment.CENTER;
                }
                if (z) {
                    return TableCell.Alignment.LEFT;
                }
                if (z2) {
                    return TableCell.Alignment.RIGHT;
                }
                return null;
            }

            @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
            public boolean isContainer() {
                return super.isContainer();
            }

            @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
            public boolean canContain(Block block) {
                return super.canContain(block);
            }

            public static class Factory extends AbstractBlockParserFactory {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // org.commonmark.parser.block.BlockParserFactory
                public BlockStart tryStart(ParserState parserState, MatchedBlockParser matchedBlockParser) {
                    boolean z = true;
                    boolean z2 = false;
                    CharSequence line = parserState.getLine();
                    CharSequence paragraphContent = matchedBlockParser.getParagraphContent();
                    C245981 c245981 = null;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    Object[] objArr3 = 0;
                    Object[] objArr4 = 0;
                    Object[] objArr5 = 0;
                    Object[] objArr6 = 0;
                    if (paragraphContent != null && paragraphContent.toString().contains("|") && !paragraphContent.toString().contains("\n")) {
                        List separator = MyTableBlockParser.parseSeparator(line.subSequence(parserState.getIndex(), line.length()));
                        if (separator != null && !separator.isEmpty()) {
                            List listSplit = MyTableBlockParser.split(paragraphContent);
                            if (separator.size() >= listSplit.size()) {
                                return BlockStart.m86643of(new MyTableBlockParser(separator, listSplit, z2, c245981)).atIndex(parserState.getIndex()).replaceActiveBlockParser();
                            }
                        }
                    } else if (paragraphContent != null) {
                        if (line.toString().trim().startsWith("|") && !MyTableBlockParser.split(line).isEmpty()) {
                            return BlockStart.m86643of(new MyTableBlockParser(objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, z, objArr4 == true ? 1 : 0)).atIndex(parserState.getIndex());
                        }
                    } else if (line != null && line.toString().trim().startsWith("|") && line.toString().endsWith("|") && MyTableBlockParser.split(line).size() > 1) {
                        return BlockStart.m86643of(new MyTableBlockParser(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, z, objArr == true ? 1 : 0)).atIndex(parserState.getIndex());
                    }
                    return BlockStart.none();
                }
            }
        }
    }
}
