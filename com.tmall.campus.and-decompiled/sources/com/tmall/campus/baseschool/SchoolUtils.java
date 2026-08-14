package com.tmall.campus.baseschool;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.api.CampusDBRepository;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.baseschool.bean.CampusUpdateType;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import mtopsdk.mtop.intf.Mtop;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SchoolUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u0019¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/baseschool/SchoolUtils;", "", "", "jsonString", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "parseCampusInfo", "(Ljava/lang/String;)Lcom/tmall/campus/baseschool/bean/CampusInfo;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "newCampusInfo", "", "updateCurrentCampus", "(Landroid/content/Context;Lcom/tmall/campus/baseschool/bean/CampusInfo;)V", "Lcom/tmall/campus/baseschool/bean/CampusUpdateType;", "type", "Lkotlinx/coroutines/Job;", "updateCampusChangeType", "(Landroid/content/Context;Lcom/tmall/campus/baseschool/bean/CampusUpdateType;)Lkotlinx/coroutines/Job;", "getCampusId", "()Ljava/lang/String;", "campusId", "injectMtopCampusHeader", "(Landroid/content/Context;Ljava/lang/String;)V", "campusInfo", "saveCampusInfo", "(Lcom/tmall/campus/baseschool/bean/CampusInfo;)V", "loadCampusFromStorage", "()Lcom/tmall/campus/baseschool/bean/CampusInfo;", "_currentCampus", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "currentCampus", "getCurrentCampus", "setCurrentCampus", "<init>", "()V", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SchoolUtils {

    @NotNull
    public static final SchoolUtils INSTANCE = new SchoolUtils();

    @Nullable
    public static CampusInfo _currentCampus;

    @Nullable
    public final CampusInfo getCurrentCampus() {
        if (_currentCampus == null) {
            _currentCampus = loadCampusFromStorage();
        }
        return _currentCampus;
    }

    @Nullable
    public final CampusInfo parseCampusInfo(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            return (CampusInfo) JSON.parseObject(jsonString, CampusInfo.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void updateCurrentCampus(@NotNull Context context, @NotNull CampusInfo newCampusInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newCampusInfo, "newCampusInfo");
        CampusInfo currentCampus = getCurrentCampus();
        boolean z = !Intrinsics.areEqual(currentCampus != null ? currentCampus.getId() : null, newCampusInfo.getId());
        _currentCampus = newCampusInfo;
        saveCampusInfo(newCampusInfo);
        injectMtopCampusHeader(context, newCampusInfo.getId());
        if (z) {
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new CampusChangeEvent(newCampusInfo), false, false, 6, null);
        }
        LiveEventBus.send$default(LiveEventBus.INSTANCE, newCampusInfo, false, false, 6, null);
    }

    public final void injectMtopCampusHeader(Context context, String campusId) {
        Map<String, String> mtopGlobalHeaders = Mtop.instance(Mtop.InterfaceC25476Id.INNER, AppInfo.getAppContext(), AppInfo.getTTID()).getMtopConfig().mtopGlobalHeaders;
        Intrinsics.checkNotNullExpressionValue(mtopGlobalHeaders, "mtopGlobalHeaders");
        mtopGlobalHeaders.put("x-campus-id", campusId);
        updateCampusChangeType(context, CampusUpdateType.SELECT);
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseschool.SchoolUtils$updateCampusChangeType$1 */
    /* JADX INFO: compiled from: SchoolUtils.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.baseschool.SchoolUtils$updateCampusChangeType$1", m86453f = "SchoolUtils.kt", m86454i = {}, m86455l = {85}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CampusUpdateType $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214301(CampusUpdateType campusUpdateType, Continuation<? super C214301> continuation) {
            super(2, continuation);
            this.$type = campusUpdateType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214301(this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) KVPreferences.INSTANCE.get("enable_push_notification", Boxing.boxBoolean(true))).booleanValue()) {
                    return Unit.INSTANCE;
                }
                CampusDBRepository campusDBRepository = CampusDBRepository.INSTANCE;
                String value = this.$type.getValue();
                this.label = 1;
                if (campusDBRepository.updateCampusChange(value, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job updateCampusChangeType(@NotNull Context context, @NotNull CampusUpdateType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return CoroutineExtensionsKt.launch$default(context, Dispatchers.getIO(), (CoroutineStart) null, new C214301(type, null), 2, (Object) null);
    }

    public final void saveCampusInfo(CampusInfo campusInfo) {
        KVPreferences.INSTANCE.put("campus", JSON.toJSONString(campusInfo));
    }

    @Nullable
    public final String getCampusId() {
        CampusInfo campusInfo;
        try {
            String str = (String) KVPreferences.INSTANCE.get("campus", "");
            if (!(!StringsKt__StringsJVMKt.isBlank(str)) || (campusInfo = parseCampusInfo(str)) == null) {
                return null;
            }
            return campusInfo.getId();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final CampusInfo loadCampusFromStorage() {
        try {
            String str = (String) KVPreferences.INSTANCE.get("campus", "");
            if (!StringsKt__StringsJVMKt.isBlank(str)) {
                return parseCampusInfo(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
