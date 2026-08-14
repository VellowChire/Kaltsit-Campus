package com.alibaba.android.ultron.vfw.util;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.DXError;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class DinamicUtil {
    @NonNull
    public static String dealDxError(DXError dXError) {
        StringBuilder sb = new StringBuilder();
        if (dXError == null) {
            sb.append("dxError is null");
            return sb.toString();
        }
        Iterator<DXError.DXErrorInfo> it = dXError.dxErrorInfoList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
        }
        return sb.toString();
    }
}
