package com.tmall.campus.p1499ui.widget.community;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.MentionUser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MentionRenderHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/MentionRenderHelper;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/text/SpannableStringBuilder;", "builder", "", "Lcom/tmall/campus/ui/bean/MentionUser;", "mentionUsers", "", "mentionColor", "", "applyMentionSpans", "(Landroid/content/Context;Landroid/text/SpannableStringBuilder;Ljava/util/List;I)V", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MentionRenderHelper {

    @NotNull
    public static final MentionRenderHelper INSTANCE = new MentionRenderHelper();

    public static /* synthetic */ void applyMentionSpans$default(MentionRenderHelper mentionRenderHelper, Context context, SpannableStringBuilder spannableStringBuilder, List list, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = Color.parseColor("#4E67A4");
        }
        mentionRenderHelper.applyMentionSpans(context, spannableStringBuilder, list, i);
    }

    public final void applyMentionSpans(@NotNull final Context context, @NotNull SpannableStringBuilder builder, @Nullable List<MentionUser> mentionUsers, final int mentionColor) {
        String havanaId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, "builder");
        List<MentionUser> list = mentionUsers;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (final MentionUser mentionUser : mentionUsers) {
            int startIndex = mentionUser.getStartIndex();
            int length = mentionUser.getLength() + startIndex;
            if (mentionUser.getLength() > 0 && startIndex >= 0 && startIndex < length && length <= builder.length() && (havanaId = mentionUser.getHavanaId()) != null && havanaId.length() != 0) {
                try {
                    builder.setSpan(new ForegroundColorSpan(mentionColor), startIndex, length, 33);
                    builder.setSpan(new ClickableSpan() { // from class: com.tmall.campus.ui.widget.community.MentionRenderHelper.applyMentionSpans.1
                        @Override // android.text.style.ClickableSpan
                        public void onClick(@NotNull View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            ((Request) DRouter.build("/user/profile").putExtra("uid", mentionUser.getHavanaId())).start(context);
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(@NotNull TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            ds.setColor(mentionColor);
                            ds.setUnderlineText(false);
                        }
                    }, startIndex, length, 33);
                } catch (Exception unused) {
                }
            }
        }
    }
}
