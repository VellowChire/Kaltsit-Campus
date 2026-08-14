package com.taobao.android.tbabilitykit.p1464dx.tabheader;

import android.text.TextUtils;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXTabHeaderLayoutWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class TabHeaderResetFirstInitMapAbility extends AKBaseAbility<DXUIAbilityRuntimeContext> {
    private static final int ABILITY_ERROR_RECYCLER_SCROLL_TO_POSITION = 30009;
    public static final String TABHEADERCHANGEINDEX = "-6873884806982712110";
    public static final String TABHEADERRESETFIRSTINITMAP = "6003934660255001687";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        DXRuntimeContext dXRootViewRuntimeContext = dXUIAbilityRuntimeContext.getDXRootViewRuntimeContext();
        if (dXRootViewRuntimeContext == null) {
            return new AKAbilityErrorResult(new AKAbilityError(30009, "rootViewContext为空"), true);
        }
        DXWidgetNode widgetNode = dXRootViewRuntimeContext.getWidgetNode();
        if (widgetNode == null) {
            return new AKAbilityErrorResult(new AKAbilityError(30009, "rootWidget为空"), true);
        }
        String string = aKBaseAbilityData.getString("tabHeaderUserId");
        if (TextUtils.isEmpty(string)) {
            return new AKAbilityErrorResult(new AKAbilityError(30009, "userId为空"), true);
        }
        DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId = widgetNode.queryWidgetNodeByUserId(string);
        if (!(dXWidgetNodeQueryWidgetNodeByUserId instanceof DXTabHeaderLayoutWidgetNode)) {
            return new AKAbilityErrorResult(new AKAbilityError(30009, "查找tabheader出错"), true);
        }
        ((DXTabHeaderLayoutWidgetNode) dXWidgetNodeQueryWidgetNodeByUserId).resetHasSelectedMap();
        return new AKAbilityFinishedResult();
    }

    public static class Builder implements AKIBuilderAbility {
        @Override // com.taobao.android.abilitykit.AKIBuilderAbility
        public TabHeaderResetFirstInitMapAbility build(Object obj) {
            return new TabHeaderResetFirstInitMapAbility();
        }
    }
}
