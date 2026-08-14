package com.tmall.campus.baseschool.api;

import android.database.sqlite.SQLiteOutOfMemoryException;
import android.util.Log;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseschool.CampusEntityMapper;
import com.tmall.campus.baseschool.R$string;
import com.tmall.campus.baseschool.SchoolLogger;
import com.tmall.campus.baseschool.bean.CampusListInfo;
import com.tmall.campus.baseschool.bean.CampusUpdateResponse;
import com.tmall.campus.baseschool.p1485db.dao.CampusDao;
import com.tmall.campus.baseschool.p1485db.database.CampusDataBase;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ResourceUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusDBRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b;\u0010\fJ\u0018\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0019\u0010\tJ\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\tJ\u001e\u0010\u001f\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0002H\u0082@¢\u0006\u0004\b\u001f\u0010 J$\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u00100\u001a\n /*\u0004\u0018\u00010.0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/baseschool/api/CampusDBRepository;", "", "", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "queryAllValidCampus", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "keyword", "queryCampusByKeyword", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "refreshCampusDatabase", "()V", "campusId", "Lkotlin/Function1;", "listener", "queryCampusById", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "lastDataBaseRefreshTime", "updateDifCampusByTime", "(Ljava/lang/Long;)V", "type", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/baseschool/bean/CampusUpdateResponse;", "updateCampusChange", "getLastDatabaseRefreshTime", "()Ljava/lang/String;", "queryCampusEntityById", "Lcom/tmall/campus/baseschool/bean/CampusListInfo$RemoteCampusInfo;", "campusList", "syncRemoteCampus", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastFetch", "Lcom/tmall/campus/baseschool/bean/CampusListInfo;", "getRemoteDifferentCampus", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverSize", "checkDataSize", "(Ljava/lang/String;)V", "Lcom/tmall/campus/baseschool/db/database/CampusDataBase;", "schoolDB", "Lcom/tmall/campus/baseschool/db/database/CampusDataBase;", "Lcom/tmall/campus/baseschool/db/dao/CampusDao;", "schoolDao", "Lcom/tmall/campus/baseschool/db/dao/CampusDao;", "Lcom/tmall/campus/baseschool/api/CampusApiService;", "kotlin.jvm.PlatformType", "campusApiService", "Lcom/tmall/campus/baseschool/api/CampusApiService;", "Lcom/tmall/campus/baseschool/CampusEntityMapper;", "campusEntityMapper$delegate", "Lkotlin/Lazy;", "getCampusEntityMapper", "()Lcom/tmall/campus/baseschool/CampusEntityMapper;", "campusEntityMapper", "Ljava/util/concurrent/atomic/AtomicInteger;", "retryTimes", "Ljava/util/concurrent/atomic/AtomicInteger;", "<init>", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CampusDBRepository {

    @NotNull
    public static final CampusDBRepository INSTANCE = new CampusDBRepository();
    public static CampusApiService campusApiService;

    /* JADX INFO: renamed from: campusEntityMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy campusEntityMapper;

    @NotNull
    public static AtomicInteger retryTimes;

    @NotNull
    public static CampusDataBase schoolDB;

    @NotNull
    public static CampusDao schoolDao;

    static {
        CampusDataBase database = CampusDataBase.INSTANCE.getDatabase();
        schoolDB = database;
        schoolDao = database.schoolDao();
        campusApiService = (CampusApiService) APICenter.get().create(CampusApiService.class);
        campusEntityMapper = LazyKt__LazyJVMKt.lazy(new Function0<CampusEntityMapper>() { // from class: com.tmall.campus.baseschool.api.CampusDBRepository$campusEntityMapper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CampusEntityMapper invoke() {
                return new CampusEntityMapper();
            }
        });
        retryTimes = new AtomicInteger(0);
    }

    public final CampusEntityMapper getCampusEntityMapper() {
        return (CampusEntityMapper) campusEntityMapper.getValue();
    }

    public final String getLastDatabaseRefreshTime() {
        return (String) KVPreferences.INSTANCE.get("schoolDb_last_update", ResourceUtils.INSTANCE.getConfig(AppInfo.getAppContext(), "campusdb_preset_time"));
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseschool.api.CampusDBRepository$queryAllValidCampus$2 */
    /* JADX INFO: compiled from: CampusDBRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.baseschool.api.CampusDBRepository$queryAllValidCampus$2", m86453f = "CampusDBRepository.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CampusEntity>>, Object> {
        int label;

        public C214312(Continuation<? super C214312> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214312(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CampusEntity>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<CampusEntity>>) continuation);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<CampusEntity>> continuation) {
            return ((C214312) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    return CampusDBRepository.schoolDao.getAllValidCampus();
                } catch (Exception e) {
                    SchoolLogger.INSTANCE.reportExecuteError("queryAllValidCampus", String.valueOf(e.getMessage()));
                    return null;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Nullable
    public final Object queryAllValidCampus(@NotNull Continuation<? super List<CampusEntity>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C214312(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseschool.api.CampusDBRepository$queryCampusByKeyword$2 */
    /* JADX INFO: compiled from: CampusDBRepository.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.baseschool.api.CampusDBRepository$queryCampusByKeyword$2", m86453f = "CampusDBRepository.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CampusEntity>>, Object> {
        final /* synthetic */ String $keyword;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214332(String str, Continuation<? super C214332> continuation) {
            super(2, continuation);
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214332(this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CampusEntity>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<CampusEntity>>) continuation);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<CampusEntity>> continuation) {
            return ((C214332) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    return CampusDBRepository.schoolDao.queryCampusByName(this.$keyword);
                } catch (Exception e) {
                    SchoolLogger.INSTANCE.reportExecuteError("queryCampusByKeyword", this.$keyword, String.valueOf(e.getMessage()));
                    return null;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Nullable
    public final Object queryCampusByKeyword(@NotNull String str, @NotNull Continuation<? super List<CampusEntity>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C214332(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseschool.api.CampusDBRepository$queryCampusEntityById$2 */
    /* JADX INFO: compiled from: CampusDBRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.baseschool.api.CampusDBRepository$queryCampusEntityById$2", m86453f = "CampusDBRepository.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CampusEntity>, Object> {
        final /* synthetic */ String $campusId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214342(String str, Continuation<? super C214342> continuation) {
            super(2, continuation);
            this.$campusId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214342(this.$campusId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super CampusEntity> continuation) {
            return ((C214342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    return CampusDBRepository.schoolDao.queryCampusById(this.$campusId);
                } catch (Exception e) {
                    SchoolLogger.INSTANCE.reportExecuteError("queryCampusById", this.$campusId, String.valueOf(e.getMessage()));
                    return null;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object queryCampusEntityById(String str, Continuation<? super CampusEntity> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C214342(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseschool.api.CampusDBRepository$syncRemoteCampus$2 */
    /* JADX INFO: compiled from: CampusDBRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.baseschool.api.CampusDBRepository$syncRemoteCampus$2", m86453f = "CampusDBRepository.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<CampusListInfo.RemoteCampusInfo> $campusList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214352(List<CampusListInfo.RemoteCampusInfo> list, Continuation<? super C214352> continuation) {
            super(2, continuation);
            this.$campusList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214352(this.$campusList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214352) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    CampusDBRepository.schoolDao.insert(CollectionsKt___CollectionsKt.filterNotNull(CampusDBRepository.INSTANCE.getCampusEntityMapper().transform(this.$campusList)));
                    KVPreferences.INSTANCE.put("schoolDb_last_update", String.valueOf(System.currentTimeMillis()));
                    SchoolLogger.INSTANCE.reportSyncSuccess("本地库数量：" + CampusDBRepository.schoolDao.getCampusSize());
                } catch (SQLiteOutOfMemoryException e) {
                    SchoolLogger.INSTANCE.reportSyncError(e.toString());
                } catch (Exception e2) {
                    String message = e2.getMessage();
                    if (message != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "SQLITE_FULL", false, 2, (Object) null)) {
                        ToastUtils.showToast$default(Resource.getString(R$string.error_none_storage_tip), 0, 2, null);
                    }
                    SchoolLogger.INSTANCE.reportSyncError(e2.toString());
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object syncRemoteCampus(List<CampusListInfo.RemoteCampusInfo> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C214352(list, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object getRemoteDifferentCampus(Long l, Continuation<? super BaseResponse<CampusListInfo>> continuation) {
        APICall<CampusListInfo> remoteDifCampus = campusApiService.getRemoteDifCampus(l);
        if (remoteDifCampus == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(remoteDifCampus, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    public final void refreshCampusDatabase() {
        Log.d("CampusDBRepository", "refreshCampusDatabase: ");
        try {
            String lastDatabaseRefreshTime = getLastDatabaseRefreshTime();
            updateDifCampusByTime(lastDatabaseRefreshTime != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(lastDatabaseRefreshTime) : null);
        } catch (Exception e) {
            e.printStackTrace();
            SchoolLogger.INSTANCE.reportUpdateFailed(SecExceptionCode.SEC_ERROR_SAFETOKEN_TOKEN_NOT_EXIST, String.valueOf(e.getMessage()));
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseschool.api.CampusDBRepository$queryCampusById$1 */
    /* JADX INFO: compiled from: CampusDBRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.baseschool.api.CampusDBRepository$queryCampusById$1", m86453f = "CampusDBRepository.kt", m86454i = {}, m86455l = {125}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $campusId;
        final /* synthetic */ Function1<CampusEntity, Unit> $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C214321(String str, Function1<? super CampusEntity, Unit> function1, Continuation<? super C214321> continuation) {
            super(2, continuation);
            this.$campusId = str;
            this.$listener = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214321(this.$campusId, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CampusDBRepository campusDBRepository = CampusDBRepository.INSTANCE;
                String str = this.$campusId;
                this.label = 1;
                obj = campusDBRepository.queryCampusEntityById(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CampusEntity campusEntity = (CampusEntity) obj;
            if (campusEntity != null) {
                Function1<CampusEntity, Unit> function1 = this.$listener;
                if (function1 != null) {
                    function1.invoke(campusEntity);
                }
            } else {
                SchoolLogger.INSTANCE.reportExecuteError("queryCampusById", this.$campusId, "the campus was not found");
                Function1<CampusEntity, Unit> function12 = this.$listener;
                if (function12 != null) {
                    function12.invoke(null);
                }
                if (ConfigUtils.readBoolConfig("sync_when_campus_not_found", true)) {
                    CampusDBRepository.INSTANCE.refreshCampusDatabase();
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void queryCampusById(@NotNull String campusId, @Nullable Function1<? super CampusEntity, Unit> listener) {
        Intrinsics.checkNotNullParameter(campusId, "campusId");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C214321(campusId, listener, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseschool.api.CampusDBRepository$updateDifCampusByTime$1 */
    /* JADX INFO: compiled from: CampusDBRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.baseschool.api.CampusDBRepository$updateDifCampusByTime$1", m86453f = "CampusDBRepository.kt", m86454i = {1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, Opcodes.FCMPL, 153}, m86456m = "invokeSuspend", m86457n = {"response"}, m86458s = {"L$0"})
    @SourceDebugExtension({"SMAP\nCampusDBRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusDBRepository.kt\ncom/tmall/campus/baseschool/api/CampusDBRepository$updateDifCampusByTime$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
    public static final class C214361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Long $lastDataBaseRefreshTime;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214361(Long l, Continuation<? super C214361> continuation) {
            super(2, continuation);
            this.$lastDataBaseRefreshTime = l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214361(this.$lastDataBaseRefreshTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            List<CampusListInfo.RemoteCampusInfo> list;
            BaseResponse baseResponse2;
            CampusListInfo campusListInfo;
            String fullDataTotalNum;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CampusDBRepository campusDBRepository = CampusDBRepository.INSTANCE;
                Long l = this.$lastDataBaseRefreshTime;
                this.label = 1;
                obj = campusDBRepository.getRemoteDifferentCampus(l, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        CampusDBRepository.retryTimes.incrementAndGet();
                        CampusDBRepository.INSTANCE.updateDifCampusByTime(this.$lastDataBaseRefreshTime);
                        return Unit.INSTANCE;
                    }
                    baseResponse2 = (BaseResponse) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    baseResponse = baseResponse2;
                    campusListInfo = (CampusListInfo) baseResponse.getData();
                    if (campusListInfo != null && (fullDataTotalNum = campusListInfo.getFullDataTotalNum()) != null) {
                        CampusDBRepository.INSTANCE.checkDataSize(fullDataTotalNum);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            baseResponse = (BaseResponse) obj;
            Log.d("CampusDBRepository", "updateDifferentCampus: " + baseResponse);
            if (baseResponse == null || !baseResponse.getIsSuccessful()) {
                long jPow = ((long) Math.pow(2.0f, CampusDBRepository.retryTimes.get())) * ((long) 1000);
                this.label = 3;
                if (DelayKt.delay(jPow, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CampusDBRepository.retryTimes.incrementAndGet();
                CampusDBRepository.INSTANCE.updateDifCampusByTime(this.$lastDataBaseRefreshTime);
                return Unit.INSTANCE;
            }
            CampusDBRepository.retryTimes.set(0);
            CampusListInfo campusListInfo2 = (CampusListInfo) baseResponse.getData();
            if (campusListInfo2 != null && (list = campusListInfo2.getList()) != null) {
                SchoolLogger.INSTANCE.reportUpdateSuccess(SecExceptionCode.SEC_ERROR_SAFETOKEN_INVALID_ENCRYPTED, "data size:" + list.size());
                CampusDBRepository campusDBRepository2 = CampusDBRepository.INSTANCE;
                this.L$0 = baseResponse;
                this.label = 2;
                if (campusDBRepository2.syncRemoteCampus(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                baseResponse2 = baseResponse;
                baseResponse = baseResponse2;
            }
            campusListInfo = (CampusListInfo) baseResponse.getData();
            if (campusListInfo != null) {
                CampusDBRepository.INSTANCE.checkDataSize(fullDataTotalNum);
            }
            return Unit.INSTANCE;
        }
    }

    public final void updateDifCampusByTime(@Nullable Long lastDataBaseRefreshTime) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C214361(lastDataBaseRefreshTime, null), 2, null);
    }

    public final void checkDataSize(String serverSize) {
        String strValueOf = String.valueOf(schoolDao.getCampusSize());
        if (Intrinsics.areEqual(strValueOf, serverSize)) {
            return;
        }
        SchoolLogger.INSTANCE.reportUpdateFailed(SecExceptionCode.SEC_ERROR_SAFETOKEN_CALL_VM_FAILED, "本地库数量:" + strValueOf + ", 远程库数量:" + serverSize);
    }

    @Nullable
    public final Object updateCampusChange(@NotNull String str, @NotNull Continuation<? super BaseResponse<CampusUpdateResponse>> continuation) {
        APICall<CampusUpdateResponse> aPICallUpdateCampusChange = campusApiService.updateCampusChange(str);
        if (aPICallUpdateCampusChange == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallUpdateCampusChange, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
