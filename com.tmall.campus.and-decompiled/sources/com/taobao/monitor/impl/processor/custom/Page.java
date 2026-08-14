package com.taobao.monitor.impl.processor.custom;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.procedure.IPage;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class Page implements IPage {
    public WeakReference<Activity> activityRef;
    public WeakReference<Fragment> fragmentRef;
    public String groupRelatedId;
    public String lastJumpSchemaUrl;
    public IPage.PageLifecycleCallback lifecycle;
    public WeakReference<View> masterView;
    public long navStartTime;
    public boolean needPageLoadCalculate;
    public IPage.PageRenderStandard pageRenderStandard;
    public WeakReference<View> pageRootView;
    public WeakReference<Window> pageWindow;
    public IPage parentPage;
    public BasePageProcessor processor;
    public long totalScrollDuration;
    public final String pageSession = String.valueOf(System.nanoTime());
    public String pageName = null;
    public String fullPageName = null;
    public String pageUrl = null;
    public volatile boolean isFinishing = false;
    public final AtomicLong pageOnCreateTime = new AtomicLong(-1);
    public final AtomicLong firstFrameTime = new AtomicLong(-1);
    public final AtomicInteger frameMetricsCount = new AtomicInteger(0);
    public final AtomicInteger frameMetricsDropCount = new AtomicInteger(0);
    public final AtomicInteger scrollFrameMetricsCount = new AtomicInteger(0);
    public final AtomicInteger blockFrameMetricsCount = new AtomicInteger(0);
    public final AtomicInteger frozenFrameMetricsCount = new AtomicInteger(0);
    public final Map<String, Integer> mainBlockFrameCauses = new ConcurrentHashMap();
    public final Map<String, Integer> importantBlockFrameCauses = new ConcurrentHashMap();
    public final LruCache<WeakReference<View>, IPage.IFspBackCalculator> fspBackCalculators = new LruCache<>(20);
    public int width = ViewUtils.screenWidth;
    public int height = ViewUtils.screenHeight;

    @Nullable
    public View getPageRootView() {
        Window window;
        WeakReference<View> weakReference = this.pageRootView;
        if (weakReference != null) {
            return weakReference.get();
        }
        WeakReference<Window> weakReference2 = this.pageWindow;
        if (weakReference2 == null || (window = weakReference2.get()) == null) {
            return null;
        }
        return window.getDecorView();
    }

    public void setPageRootView(View view) {
        if (view == null) {
            return;
        }
        this.pageRootView = new WeakReference<>(view);
    }

    public Window getWindow() {
        Window window;
        FragmentActivity activity;
        Window window2;
        Window window3;
        Window window4;
        WeakReference<Window> weakReference = this.pageWindow;
        if (weakReference != null && (window4 = weakReference.get()) != null) {
            return window4;
        }
        Activity activity2 = getActivity();
        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
            setPageWindow(window3);
            return window3;
        }
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (window2 = activity.getWindow()) != null) {
            setPageWindow(window2);
            return window2;
        }
        View pageRootView = getPageRootView();
        if (pageRootView == null) {
            return null;
        }
        Context context = pageRootView.getContext();
        if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null) {
            return null;
        }
        setPageWindow(window);
        return window;
    }

    public void setPageWindow(Window window) {
        if (window == null) {
            return;
        }
        this.pageWindow = new WeakReference<>(window);
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public String getPageSession() {
        return this.pageSession;
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageLifecycleCallback getPageLifecycleCallback() {
        return this.lifecycle;
    }

    public void setLifecycle(@NonNull IPage.PageLifecycleCallback pageLifecycleCallback) {
        this.lifecycle = pageLifecycleCallback;
    }

    public void setProcessor(@NonNull BasePageProcessor basePageProcessor) {
        this.processor = basePageProcessor;
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageBeginStandard getPageBeginStandard() {
        return this.processor;
    }

    public void setPageRenderStandard(IPage.PageRenderStandard pageRenderStandard) {
        this.pageRenderStandard = pageRenderStandard;
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageDataSetter getPageDataSetter() {
        return this.processor;
    }

    public WeakReference<View> getMasterView() {
        return this.masterView;
    }

    @Override // com.taobao.monitor.procedure.IPage
    @Nullable
    public String getPageName() {
        return this.pageName;
    }

    @Override // com.taobao.monitor.procedure.IPage
    public void setFspBackCalculator(@NonNull View view, @NonNull IPage.IFspBackCalculator iFspBackCalculator) {
        this.fspBackCalculators.put(new WeakReference<>(view), iFspBackCalculator);
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public final boolean isBackCalculateView(View view) {
        if (view == null) {
            return false;
        }
        return ((float) ((view.getRight() - view.getLeft()) * (view.getBottom() - view.getTop()))) / ((float) (ViewUtils.screenHeight * ViewUtils.screenWidth)) > 0.7f;
    }

    public IPage.IFspBackCalculator getFspBackCalculator() {
        View view;
        for (Map.Entry<WeakReference<View>, IPage.IFspBackCalculator> entry : this.fspBackCalculators.snapshot().entrySet()) {
            WeakReference<View> key = entry.getKey();
            if (key != null && (view = key.get()) != null && isBackCalculateView(view)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public void setPageName(String str) {
        this.pageName = str;
    }

    @Nullable
    public String getFullPageName() {
        return this.fullPageName;
    }

    public void setFullPageName(String str) {
        this.fullPageName = str;
    }

    @Nullable
    public String getPageUrl() {
        return this.pageUrl;
    }

    public void setPageUrl(String str) {
        this.pageUrl = str;
    }

    @Nullable
    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.activityRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void setActivity(Activity activity) {
        this.activityRef = new WeakReference<>(activity);
    }

    @Nullable
    public Fragment getFragment() {
        WeakReference<Fragment> weakReference = this.fragmentRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void setFragment(Fragment fragment) {
        this.fragmentRef = new WeakReference<>(fragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isFinishing() {
        boolean zIsFinishing;
        Activity activity = getActivity();
        Fragment fragment = getFragment();
        boolean z = activity != null && activity.isFinishing();
        if (fragment == null) {
            zIsFinishing = false;
        } else if (fragment.isRemoving()) {
            zIsFinishing = true;
        } else {
            FragmentActivity activity2 = fragment.getActivity();
            if (activity2 != null) {
                zIsFinishing = activity2.isFinishing();
            }
        }
        return z || zIsFinishing || this.isFinishing;
    }

    public boolean isNeedPageLoadCalculate() {
        return this.needPageLoadCalculate;
    }

    public void setNeedPageLoadCalculate(boolean z) {
        this.needPageLoadCalculate = z;
    }

    public String getGroupRelatedId() {
        return this.groupRelatedId;
    }

    public void setGroupRelatedId(String str) {
        this.groupRelatedId = str;
    }

    public IPage getParentPage() {
        return this.parentPage;
    }

    public void setParentPage(IPage iPage) {
        this.parentPage = iPage;
    }

    public void setLastJumpUrl(String str) {
        this.lastJumpSchemaUrl = str;
    }

    public String getLastJumpUrl() {
        return this.lastJumpSchemaUrl;
    }

    public void setOnCreateTime(long j) {
        this.pageOnCreateTime.set(j);
    }

    public long getPageOnCreateTime() {
        return this.pageOnCreateTime.get();
    }

    public void setNavStartTime(long j) {
        this.navStartTime = j;
    }

    public long getFirstFrameTime() {
        return this.firstFrameTime.get();
    }

    public void setFirstFrameTime(long j) {
        this.firstFrameTime.set(j);
    }

    @Nullable
    public Context getContext() {
        View pageRootView = getPageRootView();
        if (pageRootView != null) {
            return pageRootView.getContext();
        }
        return null;
    }

    public boolean isActivityPage() {
        WeakReference<Activity> weakReference = this.activityRef;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public boolean isFragmentPage() {
        WeakReference<Fragment> weakReference = this.fragmentRef;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public int getFrameMetricsCount() {
        return this.frameMetricsCount.get();
    }

    public void incrementFrameMetricsCount() {
        this.frameMetricsCount.incrementAndGet();
    }

    public int getFrameMetricsDropCount() {
        return this.frameMetricsDropCount.get();
    }

    public void incrementFrameMetricsDropCount(int i) {
        this.frameMetricsDropCount.addAndGet(i);
    }

    public int getScrollFrameMetricsCount() {
        return this.scrollFrameMetricsCount.get();
    }

    public void incrementScrollFrameMetricsCount() {
        this.scrollFrameMetricsCount.incrementAndGet();
    }

    public int getBlockFrameMetricsCount() {
        return this.blockFrameMetricsCount.get();
    }

    public void incrementBlockFrameMetricsCount() {
        this.blockFrameMetricsCount.incrementAndGet();
    }

    public int getFrozenFrameMetricsCount() {
        return this.frozenFrameMetricsCount.get();
    }

    public void incrementFrozenFrameMetricsCount() {
        this.frozenFrameMetricsCount.incrementAndGet();
    }

    public Map<String, Integer> getMainBlockFrameCauses() {
        return this.mainBlockFrameCauses;
    }

    public void setMainBlockFrameCauses(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.mainBlockFrameCauses.get(str);
        if (num == null) {
            num = 0;
        }
        this.mainBlockFrameCauses.put(str, Integer.valueOf(num.intValue() + 1));
    }

    public Map<String, Integer> getImportantBlockFrameCauses() {
        return this.importantBlockFrameCauses;
    }

    public void setImportantBlockFrameCauses(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.importantBlockFrameCauses.get(str);
        if (num == null) {
            num = 0;
        }
        this.importantBlockFrameCauses.put(str, Integer.valueOf(num.intValue() + 1));
    }

    public long getTotalScrollDuration() {
        return this.totalScrollDuration;
    }

    public void increaseScrollDuration(long j) {
        this.totalScrollDuration += j;
    }
}
