package com.tmall.campus.p1481ad.mixad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.alibaba.fastjson.JSON;
import com.anythink.nativead.api.NativeAd;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.R$id;
import com.tmall.campus.p1481ad.R$layout;
import com.tmall.campus.p1481ad.bean.AdConfigResource;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.mapper.AdMixMapper;
import com.tmall.campus.p1481ad.miaozhen.ViewExtensionsKt;
import com.tmall.campus.p1481ad.mixad.adapter.AdMixAdapter;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.widget.banner.Banner;
import com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdMixView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b8\u00109BC\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b8\u0010:J#\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0018\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001c\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJG\u0010!\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\"J/\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b%\u0010&R$\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010)R\u0016\u0010*\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006;"}, m86443d2 = {"Lcom/tmall/campus/ad/mixad/AdMixView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function1;", "", "", "listener", "setOnCustomClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "data", "programNode", "initView", "(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Ljava/lang/String;)V", "", "programCount", "", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "getTakuBannerData", "(Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bannerData", "setupGirdleBanner", "(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Ljava/util/List;)V", "Lcom/tmall/campus/ad/bean/AdConfigResource$AdConfig;", "programData", "setupBanner", "(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Lcom/tmall/campus/ad/bean/AdConfigResource$AdConfig;Ljava/util/List;)V", "", "isCirculate", "interval", "createBanner", "(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Ljava/util/List;ZI)V", "Landroid/view/View;", "rootView", "updateTagView", "(Landroid/view/View;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Ljava/util/List;)V", "onAdCloseListener", "Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;", "lastReportedPosition", "I", "Lcom/tmall/campus/ui/widget/banner/Banner;", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Landroid/widget/FrameLayout;", "clAdTag", "Landroid/widget/FrameLayout;", "Lcom/tmall/campus/ad/mixad/adapter/AdMixAdapter;", "bannerAdapter$delegate", "Lkotlin/Lazy;", "getBannerAdapter", "()Lcom/tmall/campus/ad/mixad/adapter/AdMixAdapter;", "bannerAdapter", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAdMixView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdMixView.kt\ncom/tmall/campus/ad/mixad/AdMixView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,263:1\n766#2:264\n857#2,2:265\n*S KotlinDebug\n*F\n+ 1 AdMixView.kt\ncom/tmall/campus/ad/mixad/AdMixView\n*L\n225#1:264\n225#1:265,2\n*E\n"})
public final class AdMixView extends ConstraintLayout {
    public Banner<AdResourceCode.ResourceData> banner;

    /* JADX INFO: renamed from: bannerAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy bannerAdapter;
    public FrameLayout clAdTag;
    public int lastReportedPosition;

    @Nullable
    public Function1<? super Boolean, Unit> onAdCloseListener;

    @Nullable
    public String programNode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMixView(@NotNull final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastReportedPosition = -1;
        this.bannerAdapter = LazyKt__LazyJVMKt.lazy(new Function0<AdMixAdapter>() { // from class: com.tmall.campus.ad.mixad.AdMixView$bannerAdapter$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AdMixAdapter invoke() {
                return new AdMixAdapter(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdMixAdapter getBannerAdapter() {
        return (AdMixAdapter) this.bannerAdapter.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdMixView(@NotNull Context context, @NotNull ViewGroup parent, @Nullable AdResourceCode.AdResource adResource, @Nullable String str, @Nullable Function1<? super Boolean, Unit> function1) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.onAdCloseListener = function1;
        this.programNode = str;
        initView(context, parent, adResource, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initView(Context context, ViewGroup parent, AdResourceCode.AdResource data, String programNode) {
        String showFrames;
        Integer intOrNull;
        parent.removeAllViews();
        if (data != null && !Intrinsics.areEqual(data.getNode(), AdNode.GIRDLE.getNode()) && !Intrinsics.areEqual(data.getNode(), AdNode.MEMBER.getNode()) && !Intrinsics.areEqual(data.getNode(), AdNode.RECOMMAND.getNode()) && !Intrinsics.areEqual(data.getNode(), AdNode.INLIST.getNode())) {
            Logger.INSTANCE.customExposure("page_operate_ad", BlockEnum.OPERATE_AD_BANNER_OPEN.getBlock() + '_' + data.getNode(), "0", null);
        }
        AdConfigResource.AdConfig programData = AdConfigManager.INSTANCE.getProgramData(programNode);
        AdMixMapper adMixMapper = AdMixMapper.INSTANCE;
        int remainProgramCount = adMixMapper.getRemainProgramCount(data, (programData == null || (showFrames = programData.getShowFrames()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(showFrames)) == null) ? 0 : intOrNull.intValue());
        if (Intrinsics.areEqual(data != null ? data.getNode() : null, AdNode.GIRDLE.getNode())) {
            List<AdResourceCode.ResourceData> listTakuTransform = adMixMapper.takuTransform(data, CollectionsKt__CollectionsKt.emptyList());
            if (!listTakuTransform.isEmpty()) {
                setupGirdleBanner(context, parent, data, listTakuTransform);
            }
        }
        if (remainProgramCount > 0) {
            CoroutineExtensionsKt.launch$default(context, Dispatchers.getIO(), (CoroutineStart) null, new C211011(data, remainProgramCount, context, parent, programData, null), 2, (Object) null);
            return;
        }
        List<AdResourceCode.ResourceData> listTakuTransform2 = adMixMapper.takuTransform(data, CollectionsKt__CollectionsKt.emptyList());
        if (listTakuTransform2.isEmpty()) {
            Function1<? super Boolean, Unit> function1 = this.onAdCloseListener;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        setupBanner(context, parent, data, programData, listTakuTransform2);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.mixad.AdMixView$initView$1 */
    /* JADX INFO: compiled from: AdMixView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.mixad.AdMixView$initView$1", m86453f = "AdMixView.kt", m86454i = {}, m86455l = {77, 79}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ AdResourceCode.AdResource $data;
        final /* synthetic */ ViewGroup $parent;
        final /* synthetic */ int $programCount;
        final /* synthetic */ AdConfigResource.AdConfig $programData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211011(AdResourceCode.AdResource adResource, int i, Context context, ViewGroup viewGroup, AdConfigResource.AdConfig adConfig, Continuation<? super C211011> continuation) {
            super(2, continuation);
            this.$data = adResource;
            this.$programCount = i;
            this.$context = context;
            this.$parent = viewGroup;
            this.$programData = adConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AdMixView.this.new C211011(this.$data, this.$programCount, this.$context, this.$parent, this.$programData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AdMixView adMixView = AdMixView.this;
                AdResourceCode.AdResource adResource = this.$data;
                int i2 = this.$programCount;
                this.label = 1;
                obj = adMixView.getTakuBannerData(adResource, i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(list, AdMixView.this, this.$context, this.$parent, this.$data, this.$programData, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.ad.mixad.AdMixView$initView$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: AdMixView.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.ad.mixad.AdMixView$initView$1$1", m86453f = "AdMixView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<AdResourceCode.ResourceData> $bannerData;
            final /* synthetic */ Context $context;
            final /* synthetic */ AdResourceCode.AdResource $data;
            final /* synthetic */ ViewGroup $parent;
            final /* synthetic */ AdConfigResource.AdConfig $programData;
            int label;
            final /* synthetic */ AdMixView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(List<AdResourceCode.ResourceData> list, AdMixView adMixView, Context context, ViewGroup viewGroup, AdResourceCode.AdResource adResource, AdConfigResource.AdConfig adConfig, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$bannerData = list;
                this.this$0 = adMixView;
                this.$context = context;
                this.$parent = viewGroup;
                this.$data = adResource;
                this.$programData = adConfig;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$bannerData, this.this$0, this.$context, this.$parent, this.$data, this.$programData, continuation);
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
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$bannerData.isEmpty()) {
                    Function1 function1 = this.this$0.onAdCloseListener;
                    if (function1 != null) {
                        function1.invoke(Boxing.boxBoolean(false));
                    }
                    return Unit.INSTANCE;
                }
                this.this$0.setupBanner(this.$context, this.$parent, this.$data, this.$programData, this.$bannerData);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.mixad.AdMixView$getTakuBannerData$2 */
    /* JADX INFO: compiled from: AdMixView.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.mixad.AdMixView$getTakuBannerData$2", m86453f = "AdMixView.kt", m86454i = {0, 0}, m86455l = {122, 129}, m86456m = "invokeSuspend", m86457n = {"$this$withContext", "destination$iv$iv"}, m86458s = {"L$0", "L$2"})
    @SourceDebugExtension({"SMAP\nAdMixView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdMixView.kt\ncom/tmall/campus/ad/mixad/AdMixView$getTakuBannerData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1549#2:264\n1620#2,3:265\n1#3:268\n*S KotlinDebug\n*F\n+ 1 AdMixView.kt\ncom/tmall/campus/ad/mixad/AdMixView$getTakuBannerData$2\n*L\n121#1:264\n121#1:265,3\n*E\n"})
    public static final class C211002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AdResourceCode.ResourceData>>, Object> {
        final /* synthetic */ AdResourceCode.AdResource $data;
        final /* synthetic */ int $programCount;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ AdMixView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211002(int i, AdMixView adMixView, AdResourceCode.AdResource adResource, Continuation<? super C211002> continuation) {
            super(2, continuation);
            this.$programCount = i;
            this.this$0 = adMixView;
            this.$data = adResource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C211002 c211002 = new C211002(this.$programCount, this.this$0, this.$data, continuation);
            c211002.L$0 = obj;
            return c211002;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Object mo86887invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AdResourceCode.ResourceData>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<AdResourceCode.ResourceData>>) continuation);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<AdResourceCode.ResourceData>> continuation) {
            return ((C211002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0079 -> B:10:0x0033). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Collection arrayList;
            CoroutineScope coroutineScope;
            AdMixView adMixView;
            Iterator<Integer> it;
            String str;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                IntRange intRange = new IntRange(1, this.$programCount);
                AdMixView adMixView2 = this.this$0;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
                coroutineScope = coroutineScope2;
                adMixView = adMixView2;
                it = intRange.iterator();
                collection = arrayList;
                if (it.hasNext()) {
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    List<? extends NativeAd> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull((List) obj);
                    str = this.this$0.programNode;
                    if (str != null && (!listFilterNotNull.isEmpty())) {
                        ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, str, null, 2, null);
                    }
                    return AdMixMapper.INSTANCE.takuTransform(this.$data, listFilterNotNull);
                }
                Collection collection = (Collection) this.L$4;
                it = (Iterator) this.L$3;
                arrayList = (Collection) this.L$2;
                adMixView = (AdMixView) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope3 = coroutineScope;
                collection.add(BuildersKt__Builders_commonKt.async$default(coroutineScope3, null, null, new AdMixView$getTakuBannerData$2$deferredResults$1$1(adMixView, null), 3, null));
                coroutineScope = coroutineScope3;
                collection = arrayList;
                if (it.hasNext()) {
                    ((IntIterator) it).nextInt();
                    this.L$0 = coroutineScope;
                    this.L$1 = adMixView;
                    this.L$2 = collection;
                    this.L$3 = it;
                    this.L$4 = collection;
                    this.label = 1;
                    if (DelayKt.delay(200L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    arrayList = collection;
                    CoroutineScope coroutineScope32 = coroutineScope;
                    collection.add(BuildersKt__Builders_commonKt.async$default(coroutineScope32, null, null, new AdMixView$getTakuBannerData$2$deferredResults$1$1(adMixView, null), 3, null));
                    coroutineScope = coroutineScope32;
                    collection = arrayList;
                    if (it.hasNext()) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 2;
                        obj = AwaitKt.awaitAll((List) collection, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        List<? extends NativeAd> listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull((List) obj);
                        str = this.this$0.programNode;
                        if (str != null) {
                            ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, str, null, 2, null);
                        }
                        return AdMixMapper.INSTANCE.takuTransform(this.$data, listFilterNotNull2);
                    }
                }
            }
        }
    }

    public final Object getTakuBannerData(AdResourceCode.AdResource adResource, int i, Continuation<? super List<AdResourceCode.ResourceData>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C211002(i, this, adResource, null), continuation);
    }

    public final void setupGirdleBanner(Context context, ViewGroup parent, AdResourceCode.AdResource data, List<AdResourceCode.ResourceData> bannerData) {
        String duration;
        Integer intOrNull;
        String strIsCarousel;
        Boolean booleanStrictOrNull;
        createBanner(context, parent, data, bannerData, (data == null || (strIsCarousel = data.isCarousel()) == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsCarousel)) == null) ? false : booleanStrictOrNull.booleanValue(), (data == null || (duration = data.getDuration()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(duration)) == null) ? 5000 : intOrNull.intValue());
    }

    public final void setupBanner(Context context, ViewGroup parent, AdResourceCode.AdResource data, AdConfigResource.AdConfig programData, List<AdResourceCode.ResourceData> bannerData) {
        String framesDuration;
        Integer intOrNull;
        Integer intOrNull2;
        Boolean booleanStrictOrNull;
        parent.removeAllViews();
        int iIntValue = 5000;
        boolean zBooleanValue = false;
        if (data != null) {
            String strIsCarousel = data.isCarousel();
            if (strIsCarousel != null && (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsCarousel)) != null) {
                zBooleanValue = booleanStrictOrNull.booleanValue();
            }
            String duration = data.getDuration();
            if (duration != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(duration)) != null) {
                iIntValue = intOrNull2.intValue();
            }
        } else {
            if (programData != null && programData.isCirculate()) {
                zBooleanValue = true;
            }
            if (programData != null && (framesDuration = programData.getFramesDuration()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(framesDuration)) != null) {
                iIntValue = intOrNull.intValue();
            }
        }
        createBanner(context, parent, data, bannerData, zBooleanValue, iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void createBanner(final Context context, ViewGroup parent, final AdResourceCode.AdResource data, final List<AdResourceCode.ResourceData> bannerData, boolean isCirculate, int interval) {
        View viewInflate = LayoutInflater.from(context).inflate(bannerData.isEmpty() ^ true ? R$layout.view_ad_mix : R$layout.view_ad_custom_no_indicator, parent, true);
        View viewFindViewById = viewInflate.findViewById(R$id.banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.banner = (Banner) viewFindViewById;
        AdMixAdapter bannerAdapter = getBannerAdapter();
        Banner<AdResourceCode.ResourceData> banner = null;
        bannerAdapter.setAdNode(data != null ? data.getNode() : null);
        bannerAdapter.setProgramNode(this.programNode);
        bannerAdapter.setOnProgramAdCloseListener(new Function0<Unit>() { // from class: com.tmall.campus.ad.mixad.AdMixView$createBanner$1$1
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
                if (!AdMixMapper.INSTANCE.isExitOperateData(bannerData)) {
                    Function1 function1 = this.onAdCloseListener;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                List<AdResourceCode.ResourceData> list = bannerData;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    AdResourceCode.ResourceData resourceData = (AdResourceCode.ResourceData) obj;
                    if (resourceData.getUbixData() == null && resourceData.getTakuAdData() == null) {
                        arrayList.add(obj);
                    }
                }
                AdMixAdapter adMixAdapter = new AdMixAdapter(context);
                AdResourceCode.AdResource adResource = data;
                adMixAdapter.setAdNode(adResource != null ? adResource.getNode() : null);
                Banner banner2 = this.banner;
                if (banner2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("banner");
                    banner2 = null;
                }
                banner2.setAdapter(this.getBannerAdapter());
                banner2.setData(arrayList);
                String str = this.programNode;
                if (str != null) {
                    ProgramConfigUtils.handleCloseStatus$default(str, null, 2, null);
                }
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        updateTagView(viewInflate, data, bannerData);
        Banner<AdResourceCode.ResourceData> banner2 = this.banner;
        if (banner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        } else {
            banner = banner2;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        banner.addLifeCycleObserver((LifecycleOwner) context);
        banner.setOffscreenPageLimit(5);
        banner.setAdapter(getBannerAdapter());
        banner.setAutoLoop(isCirculate);
        banner.setLoopInterval(interval);
        banner.setData(bannerData);
        banner.setOnBackgroundChangeListener(new OnBackgroundChangeCallback<AdResourceCode.ResourceData>() { // from class: com.tmall.campus.ad.mixad.AdMixView$createBanner$2$1
            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageScrolled(int realPosition, float positionOffset, int positionOffsetPixels) {
            }

            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageScrolledFinish() {
            }

            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageSelected(int realPosition, @NotNull List<? extends AdResourceCode.ResourceData> pageResList) {
                Intrinsics.checkNotNullParameter(pageResList, "pageResList");
                AdResourceCode.AdResource adResource = data;
                if (!Intrinsics.areEqual(adResource != null ? adResource.getNode() : null, AdNode.GIRDLE.getNode()) || realPosition == this.lastReportedPosition) {
                    return;
                }
                this.lastReportedPosition = realPosition;
                AdResourceCode.ResourceData resourceData = pageResList.get(realPosition);
                try {
                    String jSONString = JSON.toJSONString(resourceData);
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    ViewExtensionsKt.reportMiaoZhenExposure(3304, jSONString, resourceData != null ? resourceData.getMiaozhenActivityId() : null, resourceData != null ? resourceData.getMiaozhenSpid() : null, resourceData != null ? resourceData.getMiaozhenStatistics() : null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public final void updateTagView(View rootView, AdResourceCode.AdResource data, List<AdResourceCode.ResourceData> bannerData) {
        String strIsShowAdTag;
        String strIsShowAdTag2;
        View viewFindViewById = rootView.findViewById(R$id.cl_ad_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clAdTag = (FrameLayout) viewFindViewById;
        AdMixMapper adMixMapper = AdMixMapper.INSTANCE;
        FrameLayout frameLayout = null;
        if (adMixMapper.isExitOperateData(bannerData) && !adMixMapper.isExistProgramData(bannerData)) {
            if (data != null && (strIsShowAdTag2 = data.isShowAdTag()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsShowAdTag2), Boolean.TRUE)) {
                FrameLayout frameLayout2 = this.clAdTag;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
                    frameLayout2 = null;
                }
                com.tmall.campus.p1499ui.ViewExtensionsKt.visible(frameLayout2);
            } else {
                FrameLayout frameLayout3 = this.clAdTag;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
                    frameLayout3 = null;
                }
                com.tmall.campus.p1499ui.ViewExtensionsKt.gone(frameLayout3);
            }
        }
        if (!adMixMapper.isExitOperateData(bannerData) && adMixMapper.isExistProgramData(bannerData)) {
            FrameLayout frameLayout4 = this.clAdTag;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
                frameLayout4 = null;
            }
            com.tmall.campus.p1499ui.ViewExtensionsKt.gone(frameLayout4);
        }
        if (adMixMapper.isExitOperateData(bannerData) && adMixMapper.isExistProgramData(bannerData)) {
            if (data != null && (strIsShowAdTag = data.isShowAdTag()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsShowAdTag), Boolean.TRUE)) {
                FrameLayout frameLayout5 = this.clAdTag;
                if (frameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
                } else {
                    frameLayout = frameLayout5;
                }
                com.tmall.campus.p1499ui.ViewExtensionsKt.visible(frameLayout);
                getBannerAdapter().updateProgramAdTag(false);
                return;
            }
            FrameLayout frameLayout6 = this.clAdTag;
            if (frameLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
            } else {
                frameLayout = frameLayout6;
            }
            com.tmall.campus.p1499ui.ViewExtensionsKt.gone(frameLayout);
            getBannerAdapter().updateProgramAdTag(true);
        }
    }

    public final void setOnCustomClickListener(@Nullable Function1<? super String, Unit> listener) {
        getBannerAdapter().setOnItemClickListener(listener);
    }
}
