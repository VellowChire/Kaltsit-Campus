package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: loaded from: classes5.dex */
public class LiveCommentsView extends C13740e {

    /* JADX INFO: renamed from: MQ */
    private float f59199MQ;

    /* JADX INFO: renamed from: ZF */
    private Paint f59200ZF;

    /* JADX INFO: renamed from: ZG */
    private Matrix f59201ZG;

    /* JADX INFO: renamed from: ZH */
    private Shader f59202ZH;

    /* JADX INFO: renamed from: ZI */
    private int f59203ZI;

    /* JADX INFO: renamed from: ZJ */
    private int f59204ZJ;

    /* JADX INFO: renamed from: ZK */
    private boolean f59205ZK;

    /* JADX INFO: renamed from: ZL */
    private boolean f59206ZL;
    private int mTouchSlop;

    /* JADX INFO: renamed from: td */
    private static boolean m63801td() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63796a(LiveCommentsView liveCommentsView, boolean z) {
        liveCommentsView.f59205ZK = false;
        return false;
    }

    public LiveCommentsView(Context context) {
        this(context, null);
    }

    public LiveCommentsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LiveCommentsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f59199MQ = 0.0f;
        this.f59205ZK = false;
        this.f59206ZL = false;
        init();
    }

    private void init() {
        this.f59200ZF = new Paint();
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, -16777216, 0, Shader.TileMode.CLAMP);
        this.f59202ZH = linearGradient;
        this.f59200ZF.setShader(linearGradient);
        this.f59200ZF.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f59201ZG = new Matrix();
        this.f59204ZJ = C14445a.m66635a(getContext(), 30.0f);
        m63800tc();
        this.f59206ZL = true;
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        m63799tb();
    }

    /* JADX INFO: renamed from: tb */
    private void m63799tb() {
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.kwad.components.core.innerEc.live.widget.LiveCommentsView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && LiveCommentsView.this.getAdapter() != null && ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition() == LiveCommentsView.this.getAdapter().getItemCount() - 1) {
                    LiveCommentsView.m63796a(LiveCommentsView.this, false);
                }
            }
        });
    }

    /* JADX INFO: renamed from: tc */
    private void m63800tc() {
        if (m63801td()) {
            setLayerType(2, null);
        }
    }

    public void setCustomFadingEdgeTop(int i) {
        if (this.f59203ZI == i || this.f59204ZJ <= 0) {
            return;
        }
        this.f59203ZI = i;
        postInvalidate();
    }

    public int getCustomFadingEdgeTop() {
        return this.f59203ZI;
    }

    public void setCustomFadingEdgeLength(int i) {
        this.f59204ZJ = i;
    }

    /* JADX INFO: renamed from: c */
    private void m63798c(Canvas canvas) {
        int i = this.f59203ZI;
        int width = getWidth();
        this.f59201ZG.setScale(1.0f, this.f59204ZJ);
        this.f59201ZG.postTranslate(0.0f, i);
        this.f59202ZH.setLocalMatrix(this.f59201ZG);
        this.f59200ZF.setShader(this.f59202ZH);
        canvas.drawRect(0.0f, 0.0f, width, i + r2, this.f59200ZF);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (!this.f59206ZL) {
            return m63797bj(i);
        }
        if (this.f59205ZK) {
            return m63797bj(i);
        }
        if (i < 0) {
            return m63797bj(i);
        }
        return false;
    }

    /* JADX INFO: renamed from: bj */
    private boolean m63797bj(int i) {
        return super.canScrollVertically(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f59204ZJ <= 0 || !m63801td()) {
            return;
        }
        m63798c(canvas);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f59206ZL) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f59199MQ = motionEvent.getY();
        } else if (action == 2 && motionEvent.getY() - this.f59199MQ >= this.mTouchSlop) {
            this.f59205ZK = true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.f59205ZK) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return zOnTouchEvent;
    }
}
