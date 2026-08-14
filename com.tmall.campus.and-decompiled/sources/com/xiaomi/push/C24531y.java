package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.push.y */
/* JADX INFO: loaded from: classes8.dex */
public class C24531y {

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, String> f78177a;

    static {
        HashMap<String, String> map = new HashMap<>();
        f78177a = map;
        map.put("FFD8FF", "jpg");
        map.put("89504E47", "png");
        map.put("47494638", "gif");
        map.put("474946", "gif");
        map.put("424D", "bmp");
    }

    /* JADX INFO: renamed from: a */
    public static long m86367a(File file) {
        long jM86367a = 0;
        try {
            File[] fileArrListFiles = file.listFiles();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                jM86367a += fileArrListFiles[i].isDirectory() ? m86367a(fileArrListFiles[i]) : fileArrListFiles[i].length();
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
        return jM86367a;
    }
}
