package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.widget.DXImageWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXAnimatedViewWidgetNode extends DXWidgetNode {
    private static final long DXANIMATEDVIEW_ASPECTRATIO = 7594222789952419722L;
    private static final long DXANIMATEDVIEW_GIFURL = 9274838684923695L;
    public static final long DXANIMATEDVIEW_MAXLOOPCOUNT = 1982976705946089973L;
    public static final long DXANIMATEDVIEW_ONLOOPED = 5288720132388024904L;
    private static final long DXANIMATEDVIEW_SCALETYPE = 1015096712691932083L;
    private static final int DXANIMATEDVIEW_SCALETYPE_CENTERCROP = 2;
    private static final int DXANIMATEDVIEW_SCALETYPE_FITCENTER = 0;
    private static final int DXANIMATEDVIEW_SCALETYPE_FITXY = 1;
    public static final long DX_WIDGET_ANIMATEDVIEW = -2149351516928899638L;
    private static final String TAG = "DXAnimatedViewWidgetNode";
    private String gifUrl;
    private int scaleType;
    private double aspectRatio = 1.0d;
    private int maxPlayCount = -1;

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 3;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXAnimatedViewWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXAnimatedViewWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXAnimatedViewWidgetNode) {
            DXAnimatedViewWidgetNode dXAnimatedViewWidgetNode = (DXAnimatedViewWidgetNode) dXWidgetNode;
            this.aspectRatio = dXAnimatedViewWidgetNode.aspectRatio;
            this.gifUrl = dXAnimatedViewWidgetNode.gifUrl;
            this.scaleType = dXAnimatedViewWidgetNode.scaleType;
            this.maxPlayCount = dXAnimatedViewWidgetNode.maxPlayCount;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        IDXWebImageInterface dxWebImageInterface = DXGlobalCenter.getDxWebImageInterface(getDXRuntimeContext());
        if (dxWebImageInterface == null) {
            return new ImageView(context);
        }
        return dxWebImageInterface.buildView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        int size;
        int iMax;
        int size2;
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        if (z || z2) {
            double d = this.aspectRatio;
            if (d <= 0.0d) {
                if (DinamicXEngine.isDebug()) {
                    Log.w(TAG, TAG, new IllegalArgumentException("非定高顶宽场景下需要设置aspectRatio"));
                }
                DXRemoteLog.remoteLoge(TAG + DXExceptionUtil.getStackTrace(new IllegalArgumentException("aspectRatio 非定高顶宽场景下需要设置aspectRatio")));
            }
            if (z && !z2) {
                size = View.MeasureSpec.getSize(i2);
                if (d > 0.0d) {
                    i = (int) (((double) size) * d);
                }
            } else if (z || !z2) {
                size = 0;
            } else {
                int size3 = View.MeasureSpec.getSize(i);
                i = size3;
                size = d > 0.0d ? (int) (((double) size3) / d) : 0;
            }
            int iMax2 = Math.max(i, getSuggestedMinimumWidth());
            iMax = Math.max(size, getSuggestedMinimumHeight());
            size2 = iMax2;
        } else {
            size2 = DXWidgetNode.DXMeasureSpec.getSize(i);
            iMax = DXWidgetNode.DXMeasureSpec.getSize(i2);
        }
        setMeasuredDimension(DXWidgetNode.resolveSize(size2, i), DXWidgetNode.resolveSize(iMax, i2));
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        ImageView imageView = (ImageView) view;
        DXImageWidgetNode.ImageOption imageOption = new DXImageWidgetNode.ImageOption();
        imageOption.animated = true;
        imageOption.isNeedSetImageUrl = true;
        imageOption.maxPlayCount = this.maxPlayCount;
        if (getEventHandlersExprNode() != null && getEventHandlersExprNode().get(DXANIMATEDVIEW_ONLOOPED) != null) {
            imageOption.setAnimatedListener(new DXImageWidgetNode.AnimatedListener() { // from class: com.taobao.android.dinamicx.widget.DXAnimatedViewWidgetNode.1
                @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode.AnimatedListener
                public void onLopped(int i) {
                    if (i > 0) {
                        DXEvent dXEvent = new DXEvent(DXAnimatedViewWidgetNode.DXANIMATEDVIEW_ONLOOPED);
                        HashMap map = new HashMap();
                        map.put("loopedCount", DXExprVar.ofInt(i));
                        dXEvent.setArgs(map);
                        DXAnimatedViewWidgetNode.this.postEvent(dXEvent);
                    }
                }
            });
        } else if (isV4Node() && getDxv4Properties().getEventPropertyMap() != null && getDxv4Properties().getEventPropertyMap().get(DXANIMATEDVIEW_ONLOOPED) != null) {
            imageOption.setAnimatedListener(new DXImageWidgetNode.AnimatedListener() { // from class: com.taobao.android.dinamicx.widget.DXAnimatedViewWidgetNode.2
                @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode.AnimatedListener
                public void onLopped(int i) {
                    if (i > 0) {
                        DXEvent dXEvent = new DXEvent(DXAnimatedViewWidgetNode.DXANIMATEDVIEW_ONLOOPED);
                        HashMap map = new HashMap();
                        map.put("loopedCount", DXExprVar.ofInt(i));
                        dXEvent.setArgs(map);
                        DXAnimatedViewWidgetNode.this.postEvent(dXEvent);
                    }
                }
            });
        } else {
            imageOption.setAnimatedListener(null);
        }
        setImageScaleType(imageView, this.scaleType);
        if (TextUtils.isEmpty(this.gifUrl)) {
            imageView.setImageDrawable(null);
        }
        IDXWebImageInterface dxWebImageInterface = DXGlobalCenter.getDxWebImageInterface(getDXRuntimeContext());
        if (dxWebImageInterface == null) {
            return;
        }
        dxWebImageInterface.setImage(imageView, this.gifUrl, imageOption);
    }

    public void setImageScaleType(ImageView imageView, int i) {
        if (i == 1) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else if (i == 2) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == DXANIMATEDVIEW_GIFURL) {
            this.gifUrl = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        if (j == 7594222789952419722L) {
            this.aspectRatio = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == 1015096712691932083L) {
            this.scaleType = i;
        }
        if (j == DXANIMATEDVIEW_MAXLOOPCOUNT) {
            this.maxPlayCount = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public double getDefaultValueForDoubleAttr(long j) {
        if (j == 7594222789952419722L) {
            return 1.0d;
        }
        return super.getDefaultValueForDoubleAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXAnimatedViewWidgetNode.class;
    }
}
