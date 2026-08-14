package com.taobao.android.tbabilitykit.p1464dx;

import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXScrollLayoutAbsAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public abstract class DXScrollLayoutAbsAbility extends AKBaseAbility<DXUIAbilityRuntimeContext> {
    @NotNull
    public abstract String getTag();

    public abstract void processWidget(@Nullable String str, @NotNull DXWidgetNode dXWidgetNode);

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData aKBaseAbilityData, @Nullable DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, @Nullable AKIAbilityCallback aKIAbilityCallback) {
        DXRuntimeContext dXRuntimeContext;
        DXWidgetNode realRootExpandWidget;
        DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId;
        if (aKBaseAbilityData != null) {
            String string = aKBaseAbilityData.getString("targetNodeId");
            String string2 = aKBaseAbilityData.getString("eventType");
            String string3 = aKBaseAbilityData.getString("targetNodeType");
            if (string3 == null) {
                string3 = "scrollLayout";
            }
            if (string == null || string.length() == 0 || string2 == null || string2.length() == 0 || dXUIAbilityRuntimeContext == null) {
                return new AKAbilityErrorResult(new AKAbilityError(-1999, "DXScrollLayoutAbsAbility " + getTag() + " empty userId or type or akCtx"), false);
            }
            DXWidgetNode widgetNode = dXUIAbilityRuntimeContext.getWidgetNode();
            DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId2 = null;
            if (Intrinsics.areEqual(string, widgetNode != null ? widgetNode.getUserId() : null)) {
                dXWidgetNodeQueryWidgetNodeByUserId2 = dXUIAbilityRuntimeContext.getWidgetNode();
            } else {
                DXWidgetNode widgetNode2 = dXUIAbilityRuntimeContext.getWidgetNode();
                if (widgetNode2 == null || (dXWidgetNodeQueryWidgetNodeByUserId = widgetNode2.queryWidgetNodeByUserId(string)) == null) {
                    DXWidgetNode widgetNode3 = dXUIAbilityRuntimeContext.getWidgetNode();
                    if (widgetNode3 != null && (dXRuntimeContext = widgetNode3.getDXRuntimeContext()) != null && (realRootExpandWidget = dXRuntimeContext.getRealRootExpandWidget()) != null) {
                        dXWidgetNodeQueryWidgetNodeByUserId2 = realRootExpandWidget.queryWidgetNodeByUserId(string);
                    }
                } else {
                    dXWidgetNodeQueryWidgetNodeByUserId2 = dXWidgetNodeQueryWidgetNodeByUserId;
                }
            }
            if (Intrinsics.areEqual(string3, "recyclerLayout") && !(dXWidgetNodeQueryWidgetNodeByUserId2 instanceof DXRecyclerLayout)) {
                dXWidgetNodeQueryWidgetNodeByUserId2 = findRecentRecyclerLayout(dXUIAbilityRuntimeContext.getWidgetNode());
            }
            if (dXWidgetNodeQueryWidgetNodeByUserId2 == null) {
                return new AKAbilityErrorResult(new AKAbilityError(-1999, "DXScrollLayoutAbsAbility " + getTag() + " widgetNode not found"), false);
            }
            processWidget(string2, dXWidgetNodeQueryWidgetNodeByUserId2);
        }
        return new AKAbilityFinishedResult();
    }

    private final DXRecyclerLayout findRecentRecyclerLayout(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return null;
        }
        if (dXWidgetNode instanceof DXRecyclerLayout) {
            return (DXRecyclerLayout) dXWidgetNode;
        }
        return findRecentRecyclerLayout(dXWidgetNode.getParentWidget());
    }
}
