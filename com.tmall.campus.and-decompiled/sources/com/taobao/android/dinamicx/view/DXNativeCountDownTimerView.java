package com.taobao.android.dinamicx.view;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.p549nr.BaseConstants;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.view.HandlerTimer;
import com.taobao.android.dinamicx.config.DXConfigCenter;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeCountDownTimerView extends RelativeLayout {
    public static final int DX_DIGIT_COUNT_DOUBLE = 2;
    public static final int DX_DIGIT_COUNT_SINGLE = 1;
    private static final String TAG = "DCountDownTimerView";
    private TextView colonFirst;
    private TextView colonSecond;
    private TextView colonThird;
    private View countDownTimerContainer;
    private long futureTime;
    private boolean hasRegisterReceiver;
    private TextView hour;
    private int interval;
    private boolean isAttached;
    private boolean isNativeTime;
    private final BroadcastReceiver mReceiver;
    private HandlerTimer mTimer;
    private TextView milli;
    private int milliSecondDigitCount;
    private TextView minute;
    private long offset;
    private OnFinishListener onFinishListener;
    private TextView second;
    private TextView seeMoreView;
    private boolean showMilliSecond;
    private boolean showSeeMoreText;

    public interface OnFinishListener {
        void onFinish();
    }

    public OnFinishListener getOnFinishListener() {
        return this.onFinishListener;
    }

    public void setOnFinishListener(OnFinishListener onFinishListener) {
        this.onFinishListener = onFinishListener;
    }

    public DXNativeCountDownTimerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.interval = 500;
        this.milliSecondDigitCount = 1;
        this.isNativeTime = true;
        this.offset = 0L;
        this.mReceiver = new BroadcastReceiver() { // from class: com.taobao.android.dinamicx.view.DXNativeCountDownTimerView.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (DXNativeCountDownTimerView.this.mTimer == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    DXNativeCountDownTimerView.this.mTimer.stop();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!DXNativeCountDownTimerView.this.isShown() || DXNativeCountDownTimerView.this.futureTime <= 0) {
                        DXNativeCountDownTimerView.this.mTimer.stop();
                    } else {
                        DXNativeCountDownTimerView.this.mTimer.start();
                    }
                }
            }
        };
        init();
    }

    public DXNativeCountDownTimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.interval = 500;
        this.milliSecondDigitCount = 1;
        this.isNativeTime = true;
        this.offset = 0L;
        this.mReceiver = new BroadcastReceiver() { // from class: com.taobao.android.dinamicx.view.DXNativeCountDownTimerView.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (DXNativeCountDownTimerView.this.mTimer == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    DXNativeCountDownTimerView.this.mTimer.stop();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!DXNativeCountDownTimerView.this.isShown() || DXNativeCountDownTimerView.this.futureTime <= 0) {
                        DXNativeCountDownTimerView.this.mTimer.stop();
                    } else {
                        DXNativeCountDownTimerView.this.mTimer.start();
                    }
                }
            }
        };
        init();
    }

    public DXNativeCountDownTimerView(Context context) {
        super(context);
        this.interval = 500;
        this.milliSecondDigitCount = 1;
        this.isNativeTime = true;
        this.offset = 0L;
        this.mReceiver = new BroadcastReceiver() { // from class: com.taobao.android.dinamicx.view.DXNativeCountDownTimerView.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (DXNativeCountDownTimerView.this.mTimer == null) {
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    DXNativeCountDownTimerView.this.mTimer.stop();
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (!DXNativeCountDownTimerView.this.isShown() || DXNativeCountDownTimerView.this.futureTime <= 0) {
                        DXNativeCountDownTimerView.this.mTimer.stop();
                    } else {
                        DXNativeCountDownTimerView.this.mTimer.start();
                    }
                }
            }
        };
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(C19660R.layout.homepage_component_count_down_timer_view, this);
        this.hour = (TextView) findViewById(C19660R.id.tv_hours);
        this.minute = (TextView) findViewById(C19660R.id.tv_minutes);
        this.second = (TextView) findViewById(C19660R.id.tv_seconds);
        this.milli = (TextView) findViewById(C19660R.id.tv_milli);
        this.colonFirst = (TextView) findViewById(C19660R.id.tv_colon1);
        this.colonSecond = (TextView) findViewById(C19660R.id.tv_colon2);
        this.colonThird = (TextView) findViewById(C19660R.id.tv_colon3);
        this.countDownTimerContainer = findViewById(C19660R.id.count_down_timer_view_container);
        this.seeMoreView = (TextView) findViewById(C19660R.id.see_more_default);
    }

    public HandlerTimer getTimer() {
        boolean z;
        int i = this.showMilliSecond ? 50 : 500;
        if (this.interval != i) {
            this.interval = i;
            z = true;
        } else {
            z = false;
        }
        if (this.mTimer == null || z) {
            this.mTimer = new HandlerTimer(this.interval, new Runnable() { // from class: com.taobao.android.dinamicx.view.DXNativeCountDownTimerView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (DXNativeCountDownTimerView.this.isAttached) {
                        DXNativeCountDownTimerView.this.updateCountView();
                    }
                }
            });
        }
        return this.mTimer;
    }

    public void updateCountView() {
        if (this.showMilliSecond) {
            updateCountDownViewTimeWithMilli();
        } else {
            updateCountDownViewTime();
        }
    }

    public void setFutureTime(long j) {
        this.futureTime = j;
    }

    public void setCurrentTime(long j) {
        if (!DXConfigCenter.dinamicBugfixForCountdown() || j > 0) {
            this.isNativeTime = false;
            this.offset = j - SystemClock.elapsedRealtime();
        }
    }

    public long getLastTime() {
        long jElapsedRealtime;
        if (this.futureTime <= 0) {
            return -1L;
        }
        if (this.isNativeTime) {
            jElapsedRealtime = System.currentTimeMillis();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() + this.offset;
        }
        return this.futureTime - jElapsedRealtime;
    }

    @SuppressLint({"SetTextI18n"})
    public void updateCountDownViewTimeWithMilli() {
        if (this.countDownTimerContainer == null) {
            return;
        }
        long lastTime = getLastTime();
        if (lastTime > 0) {
            long j = BaseConstants.Time.HOUR;
            long j2 = lastTime / j;
            long j3 = lastTime - (j * j2);
            long j4 = 60000;
            long j5 = j3 / j4;
            long j6 = j3 - (j4 * j5);
            long j7 = 1000;
            long j8 = j6 / j7;
            long j9 = (j6 - (j7 * j8)) / ((long) 1);
            if (j2 <= 99 && j5 <= 60 && j8 <= 60 && (j2 != 0 || j5 != 0 || j8 != 0 || j9 != 0)) {
                int i = (int) (j9 / 100);
                int i2 = (int) ((j9 % 100) / 10);
                TextView textView = this.hour;
                textView.setText(((int) (j2 / 10)) + "" + ((int) (j2 % 10)));
                this.minute.setText(((int) (j5 / 10)) + "" + ((int) (j5 % 10)));
                this.second.setText(((int) (j8 / 10)) + "" + ((int) (j8 % 10)));
                int i3 = this.milliSecondDigitCount;
                if (i3 == 1) {
                    this.milli.setText(String.valueOf(i));
                } else if (i3 == 2) {
                    this.milli.setText(i + "" + i2);
                }
            } else {
                this.hour.setText("99");
                this.minute.setText("59");
                this.second.setText("59");
                int i4 = this.milliSecondDigitCount;
                if (i4 == 1) {
                    this.milli.setText("9");
                } else if (i4 == 2) {
                    this.milli.setText("99");
                }
            }
            showCountDown();
            return;
        }
        hideCountDown();
        this.hour.setText("00");
        this.minute.setText("00");
        this.second.setText("00");
        int i5 = this.milliSecondDigitCount;
        if (i5 == 1) {
            this.milli.setText("0");
        } else if (i5 == 2) {
            this.milli.setText("00");
        }
        HandlerTimer handlerTimer = this.mTimer;
        if (handlerTimer != null) {
            handlerTimer.stop();
            this.mTimer = null;
        }
        OnFinishListener onFinishListener = this.onFinishListener;
        if (onFinishListener != null) {
            onFinishListener.onFinish();
        }
    }

    @SuppressLint({"SetTextI18n"})
    public void updateCountDownViewTime() {
        if (this.countDownTimerContainer == null) {
            return;
        }
        long lastTime = getLastTime();
        if (lastTime > 0) {
            long j = BaseConstants.Time.HOUR;
            long j2 = lastTime / j;
            long j3 = lastTime - (j * j2);
            long j4 = 60000;
            long j5 = j3 / j4;
            long j6 = (j3 - (j4 * j5)) / ((long) 1000);
            if (j2 <= 99 && j5 <= 60 && j6 <= 60) {
                this.hour.setText(((int) (j2 / 10)) + "" + ((int) (j2 % 10)));
                this.minute.setText(((int) (j5 / 10)) + "" + ((int) (j5 % 10)));
                this.second.setText(((int) (j6 / 10)) + "" + ((int) (j6 % 10)));
            } else {
                this.hour.setText("99");
                this.minute.setText("59");
                this.second.setText("59");
            }
            showCountDown();
            return;
        }
        hideCountDown();
        this.hour.setText("00");
        this.minute.setText("00");
        this.second.setText("00");
        HandlerTimer handlerTimer = this.mTimer;
        if (handlerTimer != null) {
            handlerTimer.stop();
            this.mTimer = null;
        }
        OnFinishListener onFinishListener = this.onFinishListener;
        if (onFinishListener != null) {
            onFinishListener.onFinish();
        }
    }

    public void hideCountDown() {
        if (this.showSeeMoreText) {
            this.seeMoreView.setVisibility(0);
            this.countDownTimerContainer.setVisibility(8);
        } else {
            showCountDown();
        }
    }

    public void showCountDown() {
        this.seeMoreView.setVisibility(8);
        this.countDownTimerContainer.setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttached = true;
        HandlerTimer handlerTimer = this.mTimer;
        if (handlerTimer != null && this.futureTime > 0) {
            handlerTimer.start();
        }
        if (this.hasRegisterReceiver) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        getContext().registerReceiver(this.mReceiver, intentFilter);
        this.hasRegisterReceiver = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttached = false;
        HandlerTimer handlerTimer = this.mTimer;
        if (handlerTimer != null) {
            handlerTimer.stop();
        }
        try {
            getContext().unregisterReceiver(this.mReceiver);
            this.hasRegisterReceiver = false;
        } catch (Exception e) {
            DinamicLog.m78464e("DCountDownTimerView", e, new String[0]);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        HandlerTimer handlerTimer = this.mTimer;
        if (handlerTimer == null) {
            return;
        }
        if (i == 0 && this.futureTime > 0) {
            handlerTimer.start();
        } else {
            handlerTimer.stop();
        }
    }

    public TextView getSeeMoreView() {
        return this.seeMoreView;
    }

    public TextView getHour() {
        return this.hour;
    }

    public TextView getMinute() {
        return this.minute;
    }

    public TextView getSecond() {
        return this.second;
    }

    public TextView getColonFirst() {
        return this.colonFirst;
    }

    public TextView getColonSecond() {
        return this.colonSecond;
    }

    public TextView getMilli() {
        return this.milli;
    }

    public TextView getColonThird() {
        return this.colonThird;
    }

    public void setShowSeeMoreText(boolean z) {
        this.showSeeMoreText = z;
    }

    public void setShowMilliSecond(boolean z) {
        this.showMilliSecond = z;
    }

    public void setMilliSecondDigitCount(int i) {
        this.milliSecondDigitCount = i;
    }

    public long getFutureTime() {
        return this.futureTime;
    }

    public long getOffset() {
        return this.offset;
    }

    public View getCountDownTimerContainer() {
        return this.countDownTimerContainer;
    }
}
