package p007cj.mobile;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class _kh implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f1627_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ String f1628_b = "fw_sdk_config";

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ String f1629_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ boolean f1630_d;

    public _kh(Context context, String str, boolean z) {
        this.f1627_a = context;
        this.f1629_c = str;
        this.f1630_d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferencesM848_c = _kj.m848_c(this.f1627_a, this.f1628_b);
        if (sharedPreferencesM848_c == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = sharedPreferencesM848_c.edit();
            editorEdit.putBoolean(this.f1629_c, this.f1630_d);
            _kj.m842_a(editorEdit);
        } catch (Exception e) {
            e.getMessage();
            Map map = (Map) _kj.f1636_b.get(this.f1628_b);
            if (map != null) {
                map.remove(this.f1629_c);
            }
        }
    }
}
