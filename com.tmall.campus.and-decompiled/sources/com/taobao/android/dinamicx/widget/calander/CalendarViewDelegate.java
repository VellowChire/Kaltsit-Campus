package com.taobao.android.dinamicx.widget.calander;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.widget.calander.CalendarView;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
final class CalendarViewDelegate {
    static final int FIRST_DAY_OF_MONTH = 0;
    static final int LAST_MONTH_VIEW_SELECT_DAY = 1;
    static final int LAST_MONTH_VIEW_SELECT_DAY_IGNORE_CURRENT = 2;
    private static final int MAX_YEAR = 2099;
    static final int MIN_YEAR = 1900;
    static final int MODE_ALL_MONTH = 0;
    static final int MODE_FIT_MONTH = 2;
    static final int MODE_ONLY_CURRENT_MONTH = 1;
    static final int SELECT_MODE_DEFAULT = 0;
    static final int SELECT_MODE_SINGLE = 1;
    static final int WEEK_START_WITH_MON = 2;
    static final int WEEK_START_WITH_SAT = 7;
    static final int WEEK_START_WITH_SUN = 1;
    Calendar anchorCalendar;
    CalendarDateTextGravity calendarDateTextGravity;
    int dateTopGap;
    String font;
    int itemBottomPadding;
    int itemTopPadding;
    HashMap<String, Calendar> mCalendarInfoDatesMap;
    CalendarView.OnCalendarInterceptListener mCalendarInterceptListener;
    private int mCalendarItemHeight;
    CalendarView.OnCalendarLongClickListener mCalendarLongClickListener;
    private int mCalendarPadding;
    private int mCalendarPaddingLeft;
    private int mCalendarPaddingRight;
    CalendarView.OnCalendarSelectListener mCalendarSelectListener;
    CalendarView.OnClickCalendarPaddingListener mClickCalendarPaddingListener;
    private int mCurDayTextColor;
    private Calendar mCurrentDate;
    private int mCurrentDayTextSize;
    private int mCurrentMonthTextColor;
    int mCurrentMonthViewItem;
    private int mDayTextSize;
    private int mDefaultCalendarSelectDay;
    List<Pair<Calendar, Calendar>> mDisableRanges;

    @Nullable
    Calendar mIndexCalendar;
    CalendarView.OnInnerDateSelectedListener mInnerListener;
    private int mMaxYear;
    private int mMaxYearDay;
    private int mMaxYearMonth;
    private int mMinYear;
    private int mMinYearDay;
    private int mMinYearMonth;
    CalendarView.OnMonthChangeListener mMonthChangeListener;
    CalendarView.OnMonthUIRangeChangeListener mMonthUIRangeChangeListener;
    private boolean mMonthViewScrollable;
    private int mMonthViewShowMode;
    private int mOtherMonthTextColor;
    private int mSelectMode;

    @Nullable
    Calendar mSelectedCalendar;
    private int mSelectedTextColor;
    private int mWeekBackground;
    private int mWeekBarHeight;
    private int mWeekLineBackground;
    private int mWeekLineMargin;
    private int mWeekStart;
    private int mWeekTextColor;
    private int mWeekTextSize;
    CalendarView.OnYearChangeListener mYearChangeListener;
    private boolean preventLongPressedSelected;
    ConcurrentHashMap<String, Pair<String, String>> monthViewUIRangePairMap = new ConcurrentHashMap<>();
    private boolean autoChangeMonth = true;
    private boolean highLightCurrentDayUnSelected = false;

    public CalendarViewDelegate(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C19660R.styleable.CalendarView);
        this.mCalendarPadding = (int) typedArrayObtainStyledAttributes.getDimension(C19660R.styleable.CalendarView_calendar_padding, 0.0f);
        this.mCalendarPaddingLeft = (int) typedArrayObtainStyledAttributes.getDimension(C19660R.styleable.CalendarView_calendar_padding_left, 0.0f);
        this.mCalendarPaddingRight = (int) typedArrayObtainStyledAttributes.getDimension(C19660R.styleable.CalendarView_calendar_padding_right, 0.0f);
        int i = this.mCalendarPadding;
        if (i != 0) {
            this.mCalendarPaddingLeft = i;
            this.mCalendarPaddingRight = i;
        }
        this.mWeekTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C19660R.styleable.CalendarView_week_text_size, CalendarUtil.dipToPx(context, 12.0f));
        this.mWeekBarHeight = (int) typedArrayObtainStyledAttributes.getDimension(C19660R.styleable.CalendarView_week_bar_height, CalendarUtil.dipToPx(context, 40.0f));
        this.mWeekLineMargin = (int) typedArrayObtainStyledAttributes.getDimension(C19660R.styleable.CalendarView_week_line_margin, CalendarUtil.dipToPx(context, 0.0f));
        this.mMonthViewScrollable = typedArrayObtainStyledAttributes.getBoolean(C19660R.styleable.CalendarView_month_view_scrollable, true);
        this.mDefaultCalendarSelectDay = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_month_view_auto_select_day, 0);
        this.mMonthViewShowMode = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_month_view_show_mode, 0);
        this.mWeekStart = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_week_start_with, 2);
        this.mSelectMode = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_select_mode, 0);
        this.mWeekBackground = typedArrayObtainStyledAttributes.getColor(C19660R.styleable.CalendarView_week_background, -1);
        this.mWeekLineBackground = typedArrayObtainStyledAttributes.getColor(C19660R.styleable.CalendarView_week_line_background, 0);
        this.mWeekTextColor = typedArrayObtainStyledAttributes.getColor(C19660R.styleable.CalendarView_week_text_color, -13421773);
        this.mCurDayTextColor = typedArrayObtainStyledAttributes.getColor(C19660R.styleable.CalendarView_current_day_text_color, SupportMenu.CATEGORY_MASK);
        this.mSelectedTextColor = typedArrayObtainStyledAttributes.getColor(C19660R.styleable.CalendarView_selected_text_color, -1);
        this.mCurrentMonthTextColor = typedArrayObtainStyledAttributes.getColor(C19660R.styleable.CalendarView_current_month_text_color, -15658735);
        this.mMinYear = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_min_year, 1971);
        this.mMaxYear = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_max_year, GLMapStaticValue.MAP_PARAMETERNAME_POLYGON_FILL_CONTROL);
        this.mMinYearMonth = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_min_year_month, 1);
        this.mMaxYearMonth = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_max_year_month, 12);
        this.mMinYearDay = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_min_year_day, 1);
        this.mMaxYearDay = typedArrayObtainStyledAttributes.getInt(C19660R.styleable.CalendarView_max_year_day, -1);
        this.itemTopPadding = DXScreenTool.ap2px(context, 3.0f);
        this.itemBottomPadding = DXScreenTool.ap2px(context, 5.0f);
        this.mDayTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C19660R.styleable.CalendarView_day_text_size, CalendarUtil.dipToPx(context, 16.0f));
        this.mCalendarItemHeight = (int) typedArrayObtainStyledAttributes.getDimension(C19660R.styleable.CalendarView_calendar_height, CalendarUtil.dipToPx(context, 56.0f));
        if (this.mMinYear <= 1900) {
            this.mMinYear = 1900;
        }
        if (this.mMaxYear >= MAX_YEAR) {
            this.mMaxYear = MAX_YEAR;
        }
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    private void init() {
        this.mCurrentDate = new Calendar();
        Date date = new Date();
        this.mCurrentDate.setYear(CalendarUtil.getDate("yyyy", date));
        this.mCurrentDate.setMonth(CalendarUtil.getDate("MM", date));
        this.mCurrentDate.setDay(CalendarUtil.getDate("dd", date));
        this.mCurrentDate.setCurrentDay(true);
        setRange(this.mMinYear, this.mMinYearMonth, this.mMaxYear, this.mMaxYearMonth);
    }

    private void setRange(int i, int i2, int i3, int i4) {
        this.mMinYear = i;
        this.mMinYearMonth = i2;
        this.mMaxYear = i3;
        this.mMaxYearMonth = i4;
        if (i3 < this.mCurrentDate.getYear()) {
            this.mMaxYear = this.mCurrentDate.getYear();
        }
        if (this.mMaxYearDay == -1) {
            this.mMaxYearDay = CalendarUtil.getMonthDaysCount(this.mMaxYear, this.mMaxYearMonth);
        }
        this.mCurrentMonthViewItem = (((this.mCurrentDate.getYear() - this.mMinYear) * 12) + this.mCurrentDate.getMonth()) - this.mMinYearMonth;
    }

    public void setRange(int i, int i2, int i3, int i4, int i5, int i6) {
        this.mMinYear = i;
        this.mMinYearMonth = i2;
        this.mMinYearDay = i3;
        this.mMaxYear = i4;
        this.mMaxYearMonth = i5;
        this.mMaxYearDay = i6;
        if (i6 == -1) {
            this.mMaxYearDay = CalendarUtil.getMonthDaysCount(i4, i5);
        }
        this.mCurrentMonthViewItem = (((this.mCurrentDate.getYear() - this.mMinYear) * 12) + this.mCurrentDate.getMonth()) - this.mMinYearMonth;
    }

    public void setDisableRanges(List<Pair<Calendar, Calendar>> list) {
        this.mDisableRanges = list;
    }

    public List<Pair<Calendar, Calendar>> getDisableRanges() {
        return this.mDisableRanges;
    }

    public HashMap<String, Calendar> getCalendarInfoDatesMap() {
        return this.mCalendarInfoDatesMap;
    }

    public void setCalendarInfoDatesMap(HashMap<String, Calendar> map) {
        this.mCalendarInfoDatesMap = map;
    }

    public void putMonthViewUIRange(int i, int i2, Calendar calendar, Calendar calendar2) {
        Pair<String, String> pair = new Pair<>(calendar.getDateString(), calendar2.getDateString());
        this.monthViewUIRangePairMap.put(i + "-" + i2, pair);
    }

    public Pair<String, String> getMonthViewUIRange(int i, int i2) {
        return this.monthViewUIRangePairMap.get(i + "-" + i2);
    }

    public CalendarDateTextGravity getCalendarDateTextGravity() {
        return this.calendarDateTextGravity;
    }

    public void setCalendarDateTextGravity(CalendarDateTextGravity calendarDateTextGravity) {
        this.calendarDateTextGravity = calendarDateTextGravity;
    }

    public void setDateTextFont(String str) {
        this.font = str;
    }

    public String getDateTextFont() {
        return this.font;
    }

    public boolean hasFont() {
        return !TextUtils.isEmpty(this.font);
    }

    public int getDateTopGap() {
        return this.dateTopGap;
    }

    public void setDateTopGap(int i) {
        this.dateTopGap = i;
    }

    public int getItemTopPadding() {
        return this.itemTopPadding;
    }

    public void setItemTopPadding(int i) {
        this.itemTopPadding = i;
    }

    public int getItemBottomPadding() {
        return this.itemBottomPadding;
    }

    public void setItemBottomPadding(int i) {
        this.itemBottomPadding = i;
    }

    public boolean isAutoChangeMonth() {
        return this.autoChangeMonth;
    }

    public void setAutoChangeMonth(boolean z) {
        this.autoChangeMonth = z;
    }

    public boolean isHighLightCurrentDayUnSelected() {
        return this.highLightCurrentDayUnSelected;
    }

    public void setHighLightCurrentDayUnSelected(boolean z) {
        this.highLightCurrentDayUnSelected = z;
    }

    public int getCurDayTextColor() {
        return this.mCurDayTextColor;
    }

    public int getWeekTextColor() {
        return this.mWeekTextColor;
    }

    public int getCurrentMonthTextColor() {
        return this.mCurrentMonthTextColor;
    }

    public int getSelectedTextColor() {
        return this.mSelectedTextColor;
    }

    public void setWeekTextColor(int i) {
        this.mWeekTextColor = i;
    }

    public void setSelectedTextColor(int i) {
        this.mSelectedTextColor = i;
    }

    public int getWeekBackground() {
        return this.mWeekBackground;
    }

    public int getWeekLineBackground() {
        return this.mWeekLineBackground;
    }

    public int getWeekLineMargin() {
        return this.mWeekLineMargin;
    }

    public int getWeekBarHeight() {
        return this.mWeekBarHeight;
    }

    public int getMinYear() {
        return this.mMinYear;
    }

    public int getMaxYear() {
        return this.mMaxYear;
    }

    public int getDayTextSize() {
        return this.mDayTextSize;
    }

    public int getCurrentDayTextSize() {
        return this.mCurrentDayTextSize;
    }

    public int getCalendarItemHeight() {
        return this.mCalendarItemHeight;
    }

    public void setCalendarItemHeight(int i) {
        this.mCalendarItemHeight = i;
    }

    public int getMinYearMonth() {
        return this.mMinYearMonth;
    }

    public int getMaxYearMonth() {
        return this.mMaxYearMonth;
    }

    public int getMonthViewShowMode() {
        return this.mMonthViewShowMode;
    }

    public void setTextColor(int i, int i2, int i3, int i4, int i5) {
        this.mCurDayTextColor = i;
        this.mOtherMonthTextColor = i3;
        this.mCurrentMonthTextColor = i2;
    }

    public void setDayTextSize(int i) {
        this.mDayTextSize = i;
    }

    public void setCurrentDayTextSize(int i) {
        this.mCurrentDayTextSize = i;
    }

    public boolean isMonthViewScrollable() {
        return this.mMonthViewScrollable;
    }

    public void setMonthViewScrollable(boolean z) {
        this.mMonthViewScrollable = z;
    }

    public int getWeekStart() {
        return this.mWeekStart;
    }

    public int getDefaultCalendarSelectDay() {
        return this.mDefaultCalendarSelectDay;
    }

    public int getWeekTextSize() {
        return this.mWeekTextSize;
    }

    public int getSelectMode() {
        return this.mSelectMode;
    }

    public Calendar getCurrentDay() {
        return this.mCurrentDate;
    }

    public int getCalendarPaddingLeft() {
        return this.mCalendarPaddingLeft;
    }

    public int getCalendarPaddingRight() {
        return this.mCalendarPaddingRight;
    }

    public boolean isPreventLongPressedSelected() {
        return this.preventLongPressedSelected;
    }

    public int getMinYearDay() {
        return this.mMinYearDay;
    }

    public int getMaxYearDay() {
        return this.mMaxYearDay;
    }

    public Calendar createCurrentDate() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.mCurrentDate.getYear());
        calendar.setWeek(this.mCurrentDate.getWeek());
        calendar.setMonth(this.mCurrentDate.getMonth());
        calendar.setDay(this.mCurrentDate.getDay());
        calendar.setCurrentDay(true);
        return calendar;
    }

    public final Calendar getMinRangeCalendar() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.mMinYear);
        calendar.setMonth(this.mMinYearMonth);
        calendar.setDay(this.mMinYearDay);
        calendar.setCurrentDay(calendar.equals(this.mCurrentDate));
        return calendar;
    }

    public final Calendar getMaxRangeCalendar() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.mMaxYear);
        calendar.setMonth(this.mMaxYearMonth);
        calendar.setDay(this.mMaxYearDay);
        calendar.setCurrentDay(calendar.equals(this.mCurrentDate));
        return calendar;
    }
}
