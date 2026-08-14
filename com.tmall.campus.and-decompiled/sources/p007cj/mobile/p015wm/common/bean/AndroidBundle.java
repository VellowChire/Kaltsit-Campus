package p007cj.mobile.p015wm.common.bean;

import com.google.gson.annotations.SerializedName;
import com.kuaishou.weapon.p887p0.C13009t;

/* JADX INFO: loaded from: classes.dex */
public class AndroidBundle {

    @SerializedName(C13009t.f54740a)
    public int key;

    @SerializedName("v")
    public String value;

    public int getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(int i) {
        this.key = i;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
