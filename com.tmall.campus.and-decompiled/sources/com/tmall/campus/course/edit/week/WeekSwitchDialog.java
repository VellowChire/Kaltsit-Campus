package com.tmall.campus.course.edit.week;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$style;
import com.tmall.campus.course.edit.week.WeekRangeAdapter;
import com.tmall.campus.course.semester.settings.SemesterSettingsActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeekSwitchDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0002:;B\u001f\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u0010\u001e\u001a\u00020\u0012\u0012\u0006\u0010 \u001a\u00020\u0012¢\u0006\u0004\b8\u00109J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010*\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001fR\u0016\u00103\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001fR\u0018\u00104\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekSwitchDialog;", "Landroid/app/Dialog;", "Landroid/view/View$OnClickListener;", "Lcom/tmall/campus/course/edit/week/WeekSwitchDialog$OnItemClickListener;", "listener", "", "setOnItemClickListener", "(Lcom/tmall/campus/course/edit/week/WeekSwitchDialog$OnItemClickListener;)V", "Landroid/view/View;", "view", AtomString.ATOM_EXT_onClick, "(Landroid/view/View;)V", "initDialog", "()V", WeexContainerFragment.KEY_INIT_DATA, "setupRecyclerView", "setupClickListeners", "setInitialSelection", "", "position", "onWeekSelected", "(I)V", "", "isUserAction", "setSelectedWeek", "(IZ)V", "newPosition", "updateSelectionState", "notifyItemChanges", "setAsCurrentWeek", "initialWeek", "I", "currentWeek", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "Lkotlin/Lazy;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "confirmButton$delegate", "getConfirmButton", "()Landroid/view/View;", "confirmButton", "", "Lcom/tmall/campus/course/edit/week/WeekRangeNoBean;", "dataList", "Ljava/util/List;", "Lcom/tmall/campus/course/edit/week/WeekRangeAdapter;", "adapter", "Lcom/tmall/campus/course/edit/week/WeekRangeAdapter;", "selectedWeekNum", "lastSelectedPosition", "itemClickListener", "Lcom/tmall/campus/course/edit/week/WeekSwitchDialog$OnItemClickListener;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "<init>", "(Landroid/content/Context;II)V", "Companion", "OnItemClickListener", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWeekSwitchDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekSwitchDialog.kt\ncom/tmall/campus/course/edit/week/WeekSwitchDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1549#2:186\n1620#2,3:187\n*S KotlinDebug\n*F\n+ 1 WeekSwitchDialog.kt\ncom/tmall/campus/course/edit/week/WeekSwitchDialog\n*L\n76#1:186\n76#1:187,3\n*E\n"})
public final class WeekSwitchDialog extends Dialog implements View.OnClickListener {
    public WeekRangeAdapter adapter;

    /* JADX INFO: renamed from: confirmButton$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy confirmButton;
    public final int currentWeek;

    @NotNull
    public final List<WeekRangeNoBean> dataList;
    public final int initialWeek;

    @Nullable
    public OnItemClickListener itemClickListener;
    public int lastSelectedPosition;

    /* JADX INFO: renamed from: recyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy recyclerView;
    public int selectedWeekNum;

    /* JADX INFO: compiled from: WeekSwitchDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekSwitchDialog$OnItemClickListener;", "", AtomString.ATOM_EXT_onClick, "", "weekNum", "", "isConfirmed", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnItemClickListener {
        void onClick(int weekNum, boolean isConfirmed);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekSwitchDialog(@NotNull Context context, int i, int i2) {
        super(context, R$style.BottomSheetDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        this.initialWeek = i;
        this.currentWeek = i2;
        this.recyclerView = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.course.edit.week.WeekSwitchDialog$recyclerView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final RecyclerView invoke() {
                return (RecyclerView) this.this$0.findViewById(R$id.rv_week_number);
            }
        });
        this.confirmButton = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.course.edit.week.WeekSwitchDialog$confirmButton$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return this.this$0.findViewById(R$id.tv_confirm);
            }
        });
        this.dataList = new ArrayList();
        this.lastSelectedPosition = -1;
        initDialog();
        initData();
        setupRecyclerView();
        setupClickListeners();
        setInitialSelection();
    }

    public final RecyclerView getRecyclerView() {
        Object value = this.recyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @NotNull
    public final View getConfirmButton() {
        Object value = this.confirmButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final void setOnItemClickListener(@Nullable OnItemClickListener listener) {
        this.itemClickListener = listener;
    }

    public final void initDialog() {
        setContentView(R$layout.dialog_choose_week);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setWindowAnimations(R$style.BottomDialogAnimation);
        }
    }

    public final void initData() {
        this.dataList.clear();
        List<WeekRangeNoBean> list = this.dataList;
        IntRange intRange = new IntRange(1, 25);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            arrayList.add(new WeekRangeNoBean(iNextInt, iNextInt == this.currentWeek, false, 4, null));
        }
        list.addAll(arrayList);
    }

    public final void setupRecyclerView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.adapter = new WeekRangeAdapter(context, this.dataList);
        RecyclerView recyclerView = getRecyclerView();
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 5));
        WeekRangeAdapter weekRangeAdapter = this.adapter;
        if (weekRangeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            weekRangeAdapter = null;
        }
        recyclerView.setAdapter(weekRangeAdapter);
    }

    public final void setupClickListeners() {
        getConfirmButton().setOnClickListener(this);
        WeekRangeAdapter weekRangeAdapter = this.adapter;
        if (weekRangeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            weekRangeAdapter = null;
        }
        weekRangeAdapter.setOnItemSelectListener(new WeekRangeAdapter.OnItemSelectListener() { // from class: com.tmall.campus.course.edit.week.WeekSwitchDialog.setupClickListeners.1
            @Override // com.tmall.campus.course.edit.week.WeekRangeAdapter.OnItemSelectListener
            public void onItemSelect(int position) {
                WeekSwitchDialog.this.onWeekSelected(position);
            }
        });
    }

    public final void setInitialSelection() {
        int i = this.initialWeek;
        if (1 <= i && i < 26) {
            setSelectedWeek(i - 1, false);
        } else {
            this.selectedWeekNum = -1;
            this.lastSelectedPosition = -1;
        }
    }

    public final void onWeekSelected(int position) {
        setSelectedWeek(position, true);
        dismiss();
    }

    public final void setSelectedWeek(int position, boolean isUserAction) {
        OnItemClickListener onItemClickListener;
        if (position < 0 || position >= this.dataList.size() || position == this.lastSelectedPosition) {
            return;
        }
        this.selectedWeekNum = position;
        updateSelectionState(position);
        notifyItemChanges(position);
        if (isUserAction && (onItemClickListener = this.itemClickListener) != null) {
            onItemClickListener.onClick(this.selectedWeekNum + 1, false);
        }
        this.lastSelectedPosition = position;
    }

    public final void updateSelectionState(int newPosition) {
        int i = this.lastSelectedPosition;
        if (i != -1 && i < this.dataList.size()) {
            this.dataList.get(this.lastSelectedPosition).setSelect(false);
        }
        this.dataList.get(newPosition).setSelect(true);
    }

    public final void notifyItemChanges(int newPosition) {
        int i = this.lastSelectedPosition;
        WeekRangeAdapter weekRangeAdapter = null;
        if (i != -1 && i < this.dataList.size()) {
            WeekRangeAdapter weekRangeAdapter2 = this.adapter;
            if (weekRangeAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                weekRangeAdapter2 = null;
            }
            weekRangeAdapter2.notifyItemChanged(this.lastSelectedPosition);
        }
        WeekRangeAdapter weekRangeAdapter3 = this.adapter;
        if (weekRangeAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            weekRangeAdapter = weekRangeAdapter3;
        }
        weekRangeAdapter.notifyItemChanged(newPosition);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R$id.tv_confirm) {
            setAsCurrentWeek();
        }
    }

    public final void setAsCurrentWeek() {
        getContext().startActivity(new Intent(getContext(), (Class<?>) SemesterSettingsActivity.class));
        dismiss();
    }
}
