package com.tmall.common.community.mention.p1503ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.common.community.R$id;
import com.tmall.common.community.R$layout;
import com.tmall.common.community.R$string;
import com.tmall.common.community.mention.MentionUserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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

/* JADX INFO: compiled from: MentionUserDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0004R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020*0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R6\u00101\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002000)\u0012\u0004\u0012\u00020\u0002\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u00108\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, m86443d2 = {"Lcom/tmall/common/community/mention/ui/MentionUserDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "", "addObserver", "()V", "", "getDialogLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "Landroid/content/DialogInterface;", MUSConstants.ARIA_ROLE_DIALOG, "onDismiss", "(Landroid/content/DialogInterface;)V", "", "canCancelableInSide", "()Z", "onStart", "position", "onItemClick", "(I)V", "onConfirmClick", "Landroid/widget/TextView;", "tvCancel", "Landroid/widget/TextView;", "tvConfirm", "Landroidx/recyclerview/widget/RecyclerView;", "rvMentionUser", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/tmall/common/community/mention/ui/MentionUserAdapter;", "adapter", "Lcom/tmall/common/community/mention/ui/MentionUserAdapter;", "Lcom/tmall/common/community/mention/ui/MentionUserViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/tmall/common/community/mention/ui/MentionUserViewModel;", "viewModel", "", "", "preSelectedUserIds", "Ljava/util/List;", "", "selectedOrder", "Lkotlin/Function1;", "Lcom/tmall/common/community/mention/MentionUserInfo;", "onConfirmListener", "Lkotlin/jvm/functions/Function1;", "getOnConfirmListener", "()Lkotlin/jvm/functions/Function1;", "setOnConfirmListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onCancelListener", "Lkotlin/jvm/functions/Function0;", "getOnCancelListener", "()Lkotlin/jvm/functions/Function0;", "setOnCancelListener", "(Lkotlin/jvm/functions/Function0;)V", "isConfirmed", "Z", "<init>", "Companion", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMentionUserDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MentionUserDialog.kt\ncom/tmall/common/community/mention/ui/MentionUserDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n766#2:147\n857#2,2:148\n1603#2,9:150\n1855#2:159\n1856#2:162\n1612#2:163\n1#3:160\n1#3:161\n*S KotlinDebug\n*F\n+ 1 MentionUserDialog.kt\ncom/tmall/common/community/mention/ui/MentionUserDialog\n*L\n114#1:147\n114#1:148,2\n116#1:150,9\n116#1:159\n116#1:162\n116#1:163\n116#1:161\n*E\n"})
public final class MentionUserDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public boolean isConfirmed;

    @Nullable
    public Function0<Unit> onCancelListener;

    @Nullable
    public Function1<? super List<MentionUserInfo>, Unit> onConfirmListener;
    public RecyclerView rvMentionUser;
    public TextView tvCancel;
    public TextView tvConfirm;

    @NotNull
    public final MentionUserAdapter adapter = new MentionUserAdapter();

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<MentionUserViewModel>() { // from class: com.tmall.common.community.mention.ui.MentionUserDialog$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MentionUserViewModel invoke() {
            return (MentionUserViewModel) new ViewModelProvider(this.this$0).get(MentionUserViewModel.class);
        }
    });

    @NotNull
    public List<String> preSelectedUserIds = CollectionsKt__CollectionsKt.emptyList();

    @NotNull
    public final List<String> selectedOrder = new ArrayList();

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    public final MentionUserViewModel getViewModel() {
        return (MentionUserViewModel) this.viewModel.getValue();
    }

    public final void setOnConfirmListener(@Nullable Function1<? super List<MentionUserInfo>, Unit> function1) {
        this.onConfirmListener = function1;
    }

    public final void setOnCancelListener(@Nullable Function0<Unit> function0) {
        this.onCancelListener = function0;
    }

    /* JADX INFO: compiled from: MentionUserDialog.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/common/community/mention/ui/MentionUserDialog$Companion;", "", "()V", "KEY_PRE_SELECTED_USER_IDS", "", "newInstance", "Lcom/tmall/common/community/mention/ui/MentionUserDialog;", "preSelectedUsers", "", "Lcom/tmall/common/community/mention/MentionUserInfo;", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nMentionUserDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MentionUserDialog.kt\ncom/tmall/common/community/mention/ui/MentionUserDialog$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,146:1\n1603#2,9:147\n1855#2:156\n1856#2:158\n1612#2:159\n1#3:157\n37#4,2:160\n*S KotlinDebug\n*F\n+ 1 MentionUserDialog.kt\ncom/tmall/common/community/mention/ui/MentionUserDialog$Companion\n*L\n44#1:147,9\n44#1:156\n44#1:158\n44#1:159\n44#1:157\n44#1:160,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final MentionUserDialog newInstance(@NotNull List<MentionUserInfo> preSelectedUsers) {
            Intrinsics.checkNotNullParameter(preSelectedUsers, "preSelectedUsers");
            MentionUserDialog mentionUserDialog = new MentionUserDialog();
            Bundle bundle = new Bundle();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = preSelectedUsers.iterator();
            while (it.hasNext()) {
                String havanaId = ((MentionUserInfo) it.next()).getHavanaId();
                if (havanaId != null) {
                    arrayList.add(havanaId);
                }
            }
            bundle.putStringArray("pre_selected_user_ids", (String[]) arrayList.toArray(new String[0]));
            mentionUserDialog.setArguments(bundle);
            return mentionUserDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_mention_user;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        List<String> listEmptyList;
        String[] stringArray;
        Bundle arguments = getArguments();
        if (arguments == null || (stringArray = arguments.getStringArray("pre_selected_user_ids")) == null || (listEmptyList = ArraysKt___ArraysKt.toList(stringArray)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.preSelectedUserIds = listEmptyList;
        this.selectedOrder.addAll(listEmptyList);
        addObserver();
        CoroutineExtensionsKt.launch$default(this, (CoroutineContext) null, (CoroutineStart) null, new C231241(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.common.community.mention.ui.MentionUserDialog$initData$1 */
    /* JADX INFO: compiled from: MentionUserDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.mention.ui.MentionUserDialog$initData$1", m86453f = "MentionUserDialog.kt", m86454i = {}, m86455l = {57}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C231241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C231241(Continuation<? super C231241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MentionUserDialog.this.new C231241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C231241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MentionUserViewModel viewModel = MentionUserDialog.this.getViewModel();
                this.label = 1;
                if (viewModel.loadMentionUsers(this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvConfirm = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.rv_mention_user);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        this.rvMentionUser = recyclerView;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMentionUser");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.rvMentionUser;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMentionUser");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.adapter);
        TextView textView2 = this.tvCancel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.common.community.mention.ui.MentionUserDialog.initView.1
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
                MentionUserDialog.this.dismiss();
            }
        });
        TextView textView3 = this.tvConfirm;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            textView = textView3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.common.community.mention.ui.MentionUserDialog.initView.2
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
                MentionUserDialog.this.onConfirmClick();
            }
        });
        this.adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tmall.common.community.mention.ui.MentionUserDialog$$ExternalSyntheticLambda2
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                MentionUserDialog.initView$lambda$0(this.f$0, baseQuickAdapter, view2, i);
            }
        });
    }

    public static final void initView$lambda$0(MentionUserDialog this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        this$0.onItemClick(i);
    }

    private final void addObserver() {
        MutableLiveData<BaseResponse<List<MentionUserInfo>>> mentionUserList = getViewModel().getMentionUserList();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<BaseResponse<List<? extends MentionUserInfo>>, Unit> function1 = new Function1<BaseResponse<List<? extends MentionUserInfo>>, Unit>() { // from class: com.tmall.common.community.mention.ui.MentionUserDialog.addObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<List<? extends MentionUserInfo>> baseResponse) {
                invoke2((BaseResponse<List<MentionUserInfo>>) baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseResponse<List<MentionUserInfo>> baseResponse) {
                List<MentionUserInfo> data;
                if (!baseResponse.getIsSuccessful() || (data = baseResponse.getData()) == null) {
                    return;
                }
                MentionUserDialog mentionUserDialog = MentionUserDialog.this;
                for (MentionUserInfo mentionUserInfo : data) {
                    if (CollectionsKt___CollectionsKt.contains(mentionUserDialog.preSelectedUserIds, mentionUserInfo.getHavanaId())) {
                        mentionUserInfo.setChecked(true);
                    }
                }
                MentionUserDialog.this.adapter.setCheckedCount(MentionUserDialog.this.selectedOrder.size());
                MentionUserDialog.this.adapter.submitList(data);
            }
        };
        mentionUserList.observe(viewLifecycleOwner, new Observer() { // from class: com.tmall.common.community.mention.ui.MentionUserDialog$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MentionUserDialog.addObserver$lambda$1(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserver$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void onItemClick(int position) {
        String havanaId;
        MentionUserInfo item = this.adapter.getItem(position);
        if (item == null || (havanaId = item.getHavanaId()) == null) {
            return;
        }
        if (item.isChecked()) {
            item.setChecked(false);
            this.selectedOrder.remove(havanaId);
            this.adapter.setCheckedCount(r5.getCheckedCount() - 1);
            this.adapter.notifyDataSetChanged();
            return;
        }
        if (this.adapter.getCheckedCount() >= 5) {
            ToastUtils.showToast$default(Resource.getString(R$string.mention_max_toast), 0, 2, null);
            return;
        }
        item.setChecked(true);
        this.selectedOrder.add(havanaId);
        MentionUserAdapter mentionUserAdapter = this.adapter;
        mentionUserAdapter.setCheckedCount(mentionUserAdapter.getCheckedCount() + 1);
        this.adapter.notifyDataSetChanged();
    }

    public final void onConfirmClick() {
        Object next;
        this.isConfirmed = true;
        List<MentionUserInfo> items = this.adapter.getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (((MentionUserInfo) obj).isChecked()) {
                arrayList.add(obj);
            }
        }
        List<String> list = this.selectedOrder;
        ArrayList arrayList2 = new ArrayList();
        for (String str : list) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((MentionUserInfo) next).getHavanaId(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MentionUserInfo mentionUserInfo = (MentionUserInfo) next;
            if (mentionUserInfo != null) {
                arrayList2.add(mentionUserInfo);
            }
        }
        Function1<? super List<MentionUserInfo>, Unit> function1 = this.onConfirmListener;
        if (function1 != null) {
            function1.invoke(arrayList2);
        }
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isConfirmed || (function0 = this.onCancelListener) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        final int i = getResources().getDisplayMetrics().heightPixels;
        View view = getView();
        if (view != null) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(view2);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.height = i;
            view2.setLayoutParams(layoutParams);
            view.post(new Runnable() { // from class: com.tmall.common.community.mention.ui.MentionUserDialog$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MentionUserDialog.onStart$lambda$7$lambda$6(bottomSheetBehaviorFrom, i);
                }
            });
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout(-1, i);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setGravity(80);
    }

    public static final void onStart$lambda$7$lambda$6(BottomSheetBehavior behavior, int i) {
        Intrinsics.checkNotNullParameter(behavior, "$behavior");
        behavior.setPeekHeight(i);
    }
}
