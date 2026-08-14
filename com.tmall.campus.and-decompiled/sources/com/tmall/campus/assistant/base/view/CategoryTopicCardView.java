package com.tmall.campus.assistant.base.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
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
import com.tmall.campus.assistant.base.view.CategoryTopicCardView;
import com.tmall.campus.assistant.settings.AITopicResponse;
import com.tmall.campus.assistant.settings.TopicInfo;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CategoryTopicCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0003&'(B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!J\b\u0010\"\u001a\u00020\u0011H\u0002J\b\u0010#\u001a\u00020\u0011H\u0002J\u0010\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0007H\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/CategoryTopicCardView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "allGroups", "", "Lcom/tmall/campus/assistant/settings/AITopicResponse$TopicGroup;", "displayedTopics", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "llRefresh", "onTopicClickListener", "Lkotlin/Function1;", "", "getOnTopicClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnTopicClickListener", "(Lkotlin/jvm/functions/Function1;)V", "rvTopics", "Landroidx/recyclerview/widget/RecyclerView;", "selectedTabIndex", "shufflePool", "", "tlTabs", "Lcom/tmall/campus/assistant/base/view/CategoryTopicTabLayout;", "topicAdapter", "Lcom/tmall/campus/assistant/base/view/CategoryTopicCardView$TopicAdapter;", "bindTopicResponse", "response", "Lcom/tmall/campus/assistant/settings/AITopicResponse;", "buildTabs", "refreshTopics", "switchToTab", "tabIndex", "Companion", "HorizontalSpacingDecoration", "TopicAdapter", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCategoryTopicCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoryTopicCardView.kt\ncom/tmall/campus/assistant/base/view/CategoryTopicCardView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n3190#2,10:182\n766#2:192\n857#2,2:193\n766#2:195\n857#2,2:196\n766#2:198\n857#2,2:199\n*S KotlinDebug\n*F\n+ 1 CategoryTopicCardView.kt\ncom/tmall/campus/assistant/base/view/CategoryTopicCardView\n*L\n104#1:182,10\n118#1:192\n118#1:193,2\n119#1:195\n119#1:196,2\n127#1:198\n127#1:199,2\n*E\n"})
public final class CategoryTopicCardView extends LinearLayout {

    @NotNull
    public List<AITopicResponse.TopicGroup> allGroups;

    @NotNull
    public List<TopicInfo> displayedTopics;

    @NotNull
    public final LinearLayout llRefresh;

    @Nullable
    public Function1<? super TopicInfo, Unit> onTopicClickListener;

    @NotNull
    public final RecyclerView rvTopics;
    public int selectedTabIndex;

    @NotNull
    public List<TopicInfo> shufflePool;

    @NotNull
    public final CategoryTopicTabLayout tlTabs;

    @NotNull
    public final TopicAdapter topicAdapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryTopicCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryTopicCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryTopicCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TopicAdapter topicAdapter = new TopicAdapter(new Function1<TopicInfo, Unit>() { // from class: com.tmall.campus.assistant.base.view.CategoryTopicCardView$topicAdapter$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TopicInfo topicInfo) {
                invoke2(topicInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TopicInfo topic) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Function1<TopicInfo, Unit> onTopicClickListener = this.this$0.getOnTopicClickListener();
                if (onTopicClickListener != null) {
                    onTopicClickListener.invoke(topic);
                }
            }
        });
        this.topicAdapter = topicAdapter;
        this.allGroups = CollectionsKt__CollectionsKt.emptyList();
        this.shufflePool = new ArrayList();
        this.displayedTopics = CollectionsKt__CollectionsKt.emptyList();
        setOrientation(1);
        LayoutInflater.from(context).inflate(R$layout.view_category_topic_card, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.tl_tabs);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tlTabs = (CategoryTopicTabLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.rv_topics);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.rvTopics = recyclerView;
        View viewFindViewById3 = findViewById(R$id.ll_refresh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById3;
        this.llRefresh = linearLayout;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 2));
        recyclerView.setAdapter(topicAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.addItemDecoration(new HorizontalSpacingDecoration(2, recyclerView.getResources().getDimensionPixelSize(R$dimen.dp_12)));
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.assistant.base.view.CategoryTopicCardView.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CategoryTopicCardView.this.refreshTopics();
            }
        });
    }

    public /* synthetic */ CategoryTopicCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Nullable
    public final Function1<TopicInfo, Unit> getOnTopicClickListener() {
        return this.onTopicClickListener;
    }

    public final void setOnTopicClickListener(@Nullable Function1<? super TopicInfo, Unit> function1) {
        this.onTopicClickListener = function1;
    }

    public final void bindTopicResponse(@NotNull AITopicResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<AITopicResponse.TopicGroup> topicGroups = response.getTopicGroups();
        List<AITopicResponse.TopicGroup> listFilterNotNull = topicGroups != null ? CollectionsKt___CollectionsKt.filterNotNull(topicGroups) : null;
        if (listFilterNotNull == null) {
            listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
        }
        this.allGroups = listFilterNotNull;
        this.selectedTabIndex = 0;
        buildTabs();
        switchToTab(0);
    }

    public final void buildTabs() {
        this.tlTabs.bindGroups(this.allGroups);
        this.tlTabs.setOnTabSelectedListener(new Function1<Integer, Unit>() { // from class: com.tmall.campus.assistant.base.view.CategoryTopicCardView.buildTabs.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                CategoryTopicCardView.this.switchToTab(i);
            }
        });
    }

    public final void switchToTab(int tabIndex) {
        this.selectedTabIndex = tabIndex;
        this.tlTabs.selectTab(tabIndex);
        AITopicResponse.TopicGroup topicGroup = (AITopicResponse.TopicGroup) CollectionsKt___CollectionsKt.getOrNull(this.allGroups, tabIndex);
        if (topicGroup == null) {
            return;
        }
        List<TopicInfo> topics = topicGroup.getTopics();
        if (topics == null) {
            topics = CollectionsKt__CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(topics);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (Intrinsics.areEqual(((TopicInfo) obj).isFixed(), Boolean.TRUE)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        this.shufflePool = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.shuffled((List) pair.component2()));
        List<TopicInfo> listPlus = CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt___CollectionsKt.take(this.shufflePool, RangesKt___RangesKt.coerceAtLeast(6 - list.size(), 0)));
        this.displayedTopics = listPlus;
        this.topicAdapter.submitList(listPlus);
    }

    public final void refreshTopics() {
        AITopicResponse.TopicGroup topicGroup = (AITopicResponse.TopicGroup) CollectionsKt___CollectionsKt.getOrNull(this.allGroups, this.selectedTabIndex);
        if (topicGroup == null) {
            return;
        }
        List<TopicInfo> topics = topicGroup.getTopics();
        if (topics == null) {
            topics = CollectionsKt__CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(topics);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (Intrinsics.areEqual(((TopicInfo) obj).isFixed(), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listFilterNotNull) {
            if (!Intrinsics.areEqual(((TopicInfo) obj2).isFixed(), Boolean.TRUE)) {
                arrayList2.add(obj2);
            }
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(6 - arrayList.size(), 0);
        if (iCoerceAtLeast == 0 || arrayList2.isEmpty()) {
            return;
        }
        List<TopicInfo> list = this.displayedTopics;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (!Intrinsics.areEqual(((TopicInfo) obj3).isFixed(), Boolean.TRUE)) {
                arrayList3.add(obj3);
            }
        }
        this.shufflePool.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList3));
        this.shufflePool.addAll(arrayList3);
        if (this.shufflePool.size() < iCoerceAtLeast) {
            this.shufflePool = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.shuffled(arrayList2));
        }
        List<TopicInfo> listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt___CollectionsKt.take(this.shufflePool, iCoerceAtLeast));
        this.displayedTopics = listPlus;
        this.topicAdapter.submitList(listPlus);
    }

    /* JADX INFO: compiled from: CategoryTopicCardView.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0014\u0010\u0013\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/CategoryTopicCardView$TopicAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/assistant/base/view/CategoryTopicCardView$TopicAdapter$ViewHolder;", "onItemClick", "Lkotlin/Function1;", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "", "(Lkotlin/jvm/functions/Function1;)V", "topicList", "", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "submitList", "newList", "ViewHolder", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class TopicAdapter extends RecyclerView.Adapter<ViewHolder> {

        @NotNull
        public final Function1<TopicInfo, Unit> onItemClick;

        @NotNull
        public List<TopicInfo> topicList;

        /* JADX WARN: Multi-variable type inference failed */
        public TopicAdapter(@NotNull Function1<? super TopicInfo, Unit> onItemClick) {
            Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
            this.onItemClick = onItemClick;
            this.topicList = CollectionsKt__CollectionsKt.emptyList();
        }

        /* JADX INFO: compiled from: CategoryTopicCardView.kt */
        @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/CategoryTopicCardView$TopicAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "tvTitle", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class ViewHolder extends RecyclerView.ViewHolder {

            @NotNull
            public final TextView tvTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(@NotNull View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View viewFindViewById = itemView.findViewById(R$id.tv_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvTitle = (TextView) viewFindViewById;
            }

            @NotNull
            public final TextView getTvTitle() {
                return this.tvTitle;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_category_topic, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ViewHolder(viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            final TopicInfo topicInfo = (TopicInfo) CollectionsKt___CollectionsKt.getOrNull(this.topicList, position);
            if (topicInfo == null) {
                return;
            }
            TextView tvTitle = holder.getTvTitle();
            String title = topicInfo.getTitle();
            if (title == null) {
                title = "";
            }
            tvTitle.setText(title);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.CategoryTopicCardView$TopicAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CategoryTopicCardView.TopicAdapter.onBindViewHolder$lambda$0(this.f$0, topicInfo, view);
                }
            });
        }

        public static final void onBindViewHolder$lambda$0(TopicAdapter this$0, TopicInfo item, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            this$0.onItemClick.invoke(item);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.topicList.size();
        }

        public final void submitList(@NotNull List<TopicInfo> newList) {
            Intrinsics.checkNotNullParameter(newList, "newList");
            this.topicList = newList;
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: CategoryTopicCardView.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/CategoryTopicCardView$HorizontalSpacingDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "spanCount", "", "spacing", "(II)V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class HorizontalSpacingDecoration extends RecyclerView.ItemDecoration {
        public final int spacing;
        public final int spanCount;

        public HorizontalSpacingDecoration(int i, int i2) {
            this.spanCount = i;
            this.spacing = i2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int i = this.spanCount;
            int i2 = childAdapterPosition % i;
            int i3 = this.spacing;
            outRect.left = (i2 * i3) / i;
            outRect.right = i3 - (((i2 + 1) * i3) / i);
            outRect.top = 0;
            outRect.bottom = 0;
        }
    }
}
