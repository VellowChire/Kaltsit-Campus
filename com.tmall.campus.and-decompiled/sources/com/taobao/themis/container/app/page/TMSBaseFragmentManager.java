package com.taobao.themis.container.app.page;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.page.ITMSPage;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSBaseFragmentManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 42\u00020\u0001:\u00014B#\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b2\u00103J\u000f\u0010\u0003\u001a\u00020\u0002H$¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0004\"\u0004\b\u001b\u0010\u001cR&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00020\u001d8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010)\u001a\u00020(8\u0004X\u0084D¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010.\u001a\u00020-8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00065"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSBaseFragmentManager;", "", "Lcom/taobao/themis/container/app/page/TMSBaseFragment;", "createFragment", "()Lcom/taobao/themis/container/app/page/TMSBaseFragment;", "getReadyFragment", "", "release", "()V", "Landroidx/fragment/app/FragmentActivity;", "mActivity", "Landroidx/fragment/app/FragmentActivity;", "getMActivity", "()Landroid/support/v4/app/FragmentActivity;", "", "containerId", "I", "getContainerId", "()I", "Landroidx/fragment/app/FragmentManager;", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getMFragmentManager", "()Landroid/support/v4/app/FragmentManager;", "mReadyFragment", "Lcom/taobao/themis/container/app/page/TMSBaseFragment;", "getMReadyFragment", "setMReadyFragment", "(Lcom/taobao/themis/container/app/page/TMSBaseFragment;)V", "", "Lcom/taobao/themis/kernel/page/ITMSPage;", "mPageFragmentMap", "Ljava/util/Map;", "getMPageFragmentMap", "()Ljava/util/Map;", "Ljava/util/Deque;", "mFragmentStack", "Ljava/util/Deque;", "getMFragmentStack", "()Ljava/util/Deque;", "", "READY_TAG", "Ljava/lang/String;", "getREADY_TAG", "()Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicInteger;", "mReadyCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "getMReadyCounter", "()Ljava/util/concurrent/atomic/AtomicInteger;", "<init>", "(Landroid/support/v4/app/FragmentActivity;ILandroid/support/v4/app/FragmentManager;)V", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public abstract class TMSBaseFragmentManager {

    @NotNull
    public final String READY_TAG;
    public final int containerId;

    @NotNull
    public final FragmentActivity mActivity;

    @NotNull
    public final FragmentManager mFragmentManager;

    @NotNull
    public final Deque<TMSBaseFragment> mFragmentStack;

    @NotNull
    public final Map<ITMSPage, TMSBaseFragment> mPageFragmentMap;

    @NotNull
    public final AtomicInteger mReadyCounter;

    @Nullable
    public TMSBaseFragment mReadyFragment;

    @NotNull
    public abstract TMSBaseFragment createFragment();

    public TMSBaseFragmentManager(@NotNull FragmentActivity mActivity, int i, @NotNull FragmentManager mFragmentManager) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mFragmentManager, "mFragmentManager");
        this.mActivity = mActivity;
        this.containerId = i;
        this.mFragmentManager = mFragmentManager;
        this.mPageFragmentMap = new LinkedHashMap();
        this.mFragmentStack = new ArrayDeque();
        this.READY_TAG = "mReadyFragment";
        this.mReadyCounter = new AtomicInteger(0);
    }

    @NotNull
    public final FragmentActivity getMActivity() {
        return this.mActivity;
    }

    public final int getContainerId() {
        return this.containerId;
    }

    @NotNull
    public final FragmentManager getMFragmentManager() {
        return this.mFragmentManager;
    }

    @NotNull
    public final Map<ITMSPage, TMSBaseFragment> getMPageFragmentMap() {
        return this.mPageFragmentMap;
    }

    @NotNull
    public final Deque<TMSBaseFragment> getMFragmentStack() {
        return this.mFragmentStack;
    }

    @NotNull
    public TMSBaseFragment getReadyFragment() {
        TMSBaseFragment tMSBaseFragment = null;
        if (this.mReadyFragment != null) {
            String strStringPlus = Intrinsics.stringPlus(this.READY_TAG, Integer.valueOf(this.mReadyCounter.get()));
            TMSBaseFragment tMSBaseFragment2 = this.mReadyFragment;
            Intrinsics.checkNotNull(tMSBaseFragment2);
            if (Intrinsics.areEqual(strStringPlus, tMSBaseFragment2.getTag())) {
                TMSBaseFragment tMSBaseFragment3 = this.mReadyFragment;
                this.mReadyFragment = null;
                tMSBaseFragment = tMSBaseFragment3;
            }
        }
        if (tMSBaseFragment == null) {
            try {
                Fragment fragmentFindFragmentByTag = this.mFragmentManager.findFragmentByTag(Intrinsics.stringPlus(this.READY_TAG, Integer.valueOf(this.mReadyCounter.get())));
                if (fragmentFindFragmentByTag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.taobao.themis.container.app.page.TMSBaseFragment");
                }
                tMSBaseFragment = (TMSBaseFragment) fragmentFindFragmentByTag;
            } catch (Throwable th) {
                TMSLogger.m78604e("TMSFragmentManager", "getReadyFragment findFragmentByTag has Error", th);
            }
        }
        if (tMSBaseFragment != null) {
            this.mReadyCounter.incrementAndGet();
            return tMSBaseFragment;
        }
        return createFragment();
    }

    public void release() {
        this.mPageFragmentMap.clear();
        this.mFragmentStack.clear();
        this.mReadyFragment = null;
    }
}
