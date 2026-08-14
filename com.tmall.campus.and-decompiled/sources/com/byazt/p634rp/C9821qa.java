package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.C10341a;
import com.byazt.p721vl.InterfaceC10342vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.qa */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 50})
public class C9821qa implements InterfaceC9813lg, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9813lg f44094a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44095vf;

    public C9821qa(InterfaceC9813lg interfaceC9813lg) {
        this.f44094a = interfaceC9813lg;
    }

    public C9821qa(Function function) {
        this.f44095vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44094a != null ? this.f44094a : this.f44095vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44094a = null;
            this.f44095vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onAdEventReport(String str, String str2, String str3, String str4) {
        if (this.f44094a != null) {
            this.f44094a.onAdEventReport(str, str2, str3, str4);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(3, str3);
        sparseArray.put(4, str4);
        this.f44095vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onAdEventReport(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, InterfaceC10342vf interfaceC10342vf) {
        InterfaceC10342vf c10341a = interfaceC10342vf;
        if (this.f44094a != null) {
            this.f44094a.onAdEventReport(str, str2, str3, str4, str5, jSONObject, interfaceC10342vf);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(3, str3);
        sparseArray.put(4, str4);
        sparseArray.put(5, str5);
        sparseArray.put(6, jSONObject);
        if (c10341a != null) {
            c10341a = new C10341a(c10341a);
        }
        sparseArray.put(7, c10341a);
        this.f44095vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onAppLogMiscEvent(String str, JSONObject jSONObject) {
        if (this.f44094a != null) {
            this.f44094a.onAppLogMiscEvent(str, jSONObject);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        this.f44095vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onExceptionEvent(String str, JSONObject jSONObject, Throwable th) {
        if (this.f44094a != null) {
            this.f44094a.onExceptionEvent(str, jSONObject, th);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        sparseArray.put(3, th);
        this.f44095vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onStatsEvent(String str, JSONObject jSONObject) {
        if (this.f44094a != null) {
            this.f44094a.onStatsEvent(str, jSONObject);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        this.f44095vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9813lg
    public void onStatsEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.f44094a != null) {
            this.f44094a.onStatsEvent(str, jSONObject, jSONObject2);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        sparseArray.put(3, jSONObject2);
        this.f44095vf.apply(sparseArray);
    }
}
