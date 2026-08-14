package com.tmall.campus.assistant.base.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.base.view.TopicListView;
import com.tmall.campus.assistant.settings.TopicInfo;
import com.tmall.campus.p1499ui.R$dimen;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicListView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0003\u0019\u001a\u001bB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\fH\u0002J\u0014\u0010\u0016\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/TopicListView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onQuestionClickListener", "Lkotlin/Function1;", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "", "getOnQuestionClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnQuestionClickListener", "(Lkotlin/jvm/functions/Function1;)V", "questionAdapter", "Lcom/tmall/campus/assistant/base/view/TopicListView$PresetQuestionAdapter;", "rvPresetQuestions", "Landroidx/recyclerview/widget/RecyclerView;", "setupRecyclerView", "updateTopics", "topic", "", "Companion", "HorizontalSpacingItemDecoration", "PresetQuestionAdapter", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTopicListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicListView.kt\ncom/tmall/campus/assistant/base/view/TopicListView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n766#2:139\n857#2,2:140\n766#2:142\n857#2,2:143\n*S KotlinDebug\n*F\n+ 1 TopicListView.kt\ncom/tmall/campus/assistant/base/view/TopicListView\n*L\n58#1:139\n58#1:140,2\n63#1:142\n63#1:143,2\n*E\n"})
public final class TopicListView extends LinearLayout {

    @Nullable
    public Function1<? super TopicInfo, Unit> onQuestionClickListener;
    public PresetQuestionAdapter questionAdapter;

    @NotNull
    public RecyclerView rvPresetQuestions;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopicListView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopicListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TopicListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopicListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_preset_topic_group, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.rv_preset_questions);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvPresetQuestions = (RecyclerView) viewFindViewById;
        setupRecyclerView();
        RecyclerView recyclerView = this.rvPresetQuestions;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 2));
        PresetQuestionAdapter presetQuestionAdapter = this.questionAdapter;
        if (presetQuestionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("questionAdapter");
            presetQuestionAdapter = null;
        }
        recyclerView.setAdapter(presetQuestionAdapter);
        recyclerView.setNestedScrollingEnabled(false);
    }

    @Nullable
    public final Function1<TopicInfo, Unit> getOnQuestionClickListener() {
        return this.onQuestionClickListener;
    }

    public final void setOnQuestionClickListener(@Nullable Function1<? super TopicInfo, Unit> function1) {
        this.onQuestionClickListener = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setupRecyclerView() {
        this.questionAdapter = new PresetQuestionAdapter(null, new Function1<TopicInfo, Unit>() { // from class: com.tmall.campus.assistant.base.view.TopicListView.setupRecyclerView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TopicInfo topicInfo) {
                invoke2(topicInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TopicInfo question) {
                Intrinsics.checkNotNullParameter(question, "question");
                Function1<TopicInfo, Unit> onQuestionClickListener = TopicListView.this.getOnQuestionClickListener();
                if (onQuestionClickListener != null) {
                    onQuestionClickListener.invoke(question);
                }
            }
        }, 1, 0 == true ? 1 : 0);
        this.rvPresetQuestions.addItemDecoration(new HorizontalSpacingItemDecoration(2, getResources().getDimensionPixelSize(R$dimen.dp_12), false));
    }

    public final void updateTopics(@NotNull List<TopicInfo> topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : topic) {
                if (Intrinsics.areEqual(((TopicInfo) obj).isFixed(), Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
            PresetQuestionAdapter presetQuestionAdapter = null;
            if (arrayList.size() >= 6) {
                PresetQuestionAdapter presetQuestionAdapter2 = this.questionAdapter;
                if (presetQuestionAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("questionAdapter");
                } else {
                    presetQuestionAdapter = presetQuestionAdapter2;
                }
                presetQuestionAdapter.updateData(CollectionsKt___CollectionsKt.take(arrayList, 6));
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : topic) {
                if (!Intrinsics.areEqual(((TopicInfo) obj2).isFixed(), Boolean.TRUE)) {
                    arrayList2.add(obj2);
                }
            }
            int size = 6 - arrayList.size();
            ArrayList arrayList3 = new ArrayList();
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList);
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, CollectionsKt___CollectionsKt.take(CollectionsKt__CollectionsJVMKt.shuffled(arrayList2), size));
            PresetQuestionAdapter presetQuestionAdapter3 = this.questionAdapter;
            if (presetQuestionAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("questionAdapter");
            } else {
                presetQuestionAdapter = presetQuestionAdapter3;
            }
            presetQuestionAdapter.updateData(arrayList3);
        } catch (Exception e) {
            Log.d("TopicListView", "updateTopics: " + e.getMessage());
        }
    }

    /* JADX INFO: compiled from: TopicListView.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B-\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0014\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/TopicListView$PresetQuestionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/assistant/base/view/TopicListView$PresetQuestionAdapter$ViewHolder;", "questionList", "", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "onItemClickListener", "Lkotlin/Function1;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateData", "newList", "ViewHolder", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class PresetQuestionAdapter extends RecyclerView.Adapter<ViewHolder> {

        @Nullable
        public final Function1<TopicInfo, Unit> onItemClickListener;

        @NotNull
        public List<TopicInfo> questionList;

        /* JADX WARN: Multi-variable type inference failed */
        public PresetQuestionAdapter() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ PresetQuestionAdapter(List list, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PresetQuestionAdapter(@NotNull List<TopicInfo> questionList, @Nullable Function1<? super TopicInfo, Unit> function1) {
            Intrinsics.checkNotNullParameter(questionList, "questionList");
            this.questionList = questionList;
            this.onItemClickListener = function1;
        }

        /* JADX INFO: compiled from: TopicListView.kt */
        @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/TopicListView$PresetQuestionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "tvQuestionText", "Landroid/widget/TextView;", "getTvQuestionText", "()Landroid/widget/TextView;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class ViewHolder extends RecyclerView.ViewHolder {

            @NotNull
            public final TextView tvQuestionText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(@NotNull View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View viewFindViewById = itemView.findViewById(R$id.tv_question_text);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvQuestionText = (TextView) viewFindViewById;
            }

            @NotNull
            public final TextView getTvQuestionText() {
                return this.tvQuestionText;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_topic_content, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ViewHolder(viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            final TopicInfo topicInfo = this.questionList.get(position);
            holder.getTvQuestionText().setText(topicInfo.getTitle());
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.TopicListView$PresetQuestionAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TopicListView.PresetQuestionAdapter.onBindViewHolder$lambda$0(this.f$0, topicInfo, view);
                }
            });
        }

        public static final void onBindViewHolder$lambda$0(PresetQuestionAdapter this$0, TopicInfo item, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            Function1<TopicInfo, Unit> function1 = this$0.onItemClickListener;
            if (function1 != null) {
                function1.invoke(item);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.questionList.size();
        }

        public final void updateData(@NotNull List<TopicInfo> newList) {
            Intrinsics.checkNotNullParameter(newList, "newList");
            this.questionList = newList;
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: TopicListView.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/TopicListView$HorizontalSpacingItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "spanCount", "", "spacing", "includeEdge", "", "(IIZ)V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class HorizontalSpacingItemDecoration extends RecyclerView.ItemDecoration {
        public final boolean includeEdge;
        public final int spacing;
        public final int spanCount;

        public HorizontalSpacingItemDecoration(int i, int i2, boolean z) {
            this.spanCount = i;
            this.spacing = i2;
            this.includeEdge = z;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int i = this.spanCount;
            int i2 = childAdapterPosition % i;
            if (this.includeEdge) {
                int i3 = this.spacing;
                outRect.left = i3 - ((i2 * i3) / i);
                outRect.right = ((i2 + 1) * i3) / i;
            } else {
                int i4 = this.spacing;
                outRect.left = (i2 * i4) / i;
                outRect.right = i4 - (((i2 + 1) * i4) / i);
            }
            outRect.top = 0;
            outRect.bottom = 0;
        }
    }
}
