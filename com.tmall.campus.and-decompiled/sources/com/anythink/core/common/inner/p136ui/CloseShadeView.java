package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class CloseShadeView extends View {

    /* JADX INFO: renamed from: a */
    private final String f14213a;

    /* JADX INFO: renamed from: b */
    private boolean f14214b;

    /* JADX INFO: renamed from: c */
    private View.OnClickListener f14215c;

    /* JADX INFO: renamed from: d */
    private View.OnTouchListener f14216d;

    public CloseShadeView(Context context) {
        this(context, null);
    }

    public CloseShadeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloseShadeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14213a = CloseShadeView.class.getSimpleName();
        this.f14214b = false;
        setClickable(true);
    }

    /* JADX INFO: renamed from: a */
    private void m11126a() {
        setClickable(true);
    }

    public boolean isTouch() {
        return this.f14214b;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f14215c = onClickListener;
        super.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.CloseShadeView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CloseShadeView.m11128a(CloseShadeView.this);
                if (CloseShadeView.this.f14215c != null) {
                    CloseShadeView.this.f14215c.onClick(view);
                }
            }
        });
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f14216d = onTouchListener;
        super.setOnTouchListener(new View.OnTouchListener() { // from class: com.anythink.core.common.inner.ui.CloseShadeView.2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                CloseShadeView.m11129a(CloseShadeView.this, motionEvent);
                if (CloseShadeView.this.f14216d != null) {
                    return CloseShadeView.this.f14216d.onTouch(view, motionEvent);
                }
                return false;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m11131b() {
        this.f14214b = true;
        m11133c();
    }

    /* JADX INFO: renamed from: c */
    private void m11133c() {
        if (getVisibility() != 8) {
            setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11127a(MotionEvent motionEvent) {
        this.f14214b = true;
        if (motionEvent.getAction() != 0) {
            return;
        }
        m11133c();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11128a(CloseShadeView closeShadeView) {
        closeShadeView.f14214b = true;
        closeShadeView.m11133c();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11129a(CloseShadeView closeShadeView, MotionEvent motionEvent) {
        closeShadeView.f14214b = true;
        if (motionEvent.getAction() != 0) {
            return;
        }
        closeShadeView.m11133c();
    }
}
