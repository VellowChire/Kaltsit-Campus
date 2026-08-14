package com.tmall.campus.community.topic.detail;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.flower.FlowerRepository;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.biz.FlowerInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExchangeVoteDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0018H\u0002J\b\u0010&\u001a\u00020\u0004H\u0016J\b\u0010'\u001a\u00020\u0018H\u0016J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\u0018H\u0016J\u0006\u0010,\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/ExchangeVoteDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "boughtNum", "", "clInput", "Landroidx/constraintlayout/widget/ConstraintLayout;", "etVoteNum", "Landroid/widget/EditText;", "exchangeCount", "flAdd", "Landroid/widget/FrameLayout;", "flClose", "flMinus", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "initialExchangeCount", "ivAdd", "Landroid/widget/ImageView;", "ivMinus", "llButton", "Landroid/widget/LinearLayout;", "onExchangeClick", "Lkotlin/Function1;", "", "getOnExchangeClick", "()Lkotlin/jvm/functions/Function1;", "setOnExchangeClick", "(Lkotlin/jvm/functions/Function1;)V", "purchaseLimit", "totalFlowerNum", "tvButtonContent", "Landroid/widget/TextView;", "tvButtonTip", "tvRemainFlower", "canCancelableOutside", "", "enableButton", "getDialogLayoutId", WeexContainerFragment.KEY_INIT_DATA, "initView", "view", "Landroid/view/View;", "onStart", "updateVoteCountView", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nExchangeVoteDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExchangeVoteDialog.kt\ncom/tmall/campus/community/topic/detail/ExchangeVoteDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
public final class ExchangeVoteDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public int boughtNum;
    public ConstraintLayout clInput;
    public EditText etVoteNum;
    public FrameLayout flAdd;
    public FrameLayout flClose;
    public FrameLayout flMinus;

    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public ImageView ivAdd;
    public ImageView ivMinus;
    public LinearLayout llButton;

    @Nullable
    public Function1<? super Integer, Unit> onExchangeClick;
    public int purchaseLimit;
    public TextView tvButtonContent;
    public TextView tvButtonTip;
    public TextView tvRemainFlower;
    public int totalFlowerNum = 1;
    public int exchangeCount = 1;
    public int initialExchangeCount = 1;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableOutside() {
        return true;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnExchangeClick() {
        return this.onExchangeClick;
    }

    public final void setOnExchangeClick(@Nullable Function1<? super Integer, Unit> function1) {
        this.onExchangeClick = function1;
    }

    /* JADX INFO: compiled from: ExchangeVoteDialog.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/ExchangeVoteDialog$Companion;", "", "()V", "KEY_BOUGHT_NUM", "", "KEY_LIMIT", "newInstance", "Lcom/tmall/campus/community/topic/detail/ExchangeVoteDialog;", "purchaseLimit", "", "boughtNum", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tmall/campus/community/topic/detail/ExchangeVoteDialog;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Nullable
        public final ExchangeVoteDialog newInstance(@Nullable Integer purchaseLimit, @Nullable Integer boughtNum) {
            if (purchaseLimit == null || boughtNum == null) {
                return null;
            }
            ExchangeVoteDialog exchangeVoteDialog = new ExchangeVoteDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("purchase_limit", purchaseLimit.intValue());
            bundle.putInt("bought_num", boughtNum.intValue());
            exchangeVoteDialog.setArguments(bundle);
            return exchangeVoteDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.purchaseLimit = arguments.getInt("purchase_limit", 0);
            this.boughtNum = arguments.getInt("bought_num", 0);
        }
        FlowerInfo value = FlowerRepository.INSTANCE.getFlowerInfo().getValue();
        int amount = value != null ? value.getAmount() : 0;
        this.totalFlowerNum = amount;
        int i = this.purchaseLimit;
        if (i > 0) {
            amount = Math.min(i - this.boughtNum, amount);
        }
        this.initialExchangeCount = amount;
        if (amount < 1) {
            dismiss();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull final View view) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.cl_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clInput = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.fl_minus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.flMinus = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.fl_add);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.flAdd = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.et_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.etVoteNum = (EditText) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.ll_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.llButton = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.tv_button_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvButtonContent = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.tv_button_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvButtonTip = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R$id.tv_remain_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvRemainFlower = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R$id.iv_minus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivMinus = (ImageView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R$id.iv_add);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ivAdd = (ImageView) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(R$id.fl_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.flClose = (FrameLayout) viewFindViewById11;
        TextView textView = this.tvRemainFlower;
        EditText editText = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRemainFlower");
            textView = null;
        }
        textView.setText(String.valueOf(this.totalFlowerNum));
        TextView textView2 = this.tvButtonContent;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonContent");
            textView2 = null;
        }
        textView2.setText(Resource.getString(R$string.exchange_count_now, String.valueOf(this.exchangeCount)));
        int i = this.initialExchangeCount - this.exchangeCount;
        if (i >= 0) {
            TextView textView3 = this.tvButtonTip;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButtonTip");
                textView3 = null;
            }
            textView3.setText(Resource.getString(R$string.exchange_remain_count, String.valueOf(i)));
        }
        updateVoteCountView();
        enableButton();
        FrameLayout frameLayout = this.flAdd;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAdd");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.ExchangeVoteDialog$initView$1$1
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
                if (this.this$0.exchangeCount < this.this$0.initialExchangeCount) {
                    this.this$0.exchangeCount++;
                    EditText editText2 = this.this$0.etVoteNum;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                        editText2 = null;
                    }
                    editText2.setText(String.valueOf(this.this$0.exchangeCount));
                }
            }
        });
        FrameLayout frameLayout2 = this.flMinus;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flMinus");
            frameLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.ExchangeVoteDialog$initView$1$2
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
                if (this.this$0.exchangeCount > 1) {
                    ExchangeVoteDialog exchangeVoteDialog = this.this$0;
                    exchangeVoteDialog.exchangeCount--;
                    EditText editText2 = this.this$0.etVoteNum;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                        editText2 = null;
                    }
                    editText2.setText(String.valueOf(this.this$0.exchangeCount));
                }
            }
        });
        ConstraintLayout constraintLayout = this.clInput;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clInput");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.ExchangeVoteDialog$initView$1$3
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
                EditText editText2 = this.this$0.etVoteNum;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                    editText2 = null;
                }
                editText2.requestFocus();
            }
        });
        LinearLayout linearLayout = this.llButton;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llButton");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.ExchangeVoteDialog$initView$1$4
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
                Function1<Integer, Unit> onExchangeClick = this.this$0.getOnExchangeClick();
                if (onExchangeClick != null) {
                    EditText editText2 = this.this$0.etVoteNum;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                        editText2 = null;
                    }
                    onExchangeClick.invoke(Integer.valueOf(Integer.parseInt(editText2.getText().toString())));
                }
                this.this$0.dismiss();
            }
        });
        FrameLayout frameLayout3 = this.flClose;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flClose");
            frameLayout3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout3, new Function0<Unit>() { // from class: com.tmall.campus.community.topic.detail.ExchangeVoteDialog$initView$1$5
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
                this.this$0.dismiss();
            }
        });
        EditText editText2 = this.etVoteNum;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
        } else {
            editText = editText2;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.topic.detail.ExchangeVoteDialog$initView$1$6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                ExchangeVoteDialog exchangeVoteDialog = this.this$0;
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(s));
                exchangeVoteDialog.exchangeCount = intOrNull != null ? intOrNull.intValue() : 0;
                this.this$0.updateVoteCountView();
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                TextView textView4 = null;
                if (s != null) {
                    ExchangeVoteDialog exchangeVoteDialog = this.this$0;
                    if (s.length() > 0) {
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(s.toString());
                        if (intOrNull == null) {
                            return;
                        }
                        int iIntValue = intOrNull.intValue();
                        if (iIntValue > exchangeVoteDialog.initialExchangeCount) {
                            EditText editText3 = exchangeVoteDialog.etVoteNum;
                            if (editText3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                                editText3 = null;
                            }
                            editText3.setText(String.valueOf(exchangeVoteDialog.initialExchangeCount));
                            EditText editText4 = exchangeVoteDialog.etVoteNum;
                            if (editText4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                                editText4 = null;
                            }
                            editText4.setSelection(String.valueOf(exchangeVoteDialog.initialExchangeCount).length());
                        }
                        if (iIntValue < 1) {
                            EditText editText5 = exchangeVoteDialog.etVoteNum;
                            if (editText5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                                editText5 = null;
                            }
                            editText5.setText("1");
                            EditText editText6 = exchangeVoteDialog.etVoteNum;
                            if (editText6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                                editText6 = null;
                            }
                            editText6.setSelection(1);
                        }
                    }
                }
                TextView textView5 = this.this$0.tvButtonContent;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvButtonContent");
                    textView5 = null;
                }
                int i2 = R$string.exchange_count_now;
                EditText editText7 = this.this$0.etVoteNum;
                if (editText7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                    editText7 = null;
                }
                textView5.setText(Resource.getString(i2, editText7.getText().toString()));
                int i3 = this.this$0.initialExchangeCount - this.this$0.exchangeCount;
                if (i3 >= 0) {
                    TextView textView6 = this.this$0.tvButtonTip;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvButtonTip");
                    } else {
                        textView4 = textView6;
                    }
                    textView4.setText(Resource.getString(R$string.exchange_remain_count, String.valueOf(i3)));
                }
                this.this$0.enableButton();
            }
        });
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.community.topic.detail.ExchangeVoteDialog$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ExchangeVoteDialog.initView$lambda$4$lambda$2(view, this);
            }
        };
        this.globalLayoutListener = onGlobalLayoutListener;
        View rootView = view.getRootView();
        if (rootView == null || (viewTreeObserver = rootView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static final void initView$lambda$4$lambda$2(View view, ExchangeVoteDialog this$0) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Rect rect = new Rect();
        view.getRootView().getWindowVisibleDisplayFrame(rect);
        EditText editText = null;
        if (view.getRootView().getHeight() - rect.height() < 200) {
            EditText editText2 = this$0.etVoteNum;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                editText2 = null;
            }
            String string = editText2.getText().toString();
            if (string.length() == 0 || StringsKt__StringNumberConversionsKt.toIntOrNull(string) == null) {
                EditText editText3 = this$0.etVoteNum;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                    editText3 = null;
                }
                editText3.setText("1");
                EditText editText4 = this$0.etVoteNum;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
                    editText4 = null;
                }
                editText4.setSelection(1);
            }
            EditText editText5 = this$0.etVoteNum;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
            } else {
                editText = editText5;
            }
            editText.clearFocus();
            return;
        }
        EditText editText6 = this$0.etVoteNum;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etVoteNum");
        } else {
            editText = editText6;
        }
        editText.requestFocus();
    }

    public final void updateVoteCountView() {
        int i = this.initialExchangeCount;
        ImageView imageView = null;
        if (i == 1) {
            ImageView imageView2 = this.ivAdd;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAdd");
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
        int i2 = this.exchangeCount;
        if (i2 == 1) {
            ImageView imageView4 = this.ivMinus;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMinus");
                imageView4 = null;
            }
            Resource resource2 = Resource.INSTANCE;
            imageView4.setImageDrawable(resource2.getDrawable(R$drawable.ic_flower_minus_gray));
            ImageView imageView5 = this.ivAdd;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAdd");
            } else {
                imageView = imageView5;
            }
            imageView.setImageDrawable(resource2.getDrawable(R$drawable.ic_flower_plus));
            return;
        }
        if (i2 == i) {
            ImageView imageView6 = this.ivAdd;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAdd");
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
        ImageView imageView8 = this.ivAdd;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAdd");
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        final View view = getView();
        if (view != null) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            view.post(new Runnable() { // from class: com.tmall.campus.community.topic.detail.ExchangeVoteDialog$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ExchangeVoteDialog.onStart$lambda$6$lambda$5(bottomSheetBehaviorFrom, view);
                }
            });
        }
    }

    public static final void onStart$lambda$6$lambda$5(BottomSheetBehavior behavior, View it) {
        Intrinsics.checkNotNullParameter(behavior, "$behavior");
        Intrinsics.checkNotNullParameter(it, "$it");
        behavior.setPeekHeight(it.getMeasuredHeight());
    }

    public final void enableButton() {
        LinearLayout linearLayout = this.llButton;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llButton");
            linearLayout = null;
        }
        linearLayout.setEnabled(this.exchangeCount > 0);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_exchange_vote;
    }
}
