package com.taobao.update.datasource.slide;

/* JADX INFO: loaded from: classes7.dex */
public class PodNameGetter {
    public static PodNameGetter podNameGetter;
    public String productName;

    public static PodNameGetter create(String str) {
        if (podNameGetter == null) {
            podNameGetter = new PodNameGetter(str);
        }
        return podNameGetter;
    }

    public PodNameGetter(String str) {
        this.productName = str;
    }

    public String getPodName(String str) {
        return "com.alibaba.mtl.mudp." + this.productName + "." + str;
    }

    public String[] getPodNames() {
        return new String[]{"com.alibaba.mtl.mudp." + this.productName + ".main", "com.alibaba.mtl.mudp." + this.productName + ".dynamic", "com.alibaba.mtl.mudp." + this.productName + ".instantpatch", "com.alibaba.mtl.mudp." + this.productName + ".dexpatch"};
    }
}
