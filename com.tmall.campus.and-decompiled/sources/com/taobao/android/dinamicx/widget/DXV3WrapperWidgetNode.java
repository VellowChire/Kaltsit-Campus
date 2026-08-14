package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic_v35.AbsComponentDescription;
import com.taobao.android.dinamic_v35.DXViewProps;
import com.taobao.android.dinamic_v35.DXWrapperNanoContext;
import com.taobao.android.dinamic_v35.DXWrapperNanoCoordinator;
import com.taobao.android.dinamic_v35.DXWrapperNanoEventEmitter;
import com.taobao.android.dinamic_v35.ICoordinator;
import com.taobao.android.dinamic_v35.IViewProps;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx_smooth_butter.DXButterWidgetNodeStrategy;

/* JADX INFO: loaded from: classes6.dex */
public class DXV3WrapperWidgetNode<K extends View, T extends IViewProps> extends DXWidgetNode {
    protected static final DXButterWidgetNodeStrategy widgetNodeStrategy = new DXButterWidgetNodeStrategy();
    protected final AbsComponentDescription<K, T> description;
    private final DXWrapperNanoContext dxContext;
    private final T tempViewProps;
    private final T viewProps;

    public DXV3WrapperWidgetNode(AbsComponentDescription<K, T> absComponentDescription) {
        this.isEnableButter = true;
        setStrategy(widgetNodeStrategy);
        this.description = absComponentDescription;
        DXWrapperNanoContext dXWrapperNanoContext = new DXWrapperNanoContext();
        this.dxContext = dXWrapperNanoContext;
        dXWrapperNanoContext.setWidgetNode(this);
        this.viewProps = (T) absComponentDescription.makeProps();
        this.tempViewProps = (T) absComponentDescription.makeProps();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        this.dxContext.setContext(context);
        View viewMakeView = this.description.makeView(this.dxContext);
        this.dxContext.setView(viewMakeView);
        DXWrapperNanoEventEmitter dXWrapperNanoEventEmitter = (DXWrapperNanoEventEmitter) this.description.makeEventEmitter(this.dxContext);
        if (dXWrapperNanoEventEmitter != null) {
            this.dxContext.setEventEmitter(dXWrapperNanoEventEmitter);
        }
        DXWrapperNanoCoordinator dXWrapperNanoCoordinator = (DXWrapperNanoCoordinator) this.description.makeCoordinator(this.dxContext);
        if (dXWrapperNanoCoordinator != null) {
            dXWrapperNanoCoordinator.listenForEvents();
            this.dxContext.setCoordinator(dXWrapperNanoCoordinator);
        }
        return viewMakeView;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        this.description.updateView(this.dxContext, view, this.viewProps, this.tempViewProps);
        this.viewProps.copyProperties(this.tempViewProps);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void measureWithButter(int i, int i2) {
        getNativeView().measure(i, i2);
        setMeasuredDimension(getNativeView().getMeasuredWidthAndState(), getNativeView().getMeasuredHeightAndState());
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int tryFetchDarkModeColor(String str, int i, int i2) {
        return super.tryFetchDarkModeColor(str, i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setBackground(View view) {
        if (this.description.setBackgroundForDX(this.dxContext)) {
            return;
        }
        super.setBackground(view);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void layoutWithButter(int i, int i2, int i3, int i4) {
        getNativeView().layout(i, i2, i3, i4);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        this.tempViewProps.updateListValue(j, jSONArray);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        this.tempViewProps.updateStringValue(j, str);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        this.tempViewProps.updateIntValue(j, i);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        this.tempViewProps.updateDoubleValue(j, d);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetLongAttribute(long j, long j2) {
        this.tempViewProps.updateLongValue(j, j2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetMapAttribute(long j, JSONObject jSONObject) {
        this.tempViewProps.updateMapValue(j, jSONObject);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetObjAttribute(long j, Object obj) {
        this.tempViewProps.updateObjValue(j, obj);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        super.onBindEvent(context, view, j);
        ICoordinator coordinator = this.dxContext.getCoordinator();
        if (coordinator instanceof DXWrapperNanoCoordinator) {
            ((DXWrapperNanoCoordinator) coordinator).listenForEvent(j);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void sendBroadcastEvent(DXEvent dXEvent) {
        super.sendBroadcastEvent(dXEvent);
        if (DXHashConstant.DX_VIEW_EVENT_ON_APPEAR == dXEvent.getEventId()) {
            this.description.onAppear(this.dxContext);
        } else if (DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR == dXEvent.getEventId()) {
            this.description.onDisappear(this.dxContext);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean onEvent(DXEvent dXEvent) {
        if (super.onEvent(dXEvent)) {
            return true;
        }
        ICoordinator coordinator = this.dxContext.getCoordinator();
        if (coordinator instanceof DXWrapperNanoCoordinator) {
            return ((DXWrapperNanoCoordinator) coordinator).onEvent(dXEvent);
        }
        return false;
    }

    public static class Builder<K extends View, T extends DXViewProps> implements IDXBuilderWidgetNode {
        private final AbsComponentDescription<K, T> description;

        public Builder(AbsComponentDescription<K, T> absComponentDescription) {
            this.description = absComponentDescription;
        }

        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXV3WrapperWidgetNode(this.description);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXV3WrapperWidgetNode(this.description);
    }
}
