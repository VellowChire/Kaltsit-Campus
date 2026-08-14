package com.tmall.campus.school.p1498ui;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.anythink.core.common.p157m.C4902f;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseschool.api.CampusDBRepository;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.map.bean.LatLon;
import com.tmall.campus.map.service.ILocationService;
import com.tmall.campus.school.CampusExtensionsKt;
import com.tmall.campus.utils.AppInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 12\u00020\u0001:\u00011B\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u001c\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020$H\u0002J\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J2\u0010\u0017\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020\r2\b\b\u0002\u0010\"\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020/H\u0086@¢\u0006\u0002\u00100R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001f\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/school/ui/CampusViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "filteredOutList", "", "", "locationService", "Lcom/tmall/campus/map/service/ILocationService;", "getLocationService", "()Lcom/tmall/campus/map/service/ILocationService;", "locationService$delegate", "Lkotlin/Lazy;", "mCurrentRadius", "", "mNearbyRadius", "myLocation", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/map/bean/LatLon;", "getMyLocation", "()Landroidx/lifecycle/MutableLiveData;", "nearbyCampusList", "", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "getNearbyCampusList", "nearestCampus", "getNearestCampus", "searchCampusList", "getSearchCampusList", "calculateDistance", "lat", "", C4902f.f15101D, "entityLat", "entityLon", "nearbyRadius", "item", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "filterNotTmallCampusSchool", "campusList", "", "currentRadius", "(DDIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCampusByKeyword", "keyWord", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestMyCampusByLocate", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "biz_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCampusViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusViewModel.kt\ncom/tmall/campus/school/ui/CampusViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1002#2,2:144\n819#2:146\n847#2,2:147\n1#3:149\n*S KotlinDebug\n*F\n+ 1 CampusViewModel.kt\ncom/tmall/campus/school/ui/CampusViewModel\n*L\n80#1:144,2\n131#1:146\n131#1:147,2\n*E\n"})
public final class CampusViewModel extends ViewModel {

    @NotNull
    public List<String> filteredOutList;

    @NotNull
    public final MutableLiveData<LatLon> myLocation = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<CampusInfo> nearestCampus = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<CampusInfo>> nearbyCampusList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<CampusInfo>> searchCampusList = new MutableLiveData<>();

    /* JADX INFO: renamed from: locationService$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy locationService = LazyKt__LazyJVMKt.lazy(new Function0<ILocationService>() { // from class: com.tmall.campus.school.ui.CampusViewModel$locationService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ILocationService invoke() {
            return (ILocationService) DRouter.build(ILocationService.class).getService(new Object[0]);
        }
    });
    public final int mCurrentRadius = ConfigUtils.readIntConfig("current_search_radius", 5000);
    public final int mNearbyRadius = ConfigUtils.readIntConfig("nearby_search_radius", 20000);

    /* JADX INFO: renamed from: com.tmall.campus.school.ui.CampusViewModel$getNearbyCampusList$1 */
    /* JADX INFO: compiled from: CampusViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.school.ui.CampusViewModel", m86453f = "CampusViewModel.kt", m86454i = {0, 0, 0, 0, 0, 0}, m86455l = {66}, m86456m = "getNearbyCampusList", m86457n = {"this", "resultList", "lat", C4902f.f15101D, "currentRadius", "nearbyRadius"}, m86458s = {"L$0", "L$1", "D$0", "D$1", "I$0", "I$1"})
    public static final class C228371 extends ContinuationImpl {
        double D$0;
        double D$1;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C228371(Continuation<? super C228371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CampusViewModel.this.getNearbyCampusList(0.0d, 0.0d, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.school.ui.CampusViewModel$queryCampusByKeyword$1 */
    /* JADX INFO: compiled from: CampusViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.school.ui.CampusViewModel", m86453f = "CampusViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME}, m86456m = "queryCampusByKeyword", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C228381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C228381(Continuation<? super C228381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CampusViewModel.this.queryCampusByKeyword(null, this);
        }
    }

    public CampusViewModel() {
        this.filteredOutList = new ArrayList();
        try {
            List<String> array = JSON.parseArray(ConfigUtils.readStringConfig("filtered_out_campus_list", ""), String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            this.filteredOutList = array;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final MutableLiveData<LatLon> getMyLocation() {
        return this.myLocation;
    }

    @NotNull
    public final MutableLiveData<CampusInfo> getNearestCampus() {
        return this.nearestCampus;
    }

    @NotNull
    public final MutableLiveData<List<CampusInfo>> getNearbyCampusList() {
        return this.nearbyCampusList;
    }

    @NotNull
    public final MutableLiveData<List<CampusInfo>> getSearchCampusList() {
        return this.searchCampusList;
    }

    public final ILocationService getLocationService() {
        return (ILocationService) this.locationService.getValue();
    }

    @Nullable
    public final Object requestMyCampusByLocate(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        ILocationService locationService = getLocationService();
        if (locationService == null) {
            return Unit.INSTANCE;
        }
        Object myLocationByThirdParty = locationService.getMyLocationByThirdParty(context, new Function1<LatLon, Unit>() { // from class: com.tmall.campus.school.ui.CampusViewModel.requestMyCampusByLocate.2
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
                if (latLon == null) {
                    CampusViewModel.this.getMyLocation().postValue(new LatLon(39.909187d, 116.397451d));
                } else {
                    CampusViewModel.this.getMyLocation().postValue(latLon);
                }
            }
        }, continuation);
        return myLocationByThirdParty == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? myLocationByThirdParty : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0087 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x003a, B:23:0x0077, B:25:0x0087, B:27:0x0091, B:29:0x009d, B:31:0x00a7, B:33:0x00af, B:35:0x00c1, B:38:0x00c9, B:40:0x00cf, B:42:0x00de, B:44:0x00ea, B:45:0x00f0, B:47:0x0121, B:48:0x0129, B:50:0x0133, B:51:0x013f, B:53:0x0145, B:55:0x0152, B:57:0x0159, B:58:0x0163, B:59:0x016e, B:61:0x017b, B:63:0x0182, B:64:0x0199, B:65:0x01a4), top: B:72:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a4 A[Catch: Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x003a, B:23:0x0077, B:25:0x0087, B:27:0x0091, B:29:0x009d, B:31:0x00a7, B:33:0x00af, B:35:0x00c1, B:38:0x00c9, B:40:0x00cf, B:42:0x00de, B:44:0x00ea, B:45:0x00f0, B:47:0x0121, B:48:0x0129, B:50:0x0133, B:51:0x013f, B:53:0x0145, B:55:0x0152, B:57:0x0159, B:58:0x0163, B:59:0x016e, B:61:0x017b, B:63:0x0182, B:64:0x0199, B:65:0x01a4), top: B:72:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getNearbyCampusList(double d, double d2, int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        C228371 c228371;
        CampusViewModel campusViewModel;
        List<CampusInfo> arrayList;
        int i3;
        int iFloatValue;
        double d3;
        double d4;
        List list;
        int i4;
        int i5;
        if (continuation instanceof C228371) {
            c228371 = (C228371) continuation;
            int i6 = c228371.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c228371.label = i6 - Integer.MIN_VALUE;
            } else {
                c228371 = new C228371(continuation);
            }
        }
        Object objQueryAllValidCampus = c228371.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c228371.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objQueryAllValidCampus);
            try {
                arrayList = new ArrayList<>();
                CampusDBRepository campusDBRepository = CampusDBRepository.INSTANCE;
                c228371.L$0 = this;
                c228371.L$1 = arrayList;
                c228371.D$0 = d;
                c228371.D$1 = d2;
                i3 = i;
                c228371.I$0 = i3;
                c228371.I$1 = i2;
                c228371.label = 1;
                objQueryAllValidCampus = campusDBRepository.queryAllValidCampus(c228371);
                if (objQueryAllValidCampus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                campusViewModel = this;
                iFloatValue = i2;
                d3 = d2;
                d4 = d;
                list = (List) objQueryAllValidCampus;
                StringBuilder sb = new StringBuilder();
                sb.append("getNearbyCampusList: ");
                sb.append(list == null ? Boxing.boxInt(list.size()) : null);
                Log.d("CampusViewModel", sb.toString());
                if (list == null) {
                    campusViewModel.nearbyCampusList.postValue(null);
                }
            } catch (Exception e) {
                e = e;
                campusViewModel = this;
                e.printStackTrace();
                campusViewModel.nearbyCampusList.postValue(null);
                campusViewModel.nearestCampus.postValue(null);
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iFloatValue = c228371.I$1;
            i3 = c228371.I$0;
            d3 = c228371.D$1;
            d4 = c228371.D$0;
            arrayList = (List) c228371.L$1;
            campusViewModel = (CampusViewModel) c228371.L$0;
            try {
                ResultKt.throwOnFailure(objQueryAllValidCampus);
                list = (List) objQueryAllValidCampus;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getNearbyCampusList: ");
                sb2.append(list == null ? Boxing.boxInt(list.size()) : null);
                Log.d("CampusViewModel", sb2.toString());
                if (list == null && (!list.isEmpty())) {
                    int size = list.size();
                    int i8 = 0;
                    while (i8 < size) {
                        CampusEntity campusEntity = (CampusEntity) list.get(i8);
                        String latitude = campusEntity.getLatitude();
                        String longitude = campusEntity.getLongitude();
                        if (latitude == null || latitude.length() <= 0 || longitude == null || longitude.length() <= 0) {
                            i4 = i8;
                            i5 = size;
                        } else {
                            i4 = i8;
                            i5 = size;
                            CampusInfo campusInfoCalculateDistance = campusViewModel.calculateDistance(d4, d3, latitude, longitude, iFloatValue, campusEntity);
                            if (campusInfoCalculateDistance != null) {
                                Boxing.boxBoolean(arrayList.add(campusInfoCalculateDistance));
                            }
                        }
                        i8 = i4 + 1;
                        size = i5;
                    }
                    Logger.d$default(Logger.INSTANCE, "CampusViewModel", "getNearbyCampusList: resultList:" + arrayList.size(), null, 4, null);
                    if (arrayList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.tmall.campus.school.ui.CampusViewModel$getNearbyCampusList$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt__ComparisonsKt.compareValues(((CampusInfo) t).getDistance(), ((CampusInfo) t2).getDistance());
                            }
                        });
                    }
                    List<CampusInfo> listFilterNotTmallCampusSchool = campusViewModel.filterNotTmallCampusSchool(arrayList);
                    if (listFilterNotTmallCampusSchool.isEmpty()) {
                        campusViewModel.nearbyCampusList.postValue(null);
                        campusViewModel.nearestCampus.postValue(null);
                    } else if (listFilterNotTmallCampusSchool.size() == 1) {
                        Float distance = listFilterNotTmallCampusSchool.get(0).getDistance();
                        if (distance != null) {
                            iFloatValue = (int) distance.floatValue();
                        }
                        if (iFloatValue <= i3) {
                            campusViewModel.nearestCampus.postValue(listFilterNotTmallCampusSchool.get(0));
                        } else {
                            campusViewModel.nearbyCampusList.postValue(listFilterNotTmallCampusSchool);
                            campusViewModel.nearestCampus.postValue(null);
                        }
                    } else {
                        Float distance2 = listFilterNotTmallCampusSchool.get(0).getDistance();
                        if (distance2 != null) {
                            iFloatValue = (int) distance2.floatValue();
                        }
                        if (iFloatValue <= i3) {
                            campusViewModel.nearbyCampusList.postValue(listFilterNotTmallCampusSchool.subList(1, listFilterNotTmallCampusSchool.size()));
                            campusViewModel.nearestCampus.postValue(listFilterNotTmallCampusSchool.get(0));
                        } else {
                            campusViewModel.nearbyCampusList.postValue(listFilterNotTmallCampusSchool);
                            campusViewModel.nearestCampus.postValue(null);
                        }
                    }
                } else {
                    campusViewModel.nearbyCampusList.postValue(null);
                }
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                campusViewModel.nearbyCampusList.postValue(null);
                campusViewModel.nearestCampus.postValue(null);
            }
        }
        return Unit.INSTANCE;
    }

    public final CampusInfo calculateDistance(double lat, double lon, String entityLat, String entityLon, int nearbyRadius, CampusEntity item) {
        Float fValueOf;
        try {
            ILocationService locationService = getLocationService();
            if (locationService != null) {
                LatLon latLon = new LatLon(lat, lon);
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(entityLat);
                double dDoubleValue = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
                Double doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(entityLon);
                fValueOf = Float.valueOf(locationService.calculateDistance(latLon, new LatLon(dDoubleValue, doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d)));
            } else {
                fValueOf = null;
            }
            if ((fValueOf != null ? (int) fValueOf.floatValue() : 0) > nearbyRadius) {
                return null;
            }
            CampusInfo campusInfo = CampusExtensionsKt.toCampusInfo(item);
            campusInfo.setDistance(fValueOf);
            return campusInfo;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final List<CampusInfo> filterNotTmallCampusSchool(List<CampusInfo> campusList) {
        if (AppInfo.INSTANCE.getOnlineDevEnable()) {
            return campusList;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : campusList) {
            if (!this.filteredOutList.contains(((CampusInfo) obj).getId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object queryCampusByKeyword(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C228381 c228381;
        CampusViewModel campusViewModel;
        if (continuation instanceof C228381) {
            c228381 = (C228381) continuation;
            int i = c228381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c228381.label = i - Integer.MIN_VALUE;
            } else {
                c228381 = new C228381(continuation);
            }
        }
        Object objQueryCampusByKeyword = c228381.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c228381.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objQueryCampusByKeyword);
                c228381.L$0 = this;
                c228381.label = 1;
                objQueryCampusByKeyword = CampusDBRepository.INSTANCE.queryCampusByKeyword('%' + str + '%', c228381);
                if (objQueryCampusByKeyword == coroutine_suspended) {
                    return coroutine_suspended;
                }
                campusViewModel = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                campusViewModel = (CampusViewModel) c228381.L$0;
                ResultKt.throwOnFailure(objQueryCampusByKeyword);
            }
            List list = (List) objQueryCampusByKeyword;
            List<CampusInfo> campusInfoList = list != null ? CampusExtensionsKt.toCampusInfoList(list) : null;
            campusViewModel.searchCampusList.postValue(campusInfoList != null ? campusViewModel.filterNotTmallCampusSchool(campusInfoList) : null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }
}
