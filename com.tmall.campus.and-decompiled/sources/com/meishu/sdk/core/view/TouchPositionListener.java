package com.meishu.sdk.core.view;

import android.view.MotionEvent;
import android.view.View;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.IAd;
import com.meishu.sdk.core.utils.C16099m;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public class TouchPositionListener {
    private static final int CLICK_THRESHOLD = 5;
    private static final String TAG = "TouchPositionListener";

    /* JADX INFO: renamed from: ad */
    private IAd f60379ad;
    private float downX;
    private float downY;

    public static class TouchPosition {
        private Timestamp downTime;
        private int downX;
        private int downY;
        private Timestamp touchTime;
        private Timestamp upTime;
        private int upX;
        private int upY;

        public Timestamp getDownTime() {
            return this.downTime;
        }

        public int getDownX() {
            try {
                return (int) C16099m.m71931b(AdSdk.getContext(), this.downX);
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }

        public int getDownY() {
            try {
                return (int) C16099m.m71931b(AdSdk.getContext(), this.downY);
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }

        public Timestamp getTouchTime() {
            return this.touchTime;
        }

        public Timestamp getUpTime() {
            return this.upTime;
        }

        public int getUpX() {
            try {
                return (int) C16099m.m71931b(AdSdk.getContext(), this.upX);
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }

        public int getUpY() {
            try {
                return (int) C16099m.m71931b(AdSdk.getContext(), this.upY);
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }

        public void setDownTime(Timestamp timestamp) {
            this.downTime = timestamp;
        }

        public void setDownX(int i) {
            this.downX = i;
        }

        public void setDownY(int i) {
            this.downY = i;
        }

        public void setTouchTime(Timestamp timestamp) {
            this.touchTime = timestamp;
        }

        public void setUpTime(Timestamp timestamp) {
            this.upTime = timestamp;
        }

        public void setUpX(int i) {
            this.upX = i;
        }

        public void setUpY(int i) {
            this.upY = i;
        }

        public String toString() {
            StringBuilder sbM71655a = C15897a.m71655a("{downX: ");
            sbM71655a.append(this.downX);
            sbM71655a.append(", downY: ");
            sbM71655a.append(this.downY);
            sbM71655a.append(", upX: ");
            sbM71655a.append(this.upX);
            sbM71655a.append(", upY: ");
            sbM71655a.append(this.upY);
            sbM71655a.append(", touchTime: ");
            sbM71655a.append(this.touchTime);
            sbM71655a.append(C3781i.f5608d);
            return sbM71655a.toString();
        }
    }

    public TouchPositionListener(IAd iAd) {
        this.f60379ad = iAd;
    }

    public boolean isClickEvent(float f, float f2) {
        return Math.abs(f - this.downX) < 5.0f && Math.abs(f2 - this.downY) < 5.0f;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        try {
            TouchPosition touchPosition = this.f60379ad.getTouchData().getTouchPosition();
            if (touchPosition == null) {
                touchPosition = new TouchPosition();
                this.f60379ad.getTouchData().setTouchPosition(touchPosition);
            }
            if (motionEvent.getAction() != 0) {
                if (motionEvent.getAction() != 1) {
                    return false;
                }
                touchPosition.upX = (int) motionEvent.getX();
                touchPosition.upY = (int) motionEvent.getY();
                touchPosition.upTime = new Timestamp(System.currentTimeMillis());
                return false;
            }
            touchPosition.downX = (int) motionEvent.getX();
            touchPosition.downY = (int) motionEvent.getY();
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            touchPosition.touchTime = timestamp;
            touchPosition.downTime = timestamp;
            this.downX = motionEvent.getX();
            this.downY = motionEvent.getY();
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
