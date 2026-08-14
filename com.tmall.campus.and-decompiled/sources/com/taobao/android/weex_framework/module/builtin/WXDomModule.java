package com.taobao.android.weex_framework.module.builtin;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.instance.WeexDOMInstance;
import com.taobao.android.weex.instance.WeexMUSInstance;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.widget.FontDO;
import com.taobao.android.weex_framework.widget.FontManager;

/* JADX INFO: loaded from: classes6.dex */
public class WXDomModule extends WeexInnerModule {
    public static final String NAME = "dom";
    public static final String[] METHODS = {"scrollToElement", "addRule"};
    private static final Object LOCK = new Object();

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        if (str2.equals("addRule")) {
            addRule(getArg(weexValueArr, 0).toStringValueOrNull(), getArg(weexValueArr, 1).toJSONObjectOrNull());
            return null;
        }
        if (!str2.equals("scrollToElement")) {
            return null;
        }
        scrollToElement(getArg(weexValueArr, 0).toStringValueOrNull(), getArg(weexValueArr, 1).toJSONObjectOrNull());
        return null;
    }

    public void scrollToElement(String str, JSONObject jSONObject) {
        MUSDKAdapterInstance adapterMUSInstance = ((WeexInstanceImpl) getWeexInstance()).getAdapterMUSInstance();
        if (adapterMUSInstance != null) {
            try {
                adapterMUSInstance.callNativeUINode(Integer.valueOf(str).intValue(), "scrollTo", new MUSValue[]{MUSValue.ofJSON(jSONObject)});
            } catch (Throwable unused) {
            }
        }
    }

    public void addRule(String str, JSONObject jSONObject) {
        FontDO fontDO;
        WeexInstanceImpl weexInstanceImpl = (WeexInstanceImpl) getWeexInstance();
        if (weexInstanceImpl == null || weexInstanceImpl.isDestroyed() || !TextUtils.equals(MUSConstants.FONT_FACE, str)) {
            return;
        }
        if (weexInstanceImpl instanceof WeexDOMInstance) {
            ((WeexDOMInstance) weexInstanceImpl).registerCSSRuleInJSThread(str, WeexValueImpl.ofJSON(jSONObject));
            return;
        }
        if (!(weexInstanceImpl instanceof WeexMUSInstance) || (fontDO = parseFontDO(jSONObject, weexInstanceImpl.getAdapterMUSInstance())) == null || TextUtils.isEmpty(fontDO.getFontFamilyName())) {
            return;
        }
        synchronized (LOCK) {
            try {
                FontDO font = FontManager.getInstance().getFont(fontDO.getFontFamilyName());
                if (font == null || !TextUtils.equals(font.getUrl(), fontDO.getUrl())) {
                    FontManager.getInstance().putFont(fontDO);
                    FontManager.getInstance().loadTypeface(fontDO, true);
                } else {
                    FontManager.getInstance().loadTypeface(font, true);
                }
            } finally {
            }
        }
    }

    @Nullable
    private static FontDO parseFontDO(JSONObject jSONObject, MUSDKInstance mUSDKInstance) {
        if (jSONObject == null) {
            return null;
        }
        return new FontDO(jSONObject.getString("fontFamily"), jSONObject.getString("src"), mUSDKInstance);
    }
}
