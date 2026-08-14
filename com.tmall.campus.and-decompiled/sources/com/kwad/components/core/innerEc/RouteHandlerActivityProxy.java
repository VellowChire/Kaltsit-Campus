package com.kwad.components.core.innerEc;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.anythink.core.common.p157m.C4913q;
import com.kwad.components.offline.api.adInnerEc.login.InnerEcLoginResponse;
import com.kwad.sdk.api.proxy.IActivityProxy;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class RouteHandlerActivityProxy extends IActivityProxy {
    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        InnerEcLoginResponse innerEcLoginResponse = new InnerEcLoginResponse();
        if (intent != null) {
            try {
                if (intent.getExtras() != null) {
                    Bundle extras = intent.getExtras();
                    innerEcLoginResponse.setCode(extras.getString("kwai_response_code"));
                    innerEcLoginResponse.setState(extras.getString("kwai_state"));
                    innerEcLoginResponse.setAccessToken(extras.getString("kwai_response_access_token"));
                    innerEcLoginResponse.setErrorCode(extras.getInt("kwai_response_error_code"));
                    innerEcLoginResponse.setErrorMsg(extras.getString("kwai_response_error_msg"));
                    innerEcLoginResponse.setCommand(extras.getString("kwai_command"));
                    innerEcLoginResponse.setHasLoggedIn(extras.getBoolean("kwai_response_login_status"));
                    C13636e.m63439rf().m63442a(innerEcLoginResponse, getActivity());
                    return;
                }
            } catch (Throwable th) {
                innerEcLoginResponse.setErrorCode(C4913q.f15302h);
                innerEcLoginResponse.setErrorMsg("route exception = " + th.getMessage());
                C13636e.m63439rf().m63442a(innerEcLoginResponse, getActivity());
                getActivity().setIntent(null);
                finish();
                return;
            }
        }
        innerEcLoginResponse.setErrorCode(C4913q.f15302h);
        innerEcLoginResponse.setErrorMsg("route null intent");
        C13636e.m63439rf().m63442a(innerEcLoginResponse, getActivity());
    }
}
