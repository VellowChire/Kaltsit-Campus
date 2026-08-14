package com.byazt.p623rd;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p645s.DownloadInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rd.dt */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9720dt {
    /* JADX INFO: renamed from: a */
    InterfaceC9728mj mo46815a();

    /* JADX INFO: renamed from: a */
    void mo46816a(String str);

    /* JADX INFO: renamed from: a */
    boolean mo46817a(DownloadModel downloadModel, DownloadInfo downloadInfo);

    /* JADX INFO: renamed from: t */
    boolean mo46818t();

    /* JADX INFO: renamed from: vf */
    AlertDialog mo46819vf(Activity activity, boolean z, C9731vf c9731vf);

    /* JADX INFO: renamed from: vf */
    String mo46820vf(boolean z);

    /* JADX INFO: renamed from: vf */
    JSONObject mo46821vf();

    /* JADX INFO: renamed from: vf */
    void mo46822vf(int i, String str, Map<String, Object> map, InterfaceC9724i interfaceC9724i);

    /* JADX INFO: renamed from: vf */
    void mo46823vf(Activity activity, String[] strArr, InterfaceC9732w interfaceC9732w);

    /* JADX INFO: renamed from: vf */
    void mo46824vf(C9733y c9733y, boolean z);

    /* JADX INFO: renamed from: vf */
    void mo46825vf(String str, byte[] bArr, String str2, InterfaceC9724i interfaceC9724i);

    /* JADX INFO: renamed from: vf */
    void mo46826vf(WeakReference<Context> weakReference, boolean z, C9731vf c9731vf);

    /* JADX INFO: renamed from: vf */
    void mo46827vf(JSONObject jSONObject, String str);

    /* JADX INFO: renamed from: vf */
    boolean mo46828vf(Context context, String str);

    /* JADX INFO: renamed from: vf */
    boolean mo46829vf(DownloadModel downloadModel);

    /* JADX INFO: renamed from: vf */
    boolean mo46830vf(DownloadModel downloadModel, DownloadInfo downloadInfo);

    /* JADX INFO: renamed from: vf */
    boolean mo46831vf(String str);
}
