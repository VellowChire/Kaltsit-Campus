package com.taobao.android.tbabilitykit.p1464dx.recycler;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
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

/* JADX INFO: loaded from: classes6.dex */
public class RecyclerScrollToPositionAbility extends AKBaseAbility<DXUIAbilityRuntimeContext> {
    private static final int ABILITY_ERROR_RECYCLER_SCROLL_TO_POSITION = 30009;
    public static final String RECYCLER_SCROLL_TO_POSITION = "2378982137915074040";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, DXUIAbilityRuntimeContext dXUIAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        DXWidgetNode dXWidgetNodeFindRecentRecyclerLayout;
        DXRuntimeContext dXRootViewRuntimeContext = dXUIAbilityRuntimeContext.getDXRootViewRuntimeContext();
        if (dXRootViewRuntimeContext == null) {
            return new AKAbilityErrorResult(new AKAbilityError(30009, "rootViewContext为空"), true);
        }
        DXWidgetNode widgetNode = dXRootViewRuntimeContext.getWidgetNode();
        if (widgetNode == null) {
            return new AKAbilityErrorResult(new AKAbilityError(30009, "rootWidget为空"), true);
        }
        String string = aKBaseAbilityData.getString("userId");
        if (TextUtils.isEmpty(string)) {
            string = aKBaseAbilityData.getString("recyclerNodeId");
        }
        if (!TextUtils.isEmpty(string)) {
            dXWidgetNodeFindRecentRecyclerLayout = widgetNode.queryWidgetNodeByUserId(string);
        } else {
            dXWidgetNodeFindRecentRecyclerLayout = findRecentRecyclerLayout(dXUIAbilityRuntimeContext.getWidgetNode());
        }
        if (!(dXWidgetNodeFindRecentRecyclerLayout instanceof DXRecyclerLayout)) {
            return new AKAbilityErrorResult(new AKAbilityError(30009, "查找recycler出错"), true);
        }
        String string2 = aKBaseAbilityData.getString(TypedValues.CycleType.S_WAVE_OFFSET);
        final int i = 0;
        if (!TextUtils.isEmpty(string2)) {
            try {
                i = Integer.parseInt(string2);
            } catch (NumberFormatException unused) {
            }
        }
        String string3 = aKBaseAbilityData.getString("animation");
        final boolean zEquals = TextUtils.isEmpty(string3) ? true : "true".equals(string3);
        final DXRecyclerLayout dXRecyclerLayout = (DXRecyclerLayout) dXWidgetNodeFindRecentRecyclerLayout;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.tbabilitykit.dx.recycler.RecyclerScrollToPositionAbility.1
            @Override // java.lang.Runnable
            public void run() {
                DXRecyclerLayout dXRecyclerLayout2 = dXRecyclerLayout;
                if (dXRecyclerLayout2 != null) {
                    dXRecyclerLayout2.scrollToPosForAbility(zEquals, i);
                }
            }
        });
        return new AKAbilityFinishedResult();
    }

    public DXRecyclerLayout findRecentRecyclerLayout(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return null;
        }
        if (dXWidgetNode instanceof DXRecyclerLayout) {
            return (DXRecyclerLayout) dXWidgetNode;
        }
        return findRecentRecyclerLayout(dXWidgetNode.getParentWidget());
    }
}
