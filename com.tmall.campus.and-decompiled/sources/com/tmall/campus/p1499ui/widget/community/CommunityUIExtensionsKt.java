package com.tmall.campus.p1499ui.widget.community;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.PaintUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CustomLineHeightSpan;
import com.tmall.campus.utils.textview.LinkTouchMovementMethod;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityUIExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001aK\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000e\u001aG\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m86443d2 = {"Landroid/widget/TextView;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/tmall/campus/ui/bean/PostInfo;", "data", "Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "source", "", "pageName", "", "topicTextColor", "mentionTextColor", "", "setPostContent", "(Landroid/widget/TextView;Landroid/content/Context;Lcom/tmall/campus/ui/bean/PostInfo;Lcom/tmall/campus/ui/widget/community/FindPartnerSource;Ljava/lang/String;ILjava/lang/Integer;)V", "Landroid/text/SpannableStringBuilder;", "builder", "fillContent", "(Landroid/content/Context;Lcom/tmall/campus/ui/bean/PostInfo;Landroid/text/SpannableStringBuilder;Ljava/lang/String;ILjava/lang/Integer;)V", "fillTopic", "(Landroid/content/Context;Lcom/tmall/campus/ui/bean/PostInfo;Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V", "textView", "text", "setTextLimitMaxLine", "(Landroid/widget/TextView;Ljava/lang/String;Lcom/tmall/campus/ui/widget/community/FindPartnerSource;)Landroid/text/SpannableStringBuilder;", "campus_ui_release"}, m86444k = 2, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCommunityUIExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityUIExtensions.kt\ncom/tmall/campus/ui/widget/community/CommunityUIExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,265:1\n1855#2,2:266\n1864#2,3:268\n141#3:271\n130#3,5:272\n*S KotlinDebug\n*F\n+ 1 CommunityUIExtensions.kt\ncom/tmall/campus/ui/widget/community/CommunityUIExtensionsKt\n*L\n173#1:266,2\n191#1:268,3\n233#1:271\n233#1:272,5\n*E\n"})
public final class CommunityUIExtensionsKt {
    public static /* synthetic */ void setPostContent$default(TextView textView, Context context, PostInfo postInfo, FindPartnerSource findPartnerSource, String str, int i, Integer num, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = R$color.ct_ai_warning;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            num = null;
        }
        setPostContent(textView, context, postInfo, findPartnerSource, str, i3, num);
    }

    public static final void setPostContent(@NotNull final TextView textView, @NotNull final Context context, @NotNull final PostInfo data, @Nullable final FindPartnerSource findPartnerSource, @Nullable final String str, final int i, @Nullable final Integer num) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        final String content = data.getContent();
        if (content != null) {
            if (findPartnerSource == FindPartnerSource.POST_DETAIL || findPartnerSource == FindPartnerSource.MEDIA_PREVIEW_DETAIL) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
                fillContent(context, data, spannableStringBuilder, str, i, num);
                ExpressionManagerKt.setExpressionText(textView, spannableStringBuilder);
                textView.setMovementMethod(new LinkTouchMovementMethod());
                return;
            }
            textView.post(new Runnable() { // from class: com.tmall.campus.ui.widget.community.CommunityUIExtensionsKt$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CommunityUIExtensionsKt.setPostContent$lambda$2$lambda$1$lambda$0(textView, content, findPartnerSource, context, data, str, i, num);
                }
            });
        }
    }

    public static final void setPostContent$lambda$2$lambda$1$lambda$0(TextView this_setPostContent, String it, FindPartnerSource findPartnerSource, Context context, PostInfo data, String str, int i, Integer num) {
        Intrinsics.checkNotNullParameter(this_setPostContent, "$this_setPostContent");
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(data, "$data");
        SpannableStringBuilder textLimitMaxLine = setTextLimitMaxLine(this_setPostContent, it, findPartnerSource);
        if (textLimitMaxLine == null) {
            textLimitMaxLine = new SpannableStringBuilder(it);
        }
        fillContent(context, data, textLimitMaxLine, str, i, num);
        ExpressionManagerKt.setExpressionText(this_setPostContent, textLimitMaxLine);
        this_setPostContent.setMovementMethod(new LinkTouchMovementMethod());
    }

    public static final void fillContent(Context context, PostInfo postInfo, SpannableStringBuilder spannableStringBuilder, String str, int i, Integer num) {
        try {
            fillTopic(context, postInfo, spannableStringBuilder, str, i);
            if (num != null) {
                MentionRenderHelper.INSTANCE.applyMentionSpans(context, spannableStringBuilder, postInfo.getMentionList(), num.intValue());
            } else {
                MentionRenderHelper.applyMentionSpans$default(MentionRenderHelper.INSTANCE, context, spannableStringBuilder, postInfo.getMentionList(), 0, 8, null);
            }
            spannableStringBuilder.setSpan(new CustomLineHeightSpan(60), 0, spannableStringBuilder.length(), 33);
        } catch (Exception unused) {
        }
    }

    public static final void fillTopic(final Context context, final PostInfo postInfo, SpannableStringBuilder spannableStringBuilder, final String str, final int i) {
        String startIndex;
        Integer intOrNull;
        Integer intOrNull2;
        List<PostInfo.TopicTag> topicTags = postInfo.getTopicTags();
        int size = topicTags != null ? topicTags.size() : 0;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            List<PostInfo.TopicTag> topicTags2 = postInfo.getTopicTags();
            final PostInfo.TopicTag topicTag = topicTags2 != null ? topicTags2.get(i3) : null;
            String topicName = topicTag != null ? topicTag.getTopicName() : null;
            if (topicName != null && !StringsKt__StringsJVMKt.isBlank(topicName) && topicTag != null && (startIndex = topicTag.getStartIndex()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(startIndex)) != null) {
                int iIntValue = intOrNull.intValue();
                String length = topicTag.getLength();
                int iIntValue2 = ((length == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(length)) == null) ? 0 : intOrNull2.intValue()) + iIntValue;
                if (iIntValue2 <= spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ui.widget.community.CommunityUIExtensionsKt$fillTopic$1$1
                        @Override // android.text.style.ClickableSpan
                        public void onClick(@NotNull View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            String topicId = topicTag.getTopicId();
                            if (topicId != null) {
                                PostInfo.TopicTag topicTag2 = topicTag;
                                Context context2 = context;
                                PostInfo postInfo2 = postInfo;
                                Request request = (Request) DRouter.build(Intrinsics.areEqual(topicTag2.getActType(), "POST_VOTE") ? "/votetopic/detail" : "/topic/detail").putExtra("topicId", topicId);
                                if (Intrinsics.areEqual(topicTag2.getActType(), "POST_VOTE")) {
                                    request.putExtra("firstPostId", postInfo2.getId());
                                }
                                request.start(context2);
                            }
                            String str2 = str;
                            if (str2 != null) {
                                Logger.INSTANCE.viewClick(str2, BlockEnum.COMMUNITY_POST_CONTENT_TOPIC.getBlock(), MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("topicName", topicTag.getTopicName())));
                            }
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(@NotNull TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            ds.setColor(Resource.INSTANCE.getColor(i));
                            ds.setUnderlineText(false);
                        }
                    }, iIntValue, iIntValue2, 33);
                }
                i2 = iIntValue2;
            }
        }
        if (i2 == spannableStringBuilder.length()) {
            spannableStringBuilder.append(TextNode.PADDING_TEXT);
        }
    }

    public static final SpannableStringBuilder setTextLimitMaxLine(TextView textView, String str, FindPartnerSource findPartnerSource) {
        String string;
        int length;
        CharSequence charSequenceSubSequence;
        try {
            StaticLayout staticLayout = new StaticLayout(str, textView.getPaint(), (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            FindPartnerSource findPartnerSource2 = FindPartnerSource.MEDIA_PREVIEW;
            int i = findPartnerSource == findPartnerSource2 ? 2 : 4;
            if (staticLayout.getLineCount() <= i) {
                return null;
            }
            if (findPartnerSource == findPartnerSource2) {
                string = Resource.getString(R$string.space_expend);
            } else {
                string = "...全文";
            }
            if (staticLayout.getLineCount() > i) {
                length = staticLayout.getLineEnd(i - 1);
            } else {
                length = str.length();
            }
            int theTextNeedWidth = PaintUtils.INSTANCE.getTheTextNeedWidth(textView.getPaint(), string);
            if (staticLayout.getLineCount() > i && staticLayout.getLineRight(i - 1) + theTextNeedWidth >= staticLayout.getWidth()) {
                length -= string.length();
            }
            StringBuilder sb = new StringBuilder();
            String strSubstring = str.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int length2 = strSubstring.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (Intrinsics.compare((int) strSubstring.charAt(length2), 32) > 0) {
                        charSequenceSubSequence = strSubstring.subSequence(0, length2 + 1);
                        break;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
                charSequenceSubSequence = "";
            } else {
                charSequenceSubSequence = "";
            }
            sb.append(charSequenceSubSequence.toString());
            sb.append(string);
            String string2 = sb.toString();
            int length3 = string2.length() - string.length();
            int length4 = string2.length();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ui.widget.community.CommunityUIExtensionsKt$setTextLimitMaxLine$1$clickableSpan$1
                @Override // android.text.style.ClickableSpan
                public void onClick(@NotNull View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NotNull TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setUnderlineText(false);
                }
            }, length3, length4, 33);
            if (findPartnerSource == FindPartnerSource.MEDIA_PREVIEW) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.translate_white_50)), length3, length4, 33);
            } else {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), length3, length4, 33);
            }
            return spannableStringBuilder;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
