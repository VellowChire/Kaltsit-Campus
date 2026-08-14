package com.tmall.campus.and.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tmall.campus.p1499ui.base.BaseFragment;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LazyFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b*\u0010\u000fJ\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u000fR \u0010\u0019\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/and/main/LazyFragment;", "Landroidx/fragment/app/Fragment;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "()V", "", "browseTaskId", "", "browseTime", "onLazyBrowseTaskStart", "(Ljava/lang/String;Ljava/lang/Integer;)V", "onDestroyView", "createRealFragment", "Ljava/lang/Class;", "targetFragmentClass", "Ljava/lang/Class;", "realFragment", "Landroidx/fragment/app/Fragment;", "getRealFragment", "()Landroidx/fragment/app/Fragment;", "setRealFragment", "(Landroidx/fragment/app/Fragment;)V", "", "isFragmentCreated", "Z", "isViewCreated", "Landroid/widget/FrameLayout;", "containerView", "Landroid/widget/FrameLayout;", "Ljava/lang/String;", "Ljava/lang/Integer;", "<init>", "Companion", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class LazyFragment extends Fragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String browseTaskId;

    @Nullable
    public Integer browseTime;

    @Nullable
    public FrameLayout containerView;
    public boolean isFragmentCreated;
    public boolean isViewCreated;

    @Nullable
    public Fragment realFragment;

    @Nullable
    public Class<? extends Fragment> targetFragmentClass;

    @Nullable
    public final Fragment getRealFragment() {
        return this.realFragment;
    }

    /* JADX INFO: compiled from: LazyFragment.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/and/main/LazyFragment$Companion;", "", "()V", "KEY_FRAGMENT_CLASS", "", "newInstance", "Lcom/tmall/campus/and/main/LazyFragment;", "fragmentClass", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final LazyFragment newInstance(@NotNull Class<? extends Fragment> fragmentClass) {
            Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
            LazyFragment lazyFragment = new LazyFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("fragment_class", fragmentClass);
            lazyFragment.setArguments(bundle);
            return lazyFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("fragment_class") : null;
        this.targetFragmentClass = serializable instanceof Class ? (Class) serializable : null;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.isViewCreated = true;
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setId(View.generateViewId());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.containerView = frameLayout;
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        createRealFragment();
    }

    public final void createRealFragment() {
        Class<? extends Fragment> cls;
        Fragment fragmentNewInstance;
        if (this.isFragmentCreated || (cls = this.targetFragmentClass) == null || !this.isViewCreated || this.containerView == null) {
            return;
        }
        if (cls != null) {
            try {
                fragmentNewInstance = cls.newInstance();
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        } else {
            fragmentNewInstance = null;
        }
        this.realFragment = fragmentNewInstance;
        if (fragmentNewInstance != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            FrameLayout frameLayout = this.containerView;
            if (frameLayout != null) {
                fragmentTransactionBeginTransaction.replace(frameLayout.getId(), fragmentNewInstance).commitAllowingStateLoss();
                this.isFragmentCreated = true;
                BaseFragment baseFragment = fragmentNewInstance instanceof BaseFragment ? (BaseFragment) fragmentNewInstance : null;
                if (baseFragment != null) {
                    baseFragment.onBrowseTaskStart(this.browseTaskId, this.browseTime);
                }
            }
        }
    }

    public final void onLazyBrowseTaskStart(@Nullable String browseTaskId, @Nullable Integer browseTime) {
        this.browseTaskId = browseTaskId;
        this.browseTime = browseTime;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.isViewCreated = false;
        this.isFragmentCreated = false;
        this.realFragment = null;
        this.containerView = null;
    }
}
