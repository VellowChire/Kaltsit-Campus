package com.taobao.android.megadesign.p1456dx.view;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.taobao.android.dinamicx.view.DXNativeTextView;
import com.taobao.android.dinamicx.widget.DXTextViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXMarqueeTextViewWidgetNode extends DXTextViewWidgetNode {
    public static final long DXORDERMARQUEETEXTVIEW_LINEBREAKMODE = 1650157837879951391L;
    public static final int DXORDERMARQUEETEXTVIEW_LINEBREAKMODE_CHAR = 4;
    public static final int DXORDERMARQUEETEXTVIEW_LINEBREAKMODE_END = 3;
    public static final int DXORDERMARQUEETEXTVIEW_LINEBREAKMODE_MARQUEE = 5;
    public static final int DXORDERMARQUEETEXTVIEW_LINEBREAKMODE_MIDDLE = 2;
    public static final int DXORDERMARQUEETEXTVIEW_LINEBREAKMODE_NONE = 0;
    public static final int DXORDERMARQUEETEXTVIEW_LINEBREAKMODE_START = 1;
    public static final long DXORDERMARQUEETEXTVIEW_MARQUEEREPEATLIMIT = -8692246520826186654L;
    public static final long DXORDERMARQUEETEXTVIEW_ORDERMARQUEETEXTVIEW = 1035886100722271008L;
    private int lineBreakMode = 0;
    private int marqueeRepeatLimit = 1;

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXMarqueeTextViewWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXMarqueeTextViewWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXMarqueeTextViewWidgetNode)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXMarqueeTextViewWidgetNode dXMarqueeTextViewWidgetNode = (DXMarqueeTextViewWidgetNode) dXWidgetNode;
        this.lineBreakMode = dXMarqueeTextViewWidgetNode.lineBreakMode;
        this.marqueeRepeatLimit = dXMarqueeTextViewWidgetNode.marqueeRepeatLimit;
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        HashMap map = new HashMap(4);
        map.put("ctxName", context.getClass().getName());
        Utils.INSTANCE.utExposure("MarqueeTextViewWidgetNode", map);
        return new DXNativeTextView(context) { // from class: com.taobao.android.megadesign.dx.view.DXMarqueeTextViewWidgetNode.1
            boolean isFocused = false;

            @Override // android.widget.TextView, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                this.isFocused = true;
            }

            @Override // android.view.View
            public void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                this.isFocused = false;
            }

            @Override // android.widget.TextView, android.view.View
            public void onWindowFocusChanged(boolean z) {
                if (DXMarqueeTextViewWidgetNode.this.lineBreakMode == 5) {
                    super.onWindowFocusChanged(this.isFocused);
                } else {
                    super.onWindowFocusChanged(z);
                }
            }

            @Override // android.widget.TextView, android.view.View
            public void onFocusChanged(boolean z, int i, Rect rect) {
                if (DXMarqueeTextViewWidgetNode.this.lineBreakMode == 5) {
                    super.onFocusChanged(this.isFocused, i, rect);
                } else {
                    super.onFocusChanged(z, i, rect);
                }
            }

            @Override // android.widget.TextView, android.view.View
            public void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                if (DXMarqueeTextViewWidgetNode.this.lineBreakMode == 5) {
                    setSelected(true);
                }
            }
        };
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        super.onRenderView(context, view);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        super.onBindEvent(context, view, j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == 1650157837879951391L) {
            this.lineBreakMode = i;
            super.setLineBreakMode(i);
        } else if (j == DXORDERMARQUEETEXTVIEW_MARQUEEREPEATLIMIT) {
            this.marqueeRepeatLimit = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == 1650157837879951391L) {
            return 0;
        }
        if (j == DXORDERMARQUEETEXTVIEW_MARQUEEREPEATLIMIT) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode
    public void setNativeEllipsize(TextView textView, int i) {
        if (i == 5) {
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setFocusable(true);
            textView.setFocusableInTouchMode(true);
            textView.setMarqueeRepeatLimit(this.marqueeRepeatLimit);
            return;
        }
        super.setNativeEllipsize(textView, i);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode
    public void setNativeMaxLines(TextView textView, int i) {
        if (i == 1) {
            textView.setSingleLine();
        } else {
            super.setNativeMaxLines(textView, i);
        }
    }
}
