package com.fluid.afm.markdown.text;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import com.fluid.afm.C11538R;
import com.fluid.afm.markdown.ElementClickEventCallback;
import com.fluid.afm.markdown.image.CustomImageSpan;
import com.fluid.afm.markdown.image.FootnoteClickSpan;
import com.fluid.afm.markdown.image.FootnoteSpan;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import com.vdurmont.emoji.Emoji;
import com.vdurmont.emoji.EmojiManager;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonVisitor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* JADX INFO: loaded from: classes4.dex */
public class AfmTextPlugin extends AbstractMarkwonPlugin {
    private static final String TAG = "AfmTextPlugin";
    private final Context context;
    private ElementClickEventCallback customClickListener;
    private final int singleLineHeight;

    public AfmTextPlugin(Context context) {
        this.context = context;
        this.singleLineHeight = Utils.dpToPx(context, 16.0f);
    }

    public AfmTextPlugin setCustomClickListener(ElementClickEventCallback elementClickEventCallback) {
        this.customClickListener = elementClickEventCallback;
        return this;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureVisitor(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(Text.class, new MarkwonVisitor.NodeVisitor() { // from class: com.fluid.afm.markdown.text.AfmTextPlugin$$ExternalSyntheticLambda0
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public final void visit(MarkwonVisitor markwonVisitor, Node node) {
                this.f$0.lambda$configureVisitor$0(markwonVisitor, (Text) node);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configureVisitor$0(MarkwonVisitor markwonVisitor, Text text) {
        String literal = text.getLiteral();
        Matcher matcher = Pattern.compile(":(\\w+):").matcher(literal);
        StringBuilder sb = new StringBuilder();
        int iEnd = 0;
        while (matcher.find()) {
            sb.append((CharSequence) literal, iEnd, matcher.start());
            sb.append(getEmoji(matcher.group(1)));
            iEnd = matcher.end();
        }
        sb.append((CharSequence) literal, iEnd, literal.length());
        String string = sb.toString();
        Matcher matcher2 = Pattern.compile("\\[\\^(.*?)]").matcher(string);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        while (matcher2.find()) {
            int iStart = matcher2.start();
            int iEnd2 = matcher2.end();
            String strGroup = matcher2.group(1);
            int iDpToPx = Utils.dpToPx(this.context, 4.0f);
            String str = TAG;
            MDLogger.m55712d(str, "index = " + strGroup);
            if ("\"".equals(strGroup) || "”".equals(strGroup)) {
                MDLogger.m55712d(str, "get \" or ” ");
                Drawable drawable = AppCompatResources.getDrawable(this.context, C11538R.drawable.quotes_pic);
                if (drawable != null) {
                    int i = this.singleLineHeight;
                    drawable.setBounds(iDpToPx, 0, i + iDpToPx, i);
                }
                spannableStringBuilder.setSpan(new CustomImageSpan(drawable), iStart, iEnd2, 33);
            } else if (text.getParent() instanceof TableCell) {
                spannableStringBuilder.setSpan(new FootnoteInTableSpan(strGroup), iStart, iEnd2, 33);
            } else {
                spannableStringBuilder.setSpan(new FootnoteSpan(strGroup, markwonVisitor.configuration().theme().footnoteStyle()), iStart, iEnd2, 33);
            }
            if (strGroup != null) {
                iEnd2 = Math.min(strGroup.length() + iStart, iEnd2);
            }
            spannableStringBuilder.setSpan(new FootnoteClickSpan(strGroup, this.customClickListener), iStart, iEnd2, 33);
        }
        MDLogger.m55712d(TAG, "spannable = " + ((Object) spannableStringBuilder));
        markwonVisitor.builder().append((CharSequence) spannableStringBuilder);
    }

    private String getEmoji(String str) {
        Emoji forAlias = EmojiManager.getForAlias(str);
        if (forAlias != null) {
            return forAlias.getUnicode();
        }
        return SymbolExpUtil.SYMBOL_COLON + str + SymbolExpUtil.SYMBOL_COLON;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    @NonNull
    public String processMarkdown(@NonNull String str) {
        return super.processMarkdown(str);
    }
}
