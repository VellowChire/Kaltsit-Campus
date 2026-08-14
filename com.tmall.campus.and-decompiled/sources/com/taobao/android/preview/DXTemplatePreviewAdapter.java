package com.taobao.android.preview;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DinamicXEngineRouter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXTemplatePreviewAdapter extends RecyclerView.Adapter<PreviewViewHolder> {
    Context context;
    DinamicXEngineRouter engineRouter;
    private JSONArray jsonArray;
    private RecyclerView recyclerView;
    private final int EMPTY_VIEW_TYPE = -1;
    private int viewTypeCounter = 0;
    private HashMap<Integer, Integer> position2Type = new HashMap<>();
    private HashMap<String, Integer> template2Type = new HashMap<>(128);
    private HashMap<Integer, DXTemplateItem> type2DinamicTemplate = new HashMap<>(128);

    public DXTemplatePreviewAdapter(Context context, JSONArray jSONArray, RecyclerView recyclerView, DinamicXEngineRouter dinamicXEngineRouter) {
        JSONArray jSONArray2 = new JSONArray();
        this.jsonArray = jSONArray2;
        jSONArray2.addAll(jSONArray);
        this.engineRouter = dinamicXEngineRouter;
        this.recyclerView = recyclerView;
        this.context = context;
        buildViewTypes();
    }

    public void updateData(JSONArray jSONArray) {
        JSONArray jSONArray2 = this.jsonArray;
        if (jSONArray2 != null) {
            jSONArray2.clear();
            this.jsonArray.addAll(jSONArray);
        } else {
            JSONArray jSONArray3 = new JSONArray();
            this.jsonArray = jSONArray3;
            jSONArray3.addAll(jSONArray);
        }
        buildViewTypes();
    }

    private void buildViewTypes() {
        for (int i = 0; i < this.jsonArray.size(); i++) {
            DXTemplateItem dXTemplateItem = new DXTemplateItem();
            JSONObject jSONObject = (JSONObject) this.jsonArray.getJSONObject(i).get("template");
            if (jSONObject != null) {
                dXTemplateItem.version = Long.parseLong(jSONObject.getString("version"));
                dXTemplateItem.name = jSONObject.getString("name");
                dXTemplateItem.templateUrl = jSONObject.getString("url");
                String identifier = dXTemplateItem.getIdentifier();
                if (this.template2Type.containsKey(identifier)) {
                    this.position2Type.put(Integer.valueOf(i), this.template2Type.get(identifier));
                } else {
                    DXTemplateItem dXTemplateItemFetchTemplate = this.engineRouter.fetchTemplate(dXTemplateItem);
                    if (dXTemplateItemFetchTemplate == null) {
                        this.position2Type.put(Integer.valueOf(i), -1);
                    } else {
                        String identifier2 = dXTemplateItemFetchTemplate.getIdentifier();
                        if (this.template2Type.containsKey(identifier2)) {
                            this.position2Type.put(Integer.valueOf(i), this.template2Type.get(identifier2));
                        } else {
                            int i2 = this.viewTypeCounter + 1;
                            this.viewTypeCounter = i2;
                            this.template2Type.put(identifier2, Integer.valueOf(i2));
                            this.type2DinamicTemplate.put(Integer.valueOf(this.viewTypeCounter), dXTemplateItemFetchTemplate);
                            this.position2Type.put(Integer.valueOf(i), Integer.valueOf(this.viewTypeCounter));
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Integer num = this.position2Type.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public PreviewViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        DXRootView dXRootView;
        View emptyView;
        DXResult<DXRootView> dXResultCreateView;
        DXRootView dXRootView2;
        RecyclerView.LayoutParams layoutParamsGenerateDefaultLayoutParams;
        if (i == -1) {
            emptyView = getEmptyView(viewGroup.getContext());
        } else {
            DXTemplateItem dXTemplateItem = this.type2DinamicTemplate.get(Integer.valueOf(i));
            if (dXTemplateItem != null) {
                try {
                    dXResultCreateView = this.engineRouter.createView(this.context, viewGroup, dXTemplateItem);
                } catch (Exception e) {
                    e = e;
                    dXRootView = null;
                }
                if (dXResultCreateView != null && (dXRootView2 = dXResultCreateView.result) != null) {
                    dXRootView = dXRootView2;
                    try {
                        if (isV3Template(dXTemplateItem)) {
                            registerDXLifeCycle(dXRootView);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        Log.e(DXTemplatePreviewActivity.PREVIEW_TAG, "createViewHolder failed", e);
                    }
                    emptyView = dXRootView;
                }
                emptyView = null;
            } else {
                emptyView = null;
            }
        }
        if (emptyView == null) {
            emptyView = getEmptyView(viewGroup.getContext());
            Toast.makeText(viewGroup.getContext(), "Preview template failed", 0).show();
        }
        PreviewViewHolder previewViewHolder = new PreviewViewHolder(emptyView, null);
        ViewGroup.LayoutParams layoutParams = previewViewHolder.itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParamsGenerateDefaultLayoutParams = this.recyclerView.getLayoutManager().generateLayoutParams(layoutParams);
        } else {
            layoutParamsGenerateDefaultLayoutParams = this.recyclerView.getLayoutManager().generateDefaultLayoutParams();
        }
        previewViewHolder.itemView.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
        return previewViewHolder;
    }

    private boolean isV3Template(DXTemplateItem dXTemplateItem) {
        if (dXTemplateItem == null) {
            return false;
        }
        if (dXTemplateItem.getFileVersion() == 30000) {
            return true;
        }
        if (dXTemplateItem.getFileVersion() == 20000) {
            return false;
        }
        if (TextUtils.isEmpty(dXTemplateItem.templateUrl) || !(dXTemplateItem.templateUrl.endsWith(".zip") || dXTemplateItem.templateUrl.endsWith("._dxv4") || dXTemplateItem.templateUrl.contains("._dxv4") || dXTemplateItem.templateUrl.contains(".zip"))) {
            return TextUtils.isEmpty(dXTemplateItem.templateUrl) && dXTemplateItem.version >= 0;
        }
        return true;
    }

    private void registerDXLifeCycle(final DXRootView dXRootView) {
        this.engineRouter.getEngine().registerDXRootViewLifeCycle(dXRootView, new DXRootView.DXRootViewLifeCycle() { // from class: com.taobao.android.preview.DXTemplatePreviewAdapter.1
            @Override // com.taobao.android.dinamicx.DXRootView.DXRootViewLifeCycle
            public void onWindowVisibilityChanged(DXRootView dXRootView2, int i) {
                if (i == 0) {
                    DXTemplatePreviewAdapter.this.engineRouter.getEngine().onRootViewAppear(dXRootView2);
                } else {
                    DXTemplatePreviewAdapter.this.engineRouter.getEngine().onRootViewDisappear(dXRootView2);
                }
            }

            @Override // com.taobao.android.dinamicx.DXRootView.DXRootViewLifeCycle
            public void onVisibilityChanged(@NonNull View view, int i) {
                if (i == 0) {
                    DXTemplatePreviewAdapter.this.engineRouter.getEngine().onRootViewAppear(dXRootView);
                } else {
                    DXTemplatePreviewAdapter.this.engineRouter.getEngine().onRootViewDisappear(dXRootView);
                }
            }

            @Override // com.taobao.android.dinamicx.DXRootView.DXRootViewLifeCycle
            public void onDetachedFromWindow(DXRootView dXRootView2) {
                DXTemplatePreviewAdapter.this.engineRouter.getEngine().onRootViewDisappear(dXRootView2);
            }

            @Override // com.taobao.android.dinamicx.DXRootView.DXRootViewLifeCycle
            public void onAttachedToWindow(DXRootView dXRootView2) {
                DXTemplatePreviewAdapter.this.engineRouter.getEngine().onRootViewAppear(dXRootView2);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(PreviewViewHolder previewViewHolder, int i) {
        if (getItemViewType(i) == -1) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putAll((JSONObject) this.jsonArray.get(i));
            DXResult<DXRootView> dXResultRenderTemplate = this.engineRouter.renderTemplate(this.context, jSONObject, (DXRootView) previewViewHolder.itemView, 0, 0, null);
            if (dXResultRenderTemplate != null && dXResultRenderTemplate.hasError()) {
                Log.e("DinamicX", dXResultRenderTemplate.getDxError().dxErrorInfoList.toString());
            }
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) previewViewHolder.itemView.getLayoutParams();
        String string = this.jsonArray.getJSONObject(i).getJSONObject("template").getString("columnType");
        layoutParams.setFullSpan(TextUtils.equals(string, "one") || TextUtils.isEmpty(string));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        JSONArray jSONArray = this.jsonArray;
        if (jSONArray != null) {
            return jSONArray.size();
        }
        return 0;
    }

    public static View getEmptyView(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
        return frameLayout;
    }

    public boolean clearTemplate2Type() {
        this.template2Type.clear();
        return true;
    }
}
