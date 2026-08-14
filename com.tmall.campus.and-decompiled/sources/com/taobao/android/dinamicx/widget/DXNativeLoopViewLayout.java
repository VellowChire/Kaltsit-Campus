package com.taobao.android.dinamicx.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import java.util.LinkedList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeLoopViewLayout extends DXNativeFrameLayout {
    private static final int INVALID_PAGE_INDEX = -1;
    public static final int LAYER_ORDER_NORMAL = 0;
    public static final int LAYER_ORDER_REVERSE = 1;
    private AbstractAdapter mAdapter;
    private int mCurPageIndex;
    private ViewHolder mCurViewHolder;
    private int mLayerOrder;
    private AbstractLoopViewLayoutLifecycleListener mLifecycleListener;
    private ViewHolder mNextViewHolder;
    private ViewHolder mPreViewHolder;
    private RecyclerViewPool mRecyclerViewPool;
    private Rect mTouchDelegateRect;
    private final BroadcastReceiver screenOnOffReceiver;

    public static abstract class AbstractLoopViewLayoutLifecycleListener {
        public abstract void onScreenOff();

        public abstract void onScreenOn();

        public abstract void onWindowVisibilityChanged(int i);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public DXNativeLoopViewLayout(@NonNull Context context) {
        super(context);
        this.mRecyclerViewPool = new RecyclerViewPool();
        this.mTouchDelegateRect = new Rect();
        this.screenOnOffReceiver = new BroadcastReceiver() { // from class: com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    DXNativeLoopViewLayout.this.onScreenOff();
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    DXNativeLoopViewLayout.this.onScreenOn();
                }
            }
        };
    }

    public DXNativeLoopViewLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRecyclerViewPool = new RecyclerViewPool();
        this.mTouchDelegateRect = new Rect();
        this.screenOnOffReceiver = new BroadcastReceiver() { // from class: com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    DXNativeLoopViewLayout.this.onScreenOff();
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    DXNativeLoopViewLayout.this.onScreenOn();
                }
            }
        };
    }

    public DXNativeLoopViewLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRecyclerViewPool = new RecyclerViewPool();
        this.mTouchDelegateRect = new Rect();
        this.screenOnOffReceiver = new BroadcastReceiver() { // from class: com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    DXNativeLoopViewLayout.this.onScreenOff();
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    DXNativeLoopViewLayout.this.onScreenOn();
                }
            }
        };
    }

    public void bindData(int i, int i2, AbstractAdapter abstractAdapter, int i3, int i4) {
        reset();
        this.mTouchDelegateRect.set(0, 0, i, i2);
        this.mAdapter = abstractAdapter;
        this.mCurPageIndex = i3;
        this.mLayerOrder = i4 == 1 ? 1 : 0;
        if (abstractAdapter == null || abstractAdapter.getItemCount() == 0 || this.mCurPageIndex == -1) {
            return;
        }
        this.mCurViewHolder = getCurPageViewHolder();
        if (abstractAdapter.getItemCount() == 1) {
            addView(this.mCurViewHolder.itemView);
        } else {
            ViewHolder nextPageViewHolder = getNextPageViewHolder();
            this.mNextViewHolder = nextPageViewHolder;
            nextPageViewHolder.itemView.setVisibility(4);
            if (this.mLayerOrder == 0) {
                addView(this.mCurViewHolder.itemView);
                addView(this.mNextViewHolder.itemView);
            } else {
                addView(this.mNextViewHolder.itemView);
                addView(this.mCurViewHolder.itemView);
            }
        }
        setTouchDelegate(new TouchDelegate(this.mTouchDelegateRect, this.mCurViewHolder.itemView));
    }

    public void setLifecycleListener(AbstractLoopViewLayoutLifecycleListener abstractLoopViewLayoutLifecycleListener) {
        this.mLifecycleListener = abstractLoopViewLayoutLifecycleListener;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        AbstractLoopViewLayoutLifecycleListener abstractLoopViewLayoutLifecycleListener = this.mLifecycleListener;
        if (abstractLoopViewLayoutLifecycleListener != null) {
            abstractLoopViewLayoutLifecycleListener.onWindowVisibilityChanged(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context applicationContext = getContext().getApplicationContext();
        try {
            applicationContext.unregisterReceiver(this.screenOnOffReceiver);
        } catch (Throwable unused) {
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            applicationContext.registerReceiver(this.screenOnOffReceiver, intentFilter);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            getContext().getApplicationContext().unregisterReceiver(this.screenOnOffReceiver);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenOn() {
        AbstractLoopViewLayoutLifecycleListener abstractLoopViewLayoutLifecycleListener = this.mLifecycleListener;
        if (abstractLoopViewLayoutLifecycleListener != null) {
            abstractLoopViewLayoutLifecycleListener.onScreenOn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenOff() {
        AbstractLoopViewLayoutLifecycleListener abstractLoopViewLayoutLifecycleListener = this.mLifecycleListener;
        if (abstractLoopViewLayoutLifecycleListener != null) {
            abstractLoopViewLayoutLifecycleListener.onScreenOff();
        }
    }

    public void roll() {
        AbstractAdapter abstractAdapter = this.mAdapter;
        if (abstractAdapter == null || abstractAdapter.getItemCount() < 3 || this.mCurPageIndex == -1) {
            return;
        }
        ViewHolder viewHolder = this.mPreViewHolder;
        if (viewHolder != null) {
            removeView(viewHolder.itemView);
            this.mRecyclerViewPool.putRecycledView(this.mPreViewHolder);
            this.mPreViewHolder = null;
        }
        this.mPreViewHolder = this.mCurViewHolder;
        ViewHolder viewHolder2 = this.mNextViewHolder;
        this.mCurViewHolder = viewHolder2;
        viewHolder2.itemView.setVisibility(0);
        this.mCurPageIndex++;
        ViewHolder nextPageViewHolder = getNextPageViewHolder();
        this.mNextViewHolder = nextPageViewHolder;
        nextPageViewHolder.itemView.setVisibility(4);
        if (this.mLayerOrder == 0) {
            addView(this.mNextViewHolder.itemView);
        } else {
            addView(this.mNextViewHolder.itemView, 0);
        }
        setTouchDelegate(new TouchDelegate(this.mTouchDelegateRect, this.mCurViewHolder.itemView));
    }

    private ViewHolder getCurPageViewHolder() {
        return getPageViewHolder(this.mCurPageIndex);
    }

    private ViewHolder getNextPageViewHolder() {
        return getPageViewHolder(this.mCurPageIndex + 1);
    }

    private ViewHolder getPageViewHolder(int i) {
        int itemViewType = this.mAdapter.getItemViewType(i);
        ViewHolder recycledView = this.mRecyclerViewPool.getRecycledView(itemViewType);
        if (recycledView == null) {
            recycledView = this.mAdapter.createViewHolder(this, itemViewType);
        }
        this.mAdapter.bindViewHolder(recycledView, i);
        return recycledView;
    }

    private void reset() {
        removeAllViews();
        ViewHolder viewHolder = this.mCurViewHolder;
        if (viewHolder != null) {
            this.mRecyclerViewPool.putRecycledView(viewHolder);
        }
        ViewHolder viewHolder2 = this.mNextViewHolder;
        if (viewHolder2 != null) {
            this.mRecyclerViewPool.putRecycledView(viewHolder2);
        }
        ViewHolder viewHolder3 = this.mPreViewHolder;
        if (viewHolder3 != null) {
            this.mRecyclerViewPool.putRecycledView(viewHolder3);
        }
        this.mNextViewHolder = null;
        this.mCurViewHolder = null;
        this.mPreViewHolder = null;
        this.mCurPageIndex = -1;
    }

    public static class RecyclerViewPool {
        private static final int TYPE_CACHED_MAX_SIZE = 3;
        private WeakHashMap<Integer, List<ViewHolder>> type2Holder = new WeakHashMap<>();

        public ViewHolder getRecycledView(int i) {
            List<ViewHolder> list = this.type2Holder.get(Integer.valueOf(i));
            if (list == null || list.isEmpty()) {
                return null;
            }
            return list.remove(0);
        }

        public void putRecycledView(ViewHolder viewHolder) {
            List<ViewHolder> linkedList = this.type2Holder.get(Integer.valueOf(viewHolder.mItemViewType));
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                this.type2Holder.put(Integer.valueOf(viewHolder.mItemViewType), linkedList);
            }
            if (linkedList.size() >= 3) {
                return;
            }
            linkedList.add(viewHolder);
        }
    }

    public static abstract class AbstractAdapter<VH extends ViewHolder, Node extends DXWidgetNode> {
        public abstract int getItemCount();

        public int getItemViewType(int i) {
            return 0;
        }

        public abstract void onBindViewHolder(VH vh, int i);

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i);

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            VH vh = (VH) onCreateViewHolder(viewGroup, i);
            vh.mItemViewType = i;
            return vh;
        }

        public final void bindViewHolder(VH vh, int i) {
            onBindViewHolder(vh, i);
        }
    }

    public static class ViewHolder {
        public final View itemView;
        int mItemViewType;

        public ViewHolder(View view) {
            this.itemView = view;
        }
    }
}
