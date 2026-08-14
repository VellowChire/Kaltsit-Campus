package com.alibaba.ariver.resource.api.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicPluginInfo implements Parcelable {
    public static final Parcelable.Creator<DynamicPluginInfo> CREATOR = new Parcelable.Creator<DynamicPluginInfo>() { // from class: com.alibaba.ariver.resource.api.models.DynamicPluginInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DynamicPluginInfo createFromParcel(Parcel parcel) {
            return new DynamicPluginInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DynamicPluginInfo[] newArray(int i) {
            return new DynamicPluginInfo[i];
        }
    };
    private List<PluginModel> pluginModels;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicPluginInfo() {
        this.pluginModels = new ArrayList();
    }

    public DynamicPluginInfo(Parcel parcel) {
        this.pluginModels = new ArrayList();
        this.pluginModels = parcel.createTypedArrayList(PluginModel.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.pluginModels);
    }

    public boolean addPlugin(PluginModel pluginModel) {
        PluginModel next;
        if (pluginModel == null) {
            return false;
        }
        Iterator<PluginModel> it = this.pluginModels.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (TextUtils.equals(pluginModel.getAppId(), next.getAppId()) && TextUtils.equals(pluginModel.getVersion(), next.getVersion())) {
                break;
            }
        }
        if (next != null) {
            this.pluginModels.remove(next);
        }
        return this.pluginModels.add(pluginModel);
    }

    public List<PluginModel> getPluginModels() {
        return this.pluginModels;
    }
}
