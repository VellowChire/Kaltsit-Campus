package com.tmall.campus.scancode.widget;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes7.dex */
public enum ScanType {
    SCAN_MA("MA");

    private final String value;

    ScanType(String str) {
        this.value = str;
    }

    public static ScanType getType(String str) {
        for (ScanType scanType : values()) {
            if (TextUtils.equals(scanType.value, str)) {
                return scanType;
            }
        }
        return SCAN_MA;
    }

    /* JADX INFO: renamed from: com.tmall.campus.scancode.widget.ScanType$1 */
    public static /* synthetic */ class C228321 {
        public static final /* synthetic */ int[] $SwitchMap$com$tmall$campus$scancode$widget$ScanType;

        static {
            int[] iArr = new int[ScanType.values().length];
            $SwitchMap$com$tmall$campus$scancode$widget$ScanType = iArr;
            try {
                iArr[ScanType.SCAN_MA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public String toBqcScanType() {
        int i = C228321.$SwitchMap$com$tmall$campus$scancode$widget$ScanType[ordinal()];
        return "MA";
    }
}
