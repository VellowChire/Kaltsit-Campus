package com.tmall.campus.home.store.retail.paidmember;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OpenGuideModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\u0012\u001a\u00020\u0010H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/paidmember/OpenGuideModule;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StoreInfo;", "tvOperation", "Landroid/widget/TextView;", "initView", "", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nOpenGuideModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenGuideModule.kt\ncom/tmall/campus/home/store/retail/paidmember/OpenGuideModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
public final class OpenGuideModule extends ConstraintLayout {

    @Nullable
    public StoreOperateResourceCode.StoreInfo data;
    public TextView tvOperation;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenGuideModule(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenGuideModule(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenGuideModule(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    public final void setData(@NotNull StoreOperateResourceCode.StoreInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        updateView();
    }

    private final void initView(Context context) {
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.module_open_member_guide, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_operation);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvOperation = (TextView) viewFindViewById;
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.paidmember.OpenGuideModule$initView$1$1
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
                String jumpUrl;
                StoreOperateResourceCode.StoreInfo storeInfo = this.this$0.data;
                if (storeInfo == null || (jumpUrl = storeInfo.getJumpUrl()) == null) {
                    return;
                }
                View view = viewInflate;
                Logger.INSTANCE.viewClick("Page_Home", BlockEnum.STOREMODULE_PAID_MEMBER_ENTRANCE.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, jumpUrl));
                Intrinsics.checkNotNull(view);
                NavigatorHelperKt.openUrl(view, jumpUrl);
            }
        });
    }

    private final void updateView() {
        String paidMemberDesc;
        StoreOperateResourceCode.StoreInfo storeInfo = this.data;
        if (storeInfo == null || (paidMemberDesc = storeInfo.getPaidMemberDesc()) == null) {
            return;
        }
        TextView textView = this.tvOperation;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOperation");
            textView = null;
        }
        textView.setText(paidMemberDesc);
    }
}
