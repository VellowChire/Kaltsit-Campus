package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6336kd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.AdResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.basic.ADNAdResponse;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.beizi.fusion.xp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6772xp implements InterfaceC6628ua {

    /* JADX INFO: renamed from: a */
    private final Context f27602a;

    public AbstractC6772xp(Context context) {
        this.f27602a = context.getApplicationContext();
    }

    @Override // com.beizi.fusion.InterfaceC6628ua
    /* JADX INFO: renamed from: a */
    public void mo20066a(int i, InputStream inputStream) {
        AdResponseModel adResponseModelM25744a;
        EnumC6424n1[] enumC6424n1Arr = new EnumC6424n1[1];
        try {
            String strM23555a = AbstractC6479p0.m23555a(this.f27602a, AbstractC6479p0.m23560b(), "asnpAdPattern", "101,1001");
            adResponseModelM25744a = m25744a(new String(((InterfaceC6336kd) C6229gh.m21489a().m25701b(this.f27602a)).mo21203a(AbstractC6086be.m20136b(inputStream), strM23555a, InterfaceC6336kd.a.NOT_APPEND, true), "UTF-8"), enumC6424n1Arr);
        } catch (IOException e) {
            AbstractC6556rm.m24193a(e);
            enumC6424n1Arr[0] = EnumC6424n1.ERROR_RESPONSE_PARSE_FAILED;
            adResponseModelM25744a = null;
        }
        mo19394a(adResponseModelM25744a, enumC6424n1Arr);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo19394a(AdResponseModel adResponseModel, EnumC6424n1[] enumC6424n1Arr);

    /* JADX INFO: renamed from: b */
    public abstract void mo19395b(InterfaceC6491pc interfaceC6491pc);

    @Override // com.beizi.fusion.InterfaceC6628ua
    /* JADX INFO: renamed from: a */
    public void mo19408a(InterfaceC6491pc interfaceC6491pc) {
        mo19395b(interfaceC6491pc);
    }

    /* JADX INFO: renamed from: a */
    private AdResponseModel m25744a(String str, EnumC6424n1[] enumC6424n1Arr) {
        if (!TextUtils.isEmpty(str)) {
            ADNAdResponse aDNAdResponse = new ADNAdResponse(AbstractC6495pg.m23793c(str));
            if (aDNAdResponse.isResponseValid()) {
                AdResponseModel data = aDNAdResponse.getData();
                if (!data.hasParseException()) {
                    return data;
                }
                if (enumC6424n1Arr != null && enumC6424n1Arr.length > 0) {
                    enumC6424n1Arr[0] = EnumC6424n1.ERROR_RESPONSE_PARSE_FAILED;
                }
                return null;
            }
        }
        if (enumC6424n1Arr != null && enumC6424n1Arr.length > 0) {
            enumC6424n1Arr[0] = EnumC6424n1.ERROR_REQUEST_FAILED;
        }
        return null;
    }
}
