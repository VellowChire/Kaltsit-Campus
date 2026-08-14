package com.tmall.campus.p1499ui.widget.dialog;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DialogChain.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u001f\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/DialogChain;", "", "Lkotlin/Function0;", "", "handler", "setOnCompleteHandler", "(Lkotlin/jvm/functions/Function0;)V", "process", "()V", "clearAllInterceptors", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "Landroidx/fragment/app/Fragment;", IAKPopRender.RenderType.FRAGMENT, "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "", "index", "I", "", "Lcom/tmall/campus/ui/widget/dialog/IDialogInterceptor;", "mInterceptors", "Ljava/util/List;", "onCompleteHandler", "Lkotlin/jvm/functions/Function0;", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/fragment/app/Fragment;)V", "Companion", "Builder", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DialogChain {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public final AppCompatActivity activity;

    @Nullable
    public final Fragment fragment;
    public int index;

    @NotNull
    public List<IDialogInterceptor> mInterceptors = new ArrayList();

    @Nullable
    public Function0<Unit> onCompleteHandler;

    public DialogChain(@Nullable AppCompatActivity appCompatActivity, @Nullable Fragment fragment) {
        this.activity = appCompatActivity;
        this.fragment = fragment;
    }

    /* JADX INFO: compiled from: DialogChain.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/DialogChain$Companion;", "", "()V", "START_INDEX", "", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/ui/widget/dialog/DialogChain$Builder;", "initialCapacity", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @JvmStatic
        @NotNull
        public final Builder create(int initialCapacity) {
            return new Builder(initialCapacity);
        }
    }

    public final void setOnCompleteHandler(@Nullable Function0<Unit> handler) {
        this.onCompleteHandler = handler;
    }

    public final void process() {
        int i = this.index;
        if (i >= 0 && i < this.mInterceptors.size()) {
            int i2 = this.index;
            if (i2 == 0 || (i2 > 0 && this.mInterceptors.get(i2 - 1).getDismissed())) {
                List<IDialogInterceptor> list = this.mInterceptors;
                int i3 = this.index;
                this.index = i3 + 1;
                list.get(i3).intercept(this);
                return;
            }
            return;
        }
        if (i == this.mInterceptors.size()) {
            clearAllInterceptors();
        }
    }

    public final void clearAllInterceptors() {
        this.mInterceptors.clear();
        Function0<Unit> function0 = this.onCompleteHandler;
        if (function0 != null) {
            function0.invoke();
        }
        this.onCompleteHandler = null;
    }

    /* JADX INFO: compiled from: DialogChain.kt */
    @Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR+\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0010j\b\u0012\u0004\u0012\u00020\u0002`\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/DialogChain$Builder;", "", "Lcom/tmall/campus/ui/widget/dialog/IDialogInterceptor;", "interceptor", "addInterceptor", "(Lcom/tmall/campus/ui/widget/dialog/IDialogInterceptor;)Lcom/tmall/campus/ui/widget/dialog/DialogChain$Builder;", "Landroidx/fragment/app/Fragment;", IAKPopRender.RenderType.FRAGMENT, "attach", "(Landroidx/fragment/app/Fragment;)Lcom/tmall/campus/ui/widget/dialog/DialogChain$Builder;", "Lcom/tmall/campus/ui/widget/dialog/DialogChain;", "build", "()Lcom/tmall/campus/ui/widget/dialog/DialogChain;", "", "initialCapacity", "I", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "interceptors$delegate", "Lkotlin/Lazy;", "getInterceptors", "()Ljava/util/ArrayList;", "interceptors", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "Landroidx/fragment/app/Fragment;", "<init>", "(I)V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static class Builder {

        @Nullable
        public AppCompatActivity activity;

        @Nullable
        public Fragment fragment;
        public final int initialCapacity;

        /* JADX INFO: renamed from: interceptors$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy interceptors = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ArrayList<IDialogInterceptor>>() { // from class: com.tmall.campus.ui.widget.dialog.DialogChain$Builder$interceptors$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ArrayList<IDialogInterceptor> invoke() {
                return new ArrayList<>(this.this$0.initialCapacity);
            }
        });

        public Builder(int i) {
            this.initialCapacity = i;
        }

        public final ArrayList<IDialogInterceptor> getInterceptors() {
            return (ArrayList) this.interceptors.getValue();
        }

        @NotNull
        public final Builder addInterceptor(@NotNull IDialogInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            if (!getInterceptors().contains(interceptor)) {
                getInterceptors().add(interceptor);
            }
            return this;
        }

        @NotNull
        public final Builder attach(@NotNull Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.fragment = fragment;
            return this;
        }

        @NotNull
        public final DialogChain build() {
            DialogChain dialogChain = new DialogChain(this.activity, this.fragment);
            dialogChain.mInterceptors = getInterceptors();
            return dialogChain;
        }
    }
}
