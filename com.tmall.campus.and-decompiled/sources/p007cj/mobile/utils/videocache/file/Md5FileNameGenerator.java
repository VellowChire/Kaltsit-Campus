package p007cj.mobile.utils.videocache.file;

import android.text.TextUtils;
import p007cj.mobile.utils.videocache.ProxyCacheUtils;

/* JADX INFO: loaded from: classes.dex */
public class Md5FileNameGenerator implements FileNameGenerator {
    public static final int MAX_EXTENSION_LENGTH = 4;

    private String getExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || iLastIndexOf + 6 <= str.length()) ? "" : str.substring(iLastIndexOf + 1, str.length());
    }

    @Override // p007cj.mobile.utils.videocache.file.FileNameGenerator
    public String generate(String str) {
        String extension = getExtension(str);
        String strComputeMD5 = ProxyCacheUtils.computeMD5(str);
        if (TextUtils.isEmpty(extension)) {
            return strComputeMD5;
        }
        return strComputeMD5 + "." + extension;
    }
}
