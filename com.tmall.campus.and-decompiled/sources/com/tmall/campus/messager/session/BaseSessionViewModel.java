package com.tmall.campus.messager.session;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgContentType;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.tmall.campus.messager.R$drawable;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.service.api.CombineSessionInfo;
import com.tmall.campus.messager.session.bean.SessionInfo;
import com.tmall.campus.messager.session.bean.SessionSort;
import com.tmall.campus.messager.system.SystemExtInfo;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CenterImageSpan;
import com.tmall.campus.route.share.AINoteShareMessage;
import com.tmall.campus.route.share.CardShareMessage;
import com.tmall.campus.route.share.FlowerMessage;
import com.tmall.campus.route.share.PostShareMessage;
import com.tmall.campus.route.share.ShareCardAction;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseSessionViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H&J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\tJ\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u0016H\u0004J\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020\u0013H\u0014J\u0006\u0010\"\u001a\u00020\u0013J\u000e\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%J\u0016\u0010#\u001a\u00020 2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u0015J \u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00152\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H&J\u001d\u0010)\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0000¢\u0006\u0002\b*R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/messager/session/BaseSessionViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "hasMoreLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getHasMoreLiveData$biz_messager_release", "()Landroidx/lifecycle/MutableLiveData;", "sessionAdapter", "Lcom/tmall/campus/messager/session/SessionAdapter;", "getSessionAdapter", "()Lcom/tmall/campus/messager/session/SessionAdapter;", "setSessionAdapter", "(Lcom/tmall/campus/messager/session/SessionAdapter;)V", "sessionChangeListener", "Lcom/tmall/campus/messager/session/SessionChangeListener;", "sessionListChangeListener", "Lcom/tmall/campus/messager/session/SessionListChangeListener;", "addSessions", "", "targetList", "", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "bindAdapter", "adapter", "getCustomMessageContent", "", "lastMsgContent", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "getLastMsgText", "conversation", "loadMore", "Lkotlinx/coroutines/Job;", "onCleared", "registerSessionListeners", "removeSessions", InnoMain.INNO_KEY_CID, "", "transformToDisplayInfo", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", LiveConfigKey.ORIGIN, "updateTargetSession", "updateTargetSession$biz_messager_release", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nBaseSessionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSessionViewModel.kt\ncom/tmall/campus/messager/session/BaseSessionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,283:1\n1864#2,2:284\n1864#2,3:286\n1866#2:289\n1#3:290\n441#4:291\n*S KotlinDebug\n*F\n+ 1 BaseSessionViewModel.kt\ncom/tmall/campus/messager/session/BaseSessionViewModel\n*L\n75#1:284,2\n78#1:286,3\n75#1:289\n201#1:291\n*E\n"})
public abstract class BaseSessionViewModel extends ViewModel {
    public SessionAdapter sessionAdapter;

    @NotNull
    public final MutableLiveData<Boolean> hasMoreLiveData = new MutableLiveData<>();

    @NotNull
    public final SessionChangeListener sessionChangeListener = new SessionChangeListener(this);

    @NotNull
    public final SessionListChangeListener sessionListChangeListener = new SessionListChangeListener(this);

    /* JADX INFO: compiled from: BaseSessionViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AIMMsgContentType.values().length];
            try {
                iArr[AIMMsgContentType.CONTENT_TYPE_TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIMMsgContentType.CONTENT_TYPE_IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIMMsgContentType.CONTENT_TYPE_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AIMMsgContentType.CONTENT_TYPE_AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AIMMsgContentType.CONTENT_TYPE_CUSTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract void addSessions(@Nullable List<AIMConversation> targetList);

    @Nullable
    public abstract List<SessionInfo> transformToDisplayInfo(@Nullable List<AIMConversation> origin);

    @NotNull
    public final SessionAdapter getSessionAdapter() {
        SessionAdapter sessionAdapter = this.sessionAdapter;
        if (sessionAdapter != null) {
            return sessionAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionAdapter");
        return null;
    }

    public final void setSessionAdapter(@NotNull SessionAdapter sessionAdapter) {
        Intrinsics.checkNotNullParameter(sessionAdapter, "<set-?>");
        this.sessionAdapter = sessionAdapter;
    }

    @NotNull
    public final MutableLiveData<Boolean> getHasMoreLiveData$biz_messager_release() {
        return this.hasMoreLiveData;
    }

    public final void registerSessionListeners() {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.addConvChangeListener(this.sessionChangeListener);
        sessionConvService.addConvListListener(this.sessionListChangeListener);
    }

    public final void bindAdapter(@NotNull SessionAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        setSessionAdapter(adapter);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$1 */
    /* JADX INFO: compiled from: BaseSessionViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$1", m86453f = "BaseSessionViewModel.kt", m86454i = {}, m86455l = {59}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225831(String str, Continuation<? super C225831> continuation) {
            super(2, continuation);
            this.$cid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225831(this.$cid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SessionUtils sessionUtils = SessionUtils.INSTANCE;
                String str = this.$cid;
                this.label = 1;
                if (sessionUtils.removeSession(str, this) == coroutine_suspended) {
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
    public final Job removeSessions(@NotNull String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225831(cid, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.session.BaseSessionViewModel$loadMore$1 */
    /* JADX INFO: compiled from: BaseSessionViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.session.BaseSessionViewModel$loadMore$1", m86453f = "BaseSessionViewModel.kt", m86454i = {}, m86455l = {64, 69}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225821(Continuation<? super C225821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BaseSessionViewModel.this.new C225821(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int itemCount = BaseSessionViewModel.this.getSessionAdapter().getItemCount();
                SessionUtils sessionUtils = SessionUtils.INSTANCE;
                this.label = 1;
                obj = sessionUtils.loadSessionList(itemCount, 2000, this);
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
            List<SessionInfo> listTransformToDisplayInfo = BaseSessionViewModel.this.transformToDisplayInfo((ArrayList) obj);
            BaseSessionViewModel.this.getHasMoreLiveData$biz_messager_release().postValue(Boxing.boxBoolean(listTransformToDisplayInfo != null && listTransformToDisplayInfo.size() >= 2000));
            if (listTransformToDisplayInfo == null) {
                return Unit.INSTANCE;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(BaseSessionViewModel.this, listTransformToDisplayInfo, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.session.BaseSessionViewModel$loadMore$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: BaseSessionViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.session.BaseSessionViewModel$loadMore$1$1", m86453f = "BaseSessionViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<SessionInfo> $transformResult;
            int label;
            final /* synthetic */ BaseSessionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(BaseSessionViewModel baseSessionViewModel, List<? extends SessionInfo> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = baseSessionViewModel;
                this.$transformResult = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$transformResult, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getSessionAdapter().addAll(this.$transformResult);
                return Unit.INSTANCE;
            }
        }
    }

    @NotNull
    public final Job loadMore() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225821(null), 3, null);
    }

    public final void updateTargetSession$biz_messager_release(@Nullable List<AIMConversation> targetList) {
        int i;
        int i2;
        List<SessionInfo> listTransformToDisplayInfo = transformToDisplayInfo(targetList);
        if (listTransformToDisplayInfo == null) {
            return;
        }
        for (SessionInfo sessionInfo : listTransformToDisplayInfo) {
            int i3 = 0;
            for (Object obj : getSessionAdapter().getItems()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SessionInfo sessionInfo2 = (SessionInfo) obj;
                if (sessionInfo2 instanceof CombineSessionInfo) {
                    CombineSessionInfo combineSessionInfo = (CombineSessionInfo) sessionInfo2;
                    boolean z = false;
                    int i5 = 0;
                    for (Object obj2 : combineSessionInfo.getSessionInfoList()) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        SessionInfo sessionInfo3 = (SessionInfo) obj2;
                        if (Intrinsics.areEqual(sessionInfo3.getCid(), sessionInfo.getCid())) {
                            combineSessionInfo.getSessionInfoList().set(i5, sessionInfo);
                            i2 = i3;
                            if (sessionInfo3.getOrigin().topRank != sessionInfo.getOrigin().topRank || sessionInfo3.getOrigin().modifyTime != sessionInfo.getOrigin().modifyTime) {
                                z = true;
                            }
                        } else {
                            i2 = i3;
                        }
                        i5 = i6;
                        i3 = i2;
                    }
                    int i7 = i3;
                    if (z) {
                        Collections.sort(combineSessionInfo.getSessionInfoList(), new SessionSort());
                        SessionInfo sessionInfo4 = (SessionInfo) CollectionsKt___CollectionsKt.getOrNull(combineSessionInfo.getSessionInfoList(), 0);
                        if (sessionInfo4 != null) {
                            combineSessionInfo.setCid(sessionInfo4.getCid());
                            combineSessionInfo.setLastMsg(sessionInfo4.getLastMsg());
                            combineSessionInfo.setTimeStr(sessionInfo4.getTimeStr());
                            combineSessionInfo.setRedCount(sessionInfo4.getRedCount());
                            combineSessionInfo.setDraft(sessionInfo4.getDraft());
                            combineSessionInfo.setSelfUserInfo(sessionInfo4.getSelfUserInfo());
                            combineSessionInfo.setOtherUserInfo(sessionInfo4.getOtherUserInfo());
                            combineSessionInfo.setSystemUserInfo(sessionInfo4.getSystemUserInfo());
                            combineSessionInfo.setOrigin(sessionInfo4.getOrigin());
                        }
                    }
                    i = i7;
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new BaseSessionViewModel$updateTargetSession$1$3(this, i, sessionInfo2, null), 2, null);
                } else {
                    i = i3;
                }
                if (Intrinsics.areEqual(sessionInfo2.getCid(), sessionInfo.getCid()) && !(sessionInfo2 instanceof CombineSessionInfo)) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) getSessionAdapter().getItems());
                    mutableList.set(i, sessionInfo);
                    if (sessionInfo2.getOrigin().topRank != sessionInfo.getOrigin().topRank || sessionInfo2.getOrigin().modifyTime != sessionInfo.getOrigin().modifyTime) {
                        Collections.sort(mutableList, new SessionSort());
                    }
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new BaseSessionViewModel$updateTargetSession$1$4(this, mutableList, null), 2, null);
                }
                i3 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$2 */
    /* JADX INFO: compiled from: BaseSessionViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$2", m86453f = "BaseSessionViewModel.kt", m86454i = {0, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH, 154, 163}, m86456m = "invokeSuspend", m86457n = {"currList", "currList"}, m86458s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nBaseSessionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSessionViewModel.kt\ncom/tmall/campus/messager/session/BaseSessionViewModel$removeSessions$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n350#2,7:284\n766#2:291\n857#2:292\n858#2:294\n766#2:295\n857#2,2:296\n1#3:293\n*S KotlinDebug\n*F\n+ 1 BaseSessionViewModel.kt\ncom/tmall/campus/messager/session/BaseSessionViewModel$removeSessions$2\n*L\n128#1:284,7\n131#1:291\n131#1:292\n131#1:294\n160#1:295\n160#1:296,2\n*E\n"})
    public static final class C225842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $targetList;
        Object L$0;
        int label;
        final /* synthetic */ BaseSessionViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225842(List<String> list, BaseSessionViewModel baseSessionViewModel, Continuation<? super C225842> continuation) {
            super(2, continuation);
            this.$targetList = list;
            this.this$0 = baseSessionViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225842(this.$targetList, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225842) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            List<SessionInfo> items;
            Object next;
            Object next2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$targetList == null) {
                    return Unit.INSTANCE;
                }
                items = this.this$0.getSessionAdapter().getItems();
                Iterator<SessionInfo> it = this.this$0.getSessionAdapter().getItems().iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (it.next() instanceof CombineSessionInfo) {
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    SessionInfo sessionInfo = this.this$0.getSessionAdapter().getItems().get(i2);
                    Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.tmall.campus.messager.service.api.CombineSessionInfo");
                    CombineSessionInfo combineSessionInfo = (CombineSessionInfo) sessionInfo;
                    ArrayList<SessionInfo> sessionInfoList = combineSessionInfo.getSessionInfoList();
                    List<String> list = this.$targetList;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : sessionInfoList) {
                        SessionInfo sessionInfo2 = (SessionInfo) obj2;
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            if (Intrinsics.areEqual((String) next, sessionInfo2.getCid())) {
                                break;
                            }
                        }
                        if (next != null) {
                            arrayList.add(obj2);
                        }
                    }
                    combineSessionInfo.getSessionInfoList().removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
                    if (combineSessionInfo.getSessionInfoList().isEmpty()) {
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, combineSessionInfo, null);
                        this.L$0 = items;
                        this.label = 1;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        SessionInfo sessionInfo3 = (SessionInfo) CollectionsKt___CollectionsKt.getOrNull(combineSessionInfo.getSessionInfoList(), 0);
                        if (sessionInfo3 != null) {
                            combineSessionInfo.setCid(sessionInfo3.getCid());
                            combineSessionInfo.setLastMsg(sessionInfo3.getLastMsg());
                            combineSessionInfo.setTimeStr(sessionInfo3.getTimeStr());
                            combineSessionInfo.setRedCount(sessionInfo3.getRedCount());
                            combineSessionInfo.setDraft(sessionInfo3.getDraft());
                            combineSessionInfo.setSelfUserInfo(sessionInfo3.getSelfUserInfo());
                            combineSessionInfo.setOtherUserInfo(sessionInfo3.getOtherUserInfo());
                            combineSessionInfo.setSystemUserInfo(sessionInfo3.getSystemUserInfo());
                            combineSessionInfo.setOrigin(sessionInfo3.getOrigin());
                        }
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, i2, combineSessionInfo, null);
                        this.L$0 = items;
                        this.label = 2;
                        if (BuildersKt.withContext(main2, anonymousClass3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                items = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List<String> list2 = this.$targetList;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : items) {
                SessionInfo sessionInfo4 = (SessionInfo) obj3;
                Iterator<T> it3 = list2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                    if (Intrinsics.areEqual((String) next2, sessionInfo4.getCid())) {
                        break;
                    }
                }
                if (next2 != null && !(sessionInfo4 instanceof CombineSessionInfo)) {
                    arrayList2.add(obj3);
                }
            }
            MainCoroutineDispatcher main3 = Dispatchers.getMain();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(arrayList2, this.this$0, null);
            this.L$0 = null;
            this.label = 3;
            if (BuildersKt.withContext(main3, anonymousClass4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BaseSessionViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$2$1", m86453f = "BaseSessionViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CombineSessionInfo $combineSessionInfo;
            int label;
            final /* synthetic */ BaseSessionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BaseSessionViewModel baseSessionViewModel, CombineSessionInfo combineSessionInfo, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = baseSessionViewModel;
                this.$combineSessionInfo = combineSessionInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$combineSessionInfo, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getSessionAdapter().remove(this.$combineSessionInfo);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: BaseSessionViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$2$3", m86453f = "BaseSessionViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CombineSessionInfo $combineSessionInfo;
            final /* synthetic */ int $combineSessionInfoIndex;
            int label;
            final /* synthetic */ BaseSessionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(BaseSessionViewModel baseSessionViewModel, int i, CombineSessionInfo combineSessionInfo, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = baseSessionViewModel;
                this.$combineSessionInfoIndex = i;
                this.$combineSessionInfo = combineSessionInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$combineSessionInfoIndex, this.$combineSessionInfo, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getSessionAdapter().set(this.$combineSessionInfoIndex, this.$combineSessionInfo);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: BaseSessionViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.session.BaseSessionViewModel$removeSessions$2$4", m86453f = "BaseSessionViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        @SourceDebugExtension({"SMAP\nBaseSessionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSessionViewModel.kt\ncom/tmall/campus/messager/session/BaseSessionViewModel$removeSessions$2$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n1855#2,2:284\n*S KotlinDebug\n*F\n+ 1 BaseSessionViewModel.kt\ncom/tmall/campus/messager/session/BaseSessionViewModel$removeSessions$2$4\n*L\n164#1:284,2\n*E\n"})
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<SessionInfo> $removeList;
            int label;
            final /* synthetic */ BaseSessionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass4(List<? extends SessionInfo> list, BaseSessionViewModel baseSessionViewModel, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$removeList = list;
                this.this$0 = baseSessionViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass4(this.$removeList, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List<SessionInfo> list = this.$removeList;
                BaseSessionViewModel baseSessionViewModel = this.this$0;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    baseSessionViewModel.getSessionAdapter().remove((SessionInfo) it.next());
                }
                return Unit.INSTANCE;
            }
        }
    }

    @NotNull
    public final Job removeSessions(@Nullable List<String> targetList) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225842(targetList, this, null), 3, null);
    }

    @Nullable
    public final CharSequence getLastMsgText(@NotNull AIMConversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        AIMMessage aIMMessage = conversation.lastMsg;
        AIMMsgContent aIMMsgContent = aIMMessage != null ? aIMMessage.content : null;
        if (aIMMsgContent == null) {
            return null;
        }
        AIMMsgContentType aIMMsgContentType = aIMMsgContent.contentType;
        int i = aIMMsgContentType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aIMMsgContentType.ordinal()];
        if (i == 1) {
            String text = aIMMsgContent.textContent.text;
            Intrinsics.checkNotNullExpressionValue(text, "text");
            return StringsKt__StringsKt.trim((CharSequence) text).toString();
        }
        if (i == 2) {
            return Resource.getString(R$string.session_image_text);
        }
        if (i == 3) {
            return Resource.getString(R$string.session_video_text);
        }
        if (i == 4) {
            return Resource.getString(R$string.session_voice_text);
        }
        if (i != 5) {
            return null;
        }
        AIMMessage lastMsg = conversation.lastMsg;
        Intrinsics.checkNotNullExpressionValue(lastMsg, "lastMsg");
        return getCustomMessageContent(lastMsg);
    }

    public final CharSequence getCustomMessageContent(AIMMessage lastMsgContent) {
        AIMMsgCustomContent aIMMsgCustomContent;
        String isvOrderId;
        String string;
        Drawable drawable;
        try {
            aIMMsgCustomContent = lastMsgContent.content.customContent;
        } catch (Exception unused) {
        }
        if (aIMMsgCustomContent == null) {
            return null;
        }
        int i = aIMMsgCustomContent.type;
        byte[] bArr = aIMMsgCustomContent.binaryData;
        if (bArr != null) {
            String str = new String(bArr, Charsets.UTF_8);
            if (i == 401) {
                FlowerMessage flowerMessage = (FlowerMessage) JSON.parseObject(str, FlowerMessage.class);
                String uIDSync = UserCenter.INSTANCE.getUIDSync();
                String uid = lastMsgContent.sender.uid;
                Intrinsics.checkNotNullExpressionValue(uid, "uid");
                Intrinsics.checkNotNull(uIDSync);
                if (StringsKt__StringsKt.contains$default((CharSequence) uid, (CharSequence) uIDSync, false, 2, (Object) null)) {
                    return AppInfo.getAppContext().getString(R$string.session_send_flower, flowerMessage.getCount());
                }
                String string2 = AppInfo.getAppContext().getString(R$string.session_receive_flower, flowerMessage.getCount());
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                SpannableString spannableString = new SpannableString(string2);
                if (!lastMsgContent.isRead) {
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF2842")), 0, string2.length(), 33);
                }
                if (lastMsgContent.isRead) {
                    drawable = Resource.INSTANCE.getDrawable(R$drawable.ic_message_flower_gray);
                } else {
                    drawable = Resource.INSTANCE.getDrawable(R$drawable.ic_message_flower);
                }
                if (drawable != null) {
                    drawable.setBounds(0, 0, (int) Resource.getDimens(R$dimen.dp_16), (int) Resource.getDimens(R$dimen.dp_16));
                    spannableString.setSpan(new CenterImageSpan(drawable), 2, 3, 33);
                }
                return spannableString;
            }
            if (i == 403) {
                CardShareMessage cardShareMessage = (CardShareMessage) JSON.parseObject(str, CardShareMessage.class);
                String uIDSync2 = UserCenter.INSTANCE.getUIDSync();
                String uid2 = lastMsgContent.sender.uid;
                Intrinsics.checkNotNullExpressionValue(uid2, "uid");
                Intrinsics.checkNotNull(uIDSync2);
                boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) uid2, (CharSequence) uIDSync2, false, 2, (Object) null);
                String name = cardShareMessage.getName();
                if (name == null) {
                    name = "";
                }
                String action = cardShareMessage.getAction();
                if (Intrinsics.areEqual(action, ShareCardAction.GIVE.getAction())) {
                    if (zContains$default) {
                        string = Resource.getString(R$string.card_give_self, name);
                    } else {
                        string = Resource.getString(R$string.card_give_other, name);
                    }
                } else {
                    if (!Intrinsics.areEqual(action, ShareCardAction.REQUEST.getAction())) {
                        return "";
                    }
                    if (zContains$default) {
                        string = Resource.getString(R$string.card_request_self, name);
                    } else {
                        string = Resource.getString(R$string.card_request_other, name);
                    }
                }
                return string;
            }
            if (i == 404) {
                return Resource.getString(R$string.post_share_message) + ((PostShareMessage) JSON.parseObject(str, PostShareMessage.class)).getContent();
            }
            if (i == 402) {
                return Resource.getString(R$string.link_share_message);
            }
            if (i == 406) {
                return Resource.getString(R$string.ainote_share_message) + ((AINoteShareMessage) JSON.parseObject(str, AINoteShareMessage.class)).getTitle();
            }
            SystemExtInfo systemExtInfo = (SystemExtInfo) JSON.parseObject(str, SystemExtInfo.class);
            String msg = systemExtInfo.getMsg();
            String image = systemExtInfo.getImage();
            if (msg != null && !StringsKt__StringsJVMKt.isBlank(msg)) {
                return msg;
            }
            if (image != null && !StringsKt__StringsJVMKt.isBlank(image)) {
                return Resource.getString(R$string.session_image_text);
            }
            String bizOrderId = systemExtInfo.getBizOrderId();
            if (bizOrderId != null && !StringsKt__StringsJVMKt.isBlank(bizOrderId) && (isvOrderId = systemExtInfo.getIsvOrderId()) != null && !StringsKt__StringsJVMKt.isBlank(isvOrderId)) {
                return Resource.getString(R$string.send_order_already);
            }
            return Resource.getString(R$string.unknown_message_title);
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.removeConvChangeListener(this.sessionChangeListener);
        sessionConvService.removeConvListListener(this.sessionListChangeListener);
    }
}
