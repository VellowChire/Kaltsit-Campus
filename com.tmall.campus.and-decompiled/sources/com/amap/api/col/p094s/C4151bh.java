package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.help.Inputtips;
import com.amap.api.services.help.InputtipsQuery;
import com.amap.api.services.help.Tip;
import com.amap.api.services.interfaces.IInputtipsSearch;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.amap.api.col.s.bh */
/* JADX INFO: compiled from: InputtipsSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4151bh implements IInputtipsSearch {

    /* JADX INFO: renamed from: a */
    public Context f8205a;

    /* JADX INFO: renamed from: b */
    public Inputtips.InputtipsListener f8206b;

    /* JADX INFO: renamed from: c */
    public Handler f8207c;

    /* JADX INFO: renamed from: d */
    public InputtipsQuery f8208d;

    public C4151bh(Context context, Inputtips.InputtipsListener inputtipsListener) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8205a = context.getApplicationContext();
        this.f8206b = inputtipsListener;
        this.f8207c = HandlerC4260u.m6747a();
    }

    public C4151bh(Context context, InputtipsQuery inputtipsQuery) {
        this.f8205a = context.getApplicationContext();
        this.f8208d = inputtipsQuery;
        this.f8207c = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final InputtipsQuery getQuery() {
        return this.f8208d;
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void setQuery(InputtipsQuery inputtipsQuery) {
        this.f8208d = inputtipsQuery;
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void setInputtipsListener(Inputtips.InputtipsListener inputtipsListener) {
        this.f8206b = inputtipsListener;
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void requestInputtipsAsyn() {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bh.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.obj = C4151bh.this.f8206b;
                    messageObtainMessage.arg1 = 5;
                    try {
                        try {
                            C4151bh c4151bh = C4151bh.this;
                            ArrayList<? extends Parcelable> arrayListM5854a = c4151bh.m5854a(c4151bh.f8208d);
                            Bundle bundle = new Bundle();
                            bundle.putParcelableArrayList("result", arrayListM5854a);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.what = 1000;
                        } catch (AMapException e) {
                            messageObtainMessage.what = e.getErrorCode();
                        }
                    } finally {
                        C4151bh.this.f8207c.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "Inputtips", "requestInputtipsAsynThrowable");
        }
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final ArrayList<Tip> requestInputtips() throws AMapException {
        return m5854a(this.f8208d);
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void requestInputtips(String str, String str2) throws AMapException {
        requestInputtips(str, str2, null);
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void requestInputtips(String str, String str2, String str3) throws AMapException {
        if (str == null || str.equals("")) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        InputtipsQuery inputtipsQuery = new InputtipsQuery(str, str2);
        this.f8208d = inputtipsQuery;
        inputtipsQuery.setType(str3);
        requestInputtipsAsyn();
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<Tip> m5854a(InputtipsQuery inputtipsQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8205a);
            if (inputtipsQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (inputtipsQuery.getKeyword() == null || inputtipsQuery.getKeyword().equals("")) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return new C4256q(this.f8205a, inputtipsQuery).m5702b();
        } catch (Throwable th) {
            C4249j.m6618a(th, "Inputtips", "requestInputtips");
            if (th instanceof AMapException) {
                throw th;
            }
            return null;
        }
    }
}
