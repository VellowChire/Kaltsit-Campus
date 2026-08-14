package com.taobao.slide.model;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class SubKey {
    public String[] podNames;

    public SubKey(String[] strArr) {
        this.podNames = strArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.podNames, ((SubKey) obj).podNames);
    }

    public int hashCode() {
        return Arrays.hashCode(this.podNames);
    }

    public String toString() {
        return "SubKey{podNames=" + Arrays.toString(this.podNames) + DinamicTokenizer.TokenRBR;
    }
}
