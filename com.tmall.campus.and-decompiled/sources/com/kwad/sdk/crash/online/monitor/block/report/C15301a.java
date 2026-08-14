package com.kwad.sdk.crash.online.monitor.block.report;

import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.AbstractC15106d;
import com.kwad.sdk.crash.online.monitor.block.p1145a.C15295a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.block.report.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15301a extends AbstractC15106d {

    /* JADX INFO: renamed from: Pj */
    public static int f59678Pj = 1;
    private static volatile C15301a bfm;

    /* JADX INFO: renamed from: cx */
    public static C15301a m69761cx(Context context) {
        if (bfm == null) {
            synchronized (C15301a.class) {
                try {
                    if (bfm == null) {
                        bfm = new C15301a(context);
                    }
                } finally {
                }
            }
        }
        return bfm;
    }

    private C15301a(Context context) {
        super(new C15295a(context, f59678Pj));
    }

    @Override // com.kwad.sdk.core.report.AbstractC15106d
    /* JADX INFO: renamed from: MW */
    public final String mo68707MW() {
        return "ksad_block_actions";
    }

    @Override // com.kwad.sdk.core.report.AbstractC15106d
    public final String getTag() {
        return "perfMonitor.BlockReportDBManager";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.AbstractC15106d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public synchronized BlockReportAction mo68712f(@NonNull Cursor cursor) {
        try {
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
            return new BlockReportAction("");
        }
        return new BlockReportAction(new JSONObject(cursor.getString(0)));
    }

    @Override // com.kwad.sdk.core.report.AbstractC15106d
    /* JADX INFO: renamed from: MX */
    public final String[] mo68708MX() {
        return new String[]{"aLog"};
    }
}
