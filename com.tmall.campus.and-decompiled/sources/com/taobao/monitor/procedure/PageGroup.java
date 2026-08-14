package com.taobao.monitor.procedure;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.monitor.procedure.IPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class PageGroup implements IPage {
    public final List<IPage> pages;

    public PageGroup(@NonNull List<IPage> list) {
        ArrayList arrayList = new ArrayList();
        this.pages = arrayList;
        arrayList.addAll(list);
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public String getPageSession() {
        return "PageGroupSession";
    }

    @Override // com.taobao.monitor.procedure.IPage
    @Nullable
    public String getPageName() {
        return "PageGroup";
    }

    @Override // com.taobao.monitor.procedure.IPage
    public void setFspBackCalculator(@NonNull View view, @NonNull IPage.IFspBackCalculator iFspBackCalculator) {
        Iterator<IPage> it = this.pages.iterator();
        while (it.hasNext()) {
            it.next().setFspBackCalculator(view, iFspBackCalculator);
        }
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageLifecycleCallback getPageLifecycleCallback() {
        return new IPage.PageLifecycleCallback() { // from class: com.taobao.monitor.procedure.PageGroup.1
            @Override // com.taobao.monitor.procedure.IPage.PageLifecycleCallback
            public void onPageCreate(String str, String str2, Map<String, Object> map) {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageLifecycleCallback().onPageCreate(str, str2, map);
                }
            }

            @Override // com.taobao.monitor.procedure.IPage.PageLifecycleCallback
            public void onPageAppear() {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageLifecycleCallback().onPageAppear();
                }
            }

            @Override // com.taobao.monitor.procedure.IPage.PageLifecycleCallback
            public void onPageDisappear() {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageLifecycleCallback().onPageDisappear();
                }
            }

            @Override // com.taobao.monitor.procedure.IPage.PageLifecycleCallback
            public void onPageDestroy() {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageLifecycleCallback().onPageDestroy();
                }
            }
        };
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageBeginStandard getPageBeginStandard() {
        return new IPage.PageBeginStandard() { // from class: com.taobao.monitor.procedure.PageGroup.2
            @Override // com.taobao.monitor.procedure.IPage.PageBeginStandard
            public void onPageClickTime(long j) {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageBeginStandard().onPageClickTime(j);
                }
            }
        };
    }

    @Override // com.taobao.monitor.procedure.IPage
    @NonNull
    public IPage.PageDataSetter getPageDataSetter() {
        return new IPage.PageDataSetter() { // from class: com.taobao.monitor.procedure.PageGroup.4
            @Override // com.taobao.monitor.procedure.IPage.PageDataSetter
            public void onStage(String str, long j) {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageDataSetter().onStage(str, j);
                }
            }

            @Override // com.taobao.monitor.procedure.IPage.PageDataSetter
            public void addProperty(String str, Object obj) {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageDataSetter().addProperty(str, obj);
                }
            }

            @Override // com.taobao.monitor.procedure.IPage.PageDataSetter
            public void addStatisticListElement(String str, Object obj) {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageDataSetter().addProperty(str, obj);
                }
            }

            @Override // com.taobao.monitor.procedure.IPage.PageDataSetter
            public void addBiz(String str, Map<String, Object> map) {
                Iterator it = PageGroup.this.pages.iterator();
                while (it.hasNext()) {
                    ((IPage) it.next()).getPageDataSetter().addBiz(str, map);
                }
            }
        };
    }
}
