package com.tmall.campus.map.p1495ui;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.maps.model.LatLng;
import com.p1574uc.webview.export.media.MessageID;
import com.tmall.campus.map.widget.CampusMapView;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: compiled from: MapTestActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u001a\u0010\bJ\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\bJ\u001a\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0013\u0010\u0011R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/map/ui/MapTestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "()V", MessageID.onPause, "outState", "onSaveInstanceState", MessageID.onDestroy, "doOnCreate", "(Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testLocateMyPosition", "testDrawArea", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testDrawPath", "testSearch", "Lcom/tmall/campus/map/widget/CampusMapView;", "mapView$delegate", "Lkotlin/Lazy;", "getMapView", "()Lcom/tmall/campus/map/widget/CampusMapView;", "mapView", "<init>", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MapTestActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: mapView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapView = LazyKt__LazyJVMKt.lazy(new Function0<CampusMapView>() { // from class: com.tmall.campus.map.ui.MapTestActivity$mapView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusMapView invoke() {
            return new CampusMapView(this.this$0, null, 0, 6, null);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.map.ui.MapTestActivity$testDrawArea$1 */
    /* JADX INFO: compiled from: MapTestActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.ui.MapTestActivity", m86453f = "MapTestActivity.kt", m86454i = {0}, m86455l = {58}, m86456m = "testDrawArea", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C223701 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C223701(Continuation<? super C223701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapTestActivity.this.testDrawArea(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.ui.MapTestActivity$testDrawPath$1 */
    /* JADX INFO: compiled from: MapTestActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.ui.MapTestActivity", m86453f = "MapTestActivity.kt", m86454i = {0}, m86455l = {66}, m86456m = "testDrawPath", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C223711 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C223711(Continuation<? super C223711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapTestActivity.this.testDrawPath(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.ui.MapTestActivity$testSearch$1 */
    /* JADX INFO: compiled from: MapTestActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.ui.MapTestActivity", m86453f = "MapTestActivity.kt", m86454i = {}, m86455l = {76}, m86456m = "testSearch", m86457n = {}, m86458s = {})
    public static final class C223721 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C223721(Continuation<? super C223721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapTestActivity.this.testSearch(this);
        }
    }

    private final CampusMapView getMapView() {
        return (CampusMapView) this.mapView.getValue();
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.ui.MapTestActivity$onCreate$1 */
    /* JADX INFO: compiled from: MapTestActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.ui.MapTestActivity$onCreate$1", m86453f = "MapTestActivity.kt", m86454i = {}, m86455l = {33, 34}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bundle $savedInstanceState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223691(Bundle bundle, Continuation<? super C223691> continuation) {
            super(2, continuation);
            this.$savedInstanceState = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapTestActivity.this.new C223691(this.$savedInstanceState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = RTPermissions.requestLocation(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                MapTestActivity mapTestActivity = MapTestActivity.this;
                Bundle bundle = this.$savedInstanceState;
                this.label = 2;
                if (mapTestActivity.doOnCreate(bundle, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C223691(savedInstanceState, null), 2, (Object) null);
    }

    public final Object doOnCreate(Bundle bundle, Continuation<? super Unit> continuation) {
        setContentView(getMapView());
        getMapView().onCreate(bundle);
        AMapLocationClient.updatePrivacyAgree(AppInfo.getAppContext(), true);
        AMapLocationClient.updatePrivacyShow(AppInfo.getAppContext(), true, true);
        testLocateMyPosition();
        return Unit.INSTANCE;
    }

    public final void testLocateMyPosition() {
        CampusMapView.locateMyLocation$default(getMapView(), false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object testDrawArea(Continuation<? super Unit> continuation) {
        C223701 c223701;
        MapTestActivity mapTestActivity;
        if (continuation instanceof C223701) {
            c223701 = (C223701) continuation;
            int i = c223701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223701.label = i - Integer.MIN_VALUE;
            } else {
                c223701 = new C223701(continuation);
            }
        }
        Object objWithContext = c223701.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223701.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            MapTestActivity$testDrawArea$data$1 mapTestActivity$testDrawArea$data$1 = new MapTestActivity$testDrawArea$data$1(null);
            c223701.L$0 = this;
            c223701.label = 1;
            objWithContext = BuildersKt.withContext(io2, mapTestActivity$testDrawArea$data$1, c223701);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            mapTestActivity = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mapTestActivity = (MapTestActivity) c223701.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        CampusMapView.drawArea$default(mapTestActivity.getMapView(), (JSONArray) objWithContext, 0.0f, 0, 0, 14, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object testDrawPath(Continuation<? super Unit> continuation) {
        C223711 c223711;
        MapTestActivity mapTestActivity;
        if (continuation instanceof C223711) {
            c223711 = (C223711) continuation;
            int i = c223711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223711.label = i - Integer.MIN_VALUE;
            } else {
                c223711 = new C223711(continuation);
            }
        }
        Object objWithContext = c223711.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223711.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            MapTestActivity$testDrawPath$data$1 mapTestActivity$testDrawPath$data$1 = new MapTestActivity$testDrawPath$data$1(null);
            c223711.L$0 = this;
            c223711.label = 1;
            objWithContext = BuildersKt.withContext(io2, mapTestActivity$testDrawPath$data$1, c223711);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            mapTestActivity = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mapTestActivity = (MapTestActivity) c223711.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        CampusMapView.drawPath$default(mapTestActivity.getMapView(), (JSONArray) objWithContext, 0.0f, 0, 6, null);
        mapTestActivity.getMapView().centerSwitchTo(new LatLng(30.824943754729897d, 104.18643955622446d), Boxing.boxFloat(16.0f));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object testSearch(Continuation<? super Unit> continuation) {
        C223721 c223721;
        if (continuation instanceof C223721) {
            c223721 = (C223721) continuation;
            int i = c223721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223721.label = i - Integer.MIN_VALUE;
            } else {
                c223721 = new C223721(continuation);
            }
        }
        Object inputTips = c223721.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223721.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(inputTips);
            CampusMapView mapView = getMapView();
            c223721.label = 1;
            inputTips = mapView.getInputTips("阿里巴巴", "杭州", c223721);
            if (inputTips == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(inputTips);
        }
        Log.d("testSearch", String.valueOf((List) inputTips));
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getMapView().onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getMapView().onPause();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getMapView().onSaveInstanceState(outState);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getMapView().onDestroy();
    }
}
