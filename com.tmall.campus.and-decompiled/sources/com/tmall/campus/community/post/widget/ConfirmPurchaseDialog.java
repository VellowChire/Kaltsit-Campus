package com.tmall.campus.community.post.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.anythink.core.p212d.p214b.C5255e;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.api.CommunityApiService;
import com.tmall.campus.flower.FlowerRepository;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.bean.PurchasePostInfo;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.IMessageProvider;
import com.tmall.campus.user.biz.FlowerInfo;
import com.tmall.campus.user.biz.UserDataSpace;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.UUIDGenerator;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfirmPurchaseDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u001eH\u0002J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u001eH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/community/post/widget/ConfirmPurchaseDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "havanaId", "", "ivClose", "Landroid/widget/ImageView;", "messageProvider", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "getMessageProvider", "()Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "messageProvider$delegate", "Lkotlin/Lazy;", "onPurchaseSuccessListener", "Lkotlin/Function1;", "Lcom/tmall/campus/ui/bean/PurchasePostInfo;", "", "postId", C5255e.a.f18114h, "purchased", "title", "tvConfirmButton", "Landroid/widget/TextView;", "tvPrice", "tvPurchasedCount", "tvTitle", "canCancelableInSide", "", "canCancelableOutside", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "purchasePost", "sendFlowerMessage", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ConfirmPurchaseDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String havanaId;
    public ImageView ivClose;

    /* JADX INFO: renamed from: messageProvider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy messageProvider = LazyKt__LazyJVMKt.lazy(new Function0<IMessageProvider>() { // from class: com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$messageProvider$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IMessageProvider invoke() {
            return (IMessageProvider) DRouter.build(IMessageProvider.class).getService(new Object[0]);
        }
    });

    @Nullable
    public Function1<? super PurchasePostInfo, Unit> onPurchaseSuccessListener;

    @Nullable
    public String postId;

    @Nullable
    public String price;

    @Nullable
    public String purchased;

    @Nullable
    public String title;
    public TextView tvConfirmButton;
    public TextView tvPrice;
    public TextView tvPurchasedCount;
    public TextView tvTitle;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableOutside() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IMessageProvider getMessageProvider() {
        return (IMessageProvider) this.messageProvider.getValue();
    }

    /* JADX INFO: compiled from: ConfirmPurchaseDialog.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/post/widget/ConfirmPurchaseDialog$Companion;", "", "()V", "KEY_HAVANA_ID", "", "KEY_POST_ID", "KEY_PRICE", "KEY_PURCHASED_COUNT", "KEY_TITLE", "newInstance", "Lcom/tmall/campus/community/post/widget/ConfirmPurchaseDialog;", "havanaId", "postId", "title", "purchasedCount", C5255e.a.f18114h, "onPurchaseSuccessListener", "Lkotlin/Function1;", "Lcom/tmall/campus/ui/bean/PurchasePostInfo;", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ConfirmPurchaseDialog newInstance(@NotNull String havanaId, @NotNull String postId, @NotNull String title, @NotNull String purchasedCount, @NotNull String price, @Nullable Function1<? super PurchasePostInfo, Unit> onPurchaseSuccessListener) {
            Intrinsics.checkNotNullParameter(havanaId, "havanaId");
            Intrinsics.checkNotNullParameter(postId, "postId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(purchasedCount, "purchasedCount");
            Intrinsics.checkNotNullParameter(price, "price");
            ConfirmPurchaseDialog confirmPurchaseDialog = new ConfirmPurchaseDialog();
            Bundle bundle = new Bundle();
            bundle.putString("havanaId", havanaId);
            bundle.putString("postId", postId);
            bundle.putString("title", title);
            bundle.putString("purchasedCount", purchasedCount);
            bundle.putString(C5255e.a.f18114h, price);
            confirmPurchaseDialog.setArguments(bundle);
            confirmPurchaseDialog.onPurchaseSuccessListener = onPurchaseSuccessListener;
            return confirmPurchaseDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_confirm_purchase;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.havanaId = arguments.getString("havanaId", "");
            this.postId = arguments.getString("postId", "");
            this.title = arguments.getString("title", "");
            this.purchased = arguments.getString("purchasedCount", "");
            this.price = arguments.getString(C5255e.a.f18114h, "");
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.tv_purchased_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvPurchasedCount = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.tv_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvPrice = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.tv_confirm_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvConfirmButton = (TextView) viewFindViewById5;
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        ExpressionManagerKt.setExpressionText(textView, this.title);
        TextView textView2 = this.tvPurchasedCount;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPurchasedCount");
            textView2 = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R$string.people_unlocked);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.purchased}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView2.setText(str);
        TextView textView3 = this.tvPrice;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
            textView3 = null;
        }
        textView3.setText(this.price);
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.widget.ConfirmPurchaseDialog.initView.1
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
                ConfirmPurchaseDialog.this.dismiss();
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CoroutineExtensionsKt.launch$default(activity, Dispatchers.getMain(), (CoroutineStart) null, new C218772(null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$initView$2 */
    /* JADX INFO: compiled from: ConfirmPurchaseDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$initView$2", m86453f = "ConfirmPurchaseDialog.kt", m86454i = {}, m86455l = {106}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C218772(Continuation<? super C218772> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ConfirmPurchaseDialog.this.new C218772(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Integer intOrNull;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            TextView textView = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowerRepository flowerRepository = FlowerRepository.INSTANCE;
                this.label = 1;
                if (FlowerRepository.getLatestFlowers$default(flowerRepository, null, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FlowerInfo value = FlowerRepository.INSTANCE.getFlowerInfo().getValue();
            final int iIntValue = 0;
            int amount = value != null ? value.getAmount() : 0;
            String str = ConfirmPurchaseDialog.this.price;
            if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            }
            if (amount >= iIntValue) {
                TextView textView2 = ConfirmPurchaseDialog.this.tvConfirmButton;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvConfirmButton");
                    textView2 = null;
                }
                textView2.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_purchase_button_enable));
                TextView textView3 = ConfirmPurchaseDialog.this.tvConfirmButton;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvConfirmButton");
                } else {
                    textView = textView3;
                }
                final ConfirmPurchaseDialog confirmPurchaseDialog = ConfirmPurchaseDialog.this;
                ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.widget.ConfirmPurchaseDialog.initView.2.1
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
                        String str2 = confirmPurchaseDialog.postId;
                        if (str2 != null) {
                            confirmPurchaseDialog.purchasePost(str2, iIntValue);
                        }
                    }
                });
            } else {
                TextView textView4 = ConfirmPurchaseDialog.this.tvConfirmButton;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvConfirmButton");
                    textView4 = null;
                }
                textView4.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_purchase_button_disable));
                TextView textView5 = ConfirmPurchaseDialog.this.tvConfirmButton;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvConfirmButton");
                } else {
                    textView = textView5;
                }
                ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.widget.ConfirmPurchaseDialog.initView.2.2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ToastUtils.showToast$default(Resource.getString(R$string.insufficient_flower_tip), 0, 2, null);
                    }
                });
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$purchasePost$1 */
    /* JADX INFO: compiled from: ConfirmPurchaseDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$purchasePost$1", m86453f = "ConfirmPurchaseDialog.kt", m86454i = {2}, m86455l = {131, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE}, m86456m = "invokeSuspend", m86457n = {"result"}, m86458s = {"L$0"})
    @SourceDebugExtension({"SMAP\nConfirmPurchaseDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmPurchaseDialog.kt\ncom/tmall/campus/community/post/widget/ConfirmPurchaseDialog$purchasePost$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
    public static final class C218781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $postId;
        final /* synthetic */ int $price;
        Object L$0;
        int label;
        final /* synthetic */ ConfirmPurchaseDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218781(String str, ConfirmPurchaseDialog confirmPurchaseDialog, int i, Continuation<? super C218781> continuation) {
            super(2, continuation);
            this.$postId = str;
            this.this$0 = confirmPurchaseDialog;
            this.$price = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218781(this.$postId, this.this$0, this.$price, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0066 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:8:0x0017, B:42:0x00a6, B:44:0x00ae, B:46:0x00b6, B:47:0x00b9, B:14:0x0027, B:26:0x0060, B:29:0x0066, B:31:0x006c, B:33:0x0074, B:34:0x007b, B:36:0x0089, B:38:0x008f, B:49:0x00ca, B:51:0x00d0, B:52:0x00d3, B:15:0x002b, B:21:0x003d, B:23:0x0057, B:18:0x0032), top: B:57:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00ca A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:8:0x0017, B:42:0x00a6, B:44:0x00ae, B:46:0x00b6, B:47:0x00b9, B:14:0x0027, B:26:0x0060, B:29:0x0066, B:31:0x006c, B:33:0x0074, B:34:0x007b, B:36:0x0089, B:38:0x008f, B:49:0x00ca, B:51:0x00d0, B:52:0x00d3, B:15:0x002b, B:21:0x003d, B:23:0x0057, B:18:0x0032), top: B:57:0x000b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            String message;
            BaseResponse baseResponse2;
            PurchasePostInfo purchasePostInfo;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
                this.label = 1;
                if (userDataSpace.setupFlowNotifies(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        baseResponse2 = (BaseResponse) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        purchasePostInfo = (PurchasePostInfo) baseResponse2.getData();
                        if (purchasePostInfo != null && (function1 = this.this$0.onPurchaseSuccessListener) != null) {
                            function1.invoke(purchasePostInfo);
                        }
                        ToastUtils.showToast$default(Resource.getString(R$string.purchase_success_tip), 0, 2, null);
                        this.this$0.dismiss();
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    baseResponse = (BaseResponse) obj;
                    if (baseResponse == null && baseResponse.getIsSuccessful()) {
                        String str = this.this$0.havanaId;
                        if (str != null) {
                            this.this$0.sendFlowerMessage(str, this.$price);
                        }
                        FlowerInfo value = UserDataSpace.INSTANCE.getCurrentFlowerInfo().getValue();
                        int amount = value != null ? value.getAmount() : 0;
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(amount, this.$price, null);
                        this.L$0 = baseResponse;
                        this.label = 3;
                        if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        baseResponse2 = baseResponse;
                        purchasePostInfo = (PurchasePostInfo) baseResponse2.getData();
                        if (purchasePostInfo != null) {
                            function1.invoke(purchasePostInfo);
                        }
                        ToastUtils.showToast$default(Resource.getString(R$string.purchase_success_tip), 0, 2, null);
                        this.this$0.dismiss();
                        return Unit.INSTANCE;
                    }
                    if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                        ToastUtils.showToast$default(message, 0, 2, null);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            APICall<PurchasePostInfo> aPICallPurchasePost = ((CommunityApiService) APICenter.get().create(CommunityApiService.class)).purchasePost(this.$postId, UUIDGenerator.INSTANCE.newOne());
            if (aPICallPurchasePost != null) {
                this.label = 2;
                obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallPurchasePost, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                baseResponse = (BaseResponse) obj;
                if (baseResponse == null) {
                }
                if (baseResponse != null) {
                    ToastUtils.showToast$default(message, 0, 2, null);
                }
                return Unit.INSTANCE;
            }
            baseResponse = null;
            if (baseResponse == null) {
            }
            if (baseResponse != null) {
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$purchasePost$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: ConfirmPurchaseDialog.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$purchasePost$1$3", m86453f = "ConfirmPurchaseDialog.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $currFlowers;
            final /* synthetic */ int $price;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(int i, int i2, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$currFlowers = i;
                this.$price = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.$currFlowers, this.$price, continuation);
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
                int i = this.$currFlowers;
                int i2 = this.$price;
                if (i - i2 > 0) {
                    FlowerInfo flowerInfo = new FlowerInfo(i - i2);
                    UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
                    userDataSpace.getCurrentFlowerInfo().setValue(flowerInfo);
                    userDataSpace.updateFlowerStorage(flowerInfo);
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void purchasePost(String postId, int price) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CoroutineExtensionsKt.launch$default(activity, Dispatchers.getMain(), (CoroutineStart) null, new C218781(postId, this, price, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$sendFlowerMessage$1 */
    /* JADX INFO: compiled from: ConfirmPurchaseDialog.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.widget.ConfirmPurchaseDialog$sendFlowerMessage$1", m86453f = "ConfirmPurchaseDialog.kt", m86454i = {}, m86455l = {163}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nConfirmPurchaseDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmPurchaseDialog.kt\ncom/tmall/campus/community/post/widget/ConfirmPurchaseDialog$sendFlowerMessage$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
    public static final class C218791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $havanaId;
        final /* synthetic */ int $price;
        int label;
        final /* synthetic */ ConfirmPurchaseDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218791(String str, ConfirmPurchaseDialog confirmPurchaseDialog, int i, Continuation<? super C218791> continuation) {
            super(2, continuation);
            this.$havanaId = str;
            this.this$0 = confirmPurchaseDialog;
            this.$price = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218791(this.$havanaId, this.this$0, this.$price, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws UnsupportedEncodingException {
            FragmentManager supportFragmentManager;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strDecryptUserId = DecryptUtil.INSTANCE.decryptUserId(this.$havanaId);
                if (strDecryptUserId == null) {
                    return Unit.INSTANCE;
                }
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                    ConfirmPurchaseDialog confirmPurchaseDialog = this.this$0;
                    int i2 = this.$price;
                    IMessageProvider messageProvider = confirmPurchaseDialog.getMessageProvider();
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

    public final void sendFlowerMessage(String havanaId, int price) {
        Context context = getContext();
        if (context != null) {
            CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new C218791(havanaId, this, price, null), 3, (Object) null);
        }
    }
}
