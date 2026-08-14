package com.kwad.sdk.core.report;

import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.q */
/* JADX INFO: loaded from: classes5.dex */
public class C15119q extends AbstractC15106d {
    private static volatile C15119q aWE;
    private InterfaceC15117o aWF;

    private C15119q(Context context) {
        super(new C15118p(context, C15118p.f59633Pj));
        this.aWF = new C15111i();
    }

    /* JADX INFO: renamed from: bY */
    public static C15119q m68732bY(Context context) {
        if (aWE == null) {
            synchronized (C15119q.class) {
                try {
                    if (aWE == null) {
                        aWE = new C15119q(context);
                    }
                } finally {
                }
            }
        }
        return aWE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.AbstractC15106d
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized C15116n mo68712f(@NonNull Cursor cursor) {
        String string = cursor.getString(0);
        String string2 = cursor.getString(1);
        if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70146FY()) {
            return this.aWF.mo68726ac(string2, string);
        }
        return this.aWF.mo68726ac(string2, string);
    }

    @Override // com.kwad.sdk.core.report.AbstractC15106d
    /* JADX INFO: renamed from: MW */
    public final String mo68707MW() {
        return "ksad_actions";
    }

    @Override // com.kwad.sdk.core.report.AbstractC15106d
    public final String getTag() {
        return "ReportActionDBManager";
    }

    @Override // com.kwad.sdk.core.report.AbstractC15106d
    /* JADX INFO: renamed from: MX */
    public final String[] mo68708MX() {
        return new String[]{"aLog", "actionId"};
    }
}
