package com.taobao.android.dinamicx.eventchain;

/* JADX INFO: compiled from: DXEventChainCallback.java */
/* JADX INFO: loaded from: classes6.dex */
class NextEventInfo {
    private String abilityType;
    private String eventName;

    public NextEventInfo(String str, String str2) {
        this.abilityType = str;
        this.eventName = str2;
    }

    public String getAbilityType() {
        return this.abilityType;
    }

    public void setAbilityType(String str) {
        this.abilityType = str;
    }

    public String getEventName() {
        return this.eventName;
    }

    public void setEventName(String str) {
        this.eventName = str;
    }
}
