package com.alibaba.android.ultron.trade.event.model;

import com.alibaba.fastjson.JSONArray;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SimplePopupModel implements Serializable {
    AsSelect asSelect;
    JSONArray components;

    public JSONArray getComponents() {
        return this.components;
    }

    public void setComponents(JSONArray jSONArray) {
        this.components = jSONArray;
    }

    public AsSelect getAsSelect() {
        return this.asSelect;
    }

    public void setAsSelect(AsSelect asSelect) {
        this.asSelect = asSelect;
    }

    public static final class AsSelect implements Serializable {
        String max;
        String optional;
        List<String> selectedIds;

        public String getMax() {
            return this.max;
        }

        public void setMax(String str) {
            this.max = str;
        }

        public List<String> getSelectedIds() {
            return this.selectedIds;
        }

        public void setSelectedIds(List<String> list) {
            this.selectedIds = list;
        }

        public String getOptional() {
            return this.optional;
        }

        public void setOptional(String str) {
            this.optional = str;
        }
    }
}
