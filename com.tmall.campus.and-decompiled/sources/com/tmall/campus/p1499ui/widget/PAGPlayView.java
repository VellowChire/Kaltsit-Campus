package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: PAGPlayView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001a\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/PAGPlayView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mRootView", "Landroid/view/View;", "margin350", "onPAGPlayEndListener", "Lkotlin/Function0;", "", "getOnPAGPlayEndListener", "()Lkotlin/jvm/functions/Function0;", "setOnPAGPlayEndListener", "(Lkotlin/jvm/functions/Function0;)V", "pagSendFlower", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "initView", "playPAG", FileProvider.ATTR_PATH, "", "isFullScreen", "", "setPAGPath", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PAGPlayView extends ConstraintLayout {

    @Nullable
    public View mRootView;
    public int margin350;

    @Nullable
    public Function0<Unit> onPAGPlayEndListener;
    public FixedPAGView pagSendFlower;

    @Nullable
    public final Function0<Unit> getOnPAGPlayEndListener() {
        return this.onPAGPlayEndListener;
    }

    public final void setOnPAGPlayEndListener(@Nullable Function0<Unit> function0) {
        this.onPAGPlayEndListener = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PAGPlayView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PAGPlayView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PAGPlayView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.margin350 = (int) getResources().getDimension(R$dimen.dp_350);
        initView(context);
    }

    private final void initView(Context context) {
        this.mRootView = LayoutInflater.from(context).inflate(R$layout.view_send_flower, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.pag_send_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.pagSendFlower = (FixedPAGView) viewFindViewById;
    }

    public static /* synthetic */ void setPAGPath$default(PAGPlayView pAGPlayView, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        pAGPlayView.setPAGPath(str, z);
    }

    public final void setPAGPath(@NotNull String path, boolean isFullScreen) {
        Intrinsics.checkNotNullParameter(path, "path");
        playPAG(path, isFullScreen);
    }

    public final void playPAG(String path, boolean isFullScreen) {
        FixedPAGView fixedPAGView = this.pagSendFlower;
        FixedPAGView fixedPAGView2 = null;
        if (fixedPAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagSendFlower");
            fixedPAGView = null;
        }
        fixedPAGView.setScaleMode(3);
        FixedPAGView fixedPAGView3 = this.pagSendFlower;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagSendFlower");
            fixedPAGView3 = null;
        }
        fixedPAGView3.setPath(path);
        FixedPAGView fixedPAGView4 = this.pagSendFlower;
        if (fixedPAGView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagSendFlower");
            fixedPAGView4 = null;
        }
        fixedPAGView4.setRepeatCount(1);
        if (isFullScreen) {
            FixedPAGView fixedPAGView5 = this.pagSendFlower;
            if (fixedPAGView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagSendFlower");
                fixedPAGView5 = null;
            }
            fixedPAGView5.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
            setBackgroundColor(0);
        } else {
            FixedPAGView fixedPAGView6 = this.pagSendFlower;
            if (fixedPAGView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagSendFlower");
                fixedPAGView6 = null;
            }
            ViewGroup.LayoutParams layoutParams = fixedPAGView6.getLayoutParams();
            int i = this.margin350;
            layoutParams.width = i;
            layoutParams.height = i;
            FixedPAGView fixedPAGView7 = this.pagSendFlower;
            if (fixedPAGView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagSendFlower");
                fixedPAGView7 = null;
            }
            fixedPAGView7.setLayoutParams(layoutParams);
            setBackgroundColor(Resource.INSTANCE.getColor(R$color.cb_feature_guide_dialog));
        }
        FixedPAGView fixedPAGView8 = this.pagSendFlower;
        if (fixedPAGView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagSendFlower");
            fixedPAGView8 = null;
        }
        fixedPAGView8.addListener(new PAGView.PAGViewListener() { // from class: com.tmall.campus.ui.widget.PAGPlayView.playPAG.1
            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationCancel(@Nullable PAGView view) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationRepeat(@Nullable PAGView view) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationStart(@Nullable PAGView view) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationUpdate(@Nullable PAGView view) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationEnd(@Nullable PAGView view) {
                Function0<Unit> onPAGPlayEndListener = PAGPlayView.this.getOnPAGPlayEndListener();
                if (onPAGPlayEndListener != null) {
                    onPAGPlayEndListener.invoke();
                }
            }
        });
        FixedPAGView fixedPAGView9 = this.pagSendFlower;
        if (fixedPAGView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagSendFlower");
        } else {
            fixedPAGView2 = fixedPAGView9;
        }
        PAGViewExtensionsKt.safePlay(fixedPAGView2);
    }
}
