package android.taobao.windvane.config;

import com.kuaishou.weapon.p887p0.C13009t;

/* JADX INFO: loaded from: classes.dex */
public enum EnvEnum {
    ONLINE(0, C13009t.f54752m),
    PRE(1, "wapa"),
    DAILY(2, "waptest");

    private int key;
    private String value;

    EnvEnum(int i, String str) {
        this.key = i;
        this.value = str;
    }

    public int getKey() {
        return this.key;
    }

    public void setKey(int i) {
        this.key = i;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
