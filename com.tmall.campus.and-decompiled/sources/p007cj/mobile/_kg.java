package p007cj.mobile;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class _kg implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f1623_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ String f1624_b = "fw_sdk_config";

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ String f1625_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ String f1626_d;

    public _kg(Context context, String str, String str2) {
        this.f1623_a = context;
        this.f1625_c = str;
        this.f1626_d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferencesM848_c = _kj.m848_c(this.f1623_a, this.f1624_b);
        if (sharedPreferencesM848_c == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = sharedPreferencesM848_c.edit();
            editorEdit.putString(this.f1625_c, this.f1626_d);
            _kj.m842_a(editorEdit);
        } catch (Exception e) {
            e.getMessage();
            Map map = (Map) _kj.f1636_b.get(this.f1624_b);
            if (map != null) {
                map.remove(this.f1625_c);
            }
        }
    }
}
