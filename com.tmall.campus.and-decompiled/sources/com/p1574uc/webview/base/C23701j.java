package com.p1574uc.webview.base;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: renamed from: com.uc.webview.base.j */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23701j {
    /* JADX INFO: renamed from: a */
    public static String m81651a(String str) {
        if (!GlobalSettings.getBoolValue(78)) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(".jar");
        String str2 = "jar";
        if (iLastIndexOf < 0 && (iLastIndexOf = str.lastIndexOf(".dex")) > 0) {
            str2 = "dex";
        }
        if (iLastIndexOf <= 0) {
            return str;
        }
        String str3 = str.substring(0, iLastIndexOf) + str2;
        if (new File(str3).exists()) {
            return str3;
        }
        try {
            Files.createSymbolicLink(Paths.get(str3, new String[0]), Paths.get(str, new String[0]), new FileAttribute[0]);
        } catch (FileAlreadyExistsException unused) {
        } catch (IOException e) {
            Log.e("UCLoaderAndroid12", "failed to create symblic file: " + str + ", and use the default dex path: " + str, e);
            return str;
        }
        return str3;
    }
}
