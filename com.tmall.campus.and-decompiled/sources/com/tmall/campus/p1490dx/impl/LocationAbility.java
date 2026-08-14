package com.tmall.campus.p1490dx.impl;

import android.app.Activity;
import android.content.Context;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.didi.drouter.api.DRouter;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.android.abilityidl.ability.AbsLocationAbility;
import com.taobao.android.abilityidl.ability.ILocationRequestLocationEvents;
import com.taobao.android.abilityidl.ability.LocationData;
import com.taobao.android.abilityidl.ability.LocationRequestLocationParams;
import com.tmall.campus.map.bean.LatLon;
import com.tmall.campus.map.service.ILocationService;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LocationAbility.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/dx/impl/LocationAbility;", "Lcom/taobao/android/abilityidl/ability/AbsLocationAbility;", "()V", "getLocationJob", "Lkotlinx/coroutines/Job;", "getCache", "Lcom/alibaba/ability/result/Result;", "Lcom/taobao/android/abilityidl/ability/LocationData;", "Lcom/alibaba/ability/result/ErrorResult;", "abilityContext", "Lcom/alibaba/ability/env/IAbilityContext;", "request", "", "params", "Lcom/taobao/android/abilityidl/ability/LocationRequestLocationParams;", "events", "Lcom/taobao/android/abilityidl/ability/ILocationRequestLocationEvents;", "requestMyLocation", "activity", "Landroid/app/Activity;", "(Lcom/taobao/android/abilityidl/ability/ILocationRequestLocationEvents;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LocationAbility extends AbsLocationAbility {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<String[]> LOCATION_PERMISSION$delegate = LazyKt__LazyJVMKt.lazy(new Function0<String[]>() { // from class: com.tmall.campus.dx.impl.LocationAbility$Companion$LOCATION_PERMISSION$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String[] invoke() {
            return new String[]{C12995g.f54646g, C12995g.f54647h};
        }
    });

    @NotNull
    public static final Lazy<ILocationService> locationService$delegate = LazyKt__LazyJVMKt.lazy(new Function0<ILocationService>() { // from class: com.tmall.campus.dx.impl.LocationAbility$Companion$locationService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ILocationService invoke() {
            return (ILocationService) DRouter.build(ILocationService.class).getService(new Object[0]);
        }
    });

    @Nullable
    public Job getLocationJob;

    /* JADX INFO: compiled from: LocationAbility.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/dx/impl/LocationAbility$Companion;", "", "()V", "LOCATION_PERMISSION", "", "", "getLOCATION_PERMISSION", "()[Ljava/lang/String;", "LOCATION_PERMISSION$delegate", "Lkotlin/Lazy;", "locationService", "Lcom/tmall/campus/map/service/ILocationService;", "getLocationService", "()Lcom/tmall/campus/map/service/ILocationService;", "locationService$delegate", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final String[] getLOCATION_PERMISSION() {
            return (String[]) LocationAbility.LOCATION_PERMISSION$delegate.getValue();
        }

        public final ILocationService getLocationService() {
            return (ILocationService) LocationAbility.locationService$delegate.getValue();
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsLocationAbility
    public void request(@NotNull IAbilityContext abilityContext, @NotNull LocationRequestLocationParams params, @NotNull ILocationRequestLocationEvents events) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(events, "events");
        Context context = abilityContext.getAbilityEnv().getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            events.onError(new ErrorResult("500", "Context is not Activity", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        try {
            Job job = this.getLocationJob;
            if (job != null && (job == null || !job.isCompleted())) {
                return;
            }
            this.getLocationJob = CoroutineExtensionsKt.launch$default(activity, (CoroutineContext) null, (CoroutineStart) null, new C222151(activity, this, events, null), 3, (Object) null);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "request location failed";
            }
            events.onError(new ErrorResult("500", message, (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.dx.impl.LocationAbility$request$1 */
    /* JADX INFO: compiled from: LocationAbility.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.dx.impl.LocationAbility$request$1", m86453f = "LocationAbility.kt", m86454i = {}, m86455l = {51, 63, 64}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ ILocationRequestLocationEvents $events;
        int label;
        final /* synthetic */ LocationAbility this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222151(Activity activity, LocationAbility locationAbility, ILocationRequestLocationEvents iLocationRequestLocationEvents, Continuation<? super C222151> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.this$0 = locationAbility;
            this.$events = iLocationRequestLocationEvents;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222151(this.$activity, this.this$0, this.$events, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C222151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Activity activity = this.$activity;
                Companion companion = LocationAbility.INSTANCE;
                if (!RTPermissions.checkPermission(activity, companion.getLOCATION_PERMISSION())) {
                    if (!RTPermissions.checkPermission(this.$activity, companion.getLOCATION_PERMISSION()) && ((Boolean) KVPreferences.INSTANCE.get(companion.getLOCATION_PERMISSION()[0], Boxing.boxBoolean(false))).booleanValue() && !RTPermissions.shouldShowRequestRationale(this.$activity, companion.getLOCATION_PERMISSION())) {
                        this.$events.onError(new ErrorResult("500", "Location permission denied", (Map) null, 4, (DefaultConstructorMarker) null));
                        return Unit.INSTANCE;
                    }
                    this.label = 2;
                    obj = RTPermissions.requestLocation(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                    }
                } else {
                    LocationAbility locationAbility = this.this$0;
                    ILocationRequestLocationEvents iLocationRequestLocationEvents = this.$events;
                    Activity activity2 = this.$activity;
                    this.label = 1;
                    if (locationAbility.requestMyLocation(iLocationRequestLocationEvents, activity2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        LocationAbility locationAbility2 = this.this$0;
                        ILocationRequestLocationEvents iLocationRequestLocationEvents2 = this.$events;
                        Activity activity3 = this.$activity;
                        this.label = 3;
                        if (locationAbility2.requestMyLocation(iLocationRequestLocationEvents2, activity3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.$events.onError(new ErrorResult("500", "Location permission denied", (Map) null, 4, (DefaultConstructorMarker) null));
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Object requestMyLocation(final ILocationRequestLocationEvents iLocationRequestLocationEvents, Activity activity, Continuation<? super Unit> continuation) {
        ILocationService locationService = INSTANCE.getLocationService();
        if (locationService == null) {
            return Unit.INSTANCE;
        }
        Object myLocationByThirdParty = locationService.getMyLocationByThirdParty(activity, new Function1<LatLon, Unit>() { // from class: com.tmall.campus.dx.impl.LocationAbility.requestMyLocation.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LatLon latLon) {
                invoke2(latLon);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable LatLon latLon) {
                if (latLon != null) {
                    LocationData locationData = new LocationData();
                    locationData.latitude = String.valueOf(latLon.getLatitude());
                    locationData.longitude = String.valueOf(latLon.getLongitude());
                    iLocationRequestLocationEvents.onSuccess(locationData);
                    return;
                }
                iLocationRequestLocationEvents.onError(new ErrorResult("500", "Failed to get location", (Map) null, 4, (DefaultConstructorMarker) null));
            }
        }, continuation);
        return myLocationByThirdParty == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? myLocationByThirdParty : Unit.INSTANCE;
    }

    @Override // com.taobao.android.abilityidl.ability.AbsLocationAbility
    @NotNull
    public Result<LocationData, ErrorResult> getCache(@NotNull IAbilityContext abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        return new Result<>(null, new ErrorResult("501", "getCache not supported", (Map) null, 4, (DefaultConstructorMarker) null));
    }
}
