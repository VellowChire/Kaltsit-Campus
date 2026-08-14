package com.taobao.android.tbabilitykit.p1464dx;

import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.dinamicx.eventchain.DXUIAbilityRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.video.DXVideoViewWidgetNode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXVideoViewAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public class DXVideoViewAbility extends AKBaseAbility<DXUIAbilityRuntimeContext> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String DXVIDEOVIEWABILITY = "-5052942527431262194";

    /* JADX INFO: compiled from: DXVideoViewAbility.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData aKBaseAbilityData, @Nullable DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, @Nullable AKIAbilityCallback aKIAbilityCallback) {
        DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId;
        if (aKBaseAbilityData != null) {
            if (dXUIAbilityRuntimeContext == null) {
                return new AKAbilityErrorResult(new AKAbilityError(-1999, "DXVideoViewAbility akCtx == null"), false);
            }
            String string = aKBaseAbilityData.getString("userId");
            String string2 = aKBaseAbilityData.getString("action");
            DXWidgetNode widgetNode = dXUIAbilityRuntimeContext.getWidgetNode();
            if (Intrinsics.areEqual(string, widgetNode != null ? widgetNode.getUserId() : null)) {
                dXWidgetNodeQueryWidgetNodeByUserId = dXUIAbilityRuntimeContext.getWidgetNode();
            } else {
                DXWidgetNode widgetNode2 = dXUIAbilityRuntimeContext.getWidgetNode();
                dXWidgetNodeQueryWidgetNodeByUserId = widgetNode2 != null ? widgetNode2.queryWidgetNodeByUserId(string) : null;
            }
            DXVideoViewWidgetNode dXVideoViewWidgetNode = (DXVideoViewWidgetNode) (dXWidgetNodeQueryWidgetNodeByUserId instanceof DXVideoViewWidgetNode ? dXWidgetNodeQueryWidgetNodeByUserId : null);
            if (dXVideoViewWidgetNode != null) {
                DXEvent dXEvent = new DXEvent(DXVideoViewWidgetNode.DXVIDEOVIEW_ONACTION);
                dXEvent.setArgs(MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("action", DXExprVar.ofString(string2))));
                dXVideoViewWidgetNode.postEvent(dXEvent);
            }
        }
        return new AKAbilityFinishedResult();
    }
}
