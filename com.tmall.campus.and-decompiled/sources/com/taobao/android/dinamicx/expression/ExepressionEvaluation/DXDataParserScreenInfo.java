package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import android.app.Activity;
import android.content.Context;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.IDXAutoSizeInterface;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserScreenInfo extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_SCREENINFO = 5046240743513730326L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        int screenWidth;
        if (objArr == null || objArr.length == 0 || DXGlobalCenter.getIdxAutoSizeInterface() == null) {
            return null;
        }
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        Object obj = objArr[0];
        Context currentActivity = dXRuntimeContext.getEngine().getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = dXRuntimeContext.getContext();
        }
        if ((obj instanceof String) && currentActivity != null) {
            String str = (String) obj;
            str.hashCode();
            switch (str) {
                case "windowHeight":
                    return Integer.valueOf(DXScreenTool.px2ap(dXRuntimeContext.getEngine(), dXRuntimeContext.getContext(), DXScreenTool.getScreenHeight(currentActivity)));
                case "orientation":
                    return DXScreenTool.isPortraitLayout() ? "vertical" : "horizontal";
                case "screenType":
                    return idxAutoSizeInterface.getScreenType(currentActivity).toLowerCase(Locale.ROOT);
                case "splitViewWidth":
                    if (currentActivity instanceof Activity) {
                        screenWidth = idxAutoSizeInterface.getWindowWidth((Activity) currentActivity);
                    } else {
                        screenWidth = DXScreenTool.getScreenWidth(currentActivity);
                    }
                    return Integer.valueOf(DXScreenTool.px2ap(dXRuntimeContext.getEngine(), dXRuntimeContext.getContext(), screenWidth));
                case "isTablet":
                    return Boolean.valueOf(DXScreenConfig.isTablet());
                case "screenWidth":
                case "windowWidth":
                    return Integer.valueOf(DXScreenTool.px2ap(dXRuntimeContext.getEngine(), dXRuntimeContext.getContext(), DXScreenTool.getScreenWidth(currentActivity)));
                case "isPhoneMode":
                    return Boolean.valueOf(DXScreenConfig.isPhoneMode());
                case "isFoldDevice":
                    return Boolean.valueOf(DXScreenConfig.isFoldDevice());
                case "screenWidthInNp":
                case "windowWidthInNp":
                    return Float.valueOf(DXScreenTool.px2dip(dXRuntimeContext.getContext(), DXScreenTool.getScreenWidth(currentActivity)));
                case "isVertical":
                    return Boolean.valueOf(DXScreenTool.isPortraitLayout());
                case "screenConfigSize":
                    return Integer.valueOf(dXRuntimeContext.getEngine().getConfig().getScreenConfig().getWindowWidth());
                case "windowType":
                    if (currentActivity instanceof Activity) {
                        return idxAutoSizeInterface.getWindowType((Activity) currentActivity).toLowerCase(Locale.ROOT);
                    }
                    return idxAutoSizeInterface.getScreenType(currentActivity).toLowerCase(Locale.ROOT);
            }
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "screenInfo";
    }
}
