package com.taobao.android.abilitykit;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.abilitykit.nsmap.AKAbilityNsMap;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class AKAbilityCenter {
    private static final String TAG = "AKAbilityCenter";
    private final HashMap<String, AKIBuilderAbility> abilityKits = new HashMap<>(50);
    private String mNameSpace;

    public static void init(@Nullable AKAbilityGlobalInitConfig aKAbilityGlobalInitConfig) {
        AKAbilityGlobalCenter.initAbilityKits(aKAbilityGlobalInitConfig.abilityKits);
        AKIAbilityRemoteDebugLog aKIAbilityRemoteDebugLog = aKAbilityGlobalInitConfig.IAbilityRemoteDebugLog;
        if (aKIAbilityRemoteDebugLog != null) {
            AKAbilityGlobalCenter.IAbilityRemoteDebugLog = aKIAbilityRemoteDebugLog;
        }
        AKIUTAbility aKIUTAbility = aKAbilityGlobalInitConfig.iUTTracker;
        if (aKIUTAbility != null) {
            AKAbilityGlobalCenter.iAbilityUTTracker = aKIUTAbility;
        }
        AKAbilityOpenUrl aKAbilityOpenUrl = aKAbilityGlobalInitConfig.abilityOpenUrl;
        if (aKAbilityOpenUrl != null) {
            AKAbilityGlobalCenter.abilityOpenUrl = aKAbilityOpenUrl;
        }
        AKAbilityToolInterface aKAbilityToolInterface = aKAbilityGlobalInitConfig.toolInterface;
        if (aKAbilityToolInterface != null) {
            AKAbilityGlobalCenter.toolInterface = aKAbilityToolInterface;
        }
        IWidgetService iWidgetService = aKAbilityGlobalInitConfig.widgetService;
        if (iWidgetService != null) {
            AKAbilityGlobalCenter.widgetService = iWidgetService;
        }
    }

    public AKAbilityCenter(@NonNull String str) {
        this.mNameSpace = str;
    }

    public boolean registerAbility(String str, AKIBuilderAbility aKIBuilderAbility) {
        if (TextUtils.isEmpty(str) || AKAbilityGlobalCenter.globalAbilityKits.containsKey(str)) {
            return false;
        }
        this.abilityKits.put(str, aKIBuilderAbility);
        return true;
    }

    public void updateNameSpace(String str) {
        this.mNameSpace = str;
    }

    public AKBaseAbility getAbility(long j) {
        return getAbility(String.valueOf(j));
    }

    public AKBaseAbility<AKAbilityRuntimeContext> getAbility(String str) {
        AKIBuilderAbility<Object> aKIBuilderAbility = AKAbilityGlobalCenter.globalAbilityKits.get(str);
        if (aKIBuilderAbility == null) {
            aKIBuilderAbility = this.abilityKits.get(str);
        }
        if (aKIBuilderAbility == null) {
            aKIBuilderAbility = AKAbilityNsMap.INSTANCE.get(str, this.mNameSpace);
        }
        if (aKIBuilderAbility == null) {
            return null;
        }
        return aKIBuilderAbility.build(null);
    }
}
