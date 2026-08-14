package com.taobao.android;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorDimensionSet implements Parcelable {
    public static final Parcelable.Creator<AliMonitorDimensionSet> CREATOR = new Parcelable.Creator<AliMonitorDimensionSet>() { // from class: com.taobao.android.AliMonitorDimensionSet.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorDimensionSet createFromParcel(Parcel source) {
            return AliMonitorDimensionSet.readFromParcel(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AliMonitorDimensionSet[] newArray(int size) {
            return new AliMonitorDimensionSet[size];
        }
    };
    private static final int INIT_SIZE = 3;
    private static final String TAG = "DimensionSet";
    private List<AliMonitorDimension> dimensions = new ArrayList(3);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static AliMonitorDimensionSet create() {
        return new AliMonitorDimensionSet();
    }

    public static AliMonitorDimensionSet create(Collection<String> dimensions) {
        AliMonitorDimensionSet aliMonitorDimensionSet = new AliMonitorDimensionSet();
        if (dimensions != null) {
            Iterator<String> it = dimensions.iterator();
            while (it.hasNext()) {
                aliMonitorDimensionSet.addDimension(new AliMonitorDimension(it.next()));
            }
        }
        return aliMonitorDimensionSet;
    }

    public static AliMonitorDimensionSet create(String[] dimensions) {
        AliMonitorDimensionSet aliMonitorDimensionSet = new AliMonitorDimensionSet();
        if (dimensions != null) {
            for (String str : dimensions) {
                aliMonitorDimensionSet.addDimension(new AliMonitorDimension(str));
            }
        }
        return aliMonitorDimensionSet;
    }

    private AliMonitorDimensionSet() {
    }

    public boolean valid(AliMonitorDimensionValueSet dimensionValues) {
        List<AliMonitorDimension> list = this.dimensions;
        if (list == null) {
            return true;
        }
        if (dimensionValues != null) {
            Iterator<AliMonitorDimension> it = list.iterator();
            while (it.hasNext()) {
                if (!dimensionValues.containValue(it.next().getName())) {
                }
            }
            return true;
        }
        return false;
    }

    public AliMonitorDimensionSet addDimension(AliMonitorDimension dimension) {
        if (this.dimensions.contains(dimension)) {
            return this;
        }
        this.dimensions.add(dimension);
        return this;
    }

    public AliMonitorDimensionSet addDimension(String name) {
        return addDimension(new AliMonitorDimension(name));
    }

    public AliMonitorDimensionSet addDimension(String name, String constantValue) {
        return addDimension(new AliMonitorDimension(name, constantValue));
    }

    public AliMonitorDimension getDimension(String name) {
        for (AliMonitorDimension aliMonitorDimension : this.dimensions) {
            if (aliMonitorDimension.getName().equals(name)) {
                return aliMonitorDimension;
            }
        }
        return null;
    }

    public void setConstantValue(AliMonitorDimensionValueSet dimensionValues) {
        List<AliMonitorDimension> list = this.dimensions;
        if (list == null || dimensionValues == null) {
            return;
        }
        for (AliMonitorDimension aliMonitorDimension : list) {
            if (aliMonitorDimension.getConstantValue() != null && dimensionValues.getValue(aliMonitorDimension.getName()) == null) {
                dimensionValues.setValue(aliMonitorDimension.getName(), aliMonitorDimension.getConstantValue());
            }
        }
    }

    public List<AliMonitorDimension> getDimensions() {
        return this.dimensions;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        AliMonitorDimension[] aliMonitorDimensionArr;
        List<AliMonitorDimension> list = this.dimensions;
        if (list != null) {
            try {
                Object[] array = list.toArray();
                if (array != null) {
                    aliMonitorDimensionArr = new AliMonitorDimension[array.length];
                    for (int i = 0; i < array.length; i++) {
                        aliMonitorDimensionArr[i] = (AliMonitorDimension) array[i];
                    }
                } else {
                    aliMonitorDimensionArr = null;
                }
                dest.writeParcelableArray(aliMonitorDimensionArr, flags);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static AliMonitorDimensionSet readFromParcel(Parcel source) {
        AliMonitorDimensionSet aliMonitorDimensionSetCreate = create();
        try {
            Parcelable[] parcelableArray = source.readParcelableArray(AliMonitorDimensionSet.class.getClassLoader());
            if (parcelableArray != null) {
                if (aliMonitorDimensionSetCreate.dimensions == null) {
                    aliMonitorDimensionSetCreate.dimensions = new ArrayList();
                }
                for (int i = 0; i < parcelableArray.length; i++) {
                    Parcelable parcelable = parcelableArray[i];
                    if (parcelable == null || !(parcelable instanceof AliMonitorDimension)) {
                        Log.d(TAG, "parcelables[i]:" + parcelableArray[i]);
                    } else {
                        aliMonitorDimensionSetCreate.dimensions.add((AliMonitorDimension) parcelable);
                    }
                }
            }
        } catch (Throwable th) {
            Log.w(TAG, "[readFromParcel]", th);
        }
        return aliMonitorDimensionSetCreate;
    }
}
