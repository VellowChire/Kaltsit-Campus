package com.taobao.android.dinamicx.widget.recycler.expose;

import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeDistinctCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeFilterCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeStayCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeViewVisibleCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IRepeatExposeCallback;

/* JADX INFO: loaded from: classes6.dex */
public class ExposeHelperBuilder {
    private IExposeDistinctCallback mDistinctCallback;
    private final IExposeCallback mExposeCallback;
    private IExposeFilterCallback mFilterCallback;
    private IRepeatExposeCallback mRepeatExposeCallback;
    private IExposeStayCallback mStayCallback;
    private IExposeViewVisibleCallback mVisibleCallback;

    /* JADX INFO: renamed from: rv */
    private final RecyclerView f71240rv;
    private long delay = 500;
    private REPEAT_MODE repeatMode = REPEAT_MODE.NONE;

    public enum REPEAT_MODE {
        NONE,
        CELL_REPEAT
    }

    public ExposeHelperBuilder(RecyclerView recyclerView, IExposeCallback iExposeCallback) {
        this.f71240rv = recyclerView;
        this.mExposeCallback = iExposeCallback;
    }

    public ExposeHelper build() {
        return new ExposeHelper(this.f71240rv, this);
    }

    public ExposeHelperBuilder timeFactor(long j) {
        this.delay = j;
        return this;
    }

    public ExposeHelperBuilder distinct(IExposeDistinctCallback iExposeDistinctCallback) {
        this.mDistinctCallback = iExposeDistinctCallback;
        return this;
    }

    public ExposeHelperBuilder filter(IExposeFilterCallback iExposeFilterCallback) {
        this.mFilterCallback = iExposeFilterCallback;
        return this;
    }

    public ExposeHelperBuilder spaceFactor(final float f) {
        this.mVisibleCallback = new IExposeViewVisibleCallback() { // from class: com.taobao.android.dinamicx.widget.recycler.expose.ExposeHelperBuilder.1
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeViewVisibleCallback
            public float visiblePercent() {
                return f;
            }
        };
        return this;
    }

    public IRepeatExposeCallback getRepeatExposeCallback() {
        return this.mRepeatExposeCallback;
    }

    public REPEAT_MODE getRepeatMode() {
        return this.repeatMode;
    }

    public ExposeHelperBuilder repeatExposeCallback(REPEAT_MODE repeat_mode, IRepeatExposeCallback iRepeatExposeCallback) {
        this.repeatMode = repeat_mode;
        if (repeat_mode != REPEAT_MODE.NONE) {
            this.mRepeatExposeCallback = iRepeatExposeCallback;
        }
        return this;
    }

    public ExposeHelperBuilder exposeStay(IExposeStayCallback iExposeStayCallback) {
        this.mStayCallback = iExposeStayCallback;
        return this;
    }

    public IExposeDistinctCallback getDistinctCallback() {
        return this.mDistinctCallback;
    }

    public IExposeStayCallback getStayCallback() {
        return this.mStayCallback;
    }

    public IExposeFilterCallback getFilterCallback() {
        return this.mFilterCallback;
    }

    public IExposeCallback getExposeCallback() {
        return this.mExposeCallback;
    }

    public IExposeViewVisibleCallback getVisibleCallback() {
        return this.mVisibleCallback;
    }

    public long getDelay() {
        return this.delay;
    }
}
