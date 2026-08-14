package com.tmall.campus.ainote.detail;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.audio.TranscriptSegmentKt;
import com.tmall.campus.ainote.bean.TranscriptWord;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TranscriptAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 &2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002&'B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\bJ\"\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\nH\u0014J\u001a\u0010\"\u001a\u00020\u000f2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u000eJ\u000e\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/TranscriptAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ainote/detail/TranscriptItem;", "Lcom/tmall/campus/ainote/detail/TranscriptAdapter$TranscriptHolder;", "()V", "currentPlaybackMs", "", "isPlainTheme", "", "lastHighlightedIndex", "", "lastHighlightedSegmentIndex", "lastHighlightedWordIndex", "onHighlightChangeListener", "Lkotlin/Function1;", "", "speakerColorMap", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "getSpeakerColor", "speakerName", "modifyTranscriptItem", "plain", "onBindViewHolder", "holder", "position", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "setOnHighlightChangeListener", "listener", "updatePlaybackPosition", "positionMs", "Companion", "TranscriptHolder", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTranscriptAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscriptAdapter.kt\ncom/tmall/campus/ainote/detail/TranscriptAdapter\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n372#2,7:221\n1#3:228\n*S KotlinDebug\n*F\n+ 1 TranscriptAdapter.kt\ncom/tmall/campus/ainote/detail/TranscriptAdapter\n*L\n43#1:221,7\n*E\n"})
public final class TranscriptAdapter extends BaseQuickAdapter<TranscriptItem, TranscriptHolder> {

    @NotNull
    public static final int[] SPEAKER_COLORS = {-1974529, -336129, -2370862, -3937589, -11104, -140068, -922426, -2105377, -3086864, -3354143};
    public long currentPlaybackMs;
    public boolean isPlainTheme;
    public int lastHighlightedIndex;
    public int lastHighlightedSegmentIndex;
    public int lastHighlightedWordIndex;

    @Nullable
    public Function1<? super Integer, Unit> onHighlightChangeListener;

    @NotNull
    public final LinkedHashMap<String, Integer> speakerColorMap;

    public TranscriptAdapter() {
        super(null, 1, null);
        this.speakerColorMap = new LinkedHashMap<>();
        this.currentPlaybackMs = -1L;
        this.lastHighlightedIndex = -1;
        this.lastHighlightedSegmentIndex = -1;
        this.lastHighlightedWordIndex = -1;
    }

    public final int getSpeakerColor(String speakerName) {
        LinkedHashMap<String, Integer> linkedHashMap = this.speakerColorMap;
        Integer numValueOf = linkedHashMap.get(speakerName);
        if (numValueOf == null) {
            int[] iArr = SPEAKER_COLORS;
            numValueOf = Integer.valueOf(iArr[this.speakerColorMap.size() % iArr.length]);
            linkedHashMap.put(speakerName, numValueOf);
        }
        return numValueOf.intValue();
    }

    public final void modifyTranscriptItem(boolean plain) {
        if (this.isPlainTheme == plain) {
            return;
        }
        this.isPlainTheme = plain;
        notifyDataSetChanged();
    }

    public final void setOnHighlightChangeListener(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onHighlightChangeListener = listener;
    }

    public final void updatePlaybackPosition(long positionMs) {
        Function1<? super Integer, Unit> function1;
        long j = this.currentPlaybackMs;
        this.currentPlaybackMs = positionMs;
        int i = -1;
        if (positionMs < 0) {
            if (j >= 0) {
                this.lastHighlightedIndex = -1;
                this.lastHighlightedSegmentIndex = -1;
                this.lastHighlightedWordIndex = -1;
                notifyDataSetChanged();
                return;
            }
            return;
        }
        List<TranscriptItem> items = getItems();
        int size = items.size();
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            List<TranscriptSubSegment> segments = items.get(i4).getSegments();
            if (!segments.isEmpty()) {
                int size2 = segments.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size2) {
                        break;
                    }
                    TranscriptSubSegment transcriptSubSegment = segments.get(i5);
                    if (positionMs < transcriptSubSegment.getStartMs() || positionMs >= transcriptSubSegment.getEndMs()) {
                        i5++;
                    } else {
                        int size3 = transcriptSubSegment.getWords().size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            Long start = transcriptSubSegment.getWords().get(i6).getStart();
                            if (positionMs >= (start != null ? start.longValue() : LongCompanionObject.MAX_VALUE)) {
                                i3 = i6;
                            }
                        }
                        i = i4;
                        i2 = i5;
                    }
                }
                if (i >= 0) {
                    break;
                }
            }
        }
        int i7 = this.lastHighlightedIndex;
        if (i == i7 && i2 == this.lastHighlightedSegmentIndex && i3 == this.lastHighlightedWordIndex) {
            return;
        }
        this.lastHighlightedIndex = i;
        this.lastHighlightedSegmentIndex = i2;
        this.lastHighlightedWordIndex = i3;
        if (i7 != i && i7 >= 0 && i7 < items.size()) {
            notifyItemChanged(i7);
        }
        if (i < 0 || i >= items.size()) {
            return;
        }
        notifyItemChanged(i);
        if (i7 == i || (function1 = this.onHighlightChangeListener) == null) {
            return;
        }
        function1.invoke(Integer.valueOf(i));
    }

    /* JADX INFO: compiled from: TranscriptAdapter.kt */
    @Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/TranscriptAdapter$TranscriptHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "dp2", "", "dp25", "dp35", "dp43", "llParagraph", "Landroid/widget/LinearLayout;", "tvContent", "Landroid/widget/TextView;", "tvSpeakerName", "tvTimestamp", "vAvatar", "bind", "", "item", "Lcom/tmall/campus/ainote/detail/TranscriptItem;", "plain", "", "playbackMs", "", "speakerColor", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class TranscriptHolder extends RecyclerView.ViewHolder {
        public static final int COLOR_PLAYED;
        public static final int COLOR_PLAYING;
        public final int dp2;
        public final int dp25;
        public final int dp35;
        public final int dp43;

        @NotNull
        public final LinearLayout llParagraph;

        @NotNull
        public final TextView tvContent;

        @NotNull
        public final TextView tvSpeakerName;

        @NotNull
        public final TextView tvTimestamp;

        @NotNull
        public final View vAvatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TranscriptHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_speaker_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvSpeakerName = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_timestamp);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvTimestamp = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvContent = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.ll_paragraph);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.llParagraph = (LinearLayout) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.v_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.vAvatar = viewFindViewById5;
            this.dp43 = (int) Resource.getDimens(R$dimen.dp_43);
            this.dp35 = (int) Resource.getDimens(R$dimen.dp_35);
            this.dp25 = (int) Resource.getDimens(R$dimen.dp_25);
            this.dp2 = (int) Resource.getDimens(R$dimen.dp_4);
        }

        static {
            Resource resource = Resource.INSTANCE;
            COLOR_PLAYING = resource.getColor(R$color.color_8474FF);
            COLOR_PLAYED = resource.getColor(R$color.color_36353D);
        }

        public final void bind(@NotNull TranscriptItem item, boolean plain, long playbackMs, int speakerColor) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.tvSpeakerName.setText(item.getSpeakerName());
            this.tvTimestamp.setText(TranscriptSegmentKt.formatTranscriptDuration(item.getTimestampMs()));
            this.vAvatar.setBackgroundTintList(ColorStateList.valueOf(speakerColor));
            SpannableString spannableString = new SpannableString(item.getText());
            if ((!item.getSegments().isEmpty()) && playbackMs >= 0) {
                int i = 0;
                for (TranscriptSubSegment transcriptSubSegment : item.getSegments()) {
                    if (playbackMs >= transcriptSubSegment.getStartMs() && playbackMs < transcriptSubSegment.getEndMs()) {
                        for (TranscriptWord transcriptWord : transcriptSubSegment.getWords()) {
                            String text = transcriptWord.getText();
                            if (text == null) {
                                text = "";
                            }
                            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(text.length() + i, item.getText().length());
                            Long start = transcriptWord.getStart();
                            if (playbackMs >= (start != null ? start.longValue() : LongCompanionObject.MAX_VALUE)) {
                                spannableString.setSpan(new ForegroundColorSpan(COLOR_PLAYING), i, iCoerceAtMost, 33);
                            } else {
                                spannableString.setSpan(new ForegroundColorSpan(COLOR_PLAYED), i, iCoerceAtMost, 33);
                            }
                            i = iCoerceAtMost;
                        }
                    } else {
                        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(transcriptSubSegment.getText().length() + i, item.getText().length());
                        spannableString.setSpan(new ForegroundColorSpan(COLOR_PLAYED), i, iCoerceAtMost2, 33);
                        i = iCoerceAtMost2;
                    }
                }
            } else {
                this.tvContent.setTextColor(COLOR_PLAYED);
            }
            ViewGroup.LayoutParams layoutParams = this.llParagraph.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (plain) {
                this.tvContent.setTextSize(0, Resource.getDimens(R$dimen.sp_14));
                this.tvContent.setLineSpacing(0.0f, 1.0f);
                spannableString.setSpan(new CenteredLineHeightSpan(this.dp25, this.dp2), 0, spannableString.length(), 33);
                layoutParams2.height = this.dp35;
                this.llParagraph.setLayoutParams(layoutParams2);
            } else {
                this.tvContent.setTextSize(0, Resource.getDimens(R$dimen.sp_16));
                this.tvContent.setLineSpacing(0.0f, 1.0f);
                spannableString.setSpan(new CenteredLineHeightSpan(this.dp43, this.dp2), 0, spannableString.length(), 33);
                layoutParams2.height = this.dp43;
                this.llParagraph.setLayoutParams(layoutParams2);
            }
            this.tvContent.setText(spannableString);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public TranscriptHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_transcript, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new TranscriptHolder(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull TranscriptHolder holder, int position, @Nullable TranscriptItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bind(item, this.isPlainTheme, this.currentPlaybackMs, getSpeakerColor(item.getSpeakerName()));
        }
    }
}
