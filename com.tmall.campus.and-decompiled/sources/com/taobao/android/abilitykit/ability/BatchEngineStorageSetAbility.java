package com.taobao.android.abilitykit.ability;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.megautils.KeyPathUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BatchEngineStorageSetAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class BatchEngineStorageSetAbility extends AKBaseAbility<AKAbilityRuntimeContext> {

    @NotNull
    public static final String BATCHENGINESTORAGESET = "4265000693395010670";

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    public AKAbilityExecuteResult<?> onExecuteWithData(@NotNull AKBaseAbilityData abilityData, @NotNull AKAbilityRuntimeContext abilityRuntimeContext, @NotNull AKIAbilityCallback akiAbilityCallback) {
        Set<Map.Entry<String, Object>> setEntrySet;
        Intrinsics.checkNotNullParameter(abilityData, "abilityData");
        Intrinsics.checkNotNullParameter(abilityRuntimeContext, "abilityRuntimeContext");
        Intrinsics.checkNotNullParameter(akiAbilityCallback, "akiAbilityCallback");
        AKAbilityEngine abilityEngine = abilityRuntimeContext.getAbilityEngine();
        Intrinsics.checkNotNullExpressionValue(abilityEngine, "abilityRuntimeContext.abilityEngine");
        JSONObject jSONObject = abilityData.getParams().getJSONObject("pairs");
        if (jSONObject != null && (setEntrySet = jSONObject.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "it.key");
                KeyPathUtils.setValue((String) key, abilityEngine.getEngineStorage(), entry.getValue());
            }
        }
        return new AKAbilityFinishedResult();
    }

    /* JADX INFO: compiled from: BatchEngineStorageSetAbility.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
