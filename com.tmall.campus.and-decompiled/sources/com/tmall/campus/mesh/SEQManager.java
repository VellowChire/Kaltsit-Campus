package com.tmall.campus.mesh;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tencent.mmkv.MMKV;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.mesh.api.MeshRepository;
import com.tmall.campus.mesh.api.SeqResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SEQManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b#\u0010$J \u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0010\u0010\u0007J'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u001a\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/mesh/SEQManager;", "", "", "meshId", "", "uniAddr", "fetchSeqAndInit", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "seq", "", "onSequenceUpdated", "(J)V", "getLocalSeq", "(JLjava/lang/String;)J", "saveLocalSeq", "(JLjava/lang/String;J)V", "fetchServerSeq", "uploadSeqAsync", "buildKey", "(JLjava/lang/String;)Ljava/lang/String;", "Lcom/tencent/mmkv/MMKV;", "kotlin.jvm.PlatformType", "kvStore$delegate", "Lkotlin/Lazy;", "getKvStore", "()Lcom/tencent/mmkv/MMKV;", "kvStore", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "currentSeq", "J", "currentMeshId", "currentUniAddr", "Ljava/lang/String;", "<init>", "()V", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SEQManager {
    public static long currentMeshId;
    public static volatile long currentSeq;

    @NotNull
    public static final SEQManager INSTANCE = new SEQManager();

    /* JADX INFO: renamed from: kvStore$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy kvStore = LazyKt__LazyJVMKt.lazy(new Function0<MMKV>() { // from class: com.tmall.campus.mesh.SEQManager$kvStore$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final MMKV invoke() {
            return MMKV.mmkvWithID("seq_manager");
        }
    });

    @NotNull
    public static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));

    @NotNull
    public static String currentUniAddr = "";

    /* JADX INFO: renamed from: com.tmall.campus.mesh.SEQManager$fetchSeqAndInit$1 */
    /* JADX INFO: compiled from: SEQManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.SEQManager", m86453f = "SEQManager.kt", m86454i = {0, 0, 0, 0}, m86455l = {68}, m86456m = "fetchSeqAndInit", m86457n = {"this", "uniAddr", "meshId", "localSeq"}, m86458s = {"L$0", "L$1", "J$0", "J$1"})
    public static final class C224671 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C224671(Continuation<? super C224671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SEQManager.this.fetchSeqAndInit(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.SEQManager$fetchServerSeq$1 */
    /* JADX INFO: compiled from: SEQManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.SEQManager", m86453f = "SEQManager.kt", m86454i = {0, 0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START}, m86456m = "fetchServerSeq", m86457n = {"this", "uniAddr", "meshId"}, m86458s = {"L$0", "L$1", "J$0"})
    public static final class C224681 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C224681(Continuation<? super C224681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SEQManager.this.fetchServerSeq(0L, null, this);
        }
    }

    public final MMKV getKvStore() {
        return (MMKV) kvStore.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchSeqAndInit(long j, @NotNull String str, @NotNull Continuation<? super Long> continuation) {
        C224671 c224671;
        long localSeq;
        SEQManager sEQManager;
        long j2 = j;
        String str2 = str;
        if (continuation instanceof C224671) {
            c224671 = (C224671) continuation;
            int i = c224671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224671.label = i - Integer.MIN_VALUE;
            } else {
                c224671 = new C224671(continuation);
            }
        }
        Object objFetchServerSeq = c224671.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224671.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchServerSeq);
            currentMeshId = j2;
            currentUniAddr = str2;
            localSeq = getLocalSeq(j, str);
            c224671.L$0 = this;
            c224671.L$1 = str2;
            c224671.J$0 = j2;
            c224671.J$1 = localSeq;
            c224671.label = 1;
            objFetchServerSeq = fetchServerSeq(j2, str2, c224671);
            if (objFetchServerSeq == coroutine_suspended) {
                return coroutine_suspended;
            }
            sEQManager = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = c224671.J$1;
            long j4 = c224671.J$0;
            str2 = (String) c224671.L$1;
            sEQManager = (SEQManager) c224671.L$0;
            ResultKt.throwOnFailure(objFetchServerSeq);
            localSeq = j3;
            j2 = j4;
        }
        long jLongValue = ((Number) objFetchServerSeq).longValue();
        long jMax = Math.max(jLongValue, localSeq) + 200;
        currentSeq = jMax;
        SEQManager sEQManager2 = sEQManager;
        long j5 = j2;
        String str3 = str2;
        sEQManager2.saveLocalSeq(j5, str3, jMax);
        sEQManager2.uploadSeqAsync(j5, str3, jMax);
        MeshLogger.INSTANCE.report("seq", 6001, true, "初始化", "server=" + jLongValue + ",local=" + localSeq + ",start=" + jMax);
        return Boxing.boxLong(jMax);
    }

    public final void onSequenceUpdated(long seq) {
        if (seq < currentSeq - 10000) {
            MeshLogger.INSTANCE.report("seq", 6004, true, "IV 翻转", "old=" + currentSeq + ",new=" + seq);
            currentSeq = seq;
            saveLocalSeq(currentMeshId, currentUniAddr, seq);
            uploadSeqAsync(currentMeshId, currentUniAddr, seq);
            return;
        }
        currentSeq = seq;
        if (seq >= getLocalSeq(currentMeshId, currentUniAddr)) {
            MeshLogger.INSTANCE.report("seq", 6003, true, "同步", "seq=" + seq);
            saveLocalSeq(currentMeshId, currentUniAddr, seq);
            uploadSeqAsync(currentMeshId, currentUniAddr, seq);
        }
    }

    public final long getLocalSeq(long meshId, @NotNull String uniAddr) {
        Intrinsics.checkNotNullParameter(uniAddr, "uniAddr");
        return getKvStore().getLong(buildKey(meshId, uniAddr), 0L);
    }

    public final void saveLocalSeq(long meshId, String uniAddr, long seq) {
        getKvStore().putLong(buildKey(meshId, uniAddr), seq);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchServerSeq(long j, String str, Continuation<? super Long> continuation) {
        C224681 c224681;
        SEQManager sEQManager;
        SeqResponse seqResponse;
        Long seq;
        if (continuation instanceof C224681) {
            c224681 = (C224681) continuation;
            int i = c224681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224681.label = i - Integer.MIN_VALUE;
            } else {
                c224681 = new C224681(continuation);
            }
        }
        Object seq2 = c224681.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224681.label;
        long j2 = 0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(seq2);
            try {
                MeshRepository meshRepository = MeshRepository.INSTANCE;
                c224681.L$0 = this;
                c224681.L$1 = str;
                c224681.J$0 = j;
                c224681.label = 1;
                seq2 = meshRepository.getSeq(j, str, c224681);
                if (seq2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sEQManager = this;
            } catch (Exception e) {
                e = e;
                sEQManager = this;
                long localSeq = sEQManager.getLocalSeq(j, str);
                MeshLogger.INSTANCE.report("seq", 6002, false, "兜底", "local=" + localSeq + ",start=" + (localSeq + 200) + ",error=" + e.getMessage());
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c224681.J$0;
            str = (String) c224681.L$1;
            sEQManager = (SEQManager) c224681.L$0;
            try {
                ResultKt.throwOnFailure(seq2);
            } catch (Exception e2) {
                e = e2;
                long localSeq2 = sEQManager.getLocalSeq(j, str);
                MeshLogger.INSTANCE.report("seq", 6002, false, "兜底", "local=" + localSeq2 + ",start=" + (localSeq2 + 200) + ",error=" + e.getMessage());
            }
        }
        BaseResponse baseResponse = (BaseResponse) seq2;
        long jLongValue = (baseResponse == null || (seqResponse = (SeqResponse) baseResponse.getData()) == null || (seq = seqResponse.getSeq()) == null) ? 0L : seq.longValue();
        Logger.d$default(Logger.INSTANCE, "SEQManager", "fetchServerSeq: meshId=" + j + " uniAddr=" + str + " serverSeq=" + jLongValue, null, 4, null);
        j2 = jLongValue;
        return Boxing.boxLong(j2);
    }

    /* JADX INFO: renamed from: com.tmall.campus.mesh.SEQManager$uploadSeqAsync$1 */
    /* JADX INFO: compiled from: SEQManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.mesh.SEQManager$uploadSeqAsync$1", m86453f = "SEQManager.kt", m86454i = {}, m86455l = {147}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $meshId;
        final /* synthetic */ long $seq;
        final /* synthetic */ String $uniAddr;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224691(long j, String str, long j2, Continuation<? super C224691> continuation) {
            super(2, continuation);
            this.$meshId = j;
            this.$uniAddr = str;
            this.$seq = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224691(this.$meshId, this.$uniAddr, this.$seq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MeshRepository meshRepository = MeshRepository.INSTANCE;
                    long j = this.$meshId;
                    String str = this.$uniAddr;
                    long j2 = this.$seq;
                    this.label = 1;
                    if (meshRepository.updateSeq(j, str, j2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Logger.d$default(Logger.INSTANCE, "SEQManager", "uploadSeq 成功: meshId=" + this.$meshId + " uniAddr=" + this.$uniAddr + " seq=" + this.$seq, null, 4, null);
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "SEQManager", "uploadSeq 失败: meshId=" + this.$meshId + " seq=" + this.$seq + " error=" + e.getMessage(), null, 4, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void uploadSeqAsync(long meshId, String uniAddr, long seq) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C224691(meshId, uniAddr, seq, null), 3, null);
    }

    public final String buildKey(long meshId, String uniAddr) {
        return "mesh_seq_" + meshId + '_' + uniAddr;
    }
}
