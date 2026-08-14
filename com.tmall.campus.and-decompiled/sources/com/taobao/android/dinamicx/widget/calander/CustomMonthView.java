package com.taobao.android.dinamicx.widget.calander;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.widget.calander.Calendar;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class CustomMonthView extends MonthView {
    private Drawable dateBookedDrawable;
    protected Paint mBackgroundPaint;
    protected Paint mCalendarInfoPaint;
    private Paint mCurDaySelectPaint;
    private Paint mCurDayUnSelectPaint;
    protected float mCurrentDayTextBaseLine;
    protected float mOutRangeTextBaseLine;
    protected Paint mOutRangeTextPaint;
    private int mSelectedCircleRadius;

    @Override // com.taobao.android.dinamicx.widget.calander.BaseMonthView
    public void onLoopStart(int i, int i2) {
    }

    public CustomMonthView(Context context) {
        super(context);
    }

    @Override // com.taobao.android.dinamicx.widget.calander.BaseView
    public void initPaint() {
        super.initPaint();
        this.mOutRangeTextPaint = new Paint();
        this.mCurDaySelectPaint = new Paint();
        this.mCurDayUnSelectPaint = new Paint();
        this.mCalendarInfoPaint = new Paint();
        initCommonPaintWithTypeFace(this.mOutRangeTextPaint, -3355444, 14);
        initCommonPaintWithTypeFace(this.mCurDaySelectPaint, -1, 16);
        initCommonPaintWithTypeFace(this.mCurDayUnSelectPaint, -15658735, 16);
        initCommonPaint(this.mCalendarInfoPaint, -43776, 11);
        Paint paint = new Paint();
        this.mBackgroundPaint = paint;
        paint.setAntiAlias(true);
        this.mBackgroundPaint.setColor(-2062);
    }

    @Override // com.taobao.android.dinamicx.widget.calander.BaseView
    public void updateStyle() {
        super.updateStyle();
        if (this.mDelegate != null) {
            this.mOutRangeTextPaint.setTextSize(r0.getDayTextSize());
            if (this.mDelegate.getCurrentDayTextSize() > 0) {
                this.mCurDaySelectPaint.setTextSize(this.mDelegate.getCurrentDayTextSize());
                this.mCurDayUnSelectPaint.setTextSize(this.mDelegate.getCurrentDayTextSize());
            }
            this.mSelectTextPaint.setColor(this.mDelegate.getSelectedTextColor());
            this.mCurDaySelectPaint.setColor(this.mDelegate.getSelectedTextColor());
            this.mCurDayUnSelectPaint.setColor(this.mDelegate.getCurrentMonthTextColor());
        }
    }

    @Override // com.taobao.android.dinamicx.widget.calander.BaseMonthView, com.taobao.android.dinamicx.widget.calander.BaseView
    public void onPreviewHook() {
        if (this.mDelegate.getCalendarDateTextGravity() == CalendarDateTextGravity.Top) {
            this.mSelectedCircleRadius = DXScreenTool.ap2px(getContext(), 12.0f);
        } else {
            this.mSelectedCircleRadius = (Math.min(this.mItemWidth, this.mItemHeight) / 5) * 2;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.calander.BaseMonthView, com.taobao.android.dinamicx.widget.calander.BaseView
    public void updateItemHeight() {
        super.updateItemHeight();
        this.mTextBaseLine = getTextBaseLintByPaint(this.mCurMonthTextPaint);
        this.mOutRangeTextBaseLine = getTextBaseLintByPaint(this.mOutRangeTextPaint);
        this.mCurrentDayTextBaseLine = getTextBaseLintByPaint(this.mCurDaySelectPaint);
    }

    private float[] getRoundRectRadius(float f, boolean z, boolean z2, boolean z3, boolean z4) {
        float[] fArr = new float[8];
        if (z) {
            fArr[0] = f;
            fArr[1] = f;
        }
        if (z2) {
            fArr[2] = f;
            fArr[3] = f;
        }
        if (z3) {
            fArr[4] = f;
            fArr[5] = f;
        }
        if (z4) {
            fArr[6] = f;
            fArr[7] = f;
        }
        return fArr;
    }

    @Override // com.taobao.android.dinamicx.widget.calander.MonthView
    public void onDrawCalendarInfo(Canvas canvas, Calendar calendar, int i, int i2) {
        Calendar.CalendarInfo calendarInfo = calendar.getCalendarInfo();
        if (calendarInfo != null && !TextUtils.isEmpty(calendarInfo.title)) {
            if (!TextUtils.isEmpty(calendarInfo.color)) {
                try {
                    this.mBackgroundPaint.setColor(Color.parseColor(calendar.getCalendarInfo().color));
                } catch (Throwable unused) {
                }
            }
            int iAp2px = DXScreenTool.ap2px(getContext(), 6.0f);
            if (calendar.roundRectType == Calendar.RoundRectType.ALL) {
                float f = iAp2px;
                canvas.drawRoundRect(new RectF(i, i2, this.mItemWidth + i, this.mItemHeight + i2), f, f, this.mBackgroundPaint);
            } else {
                Path path = new Path();
                Calendar.RoundRectType roundRectType = calendar.roundRectType;
                boolean z = roundRectType == Calendar.RoundRectType.LEFT;
                boolean z2 = roundRectType == Calendar.RoundRectType.RIGHT;
                path.addRoundRect(new RectF(i, i2, this.mItemWidth + i, this.mItemHeight + i2), getRoundRectRadius(iAp2px, z, z2, z2, z), Path.Direction.CW);
                canvas.drawPath(path, this.mBackgroundPaint);
            }
            canvas.drawText(calendarInfo.title.length() > 4 ? calendarInfo.title.substring(0, 4) : calendarInfo.title, i + (this.mItemWidth / 2.0f), ((this.mItemHeight + i2) - this.mDelegate.getItemBottomPadding()) - (this.mCalendarInfoPaint.getFontMetrics().descent / 2.0f), this.mCalendarInfoPaint);
        }
        if (calendar.isBooked()) {
            if (this.dateBookedDrawable == null) {
                Drawable drawable = getResources().getDrawable(C19660R.drawable.calendar_date_booked);
                this.dateBookedDrawable = drawable;
                drawable.setBounds(0, 0, DXScreenTool.ap2px(getContext(), 11.0f), DXScreenTool.ap2px(getContext(), 10.0f));
            }
            float fWidth = ((this.mItemWidth + i) - this.dateBookedDrawable.getBounds().width()) - DXScreenTool.ap2px(getContext(), 3.0f);
            float itemTopPadding = this.mDelegate.getItemTopPadding() + i2 + DXScreenTool.ap2px(getContext(), 1.0f);
            canvas.save();
            canvas.translate(fWidth, itemTopPadding);
            this.dateBookedDrawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.calander.MonthView
    public void onDrawSelected(Canvas canvas, Calendar calendar, int i, int i2, boolean z) {
        int itemTopPadding;
        int i3 = i + (this.mItemWidth / 2);
        if (this.mDelegate.getCalendarDateTextGravity() == CalendarDateTextGravity.Top) {
            i2 += this.mSelectedCircleRadius;
            itemTopPadding = this.mDelegate.getItemTopPadding();
        } else {
            itemTopPadding = this.mItemHeight / 2;
        }
        int i4 = i2 + itemTopPadding;
        int i5 = this.mSelectedCircleRadius;
        float f = i4;
        this.mSelectedPaint.setShader(new LinearGradient(i3 - i5, f, i5 + i3, f, Color.parseColor("#FF8100"), Color.parseColor("#FE560A"), Shader.TileMode.REPEAT));
        canvas.drawCircle(i3, f, this.mSelectedCircleRadius, this.mSelectedPaint);
    }

    @Override // com.taobao.android.dinamicx.widget.calander.MonthView
    public void onDrawCurrentDayUnSelected(Canvas canvas, Calendar calendar, int i, int i2) {
        int itemTopPadding;
        int i3 = i + (this.mItemWidth / 2);
        if (this.mDelegate.getCalendarDateTextGravity() == CalendarDateTextGravity.Top) {
            i2 += this.mSelectedCircleRadius;
            itemTopPadding = this.mDelegate.getItemTopPadding();
        } else {
            itemTopPadding = this.mItemHeight / 2;
        }
        canvas.drawCircle(i3, i2 + itemTopPadding, this.mSelectedCircleRadius, this.mCurrentDayUnSelectedBgPaint);
    }

    @Override // com.taobao.android.dinamicx.widget.calander.MonthView
    public void onDrawText(Canvas canvas, Calendar calendar, int i, int i2, boolean z, boolean z2) {
        Paint paint;
        float f = i + (this.mItemWidth / 2.0f);
        String strValueOf = calendar.isCurrentDay() ? "今" : String.valueOf(calendar.getDay());
        if (calendar.isCurrentDay()) {
            canvas.drawText(strValueOf, f, (!isInRange(calendar) ? this.mOutRangeTextBaseLine : this.mCurrentDayTextBaseLine) + i2, !isInRange(calendar) ? this.mOutRangeTextPaint : !z2 ? this.mCurDayUnSelectPaint : this.mCurDaySelectPaint);
            return;
        }
        float f2 = (!isInRange(calendar) ? this.mOutRangeTextBaseLine : this.mTextBaseLine) + i2;
        if (z2) {
            paint = this.mSelectTextPaint;
        } else {
            paint = !isInRange(calendar) ? this.mOutRangeTextPaint : this.mCurMonthTextPaint;
        }
        canvas.drawText(strValueOf, f, f2, paint);
    }

    public float getTextBaseLintByPaint(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        if (this.mDelegate.getCalendarDateTextGravity() == CalendarDateTextGravity.Top) {
            if (this.mSelectedCircleRadius == 0) {
                onPreviewHook();
            }
            float itemTopPadding = this.mDelegate.getItemTopPadding();
            float f = this.mSelectedCircleRadius;
            float f2 = fontMetrics.bottom;
            float f3 = fontMetrics.top;
            return itemTopPadding + ((f + ((f2 - f3) / 2.0f)) - fontMetrics.descent) + ((f3 - fontMetrics.ascent) / 2.0f);
        }
        float f4 = this.mItemHeight / 2.0f;
        float f5 = fontMetrics.bottom;
        float f6 = fontMetrics.top;
        return ((f4 + ((f5 - f6) / 2.0f)) - fontMetrics.descent) + ((f6 - fontMetrics.ascent) / 2.0f);
    }
}
