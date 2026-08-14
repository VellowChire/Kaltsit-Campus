package com.taobao.android.dinamicx.widget.calander;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.util.FontUtil;
import com.taobao.android.dinamicx.widget.calander.CalendarView;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseView extends View implements View.OnClickListener, View.OnLongClickListener {
    static final int CALENDAR_INFO_TEXT_SIZE = 11;
    static final int CURRENT_DAY_TEXT_SIZE = 16;
    static final int TEXT_SIZE = 14;
    boolean isClick;
    protected Paint mCurMonthTextPaint;
    protected Paint mCurrentDayUnSelectedBgPaint;
    int mCurrentItem;
    CalendarViewDelegate mDelegate;
    protected int mItemHeight;
    protected int mItemWidth;
    protected List<Calendar> mItems;
    protected Paint mSelectTextPaint;
    protected Paint mSelectedPaint;
    protected float mTextBaseLine;
    int mWeekStartWidth;

    /* JADX INFO: renamed from: mX */
    protected float f71237mX;

    /* JADX INFO: renamed from: mY */
    protected float f71238mY;
    private Typeface typeface;

    public abstract void onDestroy();

    public void onPreviewHook() {
    }

    public abstract void updateCurrentDate();

    public BaseView(Context context) {
        this(context, null);
    }

    public BaseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurMonthTextPaint = new Paint();
        this.mSelectedPaint = new Paint();
        this.mCurrentDayUnSelectedBgPaint = new Paint();
        this.mSelectTextPaint = new Paint();
        this.isClick = true;
        this.mCurrentItem = -1;
    }

    public void initPaint() {
        initCommonPaintWithTypeFace(this.mCurMonthTextPaint, -15658735, 14);
        initCommonPaintWithTypeFace(this.mSelectTextPaint, -1, 14);
        initCommonPaintWithTypeFace(this.mCurrentDayUnSelectedBgPaint, -43776, 14);
        Paint paint = this.mSelectTextPaint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mSelectedPaint.setStyle(style);
        this.mCurrentDayUnSelectedBgPaint.setStyle(Paint.Style.STROKE);
        this.mCurrentDayUnSelectedBgPaint.setStrokeWidth(DXScreenTool.ap2px(getContext(), 0.75f));
        setOnClickListener(this);
        setOnLongClickListener(this);
    }

    public void initCommonPaint(Paint paint, @ColorInt int i, int i2) {
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(i);
        paint.setFakeBoldText(true);
        paint.setTextSize(CalendarUtil.dipToPx(getContext(), i2));
    }

    public void initCommonPaintWithTypeFace(Paint paint, @ColorInt int i, int i2) {
        CalendarViewDelegate calendarViewDelegate;
        initCommonPaint(paint, i, i2);
        try {
            if (this.typeface == null && (calendarViewDelegate = this.mDelegate) != null && !TextUtils.isEmpty(calendarViewDelegate.getDateTextFont())) {
                this.typeface = FontUtil.getInstance().getCustomTypeface(this.mDelegate.getDateTextFont(), 0);
            }
            if (this.typeface != null) {
                paint.setFakeBoldText(false);
                paint.setTypeface(this.typeface);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void setup(CalendarViewDelegate calendarViewDelegate) {
        this.mDelegate = calendarViewDelegate;
        this.mWeekStartWidth = calendarViewDelegate.getWeekStart();
        initPaint();
        updateStyle();
        updateItemHeight();
    }

    public void updateStyle() {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        if (calendarViewDelegate == null) {
            return;
        }
        this.mCurMonthTextPaint.setColor(calendarViewDelegate.getCurrentMonthTextColor());
        this.mSelectTextPaint.setColor(this.mDelegate.getSelectedTextColor());
        this.mCurMonthTextPaint.setTextSize(this.mDelegate.getDayTextSize());
        this.mSelectTextPaint.setTextSize(this.mDelegate.getDayTextSize());
        this.mSelectedPaint.setStyle(Paint.Style.FILL);
    }

    public void updateItemHeight() {
        this.mItemHeight = this.mDelegate.getCalendarItemHeight();
        Paint.FontMetrics fontMetrics = this.mCurMonthTextPaint.getFontMetrics();
        this.mTextBaseLine = ((this.mItemHeight / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f71237mX = motionEvent.getX();
            this.f71238mY = motionEvent.getY();
            this.isClick = true;
        } else if (action != 1) {
            if (action == 2 && this.isClick) {
                this.isClick = Math.abs(motionEvent.getY() - this.f71238mY) <= 50.0f;
            }
        } else {
            this.f71237mX = motionEvent.getX();
            this.f71238mY = motionEvent.getY();
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean isSelected(Calendar calendar) {
        List<Calendar> list = this.mItems;
        return list != null && list.indexOf(calendar) == this.mCurrentItem;
    }

    public final void update() {
        invalidate();
    }

    public final boolean onCalendarIntercept(Calendar calendar) {
        CalendarView.OnCalendarInterceptListener onCalendarInterceptListener = this.mDelegate.mCalendarInterceptListener;
        return onCalendarInterceptListener != null && onCalendarInterceptListener.onCalendarIntercept(calendar);
    }

    public final boolean isInRange(Calendar calendar) {
        CalendarViewDelegate calendarViewDelegate = this.mDelegate;
        return calendarViewDelegate != null && CalendarUtil.isCalendarInRange(calendar, calendarViewDelegate);
    }
}
