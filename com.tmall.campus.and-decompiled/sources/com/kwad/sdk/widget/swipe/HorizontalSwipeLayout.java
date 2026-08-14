package com.kwad.sdk.widget.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class HorizontalSwipeLayout extends FrameLayout {
    private int ahL;
    private AbstractC15655a btN;
    private List<InterfaceC15654a> btO;

    /* JADX INFO: renamed from: hQ */
    private float f59731hQ;

    /* JADX INFO: renamed from: hR */
    private float f59732hR;
    private int mTouchSlop;

    /* JADX INFO: renamed from: com.kwad.sdk.widget.swipe.HorizontalSwipeLayout$a */
    public interface InterfaceC15654a {
        /* JADX INFO: renamed from: sh */
        void mo63609sh();

        /* JADX INFO: renamed from: si */
        void mo63610si();
    }

    public HorizontalSwipeLayout(@NonNull Context context) {
        super(context);
        this.ahL = 0;
        this.btO = new CopyOnWriteArrayList();
        init(context);
    }

    public HorizontalSwipeLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ahL = 0;
        this.btO = new CopyOnWriteArrayList();
        init(context);
    }

    public HorizontalSwipeLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ahL = 0;
        this.btO = new CopyOnWriteArrayList();
        init(context);
    }

    private void init(Context context) {
        this.mTouchSlop = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    public void setTouchDetector(AbstractC15655a abstractC15655a) {
        this.btN = abstractC15655a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m71536a(@NonNull InterfaceC15654a interfaceC15654a) {
        this.btO.add(interfaceC15654a);
    }

    public synchronized List<InterfaceC15654a> getOnSwipedListeners() {
        return this.btO;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m71537b(InterfaceC15654a interfaceC15654a) {
        this.btO.remove(interfaceC15654a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        List<InterfaceC15654a> list = this.btO;
        if (list != null && !list.isEmpty()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 1 || action == 3) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC15655a abstractC15655a = this.btN;
        if (abstractC15655a != null && abstractC15655a.m71540b(this, motionEvent)) {
            C14994c.m68247d("HorizontalSwipeLayout", "onInterceptTouchEvent true");
            return true;
        }
        List<InterfaceC15654a> list = this.btO;
        if (list == null || list.isEmpty() || !m71534k(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC15655a abstractC15655a = this.btN;
        if (abstractC15655a != null && abstractC15655a.m71541c(this, motionEvent)) {
            C14994c.m68247d("HorizontalSwipeLayout", "handlerTouchEvent true");
            return true;
        }
        List<InterfaceC15654a> list = this.btO;
        if (list == null || list.isEmpty() || !m71535l(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    private boolean m71534k(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f59731hQ = motionEvent.getX();
            this.f59732hR = motionEvent.getY();
            this.ahL = 0;
            C14994c.m68247d("HorizontalSwipeLayout", "onInterceptTouchEvent ACTION_DOWN mInitialMotionX=" + this.f59731hQ);
        } else if (action == 1) {
            this.ahL = 0;
            C14994c.m68247d("HorizontalSwipeLayout", "onInterceptTouchEvent ACTION_UP");
        } else if (action == 2) {
            float x = motionEvent.getX() - this.f59731hQ;
            float fAbs = Math.abs(x);
            float fAbs2 = Math.abs(motionEvent.getY() - this.f59732hR);
            if (fAbs > this.mTouchSlop && fAbs > fAbs2) {
                if (x > 0.0f) {
                    this.ahL = 1;
                } else {
                    this.ahL = 2;
                }
            }
            C14994c.m68247d("HorizontalSwipeLayout", "onInterceptTouchEvent ACTION_MOVE mDragState=" + this.ahL + "--dx=" + x);
        } else if (action == 3) {
            this.ahL = 0;
        }
        return this.ahL != 0;
    }

    /* JADX INFO: renamed from: l */
    private boolean m71535l(MotionEvent motionEvent) {
        int i;
        int action = motionEvent.getAction();
        if (action == 0) {
            C14994c.m68247d("HorizontalSwipeLayout", "onTouchEvent ACTION_DOWN mInitialMotionX=" + this.f59731hQ);
        } else if (action == 1) {
            C14994c.m68247d("HorizontalSwipeLayout", "onTouchEvent ACTION_UP mDragState=" + this.ahL);
            List<InterfaceC15654a> list = this.btO;
            if (list != null && !list.isEmpty() && (i = this.ahL) != 0) {
                if (i == 1) {
                    m71533XQ();
                } else if (i == 2) {
                    m71532XP();
                }
            }
            this.ahL = 0;
        } else if (action == 2) {
            float x = motionEvent.getX() - this.f59731hQ;
            float fAbs = Math.abs(x);
            float fAbs2 = Math.abs(motionEvent.getY() - this.f59732hR);
            if (this.ahL == 0 && fAbs > this.mTouchSlop && fAbs > fAbs2) {
                if (x > 0.0f) {
                    this.ahL = 1;
                } else {
                    this.ahL = 2;
                }
            }
            C14994c.m68247d("HorizontalSwipeLayout", "onTouchEvent ACTION_MOVE mDragState=" + this.ahL + "--dx=" + x);
        } else if (action == 3) {
            this.ahL = 0;
        }
        return this.ahL != 0;
    }

    /* JADX INFO: renamed from: XP */
    private synchronized void m71532XP() {
        Iterator<InterfaceC15654a> it = this.btO.iterator();
        while (it.hasNext()) {
            it.next().mo63610si();
        }
    }

    /* JADX INFO: renamed from: XQ */
    private synchronized void m71533XQ() {
        Iterator<InterfaceC15654a> it = this.btO.iterator();
        while (it.hasNext()) {
            it.next().mo63609sh();
        }
    }
}
