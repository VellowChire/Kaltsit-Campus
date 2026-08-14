package com.kwad.library.solder.lib.p1077c;

import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14363b implements Comparable<C14363b> {
    public String aEU;
    public boolean aEV;
    public ClassLoader aFA;
    public String aFr;
    public String aFs;
    public long aFt;
    public String aFu;
    public boolean aFv = false;
    public boolean aFw = true;
    public HashMap<String, String> aFx = new HashMap<>(10);
    public List<String> aFy;
    public List<String> aFz;
    public boolean enable;
    public String version;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull C14363b c14363b) {
        return -this.version.compareTo(c14363b.version);
    }

    public final String toString() {
        return "RemotePluginInfo{pluginId='" + this.aFr + DinamicTokenizer.TokenSQ + ", version='" + this.version + DinamicTokenizer.TokenSQ + ", downloadUrl='" + this.aFs + DinamicTokenizer.TokenSQ + ", fileSize=" + this.aFt + ", enable=" + this.enable + ", md5sum='" + this.aFu + DinamicTokenizer.TokenSQ + ", onlyWifiDownload=" + this.aFv + ", onlyWifiRetryDownload=" + this.aFw + ", soMd5s=" + this.aFx + ", hostPackages=" + this.aFy + ", hostInterfaces=" + this.aFz + DinamicTokenizer.TokenRBR;
    }
}
