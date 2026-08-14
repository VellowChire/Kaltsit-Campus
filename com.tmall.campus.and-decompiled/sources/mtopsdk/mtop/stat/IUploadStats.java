package mtopsdk.mtop.stat;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public interface IUploadStats {
    void onCommit(String str, String str2, Map<String, String> map, Map<String, Double> map2);

    void onRegister(String str, String str2, Set<String> set, Set<String> set2, boolean z);
}
