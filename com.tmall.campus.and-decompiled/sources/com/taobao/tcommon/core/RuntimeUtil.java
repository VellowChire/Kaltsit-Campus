package com.taobao.tcommon.core;

import android.content.Context;
import android.os.Looper;
import android.util.TypedValue;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.tcommon.log.FLog;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes6.dex */
public class RuntimeUtil {
    public static final FileFilter CPU_FILTER = new FileFilter() { // from class: com.taobao.tcommon.core.RuntimeUtil.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (name.charAt(i) < '0' || name.charAt(i) > '9') {
                    return false;
                }
            }
            return true;
        }
    };

    public static boolean isMainThread() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    public static String getClassShortName(Class cls) {
        String name = cls.getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }

    public static boolean isPictureResource(Context context, int i) {
        CharSequence charSequence;
        TypedValue typedValue = new TypedValue();
        try {
            context.getResources().getValue(i, typedValue, true);
        } catch (Exception e) {
            FLog.m78599e("TCommon", "get resources type value error=%s", e);
        }
        int i2 = typedValue.type;
        if ((i2 != 1 && i2 != 3) || (charSequence = typedValue.string) == null) {
            return false;
        }
        String string = charSequence.toString();
        return string.endsWith(PictureMimeType.PNG) || string.endsWith(PictureMimeType.JPG) || string.endsWith(".webp");
    }
}
