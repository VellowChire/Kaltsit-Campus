package com.tmall.campus.course.edit.week;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$drawable;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$style;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.base.utils.CourseUtils;
import com.tmall.campus.course.edit.week.WeekRangeAdapter;
import com.tmall.campus.course.home.CourseInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeekRangeChooseDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u0003345B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010\tJ\u0010\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u000eH\u0002J\b\u0010+\u001a\u00020\u001cH\u0002J\b\u0010,\u001a\u00020\u001cH\u0002J\u0010\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020\u001cH\u0002J\b\u00101\u001a\u00020\u001cH\u0002J\b\u00102\u001a\u00020\u001cH\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekRangeChooseDialog;", "Landroid/app/Dialog;", "Landroid/view/View$OnClickListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "courseInfo", "Lcom/tmall/campus/course/home/CourseInfo;", "(Landroid/content/Context;Lcom/tmall/campus/course/home/CourseInfo;)V", "clickListener", "Lcom/tmall/campus/course/edit/week/WeekRangeChooseDialog$OnItemClickListener;", "doubleWeekImage", "Landroid/widget/ImageView;", "selectAllImage", "selectedType", "Lcom/tmall/campus/course/edit/week/WeekRangeChooseDialog$SelectionType;", "singleWeekImage", "weekNumberRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "weekRangeAdapter", "Lcom/tmall/campus/course/edit/week/WeekRangeAdapter;", "weekRangeNoBeans", "", "Lcom/tmall/campus/course/edit/week/WeekRangeNoBean;", "getSelectedWeeksList", "", "", "getSelectedWeeksString", "handleConfirmClick", "", "handleDoubleWeekClick", "handleSelectAllClick", "handleSingleWeekClick", "initializeData", "initializeDialog", "initializeViews", "loadInitialWeeks", AtomString.ATOM_EXT_onClick, "view", "Landroid/view/View;", "setOnItemClickListener", "listener", "setSelectionType", "type", "setupClickListeners", "setupRecyclerView", "toggleWeekSelection", "position", "", "updateSelectionImages", "updateSelectionTypeBasedOnWeeks", "updateWeekSelections", "Companion", "OnItemClickListener", "SelectionType", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWeekRangeChooseDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekRangeChooseDialog.kt\ncom/tmall/campus/course/edit/week/WeekRangeChooseDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1864#2,2:315\n1866#2:318\n1864#2,3:319\n766#2:322\n857#2,2:323\n766#2:325\n857#2,2:326\n1549#2:328\n1620#2,3:329\n1#3:317\n*S KotlinDebug\n*F\n+ 1 WeekRangeChooseDialog.kt\ncom/tmall/campus/course/edit/week/WeekRangeChooseDialog\n*L\n163#1:315,2\n163#1:318\n205#1:319,3\n238#1:322\n238#1:323,2\n247#1:325\n247#1:326,2\n248#1:328\n248#1:329,3\n*E\n"})
public final class WeekRangeChooseDialog extends Dialog implements View.OnClickListener {

    @Nullable
    public OnItemClickListener clickListener;

    @Nullable
    public final CourseInfo courseInfo;
    public ImageView doubleWeekImage;
    public ImageView selectAllImage;

    @NotNull
    public SelectionType selectedType;
    public ImageView singleWeekImage;
    public RecyclerView weekNumberRecycler;
    public WeekRangeAdapter weekRangeAdapter;

    @NotNull
    public final List<WeekRangeNoBean> weekRangeNoBeans;

    /* JADX INFO: compiled from: WeekRangeChooseDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H&¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekRangeChooseDialog$OnItemClickListener;", "", AtomString.ATOM_EXT_onClick, "", "weekString", "", "weekList", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnItemClickListener {
        void onClick(@Nullable String weekString, @Nullable List<String> weekList);
    }

    /* JADX INFO: compiled from: WeekRangeChooseDialog.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelectionType.values().length];
            try {
                iArr[SelectionType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectionType.SINGLE_WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectionType.DOUBLE_WEEK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelectionType.ALL_WEEKS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"MissingInflatedId"})
    public WeekRangeChooseDialog(@NotNull Context context, @Nullable CourseInfo courseInfo) {
        super(context, R$style.BottomSheetDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        this.courseInfo = courseInfo;
        this.weekRangeNoBeans = new ArrayList();
        this.selectedType = SelectionType.NONE;
        initializeDialog();
        initializeViews();
        initializeData();
        setupRecyclerView();
        setupClickListeners();
        loadInitialWeeks();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: WeekRangeChooseDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/course/edit/week/WeekRangeChooseDialog$SelectionType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NONE", "SINGLE_WEEK", "DOUBLE_WEEK", "ALL_WEEKS", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class SelectionType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SelectionType[] $VALUES;
        private final int value;
        public static final SelectionType NONE = new SelectionType("NONE", 0, 0);
        public static final SelectionType SINGLE_WEEK = new SelectionType("SINGLE_WEEK", 1, 1);
        public static final SelectionType DOUBLE_WEEK = new SelectionType("DOUBLE_WEEK", 2, 2);
        public static final SelectionType ALL_WEEKS = new SelectionType("ALL_WEEKS", 3, 3);

        private static final /* synthetic */ SelectionType[] $values() {
            return new SelectionType[]{NONE, SINGLE_WEEK, DOUBLE_WEEK, ALL_WEEKS};
        }

        @NotNull
        public static EnumEntries<SelectionType> getEntries() {
            return $ENTRIES;
        }

        public static SelectionType valueOf(String str) {
            return (SelectionType) Enum.valueOf(SelectionType.class, str);
        }

        public static SelectionType[] values() {
            return (SelectionType[]) $VALUES.clone();
        }

        private SelectionType(String str, int i, int i2) {
            this.value = i2;
        }

        public final int getValue() {
            return this.value;
        }

        static {
            SelectionType[] selectionTypeArr$values = $values();
            $VALUES = selectionTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(selectionTypeArr$values);
        }
    }

    public final void setOnItemClickListener(@Nullable OnItemClickListener listener) {
        this.clickListener = listener;
    }

    public final void initializeDialog() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setContentView(R$layout.dialog_week_range);
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window2.setAttributes(attributes);
        }
    }

    public final void initializeViews() {
        View viewFindViewById = findViewById(R$id.iv_single_week);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.singleWeekImage = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_double_week);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.doubleWeekImage = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.iv_select_all);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.selectAllImage = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.rv_week_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.weekNumberRecycler = (RecyclerView) viewFindViewById4;
    }

    public final void initializeData() {
        this.selectedType = SelectionType.SINGLE_WEEK;
        int i = 0;
        while (i < 25) {
            i++;
            this.weekRangeNoBeans.add(new WeekRangeNoBean(i, false, false));
        }
    }

    public final void setupRecyclerView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.weekRangeAdapter = new WeekRangeAdapter(context, this.weekRangeNoBeans);
        RecyclerView recyclerView = this.weekNumberRecycler;
        WeekRangeAdapter weekRangeAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekNumberRecycler");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 5));
        WeekRangeAdapter weekRangeAdapter2 = this.weekRangeAdapter;
        if (weekRangeAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekRangeAdapter");
            weekRangeAdapter2 = null;
        }
        recyclerView.setAdapter(weekRangeAdapter2);
        WeekRangeAdapter weekRangeAdapter3 = this.weekRangeAdapter;
        if (weekRangeAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekRangeAdapter");
        } else {
            weekRangeAdapter = weekRangeAdapter3;
        }
        weekRangeAdapter.setOnItemSelectListener(new WeekRangeAdapter.OnItemSelectListener() { // from class: com.tmall.campus.course.edit.week.WeekRangeChooseDialog.setupRecyclerView.2
            @Override // com.tmall.campus.course.edit.week.WeekRangeAdapter.OnItemSelectListener
            public void onItemSelect(int position) {
                WeekRangeChooseDialog.this.toggleWeekSelection(position);
            }
        });
    }

    public final void setupClickListeners() {
        findViewById(R$id.ll_single_week).setOnClickListener(this);
        findViewById(R$id.ll_double_week).setOnClickListener(this);
        findViewById(R$id.ll_select_all).setOnClickListener(this);
        findViewById(R$id.tv_cancel).setOnClickListener(this);
        findViewById(R$id.tv_confirm).setOnClickListener(this);
    }

    public final void toggleWeekSelection(int position) {
        this.weekRangeNoBeans.get(position).setSelect(!this.weekRangeNoBeans.get(position).isSelect());
        WeekRangeAdapter weekRangeAdapter = this.weekRangeAdapter;
        if (weekRangeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekRangeAdapter");
            weekRangeAdapter = null;
        }
        weekRangeAdapter.notifyItemChanged(position);
        updateSelectionTypeBasedOnWeeks();
    }

    public final void loadInitialWeeks() {
        CourseInfo courseInfo = this.courseInfo;
        if (courseInfo != null) {
            int[] weekArray = courseInfo.getWeekArray();
            int i = 0;
            for (Object obj : this.weekRangeNoBeans) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                WeekRangeNoBean weekRangeNoBean = (WeekRangeNoBean) obj;
                if (i2 <= 25) {
                    weekRangeNoBean.setSelect(ArraysKt___ArraysKt.contains(weekArray, i2));
                }
                i = i2;
            }
            WeekRangeAdapter weekRangeAdapter = this.weekRangeAdapter;
            if (weekRangeAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("weekRangeAdapter");
                weekRangeAdapter = null;
            }
            weekRangeAdapter.notifyDataSetChanged();
            updateSelectionTypeBasedOnWeeks();
        }
    }

    public final void setSelectionType(SelectionType type) {
        this.selectedType = type;
        updateSelectionImages();
        updateWeekSelections();
    }

    public final void updateSelectionImages() {
        int i = R$drawable.icon_has_select;
        int i2 = R$drawable.icon_not_select;
        ImageView imageView = this.singleWeekImage;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleWeekImage");
            imageView = null;
        }
        imageView.setImageResource(this.selectedType == SelectionType.SINGLE_WEEK ? i : i2);
        ImageView imageView3 = this.doubleWeekImage;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doubleWeekImage");
            imageView3 = null;
        }
        imageView3.setImageResource(this.selectedType == SelectionType.DOUBLE_WEEK ? i : i2);
        ImageView imageView4 = this.selectAllImage;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAllImage");
        } else {
            imageView2 = imageView4;
        }
        if (this.selectedType != SelectionType.ALL_WEEKS) {
            i = i2;
        }
        imageView2.setImageResource(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateWeekSelections() {
        int i = 0;
        for (Object obj : this.weekRangeNoBeans) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            WeekRangeNoBean weekRangeNoBean = (WeekRangeNoBean) obj;
            int i3 = WhenMappings.$EnumSwitchMapping$0[this.selectedType.ordinal()];
            boolean z = true;
            if (i3 == 1) {
                z = false;
            } else if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (i % 2 == 1) {
                }
            } else if (i % 2 == 0) {
            }
            weekRangeNoBean.setSelect(z);
            i = i2;
        }
        WeekRangeAdapter weekRangeAdapter = this.weekRangeAdapter;
        if (weekRangeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekRangeAdapter");
            weekRangeAdapter = null;
        }
        weekRangeAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateSelectionTypeBasedOnWeeks() {
        SelectionType selectionType;
        String weeks = CourseUtils.getWeeks(getSelectedWeeksString());
        if (weeks == null) {
            selectionType = SelectionType.NONE;
        } else {
            int iHashCode = weeks.hashCode();
            if (iHashCode != -1280175509) {
                if (iHashCode != -1280061150) {
                    if (iHashCode == 837921597 && weeks.equals("第1-25周")) {
                        selectionType = SelectionType.ALL_WEEKS;
                    }
                } else if (weeks.equals("第1-25周（双周）")) {
                    selectionType = SelectionType.DOUBLE_WEEK;
                }
            } else if (weeks.equals("第1-25周（单周）")) {
                selectionType = SelectionType.SINGLE_WEEK;
            }
        }
        this.selectedType = selectionType;
        updateSelectionImages();
    }

    public final String getSelectedWeeksString() {
        List<WeekRangeNoBean> list = this.weekRangeNoBeans;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((WeekRangeNoBean) obj).isSelect()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, TextNode.PADDING_TEXT, null, null, 0, null, new Function1<WeekRangeNoBean, CharSequence>() { // from class: com.tmall.campus.course.edit.week.WeekRangeChooseDialog.getSelectedWeeksString.2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull WeekRangeNoBean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return String.valueOf(it.number);
            }
        }, 30, null);
    }

    public final List<String> getSelectedWeeksList() {
        List<WeekRangeNoBean> list = this.weekRangeNoBeans;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((WeekRangeNoBean) obj).isSelect()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(String.valueOf(((WeekRangeNoBean) it.next()).number));
        }
        return arrayList2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.ll_single_week) {
            handleSingleWeekClick();
            return;
        }
        if (id == R$id.ll_double_week) {
            handleDoubleWeekClick();
            return;
        }
        if (id == R$id.ll_select_all) {
            handleSelectAllClick();
        } else if (id == R$id.tv_cancel) {
            dismiss();
        } else if (id == R$id.tv_confirm) {
            handleConfirmClick();
        }
    }

    public final void handleSingleWeekClick() {
        SelectionType selectionType = this.selectedType;
        SelectionType selectionType2 = SelectionType.SINGLE_WEEK;
        if (selectionType == selectionType2) {
            selectionType2 = SelectionType.NONE;
        }
        setSelectionType(selectionType2);
    }

    public final void handleDoubleWeekClick() {
        SelectionType selectionType = this.selectedType;
        SelectionType selectionType2 = SelectionType.DOUBLE_WEEK;
        if (selectionType == selectionType2) {
            selectionType2 = SelectionType.NONE;
        }
        setSelectionType(selectionType2);
    }

    public final void handleSelectAllClick() {
        SelectionType selectionType = this.selectedType;
        SelectionType selectionType2 = SelectionType.ALL_WEEKS;
        if (selectionType == selectionType2) {
            selectionType2 = SelectionType.NONE;
        }
        setSelectionType(selectionType2);
    }

    public final void handleConfirmClick() {
        String selectedWeeksString = getSelectedWeeksString();
        if (selectedWeeksString.length() > 0) {
            List<String> selectedWeeksList = getSelectedWeeksList();
            OnItemClickListener onItemClickListener = this.clickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onClick(selectedWeeksString, selectedWeeksList);
            }
            dismiss();
            return;
        }
        CourseToast.showToast("请选择周数");
    }
}
