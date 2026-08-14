package com.kwad.library.solder.lib;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.library.solder.lib.ext.C14372d;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.library.solder.lib.p1078d.C14367c;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.C15637y;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.h */
/* JADX INFO: loaded from: classes5.dex */
public class C14376h extends C14375g {
    public C14376h(String str) {
        super(str);
    }

    @Override // com.kwad.library.solder.lib.C14375g, com.kwad.library.solder.lib.p1075a.AbstractC14351a
    /* JADX INFO: renamed from: l */
    public void mo66075l(Context context, String str) {
        ClassLoader classLoader;
        super.mo66075l(context, str);
        getId();
        File file = new File(str);
        try {
            File fileM66272f = m66272f(file);
            this.aEE = fileM66272f;
            try {
                try {
                    m66270c(m66269a(context, file, fileM66272f));
                    C14363b c14363b = this.aEK;
                    if (c14363b == null || (classLoader = c14363b.aFA) == null) {
                        classLoader = getClass().getClassLoader();
                    }
                    synchronized (Runtime.getRuntime()) {
                        try {
                            try {
                                C14372d.m66249c(classLoader, this.aEE);
                            } finally {
                                PluginError.LoadError loadError = new PluginError.LoadError(th, 4004);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (PluginError.LoadError e) {
                    C15637y.m71451V(file);
                    throw e;
                }
            } catch (IOException th2) {
                throw new PluginError.LoadError(th2, i);
            }
        } catch (IOException e2) {
            throw new PluginError.LoadError(e2, 4003);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m66270c(Set<File> set) throws Throwable {
        C14363b c14363b = this.aEK;
        if (c14363b == null || c14363b.aFx.size() <= 0 || set == null) {
            return;
        }
        for (Map.Entry<String, String> entry : this.aEK.aFx.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                for (File file : set) {
                    String fileMD5Digest = C15559an.getFileMD5Digest(file);
                    if (file.getName().equals(key)) {
                        if (!TextUtils.equals(fileMD5Digest, value)) {
                            m66271d(set);
                            throw new PluginError.LoadError(new Exception(file.getName() + " Md5 check error,find " + fileMD5Digest + ",except " + value), 4008);
                        }
                    }
                }
                throw new PluginError.LoadError(new Exception(key + " not found"), 4001);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m66271d(Set<File> set) {
        Iterator<File> it = set.iterator();
        while (it.hasNext()) {
            C15637y.m71451V(it.next());
        }
    }

    /* JADX INFO: renamed from: f */
    private File m66272f(File file) throws IOException {
        File file2 = new File(file.getParentFile(), this.aEj.m66234Eo());
        C15637y.m71462aa(file2);
        return file2;
    }

    /* JADX INFO: renamed from: a */
    private Set<File> m66269a(Context context, File file, File file2) throws IOException {
        String[] list;
        Objects.toString(file2);
        HashSet hashSet = new HashSet();
        if (file2.exists() && (list = file2.list()) != null && list.length > 0) {
            for (String str : list) {
                hashSet.add(new File(file2.getAbsolutePath() + File.separator + str));
            }
            return hashSet;
        }
        File file3 = new File(file2.getParentFile(), this.aEj.m66235Ep());
        C15637y.m71462aa(file3);
        Iterator<String> it = C14367c.m66211b(file, file3).iterator();
        while (it.hasNext()) {
            File fileM66210a = C14367c.m66210a(file3, it.next(), file2);
            if (fileM66210a != null) {
                hashSet.add(fileM66210a);
            }
        }
        C15637y.m71451V(file3);
        return hashSet;
    }
}
