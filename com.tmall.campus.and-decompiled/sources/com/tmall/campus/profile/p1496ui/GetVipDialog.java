package com.tmall.campus.profile.p1496ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.anythink.core.common.p119f.C4590o;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.user.UserKVPreferences;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GetVipDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0002J\b\u0010\u0019\u001a\u00020\u000bH\u0002J\b\u0010\u001a\u001a\u00020\u000bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/GetVipDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "cardType", "", AdvertCacheDBModel.COLUMN_EXPIRE_TIME, "ivClose", "Landroid/widget/ImageView;", "ivVipBg", "onVipBgBottomClickListener", "Lkotlin/Function0;", "", "getOnVipBgBottomClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnVipBgBottomClickListener", "(Lkotlin/jvm/functions/Function0;)V", "tvExpireTime", "Landroid/widget/TextView;", "formatExpireDate", "rawTime", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "setupExpireTime", "setupVipBackground", "setupVipBgBottomClickArea", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nGetVipDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetVipDialog.kt\ncom/tmall/campus/profile/ui/GetVipDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
public final class GetVipDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String cardType;

    @Nullable
    public String expireTime;
    public ImageView ivClose;
    public ImageView ivVipBg;

    @Nullable
    public Function0<Unit> onVipBgBottomClickListener;
    public TextView tvExpireTime;

    @Nullable
    public final Function0<Unit> getOnVipBgBottomClickListener() {
        return this.onVipBgBottomClickListener;
    }

    public final void setOnVipBgBottomClickListener(@Nullable Function0<Unit> function0) {
        this.onVipBgBottomClickListener = function0;
    }

    /* JADX INFO: compiled from: GetVipDialog.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/GetVipDialog$Companion;", "", "()V", "KEY_CARD_TYPE", "", "KEY_EXPIRE_TIME", "getShownKey", "cardType", "newInstance", "Lcom/tmall/campus/profile/ui/GetVipDialog;", AdvertCacheDBModel.COLUMN_EXPIRE_TIME, "shouldShow", "", "expired", "(Ljava/lang/String;Ljava/lang/Boolean;)Z", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final String getShownKey(String cardType) {
            return "vip_welcome_dialog_shown_" + cardType;
        }

        public final boolean shouldShow(@Nullable String cardType, @Nullable Boolean expired) {
            if (cardType == null || StringsKt__StringsJVMKt.isBlank(cardType) || !Intrinsics.areEqual(expired, Boolean.FALSE)) {
                return false;
            }
            return !UserKVPreferences.INSTANCE.getBoolean(getShownKey(cardType), false);
        }

        @NotNull
        public final GetVipDialog newInstance(@NotNull String cardType, @Nullable String expireTime) {
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            UserKVPreferences.INSTANCE.putBoolean(getShownKey(cardType), true);
            GetVipDialog getVipDialog = new GetVipDialog();
            Bundle bundle = new Bundle();
            bundle.putString("card_type", cardType);
            bundle.putString(C4590o.a.f12154g, expireTime);
            getVipDialog.setArguments(bundle);
            return getVipDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_get_vip;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.cardType = arguments.getString("card_type");
            this.expireTime = arguments.getString(C4590o.a.f12154g);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.iv_vip_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivVipBg = (ImageView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.tv_expire_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvExpireTime = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById3;
        setupVipBackground();
        setupExpireTime();
        setupVipBgBottomClickArea();
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.GetVipDialog$initView$1$1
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_NEW_VIP_ALERT_CLOSE.getBlock(), null, 4, null);
                this.this$0.dismiss();
            }
        });
    }

    public final void setupVipBgBottomClickArea() {
        View viewFindViewById = getRootView().findViewById(R$id.view_vip_bg_bottom_click);
        Intrinsics.checkNotNull(viewFindViewById);
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.GetVipDialog.setupVipBgBottomClickArea.1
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
                Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.PAID_VIP_NEW_VIP_ALERT_JUMP.getBlock(), null, 4, null);
                Function0<Unit> onVipBgBottomClickListener = GetVipDialog.this.getOnVipBgBottomClickListener();
                if (onVipBgBottomClickListener != null) {
                    onVipBgBottomClickListener.invoke();
                }
                GetVipDialog.this.dismiss();
            }
        });
    }

    public final void setupVipBackground() {
        int i;
        String str = this.cardType;
        if (Intrinsics.areEqual(str, "PREMIUM")) {
            i = R$drawable.bg_get_svip;
        } else if (!Intrinsics.areEqual(str, "BASIC")) {
            return;
        } else {
            i = R$drawable.bg_get_vip;
        }
        ImageView imageView = this.ivVipBg;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivVipBg");
            imageView = null;
        }
        imageView.setImageResource(i);
        int i2 = Intrinsics.areEqual(this.cardType, "PREMIUM") ? -10923885 : -8299960;
        TextView textView2 = this.tvExpireTime;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpireTime");
        } else {
            textView = textView2;
        }
        textView.setTextColor(i2);
    }

    public final void setupExpireTime() {
        String str = this.expireTime;
        if (str == null) {
            return;
        }
        String expireDate = formatExpireDate(str);
        int i = Intrinsics.areEqual(this.cardType, "PREMIUM") ? R$string.dialog_svip_expire_time : R$string.dialog_vip_expire_time;
        TextView textView = this.tvExpireTime;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpireTime");
            textView = null;
        }
        textView.setText(getString(i, expireDate));
    }

    public final String formatExpireDate(String rawTime) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(rawTime);
            if (date == null) {
                return rawTime;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            int i = calendar.get(1);
            int i2 = calendar.get(2) + 1;
            int i3 = calendar.get(5);
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append('.');
            sb.append(i2);
            sb.append('.');
            sb.append(i3);
            return sb.toString();
        } catch (Exception unused) {
            return rawTime;
        }
    }
}
