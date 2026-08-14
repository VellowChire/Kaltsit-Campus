package com.taobao.android.dinamicx.widget.richtext;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXRichTextLinkEvent;
import com.taobao.android.dinamicx.expression.event.DXRichTextPressEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.richtext.node.ImageNode;
import com.taobao.android.dinamicx.view.richtext.node.RichTextNode;
import com.taobao.android.dinamicx.widget.DXImageWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.IDXNewRichTextImageInterface;
import com.taobao.android.dinamicx.widget.IDXRichTextImageInterface;
import com.taobao.android.dinamicx.widget.IDXWebImageUrlInterface;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXImageSpanWidgetNode extends DXImageWidgetNode {
    public static final long DXIMAGESPAN_CORNERRADIUS = 6313115730157071869L;
    public static final long DXIMAGESPAN_IMAGESPAN = 7700670379007126142L;
    public static final long DXIMAGESPAN_ISTRUNCATED = -1735247218921453423L;
    public static final long DXIMAGESPAN_LINK = 35873943762L;
    public static final long DXIMAGESPAN_ONLINK = 9859228430928305L;
    public static final long DXIMAGESPAN_ONPRESS = 5176476879387311985L;
    public static final long DXIMAGESPAN_PRESS = 19050239308914L;
    private boolean isTruncated;
    private String link;
    private ImageNode mImageNode;
    private String press;

    public interface ImageLoadCallback {
        void onLoaded(Bitmap bitmap);
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.PrefetchListener
    public void onPrefetchSuccess() {
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXImageSpanWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXImageSpanWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXImageSpanWidgetNode)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXImageSpanWidgetNode dXImageSpanWidgetNode = (DXImageSpanWidgetNode) dXWidgetNode;
        this.link = dXImageSpanWidgetNode.link;
        this.press = dXImageSpanWidgetNode.press;
        this.isTruncated = dXImageSpanWidgetNode.isTruncated;
        this.mImageNode = dXImageSpanWidgetNode.mImageNode;
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        if (DXConfigCenter.isEnableWidgetViewCreateNull(this)) {
            return null;
        }
        return super.onCreateView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, final long j) {
        if (this.mImageNode == null) {
            if (DXConfigCenter.isEnableWidgetViewCreateNull(this)) {
                return;
            }
            super.onBindEvent(context, view, j);
            return;
        }
        if (j == 9859228430928305L && !TextUtils.isEmpty(this.link)) {
            this.mImageNode.setOnLinkTapListener(new RichTextNode.OnLinkTapListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode.1
                @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode.OnLinkTapListener
                public void onLinkTap(String str) {
                    DXRichTextLinkEvent dXRichTextLinkEvent = new DXRichTextLinkEvent(j);
                    dXRichTextLinkEvent.setLink(str);
                    DXImageSpanWidgetNode.this.postEvent(dXRichTextLinkEvent);
                }
            });
            return;
        }
        if (j == 5176476879387311985L && !TextUtils.isEmpty(this.press)) {
            this.mImageNode.setOnLongPressListener(new RichTextNode.OnLongPressListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode.2
                @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode.OnLongPressListener
                public boolean onLongPress(String str) {
                    DXRichTextPressEvent dXRichTextPressEvent = new DXRichTextPressEvent(j);
                    dXRichTextPressEvent.setData(str);
                    DXImageSpanWidgetNode.this.postEvent(dXRichTextPressEvent);
                    return true;
                }
            });
            return;
        }
        if (j == DXHashConstant.DX_VIEWEVENT_ONTAP) {
            this.mImageNode.setOnTapListener(new RichTextNode.OnTapListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode.3
                @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode.OnTapListener
                public void onTap() {
                    DXImageSpanWidgetNode.this.postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONTAP));
                }
            });
        } else if (j == DXHashConstant.DX_VIEWEVENT_ONLONGTAP) {
            this.mImageNode.setOnLongTapListener(new RichTextNode.OnLongTapListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode.4
                @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode.OnLongTapListener
                public void onLongTap() {
                    DXImageSpanWidgetNode.this.postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONLONGTAP));
                }
            });
        } else {
            if (DXConfigCenter.isEnableWidgetViewCreateNull(this)) {
                return;
            }
            super.onBindEvent(context, view, j);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == 35873943762L) {
            this.link = str;
        } else if (j == 19050239308914L) {
            this.press = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXImageWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == -1735247218921453423L) {
            this.isTruncated = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public ImageNode generateImageNode(boolean z, boolean z2) {
        if (getLayoutWidth() <= 0 && getLayoutHeight() <= 0) {
            return null;
        }
        ImageNode.Builder builder = new ImageNode.Builder();
        builder.setWidth(getLayoutWidth()).setHeight(getLayoutHeight()).setLink(this.link).setPressData(this.press).setRadio(getAspectRatio()).setCornerRadius(getCornerRadius());
        ImageNode imageNodeBuild = builder.build();
        if (z) {
            startDownload(imageNodeBuild, z2);
        }
        this.mImageNode = imageNodeBuild;
        return imageNodeBuild;
    }

    public void startDownload(ImageNode imageNode) {
        startDownload(imageNode, true);
    }

    public void startDownload(final ImageNode imageNode, boolean z) {
        IDXRichTextImageInterface dxRichTextImageInterface;
        IDXWebImageUrlInterface dxWebImageUrlInterface;
        if (imageNode == null || (dxRichTextImageInterface = DXGlobalCenter.getDxRichTextImageInterface(getDXRuntimeContext())) == null || getDXRuntimeContext() == null || getDXRuntimeContext().getContext() == null) {
            return;
        }
        String imageUrl = getImageUrl();
        if (!z && !TextUtils.isEmpty(imageUrl) && (dxWebImageUrlInterface = DXGlobalCenter.getDxWebImageUrlInterface()) != null) {
            String strDecideUrl = dxWebImageUrlInterface.decideUrl(imageUrl, imageNode.getWidth(), imageNode.getHeight(), buildSimpleImageOption());
            if (!TextUtils.isEmpty(strDecideUrl)) {
                imageUrl = strDecideUrl;
            }
        }
        imageNode.toSpans();
        ImageLoadCallback imageLoadCallback = new ImageLoadCallback() { // from class: com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode.5
            @Override // com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode.ImageLoadCallback
            public void onLoaded(Bitmap bitmap) {
                View view;
                if (DXConfigCenter.isEnableImageSpanAdaptiveRadio() && DXImageSpanWidgetNode.this.getAspectRatio() <= 0.0d) {
                    imageNode.setImage(bitmap);
                    DXImageSpanWidgetNode.this.setAspectRatio(bitmap.getWidth() / bitmap.getHeight());
                    DXImageSpanWidgetNode.this.requestLayout();
                    return;
                }
                imageNode.setImage(bitmap);
                DXWidgetNode parentWidget = DXImageSpanWidgetNode.this.getParentWidget();
                if (parentWidget.getWRView() != null) {
                    view = parentWidget.getWRView().get();
                } else {
                    view = (parentWidget.getReferenceNode() == null || parentWidget.getReferenceNode().getWRView() == null) ? null : parentWidget.getReferenceNode().getWRView().get();
                }
                if (view != null) {
                    view.invalidate();
                }
            }
        };
        if (dxRichTextImageInterface instanceof IDXNewRichTextImageInterface) {
            HashMap map = new HashMap();
            String bizType = getDXRuntimeContext().getBizType();
            if (bizType == null) {
                bizType = "";
            }
            map.put("bundle_biz_code", bizType);
            IDXNewRichTextImageInterface.RichTextImageOption richTextImageOption = new IDXNewRichTextImageInterface.RichTextImageOption();
            richTextImageOption.setExtendParams(map);
            ((IDXNewRichTextImageInterface) dxRichTextImageInterface).downloadImage(getDXRuntimeContext().getContext(), imageUrl, richTextImageOption, imageLoadCallback);
            return;
        }
        dxRichTextImageInterface.downloadImage(getDXRuntimeContext().getContext(), imageUrl, imageLoadCallback);
    }

    public String getLink() {
        return this.link;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public String getPress() {
        return this.press;
    }

    public void setPress(String str) {
        this.press = str;
    }

    public boolean isTruncated() {
        return this.isTruncated;
    }

    public void setTruncated(boolean z) {
        this.isTruncated = z;
    }
}
