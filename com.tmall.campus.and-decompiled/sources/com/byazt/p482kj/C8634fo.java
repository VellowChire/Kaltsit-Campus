package com.byazt.p482kj;

import com.byazt.p252ab.C6947jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10367a;
import com.byazt.p729vv.InterfaceC10369i;
import com.byazt.p789yh.C10907vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 88})
public class C8634fo implements InterfaceC10322vf {

    /* JADX INFO: renamed from: a */
    public String f38266a;

    /* JADX INFO: renamed from: dt */
    public boolean f38267dt;

    /* JADX INFO: renamed from: t */
    public C10907vf f38268t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10322vf[] f38269vf;

    public C8634fo(String str) {
        this.f38266a = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m39994vf(InterfaceC10322vf[] interfaceC10322vfArr) {
        this.f38269vf = interfaceC10322vfArr;
    }

    /* JADX INFO: renamed from: vf */
    public void m39993vf(boolean z) {
        this.f38267dt = z;
    }

    /* JADX INFO: renamed from: t */
    public boolean m39992t() {
        return this.f38267dt;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        C10907vf c10907vf = new C10907vf();
        this.f38268t = c10907vf;
        c10907vf.m53214vf(this.f38266a);
        Object[] objArr = new Object[this.f38269vf.length];
        int i = 0;
        while (true) {
            InterfaceC10322vf[] interfaceC10322vfArr = this.f38269vf;
            if (i < interfaceC10322vfArr.length) {
                InterfaceC10322vf interfaceC10322vf = interfaceC10322vfArr[i];
                if (interfaceC10322vf != null) {
                    objArr[i] = interfaceC10322vf.mo39985vf(map);
                }
                i++;
            } else {
                this.f38268t.m53215vf(objArr);
                return C6947jq.m26493vf(this.f38266a).mo26491vf(map.get("default_key"), objArr);
            }
        }
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC10369i mo39987vf() {
        return EnumC10367a.METHOD;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: a */
    public String mo39986a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f38266a);
        sb.append("(");
        InterfaceC10322vf[] interfaceC10322vfArr = this.f38269vf;
        if (interfaceC10322vfArr != null && interfaceC10322vfArr.length > 0) {
            int i = 0;
            while (true) {
                InterfaceC10322vf[] interfaceC10322vfArr2 = this.f38269vf;
                if (i >= interfaceC10322vfArr2.length) {
                    break;
                }
                sb.append(interfaceC10322vfArr2[i].mo39986a());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                i++;
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
