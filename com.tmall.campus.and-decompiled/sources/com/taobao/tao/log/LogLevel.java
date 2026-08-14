package com.taobao.tao.log;

import androidx.exifinterface.media.ExifInterface;
import com.ali.user.mobile.app.constant.UTConstant;

/* JADX INFO: loaded from: classes6.dex */
public enum LogLevel {
    ALL("ALL", 0),
    V("V", 0),
    D("D", 1),
    I("I", 2),
    W(ExifInterface.LONGITUDE_WEST, 3),
    E(ExifInterface.LONGITUDE_EAST, 4),
    F(UTConstant.Args.UT_SUCCESS_F, 5),
    N("N", 6),
    L("L", 6);

    private int index;
    private String name;

    LogLevel(String name, int index) {
        this.name = name;
        this.index = index;
    }

    public String getName() {
        return this.name;
    }

    public int getIndex() {
        return this.index;
    }

    public static String getName(int index) {
        for (LogLevel logLevel : values()) {
            if (logLevel.getIndex() == index) {
                return logLevel.name;
            }
        }
        return null;
    }
}
