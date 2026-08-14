package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.expression.event.DXSwitchEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.DXNativeSwitch;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXDrawableTools;

/* JADX INFO: loaded from: classes6.dex */
public class DXSwitchWidgetNode extends DXWidgetNode implements Cloneable {
    public static final int OFF = 0;

    /* JADX INFO: renamed from: ON */
    public static final int f71235ON = 1;
    int switchOn;
    private static int TAG_SWITCH_ON_COLOR = C19660R.id.dx_switch_background_on_color;
    private static int TAG_SWITCH_OFF_COLOR = C19660R.id.dx_switch_background_off_color;
    private int onColor = -45056;
    private int offColor = -1710619;
    boolean isInitSwitchState = false;

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 3;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXSwitchWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXSwitchWidgetNode();
    }

    public DXSwitchWidgetNode() {
        setAccessibility(1);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        setMeasuredDimension(mode == 1073741824 ? DXWidgetNode.DXMeasureSpec.getSize(i) : 0, mode2 == 1073741824 ? DXWidgetNode.DXMeasureSpec.getSize(i2) : 0);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXSwitchWidgetNode) {
            DXSwitchWidgetNode dXSwitchWidgetNode = (DXSwitchWidgetNode) dXWidgetNode;
            this.switchOn = dXSwitchWidgetNode.switchOn;
            this.offColor = dXSwitchWidgetNode.offColor;
            this.onColor = dXSwitchWidgetNode.onColor;
            this.isInitSwitchState = dXSwitchWidgetNode.isInitSwitchState;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (5176469557014791523L == j) {
            this.onColor = i;
            return;
        }
        if (5279668588453924930L == j) {
            this.offColor = i;
        } else if (DXHashConstant.DX_SWITCH_SWITCHON == j) {
            this.switchOn = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeSwitch(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view == null || !(view instanceof DXNativeSwitch)) {
            return;
        }
        DXNativeSwitch dXNativeSwitch = (DXNativeSwitch) view;
        dXNativeSwitch.setClickable(true);
        dXNativeSwitch.setTextOn("");
        dXNativeSwitch.setTextOff("");
        dXNativeSwitch.setShowText(false);
        dXNativeSwitch.setThumbTextPadding(0);
        dXNativeSwitch.setSplitTrack(false);
        setBackground(context, dXNativeSwitch, getMeasuredHeight());
        this.isInitSwitchState = true;
        dXNativeSwitch.setChecked(this.switchOn == 1);
        this.isInitSwitchState = false;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        if (view != null && (view instanceof DXNativeSwitch) && j == 5288679823228297259L) {
            ((DXNativeSwitch) view).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.taobao.android.dinamicx.widget.DXSwitchWidgetNode.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (DXSwitchWidgetNode.this.isInitSwitchState) {
                        return;
                    }
                    DXSwitchEvent dXSwitchEvent = new DXSwitchEvent(5288679823228297259L);
                    dXSwitchEvent.setOn(z);
                    DXSwitchWidgetNode.this.postEvent(dXSwitchEvent);
                }
            });
        }
    }

    public void setBackground(Context context, DXNativeSwitch dXNativeSwitch, int i) {
        Object tag = dXNativeSwitch.getTag(TAG_SWITCH_ON_COLOR);
        Object tag2 = dXNativeSwitch.getTag(TAG_SWITCH_OFF_COLOR);
        if (tag == null || tag2 == null || ((Integer) tag).intValue() != this.onColor || ((Integer) tag2).intValue() != this.offColor) {
            int iTryFetchDarkModeColor = tryFetchDarkModeColor("onColor", 1, this.onColor);
            int iTryFetchDarkModeColor2 = tryFetchDarkModeColor("offColor", 1, this.offColor);
            GradientDrawable thumbDrawable = getThumbDrawable(context, i);
            dXNativeSwitch.setTrackDrawable(getSelector(getTrackDrawable(iTryFetchDarkModeColor, i), getTrackDrawable(iTryFetchDarkModeColor2, i)));
            dXNativeSwitch.setThumbDrawable(thumbDrawable);
            dXNativeSwitch.setTag(TAG_SWITCH_ON_COLOR, Integer.valueOf(iTryFetchDarkModeColor));
            dXNativeSwitch.setTag(TAG_SWITCH_OFF_COLOR, Integer.valueOf(iTryFetchDarkModeColor2));
        }
    }

    private GradientDrawable getTrackDrawable(int i, int i2) {
        return DXDrawableTools.getShape(0, 16777215, i2 / 2, i, i2, i2);
    }

    private GradientDrawable getThumbDrawable(Context context, int i) {
        return DXDrawableTools.getShape((int) TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics()), 16777215, i / 2, -1, i, i);
    }

    private StateListDrawable getSelector(Drawable drawable, Drawable drawable2) {
        return DXDrawableTools.getSelector(drawable, drawable2, DXDrawableTools.STATE_CHECKED);
    }

    public int getOnColor() {
        return this.onColor;
    }

    public int getOffColor() {
        return this.offColor;
    }

    public int getSwitchOn() {
        return this.switchOn;
    }

    public void setOnColor(int i) {
        this.onColor = i;
    }

    public void setOffColor(int i) {
        this.offColor = i;
    }

    public void setSwitchOn(int i) {
        this.switchOn = i;
    }

    public boolean isInitSwitchState() {
        return this.isInitSwitchState;
    }

    public void setInitSwitchState(boolean z) {
        this.isInitSwitchState = z;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXSwitchWidgetNode.class;
    }
}
