package com.taobao.android;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorMeasureSet implements Parcelable {
    public static final Parcelable.Creator<AliMonitorMeasureSet> CREATOR = new Parcelable.Creator<AliMonitorMeasureSet>() { // from class: com.taobao.android.AliMonitorMeasureSet.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorMeasureSet createFromParcel(Parcel source) {
            return AliMonitorMeasureSet.readFromParcel(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorMeasureSet[] newArray(int size) {
            return new AliMonitorMeasureSet[size];
        }
    };
    private static final int INIT_SIZE = 3;
    private List<AliMonitorMeasure> measures = new ArrayList(3);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static AliMonitorMeasureSet create() {
        return new AliMonitorMeasureSet();
    }

    public static AliMonitorMeasureSet create(Collection<String> measures) {
        AliMonitorMeasureSet aliMonitorMeasureSet = new AliMonitorMeasureSet();
        if (measures != null) {
            Iterator<String> it = measures.iterator();
            while (it.hasNext()) {
                aliMonitorMeasureSet.addMeasure(it.next());
            }
        }
        return aliMonitorMeasureSet;
    }

    public static AliMonitorMeasureSet create(String[] measures) {
        AliMonitorMeasureSet aliMonitorMeasureSet = new AliMonitorMeasureSet();
        if (measures != null) {
            for (String str : measures) {
                aliMonitorMeasureSet.addMeasure(str);
            }
        }
        return aliMonitorMeasureSet;
    }

    private AliMonitorMeasureSet() {
    }

    public boolean valid(AliMonitorMeasureValueSet measureValues) {
        if (this.measures == null) {
            return true;
        }
        if (measureValues == null) {
            return false;
        }
        for (int i = 0; i < this.measures.size(); i++) {
            AliMonitorMeasure aliMonitorMeasure = this.measures.get(i);
            if (aliMonitorMeasure != null) {
                String name = aliMonitorMeasure.getName();
                if (!measureValues.containValue(name) || !aliMonitorMeasure.valid(measureValues.getValue(name))) {
                    return false;
                }
            }
        }
        return true;
    }

    public AliMonitorMeasureSet addMeasure(AliMonitorMeasure measure) {
        if (!this.measures.contains(measure)) {
            this.measures.add(measure);
        }
        return this;
    }

    public AliMonitorMeasureSet addMeasure(String name) {
        return addMeasure(new AliMonitorMeasure(name));
    }

    public AliMonitorMeasure getMeasure(String name) {
        for (AliMonitorMeasure aliMonitorMeasure : this.measures) {
            if (aliMonitorMeasure.getName().equals(name)) {
                return aliMonitorMeasure;
            }
        }
        return null;
    }

    public List<AliMonitorMeasure> getMeasures() {
        return this.measures;
    }

    public void setConstantValue(AliMonitorMeasureValueSet measureValues) {
        List<AliMonitorMeasure> list = this.measures;
        if (list == null || measureValues == null) {
            return;
        }
        for (AliMonitorMeasure aliMonitorMeasure : list) {
            if (aliMonitorMeasure.getConstantValue() != null && measureValues.getValue(aliMonitorMeasure.getName()) == null) {
                measureValues.setValue(aliMonitorMeasure.getName(), aliMonitorMeasure.getConstantValue().doubleValue());
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        AliMonitorMeasure[] aliMonitorMeasureArr;
        List<AliMonitorMeasure> list = this.measures;
        if (list != null) {
            try {
                Object[] array = list.toArray();
                if (array != null) {
                    aliMonitorMeasureArr = new AliMonitorMeasure[array.length];
                    for (int i = 0; i < array.length; i++) {
                        aliMonitorMeasureArr[i] = (AliMonitorMeasure) array[i];
                    }
                } else {
                    aliMonitorMeasureArr = null;
                }
                dest.writeParcelableArray(aliMonitorMeasureArr, flags);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static AliMonitorMeasureSet readFromParcel(Parcel source) {
        AliMonitorMeasureSet aliMonitorMeasureSetCreate = create();
        try {
            Parcelable[] parcelableArray = source.readParcelableArray(AliMonitorMeasureSet.class.getClassLoader());
            if (parcelableArray != null) {
                ArrayList arrayList = new ArrayList(parcelableArray.length);
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((AliMonitorMeasure) parcelable);
                }
                aliMonitorMeasureSetCreate.measures = arrayList;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return aliMonitorMeasureSetCreate;
    }

    public void upateMeasures(List<AliMonitorMeasure> configMeasures) {
        int size = this.measures.size();
        int size2 = configMeasures.size();
        for (int i = 0; i < size; i++) {
            for (int i2 = 0; i2 < size2; i2++) {
                if (TextUtils.equals(this.measures.get(i).name, configMeasures.get(i2).name)) {
                    this.measures.get(i).setRange(configMeasures.get(i2).getMin(), configMeasures.get(i2).getMax());
                }
            }
        }
    }

    public void upateMeasure(AliMonitorMeasure newMeasure) {
        int size = this.measures.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(this.measures.get(i).name, newMeasure.name)) {
                this.measures.get(i).setRange(newMeasure.getMin(), newMeasure.getMax());
                this.measures.get(i).setConstantValue(newMeasure.getConstantValue());
            }
        }
    }
}
