package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ali.user.mobile.rpc.ApiConstants;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.QuickLinkSource;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.QuickLinkResourceCode;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuickLinkView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 O2\u00020\u0001:\u0001OB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ/\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00012\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u00107J\b\u00108\u001a\u00020!H\u0002J\b\u00109\u001a\u00020!H\u0002J\u0010\u0010:\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0002J\u0010\u0010;\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0002J\u001e\u0010<\u001a\u00020\t2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00110>2\u0006\u00104\u001a\u000205H\u0002J\u0010\u0010?\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010@\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0002J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\tH\u0002J\u0018\u0010D\u001a\u00020!2\u0006\u0010E\u001a\u00020\u00012\u0006\u00104\u001a\u000205H\u0002J\u0018\u0010F\u001a\u00020!2\u0006\u0010G\u001a\u00020H2\u0006\u00104\u001a\u000205H\u0002J2\u0010I\u001a\u00020!2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010>2\u0006\u00104\u001a\u0002052\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0018\u0010J\u001a\u00020!2\u0006\u0010K\u001a\u00020\u00012\u0006\u00104\u001a\u000205H\u0002J$\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00110>2\u0006\u00104\u001a\u0002052\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00110>H\u0002J\u0018\u0010M\u001a\u00020!2\u0006\u00104\u001a\u0002052\u0006\u0010N\u001a\u00020\tH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020!\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020!\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000¨\u0006P"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/QuickLinkView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "campusId", "", "campusName", "dp30", "functions", "", "Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkInfo;", "getFunctions", "()Ljava/util/List;", "functions$delegate", "Lkotlin/Lazy;", "horizontalScrollView", "Landroid/widget/HorizontalScrollView;", "inflater", "Landroid/view/LayoutInflater;", "itemWidth", "Ljava/lang/Integer;", "margin12", "margin16", "margin8", "onAllQuickLinkClickListener", "Lkotlin/Function0;", "", "getOnAllQuickLinkClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnAllQuickLinkClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onItemClickListener", "Lkotlin/Function1;", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onSchoolToolsItemClickListener", "getOnSchoolToolsItemClickListener", "setOnSchoolToolsItemClickListener", "scrollBar", "Lcom/tmall/campus/ui/widget/MemberBenefitsScrollBar;", "addItemView", ApiConstants.ApiField.INFO, "parent", "source", "Lcom/tmall/campus/ui/QuickLinkSource;", "index", "(Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkInfo;Landroid/widget/LinearLayout;Lcom/tmall/campus/ui/QuickLinkSource;Ljava/lang/Integer;)V", "buildMainQuickLinkView", "buildProfileQuickLinkView", "buildSingleLineView", "buildTwoLineView", "computeMaxLineCount", "list", "", "init", "initView", "isOddNumber", "", "number", "setFirstLinearLayoutParams", "firstLinearLayout", "setItemLayoutParams", "itemView", "Landroid/view/View;", "setQuickLinkList", "setSecondLinearLayoutParams", "secondLinearLayout", "transformList", "updateScrollBar", "maxScrollRange", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nQuickLinkView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickLinkView.kt\ncom/tmall/campus/ui/widget/QuickLinkView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,382:1\n1559#2:383\n1590#2,4:384\n1864#2,3:389\n1864#2,3:392\n1#3:388\n*S KotlinDebug\n*F\n+ 1 QuickLinkView.kt\ncom/tmall/campus/ui/widget/QuickLinkView\n*L\n90#1:383\n90#1:384,4\n186#1:389,3\n199#1:392,3\n*E\n"})
public final class QuickLinkView extends LinearLayout {

    @Nullable
    public String campusId;

    @Nullable
    public String campusName;
    public final int dp30;

    /* JADX INFO: renamed from: functions$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy functions;
    public HorizontalScrollView horizontalScrollView;
    public LayoutInflater inflater;

    @Nullable
    public Integer itemWidth;
    public final int margin12;
    public final int margin16;
    public final int margin8;

    @Nullable
    public Function0<Unit> onAllQuickLinkClickListener;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @Nullable
    public Function1<? super String, Unit> onSchoolToolsItemClickListener;
    public MemberBenefitsScrollBar scrollBar;

    /* JADX INFO: compiled from: QuickLinkView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuickLinkSource.values().length];
            try {
                iArr[QuickLinkSource.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuickLinkSource.PROFILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final List<QuickLinkResourceCode.QuickLinkInfo> getFunctions() {
        return (List) this.functions.getValue();
    }

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnSchoolToolsItemClickListener() {
        return this.onSchoolToolsItemClickListener;
    }

    public final void setOnSchoolToolsItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onSchoolToolsItemClickListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnAllQuickLinkClickListener() {
        return this.onAllQuickLinkClickListener;
    }

    public final void setOnAllQuickLinkClickListener(@Nullable Function0<Unit> function0) {
        this.onAllQuickLinkClickListener = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickLinkView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickLinkView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickLinkView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.margin16 = (int) Resource.getDimens(R$dimen.dp_16);
        this.margin8 = (int) Resource.getDimens(R$dimen.dp_8);
        this.margin12 = (int) Resource.getDimens(R$dimen.dp_12);
        this.dp30 = (int) Resource.getDimens(R$dimen.dp_30);
        this.functions = LazyKt__LazyJVMKt.lazy(new Function0<List<QuickLinkResourceCode.QuickLinkInfo>>() { // from class: com.tmall.campus.ui.widget.QuickLinkView$functions$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<QuickLinkResourceCode.QuickLinkInfo> invoke() {
                return new ArrayList();
            }
        });
        init(context);
    }

    public final void init(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    public final void setQuickLinkList(@Nullable List<QuickLinkResourceCode.QuickLinkInfo> list, @NotNull QuickLinkSource source, @Nullable String campusId, @Nullable String campusName) {
        Intrinsics.checkNotNullParameter(source, "source");
        getFunctions().clear();
        List<QuickLinkResourceCode.QuickLinkInfo> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            ViewExtensionsKt.gone(this);
            return;
        }
        getFunctions().addAll(transformList(source, list));
        initView(source);
        ViewExtensionsKt.visible(this);
        this.campusId = campusId;
        this.campusName = campusName;
    }

    public final List<QuickLinkResourceCode.QuickLinkInfo> transformList(QuickLinkSource source, List<QuickLinkResourceCode.QuickLinkInfo> list) {
        ArrayList arrayList = new ArrayList();
        List<QuickLinkResourceCode.QuickLinkInfo> list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((QuickLinkResourceCode.QuickLinkInfo) obj).setIndex(Integer.valueOf(i2));
            arrayList2.add(Unit.INSTANCE);
            i2 = i3;
        }
        arrayList.addAll(list);
        if (source == QuickLinkSource.PROFILE || list.size() <= 100) {
            return list;
        }
        try {
            List<QuickLinkResourceCode.QuickLinkInfo> listSubList = list.subList(100, list.size());
            int iComputeMaxLineCount = computeMaxLineCount(list, QuickLinkSource.MAIN);
            int i4 = iComputeMaxLineCount;
            int i5 = 5;
            while (i5 < 100) {
                arrayList.set(i4, list.get(i5));
                i5++;
                i4++;
            }
            int i6 = 5;
            while (i6 < iComputeMaxLineCount) {
                arrayList.set(i6, listSubList.get(i));
                i6++;
                i++;
            }
            int i7 = iComputeMaxLineCount + 5;
            while (i7 < list.size()) {
                int i8 = i7 + 1;
                int i9 = i + 1;
                arrayList.set(i7, listSubList.get(i));
                i7 = i8;
                i = i9;
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return list;
        }
    }

    public final void initView(QuickLinkSource source) {
        removeAllViews();
        setOrientation(1);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        this.horizontalScrollView = horizontalScrollView;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.scrollBar = new MemberBenefitsScrollBar(context);
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i == 1) {
            buildMainQuickLinkView();
        } else {
            if (i != 2) {
                return;
            }
            buildProfileQuickLinkView();
        }
    }

    public final void buildMainQuickLinkView() {
        Log.d("QuickLinkView", "buildMainQuickLinkView: ");
        int size = getFunctions().size();
        if (1 <= size && size < 100) {
            buildSingleLineView(QuickLinkSource.MAIN);
        } else {
            buildTwoLineView(QuickLinkSource.MAIN);
        }
        HorizontalScrollView horizontalScrollView = this.horizontalScrollView;
        if (horizontalScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("horizontalScrollView");
            horizontalScrollView = null;
        }
        addView(horizontalScrollView);
        List<QuickLinkResourceCode.QuickLinkInfo> functions = getFunctions();
        QuickLinkSource quickLinkSource = QuickLinkSource.MAIN;
        int iComputeMaxLineCount = computeMaxLineCount(functions, quickLinkSource);
        Integer num = this.itemWidth;
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() * iComputeMaxLineCount) : null;
        updateScrollBar(quickLinkSource, numValueOf != null ? numValueOf.intValue() : (int) (Resource.getDimens(R$dimen.dp_70) * iComputeMaxLineCount));
    }

    public final void buildProfileQuickLinkView() {
        int size = getFunctions().size();
        if (1 <= size && size < 5) {
            buildSingleLineView(QuickLinkSource.PROFILE);
        } else {
            buildTwoLineView(QuickLinkSource.PROFILE);
        }
        HorizontalScrollView horizontalScrollView = this.horizontalScrollView;
        if (horizontalScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("horizontalScrollView");
            horizontalScrollView = null;
        }
        addView(horizontalScrollView);
        List<QuickLinkResourceCode.QuickLinkInfo> functions = getFunctions();
        QuickLinkSource quickLinkSource = QuickLinkSource.PROFILE;
        int iComputeMaxLineCount = computeMaxLineCount(functions, quickLinkSource);
        Integer num = this.itemWidth;
        Integer numValueOf = num != null ? Integer.valueOf(num.intValue() * iComputeMaxLineCount) : null;
        updateScrollBar(quickLinkSource, numValueOf != null ? numValueOf.intValue() : (int) (Resource.getDimens(R$dimen.dp_81) * iComputeMaxLineCount));
    }

    public final void buildSingleLineView(QuickLinkSource source) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        int i = 0;
        linearLayout.setOrientation(0);
        for (Object obj : getFunctions()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            QuickLinkResourceCode.QuickLinkInfo quickLinkInfo = (QuickLinkResourceCode.QuickLinkInfo) obj;
            addItemView(quickLinkInfo, linearLayout, source, quickLinkInfo.getIndex());
            i = i2;
        }
        setFirstLinearLayoutParams(linearLayout, source);
        HorizontalScrollView horizontalScrollView = this.horizontalScrollView;
        if (horizontalScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("horizontalScrollView");
            horizontalScrollView = null;
        }
        horizontalScrollView.addView(linearLayout);
    }

    public final void buildTwoLineView(QuickLinkSource source) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        int i = 0;
        linearLayout.setOrientation(0);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(1);
        int iComputeMaxLineCount = computeMaxLineCount(getFunctions(), source);
        for (Object obj : getFunctions()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            QuickLinkResourceCode.QuickLinkInfo quickLinkInfo = (QuickLinkResourceCode.QuickLinkInfo) obj;
            if (i < iComputeMaxLineCount) {
                addItemView(quickLinkInfo, linearLayout, source, quickLinkInfo.getIndex());
            } else {
                addItemView(quickLinkInfo, linearLayout2, source, quickLinkInfo.getIndex());
            }
            i = i2;
        }
        setFirstLinearLayoutParams(linearLayout, source);
        setSecondLinearLayoutParams(linearLayout2, source);
        linearLayout3.addView(linearLayout);
        linearLayout3.addView(linearLayout2);
        HorizontalScrollView horizontalScrollView = this.horizontalScrollView;
        if (horizontalScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("horizontalScrollView");
            horizontalScrollView = null;
        }
        horizontalScrollView.addView(linearLayout3);
    }

    public final int computeMaxLineCount(List<QuickLinkResourceCode.QuickLinkInfo> list, QuickLinkSource source) {
        int i;
        int size = list.size();
        if (source == QuickLinkSource.MAIN) {
            if (1 <= size && size < 100) {
                return size;
            }
            boolean zIsOddNumber = isOddNumber(size);
            i = size / 2;
            if (!zIsOddNumber) {
                return i;
            }
        } else {
            if (size <= 8) {
                return 4;
            }
            boolean zIsOddNumber2 = isOddNumber(size);
            i = size / 2;
            if (!zIsOddNumber2) {
                return i;
            }
        }
        return i + 1;
    }

    public final void setFirstLinearLayoutParams(LinearLayout firstLinearLayout, QuickLinkSource source) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i == 1) {
            int size = getFunctions().size();
            if (1 <= size && size < 6) {
                layoutParams.bottomMargin = this.margin16;
            }
            layoutParams.topMargin = this.margin16;
        } else if (i == 2) {
            if (getFunctions().size() <= 4) {
                layoutParams.bottomMargin = this.margin12;
            }
            layoutParams.topMargin = this.margin12;
        }
        firstLinearLayout.setLayoutParams(layoutParams);
    }

    public final void setSecondLinearLayoutParams(LinearLayout secondLinearLayout, QuickLinkSource source) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i == 1) {
            if (getFunctions().size() == 100) {
                layoutParams.bottomMargin = this.margin16;
            }
            layoutParams.topMargin = this.margin8;
        } else if (i == 2) {
            if (getFunctions().size() <= 8) {
                layoutParams.bottomMargin = this.margin12;
            }
            layoutParams.topMargin = this.margin12;
        }
        secondLinearLayout.setLayoutParams(layoutParams);
    }

    public final boolean isOddNumber(int number) {
        return number % 2 != 0;
    }

    public final void addItemView(final QuickLinkResourceCode.QuickLinkInfo info, LinearLayout parent, final QuickLinkSource source, final Integer index) {
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(source == QuickLinkSource.MAIN ? R$layout.item_main_quicklink : R$layout.item_profile_quicklink, (ViewGroup) parent, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_quick_link);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_quick_link);
        String title = info.getTitle();
        if (title != null) {
            textView.setText(title);
        }
        String icon = info.getIcon();
        if (icon != null) {
            Intrinsics.checkNotNull(imageView);
            ImageViewExtensionsKt.load(imageView, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.QuickLinkView.addItemView.2

            /* JADX INFO: renamed from: com.tmall.campus.ui.widget.QuickLinkView$addItemView$2$WhenMappings */
            /* JADX INFO: compiled from: QuickLinkView.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[QuickLinkSource.values().length];
                    try {
                        iArr[QuickLinkSource.MAIN.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[QuickLinkSource.PROFILE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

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
                Function1<String, Unit> onItemClickListener;
                int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
                if (i == 1) {
                    Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(UTDataUtil.INSTANCE.getArgsData(index, info));
                    String str = this.campusId;
                    if (str != null) {
                        mutableMap.put("campusId", str);
                    }
                    String str2 = this.campusName;
                    if (str2 != null) {
                        mutableMap.put("campusName", str2);
                    }
                    Logger.INSTANCE.viewClick("Page_Home", BlockEnum.GRID.getBlock(), mutableMap);
                } else if (i == 2) {
                    Logger logger = Logger.INSTANCE;
                    String block = BlockEnum.PROFILEBLOCK2.getBlock();
                    Integer num = index;
                    logger.viewClick("Page_Mine", block, num != null ? UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(num.intValue()), info) : null);
                }
                if (Intrinsics.areEqual(Resource.getString(R$string.school_tools), info.getTitle())) {
                    String title2 = info.getTitle();
                    Function1<String, Unit> onSchoolToolsItemClickListener = this.getOnSchoolToolsItemClickListener();
                    if (onSchoolToolsItemClickListener != null) {
                        onSchoolToolsItemClickListener.invoke(title2);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(Resource.getString(R$string.quick_link_all), info.getTitle())) {
                    Function0<Unit> onAllQuickLinkClickListener = this.getOnAllQuickLinkClickListener();
                    if (onAllQuickLinkClickListener != null) {
                        onAllQuickLinkClickListener.invoke();
                        return;
                    }
                    return;
                }
                String jumpUrl = info.getJumpUrl();
                if (jumpUrl == null || (onItemClickListener = this.getOnItemClickListener()) == null) {
                    return;
                }
                onItemClickListener.invoke(jumpUrl);
            }
        });
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i == 1) {
            Logger.INSTANCE.bindExposureTag(viewInflate, BlockEnum.GRID.getBlock(), "tmindex" + index, BeanUtils.INSTANCE.beanToMap(info));
        } else if (i == 2) {
            Logger.INSTANCE.bindExposureTag(viewInflate, BlockEnum.PROFILEBLOCK2.getBlock(), "tmindex" + index, BeanUtils.INSTANCE.beanToMap(info));
        }
        setItemLayoutParams(viewInflate, source);
        parent.addView(viewInflate);
    }

    public final void updateScrollBar(QuickLinkSource source, int maxScrollRange) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = this.margin8;
        layoutParams.bottomMargin = this.margin12;
        layoutParams.gravity = 17;
        MemberBenefitsScrollBar memberBenefitsScrollBar = this.scrollBar;
        MemberBenefitsScrollBar memberBenefitsScrollBar2 = null;
        if (memberBenefitsScrollBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollBar");
            memberBenefitsScrollBar = null;
        }
        memberBenefitsScrollBar.setLayoutParams(layoutParams);
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            if (getFunctions().size() > 8) {
                MemberBenefitsScrollBar memberBenefitsScrollBar3 = this.scrollBar;
                if (memberBenefitsScrollBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollBar");
                    memberBenefitsScrollBar3 = null;
                }
                HorizontalScrollView horizontalScrollView = this.horizontalScrollView;
                if (horizontalScrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("horizontalScrollView");
                    horizontalScrollView = null;
                }
                memberBenefitsScrollBar3.setUpWithScrollView(horizontalScrollView, maxScrollRange);
                MemberBenefitsScrollBar memberBenefitsScrollBar4 = this.scrollBar;
                if (memberBenefitsScrollBar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollBar");
                } else {
                    memberBenefitsScrollBar2 = memberBenefitsScrollBar4;
                }
                addView(memberBenefitsScrollBar2);
                return;
            }
            MemberBenefitsScrollBar memberBenefitsScrollBar5 = this.scrollBar;
            if (memberBenefitsScrollBar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollBar");
            } else {
                memberBenefitsScrollBar2 = memberBenefitsScrollBar5;
            }
            removeView(memberBenefitsScrollBar2);
            return;
        }
        int size = getFunctions().size();
        if ((6 <= size && size < 100) || getFunctions().size() > 100) {
            MemberBenefitsScrollBar memberBenefitsScrollBar6 = this.scrollBar;
            if (memberBenefitsScrollBar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollBar");
                memberBenefitsScrollBar6 = null;
            }
            HorizontalScrollView horizontalScrollView2 = this.horizontalScrollView;
            if (horizontalScrollView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("horizontalScrollView");
                horizontalScrollView2 = null;
            }
            memberBenefitsScrollBar6.setUpWithScrollView(horizontalScrollView2, maxScrollRange);
            MemberBenefitsScrollBar memberBenefitsScrollBar7 = this.scrollBar;
            if (memberBenefitsScrollBar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollBar");
            } else {
                memberBenefitsScrollBar2 = memberBenefitsScrollBar7;
            }
            addView(memberBenefitsScrollBar2);
            return;
        }
        MemberBenefitsScrollBar memberBenefitsScrollBar8 = this.scrollBar;
        if (memberBenefitsScrollBar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollBar");
        } else {
            memberBenefitsScrollBar2 = memberBenefitsScrollBar8;
        }
        removeView(memberBenefitsScrollBar2);
    }

    public final void setItemLayoutParams(View itemView, QuickLinkSource source) {
        Integer numValueOf;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i == 1) {
            if (getFunctions().size() <= 5) {
                numValueOf = Integer.valueOf((DeviceUtils.INSTANCE.getScreenWidth() - (this.margin12 * 2)) / getFunctions().size());
            } else {
                numValueOf = Integer.valueOf(((DeviceUtils.INSTANCE.getScreenWidth() - (this.margin12 * 2)) - this.dp30) / 5);
            }
            this.itemWidth = numValueOf;
            layoutParams.width = numValueOf.intValue();
        } else if (i == 2) {
            Integer numValueOf2 = Integer.valueOf((DeviceUtils.INSTANCE.getScreenWidth() - (this.margin12 * 2)) / 4);
            this.itemWidth = numValueOf2;
            layoutParams.width = numValueOf2.intValue();
        }
        itemView.setLayoutParams(layoutParams);
    }
}
