package com.tmall.campus.messager.session;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.MessagerTracker;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.chat.NormalChatActivity;
import com.tmall.campus.messager.service.CustomerServiceChatActivity;
import com.tmall.campus.messager.service.CustomerServiceSessionActivity;
import com.tmall.campus.messager.service.api.CombineSessionInfo;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.messager.session.bean.SessionInfo;
import com.tmall.campus.messager.system.SystemMessageActivity;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.TimeUtils;
import com.tmall.campus.utils.notification.NotificationUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NormalSessionFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 #2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001#B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0006H\u0016J*\u0010\u0019\u001a\u00020\u00122\u0010\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J*\u0010\u001f\u001a\u00020\u00122\u0010\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010!\u001a\u00020\u0012H\u0002J\b\u0010\"\u001a\u00020\u0012H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/messager/session/NormalSessionFragment;", "Lcom/tmall/campus/messager/session/BaseSessionFragment;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemChildClickListener;", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "()V", ProtocolConst.VAL_POSITION_HEADER, "Landroid/view/View;", "ivClose", "needCheckHeaderShow", "", "sessionViewModel", "Lcom/tmall/campus/messager/session/NormalSessionViewModel;", "getSessionViewModel", "()Lcom/tmall/campus/messager/session/NormalSessionViewModel;", "sessionViewModel$delegate", "Lkotlin/Lazy;", "tvOpen", "checkHeaderShow", "", "gotoInteractiveSession", "item", "type", "", "initView", "contentView", AtomString.ATOM_EXT_onClick, "adapter", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "position", "", "onItemClick", "onResume", "showUpgrade", "startWork", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNormalSessionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalSessionFragment.kt\ncom/tmall/campus/messager/session/NormalSessionFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
public final class NormalSessionFragment extends BaseSessionFragment implements BaseQuickAdapter.OnItemChildClickListener<SessionInfo> {
    public View header;
    public View ivClose;
    public boolean needCheckHeaderShow;

    /* JADX INFO: renamed from: sessionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy sessionViewModel = LazyKt__LazyJVMKt.lazy(new Function0<NormalSessionViewModel>() { // from class: com.tmall.campus.messager.session.NormalSessionFragment$sessionViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final NormalSessionViewModel invoke() {
            return (NormalSessionViewModel) new ViewModelProvider(this.this$0).get(NormalSessionViewModel.class);
        }
    });
    public View tvOpen;

    @Override // com.tmall.campus.messager.session.BaseSessionFragment
    @NotNull
    public NormalSessionViewModel getSessionViewModel() {
        return (NormalSessionViewModel) this.sessionViewModel.getValue();
    }

    @Override // com.tmall.campus.messager.session.BaseSessionFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull final View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        getAdapter().addOnItemChildClickListener(R$id.tv_praise, this);
        getAdapter().addOnItemChildClickListener(R$id.tv_comment, this);
        getAdapter().addOnItemChildClickListener(R$id.tv_follow, this);
        View viewFindViewById = contentView.findViewById(R$id.rl_notice_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.header = viewFindViewById;
        checkHeaderShow();
        View viewFindViewById2 = contentView.findViewById(R$id.tv_open);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvOpen = viewFindViewById2;
        View view = null;
        if (viewFindViewById2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOpen");
            viewFindViewById2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById2, new Function0<Unit>() { // from class: com.tmall.campus.messager.session.NormalSessionFragment.initView.1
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
                NormalSessionFragment.this.needCheckHeaderShow = true;
                try {
                    JumpPathUtils jumpPathUtils = JumpPathUtils.INSTANCE;
                    Context context = contentView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    jumpPathUtils.openNotifySettings(context);
                } catch (Exception unused) {
                    Context context2 = contentView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    JumpPathUtils.openSettings(context2);
                }
            }
        });
        View viewFindViewById3 = contentView.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivClose = viewFindViewById3;
        if (viewFindViewById3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        } else {
            view = viewFindViewById3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.messager.session.NormalSessionFragment.initView.2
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
                KVPreferences.INSTANCE.put("close_im_open_notice_time", Long.valueOf(System.currentTimeMillis()));
                View view2 = NormalSessionFragment.this.header;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ProtocolConst.VAL_POSITION_HEADER);
                    view2 = null;
                }
                ViewExtensionsKt.gone(view2);
            }
        });
    }

    public final void checkHeaderShow() {
        long longConfig = ConfigUtils.readLongConfig("im_push_tip_interval", 0L);
        View view = null;
        if (NotificationUtils.INSTANCE.isNotificationEnable() || !TimeUtils.INSTANCE.isThanInterval(System.currentTimeMillis(), ((Number) KVPreferences.INSTANCE.get("close_im_open_notice_time", 0L)).longValue(), longConfig)) {
            View view2 = this.header;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ProtocolConst.VAL_POSITION_HEADER);
            } else {
                view = view2;
            }
            ViewExtensionsKt.gone(view);
            return;
        }
        View view3 = this.header;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ProtocolConst.VAL_POSITION_HEADER);
        } else {
            view = view3;
        }
        ViewExtensionsKt.visible(view);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        if (this.needCheckHeaderShow) {
            this.needCheckHeaderShow = false;
            checkHeaderShow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWork$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        MutableLiveData<Boolean> hasMoreLiveData$biz_messager_release = getSessionViewModel().getHasMoreLiveData$biz_messager_release();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.messager.session.NormalSessionFragment.startWork.1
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
                NormalSessionFragment.this.getAdapterHelper().setTrailingLoadState(!bool.booleanValue() ? LoadState.None.INSTANCE : new LoadState.NotLoading(!bool.booleanValue()));
            }
        };
        hasMoreLiveData$biz_messager_release.observe(this, new Observer() { // from class: com.tmall.campus.messager.session.NormalSessionFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NormalSessionFragment.startWork$lambda$0(function1, obj);
            }
        });
        getSessionViewModel().registerSessionListeners();
        getSessionViewModel().loadSessionsAndCombine();
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<SessionInfo, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        SessionInfo item = adapter.getItem(position);
        if (item == null) {
            return;
        }
        if (position == 0 && (item instanceof CombineSessionInfo)) {
            return;
        }
        if (!SessionExtensionsKt.isValid(item.getOrigin())) {
            showUpgrade();
            return;
        }
        if (isSystemSession(item)) {
            Context context = getContext();
            if (context != null) {
                SystemMessageActivity.INSTANCE.start(context, item.getOrigin());
                return;
            }
            return;
        }
        boolean z = item instanceof CombineSessionInfo;
        if (z && SessionExtensionsKt.isHeader(item.getOrigin())) {
            return;
        }
        if (z && SessionExtensionsKt.isService(item.getOrigin())) {
            Logger.viewClick$default(Logger.INSTANCE, "Page_zdzmessage_home", BlockEnum.CUSTOMER_SERVICE_INFO.getBlock(), null, 4, null);
            Context context2 = getContext();
            if (context2 != null) {
                CustomerServiceSessionActivity.INSTANCE.start(context2);
                return;
            }
            return;
        }
        if (isServiceSession(item)) {
            String draft = item.getDraft();
            ExtUserInfo otherUserInfo = item.getOtherUserInfo();
            ExtUserInfo selfUserInfo = item.getSelfUserInfo();
            Context context3 = getContext();
            if (context3 != null) {
                CustomerServiceChatActivity.INSTANCE.start(context3, item.getOrigin(), otherUserInfo, selfUserInfo, draft);
                return;
            }
            return;
        }
        if (SessionExtensionsKt.isDeepSeek(item.getOrigin())) {
            try {
                String stringConfig = ConfigUtils.readStringConfig("ai_chat_url", "");
                INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                if (iNavigator != null) {
                    Context context4 = getContext();
                    Uri uri = Uri.parse(stringConfig);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    iNavigator.openPage(context4, uri);
                    return;
                }
                return;
            } catch (Exception e) {
                MessagerTracker.INSTANCE.trackMessage(false, String.valueOf(e));
                return;
            }
        }
        String draft2 = item.getDraft();
        ExtUserInfo otherUserInfo2 = item.getOtherUserInfo();
        ExtUserInfo selfUserInfo2 = item.getSelfUserInfo();
        Context context5 = getContext();
        if (context5 != null) {
            NormalChatActivity.INSTANCE.start(context5, item.getOrigin(), otherUserInfo2, selfUserInfo2, draft2);
        }
    }

    public final void showUpgrade() {
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.user_confirm_title), Resource.getString(com.tmall.campus.messager.R$string.low_version_to_see_message), Resource.getString(R$string.please_go_upgrade), Resource.getString(R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(17);
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.messager.session.NormalSessionFragment$showUpgrade$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    DeviceUtils.goToAppMarket$default(DeviceUtils.INSTANCE, null, null, 3, null);
                }
            }
        });
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        normalConfirmDialogNewInstance.show(parentFragmentManager, (String) null);
    }

    public final void gotoInteractiveSession(SessionInfo item, String type) {
        Context context = getContext();
        if (context != null) {
            ((Request) ((Request) DRouter.build("/community/message").putExtra("session", item != null ? item.getOrigin() : null)).putExtra("bizType", type)).start(context);
        }
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<SessionInfo, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        SessionInfo item = adapter.getItem(position);
        if (item != null && (item instanceof CombineSessionInfo) && position == 0) {
            int id = view.getId();
            Object obj = null;
            if (id == R$id.tv_praise) {
                Iterator<T> it = ((CombineSessionInfo) item).getSessionInfoList().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (SessionExtensionsKt.isPraise(((SessionInfo) next).getOrigin())) {
                        obj = next;
                        break;
                    }
                }
                gotoInteractiveSession((SessionInfo) obj, "xypraise");
                return;
            }
            if (id == R$id.tv_comment) {
                Iterator<T> it2 = ((CombineSessionInfo) item).getSessionInfoList().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (SessionExtensionsKt.isComment(((SessionInfo) next2).getOrigin())) {
                        obj = next2;
                        break;
                    }
                }
                gotoInteractiveSession((SessionInfo) obj, "xycomment");
                return;
            }
            if (id == R$id.tv_follow) {
                Iterator<T> it3 = ((CombineSessionInfo) item).getSessionInfoList().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next3 = it3.next();
                    if (SessionExtensionsKt.isFollow(((SessionInfo) next3).getOrigin())) {
                        obj = next3;
                        break;
                    }
                }
                gotoInteractiveSession((SessionInfo) obj, "xyfollow");
            }
        }
    }
}
