package android.taobao.windvane.extra.performance;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.webview.IWebViewPageModel;
import android.taobao.windvane.extra.performance.action.AddPropertyIfAbsentVisitor;
import android.taobao.windvane.extra.performance.action.AddPropertyVisitor;
import android.taobao.windvane.extra.performance.action.AddStageIfAbsentVisitor;
import android.taobao.windvane.extra.performance.action.AddStageVisitor;
import android.taobao.windvane.extra.performance.action.IPerformanceVisitor;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WVWebViewPageModel implements IWebViewPageModel {
    public final List<IWebViewPageModel> mWebViewPageModelList = new CopyOnWriteArrayList();
    public final ConcurrentHashMap<String, Long> stageMap = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> propertyMap = new ConcurrentHashMap<>();
    public final List<IPerformanceVisitor> mPerformanceVisitorList = new CopyOnWriteArrayList();

    @Override // android.taobao.windvane.export.webview.IWebViewPageModel
    public void onStage(String str, long j) {
        this.stageMap.put(str, Long.valueOf(j));
        this.mPerformanceVisitorList.add(new AddStageVisitor(str, j));
        Iterator<IWebViewPageModel> it = this.mWebViewPageModelList.iterator();
        while (it.hasNext()) {
            it.next().onStage(str, j);
        }
    }

    @Override // android.taobao.windvane.export.webview.IWebViewPageModel
    public void onProperty(String str, Object obj) {
        this.propertyMap.put(str, obj);
        this.mPerformanceVisitorList.add(new AddPropertyVisitor(str, obj));
        Iterator<IWebViewPageModel> it = this.mWebViewPageModelList.iterator();
        while (it.hasNext()) {
            it.next().onProperty(str, obj);
        }
    }

    public ConcurrentHashMap<String, Long> getStageMap() {
        return this.stageMap;
    }

    public ConcurrentHashMap<String, Object> getPropertyMap() {
        return this.propertyMap;
    }

    public void addWebViewPageModel(IWebViewPageModel iWebViewPageModel) {
        if (iWebViewPageModel == null) {
            return;
        }
        if (WVCommonConfig.commonConfig.enableFixAPMDataLost) {
            try {
                for (IPerformanceVisitor iPerformanceVisitor : this.mPerformanceVisitorList) {
                    if (iPerformanceVisitor != null) {
                        iPerformanceVisitor.accept(iWebViewPageModel);
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.mWebViewPageModelList.add(iWebViewPageModel);
    }

    @Override // android.taobao.windvane.export.webview.IWebViewPageModel
    public void onStageIfAbsent(String str, long j) {
        if (!this.stageMap.containsKey(str)) {
            this.stageMap.put(str, Long.valueOf(j));
        }
        this.mPerformanceVisitorList.add(new AddStageIfAbsentVisitor(str, j));
        Iterator<IWebViewPageModel> it = this.mWebViewPageModelList.iterator();
        while (it.hasNext()) {
            it.next().onStageIfAbsent(str, j);
        }
    }

    @Override // android.taobao.windvane.export.webview.IWebViewPageModel
    public void onPropertyIfAbsent(String str, Object obj) {
        if (!this.propertyMap.containsKey(str)) {
            this.propertyMap.put(str, obj);
        }
        this.mPerformanceVisitorList.add(new AddPropertyIfAbsentVisitor(str, obj));
        Iterator<IWebViewPageModel> it = this.mWebViewPageModelList.iterator();
        while (it.hasNext()) {
            it.next().onPropertyIfAbsent(str, obj);
        }
    }
}
