package com.taobao.android.dinamicx.widget.calander;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CalendarView extends FrameLayout {
    private final CalendarViewDelegate mDelegate;
    private MonthViewPager mMonthPager;
    private WeekBar mWeekBar;
    private View mWeekLine;

    public interface OnCalendarInterceptListener {
        boolean onCalendarIntercept(Calendar calendar);

        void onCalendarInterceptClick(Calendar calendar, boolean z);
    }

    public interface OnCalendarLongClickListener {
        void onCalendarLongClick(Calendar calendar);

        void onCalendarLongClickOutOfRange(Calendar calendar);
    }

    public interface OnCalendarSelectListener {
        void onCalendarOutOfRange(Calendar calendar);

        void onCalendarSelect(@NonNull Calendar calendar, boolean z);
    }

    public interface OnClickCalendarPaddingListener {
        void onClickCalendarPadding(float f, float f2, boolean z, Calendar calendar, Object obj);
    }

    public interface OnInnerDateSelectedListener {
        void onMonthDateSelected(Calendar calendar, boolean z);
    }

    public interface OnMonthChangeListener {
        void onMonthChange(int i, int i2);
    }

    public interface OnMonthUIRangeChangeListener {
        void onMonthUIRangeChange(Calendar calendar, String str, Pair<String, String> pair);
    }

    public interface OnYearChangeListener {
        void onYearChange(int i);
    }

    public CalendarView(@NonNull Context context) {
        this(context, null);
    }

    public CalendarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDelegate = new CalendarViewDelegate(context, attributeSet);
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(C19660R.layout.datepicker_layout_calendar_view, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) findViewById(C19660R.id.frameContent);
        WeekBar weekBar = new WeekBar(context);
        this.mWeekBar = weekBar;
        frameLayout.addView(weekBar, 2);
        this.mWeekBar.setup(this.mDelegate);
        this.mWeekBar.onWeekStartChange(this.mDelegate.getWeekStart());
        View viewFindViewById = findViewById(C19660R.id.line);
        this.mWeekLine = viewFindViewById;
        viewFindViewById.setBackgroundColor(this.mDelegate.getWeekLineBackground());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mWeekLine.getLayoutParams();
        layoutParams.setMargins(this.mDelegate.getWeekLineMargin(), this.mDelegate.getWeekBarHeight(), this.mDelegate.getWeekLineMargin(), 0);
        this.mWeekLine.setLayoutParams(layoutParams);
        MonthViewPager monthViewPager = (MonthViewPager) findViewById(C19660R.id.vp_month);
        this.mMonthPager = monthViewPager;
        monthViewPager.mWeekBar = this.mWeekBar;
        this.mDelegate.mInnerListener = new OnInnerDateSelectedListener() { // from class: com.taobao.android.dinamicx.widget.calander.CalendarView.1
            @Override // com.taobao.android.dinamicx.widget.calander.CalendarView.OnInnerDateSelectedListener
            public void onMonthDateSelected(Calendar calendar, boolean z) {
                if (calendar.getYear() == CalendarView.this.mDelegate.getCurrentDay().getYear() && calendar.getMonth() == CalendarView.this.mDelegate.getCurrentDay().getMonth() && CalendarView.this.mMonthPager.getCurrentItem() != CalendarView.this.mDelegate.mCurrentMonthViewItem) {
                    return;
                }
                CalendarView.this.mDelegate.mIndexCalendar = calendar;
                if (CalendarView.this.mDelegate.getSelectMode() == 0 || z) {
                    CalendarView.this.mDelegate.mSelectedCalendar = calendar;
                }
                CalendarView.this.mMonthPager.updateSelected();
                if (CalendarView.this.mWeekBar != null) {
                    if (CalendarView.this.mDelegate.getSelectMode() == 0 || z) {
                        CalendarView.this.mWeekBar.onDateSelected(calendar, CalendarView.this.mDelegate.getWeekStart(), z);
                    }
                }
            }
        };
        WeekBar weekBar2 = this.mWeekBar;
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        weekBar2.onDateSelected(calendarViewDelegate.mSelectedCalendar, calendarViewDelegate.getWeekStart(), false);
        this.mMonthPager.setup(this.mDelegate);
        this.mMonthPager.setCurrentItem(this.mDelegate.mCurrentMonthViewItem);
    }

    public void setRange(int i, int i2, int i3, int i4, int i5, int i6) {
        setRange(i, i2, i3, i4, i5, i6, null);
    }

    public void setRange(int i, int i2, int i3, int i4, int i5, int i6, List<Pair<Calendar, Calendar>> list) {
        setRange(i, i2, i3, i4, i5, i6, list, null);
    }

    public void setRange(int i, int i2, int i3, int i4, int i5, int i6, List<Pair<Calendar, Calendar>> list, HashMap<String, Calendar> map) {
        if (CalendarUtil.compareTo(i, i2, i3, i4, i5, i6) > 0) {
            return;
        }
        if (list == null || CalendarUtil.isDateRangesLegal(list)) {
            this.mDelegate.setRange(i, i2, i3, i4, i5, i6);
            this.mDelegate.setDisableRanges(list);
            this.mDelegate.setCalendarInfoDatesMap(map);
            Calendar calendar = this.mDelegate.mSelectedCalendar;
            if (calendar != null && !isInRange(calendar)) {
                CalendarViewDelegate calendarViewDelegate = this.mDelegate;
                calendarViewDelegate.mSelectedCalendar = calendarViewDelegate.getMinRangeCalendar();
                CalendarViewDelegate calendarViewDelegate2 = this.mDelegate;
                calendarViewDelegate2.mIndexCalendar = calendarViewDelegate2.mSelectedCalendar;
            }
            this.mMonthPager.updateRange();
        }
    }

    public void setDisableRanges(List<Pair<Calendar, Calendar>> list) {
        if (CalendarUtil.isDateRangesLegal(list)) {
            this.mDelegate.setDisableRanges(list);
            Calendar calendar = this.mDelegate.mSelectedCalendar;
            if (calendar != null && !isInRange(calendar)) {
                CalendarViewDelegate calendarViewDelegate = this.mDelegate;
                calendarViewDelegate.mSelectedCalendar = calendarViewDelegate.getMinRangeCalendar();
                CalendarViewDelegate calendarViewDelegate2 = this.mDelegate;
                calendarViewDelegate2.mIndexCalendar = calendarViewDelegate2.mSelectedCalendar;
            }
            this.mMonthPager.updateRange();
        }
    }

    public void setDateTextGravity(int i) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        CalendarDateTextGravity calendarDateTextGravity = CalendarDateTextGravity.Top;
        if (i != calendarDateTextGravity.getCode()) {
            calendarDateTextGravity = CalendarDateTextGravity.Center;
        }
        calendarViewDelegate.setCalendarDateTextGravity(calendarDateTextGravity);
    }

    public void setDateTextFont(String str) {
        this.mDelegate.setDateTextFont(str);
    }

    public void setScrollable(boolean z) {
        MonthViewPager monthViewPager = this.mMonthPager;
        if (monthViewPager != null) {
            monthViewPager.setScrollable(z);
        }
    }

    public void setAutoChangeMonth(boolean z) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate != null) {
            calendarViewDelegate.setAutoChangeMonth(z);
        }
    }

    public void setWeekBarTextColor(int i) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate == null || calendarViewDelegate.getWeekTextColor() == i) {
            return;
        }
        this.mDelegate.setWeekTextColor(i);
        WeekBar weekBar = this.mWeekBar;
        if (weekBar != null) {
            weekBar.setTextColor(this.mDelegate.getWeekTextColor());
        }
    }

    public void setSelectedTextColor(int i) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate == null || calendarViewDelegate.getSelectedTextColor() == i) {
            return;
        }
        this.mDelegate.setSelectedTextColor(i);
        MonthViewPager monthViewPager = this.mMonthPager;
        if (monthViewPager != null) {
            monthViewPager.updateStyle();
        }
    }

    public void setDateTopGap(int i) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate != null) {
            calendarViewDelegate.setDateTopGap(i);
            MonthViewPager monthViewPager = this.mMonthPager;
            if (monthViewPager != null) {
                ViewGroup.LayoutParams layoutParams = monthViewPager.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.topMargin = CalendarUtil.dipToPx(getContext(), 41.0f) + i;
                    this.mMonthPager.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public void setItemTopPadding(int i) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate != null) {
            calendarViewDelegate.setItemTopPadding(i);
        }
    }

    public void setItemBottomPadding(int i) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate != null) {
            calendarViewDelegate.setItemBottomPadding(i);
        }
    }

    public void setHighLightCurrentDayUnSelected(boolean z) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate != null) {
            calendarViewDelegate.setHighLightCurrentDayUnSelected(z);
        }
    }

    public void scrollToCurrent() {
        scrollToCurrent(false);
    }

    public void scrollToCurrent(boolean z) {
        scrollToCurrent(z, false);
    }

    public void scrollToCurrent(boolean z, boolean z2) {
        if (isInRange(this.mDelegate.getCurrentDay())) {
            Calendar calendarCreateCurrentDate = this.mDelegate.createCurrentDate();
            OnCalendarInterceptListener onCalendarInterceptListener = this.mDelegate.mCalendarInterceptListener;
            if (onCalendarInterceptListener != null && onCalendarInterceptListener.onCalendarIntercept(calendarCreateCurrentDate)) {
                this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(calendarCreateCurrentDate, false);
                return;
            }
            if (!z2) {
                CalendarViewDelegate calendarViewDelegate = this.mDelegate;
                calendarViewDelegate.mSelectedCalendar = calendarViewDelegate.createCurrentDate();
                CalendarViewDelegate calendarViewDelegate2 = this.mDelegate;
                Calendar calendar = calendarViewDelegate2.mSelectedCalendar;
                calendarViewDelegate2.mIndexCalendar = calendar;
                this.mWeekBar.onDateSelected(calendar, calendarViewDelegate2.getWeekStart(), false);
            } else {
                CalendarViewDelegate calendarViewDelegate3 = this.mDelegate;
                calendarViewDelegate3.mSelectedCalendar = null;
                calendarViewDelegate3.mIndexCalendar = null;
            }
            if (this.mMonthPager.getVisibility() == 0) {
                this.mMonthPager.scrollToCurrent(z);
            }
        }
    }

    public void scrollToNext(boolean z) {
        MonthViewPager monthViewPager = this.mMonthPager;
        monthViewPager.setCurrentItem(monthViewPager.getCurrentItem() + 1, z);
    }

    public void scrollToPre(boolean z) {
        this.mMonthPager.setCurrentItem(r0.getCurrentItem() - 1, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateMonthArrowStatus() {
        boolean z;
        PagerAdapter adapter = this.mMonthPager.getAdapter();
        if (adapter == null) {
            z = false;
        } else if (adapter.getCount() == 2) {
            z = this.mMonthPager.getCurrentItem() != 0;
            z = this.mMonthPager.getCurrentItem() == 0;
        } else if (adapter.getCount() >= 3) {
            boolean z2 = this.mMonthPager.getCurrentItem() != 0;
            z = this.mMonthPager.getCurrentItem() != adapter.getCount() - 1;
            z = z2;
        }
        Object tag = getTag(C19660R.id.iv_left);
        if (tag instanceof View) {
            ((View) tag).setEnabled(z);
        }
        Object tag2 = getTag(C19660R.id.iv_right);
        if (tag2 instanceof View) {
            ((View) tag2).setEnabled(z);
        }
    }

    public void scrollToCalendar(int i, int i2, int i3) {
        scrollToCalendar(i, i2, i3, false, true);
    }

    public void scrollToCalendar(int i, int i2, int i3, boolean z, boolean z2) {
        scrollToCalendar(i, i2, i3, z, z2, true);
    }

    public void scrollToCalendar(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        Calendar calendar = new Calendar();
        calendar.setYear(i);
        calendar.setMonth(i2);
        calendar.setDay(i3);
        if (calendar.isAvailable() && isInRange(calendar)) {
            OnCalendarInterceptListener onCalendarInterceptListener = this.mDelegate.mCalendarInterceptListener;
            if (onCalendarInterceptListener != null && onCalendarInterceptListener.onCalendarIntercept(calendar)) {
                this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(calendar, false);
            } else {
                this.mMonthPager.scrollToCalendar(i, i2, i3, z, z2, z3);
            }
        }
    }

    public final void setCalendarItemHeight(int i) {
        if (this.mDelegate.getCalendarItemHeight() == i) {
            return;
        }
        this.mDelegate.setCalendarItemHeight(i);
        this.mMonthPager.updateItemHeight();
    }

    public void setOnMonthChangeListener(OnMonthChangeListener onMonthChangeListener) {
        this.mDelegate.mMonthChangeListener = onMonthChangeListener;
    }

    public void setOnMonthUIRangeChangeListener(OnMonthUIRangeChangeListener onMonthUIRangeChangeListener) {
        this.mDelegate.mMonthUIRangeChangeListener = onMonthUIRangeChangeListener;
    }

    public void setOnCalendarSelectListener(OnCalendarSelectListener onCalendarSelectListener) {
        this.mDelegate.mCalendarSelectListener = onCalendarSelectListener;
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        if (this.mDelegate == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(AtomString.ATOM_super, super.onSaveInstanceState());
        bundle.putSerializable("selected_calendar", this.mDelegate.mSelectedCalendar);
        bundle.putSerializable("index_calendar", this.mDelegate.mIndexCalendar);
        return bundle;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Calendar calendar;
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable(AtomString.ATOM_super);
        this.mDelegate.mSelectedCalendar = (Calendar) bundle.getSerializable("selected_calendar");
        this.mDelegate.mIndexCalendar = (Calendar) bundle.getSerializable("index_calendar");
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        OnCalendarSelectListener onCalendarSelectListener = calendarViewDelegate.mCalendarSelectListener;
        if (onCalendarSelectListener != null && (calendar = calendarViewDelegate.mSelectedCalendar) != null) {
            onCalendarSelectListener.onCalendarSelect(calendar, false);
        }
        Calendar calendar2 = this.mDelegate.mIndexCalendar;
        if (calendar2 != null) {
            scrollToCalendar(calendar2.getYear(), this.mDelegate.mIndexCalendar.getMonth(), this.mDelegate.mIndexCalendar.getDay());
        }
        update();
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate == null) {
            super.onMeasure(i, i2);
        } else {
            setCalendarItemHeight(((size - calendarViewDelegate.getWeekBarHeight()) - this.mDelegate.getDateTopGap()) / 6);
            super.onMeasure(i, i2);
        }
    }

    public void setBackground(int i, int i2) {
        this.mWeekBar.setBackgroundColor(i);
        this.mWeekLine.setBackgroundColor(i2);
    }

    public void setTextColor(int i, int i2, int i3, int i4, int i5) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate == null || this.mMonthPager == null) {
            return;
        }
        calendarViewDelegate.setTextColor(i, i2, i3, i4, i5);
        this.mMonthPager.updateStyle();
    }

    public void setDayTextSize(int i) {
        this.mDelegate.setDayTextSize(i);
    }

    public void setCurrentDayTextSize(int i) {
        this.mDelegate.setCurrentDayTextSize(i);
    }

    public final void update() {
        this.mWeekBar.onWeekStartChange(this.mDelegate.getWeekStart());
        this.mMonthPager.updateScheme();
    }

    public final boolean isInRange(Calendar calendar) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        return calendarViewDelegate != null && CalendarUtil.isCalendarInRange(calendar, calendarViewDelegate);
    }

    public final boolean isDisable(Calendar calendar) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        return calendarViewDelegate != null && CalendarUtil.isCalendarDisable(calendar, calendarViewDelegate.getDisableRanges());
    }

    public void setAnchorCalendar(Calendar calendar) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate != null) {
            calendarViewDelegate.anchorCalendar = calendar;
        }
    }
}
