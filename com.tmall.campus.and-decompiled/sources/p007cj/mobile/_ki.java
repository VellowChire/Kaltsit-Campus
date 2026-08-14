package p007cj.mobile;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class _ki implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f1631_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ String f1632_b = "fw_sdk_config";

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ String f1633_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ long f1634_d;

    public _ki(Context context, String str, long j) {
        this.f1631_a = context;
        this.f1633_c = str;
        this.f1634_d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferencesM848_c = _kj.m848_c(this.f1631_a, this.f1632_b);
        if (sharedPreferencesM848_c == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = sharedPreferencesM848_c.edit();
            editorEdit.putLong(this.f1633_c, this.f1634_d);
            _kj.m842_a(editorEdit);
        } catch (Exception e) {
            e.getMessage();
            Map map = (Map) _kj.f1636_b.get(this.f1632_b);
            if (map != null) {
                map.remove(this.f1633_c);
            }
        }
    }
}
