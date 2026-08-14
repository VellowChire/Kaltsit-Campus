package com.taobao.android.dinamicx.widget.recycler;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXRecyclerEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.util.JSONUtils;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollListener extends RecyclerView.OnScrollListener {
    private int androidSupport;
    private RecyclerView.OnScrollListener extraOnScrollListener;
    boolean limitedEdgeChecked;
    long mLastScrollTime;
    int offsetX;
    int offsetY;
    private DXRecyclerLayout recyclerLayout;
    private ScrollControlConfig scrollControlConfig;
    double speedRatio;
    int vectorOffsetY;
    int oldState = 0;
    int lastDy = -1;
    int computeVerticalScrollOffsetStart = 0;
    int computeHorizontalScrollOffsetStart = 0;
    AnchorState anchorState = AnchorState.NONE;
    protected DXRecyclerEvent onScrollEvent = new DXRecyclerEvent(5288751146867425108L);

    public enum AnchorState {
        NONE,
        REACH,
        LEAVE
    }

    @Deprecated
    public ScrollListener(DXRecyclerLayout dXRecyclerLayout) {
        this.recyclerLayout = dXRecyclerLayout;
    }

    public ScrollListener(int i, DXRecyclerLayout dXRecyclerLayout) {
        this.androidSupport = i;
        this.recyclerLayout = dXRecyclerLayout;
    }

    public void setScrollControlConfig(JSONObject jSONObject, DXRuntimeContext dXRuntimeContext) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return;
        }
        this.scrollControlConfig = new ScrollControlConfig(jSONObject);
        HashMap map = new HashMap();
        this.scrollControlConfig.translateYLimited = DXScreenTool.ap2px(dXRuntimeContext.getEngine(), dXRuntimeContext.getContext(), this.scrollControlConfig.translateYLimited);
        map.put("translateYLimited", DXExprVar.ofInt(this.scrollControlConfig.translateYLimited));
        this.scrollControlConfig.anchorOffsetY = DXScreenTool.ap2px(dXRuntimeContext.getEngine(), dXRuntimeContext.getContext(), this.scrollControlConfig.anchorOffsetY);
        map.put("anchorOffsetY", DXExprVar.ofInt(this.scrollControlConfig.anchorOffsetY));
        this.onScrollEvent.setDataToArgs(map);
    }

    public void addExtraListener(RecyclerView.OnScrollListener onScrollListener) {
        this.extraOnScrollListener = onScrollListener;
    }

    private void postScrollEvent(int i, int i2) {
        this.onScrollEvent.setDeltaX(i);
        this.onScrollEvent.setDeltaY(i2);
        this.onScrollEvent.setOffsetX(this.offsetX);
        this.onScrollEvent.setOffsetY(this.offsetY);
        this.onScrollEvent.setSpeedRatio(this.speedRatio);
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
        if (dXRecyclerLayout != null) {
            this.onScrollEvent.setUserId(dXRecyclerLayout.getUserId());
            this.onScrollEvent.setSelfWidget(this.recyclerLayout);
            this.onScrollEvent.setDataToArgs();
            this.recyclerLayout.postEvent(this.onScrollEvent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int startReachedThreshold;
        int firstVisiblePos;
        this.lastDy = i2;
        this.offsetX += i;
        this.offsetY += i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.mLastScrollTime;
        if (j < 60000) {
            if ((j > 0) & (i2 != 0)) {
                this.speedRatio = ((double) Math.round(((long) (Math.abs(i2) * 1000)) / j)) / 1.0d;
            }
        }
        this.mLastScrollTime = jCurrentTimeMillis;
        if (isScrollWithControlEnable()) {
            onScrollWithControl(i, i2);
        } else {
            postScrollEvent(i, i2);
        }
        RecyclerView.OnScrollListener onScrollListener = this.extraOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrolled(recyclerView, i, i2);
        }
        if (i2 < 0 && (startReachedThreshold = this.recyclerLayout.getStartReachedThreshold()) >= 0 && (firstVisiblePos = getFirstVisiblePos()) >= 0 && firstVisiblePos <= startReachedThreshold) {
            DXLog.m78472d("ScrollListener", "滚动到顶部");
            this.recyclerLayout.postOnStartReachedEvent();
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.m78472d("ScrollListener", "dx: " + i + " dy " + i2 + " offsetY " + this.offsetY);
        }
    }

    private boolean isScrollWithControlEnable() {
        return this.scrollControlConfig != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void onScrollWithControl(int i, int i2) {
        if (this.scrollControlConfig.enableScrollEventCallback) {
            this.onScrollEvent.getArgs().remove("anchorState");
            if (i2 > 0) {
                if (this.vectorOffsetY < 0) {
                    this.vectorOffsetY = 0;
                }
                int i3 = this.vectorOffsetY;
                ScrollControlConfig scrollControlConfig = this.scrollControlConfig;
                if (i3 < scrollControlConfig.translateYLimited) {
                    this.limitedEdgeChecked = false;
                    postScrollEvent(i, i2);
                } else {
                    int i4 = this.offsetY;
                    int i5 = i4 - i2;
                    int i6 = scrollControlConfig.anchorOffsetY;
                    boolean z = (i5 < i6 || !this.limitedEdgeChecked) & scrollControlConfig.enableAnchorCallback;
                    this.limitedEdgeChecked = true;
                    if (z && i4 >= i6) {
                        AnchorState anchorState = this.anchorState;
                        AnchorState anchorState2 = AnchorState.REACH;
                        if (anchorState != anchorState2) {
                            this.anchorState = anchorState2;
                            this.onScrollEvent.getArgs().put("anchorState", DXExprVar.ofString(this.anchorState.toString().toLowerCase()));
                        }
                        postScrollEvent(i, i2);
                    }
                }
            } else {
                if (this.vectorOffsetY > 0) {
                    this.vectorOffsetY = 0;
                }
                if (this.offsetY >= 0) {
                    boolean z2 = Math.abs(this.vectorOffsetY) < Math.min(this.scrollControlConfig.translateYLimited, this.offsetY - i2);
                    ScrollControlConfig scrollControlConfig2 = this.scrollControlConfig;
                    if (scrollControlConfig2.enableAnchorCallback) {
                        int i7 = this.offsetY;
                        int i8 = i7 - i2;
                        int i9 = scrollControlConfig2.anchorOffsetY;
                        if (i8 > i9 && i7 < i9 && this.anchorState == AnchorState.REACH) {
                            this.anchorState = AnchorState.LEAVE;
                            this.onScrollEvent.getArgs().put("anchorState", DXExprVar.ofString(this.anchorState.toString().toLowerCase()));
                        } else if (z2) {
                        }
                        postScrollEvent(i, i2);
                    }
                }
            }
            this.vectorOffsetY += i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        DXRecyclerLayout dXRecyclerLayout;
        if (this.androidSupport == 0 && this.oldState == 2 && i == 0) {
            recyclerView.scrollBy(0, this.lastDy > 0 ? 1 : -1);
        }
        if (i == 0) {
            this.mLastScrollTime = 0L;
            DXRecyclerLayout dXRecyclerLayout2 = this.recyclerLayout;
            if (dXRecyclerLayout2 != null) {
                dXRecyclerLayout2.postEvent(new DXEvent(2691126191158604142L));
                this.recyclerLayout.triggerScrollToWhenScrollByFinish(recyclerView);
                DXRootView rootView = this.recyclerLayout.getDXRuntimeContext().getRootView();
                DXRuntimeContext dXRuntimeContext = this.recyclerLayout.getDXRuntimeContext();
                if (dXRuntimeContext != null && DXConfigCenter.isOpenFixNestedScrollState(dXRuntimeContext.getBizType()) && rootView != null && rootView.getDxNestedScrollerView(this.recyclerLayout.getDXRuntimeContext()) != null) {
                    rootView.getDxNestedScrollerView(this.recyclerLayout.getDXRuntimeContext()).dispatchChildScrollStateChange(i);
                }
            }
        }
        if (i == 1 && (dXRecyclerLayout = this.recyclerLayout) != null) {
            dXRecyclerLayout.postEvent(new DXEvent(9144262755562405950L));
        }
        this.oldState = i;
        RecyclerView.OnScrollListener onScrollListener = this.extraOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(recyclerView, i);
        }
    }

    public void setRecyclerLayout(DXRecyclerLayout dXRecyclerLayout) {
        this.recyclerLayout = dXRecyclerLayout;
    }

    public void reset() {
        this.oldState = 0;
        this.lastDy = -1;
        this.offsetY = 0;
        this.offsetX = 0;
        this.computeVerticalScrollOffsetStart = 0;
        this.computeHorizontalScrollOffsetStart = 0;
        resetAnchorState();
    }

    public void resetAnchorState() {
        this.vectorOffsetY = 0;
        this.limitedEdgeChecked = false;
        ScrollControlConfig scrollControlConfig = this.scrollControlConfig;
        if (scrollControlConfig != null && scrollControlConfig.enableAnchorCallback && this.anchorState == AnchorState.REACH) {
            this.onScrollEvent.getArgs().put("anchorState", DXExprVar.ofString(AnchorState.LEAVE.toString().toLowerCase()));
            postScrollEvent(0, 0);
        }
        this.anchorState = AnchorState.NONE;
    }

    public int getOffsetY() {
        return this.offsetY;
    }

    public int getOffsetX() {
        return this.offsetX;
    }

    public double getSpeedRatio() {
        return this.speedRatio;
    }

    private int getFirstVisiblePos() {
        RecyclerView recyclerView;
        View childAt;
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
        if (dXRecyclerLayout == null || (recyclerView = dXRecyclerLayout.getRecyclerView()) == null || (childAt = recyclerView.getChildAt(0)) == null) {
            return -2;
        }
        return recyclerView.getChildAdapterPosition(childAt);
    }

    public static class ScrollControlConfig {
        int anchorOffsetY;
        boolean enableAnchorCallback;
        boolean enableScrollEventCallback;
        int translateYLimited;

        public ScrollControlConfig(JSONObject jSONObject) {
            this.translateYLimited = Integer.MAX_VALUE;
            this.anchorOffsetY = -1;
            Boolean bool = Boolean.FALSE;
            this.enableScrollEventCallback = JSONUtils.getBoolean("enableScrollEventCallback", jSONObject, bool).booleanValue();
            this.enableAnchorCallback = JSONUtils.getBoolean("enableAnchorCallback", jSONObject, bool).booleanValue();
            if (jSONObject.containsKey("translateYLimited")) {
                this.translateYLimited = jSONObject.getIntValue("translateYLimited");
            }
            if (jSONObject.containsKey("anchorOffsetY")) {
                this.anchorOffsetY = jSONObject.getIntValue("anchorOffsetY");
            }
            this.enableAnchorCallback &= this.anchorOffsetY > 0;
        }
    }
}
