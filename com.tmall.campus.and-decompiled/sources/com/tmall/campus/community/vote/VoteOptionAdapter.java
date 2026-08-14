package com.tmall.campus.community.vote;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.vote.VoteOptionAdapter;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteOptionAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 )2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002)*B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0019\u001a\u00020\u000eJ\u0006\u0010\u001a\u001a\u00020\u000eJ\b\u0010\u001b\u001a\u00020\nH\u0016J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\nH\u0002J\u001c\u0010\u001e\u001a\u00020\u000e2\n\u0010\u001f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\nH\u0016J\u001c\u0010 \u001a\u00060\u0002R\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\nH\u0016J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\nH\u0002J\u0014\u0010%\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060&J\u0006\u0010'\u001a\u00020(R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/community/vote/VoteOptionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/community/vote/VoteOptionAdapter$ViewHolder;", "()V", "data", "", "", "getData", "()Ljava/util/List;", "lastFocusItem", "", "lastItemCount", "onInputChanged", "Lkotlin/Function0;", "", "getOnInputChanged", "()Lkotlin/jvm/functions/Function0;", "setOnInputChanged", "(Lkotlin/jvm/functions/Function0;)V", "onOptionCountChanged", "Lkotlin/Function1;", "getOnOptionCountChanged", "()Lkotlin/jvm/functions/Function1;", "setOnOptionCountChanged", "(Lkotlin/jvm/functions/Function1;)V", "addOption", "clearOptionFocus", "getItemCount", "getOptionHint", "position", "onBindViewHolder", "viewHolder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onOptionDelete", "setData", "", "validateData", "", "Companion", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVoteOptionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteOptionAdapter.kt\ncom/tmall/campus/community/vote/VoteOptionAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n766#2:137\n857#2,2:138\n*S KotlinDebug\n*F\n+ 1 VoteOptionAdapter.kt\ncom/tmall/campus/community/vote/VoteOptionAdapter\n*L\n54#1:137\n54#1:138,2\n*E\n"})
public final class VoteOptionAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final List<String> data = CollectionsKt__CollectionsKt.mutableListOf("", "");
    public int lastFocusItem = -1;
    public int lastItemCount;

    @Nullable
    public Function0<Unit> onInputChanged;

    @Nullable
    public Function1<? super Integer, Unit> onOptionCountChanged;

    @Nullable
    public final Function0<Unit> getOnInputChanged() {
        return this.onInputChanged;
    }

    public final void setOnInputChanged(@Nullable Function0<Unit> function0) {
        this.onInputChanged = function0;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnOptionCountChanged() {
        return this.onOptionCountChanged;
    }

    public final void setOnOptionCountChanged(@Nullable Function1<? super Integer, Unit> function1) {
        this.onOptionCountChanged = function1;
    }

    @NotNull
    public final List<String> getData() {
        return this.data;
    }

    public final void clearOptionFocus() {
        this.lastFocusItem = -1;
    }

    public final void setData(@NotNull List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        if (data.size() < 2) {
            int size = 2 - data.size();
            for (int i = 0; i < size; i++) {
                this.data.add("");
            }
        }
        notifyDataSetChanged();
    }

    public final void addOption() {
        this.data.add("");
        notifyItemInserted(this.data.size() - 1);
        if (this.data.size() <= 3) {
            notifyDataSetChanged();
        }
    }

    public final boolean validateData() {
        List<String> list = this.data;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ StringsKt__StringsJVMKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() >= 2;
    }

    /* JADX INFO: compiled from: VoteOptionAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\n \r*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/vote/VoteOptionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "position", "", "bind", "(I)V", "Landroid/view/View;", "itemView", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Landroid/widget/EditText;", "kotlin.jvm.PlatformType", "etOption", "Landroid/widget/EditText;", "Landroid/widget/LinearLayout;", "llDelete", "Landroid/widget/LinearLayout;", "<init>", "(Lcom/tmall/campus/community/vote/VoteOptionAdapter;Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final EditText etOption;

        @NotNull
        public final View itemView;
        public final LinearLayout llDelete;
        public final /* synthetic */ VoteOptionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull VoteOptionAdapter voteOptionAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = voteOptionAdapter;
            this.itemView = itemView;
            EditText editText = (EditText) itemView.findViewById(R$id.et_option);
            this.etOption = editText;
            this.llDelete = (LinearLayout) itemView.findViewById(R$id.ll_delete);
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(14)});
        }

        public final void bind(final int position) {
            this.etOption.setTag(Integer.valueOf(position));
            if (this.this$0.getItemCount() != this.this$0.lastItemCount) {
                Function1<Integer, Unit> onOptionCountChanged = this.this$0.getOnOptionCountChanged();
                if (onOptionCountChanged != null) {
                    onOptionCountChanged.invoke(Integer.valueOf(this.this$0.getItemCount()));
                }
                VoteOptionAdapter voteOptionAdapter = this.this$0;
                voteOptionAdapter.lastItemCount = voteOptionAdapter.getItemCount();
            }
            if (this.this$0.getItemCount() <= 2) {
                LinearLayout llDelete = this.llDelete;
                Intrinsics.checkNotNullExpressionValue(llDelete, "llDelete");
                ViewExtensionsKt.gone(llDelete);
            } else if (this.this$0.getItemCount() > 2) {
                LinearLayout llDelete2 = this.llDelete;
                Intrinsics.checkNotNullExpressionValue(llDelete2, "llDelete");
                ViewExtensionsKt.visible(llDelete2);
            }
            if (position == this.this$0.lastFocusItem) {
                this.etOption.requestFocus();
            }
            this.etOption.setHint(this.this$0.getOptionHint(position));
            if (Intrinsics.areEqual(this.etOption.getTag(), Integer.valueOf(position))) {
                this.etOption.setText(this.this$0.getData().get(position));
            }
            LinearLayout llDelete3 = this.llDelete;
            Intrinsics.checkNotNullExpressionValue(llDelete3, "llDelete");
            final VoteOptionAdapter voteOptionAdapter2 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(llDelete3, new Function0<Unit>() { // from class: com.tmall.campus.community.vote.VoteOptionAdapter$ViewHolder$bind$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    voteOptionAdapter2.onOptionDelete(position);
                }
            });
            EditText editText = this.etOption;
            final VoteOptionAdapter voteOptionAdapter3 = this.this$0;
            editText.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.vote.VoteOptionAdapter$ViewHolder$bind$2
                @Override // android.text.TextWatcher
                public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(@Nullable Editable s) {
                    String string;
                    int i = position;
                    Object tag = this.etOption.getTag();
                    if ((tag instanceof Integer) && i == ((Number) tag).intValue()) {
                        List<String> data = voteOptionAdapter3.getData();
                        int i2 = position;
                        if (s == null || (string = s.toString()) == null) {
                            string = "";
                        }
                        data.set(i2, string);
                        Function0<Unit> onInputChanged = voteOptionAdapter3.getOnInputChanged();
                        if (onInputChanged != null) {
                            onInputChanged.invoke();
                        }
                    }
                }
            });
            EditText editText2 = this.etOption;
            final VoteOptionAdapter voteOptionAdapter4 = this.this$0;
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tmall.campus.community.vote.VoteOptionAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    VoteOptionAdapter.ViewHolder.bind$lambda$0(position, voteOptionAdapter4, view, z);
                }
            });
        }

        public static final void bind$lambda$0(int i, VoteOptionAdapter this$0, View view, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (z && Intrinsics.areEqual(view.getTag(), Integer.valueOf(i))) {
                this$0.lastFocusItem = i;
            }
        }
    }

    public final void onOptionDelete(int position) {
        this.data.remove(position);
        notifyItemRemoved(position);
        notifyDataSetChanged();
    }

    public final String getOptionHint(int position) {
        String str;
        if (position == 0) {
            str = "一";
        } else if (position == 1) {
            str = "二";
        } else if (position == 2) {
            str = "三";
        } else if (position == 3) {
            str = "四";
        } else {
            str = "五";
        }
        return Resource.getString(R$string.vote_option_hint, str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_vote_option, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.bind(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
