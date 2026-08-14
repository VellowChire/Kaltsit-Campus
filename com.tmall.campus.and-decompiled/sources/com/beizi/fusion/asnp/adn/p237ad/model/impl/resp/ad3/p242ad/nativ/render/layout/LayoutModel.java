package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout;

import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout.par.LayoutParamModel;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class LayoutModel extends ASNPJsonResponseModel {
    public static final String MODEL_KEY_CENTER_X = "centerX";
    public static final String MODEL_KEY_CENTER_Y = "centerY";
    public static final String MODEL_KEY_HEIGHT = "height";
    public static final String MODEL_KEY_MARGIN_BOTTOM = "marginBottom";
    public static final String MODEL_KEY_MARGIN_LEFT = "marginLeft";
    public static final String MODEL_KEY_MARGIN_RIGHT = "marginRight";
    public static final String MODEL_KEY_MARGIN_TOP = "marginTop";
    public static final String MODEL_KEY_WIDTH = "width";

    @InterfaceC6439ng(key = "autoHeight")
    private int autoHeight;

    @InterfaceC6439ng(key = "autoWidth")
    private int autoWidth;

    @InterfaceC6439ng(key = MODEL_KEY_CENTER_X)
    private LayoutParamModel centerX;

    @InterfaceC6439ng(key = MODEL_KEY_CENTER_Y)
    private LayoutParamModel centerY;

    @InterfaceC6439ng(key = "height")
    private LayoutParamModel height;

    @InterfaceC6439ng(key = "marginBottom")
    private LayoutParamModel marginBottom;

    @InterfaceC6439ng(key = "marginLeft")
    private LayoutParamModel marginLeft;

    @InterfaceC6439ng(key = "marginRight")
    private LayoutParamModel marginRight;

    @InterfaceC6439ng(key = "marginTop")
    private LayoutParamModel marginTop;

    @InterfaceC6439ng(key = "maxHeight")
    private String maxHeight;

    @InterfaceC6439ng(key = "maxWidth")
    private String maxWidth;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_minHeight)
    private String minHeight;

    @InterfaceC6439ng(key = AtomString.ATOM_EXT_minWidth)
    private String minWidth;

    @InterfaceC6439ng(key = "width")
    private LayoutParamModel width;

    public LayoutModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public LayoutParamModel getCenterX() {
        return this.centerX;
    }

    public LayoutParamModel getCenterY() {
        return this.centerY;
    }

    public LayoutParamModel getHeight() {
        return this.height;
    }

    public LayoutParamModel getMarginBottom() {
        return this.marginBottom;
    }

    public LayoutParamModel getMarginLeft() {
        return this.marginLeft;
    }

    public LayoutParamModel getMarginRight() {
        return this.marginRight;
    }

    public LayoutParamModel getMarginTop() {
        return this.marginTop;
    }

    public String getMaxHeight() {
        return this.maxHeight;
    }

    public String getMaxWidth() {
        return this.maxWidth;
    }

    public String getMinHeight() {
        return this.minHeight;
    }

    public String getMinWidth() {
        return this.minWidth;
    }

    public LayoutParamModel getWidth() {
        return this.width;
    }

    public boolean isAutoHeight() {
        LayoutParamModel layoutParamModel = this.height;
        if (layoutParamModel != null && !TextUtils.isEmpty(layoutParamModel.getSize())) {
            String strTrim = this.height.getSize().trim();
            if (!"0".equalsIgnoreCase(strTrim) && !"0%".equalsIgnoreCase(strTrim)) {
                return false;
            }
        }
        return true;
    }
}
