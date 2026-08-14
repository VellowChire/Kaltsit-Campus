package com.tmall.campus.p1499ui.widget.dialog;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.google.android.material.C11711R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.template.p1454db.DXFileDataBaseEntry;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.FlowerLoadingView;
import com.tmall.campus.p1499ui.widget.PAGPlayView;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SendFlowerDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 F2\u00020\u0001:\u0001FB\u0005¢\u0006\u0002\u0010\u0002J\b\u00104\u001a\u00020\u001dH\u0016J\b\u00105\u001a\u00020\u001eH\u0002J\b\u00106\u001a\u00020\u0012H\u0016J\b\u00107\u001a\u00020\u001eH\u0002J\b\u00108\u001a\u00020\u001eH\u0002J\b\u00109\u001a\u00020\u001eH\u0016J\u0010\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010>\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\u000bH\u0016J\b\u0010@\u001a\u00020\u001eH\u0016J\b\u0010A\u001a\u00020\u001eH\u0016J\u0010\u0010B\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020\u0012H\u0002J\b\u0010D\u001a\u00020\u001eH\u0002J\u0006\u0010E\u001a\u00020\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R.\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010$\u001a\u0004\u0018\u00010%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010,\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b.\u0010/R\u0010\u00101\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000¨\u0006G"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/SendFlowerDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "bizId", "", "bizType", "clRecord", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clSendFlower", "contextRef", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "etFlower", "Landroid/widget/EditText;", "flMinus", "Landroid/widget/FrameLayout;", "flPlus", "flowerCount", "", "flowerTotalCount", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "havanaId", "ivClose", "Landroid/widget/ImageView;", "ivMinus", "ivPlus", "listener", "Lkotlin/Function2;", "", "", "getListener", "()Lkotlin/jvm/functions/Function2;", "setListener", "(Lkotlin/jvm/functions/Function2;)V", "loadingLayout", "messageProvider", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "getMessageProvider", "()Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "messageProvider$delegate", "Lkotlin/Lazy;", "popupWindow", "Landroid/widget/PopupWindow;", "provider", "Lcom/tmall/campus/ui/widget/dialog/ISendFlowerProvider;", "getProvider", "()Lcom/tmall/campus/ui/widget/dialog/ISendFlowerProvider;", "provider$delegate", "sendFlowerLayout", "tvFlowerOwnCount", "Landroid/widget/TextView;", "canCancelableInSide", "checkAuthentication", "getDialogLayoutId", "getFlowerCount", "hideLoading", WeexContainerFragment.KEY_INIT_DATA, "initListener", "view", "Landroid/view/View;", "initView", "onAttach", AtomString.ATOM_EXT_context, MessageID.onDestroy, "onStart", "showFullScreenOverlay", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "showLoading", "updateFlowerCountView", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSendFlowerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendFlowerDialog.kt\ncom/tmall/campus/ui/widget/dialog/SendFlowerDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
public final class SendFlowerDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public String bizId;
    public String bizType;
    public ConstraintLayout clRecord;
    public ConstraintLayout clSendFlower;

    @Nullable
    public WeakReference<Context> contextRef;
    public EditText etFlower;
    public FrameLayout flMinus;
    public FrameLayout flPlus;

    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public String havanaId;
    public ImageView ivClose;
    public ImageView ivMinus;
    public ImageView ivPlus;

    @Nullable
    public Function2<? super Boolean, ? super Integer, Unit> listener;

    @Nullable
    public FrameLayout loadingLayout;

    @Nullable
    public PopupWindow popupWindow;

    @Nullable
    public FrameLayout sendFlowerLayout;
    public TextView tvFlowerOwnCount;

    /* JADX INFO: renamed from: provider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy provider = LazyKt__LazyJVMKt.lazy(new Function0<ISendFlowerProvider>() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$provider$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ISendFlowerProvider invoke() {
            return (ISendFlowerProvider) DRouter.build(ISendFlowerProvider.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: messageProvider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy messageProvider = LazyKt__LazyJVMKt.lazy(new Function0<IMessageProvider>() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$messageProvider$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IMessageProvider invoke() {
            return (IMessageProvider) DRouter.build(IMessageProvider.class).getService(new Object[0]);
        }
    });
    public int flowerCount = 1;
    public int flowerTotalCount = 1;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    /* JADX INFO: compiled from: SendFlowerDialog.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J<\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/SendFlowerDialog$Companion;", "", "()V", "ARG_BIZ_ID", "", "ARG_BIZ_TYPE", "ARG_HAVANA_ID", "FAIL_SERV_IM_LIMIT", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/SendFlowerDialog;", "bizType", "bizId", "havanaId", "listener", "Lkotlin/Function2;", "", "", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SendFlowerDialog newInstance$default(Companion companion, String str, String str2, String str3, Function2 function2, int i, Object obj) {
            if ((i & 8) != 0) {
                function2 = null;
            }
            return companion.newInstance(str, str2, str3, function2);
        }

        @NotNull
        public final SendFlowerDialog newInstance(@NotNull String bizType, @NotNull String bizId, @NotNull String havanaId, @Nullable Function2<? super Boolean, ? super Integer, Unit> listener) {
            Intrinsics.checkNotNullParameter(bizType, "bizType");
            Intrinsics.checkNotNullParameter(bizId, "bizId");
            Intrinsics.checkNotNullParameter(havanaId, "havanaId");
            SendFlowerDialog sendFlowerDialog = new SendFlowerDialog();
            Bundle bundle = new Bundle();
            bundle.putString(DXFileDataBaseEntry.Columns.BIZ_TYPE, bizType);
            bundle.putString("biz_id", bizId);
            bundle.putString("havana_id", havanaId);
            sendFlowerDialog.setArguments(bundle);
            sendFlowerDialog.setListener(listener);
            return sendFlowerDialog;
        }
    }

    @Nullable
    public final Function2<Boolean, Integer, Unit> getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable Function2<? super Boolean, ? super Integer, Unit> function2) {
        this.listener = function2;
    }

    public final ISendFlowerProvider getProvider() {
        return (ISendFlowerProvider) this.provider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IMessageProvider getMessageProvider() {
        return (IMessageProvider) this.messageProvider.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_give_flower;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(DXFileDataBaseEntry.Columns.BIZ_TYPE);
            String str = "";
            if (string == null) {
                string = "";
            } else {
                Intrinsics.checkNotNull(string);
            }
            this.bizType = string;
            String string2 = arguments.getString("biz_id");
            if (string2 == null) {
                string2 = "";
            } else {
                Intrinsics.checkNotNull(string2);
            }
            this.bizId = string2;
            String string3 = arguments.getString("havana_id");
            if (string3 != null) {
                Intrinsics.checkNotNull(string3);
                str = string3;
            }
            this.havanaId = str;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.fl_minus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.flMinus = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.fl_plus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.flPlus = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.et_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.etFlower = (EditText) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.cl_send_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clSendFlower = (ConstraintLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.cl_record);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.clRecord = (ConstraintLayout) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.tv_flower_own_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvFlowerOwnCount = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R$id.iv_minus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivMinus = (ImageView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R$id.iv_plus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivPlus = (ImageView) viewFindViewById9;
        getFlowerCount();
        initListener(view);
    }

    public final void getFlowerCount() {
        ISendFlowerProvider provider = getProvider();
        this.flowerTotalCount = provider != null ? provider.getFlowerCount() : 0;
        TextView textView = this.tvFlowerOwnCount;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFlowerOwnCount");
            textView = null;
        }
        textView.setText(String.valueOf(this.flowerTotalCount));
        updateFlowerCountView();
    }

    private final void initListener(final View view) {
        ViewTreeObserver viewTreeObserver;
        ImageView imageView = this.ivClose;
        EditText editText = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog.initListener.1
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
                SendFlowerDialog.this.dismiss();
            }
        });
        FrameLayout frameLayout = this.flMinus;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flMinus");
            frameLayout = null;
        }
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SendFlowerDialog.initListener$lambda$1(this.f$0, view2);
            }
        });
        FrameLayout frameLayout2 = this.flPlus;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flPlus");
            frameLayout2 = null;
        }
        frameLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SendFlowerDialog.initListener$lambda$2(this.f$0, view2);
            }
        });
        ConstraintLayout constraintLayout = this.clSendFlower;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSendFlower");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog.initListener.4
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$initListener$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: SendFlowerDialog.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.dialog.SendFlowerDialog$initListener$4$1", m86453f = "SendFlowerDialog.kt", m86454i = {}, m86455l = {150}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ SendFlowerDialog this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(SendFlowerDialog sendFlowerDialog, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = sendFlowerDialog;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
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
                    String str;
                    String str2;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.showLoading();
                        ISendFlowerProvider provider = this.this$0.getProvider();
                        if (provider != null) {
                            String str3 = this.this$0.bizType;
                            if (str3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bizType");
                                str = null;
                            } else {
                                str = str3;
                            }
                            String str4 = this.this$0.bizId;
                            if (str4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bizId");
                                str2 = null;
                            } else {
                                str2 = str4;
                            }
                            int i2 = this.this$0.flowerCount;
                            final SendFlowerDialog sendFlowerDialog = this.this$0;
                            Function3<Boolean, Integer, String, Unit> function3 = new Function3<Boolean, Integer, String, Unit>() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog.initListener.4.1.1
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, String str5) {
                                    invoke(bool.booleanValue(), num.intValue(), str5);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(boolean z, int i3, @Nullable String str5) {
                                    sendFlowerDialog.hideLoading();
                                    if (z) {
                                        sendFlowerDialog.showFullScreenOverlay(i3);
                                        ToastUtils.showToast(Resource.getString(R$string.send_flower_success), 80);
                                        sendFlowerDialog.dismiss();
                                    } else {
                                        String str6 = sendFlowerDialog.bizType;
                                        if (str6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("bizType");
                                            str6 = null;
                                        }
                                        if (Intrinsics.areEqual(str6, FlowerBizType.DZ_CHAT.getType()) && Intrinsics.areEqual(str5, "FAIL_SERV_SRC_USER_IM_LIMIT_CANNOT_GIVE_POINT")) {
                                            sendFlowerDialog.dismiss();
                                            sendFlowerDialog.checkAuthentication();
                                        }
                                    }
                                    Function2<Boolean, Integer, Unit> listener = sendFlowerDialog.getListener();
                                    if (listener != null) {
                                        listener.mo86887invoke(Boolean.valueOf(z), Integer.valueOf(i3));
                                    }
                                }
                            };
                            this.label = 1;
                            if (provider.sendFlowers(str, str2, i2, function3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FragmentActivity activity = SendFlowerDialog.this.getActivity();
                if (activity != null) {
                    CoroutineExtensionsKt.launch$default(activity, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(SendFlowerDialog.this, null), 2, (Object) null);
                }
            }
        });
        ConstraintLayout constraintLayout2 = this.clRecord;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRecord");
            constraintLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog.initListener.5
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
                RouterExtensionsKt.openWebViewUrl(SendFlowerDialog.this, LocalUrlConfig.INSTANCE.getSEND_FLOWER_RECORD_URL());
            }
        });
        EditText editText2 = this.etFlower;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFlower");
        } else {
            editText = editText2;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog.initListener.6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                SendFlowerDialog sendFlowerDialog = SendFlowerDialog.this;
                EditText editText3 = sendFlowerDialog.etFlower;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                    editText3 = null;
                }
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(editText3.getText().toString());
                sendFlowerDialog.flowerCount = intOrNull != null ? intOrNull.intValue() : 0;
                SendFlowerDialog.this.updateFlowerCountView();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                Integer intOrNull;
                if (s != null) {
                    SendFlowerDialog sendFlowerDialog = SendFlowerDialog.this;
                    if (s.length() <= 0 || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(s.toString())) == null) {
                        return;
                    }
                    int iIntValue = intOrNull.intValue();
                    EditText editText3 = null;
                    if (iIntValue > sendFlowerDialog.flowerTotalCount) {
                        EditText editText4 = sendFlowerDialog.etFlower;
                        if (editText4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                            editText4 = null;
                        }
                        editText4.setText(String.valueOf(sendFlowerDialog.flowerTotalCount));
                        EditText editText5 = sendFlowerDialog.etFlower;
                        if (editText5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                            editText5 = null;
                        }
                        editText5.setSelection(String.valueOf(sendFlowerDialog.flowerTotalCount).length());
                    }
                    if (iIntValue < 1) {
                        EditText editText6 = sendFlowerDialog.etFlower;
                        if (editText6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                            editText6 = null;
                        }
                        editText6.setText("1");
                        EditText editText7 = sendFlowerDialog.etFlower;
                        if (editText7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                        } else {
                            editText3 = editText7;
                        }
                        editText3.setSelection(1);
                    }
                }
            }
        });
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$$ExternalSyntheticLambda3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SendFlowerDialog.initListener$lambda$4(view, this);
            }
        };
        this.globalLayoutListener = onGlobalLayoutListener;
        View rootView = view.getRootView();
        if (rootView == null || (viewTreeObserver = rootView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static final void initListener$lambda$1(SendFlowerDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = this$0.flowerCount;
        if (i > 1) {
            this$0.flowerCount = i - 1;
            EditText editText = this$0.etFlower;
            ImageView imageView = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                editText = null;
            }
            editText.setText(String.valueOf(this$0.flowerCount));
            ImageView imageView2 = this$0.ivPlus;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlus");
            } else {
                imageView = imageView2;
            }
            imageView.setImageDrawable(Resource.INSTANCE.getDrawable(R$drawable.ic_flower_plus));
        }
    }

    public static final void initListener$lambda$2(SendFlowerDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = this$0.flowerCount;
        if (i < this$0.flowerTotalCount) {
            this$0.flowerCount = i + 1;
            EditText editText = this$0.etFlower;
            ImageView imageView = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                editText = null;
            }
            editText.setText(String.valueOf(this$0.flowerCount));
            ImageView imageView2 = this$0.ivMinus;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMinus");
            } else {
                imageView = imageView2;
            }
            imageView.setImageDrawable(Resource.INSTANCE.getDrawable(R$drawable.ic_flower_minus));
        }
    }

    public static final void initListener$lambda$4(View view, SendFlowerDialog this$0) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Rect rect = new Rect();
        view.getRootView().getWindowVisibleDisplayFrame(rect);
        EditText editText = null;
        if (view.getRootView().getHeight() - rect.height() < 200) {
            EditText editText2 = this$0.etFlower;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                editText2 = null;
            }
            String string = editText2.getText().toString();
            if (string.length() == 0 || StringsKt__StringNumberConversionsKt.toIntOrNull(string) == null) {
                EditText editText3 = this$0.etFlower;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                    editText3 = null;
                }
                editText3.setText("1");
                EditText editText4 = this$0.etFlower;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etFlower");
                    editText4 = null;
                }
                editText4.setSelection(1);
            }
            EditText editText5 = this$0.etFlower;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etFlower");
            } else {
                editText = editText5;
            }
            editText.clearFocus();
            return;
        }
        EditText editText6 = this$0.etFlower;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFlower");
        } else {
            editText = editText6;
        }
        editText.requestFocus();
    }

    public final void updateFlowerCountView() {
        int i = this.flowerTotalCount;
        ImageView imageView = null;
        if (i == 1) {
            ImageView imageView2 = this.ivPlus;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlus");
                imageView2 = null;
            }
            Resource resource = Resource.INSTANCE;
            imageView2.setImageDrawable(resource.getDrawable(R$drawable.ic_flower_plus_gray));
            ImageView imageView3 = this.ivMinus;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMinus");
            } else {
                imageView = imageView3;
            }
            imageView.setImageDrawable(resource.getDrawable(R$drawable.ic_flower_minus_gray));
            return;
        }
        int i2 = this.flowerCount;
        if (i2 == 1) {
            ImageView imageView4 = this.ivMinus;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMinus");
                imageView4 = null;
            }
            Resource resource2 = Resource.INSTANCE;
            imageView4.setImageDrawable(resource2.getDrawable(R$drawable.ic_flower_minus_gray));
            ImageView imageView5 = this.ivPlus;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlus");
            } else {
                imageView = imageView5;
            }
            imageView.setImageDrawable(resource2.getDrawable(R$drawable.ic_flower_plus));
            return;
        }
        if (i2 == i) {
            ImageView imageView6 = this.ivPlus;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlus");
                imageView6 = null;
            }
            Resource resource3 = Resource.INSTANCE;
            imageView6.setImageDrawable(resource3.getDrawable(R$drawable.ic_flower_plus_gray));
            ImageView imageView7 = this.ivMinus;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMinus");
            } else {
                imageView = imageView7;
            }
            imageView.setImageDrawable(resource3.getDrawable(R$drawable.ic_flower_minus));
            return;
        }
        ImageView imageView8 = this.ivPlus;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlus");
            imageView8 = null;
        }
        Resource resource4 = Resource.INSTANCE;
        imageView8.setImageDrawable(resource4.getDrawable(R$drawable.ic_flower_plus));
        ImageView imageView9 = this.ivMinus;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMinus");
        } else {
            imageView = imageView9;
        }
        imageView.setImageDrawable(resource4.getDrawable(R$drawable.ic_flower_minus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoading() {
        View viewFindViewById;
        Context context = getContext();
        if (context == null || this.loadingLayout != null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(0);
        FlowerLoadingView flowerLoadingView = new FlowerLoadingView(context);
        flowerLoadingView.setLoadingViewBackground(0);
        FlowerLoadingView.setLoadingStyle$default(flowerLoadingView, false, 1, null);
        frameLayout.addView(flowerLoadingView);
        this.loadingLayout = frameLayout;
        PopupWindow popupWindow = new PopupWindow((View) this.loadingLayout, -1, -1, true);
        popupWindow.setBackgroundDrawable(Resource.INSTANCE.getDrawable(R.color.transparent));
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(C11711R.id.design_bottom_sheet)) != null) {
            Intrinsics.checkNotNull(viewFindViewById);
            popupWindow.showAtLocation(viewFindViewById, 17, 0, 0);
        }
        this.popupWindow = popupWindow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoading() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.loadingLayout = null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$showFullScreenOverlay$1 */
    /* JADX INFO: compiled from: SendFlowerDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.dialog.SendFlowerDialog$showFullScreenOverlay$1", m86453f = "SendFlowerDialog.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nSendFlowerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendFlowerDialog.kt\ncom/tmall/campus/ui/widget/dialog/SendFlowerDialog$showFullScreenOverlay$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
    public static final class C229581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $count;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229581(int i, Continuation<? super C229581> continuation) {
            super(2, continuation);
            this.$count = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SendFlowerDialog.this.new C229581(this.$count, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws UnsupportedEncodingException {
            FragmentManager supportFragmentManager;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DecryptUtil decryptUtil = DecryptUtil.INSTANCE;
                String str = SendFlowerDialog.this.havanaId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("havanaId");
                    str = null;
                }
                String strDecryptUserId = decryptUtil.decryptUserId(str);
                if (strDecryptUserId == null) {
                    return Unit.INSTANCE;
                }
                FragmentActivity activity = SendFlowerDialog.this.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                    SendFlowerDialog sendFlowerDialog = SendFlowerDialog.this;
                    int i2 = this.$count;
                    IMessageProvider messageProvider = sendFlowerDialog.getMessageProvider();
                    if (messageProvider != null) {
                        this.label = 1;
                        obj = messageProvider.sendFlowerMessage(strDecryptUserId, supportFragmentManager, i2, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    public final void showFullScreenOverlay(int count) {
        Context context;
        WeakReference<Context> weakReference = this.contextRef;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new C229581(count, null), 3, (Object) null);
        if (this.sendFlowerLayout == null) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setBackgroundColor(0);
            Activity activity = context instanceof Activity ? (Activity) context : null;
            final ViewGroup viewGroup = activity != null ? (ViewGroup) activity.findViewById(R.id.content) : null;
            PAGPlayView pAGPlayView = new PAGPlayView(context);
            PAGPlayView.setPAGPath$default(pAGPlayView, "assets://pag/send_flower.pag", false, 2, null);
            pAGPlayView.setOnPAGPlayEndListener(new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$showFullScreenOverlay$2$view$1$1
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
                    ViewGroup viewGroup2 = viewGroup;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(this.sendFlowerLayout);
                    }
                }
            });
            frameLayout.addView(pAGPlayView);
            if (viewGroup != null) {
                viewGroup.addView(frameLayout);
            }
            this.sendFlowerLayout = frameLayout;
        }
    }

    public final void checkAuthentication() {
        FragmentManager supportFragmentManager;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        GuideAuthenticationBottomDialog.INSTANCE.newInstance(Resource.getString(R$string.guided_authentication_title)).show(supportFragmentManager, (String) null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        final View view = getView();
        if (view != null) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            view.post(new Runnable() { // from class: com.tmall.campus.ui.widget.dialog.SendFlowerDialog$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SendFlowerDialog.onStart$lambda$15$lambda$14(bottomSheetBehaviorFrom, view);
                }
            });
        }
    }

    public static final void onStart$lambda$15$lambda$14(BottomSheetBehavior behavior, View it) {
        Intrinsics.checkNotNullParameter(behavior, "$behavior");
        Intrinsics.checkNotNullParameter(it, "$it");
        behavior.setPeekHeight(it.getMeasuredHeight());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.contextRef = new WeakReference<>(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        View view;
        View rootView;
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.globalLayoutListener;
        if (onGlobalLayoutListener != null && (view = getView()) != null && (rootView = view.getRootView()) != null && (viewTreeObserver = rootView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        hideLoading();
    }
}
