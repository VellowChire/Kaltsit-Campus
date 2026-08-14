package com.smartdigimkt.sdk.basead.p1406ui.animplayerview.redpacket;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.smartdigimkt.p1415u1.InterfaceC19012l;
import com.smartdigimkt.p1421v1.C19101a;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RedPacketAnimatorView extends FrameLayout implements InterfaceC19012l, Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final RedPacketView f69551a;

    /* JADX INFO: renamed from: b */
    public ObjectAnimator f69552b;

    /* JADX INFO: renamed from: c */
    public Bitmap f69553c;

    /* JADX INFO: renamed from: d */
    public boolean f69554d;

    /* JADX INFO: renamed from: e */
    public boolean f69555e;

    /* JADX INFO: renamed from: f */
    public int f69556f;

    /* JADX INFO: renamed from: g */
    public final Handler f69557g;

    public RedPacketAnimatorView(Context context) {
        this(context, null);
    }

    private ViewGroup.LayoutParams getRedPacketViewLayoutParams() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    /* JADX INFO: renamed from: a */
    public final void m77813a() {
        RedPacketView redPacketView = this.f69551a;
        if (redPacketView == null) {
            return;
        }
        redPacketView.setTranslationY(-this.f69556f);
        if (this.f69552b == null) {
            this.f69551a.setVisibility(0);
            this.f69551a.initRedPacketList(this.f69553c);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69551a, "translationY", -r3, this.f69556f);
            this.f69552b = objectAnimatorOfFloat;
            objectAnimatorOfFloat.addListener(new C19101a(this));
            this.f69552b.setRepeatCount(0);
            this.f69552b.setDuration(4000L);
            this.f69552b.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator = this.f69552b;
        if (objectAnimator != null && !objectAnimator.isStarted()) {
            this.f69552b.start();
        }
        this.f69554d = true;
        this.f69555e = false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 100) {
            return false;
        }
        m77813a();
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f69556f = getMeasuredHeight();
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void pause() {
        Handler handler = this.f69557g;
        if (handler != null) {
            handler.removeMessages(100);
        }
        ObjectAnimator objectAnimator = this.f69552b;
        if (objectAnimator != null) {
            objectAnimator.pause();
        }
    }

    public void release() {
        if (this.f69555e) {
            return;
        }
        stop();
        RedPacketView redPacketView = this.f69551a;
        if (redPacketView != null) {
            redPacketView.release();
        }
        this.f69555e = true;
    }

    public void resume() {
        ObjectAnimator objectAnimator = this.f69552b;
        if (objectAnimator != null) {
            if (objectAnimator.isPaused()) {
                this.f69552b.resume();
            } else {
                m77813a();
            }
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void setBitmapResources(List<Bitmap> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f69553c = list.get(0);
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void start() {
        if (this.f69554d) {
            resume();
            return;
        }
        Handler handler = this.f69557g;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(100, 500L);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void stop() {
        RedPacketView redPacketView = this.f69551a;
        if (redPacketView != null) {
            redPacketView.setTranslationY(-this.f69556f);
        }
        ObjectAnimator objectAnimator = this.f69552b;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.f69552b.cancel();
            this.f69552b = null;
        }
        Handler handler = this.f69557g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f69554d = false;
    }

    public RedPacketAnimatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RedPacketAnimatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69554d = false;
        this.f69555e = false;
        this.f69557g = new Handler(Looper.getMainLooper(), this);
        setClipChildren(false);
        RedPacketView redPacketView = new RedPacketView(getContext());
        this.f69551a = redPacketView;
        addView(redPacketView, getRedPacketViewLayoutParams());
        redPacketView.setVisibility(4);
    }
}
