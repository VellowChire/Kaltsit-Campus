package com.tmall.campus.p1490dx.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.tmall.campus.logger.Logger;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NormalDxAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000212B\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b/\u00100J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u0007R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R0\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0(j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R0\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0(j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R0\u0010.\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020-0(j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020-`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010+¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/dx/base/NormalDxAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/dx/base/NormalDxAdapter$ViewHolder;", "Lcom/alibaba/fastjson/JSONArray;", "sections", "", "setData", "(Lcom/alibaba/fastjson/JSONArray;)V", "", "position", "getItemViewType", "(I)I", "", "templateIdentifier", "removeTemplate2Type", "(Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/dx/base/NormalDxAdapter$ViewHolder;", "holder", "onBindViewHolder", "(Lcom/tmall/campus/dx/base/NormalDxAdapter$ViewHolder;I)V", "getItemCount", "()I", "buildViewTypes", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "Lcom/taobao/android/dinamicx/DinamicXEngine;", "engine", "Lcom/taobao/android/dinamicx/DinamicXEngine;", "data", "Lcom/alibaba/fastjson/JSONArray;", "viewTypeCounter", "I", "", "isPrefetch", "Z", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "template2Type", "Ljava/util/HashMap;", "position2Type", "Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "type2Template", "<init>", "(Landroid/content/Context;Lcom/taobao/android/dinamicx/DinamicXEngine;)V", "Companion", "ViewHolder", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class NormalDxAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final JSONArray data;

    @NotNull
    public final DinamicXEngine engine;
    public boolean isPrefetch;

    @NotNull
    public final Context mContext;

    @NotNull
    public final HashMap<Integer, Integer> position2Type;

    @NotNull
    public final HashMap<String, Integer> template2Type;

    @NotNull
    public final HashMap<Integer, DXTemplateItem> type2Template;
    public int viewTypeCounter;

    public NormalDxAdapter(@NotNull Context mContext, @NotNull DinamicXEngine engine) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.mContext = mContext;
        this.engine = engine;
        this.data = new JSONArray();
        this.template2Type = new HashMap<>();
        this.position2Type = new HashMap<>();
        this.type2Template = new HashMap<>();
    }

    public final void setData(@Nullable JSONArray sections) {
        if (sections == null) {
            return;
        }
        this.data.clear();
        this.data.addAll(sections);
        buildViewTypes(sections);
        notifyDataSetChanged();
    }

    public final void buildViewTypes(JSONArray sections) {
        long jNanoTime = System.nanoTime();
        int size = sections.size();
        long jNanoTime2 = 0;
        for (int i = 0; i < size; i++) {
            DXTemplateItem dXTemplateItem = new DXTemplateItem();
            JSONObject jSONObject = sections.getJSONObject(i);
            if (this.isPrefetch) {
                long jNanoTime3 = System.nanoTime();
                this.engine.prefetchTemplate(this.mContext, jSONObject, dXTemplateItem, i);
                jNanoTime2 += System.nanoTime() - jNanoTime3;
            }
            Object obj = jSONObject.get("template");
            JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject2 != null) {
                String string = jSONObject2.getString("version");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                dXTemplateItem.version = Long.parseLong(string);
                dXTemplateItem.name = jSONObject2.getString("name");
                dXTemplateItem.templateUrl = jSONObject2.getString("url");
                String identifier = dXTemplateItem.getIdentifier();
                if (this.template2Type.containsKey(identifier)) {
                    HashMap<Integer, Integer> map = this.position2Type;
                    Integer numValueOf = Integer.valueOf(i);
                    Integer num = this.template2Type.get(identifier);
                    if (num == null) {
                        num = -1;
                    }
                    map.put(numValueOf, num);
                } else {
                    DXTemplateItem dXTemplateItemFetchTemplate = this.engine.fetchTemplate(dXTemplateItem);
                    if (dXTemplateItemFetchTemplate == null) {
                        this.position2Type.put(Integer.valueOf(i), -1);
                    } else {
                        String identifier2 = dXTemplateItemFetchTemplate.getIdentifier();
                        if (this.template2Type.containsKey(identifier2)) {
                            HashMap<Integer, Integer> map2 = this.position2Type;
                            Integer numValueOf2 = Integer.valueOf(i);
                            Integer num2 = this.template2Type.get(identifier2);
                            if (num2 == null) {
                                num2 = -1;
                            }
                            map2.put(numValueOf2, num2);
                        } else {
                            this.viewTypeCounter++;
                            HashMap<String, Integer> map3 = this.template2Type;
                            Intrinsics.checkNotNull(identifier2);
                            map3.put(identifier2, Integer.valueOf(this.viewTypeCounter));
                            this.type2Template.put(Integer.valueOf(this.viewTypeCounter), dXTemplateItemFetchTemplate);
                            this.position2Type.put(Integer.valueOf(i), Integer.valueOf(this.viewTypeCounter));
                        }
                    }
                }
            }
        }
        Logger logger = Logger.INSTANCE;
        Logger.i$default(logger, "NormalDxAdapter", "buildViewTypes time=" + (System.nanoTime() - jNanoTime), null, 4, null);
        Logger.i$default(logger, "NormalDxAdapter", "prefetchDataAllTime=" + jNanoTime2, null, 4, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Integer num = this.position2Type.get(Integer.valueOf(position));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final void removeTemplate2Type(@NotNull String templateIdentifier) {
        Intrinsics.checkNotNullParameter(templateIdentifier, "templateIdentifier");
        this.template2Type.remove(templateIdentifier);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == -1) {
            return new ViewHolder(new View(this.mContext), null);
        }
        DXTemplateItem dXTemplateItem = this.type2Template.get(Integer.valueOf(viewType));
        if (dXTemplateItem == null) {
            return new ViewHolder(new View(this.mContext), null);
        }
        DXRootView result = this.engine.createView(this.mContext, dXTemplateItem).result;
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return new ViewHolder(result, dXTemplateItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getDxTemplateItem() == null) {
            return;
        }
        DinamicXEngine dinamicXEngine = this.engine;
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.taobao.android.dinamicx.DXRootView");
        dinamicXEngine.renderTemplate((DXRootView) view, this.data.getJSONObject(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    /* JADX INFO: compiled from: NormalDxAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/dx/base/NormalDxAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "dxTemplateItem", "Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "getDxTemplateItem", "()Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "setDxTemplateItem", "(Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;)V", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;)V", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        @Nullable
        public DXTemplateItem dxTemplateItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView, @Nullable DXTemplateItem dXTemplateItem) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.dxTemplateItem = dXTemplateItem;
        }

        @Nullable
        public final DXTemplateItem getDxTemplateItem() {
            return this.dxTemplateItem;
        }
    }
}
