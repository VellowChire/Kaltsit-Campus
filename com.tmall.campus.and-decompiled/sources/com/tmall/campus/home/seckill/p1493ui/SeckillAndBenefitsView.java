package com.tmall.campus.home.seckill.p1493ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.LifecycleOwner;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.main.bean.MemberBenefitsResourceCode;
import com.tmall.campus.home.seckill.bean.SeckillAndBenefits;
import com.tmall.campus.home.seckill.bean.SeckillResourceCode;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SeckillAndBenefitsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u001b\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0014J\u000e\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/ui/SeckillAndBenefitsView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "benefitsView", "Lcom/tmall/campus/home/seckill/ui/NewMemberBenefitsView;", "onNewMbClickListener", "Lkotlin/Function1;", "", "getOnNewMbClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnNewMbClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onNewMbItemClickListener", "getOnNewMbItemClickListener", "setOnNewMbItemClickListener", "secKillView", "Lcom/tmall/campus/home/seckill/ui/SeckillView;", "addLifeCycleObserver", "owner", "Landroidx/lifecycle/LifecycleOwner;", "initView", "onAttachedToWindow", "setData", "data", "Lcom/tmall/campus/home/seckill/bean/SeckillAndBenefits;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSeckillAndBenefitsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeckillAndBenefitsView.kt\ncom/tmall/campus/home/seckill/ui/SeckillAndBenefitsView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
public final class SeckillAndBenefitsView extends LinearLayoutCompat {

    @NotNull
    public final String TAG;
    public NewMemberBenefitsView benefitsView;

    @Nullable
    public Function1<? super String, Unit> onNewMbClickListener;

    @Nullable
    public Function1<? super String, Unit> onNewMbItemClickListener;
    public SeckillView secKillView;

    @Nullable
    public final Function1<String, Unit> getOnNewMbClickListener() {
        return this.onNewMbClickListener;
    }

    public final void setOnNewMbClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onNewMbClickListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnNewMbItemClickListener() {
        return this.onNewMbItemClickListener;
    }

    public final void setOnNewMbItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onNewMbItemClickListener = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeckillAndBenefitsView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeckillAndBenefitsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeckillAndBenefitsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "SeckillAndBenefitsView";
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_seckill_benefits, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.seckill_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.secKillView = (SeckillView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.benefits_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.benefitsView = (NewMemberBenefitsView) viewFindViewById2;
    }

    public final void setData(@NotNull SeckillAndBenefits data) {
        Intrinsics.checkNotNullParameter(data, "data");
        NewMemberBenefitsView newMemberBenefitsView = null;
        if (data.getSeckillActivities() == null) {
            SeckillView seckillView = this.secKillView;
            if (seckillView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("secKillView");
                seckillView = null;
            }
            ViewExtensionsKt.gone(seckillView);
        } else {
            SeckillView seckillView2 = this.secKillView;
            if (seckillView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("secKillView");
                seckillView2 = null;
            }
            ViewExtensionsKt.visible(seckillView2);
            SeckillResourceCode.SeckillActivities seckillActivities = data.getSeckillActivities();
            if (seckillActivities != null) {
                SeckillView seckillView3 = this.secKillView;
                if (seckillView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("secKillView");
                    seckillView3 = null;
                }
                seckillView3.setData(seckillActivities);
            }
        }
        if (data.getNewMemberBenefitsList() == null) {
            NewMemberBenefitsView newMemberBenefitsView2 = this.benefitsView;
            if (newMemberBenefitsView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("benefitsView");
            } else {
                newMemberBenefitsView = newMemberBenefitsView2;
            }
            ViewExtensionsKt.invisible(newMemberBenefitsView);
            return;
        }
        NewMemberBenefitsView newMemberBenefitsView3 = this.benefitsView;
        if (newMemberBenefitsView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("benefitsView");
            newMemberBenefitsView3 = null;
        }
        ViewExtensionsKt.visible(newMemberBenefitsView3);
        MemberBenefitsResourceCode.MemberBenefitsList newMemberBenefitsList = data.getNewMemberBenefitsList();
        if (newMemberBenefitsList != null) {
            NewMemberBenefitsView newMemberBenefitsView4 = this.benefitsView;
            if (newMemberBenefitsView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("benefitsView");
                newMemberBenefitsView4 = null;
            }
            newMemberBenefitsView4.setOnRootViewClickListener(this.onNewMbClickListener);
            NewMemberBenefitsView newMemberBenefitsView5 = this.benefitsView;
            if (newMemberBenefitsView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("benefitsView");
                newMemberBenefitsView5 = null;
            }
            newMemberBenefitsView5.setOnItemClickListener(this.onNewMbItemClickListener);
            NewMemberBenefitsView newMemberBenefitsView6 = this.benefitsView;
            if (newMemberBenefitsView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("benefitsView");
            } else {
                newMemberBenefitsView = newMemberBenefitsView6;
            }
            newMemberBenefitsView.setData(newMemberBenefitsList, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Log.d("Seckill", "onAttachedToWindow: ParentView");
        super.onAttachedToWindow();
    }

    public final void addLifeCycleObserver(@Nullable LifecycleOwner owner) {
        NewMemberBenefitsView newMemberBenefitsView = this.benefitsView;
        if (newMemberBenefitsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("benefitsView");
            newMemberBenefitsView = null;
        }
        newMemberBenefitsView.addLifeCycleObserver(owner);
    }
}
