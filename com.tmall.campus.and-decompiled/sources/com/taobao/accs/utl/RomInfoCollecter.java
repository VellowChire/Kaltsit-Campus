package com.taobao.accs.utl;

/* JADX INFO: loaded from: classes6.dex */
public abstract class RomInfoCollecter {
    protected RomInfoCollecter mNextCollecter;

    public abstract String collect();

    public static RomInfoCollecter getCollecter() {
        return new HuaWeiRomCollecter();
    }
}
