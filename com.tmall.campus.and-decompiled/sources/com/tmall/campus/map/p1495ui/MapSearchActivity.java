package com.tmall.campus.map.p1495ui;

import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.amap.api.maps.model.LatLng;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.anythink.core.common.p157m.C4902f;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.p1574uc.webview.export.media.MessageID;
import com.tmall.campus.map.LocationMapper;
import com.tmall.campus.map.R$id;
import com.tmall.campus.map.R$layout;
import com.tmall.campus.map.bean.LatLon;
import com.tmall.campus.map.bean.event.CameraPositionEvent;
import com.tmall.campus.map.service.ILocationService;
import com.tmall.campus.map.widget.CampusMapView;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.widget.CleanableEditText;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.route.bean.LocationInfo;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.SoftHideKeyBoardUtil;

/* JADX INFO: compiled from: MapSearchActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/map/search")
@Metadata(m86442d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 k2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001kB\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010<\u001a\u00020\u00152\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020BH\u0002J\u001a\u0010C\u001a\u0004\u0018\u00010-2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020EH\u0002J\b\u0010G\u001a\u00020-H\u0016J\u0012\u0010H\u001a\u00020B2\b\u0010I\u001a\u0004\u0018\u00010JH\u0002J\b\u0010K\u001a\u00020BH\u0002J\b\u0010L\u001a\u00020BH\u0002J\u0012\u0010M\u001a\u00020B2\b\u0010N\u001a\u0004\u0018\u00010OH\u0002J\u0012\u0010P\u001a\u00020B2\b\u0010N\u001a\u0004\u0018\u00010OH\u0002J\u0012\u0010Q\u001a\u00020\u00152\b\u0010R\u001a\u0004\u0018\u00010>H\u0002J\u0010\u0010S\u001a\u00020B2\u0006\u0010T\u001a\u00020@H\u0016J\u0010\u0010U\u001a\u00020B2\u0006\u0010T\u001a\u00020@H\u0016J\u0012\u0010V\u001a\u00020B2\b\u0010N\u001a\u0004\u0018\u00010OH\u0014J\b\u0010W\u001a\u00020BH\u0014J\b\u0010X\u001a\u00020BH\u0014J\u001a\u0010Y\u001a\u00020B2\b\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u0010\\\u001a\u00020@H\u0016J\u001a\u0010]\u001a\u00020B2\b\u0010^\u001a\u0004\u0018\u00010_2\u0006\u0010\\\u001a\u00020@H\u0016J\b\u0010`\u001a\u00020BH\u0014J\u0010\u0010a\u001a\u00020B2\u0006\u0010b\u001a\u00020OH\u0014J\b\u0010c\u001a\u00020BH\u0002J\b\u0010d\u001a\u00020BH\u0002J\b\u0010e\u001a\u00020BH\u0002J\b\u0010f\u001a\u00020BH\u0002J\u0010\u0010g\u001a\u00020B2\u0006\u0010h\u001a\u00020-H\u0002J\"\u0010i\u001a\u00020B2\b\b\u0002\u0010h\u001a\u00020-2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020EH\u0002J\b\u0010j\u001a\u00020BH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b \u0010\u001aR\u001d\u0010\"\u001a\u0004\u0018\u00010#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b)\u0010*R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00100\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b2\u00103R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00107\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b9\u0010:¨\u0006l"}, m86443d2 = {"Lcom/tmall/campus/map/ui/MapSearchActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "Lcom/amap/api/services/poisearch/PoiSearch$OnPoiSearchListener;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "()V", "adapter", "Lcom/tmall/campus/map/ui/SearchLocationAdapter;", "cetSearch", "Lcom/tmall/campus/ui/widget/CleanableEditText;", "getCetSearch", "()Lcom/tmall/campus/ui/widget/CleanableEditText;", "cetSearch$delegate", "Lkotlin/Lazy;", "chooseLocation", "Lcom/tmall/campus/route/bean/LocationInfo;", "flContainer", "Landroid/widget/FrameLayout;", "getFlContainer", "()Landroid/widget/FrameLayout;", "flContainer$delegate", "isInputSearch", "", "Ljava/lang/Boolean;", "ivBack", "Landroid/widget/ImageView;", "getIvBack", "()Landroid/widget/ImageView;", "ivBack$delegate", "ivCurrentLoc", "getIvCurrentLoc", "ivCurrentLoc$delegate", "ivLocate", "getIvLocate", "ivLocate$delegate", "locationService", "Lcom/tmall/campus/map/service/ILocationService;", "getLocationService", "()Lcom/tmall/campus/map/service/ILocationService;", "locationService$delegate", "mapView", "Lcom/tmall/campus/map/widget/CampusMapView;", "getMapView", "()Lcom/tmall/campus/map/widget/CampusMapView;", "mapView$delegate", "myCity", "", "myLocation", "Lcom/amap/api/maps/model/LatLng;", "rvLocation", "Landroidx/recyclerview/widget/RecyclerView;", "getRvLocation", "()Landroidx/recyclerview/widget/RecyclerView;", "rvLocation$delegate", "searchJob", "Lkotlinx/coroutines/Job;", "tvConfirm", "Landroid/widget/TextView;", "getTvConfirm", "()Landroid/widget/TextView;", "tvConfirm$delegate", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "getLayoutId", "", "getLocationListNearby", "", "getMyCity", "lat", "", C4902f.f15101D, "getTrackPageName", "hideKeyboard", "token", "Landroid/os/IBinder;", "initEvents", "initLocationList", "initMapView", "savedInstanceState", "Landroid/os/Bundle;", "initView", "isShouldHideKeyboard", "event", "keyBoardHide", "height", "keyBoardShow", "onCreate", MessageID.onDestroy, MessageID.onPause, "onPoiItemSearched", "poiItem", "Lcom/amap/api/services/core/PoiItem;", "retCode", "onPoiSearched", "result", "Lcom/amap/api/services/poisearch/PoiResult;", "onResume", "onSaveInstanceState", "outState", "registerEditTextChange", "registerKeyBoardChangeListener", "registerLocateEvent", "registerMapChangeListener", "requestLocationListByKeyword", "keyWord", "requestLocationListByLatLon", "startWorkTask", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMapSearchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapSearchActivity.kt\ncom/tmall/campus/map/ui/MapSearchActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1#2:333\n*E\n"})
public final class MapSearchActivity extends BaseScreenshotActivity implements PoiSearch.OnPoiSearchListener, SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {

    @Nullable
    public SearchLocationAdapter adapter;

    @Nullable
    public LocationInfo chooseLocation;

    @Nullable
    public Boolean isInputSearch;

    @Nullable
    public String myCity;

    @Nullable
    public LatLng myLocation;

    @Nullable
    public Job searchJob;

    /* JADX INFO: renamed from: flContainer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flContainer = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$flContainer$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FrameLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.fl_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (FrameLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: mapView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapView = LazyKt__LazyJVMKt.lazy(new Function0<CampusMapView>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$mapView$2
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

    /* JADX INFO: renamed from: cetSearch$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy cetSearch = LazyKt__LazyJVMKt.lazy(new Function0<CleanableEditText>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$cetSearch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CleanableEditText invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cet_search);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CleanableEditText) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: rvLocation$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rvLocation = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$rvLocation$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.rv_location);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivCurrentLoc$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivCurrentLoc = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$ivCurrentLoc$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_current_loc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivLocate$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivLocate = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$ivLocate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_locate);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivBack$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivBack = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$ivBack$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_back);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvConfirm$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvConfirm = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$tvConfirm$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_confirm);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: locationService$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy locationService = LazyKt__LazyJVMKt.lazy(new Function0<ILocationService>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$locationService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ILocationService invoke() {
            return (ILocationService) DRouter.build(ILocationService.class).getService(new Object[0]);
        }
    });

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return 0;
    }

    @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
    public void onPoiItemSearched(@Nullable PoiItem poiItem, int retCode) {
    }

    public final FrameLayout getFlContainer() {
        return (FrameLayout) this.flContainer.getValue();
    }

    public final CampusMapView getMapView() {
        return (CampusMapView) this.mapView.getValue();
    }

    public final CleanableEditText getCetSearch() {
        return (CleanableEditText) this.cetSearch.getValue();
    }

    public final RecyclerView getRvLocation() {
        return (RecyclerView) this.rvLocation.getValue();
    }

    public final ImageView getIvCurrentLoc() {
        return (ImageView) this.ivCurrentLoc.getValue();
    }

    public final ImageView getIvLocate() {
        return (ImageView) this.ivLocate.getValue();
    }

    private final ImageView getIvBack() {
        return (ImageView) this.ivBack.getValue();
    }

    private final TextView getTvConfirm() {
        return (TextView) this.tvConfirm.getValue();
    }

    public final ILocationService getLocationService() {
        return (ILocationService) this.locationService.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_map_search);
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        new SoftHideKeyBoardUtil(this);
        initView(savedInstanceState);
        initEvents();
        startWorkTask();
    }

    public final void initView(Bundle savedInstanceState) {
        initMapView(savedInstanceState);
        initLocationList();
    }

    private final void initEvents() {
        registerEditTextChange();
        registerLocateEvent();
        registerMapChangeListener();
        registerKeyBoardChangeListener();
        final Intent intent = getIntent();
        ViewExtensionsKt.setOnThrottleClickListener(getIvBack(), new Function0<Unit>() { // from class: com.tmall.campus.map.ui.MapSearchActivity.initEvents.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Intent startIntent = intent;
                if (startIntent != null) {
                    Intrinsics.checkNotNullExpressionValue(startIntent, "$startIntent");
                    WVCallbackManager.setCallbackResult(startIntent, (String) null);
                }
                this.finish();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvConfirm(), new Function0<Unit>() { // from class: com.tmall.campus.map.ui.MapSearchActivity.initEvents.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LocationInfo locationInfo;
                if (intent != null && (locationInfo = this.chooseLocation) != null) {
                    Intent intent2 = intent;
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("latitude", Double.valueOf(locationInfo.getLatitude())), TuplesKt.m86450to("longitude", Double.valueOf(locationInfo.getLongitude())), TuplesKt.m86450to("name", locationInfo.getFeatureName()), TuplesKt.m86450to("address", locationInfo.getAddress()));
                    Intrinsics.checkNotNull(intent2);
                    WVCallbackManager.setCallbackResult(intent2, (Map<String, ? extends Object>) mapMutableMapOf);
                }
                this.finish();
            }
        });
    }

    public final void initMapView(Bundle savedInstanceState) {
        getFlContainer().addView(getMapView());
        getMapView().setLogoBottomMargin((int) UnitExtensionsKt.getDp(13));
        getMapView().onCreate(savedInstanceState);
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C223651(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.ui.MapSearchActivity$initMapView$1 */
    /* JADX INFO: compiled from: MapSearchActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.ui.MapSearchActivity$initMapView$1", m86453f = "MapSearchActivity.kt", m86454i = {}, m86455l = {129}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223651(Continuation<? super C223651> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapSearchActivity.this.new C223651(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            LatLon latLon;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ILocationService locationService = MapSearchActivity.this.getLocationService();
                if (locationService == null) {
                    latLon = null;
                    if (latLon != null) {
                        MapSearchActivity mapSearchActivity = MapSearchActivity.this;
                        Log.d("MapSearchActivity", "initMapView: " + latLon);
                        mapSearchActivity.myCity = mapSearchActivity.getMyCity(latLon.getLatitude(), latLon.getLongitude());
                    }
                    return Unit.INSTANCE;
                }
                MapSearchActivity mapSearchActivity2 = MapSearchActivity.this;
                this.label = 1;
                obj = ILocationService.DefaultImpls.getMyLocation$default(locationService, mapSearchActivity2, 0L, this, 2, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            latLon = (LatLon) obj;
            if (latLon != null) {
            }
            return Unit.INSTANCE;
        }
    }

    public final String getMyCity(double lat, double lon) {
        try {
            List<Address> fromLocation = new Geocoder(this, Locale.getDefault()).getFromLocation(lat, lon, 1);
            if (fromLocation == null || !(!fromLocation.isEmpty())) {
                return null;
            }
            return fromLocation.get(0).getLocality();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void initLocationList() {
        SearchLocationAdapter searchLocationAdapter = new SearchLocationAdapter();
        searchLocationAdapter.setOnLocationSelected(new Function1<LocationInfo, Unit>() { // from class: com.tmall.campus.map.ui.MapSearchActivity$initLocationList$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LocationInfo locationInfo) {
                invoke2(locationInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LocationInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Log.d("MapSearchActivity", "initLocationList: " + it);
                if (!Intrinsics.areEqual(this.this$0.isInputSearch, Boolean.TRUE)) {
                    this.this$0.getMapView().centerSwitchTo(new LatLng(it.getLatitude(), it.getLongitude()), Float.valueOf(16.0f));
                }
                this.this$0.chooseLocation = it;
            }
        });
        this.adapter = searchLocationAdapter;
        RecyclerView rvLocation = getRvLocation();
        rvLocation.setAdapter(this.adapter);
        rvLocation.setLayoutManager(new LinearLayoutManager(this));
        rvLocation.setItemAnimator(null);
    }

    public final void registerEditTextChange() {
        getCetSearch().setTextChangeListener(new CleanableEditText.EditTextChangeListener() { // from class: com.tmall.campus.map.ui.MapSearchActivity.registerEditTextChange.1
            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void beforeTextChanged(@Nullable String s) {
            }

            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void onTextChanged(@Nullable String s, int count) {
            }

            @Override // com.tmall.campus.ui.widget.CleanableEditText.EditTextChangeListener
            public void afterTextChanged(@Nullable String s) {
                Job job;
                Log.d("MapSearchActivity", "afterTextChanged: " + s);
                if (MapSearchActivity.this.searchJob == null || ((job = MapSearchActivity.this.searchJob) != null && job.isCompleted())) {
                    MapSearchActivity mapSearchActivity = MapSearchActivity.this;
                    mapSearchActivity.searchJob = CoroutineExtensionsKt.launch$default((AppCompatActivity) mapSearchActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new MapSearchActivity$registerEditTextChange$1$afterTextChanged$1(s, MapSearchActivity.this, null), 2, (Object) null);
                }
            }
        });
    }

    public final void registerLocateEvent() {
        getIvLocate().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.map.ui.MapSearchActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapSearchActivity.registerLocateEvent$lambda$2(this.f$0, view);
            }
        });
    }

    public static final void registerLocateEvent$lambda$2(MapSearchActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new MapSearchActivity$registerLocateEvent$1$1(this$0, null), 2, (Object) null);
    }

    public final void registerMapChangeListener() {
        getMapView().registerCameraChangeListener(new Function1<CameraPositionEvent, Unit>() { // from class: com.tmall.campus.map.ui.MapSearchActivity.registerMapChangeListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CameraPositionEvent cameraPositionEvent) {
                invoke2(cameraPositionEvent);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CameraPositionEvent it) {
                LatLon centerLocation;
                Intrinsics.checkNotNullParameter(it, "it");
                if (Intrinsics.areEqual(MapSearchActivity.this.isInputSearch, Boolean.TRUE) || (centerLocation = it.getCenterLocation()) == null) {
                    return;
                }
                MapSearchActivity.this.requestLocationListByLatLon("", centerLocation.getLatitude(), centerLocation.getLongitude());
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.ui.MapSearchActivity$startWorkTask$1 */
    /* JADX INFO: compiled from: MapSearchActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.ui.MapSearchActivity$startWorkTask$1", m86453f = "MapSearchActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223681(Continuation<? super C223681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapSearchActivity.this.new C223681(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CampusMapView.locateMyLocation$default(MapSearchActivity.this.getMapView(), false, 1, null);
                MapSearchActivity.this.getLocationListNearby();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void startWorkTask() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C223681(null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_MapSearch";
    }

    public final void getLocationListNearby() {
        getMapView().startLocationUpdater();
        getMapView().registerOnceListener(new Function1<Location, Unit>() { // from class: com.tmall.campus.map.ui.MapSearchActivity.getLocationListNearby.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Location location) {
                invoke2(location);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Location location) {
                if (location != null) {
                    MapSearchActivity mapSearchActivity = MapSearchActivity.this;
                    Log.d("MapSearchActivity", "getLocationListNearby: " + location);
                    MapSearchActivity.requestLocationListByLatLon$default(mapSearchActivity, null, location.getLatitude(), location.getLongitude(), 1, null);
                    mapSearchActivity.myLocation = new LatLng(location.getLatitude(), location.getLongitude());
                }
            }
        });
    }

    public static /* synthetic */ void requestLocationListByLatLon$default(MapSearchActivity mapSearchActivity, String str, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        mapSearchActivity.requestLocationListByLatLon(str, d, d2);
    }

    public final void requestLocationListByLatLon(String keyWord, double lat, double lon) {
        PoiSearch.Query query = new PoiSearch.Query(keyWord, "", "");
        query.setPageSize(20);
        query.setPageNum(0);
        PoiSearch poiSearch = new PoiSearch(this, query);
        poiSearch.setBound(new PoiSearch.SearchBound(new LatLonPoint(lat, lon), 7000));
        poiSearch.setOnPoiSearchListener(this);
        poiSearch.searchPOIAsyn();
    }

    public final void requestLocationListByKeyword(String keyWord) {
        String str = this.myCity;
        if (str == null) {
            str = "";
        }
        PoiSearch.Query query = new PoiSearch.Query(keyWord, "", str);
        query.setPageSize(20);
        query.setPageNum(0);
        PoiSearch poiSearch = new PoiSearch(this, query);
        poiSearch.setOnPoiSearchListener(this);
        poiSearch.searchPOIAsyn();
    }

    @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
    public void onPoiSearched(@Nullable PoiResult result, int retCode) {
        LatLng latLng;
        List<LocationInfo> listTransform;
        SearchLocationAdapter searchLocationAdapter;
        StringBuilder sb = new StringBuilder();
        sb.append("onPoiSearched: result: ");
        sb.append(result);
        sb.append(", size: ");
        sb.append(result != null ? result.getPois() : null);
        sb.append(" code: ");
        sb.append(retCode);
        Log.d("MapSearchActivity", sb.toString());
        if (retCode != 1000) {
            return;
        }
        ArrayList<PoiItem> pois = result != null ? result.getPois() : null;
        if (pois == null || (latLng = this.myLocation) == null || (listTransform = new LocationMapper(latLng).transform(pois)) == null || (searchLocationAdapter = this.adapter) == null) {
            return;
        }
        searchLocationAdapter.setData(listTransform);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0 && isShouldHideKeyboard(ev)) {
            hideKeyboard(getCetSearch().getWindowToken());
        }
        return super.dispatchTouchEvent(ev);
    }

    public final boolean isShouldHideKeyboard(MotionEvent event) {
        int[] iArr = {0, 0};
        getMapView().getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return event != null && event.getRawX() > ((float) i) && event.getRawX() < ((float) (getMapView().getWidth() + i)) && event.getRawY() > ((float) i2) && event.getRawY() < ((float) (getMapView().getHeight() + i2));
    }

    private final void hideKeyboard(IBinder token) {
        if (token != null) {
            ViewExtensionsKt.visible(getIvCurrentLoc());
            getCetSearch().clearFocus();
            Object systemService = getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(token, 2);
        }
    }

    private final void registerKeyBoardChangeListener() {
        new SoftKeyBoardHelper(this).setListener(this);
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        ViewExtensionsKt.gone(getIvCurrentLoc());
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        getCetSearch().clearFocus();
        hideKeyboard(getCetSearch().getWindowToken());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        getMapView().onResume();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getMapView().onPause();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getMapView().onSaveInstanceState(outState);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getMapView().stopLocationUpdater();
        getMapView().onDestroy();
    }
}
