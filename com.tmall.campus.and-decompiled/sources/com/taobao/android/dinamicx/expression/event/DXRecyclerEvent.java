package com.taobao.android.dinamicx.expression.event;

import android.text.TextUtils;
import com.beizi.fusion.widget.ScrollClickView;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerEvent extends DXEvent {
    protected int deltaX;
    protected int deltaY;
    protected int offsetX;
    protected int offsetY;
    protected DXWidgetNode selfWidget;
    protected double speedRatio;
    protected String userId;

    public DXRecyclerEvent(long j) {
        super(j);
    }

    public double getSpeedRatio() {
        return this.speedRatio;
    }

    public void setSpeedRatio(double d) {
        this.speedRatio = d;
    }

    public int getDeltaY() {
        return this.deltaY;
    }

    public void setDeltaY(int i) {
        this.deltaY = i;
    }

    public int getDeltaX() {
        return this.deltaX;
    }

    public void setDeltaX(int i) {
        this.deltaX = i;
    }

    public int getOffsetY() {
        return this.offsetY;
    }

    public void setOffsetY(int i) {
        this.offsetY = i;
    }

    public int getOffsetX() {
        return this.offsetX;
    }

    public void setOffsetX(int i) {
        this.offsetX = i;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public DXWidgetNode getSelfWidget() {
        return this.selfWidget;
    }

    public void setSelfWidget(DXWidgetNode dXWidgetNode) {
        this.selfWidget = dXWidgetNode;
    }

    public void setDataToArgs() {
        setDataToArgs(null);
    }

    public void setDataToArgs(Map<String, DXExprVar> map) {
        Map<String, DXExprVar> args = getArgs();
        if (args == null) {
            args = new HashMap<>();
        }
        if (map != null && !map.isEmpty()) {
            args.putAll(map);
        }
        args.put("deltaY", DXExprVar.ofInt(this.deltaY));
        args.put("deltaX", DXExprVar.ofInt(this.deltaX));
        args.put("offsetX", DXExprVar.ofInt(this.offsetX));
        args.put("offsetY", DXExprVar.ofInt(this.offsetY));
        if (!TextUtils.isEmpty(this.userId)) {
            args.put("userId", DXExprVar.ofString(this.userId));
        }
        args.put("direction", DXExprVar.ofString(this.deltaY > 0 ? ScrollClickView.DIR_UP : ScrollClickView.DIR_DOWN));
        DXWidgetNode dXWidgetNode = this.selfWidget;
        if (dXWidgetNode != null) {
            args.put("selfWidget", DXExprVar.ofJavaObject(dXWidgetNode));
        }
        setArgs(args);
    }

    public String toString() {
        return "DXRecyclerEvent{, deltaY=" + this.deltaY + ", deltaX=" + this.deltaX + ", offsetY=" + this.offsetY + ", offsetX=" + this.offsetX + ", userId='" + this.userId + DinamicTokenizer.TokenSQ + ", selfWidget=" + this.selfWidget + DinamicTokenizer.TokenRBR;
    }
}
