package com.tmall.campus.messager.service;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConvServiceCompleteListener;
import com.alibaba.dingpaas.base.DPSError;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.session.BaseSessionFragment;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.messager.session.bean.SessionInfo;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomerServiceSessionFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u001b\u0010\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000f\u001a\u00020\u00042\u0010\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\n\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\bR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/messager/service/CustomerServiceSessionFragment;", "Lcom/tmall/campus/messager/session/BaseSessionFragment;", "Landroid/view/View;", "contentView", "", "initView", "(Landroid/view/View;)V", "startWork", "()V", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "adapter", "view", "", "position", AtomString.ATOM_EXT_onClick, "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;Landroid/view/View;I)V", "clearRedPoint", "Landroid/view/ViewGroup;", "sessionRoot", "Landroid/view/ViewGroup;", "Lcom/tmall/campus/messager/service/CustomerServiceSessionViewModel;", "sessionViewModel$delegate", "Lkotlin/Lazy;", "getSessionViewModel", "()Lcom/tmall/campus/messager/service/CustomerServiceSessionViewModel;", "sessionViewModel", "<init>", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CustomerServiceSessionFragment extends BaseSessionFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ViewGroup sessionRoot;

    /* JADX INFO: renamed from: sessionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy sessionViewModel = LazyKt__LazyJVMKt.lazy(new Function0<CustomerServiceSessionViewModel>() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionFragment$sessionViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CustomerServiceSessionViewModel invoke() {
            return (CustomerServiceSessionViewModel) new ViewModelProvider(this.this$0).get(CustomerServiceSessionViewModel.class);
        }
    });

    /* JADX INFO: compiled from: CustomerServiceSessionFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/messager/service/CustomerServiceSessionFragment$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/messager/service/CustomerServiceSessionFragment;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CustomerServiceSessionFragment newInstance() {
            return new CustomerServiceSessionFragment();
        }
    }

    @Override // com.tmall.campus.messager.session.BaseSessionFragment
    @NotNull
    public CustomerServiceSessionViewModel getSessionViewModel() {
        return (CustomerServiceSessionViewModel) this.sessionViewModel.getValue();
    }

    @Override // com.tmall.campus.messager.session.BaseSessionFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        View viewFindViewById = contentView.findViewById(R$id.session_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.sessionRoot = (ViewGroup) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWork$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        MutableLiveData<Boolean> hasMoreLiveData$biz_messager_release = getSessionViewModel().getHasMoreLiveData$biz_messager_release();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionFragment.startWork.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                CustomerServiceSessionFragment.this.getAdapterHelper().setTrailingLoadState(!bool.booleanValue() ? LoadState.None.INSTANCE : new LoadState.NotLoading(!bool.booleanValue()));
            }
        };
        hasMoreLiveData$biz_messager_release.observe(this, new Observer() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomerServiceSessionFragment.startWork$lambda$0(function1, obj);
            }
        });
        getSessionViewModel().registerSessionListeners();
        getSessionViewModel().loadSessions();
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<SessionInfo, ?> adapter, @NotNull View view, int position) {
        Context context;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        SessionInfo item = adapter.getItem(position);
        if (item == null) {
            return;
        }
        if (SessionExtensionsKt.isService(item.getOrigin()) && (context = getContext()) != null) {
            CustomerServiceChatActivity.INSTANCE.start(context, item.getOrigin(), item.getOtherUserInfo(), item.getSelfUserInfo(), item.getDraft());
        }
        Logger.viewClick$default(Logger.INSTANCE, "page_customer_service_list", BlockEnum.CUSTOMER_SERVICE_INFO_LIST.getBlock(), null, 4, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.service.CustomerServiceSessionFragment$clearRedPoint$1 */
    /* JADX INFO: compiled from: CustomerServiceSessionFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.service.CustomerServiceSessionFragment$clearRedPoint$1", m86453f = "CustomerServiceSessionFragment.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nCustomerServiceSessionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomerServiceSessionFragment.kt\ncom/tmall/campus/messager/service/CustomerServiceSessionFragment$clearRedPoint$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1855#2,2:102\n*S KotlinDebug\n*F\n+ 1 CustomerServiceSessionFragment.kt\ncom/tmall/campus/messager/service/CustomerServiceSessionFragment$clearRedPoint$1\n*L\n60#1:102,2\n*E\n"})
    public static final class C225721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225721(Continuation<? super C225721> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CustomerServiceSessionFragment.this.new C225721(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
            if (sessionConvService == null) {
                return Unit.INSTANCE;
            }
            for (SessionInfo sessionInfo : CustomerServiceSessionFragment.this.getAdapter().getItems()) {
                sessionConvService.clearRedPoint(sessionInfo.getOrigin().cid, sessionInfo.getOrigin().lastMsg.mid, new AIMConvServiceCompleteListener() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionFragment$clearRedPoint$1$1$1
                    @Override // com.alibaba.dingpaas.aim.AIMConvServiceCompleteListener
                    public void onFailure(@Nullable DPSError p0) {
                    }

                    @Override // com.alibaba.dingpaas.aim.AIMConvServiceCompleteListener
                    public void onSuccess() {
                    }
                });
            }
            return Unit.INSTANCE;
        }
    }

    public final void clearRedPoint() {
        CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C225721(null), 3, (Object) null);
    }
}
