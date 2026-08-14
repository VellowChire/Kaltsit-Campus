package com.tmall.campus.course.detail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.course.base.utils.CourseUtils;
import com.tmall.campus.course.detail.TimePeriodAdapter;
import com.tmall.campus.course.edit.section.SectionChooseDialog;
import com.tmall.campus.course.edit.week.WeekRangeChooseDialog;
import com.tmall.campus.course.home.CourseInfo;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimePeriodAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002./B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ$\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e0\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\u001e\u0010\u001a\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016J\u001a\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010#\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010\fJ\u001c\u0010%\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010&\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u0014\u0010(\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u0000H\u0002J\u001c\u0010)\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010*\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010+\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010,\u001a\u00020\u000e2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, m86443d2 = {"Lcom/tmall/campus/course/detail/TimePeriodAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/course/detail/TimePeriodAdapter$CourseTimeHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "courseList", "", "Lcom/tmall/campus/course/home/CourseInfo;", "(Landroid/content/Context;Ljava/util/List;)V", "inflater", "Landroid/view/LayoutInflater;", "itemClickListener", "Lcom/tmall/campus/course/detail/TimePeriodAdapter$OnItemClickListener;", "bindCourseData", "", "holder", "courseData", "position", "", "createTextWatcher", "Landroid/text/TextWatcher;", "onTextChanged", "Lkotlin/Function1;", "", "ensureValidCourseData", "getItemCount", "onBindViewHolder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setEditTextWithCursorPosition", "editText", "Landroid/widget/EditText;", "newText", "setOnItemClickListener", "listener", "setupClickListeners", "setupFocusListener", "textWatcher", "setupRemoveButtonVisibility", "setupTextWatchers", "showCourseScheduleSelector", "showWeekPeriodSelector", "updateCourseList", "newList", "CourseTimeHolder", "OnItemClickListener", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TimePeriodAdapter extends RecyclerView.Adapter<CourseTimeHolder> {

    @NotNull
    public final Context context;

    @NotNull
    public List<CourseInfo> courseList;

    @NotNull
    public final LayoutInflater inflater;

    @Nullable
    public OnItemClickListener itemClickListener;

    /* JADX INFO: compiled from: TimePeriodAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\u000f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/course/detail/TimePeriodAdapter$OnItemClickListener;", "", "addressChange", "", "string", "", "position", "", "courseScheduleChange", "dayOfWeek", "startLesson", "endLesson", "nameChange", "onRemoveClick", "teacherChange", "weeksChange", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnItemClickListener {
        void addressChange(@Nullable String string, int position);

        void courseScheduleChange(int dayOfWeek, int startLesson, int endLesson, int position);

        void nameChange(@Nullable String string, int position);

        void onRemoveClick(int position);

        void teacherChange(@Nullable String string, int position);

        void weeksChange(@Nullable String string, int position);
    }

    public TimePeriodAdapter(@NotNull Context context, @NotNull List<CourseInfo> courseList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(courseList, "courseList");
        this.context = context;
        this.courseList = courseList;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    public final void setOnItemClickListener(@Nullable OnItemClickListener listener) {
        this.itemClickListener = listener;
    }

    public final void updateCourseList(@Nullable List<CourseInfo> newList) {
        if (newList == null) {
            newList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.courseList = newList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public CourseTimeHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = this.inflater.inflate(R$layout.item_course_time, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new CourseTimeHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull CourseTimeHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        bindCourseData(holder, this.courseList.get(position), position);
        setupClickListeners(holder, position);
        setupTextWatchers(holder, position);
        setupRemoveButtonVisibility(holder);
    }

    public final void bindCourseData(CourseTimeHolder holder, CourseInfo courseData, int position) {
        holder.getTimeSlotTitle().setText(this.context.getString(R$string.time_slot_prefix) + (position + 1));
        if (getItemCount() > 1) {
            ViewExtensionsKt.visible(holder.getTimeSlotTitle());
            ViewExtensionsKt.visible(holder.getRemoveTimeSlotLayout());
            holder.getTimeSlotContainer().setBackgroundResource(R$drawable.bg_f8f8f8_8);
        } else {
            ViewExtensionsKt.visible(holder.getCourseNameContainer());
            ViewExtensionsKt.gone(holder.getTimeSlotTitle());
            ViewExtensionsKt.gone(holder.getRemoveTimeSlotLayout());
            holder.getTimeSlotContainer().setBackground(null);
        }
        if (position > 0) {
            ViewExtensionsKt.gone(holder.getCourseNameContainer());
        }
        courseData.setWeeks(ArraysKt___ArraysKt.joinToString$default(courseData.getWeekArray(), (CharSequence) TextNode.PADDING_TEXT, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        holder.getWeeksDisplay().setText(CourseUtils.getWeeks(courseData.getWeeks()));
        ensureValidCourseData(courseData);
        String str = "星期" + CourseUtils.getWeekWithNum(courseData.getDayOfWeek());
        if (courseData.getSectionStart() == 0 || courseData.getSectionEnd() == 0) {
            holder.getLessonCountDisplay().setText("");
        } else {
            holder.getLessonCountDisplay().setText(str + ' ' + this.context.getString(R$string.section_prefix) + courseData.getSectionStart() + this.context.getString(R$string.section_suffix) + this.context.getString(R$string.section_range_separator) + this.context.getString(R$string.section_prefix) + courseData.getSectionEnd() + this.context.getString(R$string.section_suffix));
        }
        setEditTextWithCursorPosition(holder.getCourseNameInput(), courseData.getName());
        setEditTextWithCursorPosition(holder.getTeacherInput(), courseData.getTeacher());
        setEditTextWithCursorPosition(holder.getClassroomInput(), courseData.getClassroom());
    }

    public final void ensureValidCourseData(CourseInfo courseData) {
        if (courseData.getDayOfWeek() == 0) {
            courseData.setDayOfWeek(1);
        }
    }

    public final void setupClickListeners(final CourseTimeHolder holder, final int position) {
        holder.getCoursePeriodLayout().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimePeriodAdapter.setupClickListeners$lambda$0(this.f$0, holder, position, view);
            }
        });
        holder.getCourseScheduleLayout().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimePeriodAdapter.setupClickListeners$lambda$1(this.f$0, holder, position, view);
            }
        });
        holder.getRemoveTimeSlotButton().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimePeriodAdapter.setupClickListeners$lambda$2(this.f$0, position, view);
            }
        });
    }

    public static final void setupClickListeners$lambda$0(TimePeriodAdapter this$0, CourseTimeHolder holder, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        this$0.showWeekPeriodSelector(holder, i);
    }

    public static final void setupClickListeners$lambda$1(TimePeriodAdapter this$0, CourseTimeHolder holder, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        this$0.showCourseScheduleSelector(holder, i);
    }

    public static final void setupClickListeners$lambda$2(TimePeriodAdapter this$0, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnItemClickListener onItemClickListener = this$0.itemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onRemoveClick(i);
        }
    }

    public final void setupTextWatchers(CourseTimeHolder holder, final int position) {
        TextWatcher textWatcherCreateTextWatcher = createTextWatcher(new Function1<String, Unit>() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter$setupTextWatchers$nameWatcher$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                TimePeriodAdapter.OnItemClickListener onItemClickListener = this.this$0.itemClickListener;
                if (onItemClickListener != null) {
                    onItemClickListener.nameChange(text, position);
                }
            }
        });
        TextWatcher textWatcherCreateTextWatcher2 = createTextWatcher(new Function1<String, Unit>() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter$setupTextWatchers$addressWatcher$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                TimePeriodAdapter.OnItemClickListener onItemClickListener = this.this$0.itemClickListener;
                if (onItemClickListener != null) {
                    onItemClickListener.addressChange(text, position);
                }
            }
        });
        TextWatcher textWatcherCreateTextWatcher3 = createTextWatcher(new Function1<String, Unit>() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter$setupTextWatchers$teacherWatcher$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                TimePeriodAdapter.OnItemClickListener onItemClickListener = this.this$0.itemClickListener;
                if (onItemClickListener != null) {
                    onItemClickListener.teacherChange(text, position);
                }
            }
        });
        setupFocusListener(holder.getCourseNameInput(), textWatcherCreateTextWatcher);
        setupFocusListener(holder.getClassroomInput(), textWatcherCreateTextWatcher2);
        setupFocusListener(holder.getTeacherInput(), textWatcherCreateTextWatcher3);
    }

    public final TextWatcher createTextWatcher(final Function1<? super String, Unit> onTextChanged) {
        return new TextWatcher() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter.createTextWatcher.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                String string;
                if (editable == null || (string = editable.toString()) == null) {
                    return;
                }
                onTextChanged.invoke(string);
            }
        };
    }

    public final void setupFocusListener(final EditText editText, final TextWatcher textWatcher) {
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                TimePeriodAdapter.setupFocusListener$lambda$3(editText, textWatcher, view, z);
            }
        });
    }

    public static final void setupFocusListener$lambda$3(EditText editText, TextWatcher textWatcher, View view, boolean z) {
        Intrinsics.checkNotNullParameter(editText, "$editText");
        Intrinsics.checkNotNullParameter(textWatcher, "$textWatcher");
        if (z) {
            editText.addTextChangedListener(textWatcher);
        } else {
            editText.removeTextChangedListener(textWatcher);
        }
    }

    public final void setupRemoveButtonVisibility(CourseTimeHolder holder) {
        holder.getRemoveTimeSlotLayout().setVisibility(this.courseList.size() <= 1 ? 8 : 0);
    }

    public final void showWeekPeriodSelector(final CourseTimeHolder holder, final int position) {
        WeekRangeChooseDialog weekRangeChooseDialog = new WeekRangeChooseDialog(this.context, this.courseList.get(position));
        weekRangeChooseDialog.setOnItemClickListener(new WeekRangeChooseDialog.OnItemClickListener() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter.showWeekPeriodSelector.1
            @Override // com.tmall.campus.course.edit.week.WeekRangeChooseDialog.OnItemClickListener
            public void onClick(@Nullable String weekString, @Nullable List<String> weekList) {
                holder.getWeeksDisplay().setText(CourseUtils.getWeeks(weekString));
                OnItemClickListener onItemClickListener = this.itemClickListener;
                if (onItemClickListener != null) {
                    onItemClickListener.weeksChange(weekString, position);
                }
            }
        });
        weekRangeChooseDialog.show();
    }

    public final void showCourseScheduleSelector(final CourseTimeHolder holder, final int position) {
        CourseInfo courseInfo = this.courseList.get(position);
        int dayOfWeek = courseInfo.getDayOfWeek() - 1;
        final int sectionStart = courseInfo.getSectionStart() - 1;
        final int sectionEnd = courseInfo.getSectionEnd() - 1;
        SectionChooseDialog sectionChooseDialog = new SectionChooseDialog(this.context, dayOfWeek, sectionStart, sectionEnd);
        sectionChooseDialog.setOnItemClickListener(new SectionChooseDialog.OnItemClickListener() { // from class: com.tmall.campus.course.detail.TimePeriodAdapter.showCourseScheduleSelector.1
            @Override // com.tmall.campus.course.edit.section.SectionChooseDialog.OnItemClickListener
            public void onItemClick(@NotNull String weekText, @NotNull String startSectionText, @NotNull String endSectionText, int weekIndex, int startSectionIndex, int endSectionIndex) {
                Intrinsics.checkNotNullParameter(weekText, "weekText");
                Intrinsics.checkNotNullParameter(startSectionText, "startSectionText");
                Intrinsics.checkNotNullParameter(endSectionText, "endSectionText");
                if (sectionEnd - sectionStart < 0) {
                    String string = this.context.getString(R$string.end_time_error);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    CourseToast.showToast(string);
                    return;
                }
                holder.getLessonCountDisplay().setText(weekText + startSectionText + '-' + endSectionText);
                OnItemClickListener onItemClickListener = this.itemClickListener;
                if (onItemClickListener != null) {
                    onItemClickListener.courseScheduleChange(weekIndex + 1, startSectionIndex + 1, endSectionIndex + 1, position);
                }
            }
        });
        sectionChooseDialog.show();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.courseList.size();
    }

    public final void setEditTextWithCursorPosition(EditText editText, String newText) {
        String string = editText.getText().toString();
        if (newText == null) {
            newText = "";
        }
        if (Intrinsics.areEqual(string, newText)) {
            return;
        }
        int selectionStart = editText.getSelectionStart();
        editText.setText(newText);
        int iMin = Math.min(selectionStart, newText.length());
        if (iMin < 0 || iMin > newText.length()) {
            return;
        }
        editText.setSelection(iMin);
    }

    /* JADX INFO: compiled from: TimePeriodAdapter.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0011\u0010\u001f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\fR\u0011\u0010!\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0011\u0010#\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/course/detail/TimePeriodAdapter$CourseTimeHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/course/detail/TimePeriodAdapter;Landroid/view/View;)V", "classroomInput", "Landroid/widget/EditText;", "getClassroomInput", "()Landroid/widget/EditText;", "courseNameContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getCourseNameContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "courseNameInput", "getCourseNameInput", "coursePeriodLayout", "getCoursePeriodLayout", "courseScheduleLayout", "getCourseScheduleLayout", "lessonCountDisplay", "Landroid/widget/TextView;", "getLessonCountDisplay", "()Landroid/widget/TextView;", "removeTimeSlotButton", "Landroid/widget/LinearLayout;", "getRemoveTimeSlotButton", "()Landroid/widget/LinearLayout;", "removeTimeSlotLayout", "getRemoveTimeSlotLayout", "teacherInput", "getTeacherInput", "timeSlotContainer", "getTimeSlotContainer", "timeSlotTitle", "getTimeSlotTitle", "weeksDisplay", "getWeeksDisplay", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class CourseTimeHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final EditText classroomInput;

        @NotNull
        public final ConstraintLayout courseNameContainer;

        @NotNull
        public final EditText courseNameInput;

        @NotNull
        public final ConstraintLayout coursePeriodLayout;

        @NotNull
        public final ConstraintLayout courseScheduleLayout;

        @NotNull
        public final TextView lessonCountDisplay;

        @NotNull
        public final LinearLayout removeTimeSlotButton;

        @NotNull
        public final LinearLayout removeTimeSlotLayout;

        @NotNull
        public final EditText teacherInput;
        public final /* synthetic */ TimePeriodAdapter this$0;

        @NotNull
        public final ConstraintLayout timeSlotContainer;

        @NotNull
        public final TextView timeSlotTitle;

        @NotNull
        public final TextView weeksDisplay;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CourseTimeHolder(@NotNull TimePeriodAdapter timePeriodAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = timePeriodAdapter;
            View viewFindViewById = itemView.findViewById(R$id.cl_course_name_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.courseNameContainer = (ConstraintLayout) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.cl_course_period);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.coursePeriodLayout = (ConstraintLayout) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.cl_course_schedule);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.courseScheduleLayout = (ConstraintLayout) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.ll_remove_time_slot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.removeTimeSlotButton = (LinearLayout) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.ll_remove_time_slot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.removeTimeSlotLayout = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.et_course_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.courseNameInput = (EditText) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.et_course_location);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.classroomInput = (EditText) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R$id.et_course_teacher);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.teacherInput = (EditText) viewFindViewById8;
            View viewFindViewById9 = itemView.findViewById(R$id.tv_lesson_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.lessonCountDisplay = (TextView) viewFindViewById9;
            View viewFindViewById10 = itemView.findViewById(R$id.tv_course_weeks);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.weeksDisplay = (TextView) viewFindViewById10;
            View viewFindViewById11 = itemView.findViewById(R$id.tv_time_slot_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.timeSlotTitle = (TextView) viewFindViewById11;
            View viewFindViewById12 = itemView.findViewById(R$id.cl_time_slot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.timeSlotContainer = (ConstraintLayout) viewFindViewById12;
        }

        @NotNull
        public final ConstraintLayout getCourseNameContainer() {
            return this.courseNameContainer;
        }

        @NotNull
        public final ConstraintLayout getCoursePeriodLayout() {
            return this.coursePeriodLayout;
        }

        @NotNull
        public final ConstraintLayout getCourseScheduleLayout() {
            return this.courseScheduleLayout;
        }

        @NotNull
        public final LinearLayout getRemoveTimeSlotButton() {
            return this.removeTimeSlotButton;
        }

        @NotNull
        public final LinearLayout getRemoveTimeSlotLayout() {
            return this.removeTimeSlotLayout;
        }

        @NotNull
        public final EditText getCourseNameInput() {
            return this.courseNameInput;
        }

        @NotNull
        public final EditText getClassroomInput() {
            return this.classroomInput;
        }

        @NotNull
        public final EditText getTeacherInput() {
            return this.teacherInput;
        }

        @NotNull
        public final TextView getLessonCountDisplay() {
            return this.lessonCountDisplay;
        }

        @NotNull
        public final TextView getWeeksDisplay() {
            return this.weeksDisplay;
        }

        @NotNull
        public final TextView getTimeSlotTitle() {
            return this.timeSlotTitle;
        }

        @NotNull
        public final ConstraintLayout getTimeSlotContainer() {
            return this.timeSlotContainer;
        }
    }
}
