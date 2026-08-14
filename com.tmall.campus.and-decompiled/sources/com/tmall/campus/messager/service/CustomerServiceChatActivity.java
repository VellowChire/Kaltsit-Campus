package com.tmall.campus.messager.service;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.luck.picture.lib.entity.LocalMedia;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.ChatDetailsInterceptor;
import com.tmall.campus.messager.R$drawable;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.chat.BaseChatActivity;
import com.tmall.campus.messager.chat.BottomSpacerAdapter;
import com.tmall.campus.messager.chat.ChatAdapter;
import com.tmall.campus.messager.chat.ChatViewModel;
import com.tmall.campus.messager.chat.bean.ChatMessageInfo;
import com.tmall.campus.messager.service.ChoosePhoneNumberDialog;
import com.tmall.campus.messager.service.api.CustomerPhone;
import com.tmall.campus.messager.service.api.CustomerServiceInfo;
import com.tmall.campus.messager.service.api.OrderResponses;
import com.tmall.campus.messager.service.order.OrderListActivity;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.permission.PermissionScene;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.extensions.RecyclerViewExtensionsKt;
import com.tmall.common.community.MessageEditText;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomerServiceChatActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(interceptor = {ChatDetailsInterceptor.class}, path = "/chat/customerServiceDetails")
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 G2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u00042\u00020\u0005:\u0001GB\u0005¢\u0006\u0002\u0010\u0006J\b\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020-H\u0016J\b\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u000202H\u0016J\b\u00104\u001a\u000202H\u0016J\u0010\u00105\u001a\u0002022\u0006\u00106\u001a\u00020-H\u0016J\u0010\u00107\u001a\u0002022\u0006\u00106\u001a\u00020-H\u0016J\"\u00108\u001a\u0002022\u0006\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020-2\b\u0010;\u001a\u0004\u0018\u00010<H\u0014J*\u0010=\u001a\u0002022\u0010\u0010>\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030?2\u0006\u0010@\u001a\u00020\u00102\u0006\u0010A\u001a\u00020-H\u0016J\b\u0010B\u001a\u000202H\u0014J*\u0010C\u001a\u0002022\u0010\u0010>\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030?2\u0006\u0010@\u001a\u00020\u00102\u0006\u0010A\u001a\u00020-H\u0016J\b\u0010D\u001a\u000202H\u0002J\b\u0010E\u001a\u000202H\u0016J\b\u0010F\u001a\u000202H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0015\u0010\u0012R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b!\u0010\u001cR\u001b\u0010#\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u000e\u001a\u0004\b$\u0010\u001cR\u001b\u0010&\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u000e\u001a\u0004\b'\u0010\u001cR\u001b\u0010)\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u000e\u001a\u0004\b*\u0010\u001c¨\u0006H"}, m86443d2 = {"Lcom/tmall/campus/messager/service/CustomerServiceChatActivity;", "Lcom/tmall/campus/messager/chat/BaseChatActivity;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemChildClickListener;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "()V", "bottomSpacerAdapter", "Lcom/tmall/campus/messager/chat/BottomSpacerAdapter;", "btnSend", "Landroid/widget/Button;", "getBtnSend", "()Landroid/widget/Button;", "btnSend$delegate", "Lkotlin/Lazy;", "clOrderMaySend", "Landroid/view/View;", "getClOrderMaySend", "()Landroid/view/View;", "clOrderMaySend$delegate", "ivClose", "getIvClose", "ivClose$delegate", DXDataParserVideoControlConfig.ORDER, "Lcom/tmall/campus/messager/service/api/OrderResponses;", "phoneNumberBtn", "Landroid/widget/TextView;", "getPhoneNumberBtn", "()Landroid/widget/TextView;", "phoneNumberBtn$delegate", "softKeyBoardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "tvDeviceType", "getTvDeviceType", "tvDeviceType$delegate", "tvPayAmount", "getTvPayAmount", "tvPayAmount$delegate", "tvSendOrder", "getTvSendOrder", "tvSendOrder$delegate", "tvWorkMode", "getTvWorkMode", "tvWorkMode$delegate", "calculateSpacerHeight", "", "getHeaderId", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "", "initOther", "initView", "keyBoardHide", "height", "keyBoardShow", "onActivityResult", "requestCode", Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", AtomString.ATOM_EXT_onClick, "adapter", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "position", "onImageSelect", "onItemClick", "registerKeyBoardChangeListener", "startWork", "updateBottomSpacer", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCustomerServiceChatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomerServiceChatActivity.kt\ncom/tmall/campus/messager/service/CustomerServiceChatActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,322:1\n29#2:323\n252#3:324\n252#3:325\n252#3:326\n*S KotlinDebug\n*F\n+ 1 CustomerServiceChatActivity.kt\ncom/tmall/campus/messager/service/CustomerServiceChatActivity\n*L\n251#1:323\n297#1:324\n314#1:325\n317#1:326\n*E\n"})
public final class CustomerServiceChatActivity extends BaseChatActivity implements BaseQuickAdapter.OnItemChildClickListener<ChatMessageInfo>, BaseQuickAdapter.OnItemClickListener<ChatMessageInfo>, SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public BottomSpacerAdapter bottomSpacerAdapter;

    @Nullable
    public OrderResponses order;

    @Nullable
    public SoftKeyBoardHelper softKeyBoardHelper;

    /* JADX INFO: renamed from: phoneNumberBtn$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy phoneNumberBtn = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$phoneNumberBtn$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_phone_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvSendOrder$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvSendOrder = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$tvSendOrder$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_send_order);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clOrderMaySend$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clOrderMaySend = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$clOrderMaySend$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_order_may_send);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivClose$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivClose = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$ivClose$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_close);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvDeviceType$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvDeviceType = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$tvDeviceType$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_device_type);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvWorkMode$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvWorkMode = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$tvWorkMode$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_work_mode);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvPayAmount$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvPayAmount = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$tvPayAmount$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_pay_amount);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: btnSend$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy btnSend = LazyKt__LazyJVMKt.lazy(new Function0<Button>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$btnSend$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Button invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.btn_send);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (Button) viewFindViewById;
        }
    });

    public final TextView getPhoneNumberBtn() {
        return (TextView) this.phoneNumberBtn.getValue();
    }

    public final TextView getTvSendOrder() {
        return (TextView) this.tvSendOrder.getValue();
    }

    public final View getClOrderMaySend() {
        return (View) this.clOrderMaySend.getValue();
    }

    public final View getIvClose() {
        return (View) this.ivClose.getValue();
    }

    public final TextView getTvDeviceType() {
        return (TextView) this.tvDeviceType.getValue();
    }

    public final TextView getTvWorkMode() {
        return (TextView) this.tvWorkMode.getValue();
    }

    public final TextView getTvPayAmount() {
        return (TextView) this.tvPayAmount.getValue();
    }

    public final Button getBtnSend() {
        return (Button) this.btnSend.getValue();
    }

    /* JADX INFO: compiled from: CustomerServiceChatActivity.kt */
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/messager/service/CustomerServiceChatActivity$Companion;", "", "()V", "KEY_ORDER", "", "ONLINE_URL", "PRE_URL", "REQUEST_CODE_ORDER_LIST", "", "TAG", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "conv", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "otherExtUserInfo", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "selfUserInfo", "draft", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @NotNull AIMConversation conv, @Nullable ExtUserInfo otherExtUserInfo, @Nullable ExtUserInfo selfUserInfo, @Nullable String draft) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conv, "conv");
            ((Request) ((Request) ((Request) ((Request) DRouter.build("/chat/customerServiceDetails").putExtra("draft", draft)).putExtra("other", otherExtUserInfo)).putExtra("self", selfUserInfo)).putExtra("session", conv)).start(context);
        }
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity, com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        Serializable serializableExtra = getIntent().getSerializableExtra(DXDataParserVideoControlConfig.ORDER);
        this.order = serializableExtra instanceof OrderResponses ? (OrderResponses) serializableExtra : null;
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity, com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
        statusBarUtil.setStatusBarDarkTheme(this, true);
        getRoot().setBackgroundResource(R$drawable.bg_custom_chat);
        getRoot().setPadding(0, statusBarUtil.getStatusBarH(this), 0, 0);
        registerKeyBoardChangeListener();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0176  */
    @Override // com.tmall.campus.messager.chat.BaseChatActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initOther() {
        String washDeviceTypeDesc;
        String isvResNo;
        ExtUserInfo otherUserInfo = getOtherUserInfo();
        String bizId = otherUserInfo != null ? otherUserInfo.getBizId() : null;
        if (bizId != null && !StringsKt__StringsJVMKt.isBlank(bizId)) {
            ViewExtensionsKt.visible(getTvSendOrder());
        }
        ViewExtensionsKt.setOnThrottleClickListener(getTvSendOrder(), new Function0<Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.initOther.1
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
                Intent intent = new Intent(CustomerServiceChatActivity.this, (Class<?>) OrderListActivity.class);
                ExtUserInfo otherUserInfo2 = CustomerServiceChatActivity.this.getOtherUserInfo();
                intent.putExtra("bizId", otherUserInfo2 != null ? otherUserInfo2.getBizId() : null);
                CustomerServiceChatActivity.this.startActivityForResult(intent, 100);
            }
        });
        getChatAdapter().setShowSenderName(true);
        getChatAdapter().setShowNotRead(true);
        getChatAdapter().addOnItemChildClickListener(R$id.tv_question1, this);
        getChatAdapter().addOnItemChildClickListener(R$id.tv_question2, this);
        getChatAdapter().setOnItemClickListener(this);
        getChatAdapter().setSendTextMsg(new Function1<String, Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.initOther.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                ChatViewModel chatViewModel = CustomerServiceChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = CustomerServiceChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendTextMessage(text, supportFragmentManager);
            }
        });
        MessageEditText messageEditText = getMessageEditText();
        String string = getString(R$string.service_message_input_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        messageEditText.setHint(string);
        ViewExtensionsKt.setOnThrottleClickListener(getPhoneNumberBtn(), new Function0<Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.initOther.3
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
                ChoosePhoneNumberDialog.Companion companion = ChoosePhoneNumberDialog.INSTANCE;
                BaseResponse<CustomerServiceInfo> value = CustomerServiceChatActivity.this.getChatViewModel().getCustomerServiceInfo().getValue();
                ChoosePhoneNumberDialog choosePhoneNumberDialogNewInstance = companion.newInstance(value != null ? value.getData() : null);
                FragmentManager supportFragmentManager = CustomerServiceChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                choosePhoneNumberDialogNewInstance.show(supportFragmentManager, (String) null);
                Logger.viewClick$default(Logger.INSTANCE, "page_customer_service_list", BlockEnum.CUSTOMER_SERVICE_PHONE.getBlock(), null, 4, null);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvNewMessage(), new Function0<Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.initOther.4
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
                ViewExtensionsKt.gone(CustomerServiceChatActivity.this.getTvNewMessage());
                CustomerServiceChatActivity.this.getChatViewModel().scrollToNewestMessage();
            }
        });
        getChatRv().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.initOther.5
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                RecyclerView.LayoutManager layoutManager = CustomerServiceChatActivity.this.getChatAdapter().getRecyclerView().getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= CustomerServiceChatActivity.this.getChatAdapter().getItemCount() - 1) {
                    ViewExtensionsKt.gone(CustomerServiceChatActivity.this.getTvNewMessage());
                }
            }
        });
        MutableLiveData<BaseResponse<CustomerServiceInfo>> customerServiceInfo = getChatViewModel().getCustomerServiceInfo();
        final Function1<BaseResponse<CustomerServiceInfo>, Unit> function1 = new Function1<BaseResponse<CustomerServiceInfo>, Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.initOther.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<CustomerServiceInfo> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<CustomerServiceInfo> baseResponse) {
                CustomerServiceInfo data;
                List<CustomerPhone> customerPhoneList;
                if (baseResponse == null || (data = baseResponse.getData()) == null || (customerPhoneList = data.getCustomerPhoneList()) == null || customerPhoneList.size() <= 0) {
                    ViewExtensionsKt.gone(CustomerServiceChatActivity.this.getPhoneNumberBtn());
                } else {
                    ViewExtensionsKt.visible(CustomerServiceChatActivity.this.getPhoneNumberBtn());
                }
                CustomerServiceChatActivity.this.updateBottomSpacer();
            }
        };
        customerServiceInfo.observe(this, new Observer() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomerServiceChatActivity.initOther$lambda$0(function1, obj);
            }
        });
        MutableLiveData<List<ChatMessageInfo>> newData = getChatViewModel().getNewData();
        final Function1<List<? extends ChatMessageInfo>, Unit> function12 = new Function1<List<? extends ChatMessageInfo>, Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.initOther.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ChatMessageInfo> list) {
                invoke2((List<ChatMessageInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ChatMessageInfo> list) {
                Object next;
                int itemCount = CustomerServiceChatActivity.this.getChatAdapter().getItemCount();
                ChatAdapter chatAdapter = CustomerServiceChatActivity.this.getChatAdapter();
                Intrinsics.checkNotNull(list);
                chatAdapter.addAll(list);
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ChatMessageInfo chatMessageInfo = (ChatMessageInfo) next;
                    if (chatMessageInfo.isSelf() && chatMessageInfo.getOrigin().isLocal) {
                        break;
                    }
                }
                if (((ChatMessageInfo) next) != null) {
                    CustomerServiceChatActivity.this.getChatViewModel().scrollToNewestMessage();
                    return;
                }
                RecyclerView.LayoutManager layoutManager = CustomerServiceChatActivity.this.getChatAdapter().getRecyclerView().getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= itemCount - 1) {
                    CustomerServiceChatActivity.this.getChatViewModel().scrollToNewestMessage();
                } else {
                    ViewExtensionsKt.visible(CustomerServiceChatActivity.this.getTvNewMessage());
                }
            }
        };
        newData.observe(this, new Observer() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomerServiceChatActivity.initOther$lambda$1(function12, obj);
            }
        });
        this.bottomSpacerAdapter = new BottomSpacerAdapter();
        QuickAdapterHelper adapterHelper = getAdapterHelper();
        BottomSpacerAdapter bottomSpacerAdapter = this.bottomSpacerAdapter;
        if (bottomSpacerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSpacerAdapter");
            bottomSpacerAdapter = null;
        }
        adapterHelper.addAfterAdapter(bottomSpacerAdapter);
        OrderResponses orderResponses = this.order;
        if ((orderResponses != null ? orderResponses.getBizOrderIdStr() : null) == null) {
            ViewExtensionsKt.gone(getClOrderMaySend());
        } else {
            OrderResponses orderResponses2 = this.order;
            if ((orderResponses2 != null ? orderResponses2.getIsvOrderId() : null) != null) {
                ViewExtensionsKt.visible(getClOrderMaySend());
                TextView tvDeviceType = getTvDeviceType();
                StringBuilder sb = new StringBuilder();
                OrderResponses orderResponses3 = this.order;
                String str = "";
                if (orderResponses3 == null || (washDeviceTypeDesc = orderResponses3.getWashDeviceTypeDesc()) == null) {
                    washDeviceTypeDesc = "";
                }
                sb.append(washDeviceTypeDesc);
                sb.append(' ');
                OrderResponses orderResponses4 = this.order;
                if (orderResponses4 != null && (isvResNo = orderResponses4.getIsvResNo()) != null) {
                    str = isvResNo;
                }
                sb.append(str);
                tvDeviceType.setText(sb.toString());
                TextView tvWorkMode = getTvWorkMode();
                OrderResponses orderResponses5 = this.order;
                tvWorkMode.setText(orderResponses5 != null ? orderResponses5.getWorkModeName() : null);
                TextView tvPayAmount = getTvPayAmount();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Resource.getString(com.tmall.campus.p1499ui.R$string.yuan_unit));
                OrderResponses orderResponses6 = this.order;
                sb2.append(orderResponses6 != null ? orderResponses6.getActualPaymentAmountYuan() : null);
                tvPayAmount.setText(sb2.toString());
                getIvClose().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CustomerServiceChatActivity.initOther$lambda$2(this.f$0, view);
                    }
                });
                ViewExtensionsKt.setOnThrottleClickListener(getBtnSend(), new Function0<Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.initOther.9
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
                        ChatViewModel chatViewModel = CustomerServiceChatActivity.this.getChatViewModel();
                        OrderResponses orderResponses7 = CustomerServiceChatActivity.this.order;
                        if (orderResponses7 == null) {
                            return;
                        }
                        FragmentManager supportFragmentManager = CustomerServiceChatActivity.this.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        chatViewModel.sendOrderMessage(orderResponses7, supportFragmentManager);
                        ViewExtensionsKt.gone(CustomerServiceChatActivity.this.getClOrderMaySend());
                        CustomerServiceChatActivity.this.updateBottomSpacer();
                    }
                });
            }
        }
        updateBottomSpacer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOther$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOther$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void initOther$lambda$2(CustomerServiceChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ViewExtensionsKt.gone(this$0.getClOrderMaySend());
        this$0.updateBottomSpacer();
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity
    public int getHeaderId() {
        return R$layout.activity_customer_service_title_bar;
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity, com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        HashMap<String, String> map;
        String str;
        Long longOrNull;
        super.startWork();
        AIMConversation conv = getConv();
        if (conv == null || (map = conv.extension) == null || (str = map.get("outShopId")) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
            return;
        }
        getChatViewModel().getCustomerServiceInfo(longOrNull);
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity, com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_customer_service_detail";
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity
    public void onImageSelect() {
        PhotoSelector.INSTANCE.openCameraAndGallery(this, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 2) != 0 ? 3 : 9, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 4) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 8) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 16) != 0 ? 30 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 32) != 0 ? 314572800L : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 64) != 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 128) != 0 ? null : getString(R$string.chat_camera_storage_permission_content), (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 256) != 0 ? null : PermissionScene.CHAT_SEND_IMAGE, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 512) == 0 ? new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.messager.service.CustomerServiceChatActivity.onImageSelect.1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ChatViewModel chatViewModel = CustomerServiceChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = CustomerServiceChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendImageMessage(result, supportFragmentManager);
            }
        } : null);
        Logger.viewClick$default(Logger.INSTANCE, "page_customer_service_detail", BlockEnum.MESSAGE_SEND_PIC.getBlock(), null, 4, null);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<ChatMessageInfo, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof TextView) {
            String string = ((TextView) view).getText().toString();
            ChatViewModel chatViewModel = getChatViewModel();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            chatViewModel.sendTextMessage(string, supportFragmentManager);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == -1) {
            Serializable serializableExtra = data != null ? data.getSerializableExtra(DXDataParserVideoControlConfig.ORDER) : null;
            OrderResponses orderResponses = serializableExtra instanceof OrderResponses ? (OrderResponses) serializableExtra : null;
            if (orderResponses != null) {
                ChatViewModel chatViewModel = getChatViewModel();
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendOrderMessage(orderResponses, supportFragmentManager);
            }
        }
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<ChatMessageInfo, ?> adapter, @NotNull View view, int position) {
        String str;
        AIMMsgCustomContent aIMMsgCustomContent;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        ChatMessageInfo item = adapter.getItem(position);
        if (item == null || !item.isOrderMessage()) {
            return;
        }
        OrderResponses orderResponses = null;
        try {
            AIMMsgContent aIMMsgContent = item.getOrigin().content;
            if (aIMMsgContent != null && (aIMMsgCustomContent = aIMMsgContent.customContent) != null && (bArr = aIMMsgCustomContent.binaryData) != null) {
                orderResponses = (OrderResponses) JSON.parseObject(new String(bArr, Charsets.UTF_8), OrderResponses.class);
            }
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "CustomerServiceChatActivity", "OrderViewHolder parse order info " + e.getMessage(), null, 4, null);
        }
        if (orderResponses != null) {
            if (AppInfo.INSTANCE.getEnv() == 1) {
                str = "https://pre-share.confong.cn/app/tmall-xiaoyuan/tmxy-m-share/mine-order/laundry-detail?hideNavigator=true&from=chat";
            } else {
                str = "https://share.confong.cn/app/tmall-xiaoyuan/tmxy-m-share/mine-order/laundry-detail?hideNavigator=true&from=chat";
            }
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (orderResponses.getIsvOrderIdStr() != null) {
                builderBuildUpon.appendQueryParameter("isvOrderIdStr", orderResponses.getIsvOrderIdStr());
            }
            if (orderResponses.getMixBuyerId() != null) {
                builderBuildUpon.appendQueryParameter("mixBuyerId", orderResponses.getMixBuyerId());
            }
            if (orderResponses.getIsvOrderId() != null) {
                builderBuildUpon.appendQueryParameter("isvOrderId", orderResponses.getIsvOrderId());
            }
            if (orderResponses.getIsv() != null) {
                builderBuildUpon.appendQueryParameter("isv", orderResponses.getIsv());
            }
            if (orderResponses.getBusinessType() != null) {
                builderBuildUpon.appendQueryParameter("businessType", orderResponses.getBusinessType());
            }
            com.tmall.campus.route.Router.INSTANCE.navigation(this, "/web/open", TuplesKt.m86450to("url", builderBuildUpon.build().toString()));
        }
    }

    public final void registerKeyBoardChangeListener() {
        SoftKeyBoardHelper softKeyBoardHelper = new SoftKeyBoardHelper(this);
        this.softKeyBoardHelper = softKeyBoardHelper;
        softKeyBoardHelper.setListener(this);
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        getRoot().setPadding(0, StatusBarUtil.INSTANCE.getStatusBarH(this), 0, height);
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        getRoot().setPadding(0, StatusBarUtil.INSTANCE.getStatusBarH(this), 0, 0);
    }

    public final void updateBottomSpacer() {
        BottomSpacerAdapter bottomSpacerAdapter = null;
        if (getTvSendOrder().getVisibility() == 0 || getClOrderMaySend().getVisibility() == 0 || getPhoneNumberBtn().getVisibility() == 0) {
            int iCalculateSpacerHeight = calculateSpacerHeight();
            BottomSpacerAdapter bottomSpacerAdapter2 = this.bottomSpacerAdapter;
            if (bottomSpacerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSpacerAdapter");
            } else {
                bottomSpacerAdapter = bottomSpacerAdapter2;
            }
            bottomSpacerAdapter.setSpacerHeight(iCalculateSpacerHeight, true);
        } else {
            BottomSpacerAdapter bottomSpacerAdapter3 = this.bottomSpacerAdapter;
            if (bottomSpacerAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSpacerAdapter");
            } else {
                bottomSpacerAdapter = bottomSpacerAdapter3;
            }
            bottomSpacerAdapter.setSpacerHeight(0, false);
        }
        RecyclerViewExtensionsKt.scrollToBottom(getChatRv());
    }

    public final int calculateSpacerHeight() {
        return getClOrderMaySend().getVisibility() == 0 ? (int) Resource.getDimens(R$dimen.dp_110) : (getTvSendOrder().getVisibility() == 0 || getPhoneNumberBtn().getVisibility() == 0) ? (int) Resource.getDimens(R$dimen.dp_52) : 0;
    }
}
