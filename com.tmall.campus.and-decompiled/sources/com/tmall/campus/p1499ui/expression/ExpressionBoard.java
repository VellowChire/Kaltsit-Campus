package com.tmall.campus.p1499ui.expression;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.expression.ExpressionFragment;
import com.tmall.campus.p1499ui.expression.bean.Expression;
import com.tmall.campus.p1499ui.expression.bean.ExpressionPackage;
import com.tmall.campus.p1499ui.expression.bean.RecentlyList;
import com.tmall.campus.p1499ui.widget.CenterImageSpan;
import com.tmall.campus.utils.BaseSoftKeyBoardHelper;
import com.tmall.campus.utils.extensions.ViewPager2ExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt___StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionBoard.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 D2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002DEB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u00020.J\u000e\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020\u0013J\u0018\u00102\u001a\u00020.2\u0006\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u001fH\u0002J\u0006\u00105\u001a\u00020.J\u0006\u00106\u001a\u00020.J\u0010\u00107\u001a\u00020.2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u00108\u001a\u00020\u0016J*\u00109\u001a\u00020.2\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u000bH\u0016J\b\u0010>\u001a\u00020.H\u0002J\u0016\u0010?\u001a\u00020.2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0006\u0010A\u001a\u00020.J\u0006\u0010B\u001a\u00020.J\b\u0010C\u001a\u00020.H\u0002R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000¨\u0006F"}, m86443d2 = {"Lcom/tmall/campus/ui/expression/ExpressionBoard;", "Landroid/widget/FrameLayout;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/ui/expression/bean/Expression;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/ui/expression/ExpressionBoard$FragmentAdapter;", "animatePeriod", "", "editTextWatcherMap", "", "Landroid/widget/EditText;", "Landroid/text/TextWatcher;", "haveRecentBoard", "", "getHaveRecentBoard", "()Z", "setHaveRecentBoard", "(Z)V", "ivDelete", "Landroid/widget/ImageView;", "packageList", "", "Lcom/tmall/campus/ui/expression/bean/ExpressionPackage;", "previewWebp", "getPreviewWebp", "setPreviewWebp", "recentBoardAdapter", "Lcom/tmall/campus/ui/expression/ExpressionAdapter;", "rlBoard", "Landroid/widget/RelativeLayout;", "rvRecentBoard", "Landroidx/recyclerview/widget/RecyclerView;", "tabLayout", "Lcom/tmall/campus/ui/expression/ExpressionTabLayout;", "vp", "Landroidx/viewpager2/widget/ViewPager2;", "animateHide", "", "animateShow", "bindEditText", "et", AtomString.ATOM_EXT_fill, "expression", "expressionPackage", AKConst.API_HIDE, "hideRecentBoard", "initView", "isShowingBoard", AtomString.ATOM_EXT_onClick, "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "setBoardHeight", "setPackageList", "tabContents", "show", "showRecentBoard", "updateRecentExpression", "Companion", "FragmentAdapter", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nExpressionBoard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpressionBoard.kt\ncom/tmall/campus/ui/expression/ExpressionBoard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 6 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,332:1\n294#2:333\n252#2:334\n252#2:337\n1855#3,2:335\n1#4:338\n75#5,2:339\n28#6:341\n*S KotlinDebug\n*F\n+ 1 ExpressionBoard.kt\ncom/tmall/campus/ui/expression/ExpressionBoard\n*L\n175#1:333\n199#1:334\n253#1:337\n232#1:335,2\n305#1:339,2\n305#1:341\n*E\n"})
public final class ExpressionBoard extends FrameLayout implements BaseQuickAdapter.OnItemClickListener<Expression> {
    public FragmentAdapter adapter;
    public final long animatePeriod;

    @NotNull
    public final Map<EditText, TextWatcher> editTextWatcherMap;
    public boolean haveRecentBoard;
    public ImageView ivDelete;

    @Nullable
    public List<ExpressionPackage> packageList;
    public boolean previewWebp;

    @Nullable
    public ExpressionAdapter recentBoardAdapter;
    public RelativeLayout rlBoard;
    public RecyclerView rvRecentBoard;
    public ExpressionTabLayout tabLayout;
    public ViewPager2 vp;

    public final boolean getHaveRecentBoard() {
        return this.haveRecentBoard;
    }

    public final void setHaveRecentBoard(boolean z) {
        this.haveRecentBoard = z;
    }

    public final boolean getPreviewWebp() {
        return this.previewWebp;
    }

    public final void setPreviewWebp(boolean z) {
        this.previewWebp = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionBoard(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionBoard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressionBoard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.editTextWatcherMap = new LinkedHashMap();
        this.animatePeriod = 100L;
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_emoji_board, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tab_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tabLayout = (ExpressionTabLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.f71523vp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.vp = (ViewPager2) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_delete);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivDelete = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.rl_board);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.rlBoard = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.rv_recent_board);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.rvRecentBoard = (RecyclerView) viewFindViewById5;
        Intrinsics.checkNotNull(viewInflate);
        Activity hostActivity = ViewExtensionsKt.getHostActivity(viewInflate);
        ImageView imageView = null;
        FragmentActivity fragmentActivity = hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null;
        if (fragmentActivity == null) {
            return;
        }
        this.adapter = new FragmentAdapter(this, fragmentActivity);
        ViewPager2 viewPager2 = this.vp;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vp");
            viewPager2 = null;
        }
        FragmentAdapter fragmentAdapter = this.adapter;
        if (fragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            fragmentAdapter = null;
        }
        viewPager2.setAdapter(fragmentAdapter);
        ExpressionManager expressionManager = ExpressionManager.INSTANCE;
        this.recentBoardAdapter = new ExpressionAdapter(expressionManager.getDefaultPackage(), true);
        RecyclerView recyclerView = this.rvRecentBoard;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecentBoard");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.recentBoardAdapter);
        RecyclerView recyclerView2 = this.rvRecentBoard;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecentBoard");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new RecentlyLayoutManager(context));
        ExpressionAdapter expressionAdapter = this.recentBoardAdapter;
        if (expressionAdapter != null) {
            expressionAdapter.setOnItemClickListener(this);
        }
        setPackageList(expressionManager.getPackageList());
        ExpressionTabLayout expressionTabLayout = this.tabLayout;
        if (expressionTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            expressionTabLayout = null;
        }
        ViewPager2 viewPager22 = this.vp;
        if (viewPager22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vp");
            viewPager22 = null;
        }
        expressionTabLayout.setUpWithViewPager2(viewPager22);
        ImageView imageView2 = this.ivDelete;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDelete");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.expression.ExpressionBoard$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExpressionBoard.initView$lambda$2$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$2$lambda$1(ExpressionBoard this$0, View view) {
        Object next;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator<T> it = this$0.editTextWatcherMap.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((EditText) next).isFocused()) {
                    break;
                }
            }
        }
        EditText editText = (EditText) next;
        if (editText == null) {
            editText = (EditText) CollectionsKt___CollectionsKt.firstOrNull(this$0.editTextWatcherMap.keySet());
        }
        if (editText != null) {
            editText.removeTextChangedListener(this$0.editTextWatcherMap.get(editText));
        }
        if (editText != null) {
            editText.dispatchKeyEvent(new KeyEvent(0, 67));
        }
        if (editText != null) {
            editText.addTextChangedListener(this$0.editTextWatcherMap.get(editText));
        }
    }

    private final void setPackageList(List<ExpressionPackage> tabContents) {
        this.packageList = tabContents;
        ExpressionTabLayout expressionTabLayout = this.tabLayout;
        if (expressionTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            expressionTabLayout = null;
        }
        expressionTabLayout.setTabContentList(tabContents);
    }

    public final void bindEditText(@NotNull final EditText et) {
        Intrinsics.checkNotNullParameter(et, "et");
        TextWatcher textWatcher = new TextWatcher() { // from class: com.tmall.campus.ui.expression.ExpressionBoard$bindEditText$textWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x004c A[Catch: Exception -> 0x002c, TryCatch #0 {Exception -> 0x002c, blocks: (B:5:0x0008, B:9:0x001e, B:12:0x0025, B:27:0x0047, B:29:0x004c, B:30:0x0050, B:33:0x005a, B:36:0x0061, B:40:0x006b, B:43:0x0072, B:45:0x0078, B:46:0x007b, B:48:0x0080, B:49:0x008f, B:18:0x0031, B:21:0x0038, B:23:0x003e, B:25:0x0043), top: B:54:0x0008 }] */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0080 A[Catch: Exception -> 0x002c, TryCatch #0 {Exception -> 0x002c, blocks: (B:5:0x0008, B:9:0x001e, B:12:0x0025, B:27:0x0047, B:29:0x004c, B:30:0x0050, B:33:0x005a, B:36:0x0061, B:40:0x006b, B:43:0x0072, B:45:0x0078, B:46:0x007b, B:48:0x0080, B:49:0x008f, B:18:0x0031, B:21:0x0038, B:23:0x003e, B:25:0x0043), top: B:54:0x0008 }] */
            /* JADX WARN: Removed duplicated region for block: B:61:0x007e A[EDGE_INSN: B:61:0x007e->B:47:0x007e BREAK  A[LOOP:1: B:31:0x0056->B:46:0x007b], SYNTHETIC] */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                int i;
                int i2;
                int i3;
                int iMin;
                Character orNull;
                Character orNull2;
                Character orNull3;
                if (count == 0) {
                    return;
                }
                et.removeTextChangedListener(this);
                try {
                    int selectionEnd = et.getSelectionEnd();
                    int iMax = Math.max(0, start - 10);
                    if (iMax <= start) {
                        i = start;
                        while (true) {
                            if (s == null) {
                                if (s != null && (orNull3 = StringsKt___StringsKt.getOrNull(s, i)) != null && orNull3.charValue() == ']') {
                                    i++;
                                    break;
                                }
                                if (i == iMax) {
                                    break;
                                } else {
                                    i--;
                                }
                            } else {
                                Character orNull4 = StringsKt___StringsKt.getOrNull(s, i);
                                if (orNull4 != null && orNull4.charValue() == '[') {
                                    break;
                                }
                            }
                        }
                        i = start;
                        i2 = start + count;
                        i3 = i2 - 1;
                        iMin = Math.min(s != null ? s.length() : 0, i2 + 10);
                        while (true) {
                            if (i3 < iMin) {
                                if (s != null && (orNull2 = StringsKt___StringsKt.getOrNull(s, i3)) != null && orNull2.charValue() == '[') {
                                    i2 = i3;
                                    break;
                                }
                                if (s != null && (orNull = StringsKt___StringsKt.getOrNull(s, i3)) != null && orNull.charValue() == ']') {
                                    i2 = i3 + 1;
                                    break;
                                }
                                i3++;
                            } else {
                                break;
                            }
                        }
                        if (i < i2) {
                            ExpressionManager expressionManager = ExpressionManager.INSTANCE;
                            EditText editText = et;
                            expressionManager.replaceText(editText, i, i2, editText.getText().subSequence(i, i2));
                        }
                        et.setSelection(selectionEnd);
                    } else {
                        i = start;
                        i2 = start + count;
                        i3 = i2 - 1;
                        iMin = Math.min(s != null ? s.length() : 0, i2 + 10);
                        while (true) {
                            if (i3 < iMin) {
                            }
                            i3++;
                        }
                        if (i < i2) {
                        }
                        et.setSelection(selectionEnd);
                    }
                } catch (Exception e) {
                    Logger.e$default(Logger.INSTANCE, "ExpressionBoard", "replaceText error " + e.getMessage(), null, 4, null);
                }
                et.addTextChangedListener(this);
            }
        };
        this.editTextWatcherMap.put(et, textWatcher);
        et.addTextChangedListener(textWatcher);
    }

    public final void show() {
        ViewExtensionsKt.visible(this);
        setBoardHeight();
        RelativeLayout relativeLayout = this.rlBoard;
        RecyclerView recyclerView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout = null;
        }
        ViewExtensionsKt.visible(relativeLayout);
        RecyclerView recyclerView2 = this.rvRecentBoard;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecentBoard");
        } else {
            recyclerView = recyclerView2;
        }
        ViewExtensionsKt.gone(recyclerView);
        updateRecentExpression();
    }

    public final void animateShow() {
        ViewExtensionsKt.visible(this);
        setBoardHeight();
        RelativeLayout relativeLayout = this.rlBoard;
        RecyclerView recyclerView = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout = null;
        }
        if (relativeLayout.getVisibility() == 8) {
            RelativeLayout relativeLayout2 = this.rlBoard;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
                relativeLayout2 = null;
            }
            final int i = relativeLayout2.getLayoutParams().height;
            if (i > 0) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
                valueAnimatorOfInt.setDuration(this.animatePeriod);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.ui.expression.ExpressionBoard$$ExternalSyntheticLambda0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ExpressionBoard.animateShow$lambda$4$lambda$3(this.f$0, i, valueAnimator);
                    }
                });
                valueAnimatorOfInt.start();
            }
        }
        RelativeLayout relativeLayout3 = this.rlBoard;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout3 = null;
        }
        ViewExtensionsKt.visible(relativeLayout3);
        RecyclerView recyclerView2 = this.rvRecentBoard;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecentBoard");
        } else {
            recyclerView = recyclerView2;
        }
        ViewExtensionsKt.gone(recyclerView);
        updateRecentExpression();
    }

    public static final void animateShow$lambda$4$lambda$3(ExpressionBoard this$0, int i, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.rlBoard;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout = null;
        }
        relativeLayout.getLayoutParams().height = (int) (i * valueAnimator.getAnimatedFraction());
        RelativeLayout relativeLayout3 = this$0.rlBoard;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout3 = null;
        }
        RelativeLayout relativeLayout4 = this$0.rlBoard;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
        } else {
            relativeLayout2 = relativeLayout4;
        }
        relativeLayout3.setLayoutParams(relativeLayout2.getLayoutParams());
    }

    public final void hide() {
        RelativeLayout relativeLayout = this.rlBoard;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout = null;
        }
        ViewExtensionsKt.gone(relativeLayout);
    }

    public final void animateHide() {
        RelativeLayout relativeLayout = this.rlBoard;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout = null;
        }
        final int i = relativeLayout.getLayoutParams().height;
        RelativeLayout relativeLayout3 = this.rlBoard;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout3 = null;
        }
        if (relativeLayout3.getVisibility() == 0) {
            if (i > 0) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
                valueAnimatorOfInt.setDuration(this.animatePeriod);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.ui.expression.ExpressionBoard$$ExternalSyntheticLambda2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ExpressionBoard.animateHide$lambda$6$lambda$5(this.f$0, i, valueAnimator);
                    }
                });
                valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.ui.expression.ExpressionBoard$animateHide$1$2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(@NotNull Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        RelativeLayout relativeLayout4 = this.this$0.rlBoard;
                        RelativeLayout relativeLayout5 = null;
                        if (relativeLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
                            relativeLayout4 = null;
                        }
                        ViewExtensionsKt.gone(relativeLayout4);
                        RelativeLayout relativeLayout6 = this.this$0.rlBoard;
                        if (relativeLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
                            relativeLayout6 = null;
                        }
                        relativeLayout6.getLayoutParams().height = i;
                        RelativeLayout relativeLayout7 = this.this$0.rlBoard;
                        if (relativeLayout7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
                            relativeLayout7 = null;
                        }
                        RelativeLayout relativeLayout8 = this.this$0.rlBoard;
                        if (relativeLayout8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
                        } else {
                            relativeLayout5 = relativeLayout8;
                        }
                        relativeLayout7.setLayoutParams(relativeLayout5.getLayoutParams());
                    }
                });
                valueAnimatorOfInt.start();
                return;
            }
            RelativeLayout relativeLayout4 = this.rlBoard;
            if (relativeLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            } else {
                relativeLayout2 = relativeLayout4;
            }
            ViewExtensionsKt.gone(relativeLayout2);
        }
    }

    public static final void animateHide$lambda$6$lambda$5(ExpressionBoard this$0, int i, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RelativeLayout relativeLayout = this$0.rlBoard;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout = null;
        }
        relativeLayout.getLayoutParams().height = (int) (i * (1 - valueAnimator.getAnimatedFraction()));
        RelativeLayout relativeLayout3 = this$0.rlBoard;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            relativeLayout3 = null;
        }
        RelativeLayout relativeLayout4 = this$0.rlBoard;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
        } else {
            relativeLayout2 = relativeLayout4;
        }
        relativeLayout3.setLayoutParams(relativeLayout2.getLayoutParams());
    }

    public final void showRecentBoard() {
        List<Expression> arrayList;
        List<Expression> expressionList;
        RecentlyList<Expression> recentList;
        if (this.haveRecentBoard) {
            ArrayList arrayList2 = new ArrayList();
            try {
                ExpressionPackage defaultPackage = ExpressionManager.INSTANCE.getDefaultPackage();
                if (defaultPackage == null || (recentList = defaultPackage.getRecentList()) == null || (arrayList = recentList.toList()) == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList2.addAll(arrayList);
                if (arrayList2.size() < 10 && defaultPackage != null && (expressionList = defaultPackage.getExpressionList()) != null) {
                    for (Expression expression : expressionList) {
                        if (expression != null && !arrayList2.contains(expression) && arrayList2.size() < 10) {
                            arrayList2.add(expression);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            ExpressionAdapter expressionAdapter = this.recentBoardAdapter;
            if (expressionAdapter != null) {
                expressionAdapter.submitList(arrayList2);
            }
            RecyclerView recyclerView = this.rvRecentBoard;
            RelativeLayout relativeLayout = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvRecentBoard");
                recyclerView = null;
            }
            ViewExtensionsKt.visible(recyclerView);
            RelativeLayout relativeLayout2 = this.rlBoard;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
            } else {
                relativeLayout = relativeLayout2;
            }
            ViewExtensionsKt.gone(relativeLayout);
        }
    }

    public final void hideRecentBoard() {
        RecyclerView recyclerView = this.rvRecentBoard;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecentBoard");
            recyclerView = null;
        }
        ViewExtensionsKt.gone(recyclerView);
    }

    public final boolean isShowingBoard() {
        if (getVisibility() == 0) {
            RelativeLayout relativeLayout = this.rlBoard;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
                relativeLayout = null;
            }
            if (relativeLayout.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    private final void updateRecentExpression() {
        FragmentManager supportFragmentManager;
        Activity hostActivity = ViewExtensionsKt.getHostActivity(this);
        FragmentActivity fragmentActivity = hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null;
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        ViewPager2 viewPager2 = this.vp;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vp");
            viewPager2 = null;
        }
        Fragment currentFragment = ViewPager2ExtensionsKt.getCurrentFragment(viewPager2, supportFragmentManager);
        ExpressionFragment expressionFragment = currentFragment instanceof ExpressionFragment ? (ExpressionFragment) currentFragment : null;
        if (expressionFragment != null) {
            expressionFragment.updateRecentExpression();
        }
    }

    public final void setBoardHeight() {
        int keyboardHeight = BaseSoftKeyBoardHelper.INSTANCE.getKeyboardHeight();
        if (keyboardHeight > 0) {
            RelativeLayout relativeLayout = this.rlBoard;
            RelativeLayout relativeLayout2 = null;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
                relativeLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            if (layoutParams.height != keyboardHeight) {
                layoutParams.height = keyboardHeight;
                RelativeLayout relativeLayout3 = this.rlBoard;
                if (relativeLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rlBoard");
                } else {
                    relativeLayout2 = relativeLayout3;
                }
                relativeLayout2.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: compiled from: ExpressionBoard.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/ui/expression/ExpressionBoard$FragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "()I", "position", "Lcom/tmall/campus/ui/expression/ExpressionFragment;", "createFragment", "(I)Lcom/tmall/campus/ui/expression/ExpressionFragment;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "<init>", "(Lcom/tmall/campus/ui/expression/ExpressionBoard;Landroidx/fragment/app/FragmentActivity;)V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class FragmentAdapter extends FragmentStateAdapter {
        public final /* synthetic */ ExpressionBoard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FragmentAdapter(@NotNull ExpressionBoard expressionBoard, FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            this.this$0 = expressionBoard;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List list = this.this$0.packageList;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public ExpressionFragment createFragment(int position) {
            ExpressionFragment.Companion companion = ExpressionFragment.INSTANCE;
            List list = this.this$0.packageList;
            ExpressionFragment expressionFragmentNewInstance = companion.newInstance(list != null ? (ExpressionPackage) CollectionsKt___CollectionsKt.getOrNull(list, position) : null);
            final ExpressionBoard expressionBoard = this.this$0;
            expressionFragmentNewInstance.setOnSelect(new Function2<Expression, ExpressionPackage, Unit>() { // from class: com.tmall.campus.ui.expression.ExpressionBoard$FragmentAdapter$createFragment$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(Expression expression, ExpressionPackage expressionPackage) {
                    invoke2(expression, expressionPackage);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Expression expression, @NotNull ExpressionPackage expressionPackage) {
                    Intrinsics.checkNotNullParameter(expression, "expression");
                    Intrinsics.checkNotNullParameter(expressionPackage, "expressionPackage");
                    expressionBoard.fill(expression, expressionPackage);
                }
            });
            expressionFragmentNewInstance.setPreviewWebp(this.this$0.getPreviewWebp());
            return expressionFragmentNewInstance;
        }
    }

    public final void fill(Expression expression, ExpressionPackage expressionPackage) {
        Object next;
        String name;
        Iterator<T> it = this.editTextWatcherMap.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((EditText) next).isFocused()) {
                    break;
                }
            }
        }
        EditText editText = (EditText) next;
        if (editText == null) {
            editText = (EditText) CollectionsKt___CollectionsKt.firstOrNull(this.editTextWatcherMap.keySet());
        }
        String code = expressionPackage.getCode();
        if (code == null || code.length() == 0 || (name = expression.getName()) == null || name.length() == 0 || editText == null) {
            return;
        }
        String str = '[' + expression.getName() + ']';
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(expression.getCoverPath());
        if (bitmapDecodeFile != null) {
            try {
                int textSize = (int) (((double) editText.getTextSize()) * 1.3d);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, textSize, textSize, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(this, width, height, filter)");
                Resources resources = getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapCreateScaledBitmap);
                bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
                CenterImageSpan centerImageSpan = new CenterImageSpan(bitmapDrawable);
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(centerImageSpan, 0, spannableString.length(), 33);
                int selectionStart = editText.getSelectionStart();
                editText.getText().replace(selectionStart, editText.getSelectionEnd(), spannableString);
                if (!editText.hasFocus()) {
                    editText.requestFocus();
                }
                editText.setSelection(selectionStart + spannableString.length());
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ExpressionBoard", "fill error: " + e.getMessage(), null, 4, null);
            }
        }
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<Expression, ?> adapter, @NotNull View view, int position) {
        ExpressionPackage defaultPackage;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Expression item = adapter.getItem(position);
        if (item == null || (defaultPackage = ExpressionManager.INSTANCE.getDefaultPackage()) == null) {
            return;
        }
        fill(item, defaultPackage);
        defaultPackage.addRecent(item);
    }
}
