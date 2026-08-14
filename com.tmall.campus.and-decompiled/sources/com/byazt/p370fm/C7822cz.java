package com.byazt.p370fm;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fm.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C7822cz {

    /* JADX INFO: renamed from: a */
    public float f33448a;

    /* JADX INFO: renamed from: fo */
    public float f33450fo;

    /* JADX INFO: renamed from: g */
    public float f33451g;

    /* JADX INFO: renamed from: t */
    public float f33458t;

    /* JADX INFO: renamed from: vf */
    public View f33459vf;

    /* JADX INFO: renamed from: y */
    public float f33461y;

    /* JADX INFO: renamed from: z */
    public float f33462z;

    /* JADX INFO: renamed from: dt */
    public float f33449dt = 0.0f;

    /* JADX INFO: renamed from: i */
    public float f33453i = 0.0f;

    /* JADX INFO: renamed from: w */
    public float f33460w = 0.0f;

    /* JADX INFO: renamed from: mj */
    public float f33457mj = 0.0f;

    /* JADX INFO: renamed from: l */
    public boolean f33455l = false;

    /* JADX INFO: renamed from: ju */
    public boolean f33454ju = false;

    /* JADX INFO: renamed from: h */
    public boolean f33452h = false;

    /* JADX INFO: renamed from: lg */
    public boolean f33456lg = false;

    public C7822cz(View view) {
        this.f33459vf = view;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34509vf(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f33449dt = motionEvent.getX();
            this.f33453i = motionEvent.getY();
            return false;
        }
        if (action != 2) {
            return false;
        }
        this.f33460w = motionEvent.getX();
        this.f33457mj = motionEvent.getY();
        if (Math.abs(this.f33460w - this.f33449dt) < 5.0f || Math.abs(this.f33457mj - this.f33453i) < 5.0f) {
            this.f33456lg = false;
            return false;
        }
        this.f33456lg = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m34508a(MotionEvent motionEvent) {
        this.f33448a = ((ViewGroup) this.f33459vf.getParent()).getWidth();
        this.f33458t = ((ViewGroup) this.f33459vf.getParent()).getHeight();
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                this.f33454ju = false;
                this.f33452h = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = x - this.f33449dt;
                float f2 = y - this.f33453i;
                this.f33461y = this.f33459vf.getLeft() + f;
                this.f33451g = this.f33459vf.getTop() + f2;
                this.f33450fo = this.f33459vf.getRight() + f;
                this.f33462z = this.f33459vf.getBottom() + f2;
                if (this.f33461y < 0.0f) {
                    this.f33452h = true;
                    this.f33461y = 0.0f;
                    this.f33450fo = this.f33459vf.getWidth() + 0.0f;
                }
                float f3 = this.f33450fo;
                float f4 = this.f33448a;
                if (f3 > f4) {
                    this.f33454ju = true;
                    this.f33450fo = f4;
                    this.f33461y = f4 - this.f33459vf.getWidth();
                }
                if (this.f33451g < 0.0f) {
                    this.f33451g = 0.0f;
                    this.f33462z = 0.0f + this.f33459vf.getHeight();
                }
                float f5 = this.f33462z;
                float f6 = this.f33458t;
                if (f5 > f6) {
                    this.f33462z = f6;
                    this.f33451g = f6 - this.f33459vf.getHeight();
                }
                this.f33459vf.offsetLeftAndRight((int) f);
                this.f33459vf.offsetTopAndBottom((int) f2);
                if (this.f33452h) {
                    View view = this.f33459vf;
                    view.offsetLeftAndRight(-view.getLeft());
                }
                if (this.f33454ju) {
                    this.f33459vf.offsetLeftAndRight((int) (this.f33448a - r7.getRight()));
                }
            }
        } else {
            if (!this.f33456lg) {
                return false;
            }
            if (((int) motionEvent.getRawX()) > this.f33448a / 2.0f) {
                this.f33455l = false;
                this.f33459vf.animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(this.f33448a - this.f33459vf.getWidth()).start();
                this.f33459vf.offsetLeftAndRight((int) (this.f33448a - r7.getRight()));
            } else {
                this.f33455l = true;
                this.f33459vf.animate().setInterpolator(new DecelerateInterpolator()).setDuration(300L).x(0.0f).start();
                View view2 = this.f33459vf;
                view2.offsetLeftAndRight(-view2.getLeft());
            }
            this.f33459vf.invalidate();
        }
        return true;
    }
}
