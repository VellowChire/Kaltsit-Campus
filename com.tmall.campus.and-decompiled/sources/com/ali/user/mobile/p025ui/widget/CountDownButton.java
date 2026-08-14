package com.ali.user.mobile.p025ui.widget;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.ali.user.mobile.p025ui.C2956R;

/* JADX INFO: loaded from: classes.dex */
public class CountDownButton extends AppCompatButton {
    private boolean isCountDowning;
    protected CountListener mCountListener;
    protected int mGetCodeTitleRes;
    protected int mTickTitleRes;
    private TimeCountDown mTimeCountDown;

    public interface CountListener {
        void onTick(long j);
    }

    public CountDownButton(Context context) {
        super(context);
        this.isCountDowning = false;
    }

    public CountDownButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isCountDowning = false;
    }

    public void startCountDown(long j, long j2) {
        TimeCountDown timeCountDown = new TimeCountDown(j, j2);
        this.mTimeCountDown = timeCountDown;
        timeCountDown.start();
        this.isCountDowning = true;
    }

    public void setTickListener(CountListener countListener) {
        this.mCountListener = countListener;
    }

    public void cancelCountDown() {
        TimeCountDown timeCountDown = this.mTimeCountDown;
        if (timeCountDown != null) {
            timeCountDown.cancel();
        }
        this.isCountDowning = false;
    }

    public class TimeCountDown extends CountDownTimer {
        public TimeCountDown(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(final long j) {
            final long j2 = (j / 1000) + 1;
            CountDownButton.this.post(new Runnable() { // from class: com.ali.user.mobile.ui.widget.CountDownButton.TimeCountDown.1
                @Override // java.lang.Runnable
                public void run() {
                    CountDownButton countDownButton = CountDownButton.this;
                    if (countDownButton.mTickTitleRes != 0) {
                        countDownButton.setText(countDownButton.getResources().getString(CountDownButton.this.mTickTitleRes, String.valueOf(j2)));
                    } else {
                        countDownButton.setText(String.valueOf(j2) + CountDownButton.this.getContext().getString(C2956R.string.aliuser_signup_verification_reGetCode));
                    }
                    CountDownButton.this.setEnabled(false);
                    CountListener countListener = CountDownButton.this.mCountListener;
                    if (countListener != null) {
                        countListener.onTick(j);
                    }
                }
            });
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CountDownButton.this.post(new Runnable() { // from class: com.ali.user.mobile.ui.widget.CountDownButton.TimeCountDown.2
                @Override // java.lang.Runnable
                public void run() {
                    CountDownButton countDownButton = CountDownButton.this;
                    if (countDownButton.mGetCodeTitleRes != 0) {
                        countDownButton.setText(countDownButton.getContext().getString(CountDownButton.this.mGetCodeTitleRes));
                    } else {
                        countDownButton.setText(countDownButton.getContext().getString(C2956R.string.aliuser_signup_verification_getCode));
                    }
                    CountDownButton.this.setEnabled(true);
                }
            });
            CountDownButton.this.isCountDowning = false;
        }
    }

    public void setGetCodeTitle(int i) {
        this.mGetCodeTitleRes = i;
    }

    public void setTickTitleRes(int i) {
        this.mTickTitleRes = i;
    }

    public boolean isCountDowning() {
        return this.isCountDowning;
    }
}
