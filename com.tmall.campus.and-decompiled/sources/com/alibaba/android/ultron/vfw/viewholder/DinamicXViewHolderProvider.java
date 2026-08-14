package com.alibaba.android.ultron.vfw.viewholder;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.collection.ArrayMap;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.event.DinamicXEventDispatcher;
import com.alibaba.android.ultron.vfw.event.DinamicXEventDispatcherV3;
import com.alibaba.android.ultron.vfw.template.DinamicXTemplateProvider;
import com.alibaba.android.ultron.vfw.template.TemplateProviderManager;
import com.alibaba.android.ultron.vfw.util.ConfigUtils;
import com.alibaba.android.ultron.vfw.util.DinamicUtil;
import com.alibaba.android.ultron.vfw.util.UMLLUtil;
import com.alibaba.android.ultron.vfw.util.ViewUtil;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.AliLogInterface;
import com.taobao.android.AliLogServiceFetcher;
import com.taobao.android.dinamic.exception.DinamicException;
import com.taobao.android.dinamic.tempate.DTemplateManager;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DinamicXEngineRouter;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.utils.DXHashUtil;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.utils.DebugUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DinamicXViewHolderProvider implements IViewHolderProvider {
    public static final Boolean logRenderDuration = Boolean.FALSE;
    public ViewEngine mEngine;
    public Handler mHandler = new Handler(Looper.getMainLooper());
    public ViewGroup mParentView;
    public ViewTypeManager mViewTypeManager;

    public DinamicXViewHolderProvider(ViewEngine viewEngine) {
        this.mEngine = viewEngine;
        this.mViewTypeManager = new ViewTypeManager(viewEngine);
        DTemplateManager.templateManagerWithModule(this.mEngine.getModuleName()).setCacheStrategy(DTemplateManager.CacheStrategy.STRATEGY_DEFAULT);
        registerEventHandler();
    }

    public final void registerEventHandler() {
        try {
            this.mEngine.getDinamicXEngineManager().registerEventHandler(DXHashUtil.hash("handleDinamicXEvent"), new DinamicXEventDispatcherV3());
            this.mEngine.getDinamicXEngineManager().registerEventHandlerV2("handleDinamicXEvent", new DinamicXEventDispatcher());
        } catch (DinamicException e) {
            UnifyLog.m78505e("registerEventHandler error", e.toString());
        }
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public int getItemViewType(IDMComponent iDMComponent) {
        return this.mViewTypeManager.getItemViewType(iDMComponent);
    }

    public DXTemplateItem getDinamicTemplateByViewType(int i) {
        return this.mViewTypeManager.getDinamicTemplateByViewType(i);
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public RecyclerViewHolder createViewHolder(ViewGroup viewGroup, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mParentView = viewGroup;
        DXTemplateItem dinamicTemplateByViewType = this.mViewTypeManager.getDinamicTemplateByViewType(i);
        RecyclerViewHolder recyclerViewHolderCreateViewHolderInternal = createViewHolderInternal(viewGroup, dinamicTemplateByViewType, this.mViewTypeManager.getComponentsByViewType(i));
        if (dinamicTemplateByViewType == null) {
            return recyclerViewHolderCreateViewHolderInternal;
        }
        calculateBindDurationEnd(jCurrentTimeMillis, dinamicTemplateByViewType);
        return recyclerViewHolderCreateViewHolderInternal;
    }

    public final View addWatermark(View view, DXTemplateItem dXTemplateItem) {
        String str;
        String strValueOf;
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        if (dXTemplateItem == null) {
            str = "";
            strValueOf = "";
        } else {
            str = dXTemplateItem.name;
            strValueOf = String.valueOf(dXTemplateItem.version);
        }
        TextView textView = new TextView(view.getContext());
        textView.setText("d: " + str + " : " + strValueOf);
        textView.setTextColor(858993459);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 48));
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        view.setTag("DXRootView");
        frameLayout.addView(view);
        frameLayout.addView(textView);
        return frameLayout;
    }

    public final View addDialogWatermark(final View view, DXTemplateItem dXTemplateItem) {
        String str;
        final String str2;
        String strValueOf;
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        if (dXTemplateItem == null) {
            str = "";
            str2 = "";
            strValueOf = str2;
        } else {
            str = dXTemplateItem.name;
            strValueOf = String.valueOf(dXTemplateItem.version);
            str2 = dXTemplateItem.templateUrl;
        }
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(view.getContext()).setTitle(str).setMessage("version: " + strValueOf + "\nurl: " + str2).setPositiveButton("复制URL", new DialogInterface.OnClickListener() { // from class: com.alibaba.android.ultron.vfw.viewholder.DinamicXViewHolderProvider.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("url", str2));
                Toast.makeText(view.getContext(), "URL已复制成功！", 0).show();
            }
        }).create();
        frameLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.alibaba.android.ultron.vfw.viewholder.DinamicXViewHolderProvider.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                alertDialogCreate.show();
                return true;
            }
        });
        frameLayout.addView(view);
        return frameLayout;
    }

    public final RecyclerViewHolder createViewHolderInternal(ViewGroup viewGroup, DXTemplateItem dXTemplateItem, List<IDMComponent> list) {
        DinamicXEngineRouter dxEngine = this.mEngine.getDinamicXEngineManager().getDxEngine();
        View view = null;
        if (dXTemplateItem != null) {
            try {
                ViewEngine viewEngine = this.mEngine;
                if (viewEngine != null) {
                    viewEngine.getPerfOpt();
                }
                ViewEngine viewEngine2 = this.mEngine;
                UMLLUtil.logInfoUltronTemplateRender(viewEngine2 == null ? null : viewEngine2.getBizName(), null, dXTemplateItem);
            } catch (Exception e) {
                e = e;
            }
            try {
                DXResult<DXRootView> dXResultCreateView = dxEngine.createView(viewGroup.getContext(), viewGroup, dXTemplateItem);
                if (!dXResultCreateView.hasError()) {
                    DXRootView dXRootViewAddDialogWatermark = dXResultCreateView.result;
                    if (DebugUtils.isDebuggable(this.mEngine.getContext())) {
                        if (dXRootViewAddDialogWatermark != null && this.mEngine.getMarkType() == 1001) {
                            dXRootViewAddDialogWatermark = addWatermark(dXRootViewAddDialogWatermark, dXTemplateItem);
                        } else if (dXRootViewAddDialogWatermark != null && this.mEngine.getMarkType() == 1002) {
                            dXRootViewAddDialogWatermark = addDialogWatermark(dXRootViewAddDialogWatermark, dXTemplateItem);
                        }
                    }
                    view = dXRootViewAddDialogWatermark;
                } else {
                    UnifyLog.m78505e("DinamicXViewHolderProvider", "createViewHolderInternal", "realTemplate", dXTemplateItem.name, String.valueOf(dXTemplateItem.version));
                    UnifyLog.m78505e("DinamicXViewHolderProvider", "createViewHolderInternal", "errorDesc", DinamicUtil.dealDxError(dXResultCreateView.getDxError()));
                    if (!downgrade2Preset(dXTemplateItem)) {
                        setDegradeState(list, true);
                    }
                    String bizName = this.mEngine.getBizName();
                    String strDealDxError = DinamicUtil.dealDxError(dXResultCreateView.getDxError());
                    UmbrellaTracker.commitFailureStability("componentRender", "createViewHolderError", "1.0", bizName, null, null, "createViewHolderError$" + dXTemplateItem.name, strDealDxError);
                    UMLLUtil.logErrorUltronTemplateRender(this.mEngine.getBizName(), null, dXTemplateItem);
                    if (DebugUtils.isDebuggable(this.mEngine.getContext()) && this.mEngine.getUseRenderErrorAlert()) {
                        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.mEngine.getContext()).create();
                        alertDialogCreate.setTitle("模板create错误");
                        alertDialogCreate.setMessage("模板： " + dXTemplateItem.name + "\n" + strDealDxError);
                        alertDialogCreate.show();
                    }
                }
            } catch (Exception e2) {
                e = e2;
                setDegradeState(list, true);
                UmbrellaTracker.commitFailureStability("componentRender", "createViewHolderException", "1.0", this.mEngine.getBizName(), null, null, "createViewHolderExp$" + dXTemplateItem.name, e.getMessage());
                UMLLUtil.logErrorUltronTemplateRender(this.mEngine.getBizName(), null, dXTemplateItem);
            }
        }
        if (view == null) {
            RecyclerViewHolder recyclerViewHolder = new RecyclerViewHolder(ViewUtil.createZeroHeightView(viewGroup.getContext()));
            recyclerViewHolder.setDowngradeState(true);
            return recyclerViewHolder;
        }
        return new RecyclerViewHolder(view);
    }

    public final boolean downgrade2Preset(DXTemplateItem dXTemplateItem) {
        if (!ConfigUtils.dxDowngrade2Preset(this.mEngine.getContext())) {
            return false;
        }
        DinamicXEngineRouter dxEngine = this.mEngine.getDinamicXEngineManager().getDxEngine();
        if (isV3Template(dXTemplateItem) || dXTemplateItem.version == -1 || dXTemplateItem.isPreset) {
            return false;
        }
        UnifyLog.m78505e("DinamicXViewHolderProvider", "模板渲染异常，降级到内置：" + dXTemplateItem.name + "_" + dXTemplateItem.version);
        DTemplateManager dTemplateManagerTemplateManagerWithModule = DTemplateManager.templateManagerWithModule(this.mEngine.getModuleName());
        if (dTemplateManagerTemplateManagerWithModule == null) {
            return false;
        }
        DXTemplateItem dXTemplateItemTransformTemplateToV3 = dxEngine.transformTemplateToV3(dTemplateManagerTemplateManagerWithModule.getPresetTemplate(dxEngine.transformTemplateToV2(dXTemplateItem)));
        ((DinamicXTemplateProvider) ((TemplateProviderManager) this.mEngine.getService(TemplateProviderManager.class)).getTemplateProvider("dinamicx")).getTemplateMap().put(dXTemplateItemTransformTemplateToV3.name, dXTemplateItemTransformTemplateToV3);
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler.post(new Runnable() { // from class: com.alibaba.android.ultron.vfw.viewholder.DinamicXViewHolderProvider.3
            @Override // java.lang.Runnable
            public void run() {
                DinamicXViewHolderProvider.this.mEngine.rebuild(31);
            }
        });
        UMLLUtil.logErrorUltronTemplateDowngrade(this.mEngine.getBizName(), null, dXTemplateItem);
        return true;
    }

    public final boolean isV3Template(DXTemplateItem dXTemplateItem) {
        if (dXTemplateItem == null) {
            return false;
        }
        if (dXTemplateItem.getFileVersion() == 30000) {
            return true;
        }
        if (dXTemplateItem.getFileVersion() == 20000) {
            return false;
        }
        if (TextUtils.isEmpty(dXTemplateItem.templateUrl) || !dXTemplateItem.templateUrl.endsWith(".zip")) {
            return TextUtils.isEmpty(dXTemplateItem.templateUrl) && dXTemplateItem.version >= 0;
        }
        return true;
    }

    public final void setDegradeState(List<IDMComponent> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            list.get(i).getExtMap().put("downgrade_state", Boolean.valueOf(z));
        }
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public void bindData(RecyclerViewHolder recyclerViewHolder, IDMComponent iDMComponent) {
        String string;
        long j;
        DXRootView dXRootView;
        JSONObject data;
        int modifiedCount;
        Map<String, Object> mapRebindComponentDataMap;
        DinamicXEngineRouter dxEngine;
        int defaultWidthSpec;
        int defaultHeightSpec;
        DXRootView dXRootView2;
        String jSONString;
        String str;
        String key;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject containerInfo = iDMComponent.getContainerInfo();
        if (containerInfo == null) {
            string = "";
        } else {
            string = containerInfo.getString("name");
        }
        try {
            data = iDMComponent.getData();
            modifiedCount = iDMComponent.getModifiedCount();
            mapRebindComponentDataMap = recyclerViewHolder.rebindComponentDataMap(iDMComponent);
            mapRebindComponentDataMap.putAll(this.mEngine.getDinamicContextMap());
            View view = recyclerViewHolder.itemView;
            dxEngine = this.mEngine.getDinamicXEngineManager().getDxEngine();
            defaultWidthSpec = DXScreenTool.getDefaultWidthSpec();
            defaultHeightSpec = DXScreenTool.getDefaultHeightSpec();
            if (view instanceof DXRootView) {
                dXRootView2 = (DXRootView) view;
            } else {
                dXRootView2 = (DXRootView) view.findViewWithTag("DXRootView");
            }
            dXRootView = dXRootView2;
            jSONString = "";
            j = jCurrentTimeMillis;
        } catch (Exception e) {
            e = e;
            j = jCurrentTimeMillis;
            dXRootView = null;
        }
        try {
        } catch (Exception e2) {
            e = e2;
            UnifyLog.m78505e("DinamicXViewHolderProvider", "bindData", "errorDesc", e.getMessage());
            UmbrellaTracker.commitFailureStability("componentRender", "bindDataException", "1.0", this.mEngine.getBizName(), null, null, "bindDataExp$" + string, e.getMessage());
            if (dXRootView != null) {
                UMLLUtil.logErrorUltronTemplateBindData(this.mEngine.getBizName(), null, dXRootView.getDxTemplateItem());
            }
        }
        if (dXRootView == null) {
            UnifyLog.m78505e("DinamicXViewHolderProvider", "bindData error, currDXRoot is null");
            if (DebugUtils.isDebuggable(this.mEngine.getContext()) && this.mEngine.getUseRenderErrorAlert()) {
                AlertDialog alertDialogCreate = new AlertDialog.Builder(this.mEngine.getContext()).create();
                alertDialogCreate.setTitle("模板bind错误");
                alertDialogCreate.setMessage("模板： " + string + "\nDXRootView is null");
                alertDialogCreate.show();
                return;
            }
            return;
        }
        ViewGroup viewGroup = this.mParentView;
        if (viewGroup != null) {
            str = "\n";
            defaultWidthSpec = View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824);
        } else {
            str = "\n";
        }
        String str2 = str;
        DXResult<DXRootView> dXResultRenderTemplate = dxEngine.renderTemplate(this.mEngine.getContext(), data, dXRootView, defaultWidthSpec, defaultHeightSpec, mapRebindComponentDataMap);
        if (DebugUtils.isDebuggable(this.mEngine.getContext())) {
            dXRootView.setImportantForAccessibility(1);
            if (TextUtils.isEmpty(iDMComponent.getTag())) {
                key = iDMComponent.getId();
            } else {
                key = iDMComponent.getKey();
            }
            dXRootView.setContentDescription(key);
        }
        if (dXResultRenderTemplate != null && dXResultRenderTemplate.hasError()) {
            if (containerInfo != null) {
                jSONString = containerInfo.toJSONString();
            }
            UnifyLog.m78505e("DinamicXViewHolderProvider", "bindData", "error component", iDMComponent.getTag(), iDMComponent.getType(), jSONString);
            String strDealDxError = DinamicUtil.dealDxError(dXResultRenderTemplate.getDxError());
            UnifyLog.m78505e("DinamicXViewHolderProvider", "bindData", "errorDesc", strDealDxError);
            UmbrellaTracker.commitFailureStability("componentRender", "bindDataError", "1.0", this.mEngine.getBizName(), null, null, "bindDataError$" + string, strDealDxError);
            UMLLUtil.logErrorUltronTemplateBindData(this.mEngine.getBizName(), null, dXRootView.getDxTemplateItem());
            downgrade2Preset(dXRootView.getDxTemplateItem());
            if (DebugUtils.isDebuggable(this.mEngine.getContext()) && this.mEngine.getUseRenderErrorAlert()) {
                AlertDialog alertDialogCreate2 = new AlertDialog.Builder(this.mEngine.getContext()).create();
                alertDialogCreate2.setTitle("模板bind错误");
                alertDialogCreate2.setMessage("模板： " + string + str2 + strDealDxError);
                alertDialogCreate2.show();
            }
        }
        recyclerViewHolder.setModifiedCount(modifiedCount);
        calculateRanderDurationEnd(j, iDMComponent);
    }

    public final void calculateBindDurationEnd(long j, DXTemplateItem dXTemplateItem) {
        if (logRenderDuration.booleanValue()) {
            String str = dXTemplateItem.name;
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            AliLogInterface logService = AliLogServiceFetcher.getLogService();
            if (logService != null) {
                logService.logd("ultron-view-kit", "templateName: " + str + "\n create duration -------> " + jCurrentTimeMillis);
            }
        }
    }

    public final void calculateRanderDurationEnd(long j, IDMComponent iDMComponent) {
        if (logRenderDuration.booleanValue()) {
            UnifyLog.m78504d("ultron-view-kit", "tag: " + iDMComponent.getTag() + ", type: " + iDMComponent.getType() + ", templateName: " + iDMComponent.getContainerInfo().getString("name") + "\n bind duration --------> " + (System.currentTimeMillis() - j));
        }
    }

    public static class ViewTypeManager {
        public ViewEngine mEngine;
        public int mViewTypeCount = 0;
        public ArrayMap<String, Integer> mTemplateTag2ViewTypeMap = new ArrayMap<>();
        public ArrayMap<Integer, DXTemplateItem> mViewType2TemplateMap = new ArrayMap<>();
        public ArrayMap<Integer, ArrayList<IDMComponent>> mViewType2Components = new ArrayMap<>();

        public ViewTypeManager(ViewEngine viewEngine) {
            this.mEngine = viewEngine;
        }

        public int getItemViewType(IDMComponent iDMComponent) {
            if (iDMComponent == null || iDMComponent.getContainerInfo() == null) {
                return -1;
            }
            DXTemplateItem dinamicTemplate = ((DinamicXTemplateProvider) ((TemplateProviderManager) this.mEngine.getService(TemplateProviderManager.class)).getTemplateProvider(iDMComponent.getContainerType())).getDinamicTemplate(iDMComponent.getContainerInfo().getString("name"));
            if (dinamicTemplate == null) {
                return -1;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(dinamicTemplate.name);
            sb.append(dinamicTemplate.version);
            Integer numValueOf = this.mTemplateTag2ViewTypeMap.get(sb.toString());
            if (numValueOf == null) {
                int i = this.mViewTypeCount;
                this.mViewTypeCount = i + 1;
                numValueOf = Integer.valueOf(i);
                this.mTemplateTag2ViewTypeMap.put(sb.toString(), numValueOf);
                this.mViewType2TemplateMap.put(numValueOf, dinamicTemplate);
                ArrayList<IDMComponent> arrayList = new ArrayList<>();
                arrayList.add(iDMComponent);
                this.mViewType2Components.put(numValueOf, arrayList);
            } else {
                this.mViewType2Components.get(numValueOf).add(iDMComponent);
            }
            return numValueOf.intValue();
        }

        public DXTemplateItem getDinamicTemplateByViewType(int i) {
            return this.mViewType2TemplateMap.get(Integer.valueOf(i));
        }

        public ArrayList<IDMComponent> getComponentsByViewType(int i) {
            return this.mViewType2Components.get(Integer.valueOf(i));
        }
    }
}
