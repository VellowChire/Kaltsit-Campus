package com.tmall.campus.profile.p1496ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bizwebview.plugin.Navigator;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.profile.p1496ui.widget.ProfileMyServiceScrollView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileOrderView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010'\u001a\u00020\u001bH\u0002J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+H\u0002J\u000e\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.J\u0016\u0010/\u001a\u00020\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020201H\u0002J\u0018\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020+H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileOrderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "countdownJobs", "", "Landroid/widget/TextView;", "Lkotlinx/coroutines/Job;", "firstJumpUrl", "", "getFirstJumpUrl", "()Ljava/lang/String;", "setFirstJumpUrl", "(Ljava/lang/String;)V", "llUnpaidOrder", "Lcom/tmall/campus/profile/ui/CarouselView;", "onOrderClickListener", "Lkotlin/Function1;", "", "getOnOrderClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnOrderClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onViewAllClickListener", "getOnViewAllClickListener", "setOnViewAllClickListener", "orderScrollView", "Lcom/tmall/campus/profile/ui/widget/ProfileMyServiceScrollView;", "tvTitle", "tvViewAll", "clearAllCountdowns", "initView", "parseTime", "remainingTime", "", "setData", "orderInfo", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$OrderInfo;", "showUnpaidOrders", "unpaidOrders", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$UnpaidOrderItem;", "startCountdown", "textView", "remainingTimeMs", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfileOrderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileOrderView.kt\ncom/tmall/campus/profile/ui/ProfileOrderView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,191:1\n1549#2:192\n1620#2,3:193\n1855#2,2:196\n1855#2,2:198\n*S KotlinDebug\n*F\n+ 1 ProfileOrderView.kt\ncom/tmall/campus/profile/ui/ProfileOrderView\n*L\n64#1:192\n64#1:193,3\n98#1:196,2\n186#1:198,2\n*E\n"})
public final class ProfileOrderView extends ConstraintLayout {

    @NotNull
    public final CoroutineScope coroutineScope;

    @NotNull
    public final Map<TextView, Job> countdownJobs;

    @NotNull
    public String firstJumpUrl;

    @Nullable
    public CarouselView llUnpaidOrder;

    @Nullable
    public Function1<? super String, Unit> onOrderClickListener;

    @Nullable
    public Function1<? super String, Unit> onViewAllClickListener;

    @Nullable
    public ProfileMyServiceScrollView orderScrollView;

    @Nullable
    public TextView tvTitle;

    @Nullable
    public TextView tvViewAll;

    @Nullable
    public final Function1<String, Unit> getOnOrderClickListener() {
        return this.onOrderClickListener;
    }

    public final void setOnOrderClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onOrderClickListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnViewAllClickListener() {
        return this.onViewAllClickListener;
    }

    public final void setOnViewAllClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onViewAllClickListener = function1;
    }

    @NotNull
    public final String getFirstJumpUrl() {
        return this.firstJumpUrl;
    }

    public final void setFirstJumpUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstJumpUrl = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileOrderView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileOrderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileOrderView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt__JobKt.Job$default(null, 1, null)));
        this.countdownJobs = new LinkedHashMap();
        this.firstJumpUrl = "";
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_profile_order, (ViewGroup) this, true);
        this.tvTitle = (TextView) viewInflate.findViewById(R$id.tv_order_title);
        this.tvViewAll = (TextView) viewInflate.findViewById(R$id.tv_view_all);
        this.orderScrollView = (ProfileMyServiceScrollView) viewInflate.findViewById(R$id.scroll_order_functions);
        this.llUnpaidOrder = (CarouselView) viewInflate.findViewById(R$id.ll_unpaid_order);
        TextView textView = this.tvViewAll;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.ProfileOrderView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileOrderView.initView$lambda$0(this.f$0, view);
                }
            });
        }
    }

    public static final void initView$lambda$0(ProfileOrderView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<? super String, Unit> function1 = this$0.onViewAllClickListener;
        if (function1 != null) {
            function1.invoke(this$0.firstJumpUrl);
        }
    }

    public final void setData(@NotNull ProfileFrameworkV2Info.OrderInfo orderInfo) {
        String jumpUrl;
        Intrinsics.checkNotNullParameter(orderInfo, "orderInfo");
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(orderInfo.getTitle());
        }
        List<ProfileFrameworkV2Info.FunctionItem> functions = orderInfo.getFunctions();
        if (functions != null) {
            List<ProfileFrameworkV2Info.FunctionItem> list = functions;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ProfileFrameworkV2Info.FunctionItem functionItem : list) {
                arrayList.add(new ProfileFrameworkV2Info.ToolInfoV2(functionItem.getJumpUrl(), null, functionItem.getTitle(), functionItem.getIcon(), null, functionItem.getUnpaid()));
            }
            ProfileMyServiceScrollView profileMyServiceScrollView = this.orderScrollView;
            if (profileMyServiceScrollView != null) {
                profileMyServiceScrollView.setOnModuleClickListener(this.onOrderClickListener);
            }
            ProfileMyServiceScrollView profileMyServiceScrollView2 = this.orderScrollView;
            if (profileMyServiceScrollView2 != null) {
                profileMyServiceScrollView2.setSingleLineCount(5.0f);
            }
            ProfileMyServiceScrollView profileMyServiceScrollView3 = this.orderScrollView;
            if (profileMyServiceScrollView3 != null) {
                profileMyServiceScrollView3.setData(arrayList);
            }
            ProfileFrameworkV2Info.FunctionItem functionItem2 = (ProfileFrameworkV2Info.FunctionItem) CollectionsKt___CollectionsKt.firstOrNull((List) functions);
            if (functionItem2 != null && (jumpUrl = functionItem2.getJumpUrl()) != null) {
                this.firstJumpUrl = jumpUrl;
            }
        }
        List<ProfileFrameworkV2Info.UnpaidOrderItem> unpaidOrder = orderInfo.getUnpaidOrder();
        if (unpaidOrder != null) {
            if (!unpaidOrder.isEmpty()) {
                CarouselView carouselView = this.llUnpaidOrder;
                if (carouselView != null) {
                    carouselView.setVisibility(0);
                }
                showUnpaidOrders(unpaidOrder);
                return;
            }
            CarouselView carouselView2 = this.llUnpaidOrder;
            if (carouselView2 == null) {
                return;
            }
            carouselView2.setVisibility(8);
        }
    }

    public final void showUnpaidOrders(List<ProfileFrameworkV2Info.UnpaidOrderItem> unpaidOrders) {
        clearAllCountdowns();
        CarouselView carouselView = this.llUnpaidOrder;
        if (carouselView != null) {
            carouselView.removeAllCarouselViews();
        }
        for (final ProfileFrameworkV2Info.UnpaidOrderItem unpaidOrderItem : unpaidOrders) {
            Unit unit = null;
            View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.item_unpaid_order, (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_unpaid_title);
            ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_unpaid);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_pay_button);
            if (textView != null) {
                textView.setText(unpaidOrderItem.getTitle());
            }
            String icon = unpaidOrderItem.getIcon();
            if (icon != null) {
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.load(imageView, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            Long payRemainingTime = unpaidOrderItem.getPayRemainingTime();
            if (payRemainingTime != null) {
                long jLongValue = payRemainingTime.longValue();
                long jMax = Math.max(0L, jLongValue - System.currentTimeMillis());
                if (jMax > 0) {
                    textView2.setText(getContext().getString(R$string.to_pay) + parseTime(jMax));
                    Intrinsics.checkNotNull(textView2);
                    startCountdown(textView2, jLongValue);
                } else {
                    textView2.setText(getContext().getString(R$string.to_pay));
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                textView2.setText(getContext().getString(R$string.to_pay));
            }
            Intrinsics.checkNotNull(viewInflate);
            ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileOrderView$showUnpaidOrders$1$4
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
                    String jumpUrl = unpaidOrderItem.getJumpUrl();
                    if (jumpUrl != null) {
                        ProfileOrderView profileOrderView = this;
                        Navigator navigator = Navigator.INSTANCE;
                        Context context = profileOrderView.getContext();
                        Uri uri = Uri.parse(jumpUrl);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                        Navigator.openPage$default(navigator, context, uri, null, 4, null);
                    }
                }
            });
            CarouselView carouselView2 = this.llUnpaidOrder;
            if (carouselView2 != null) {
                Intrinsics.checkNotNull(viewInflate);
                carouselView2.addCarouselView(viewInflate);
            }
            CarouselView carouselView3 = this.llUnpaidOrder;
            if (carouselView3 != null) {
                carouselView3.updateCarouselState();
            }
        }
    }

    public final void startCountdown(TextView textView, long remainingTimeMs) {
        Job job = this.countdownJobs.get(textView);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = Math.max(0L, remainingTimeMs - System.currentTimeMillis());
        this.countdownJobs.put(textView, BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new ProfileOrderView$startCountdown$countdownJob$1(longRef, this, textView, null), 3, null));
    }

    public final String parseTime(long remainingTime) {
        String str;
        if (remainingTime <= 0) {
            return "";
        }
        int i = (int) (remainingTime / ((long) 1000));
        int i2 = i / 3600;
        int i3 = (i % 3600) / 60;
        int i4 = i % 60;
        if (i2 > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        return ' ' + str;
    }

    public final void clearAllCountdowns() {
        Iterator<T> it = this.countdownJobs.values().iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), null, 1, null);
        }
        this.countdownJobs.clear();
    }
}
