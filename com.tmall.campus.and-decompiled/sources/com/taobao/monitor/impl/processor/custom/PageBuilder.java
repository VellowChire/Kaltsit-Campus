package com.taobao.monitor.impl.processor.custom;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.impl.data.lifecycle.CustomPageLifecycle;
import com.taobao.monitor.impl.data.lifecycle.FragmentLifecycle;
import com.taobao.monitor.impl.trace.standard.CustomPageRenderStandard;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.DefaultPage;
import com.taobao.monitor.procedure.IPage;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class PageBuilder {
    public Activity activity;
    public Fragment fragment;
    public String groupRelatedId;
    public String lastJumpSchemaUrl;
    public Fragment pageCreateEventFragment;
    public String pageName;
    public View pageRootView;
    public String pageUrl;
    public IPage parentPage;
    public Window window;
    public boolean supportCustomPage = true;
    public boolean needPageLoadCalculate = true;

    public PageBuilder setSupportCustomPage(boolean z) {
        this.supportCustomPage = z;
        return this;
    }

    public PageBuilder setPageWindow(Window window) {
        this.window = window;
        return this;
    }

    public PageBuilder setParentPage(IPage iPage) {
        this.parentPage = iPage;
        return this;
    }

    public PageBuilder setContext(Activity activity) {
        this.activity = activity;
        return this;
    }

    public PageBuilder setContext(Fragment fragment) {
        this.fragment = fragment;
        return this;
    }

    public PageBuilder setGroupRelatedId(String str) {
        this.groupRelatedId = str;
        return this;
    }

    public PageBuilder setLastJumpUrl(String str) {
        this.lastJumpSchemaUrl = str;
        return this;
    }

    @NonNull
    public IPage create() {
        if (!this.supportCustomPage) {
            return new DefaultPage();
        }
        if (this.pageRootView == null && this.window == null) {
            DataLoggerUtils.log("CustomPageBuilder", "create error: page root view is null");
            return new DefaultPage();
        }
        String fullPageName = getFullPageName();
        if (this.parentPage == null) {
            this.parentPage = ProcedureGlobal.PROCEDURE_MANAGER.getActivityPage(getActivityByView(this.pageRootView));
        }
        Page page = new Page();
        page.setPageRootView(this.pageRootView);
        page.setPageWindow(this.window);
        page.setGroupRelatedId(this.groupRelatedId);
        page.setParentPage(this.parentPage);
        page.setLastJumpUrl(this.lastJumpSchemaUrl);
        Activity activity = this.activity;
        if (activity != null) {
            page.setActivity(activity);
        } else {
            Fragment fragment = this.fragment;
            if (fragment != null) {
                page.setFragment(fragment);
            }
        }
        page.setFullPageName(fullPageName);
        PageProcessor pageProcessor = new PageProcessor(page);
        page.setNeedPageLoadCalculate(this.needPageLoadCalculate);
        page.setLifecycle(new CustomPageLifecycle(page));
        page.setProcessor(pageProcessor);
        page.setPageRenderStandard(new CustomPageRenderStandard(page));
        Fragment fragment2 = this.pageCreateEventFragment;
        if (fragment2 != null) {
            page.setOnCreateTime(FragmentLifecycle.findPreAttachedTime(fragment2));
            page.getPageLifecycleCallback().onPageCreate(this.pageName, this.pageUrl, new HashMap());
        }
        return page;
    }

    public final String getFullPageName() {
        Activity activity = this.activity;
        if (activity != null) {
            return PageUtils.getPageName(activity);
        }
        Fragment fragment = this.fragment;
        if (fragment != null) {
            return PageUtils.getPageName(fragment);
        }
        return this.pageName;
    }

    public final Activity getActivityByView(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
