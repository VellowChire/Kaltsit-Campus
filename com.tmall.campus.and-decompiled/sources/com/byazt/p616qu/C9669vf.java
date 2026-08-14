package com.byazt.p616qu;

import android.text.TextUtils;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qu.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2345, 16})
public class C9669vf implements InterfaceC7873a {

    /* JADX INFO: renamed from: a */
    public InterfaceC9668a f43361a;

    /* JADX INFO: renamed from: dt */
    public byte f43362dt;

    /* JADX INFO: renamed from: fo */
    public int f43363fo;

    /* JADX INFO: renamed from: g */
    public String f43364g;

    /* JADX INFO: renamed from: i */
    public long f43365i;

    /* JADX INFO: renamed from: ju */
    public int f43366ju;

    /* JADX INFO: renamed from: l */
    public String f43367l;

    /* JADX INFO: renamed from: mj */
    public long f43368mj;

    /* JADX INFO: renamed from: t */
    public byte f43369t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f43370vf;

    /* JADX INFO: renamed from: w */
    public long f43371w;

    /* JADX INFO: renamed from: y */
    public String f43372y;

    /* JADX INFO: renamed from: z */
    public byte f43373z;

    public C9669vf(String str, JSONObject jSONObject) {
        this.f43364g = str;
        this.f43370vf = jSONObject;
    }

    public C9669vf(String str, InterfaceC9668a interfaceC9668a) {
        this.f43364g = str;
        this.f43361a = interfaceC9668a;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: vf */
    public InterfaceC9668a mo34752vf() {
        return this.f43361a;
    }

    private C9669vf() {
    }

    /* JADX INFO: renamed from: t */
    public void m46215t(String str) {
        this.f43367l = str;
    }

    /* JADX INFO: renamed from: z */
    public String m46216z() {
        return this.f43367l;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: mj */
    public synchronized JSONObject mo34749mj() {
        InterfaceC9668a interfaceC9668a;
        try {
            if (this.f43370vf == null && (interfaceC9668a = this.f43361a) != null) {
                this.f43370vf = interfaceC9668a.mo39608vf(m46216z());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f43370vf;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: vf */
    public void mo34757vf(JSONObject jSONObject) {
        this.f43370vf = jSONObject;
    }

    /* JADX INFO: renamed from: dt */
    public static InterfaceC7873a m46212dt(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            int iOptInt2 = jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY);
            C9669vf c9669vf = new C9669vf();
            c9669vf.mo34753vf((byte) iOptInt);
            c9669vf.mo34741a((byte) iOptInt2);
            c9669vf.mo34757vf(jSONObject.optJSONObject("event"));
            c9669vf.mo34756vf(jSONObject.optString("localId"));
            c9669vf.mo34744a(jSONObject.optString("genTime"));
            c9669vf.mo34754vf(jSONObject.optInt("channel"));
            return c9669vf;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m46214t(byte b) {
        this.f43373z = b;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: a */
    public byte mo34740a() {
        return this.f43373z;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: t */
    public String mo34750t() {
        return this.f43364g;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: dt */
    public byte mo34745dt() {
        return this.f43369t;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: vf */
    public void mo34753vf(byte b) {
        this.f43369t = b;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: vf */
    public void mo34756vf(String str) {
        this.f43364g = str;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: a */
    public void mo34744a(String str) {
        this.f43372y = str;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: vf */
    public void mo34755vf(long j) {
        this.f43365i = j;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: y */
    public long mo34759y() {
        return this.f43365i;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: a */
    public void mo34743a(long j) {
        this.f43371w = j;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: g */
    public long mo34747g() {
        return this.f43371w;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: t */
    public void mo34751t(long j) {
        this.f43368mj = j;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: vf */
    public void mo34754vf(int i) {
        this.f43366ju = i;
    }

    /* JADX INFO: renamed from: l */
    public String m46213l() {
        return this.f43372y;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: a */
    public void mo34741a(byte b) {
        this.f43362dt = b;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: i */
    public byte mo34748i() {
        return this.f43362dt;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: w */
    public String mo34758w() {
        if (TextUtils.isEmpty(this.f43364g)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.f43364g);
            jSONObject.put("event", mo34749mj());
            jSONObject.put("genTime", m46213l());
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, (int) this.f43362dt);
            jSONObject.put("type", (int) this.f43369t);
            jSONObject.put("channel", this.f43366ju);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: a */
    public void mo34742a(int i) {
        this.f43363fo = i;
    }

    @Override // com.byazt.p376ft.InterfaceC7873a
    /* JADX INFO: renamed from: fo */
    public int mo34746fo() {
        return this.f43363fo;
    }
}
