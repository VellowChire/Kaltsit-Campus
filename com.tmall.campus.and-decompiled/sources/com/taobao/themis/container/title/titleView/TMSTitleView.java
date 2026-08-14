package com.taobao.themis.container.title.titleView;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.R$layout;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.container.p1474ui.titlebar.Action;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSScreenUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSTitleView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101B\u0019\b\u0016\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b0\u00104B!\b\u0016\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u00020\t¢\u0006\u0004\b0\u00106J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00067"}, m86443d2 = {"Lcom/taobao/themis/container/title/titleView/TMSTitleView;", "Landroid/widget/RelativeLayout;", "", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "Landroid/graphics/drawable/Drawable;", "getBackgroundDrawable", "()Landroid/graphics/drawable/Drawable;", "", "alpha", "", "setTitleViewAlpha", "(I)V", "", "Lcom/taobao/themis/kernel/container/ui/titlebar/Action;", "getActions", "()Ljava/util/List;", "drawable", "setTitleBarBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "color", "setTitleBarBackgroundColor", "setTitleBarAlpha", "Lcom/taobao/themis/kernel/container/Window$Theme;", "style", "setStyle", "(Lcom/taobao/themis/kernel/container/Window$Theme;)V", "getTitleViewHeight", "()I", "Landroid/view/ViewGroup;", "mLeftPanel", "Landroid/view/ViewGroup;", "mCenterLeftPanel", "mCenterPanel", "mCenterRightPanel", "mRightPanel", "", "mActions", "Ljava/util/List;", "mBgDrawable", "Landroid/graphics/drawable/Drawable;", "mAlpha", "I", "mTextStyle", "Lcom/taobao/themis/kernel/container/Window$Theme;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", AtomString.ATOM_EXT_attr, "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSTitleView extends RelativeLayout {

    @NotNull
    public final List<Action> mActions;
    public int mAlpha;

    @Nullable
    public Drawable mBgDrawable;

    @NotNull
    public final ViewGroup mCenterLeftPanel;

    @NotNull
    public final ViewGroup mCenterPanel;

    @NotNull
    public final ViewGroup mCenterRightPanel;

    @NotNull
    public final ViewGroup mLeftPanel;

    @NotNull
    public final ViewGroup mRightPanel;

    @NotNull
    public Window.Theme mTextStyle;

    @NotNull
    public View getContentView() {
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TMSTitleView(@NotNull Context context) {
        int statusBarHeight;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mActions = new CopyOnWriteArrayList();
        this.mAlpha = 255;
        this.mTextStyle = Window.Theme.LIGHT;
        setId(R$id.tms_title_bar);
        View.inflate(getContext(), R$layout.tms_titlebar, this);
        int i = getContext().getResources().getConfiguration().orientation;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        TMSInstance tMSInstanceExtKt = TMSInstanceExtKt.getInstance(context2);
        if (TMSConfigUtils.enableGameLandScapeTitleBarHeight()) {
            if ((tMSInstanceExtKt == null ? null : tMSInstanceExtKt.getSolutionType()) == TMSSolutionType.MINIGAME && i == 2) {
                setLayoutParams(new RelativeLayout.LayoutParams(-1, TMSScreenUtils.dip2px(getContext(), 44.0f) + TMSScreenUtils.dip2px(getContext(), 12.0f)));
                statusBarHeight = TMSScreenUtils.dip2px(getContext(), 12.0f);
            }
        } else {
            setLayoutParams(new RelativeLayout.LayoutParams(-1, TMSScreenUtils.dip2px(getContext(), 44.0f) + TMSScreenUtils.getStatusBarHeight(getContext())));
            statusBarHeight = TMSScreenUtils.getStatusBarHeight(getContext());
        }
        setTitleBarBackgroundColor(-1);
        if (i != 2) {
            String fromSystemProperties = TMSCommonUtils.getFromSystemProperties("ro.miui.notch");
            Intrinsics.checkNotNullExpressionValue(fromSystemProperties, "getFromSystemProperties(\"ro.miui.notch\")");
            if (Intrinsics.areEqual("1", fromSystemProperties)) {
                statusBarHeight -= TMSScreenUtils.dip2px(getContext(), 3.0f);
            }
        }
        setPadding(0, statusBarHeight, 0, 0);
        View viewFindViewById = findViewById(R$id.left_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.left_panel)");
        this.mLeftPanel = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.center_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.center_panel)");
        this.mCenterPanel = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.center_left_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.center_left_panel)");
        this.mCenterLeftPanel = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.center_right_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.center_right_panel)");
        this.mCenterRightPanel = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.right_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.right_panel)");
        this.mRightPanel = (ViewGroup) viewFindViewById5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TMSTitleView(@NotNull Context context, @NotNull AttributeSet attr) {
        int statusBarHeight;
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.mActions = new CopyOnWriteArrayList();
        this.mAlpha = 255;
        this.mTextStyle = Window.Theme.LIGHT;
        setId(R$id.tms_title_bar);
        View.inflate(getContext(), R$layout.tms_titlebar, this);
        int i = getContext().getResources().getConfiguration().orientation;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        TMSInstance tMSInstanceExtKt = TMSInstanceExtKt.getInstance(context2);
        if (TMSConfigUtils.enableGameLandScapeTitleBarHeight()) {
            if ((tMSInstanceExtKt == null ? null : tMSInstanceExtKt.getSolutionType()) == TMSSolutionType.MINIGAME && i == 2) {
                setLayoutParams(new RelativeLayout.LayoutParams(-1, TMSScreenUtils.dip2px(getContext(), 44.0f) + TMSScreenUtils.dip2px(getContext(), 12.0f)));
                statusBarHeight = TMSScreenUtils.dip2px(getContext(), 12.0f);
            }
        } else {
            setLayoutParams(new RelativeLayout.LayoutParams(-1, TMSScreenUtils.dip2px(getContext(), 44.0f) + TMSScreenUtils.getStatusBarHeight(getContext())));
            statusBarHeight = TMSScreenUtils.getStatusBarHeight(getContext());
        }
        setTitleBarBackgroundColor(-1);
        if (i != 2) {
            String fromSystemProperties = TMSCommonUtils.getFromSystemProperties("ro.miui.notch");
            Intrinsics.checkNotNullExpressionValue(fromSystemProperties, "getFromSystemProperties(\"ro.miui.notch\")");
            if (Intrinsics.areEqual("1", fromSystemProperties)) {
                statusBarHeight -= TMSScreenUtils.dip2px(getContext(), 3.0f);
            }
        }
        setPadding(0, statusBarHeight, 0, 0);
        View viewFindViewById = findViewById(R$id.left_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.left_panel)");
        this.mLeftPanel = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.center_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.center_panel)");
        this.mCenterPanel = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.center_left_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.center_left_panel)");
        this.mCenterLeftPanel = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.center_right_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.center_right_panel)");
        this.mCenterRightPanel = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.right_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.right_panel)");
        this.mRightPanel = (ViewGroup) viewFindViewById5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TMSTitleView(@NotNull Context context, @NotNull AttributeSet attr, int i) {
        int statusBarHeight;
        super(context, attr, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.mActions = new CopyOnWriteArrayList();
        this.mAlpha = 255;
        this.mTextStyle = Window.Theme.LIGHT;
        setId(R$id.tms_title_bar);
        View.inflate(getContext(), R$layout.tms_titlebar, this);
        int i2 = getContext().getResources().getConfiguration().orientation;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        TMSInstance tMSInstanceExtKt = TMSInstanceExtKt.getInstance(context2);
        if (TMSConfigUtils.enableGameLandScapeTitleBarHeight()) {
            if ((tMSInstanceExtKt == null ? null : tMSInstanceExtKt.getSolutionType()) == TMSSolutionType.MINIGAME && i2 == 2) {
                setLayoutParams(new RelativeLayout.LayoutParams(-1, TMSScreenUtils.dip2px(getContext(), 44.0f) + TMSScreenUtils.dip2px(getContext(), 12.0f)));
                statusBarHeight = TMSScreenUtils.dip2px(getContext(), 12.0f);
            }
        } else {
            setLayoutParams(new RelativeLayout.LayoutParams(-1, TMSScreenUtils.dip2px(getContext(), 44.0f) + TMSScreenUtils.getStatusBarHeight(getContext())));
            statusBarHeight = TMSScreenUtils.getStatusBarHeight(getContext());
        }
        setTitleBarBackgroundColor(-1);
        if (i2 != 2) {
            String fromSystemProperties = TMSCommonUtils.getFromSystemProperties("ro.miui.notch");
            Intrinsics.checkNotNullExpressionValue(fromSystemProperties, "getFromSystemProperties(\"ro.miui.notch\")");
            if (Intrinsics.areEqual("1", fromSystemProperties)) {
                statusBarHeight -= TMSScreenUtils.dip2px(getContext(), 3.0f);
            }
        }
        setPadding(0, statusBarHeight, 0, 0);
        View viewFindViewById = findViewById(R$id.left_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.left_panel)");
        this.mLeftPanel = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.center_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.center_panel)");
        this.mCenterPanel = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.center_left_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.center_left_panel)");
        this.mCenterLeftPanel = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.center_right_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(R.id.center_right_panel)");
        this.mCenterRightPanel = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.right_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(R.id.right_panel)");
        this.mRightPanel = (ViewGroup) viewFindViewById5;
    }

    @Nullable
    /* JADX INFO: renamed from: getBackgroundDrawable, reason: from getter */
    public Drawable getMBgDrawable() {
        return this.mBgDrawable;
    }

    public final void setTitleViewAlpha(int alpha) {
        this.mAlpha = alpha;
        Drawable drawable = this.mBgDrawable;
        if (drawable == null) {
            return;
        }
        drawable.setAlpha(alpha);
    }

    @NotNull
    public List<Action> getActions() {
        return this.mActions;
    }

    public void setTitleBarBackgroundDrawable(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        drawable.setAlpha(this.mAlpha);
        this.mBgDrawable = drawable;
        setBackground(drawable);
    }

    public void setTitleBarBackgroundColor(int color) {
        ColorDrawable colorDrawable = new ColorDrawable(color);
        colorDrawable.setAlpha(this.mAlpha);
        this.mBgDrawable = colorDrawable;
        setBackground(colorDrawable);
    }

    public void setTitleBarAlpha(int alpha) {
        this.mAlpha = alpha;
        Drawable drawable = this.mBgDrawable;
        if (drawable == null) {
            return;
        }
        drawable.setAlpha(alpha);
    }

    public void setStyle(@NotNull Window.Theme style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.mTextStyle = style;
        Iterator<Action> it = this.mActions.iterator();
        while (it.hasNext()) {
            it.next().setStyle(style);
        }
    }

    public int getTitleViewHeight() {
        return getLayoutParams().height;
    }
}
