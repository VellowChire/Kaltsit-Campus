package com.tmall.campus.ainote.detail;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.bean.ChapterItem;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChapterAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\"\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/ChapterAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ainote/bean/ChapterItem;", "Lcom/tmall/campus/ainote/detail/ChapterAdapter$ChapterHolder;", "()V", "isPlainTheme", "", "modifyChapterItem", "", "plain", "onBindViewHolder", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "ChapterHolder", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nChapterAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChapterAdapter.kt\ncom/tmall/campus/ainote/detail/ChapterAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class ChapterAdapter extends BaseQuickAdapter<ChapterItem, ChapterHolder> {
    public boolean isPlainTheme;

    public ChapterAdapter() {
        super(null, 1, null);
    }

    public final void modifyChapterItem(boolean plain) {
        if (this.isPlainTheme == plain) {
            return;
        }
        this.isPlainTheme = plain;
        notifyDataSetChanged();
    }

    /* JADX INFO: compiled from: ChapterAdapter.kt */
    @Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001cH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/ChapterAdapter$ChapterHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "dp11", "", "dp25", "dp4", "dp43", "tvHeadline", "Landroid/widget/TextView;", "tvSummary", "tvTime", "vLine", "applyLineHeight", "Landroid/text/SpannableString;", "text", "", "height", "bind", "", "item", "Lcom/tmall/campus/ainote/bean/ChapterItem;", "plain", "", "formatChapterTime", "startMs", "", "formatMs", "ms", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ChapterHolder extends RecyclerView.ViewHolder {
        public final int dp11;
        public final int dp25;
        public final int dp4;
        public final int dp43;

        @NotNull
        public final TextView tvHeadline;

        @NotNull
        public final TextView tvSummary;

        @NotNull
        public final TextView tvTime;

        @NotNull
        public final View vLine;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChapterHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTime = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_headline);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvHeadline = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_summary);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvSummary = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.v_left_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.vLine = viewFindViewById4;
            this.dp43 = (int) Resource.getDimens(R$dimen.dp_43);
            this.dp25 = (int) Resource.getDimens(R$dimen.dp_25);
            this.dp11 = (int) Resource.getDimens(R$dimen.dp_11);
            this.dp4 = (int) Resource.getDimens(R$dimen.dp_4);
        }

        public final void bind(@NotNull ChapterItem item, boolean plain) {
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = this.tvTime;
            Long start = item.getStart();
            textView.setText(formatChapterTime(start != null ? start.longValue() : 0L));
            if (plain) {
                TextView textView2 = this.tvHeadline;
                Resource resource = Resource.INSTANCE;
                textView2.setTextColor(resource.getColor(R$color.color_191919));
                this.tvSummary.setTextColor(resource.getColor(R$color.color_999999));
                this.tvSummary.setTextSize(0, Resource.getDimens(R$dimen.sp_14));
                this.tvHeadline.setLineSpacing(0.0f, 1.0f);
                this.tvSummary.setLineSpacing(0.0f, 1.0f);
                TextView textView3 = this.tvHeadline;
                String headline = item.getHeadline();
                if (headline == null) {
                    headline = "";
                }
                textView3.setText(applyLineHeight(headline, this.dp25));
                TextView textView4 = this.tvSummary;
                String summary = item.getSummary();
                textView4.setText(applyLineHeight(summary != null ? summary : "", this.dp25));
                ViewExtensionsKt.visible(this.vLine);
                ViewGroup.LayoutParams layoutParams = this.vLine.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                if (getBindingAdapterPosition() == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = this.dp11;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                }
                this.vLine.setLayoutParams(layoutParams2);
                return;
            }
            TextView textView5 = this.tvHeadline;
            Resource resource2 = Resource.INSTANCE;
            textView5.setTextColor(resource2.getColor(R$color.color_36353D));
            this.tvSummary.setTextColor(resource2.getColor(R$color.color_A7A1B5));
            this.tvSummary.setTextSize(0, Resource.getDimens(R$dimen.sp_16));
            this.tvHeadline.setLineSpacing(0.0f, 1.0f);
            this.tvSummary.setLineSpacing(0.0f, 1.0f);
            TextView textView6 = this.tvHeadline;
            String headline2 = item.getHeadline();
            if (headline2 == null) {
                headline2 = "";
            }
            textView6.setText(applyLineHeight(headline2, this.dp43));
            TextView textView7 = this.tvSummary;
            String summary2 = item.getSummary();
            textView7.setText(applyLineHeight(summary2 != null ? summary2 : "", this.dp43));
            ViewExtensionsKt.gone(this.vLine);
        }

        public final SpannableString applyLineHeight(String text, int height) {
            SpannableString spannableString = new SpannableString(text);
            spannableString.setSpan(new CenteredLineHeightSpan(height, this.dp4), 0, spannableString.length(), 33);
            return spannableString;
        }

        public final String formatChapterTime(long startMs) {
            return formatMs(startMs);
        }

        public final String formatMs(long ms2) {
            long j = ms2 / ((long) 1000);
            long j2 = 3600;
            long j3 = 60;
            String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / j2), Long.valueOf((j % j2) / j3), Long.valueOf(j % j3)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ChapterHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_chapter, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ChapterHolder(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull ChapterHolder holder, int position, @Nullable ChapterItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bind(item, this.isPlainTheme);
        }
    }
}
