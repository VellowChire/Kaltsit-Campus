package com.taobao.slide.control;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.slide.compare.ICompare;
import com.taobao.slide.util.Precondition;

/* JADX INFO: loaded from: classes6.dex */
public class LocalProp {
    public ICompare compare;
    public boolean isDefault = false;
    public String key;
    public String value;

    public LocalProp(@NonNull String str, @Nullable String str2, @NonNull ICompare iCompare) {
        Precondition.checkNotEmpty(str, "key is empty");
        Precondition.checkNotNull(iCompare, "compare is null");
        this.key = str;
        this.value = str2;
        this.compare = iCompare;
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public ICompare getCompare() {
        return this.compare;
    }

    public LocalProp setDefault(boolean z) {
        this.isDefault = z;
        return this;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public String toString() {
        return String.format("%s='%s' type:'%s'", this.key, this.value, this.compare.getClass().getSimpleName());
    }
}
