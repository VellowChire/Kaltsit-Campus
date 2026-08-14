package com.byazt.p505ln;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ln.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8812g extends TouchDelegate {

    /* JADX INFO: renamed from: a */
    public Rect f39076a;

    /* JADX INFO: renamed from: dt */
    public boolean f39077dt;

    /* JADX INFO: renamed from: i */
    public int f39078i;

    /* JADX INFO: renamed from: t */
    public Rect f39079t;

    /* JADX INFO: renamed from: vf */
    public View f39080vf;

    public C8812g(Rect rect, View view) {
        super(rect, view);
        this.f39076a = rect;
        this.f39078i = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        Rect rect2 = new Rect(rect);
        this.f39079t = rect2;
        int i = this.f39078i;
        rect2.inset(-i, -i);
        this.f39080vf = view;
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zContains;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 2) {
                boolean z = this.f39077dt;
                zContains = z ? this.f39079t.contains(x, y) : true;
                z = z;
            } else if (action != 3) {
                zContains = true;
                z = false;
            } else {
                boolean z2 = this.f39077dt;
                this.f39077dt = false;
                z = z2;
                zContains = true;
            }
        } else if (this.f39076a.contains(x, y)) {
            this.f39077dt = true;
            zContains = true;
        } else {
            this.f39077dt = false;
            zContains = true;
            z = false;
        }
        if (!z) {
            return false;
        }
        View view = this.f39080vf;
        if (zContains) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            float f = -(this.f39078i * 2);
            motionEvent.setLocation(f, f);
        }
        if (view.getVisibility() == 0) {
            return view.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}
