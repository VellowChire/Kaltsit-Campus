package com.taobao.android.tbabilitykit.locaition;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import com.alibaba.fastjson.JSONObject;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import java.lang.reflect.Field;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TAKAbilityCheckLocationService.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class TAKAbilityCheckLocationService extends AKBaseAbility<AKUIAbilityRuntimeContext> {

    @NotNull
    public static final String CHECKLOCATIONSERVICE = "3520998369804419612";

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static Field sContextField;

    /* JADX INFO: compiled from: TAKAbilityCheckLocationService.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData aKBaseAbilityData, @NotNull AKUIAbilityRuntimeContext abilityRuntimeContext, @NotNull AKIAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(abilityRuntimeContext, "abilityRuntimeContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context = abilityRuntimeContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "abilityRuntimeContext.context");
        AKAbilityFinishedResult aKAbilityFinishedResult = new AKAbilityFinishedResult(checkLocationService(context));
        callback.callback("success", aKAbilityFinishedResult);
        return aKAbilityFinishedResult;
    }

    private final JSONObject checkLocationService(Context context) {
        String str;
        JSONObject jSONObject = new JSONObject();
        Object systemService = context.getSystemService("location");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.location.LocationManager");
        }
        if (isLocationEnabled((LocationManager) systemService)) {
            str = "true";
        } else {
            str = "false";
        }
        jSONObject.put("isOpen", str);
        return jSONObject;
    }

    private final boolean isLocationEnabled(LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return locationManager.isLocationEnabled();
        }
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled(GeocodeSearch.GPS);
    }
}
