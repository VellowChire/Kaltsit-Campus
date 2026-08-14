package com.taobao.monitor.procedure;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.taobao.monitor.network.ProcedureLifecycleImpl;
import com.taobao.monitor.procedure.model.Stage;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ModelManager implements IProcedureManager, IPageManager {

    @Deprecated
    public volatile IProcedure activityProcedure;

    @Deprecated
    public volatile IProcedure fragmentProcedure;
    public volatile IProcedure launcherProcedure;
    public final IProcedure root;
    public final Map<Activity, IPage> activityCustomPageMap = new ConcurrentHashMap();
    public final Map<Fragment, IPage> fragmentCustomPageMap = new ConcurrentHashMap();
    public final Map<IPage, IProcedure> customPageProcedureMap = new ConcurrentHashMap();
    public final Map<String, IProcedure> pageSessionProcedureMap = new ConcurrentHashMap();
    public final Map<IPage, WeakReference<View>> pageMasterViewMap = new ConcurrentHashMap();

    public ModelManager() {
        IProcedure iProcedure = IProcedure.DEFAULT;
        this.root = iProcedure;
        this.launcherProcedure = iProcedure;
    }

    public IPage putActivityPage(Activity activity, IPage iPage) {
        if (activity == null || iPage == null) {
            return null;
        }
        this.activityCustomPageMap.put(activity, iPage);
        return iPage;
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    @Deprecated
    public IProcedure getCurrentActivityProcedure() {
        return noNullProcedure(this.activityProcedure);
    }

    @NonNull
    public IPage getActivityPage(Activity activity) {
        if (activity == null) {
            return IPage.DEFAULT_PAGE;
        }
        return noNullPage(this.activityCustomPageMap.get(activity));
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getActivityProcedure(Activity activity) {
        if (activity == null) {
            return IProcedure.DEFAULT;
        }
        return noNullProcedure(getProcedure(this.activityCustomPageMap.get(activity)));
    }

    public IPage putFragmentPage(Fragment fragment, IPage iPage) {
        if (fragment == null || iPage == null) {
            return null;
        }
        this.fragmentCustomPageMap.put(fragment, iPage);
        return iPage;
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    @Deprecated
    public IProcedure getCurrentFragmentProcedure() {
        return noNullProcedure(this.fragmentProcedure);
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getFragmentProcedure(Fragment fragment) {
        if (fragment == null) {
            return IProcedure.DEFAULT;
        }
        return noNullProcedure(getProcedure(this.fragmentCustomPageMap.get(fragment)));
    }

    public IProcedure putProcedure(IPage iPage, IProcedure iProcedure) {
        if (iPage == null) {
            return null;
        }
        this.pageSessionProcedureMap.put(iPage.getPageSession(), iProcedure);
        return this.customPageProcedureMap.put(iPage, iProcedure);
    }

    public IProcedure removeProcedure(IPage iPage) {
        if (iPage == null) {
            return null;
        }
        this.activityCustomPageMap.values().remove(iPage);
        this.fragmentCustomPageMap.values().remove(iPage);
        this.pageMasterViewMap.remove(iPage);
        this.pageSessionProcedureMap.remove(iPage.getPageSession());
        return this.customPageProcedureMap.remove(iPage);
    }

    @Override // com.taobao.monitor.procedure.IPageManager
    @NonNull
    public synchronized IPage getPage(View view) {
        if (view == null) {
            return IPage.DEFAULT_PAGE;
        }
        Map<View, IPage> mapProcessToViewPageMap = processToViewPageMap();
        while (!mapProcessToViewPageMap.containsKey(view)) {
            view = (view.getParent() == null || !(view.getParent() instanceof View)) ? null : (View) view.getParent();
            if (view == null) {
                return IPage.DEFAULT_PAGE;
            }
        }
        return noNullPage(mapProcessToViewPageMap.get(view));
    }

    @Override // com.taobao.monitor.procedure.IPageManager
    @NonNull
    public synchronized IPage getPageGroup(View view) {
        IPage iPage;
        if (view == null) {
            return IPage.DEFAULT_PAGE;
        }
        Map<View, IPage> mapProcessToViewPageMap = processToViewPageMap();
        ArrayList arrayList = new ArrayList();
        do {
            if (mapProcessToViewPageMap.containsKey(view) && (iPage = mapProcessToViewPageMap.get(view)) != null) {
                arrayList.add(iPage);
            }
            view = (view.getParent() == null || !(view.getParent() instanceof View)) ? null : (View) view.getParent();
        } while (view != null);
        return new PageGroup(arrayList);
    }

    @NonNull
    public IProcedure getProcedure(IPage iPage) {
        if (iPage == null) {
            return IProcedure.DEFAULT;
        }
        return noNullProcedure(this.customPageProcedureMap.get(iPage));
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getProcedure(String str) {
        if (TextUtils.isEmpty(str)) {
            return IProcedure.DEFAULT;
        }
        return noNullProcedure(this.pageSessionProcedureMap.get(str));
    }

    @NonNull
    public IProcedure getCurrentProcedure() {
        if (this.launcherProcedure != null && this.launcherProcedure.isAlive()) {
            return this.launcherProcedure;
        }
        if (this.activityProcedure != null) {
            return this.activityProcedure;
        }
        if (this.fragmentProcedure != null) {
            return this.fragmentProcedure;
        }
        return noNullProcedure(this.root);
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public synchronized IProcedure getProcedure(View view) {
        if (view == null) {
            return IProcedure.DEFAULT;
        }
        Map<View, IProcedure> mapProcessToViewProcedureMap = processToViewProcedureMap();
        while (!mapProcessToViewProcedureMap.containsKey(view)) {
            view = (view.getParent() == null || !(view.getParent() instanceof View)) ? null : (View) view.getParent();
            if (view == null) {
                return IProcedure.DEFAULT;
            }
        }
        return noNullProcedure(mapProcessToViewProcedureMap.get(view));
    }

    public final Map<View, IProcedure> processToViewProcedureMap() {
        HashMap map = new HashMap();
        for (Map.Entry<Activity, IPage> entry : this.activityCustomPageMap.entrySet()) {
            if (entry.getKey() != null && entry.getKey().getWindow() != null && entry.getKey().getWindow().peekDecorView() != null && entry.getValue() != null && this.customPageProcedureMap.get(entry.getValue()) != null) {
                map.put(entry.getKey().getWindow().peekDecorView(), this.customPageProcedureMap.get(entry.getValue()));
            }
        }
        for (Map.Entry<Fragment, IPage> entry2 : this.fragmentCustomPageMap.entrySet()) {
            if (entry2.getKey() != null && entry2.getKey().getView() != null && entry2.getValue() != null && this.customPageProcedureMap.get(entry2.getValue()) != null) {
                map.put(entry2.getKey().getView(), this.customPageProcedureMap.get(entry2.getValue()));
            }
        }
        return map;
    }

    public final Map<View, IPage> processToViewPageMap() {
        HashMap map = new HashMap();
        for (Map.Entry<Activity, IPage> entry : this.activityCustomPageMap.entrySet()) {
            if (entry.getKey() != null && entry.getKey().getWindow() != null && entry.getKey().getWindow().getDecorView() != null && entry.getValue() != null && this.customPageProcedureMap.get(entry.getValue()) != null) {
                map.put(entry.getKey().getWindow().getDecorView(), entry.getValue());
            }
        }
        for (Map.Entry<Fragment, IPage> entry2 : this.fragmentCustomPageMap.entrySet()) {
            if (entry2.getKey() != null && entry2.getKey().getView() != null && entry2.getValue() != null && this.customPageProcedureMap.get(entry2.getValue()) != null) {
                map.put(entry2.getKey().getView(), entry2.getValue());
            }
        }
        return map;
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getLauncherProcedure() {
        return noNullProcedure(this.launcherProcedure);
    }

    public IProcedure setLauncherProcedure(IProcedure iProcedure) {
        if (iProcedure == null) {
            this.launcherProcedure = IProcedure.DEFAULT;
        } else {
            this.launcherProcedure = iProcedure;
        }
        return this.launcherProcedure;
    }

    public void clearPageProcedure() {
        this.activityCustomPageMap.clear();
        this.fragmentCustomPageMap.clear();
        this.pageSessionProcedureMap.clear();
        this.customPageProcedureMap.clear();
        this.pageMasterViewMap.clear();
    }

    @NonNull
    public final IProcedure noNullProcedure(IProcedure iProcedure) {
        return iProcedure == null ? IProcedure.DEFAULT : iProcedure;
    }

    public final IPage noNullPage(IPage iPage) {
        return iPage == null ? IPage.DEFAULT_PAGE : iPage;
    }

    public List<JSONObject> getAllPages(String str) {
        return getAllProcedureJson(str);
    }

    public String getProcedureStr(String str) {
        List<JSONObject> allProcedureJson = getAllProcedureJson(str);
        if (allProcedureJson == null || allProcedureJson.isEmpty()) {
            return null;
        }
        return allProcedureJson.get(0).toString();
    }

    public final List<JSONObject> getAllProcedureJson(String str) {
        Value valueCheckProcedure;
        Value valueCheckProcedure2;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Fragment, IPage> entry : this.fragmentCustomPageMap.entrySet()) {
            IPage value = entry.getValue();
            if (value != null && (valueCheckProcedure2 = checkProcedure(this.customPageProcedureMap.get(value), str)) != null) {
                putAdapterData(getActivityProcedureByFragment(entry.getKey()), valueCheckProcedure2);
                try {
                    arrayList.add(new JSONObject(ProcedureLifecycleImpl.doSendData(valueCheckProcedure2)));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        Value valueCheckProcedure3 = checkProcedure(this.activityProcedure, str);
        if (valueCheckProcedure3 != null) {
            try {
                arrayList.add(new JSONObject(ProcedureLifecycleImpl.doSendData(valueCheckProcedure3)));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        for (IPage iPage : this.activityCustomPageMap.values()) {
            if (iPage != null && (valueCheckProcedure = checkProcedure(this.customPageProcedureMap.get(iPage), str)) != null) {
                try {
                    arrayList.add(new JSONObject(ProcedureLifecycleImpl.doSendData(valueCheckProcedure)));
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    public final Value checkProcedure(IProcedure iProcedure, String str) {
        Value value = getValue(iProcedure);
        if (value != null && value.properties().get("H5_URL") != null && !TextUtils.isEmpty(value.properties().get("H5_URL").toString()) && equalUrl(str, value.properties().get("H5_URL").toString())) {
            return value;
        }
        if (value == null || value.properties().get("schemaUrl") == null || TextUtils.isEmpty(value.properties().get("schemaUrl").toString()) || !equalUrl(str, value.properties().get("schemaUrl").toString())) {
            return null;
        }
        return value;
    }

    public Value getValue(IProcedure iProcedure) {
        if (iProcedure instanceof ProcedureProxy) {
            return ((ProcedureImpl) ((ProcedureProxy) iProcedure).base()).value();
        }
        if (iProcedure instanceof ProcedureImpl) {
            return ((ProcedureImpl) iProcedure).value();
        }
        return null;
    }

    public final boolean equalUrl(String str, String str2) {
        try {
            URI uri = new URI(str);
            URI uri2 = new URI(str2);
            if (uri2.equals(uri)) {
                return true;
            }
            return str.substring(uri.getScheme().length()).equals(str2.substring(uri2.getScheme().length()));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final IProcedure getActivityProcedureByFragment(Fragment fragment) {
        IPage iPage;
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (iPage = this.activityCustomPageMap.get(activity)) == null) {
            return null;
        }
        return this.customPageProcedureMap.get(iPage);
    }

    public final void putAdapterData(IProcedure iProcedure, Value value) {
        if (iProcedure == null || value == null || getValue(iProcedure) == null) {
            return;
        }
        for (Stage stage : getValue(iProcedure).stages()) {
            if ("phaPageNavigationStart".equals(stage.name())) {
                value.stages().add(new Stage(stage.name(), stage.timestamp()));
            }
            if ("phaStartTime".equals(stage.name())) {
                value.stages().add(new Stage(stage.name(), stage.timestamp()));
            }
            if ("phaManifestFinishLoad".equals(stage.name())) {
                value.stages().add(new Stage(stage.name(), stage.timestamp()));
            }
            if ("phaPageCreateStart".equals(stage.name())) {
                value.stages().add(new Stage(stage.name(), stage.timestamp()));
            }
            if ("phaStartTime".equals(stage.name())) {
                value.stages().add(new Stage(stage.name(), stage.timestamp()));
            }
            if ("navStartTime".equals(stage.name())) {
                value.stages().add(new Stage(stage.name(), stage.timestamp()));
            }
        }
    }
}
