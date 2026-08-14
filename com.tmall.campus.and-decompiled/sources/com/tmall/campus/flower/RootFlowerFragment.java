package com.tmall.campus.flower;

import androidx.fragment.app.FragmentActivity;
import com.tmall.campus.p1481ad.takuad.incentivead.TakuIncentiveAdManager;
import com.tmall.campus.webview.base.RootBrowserFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RootFlowerFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/flower/RootFlowerFragment;", "Lcom/tmall/campus/webview/base/RootBrowserFragment;", "()V", "isAdPreloaded", "", "delayPreloadAd", "", "pageFinished", "biz_flowers_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nRootFlowerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootFlowerFragment.kt\ncom/tmall/campus/flower/RootFlowerFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
public final class RootFlowerFragment extends RootBrowserFragment {
    public boolean isAdPreloaded;

    @Override // com.tmall.campus.webview.base.BrowserFragment
    public void pageFinished() {
        super.pageFinished();
        delayPreloadAd();
    }

    public final void delayPreloadAd() {
        if (this.isAdPreloaded) {
            return;
        }
        this.isAdPreloaded = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            TakuIncentiveAdManager.INSTANCE.preloadIncentiveAd("flowerTaskCenter", activity);
        }
    }
}
