package com.sageeczservice.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthKeyInterceptor implements HandlerInterceptor {
    public static final String AUTHKEY = "uiZynYwNJLMJhTRgYtVEZqLELLvaRHFnzohHwspSuIBvWlfNZeijBWPeVOCuQtZkmhQGMYcjFnvNLFTsAnIifBzLjjfeBYTZGmTlQSCXdOuJmBAvdwewHbJpxEKjCYWybIKOebzcyiTctUdmkOYgnNiPvPxdkYjXEmLQWbFTxnLEcuYPEeDhSlGBSjTYmIpjxrOLFznFnpYNbrNOrmhvixxCzvmFpvxAtMCApHPOidNpraUxIdmdGQefimjGAAWaPuhqkqqoMEZPAbsBEoLfCnjEygwqAbwGtnKjpzNGpMKNYdwdYKFpyJWmRgRjeZSMrSfBFEfVTXVipJpkcxMLSKCrJSUeLcHzXYVIpmTeYtJYOYOBKaTSYUNzgtdtGGXDKUCocNaktflTLyQfReemNLsJiTFHWIISLMyRmYIZxwgfCXAahPhgxTkmBykeBHSmaKVJkssfarDSXoewgeeVuLWIBSnVNGANbSTmhvlFpVabPgLJhJSGtdyWoAepUxsQFziIpzlmRLVnFUSRMwrAsZxZCanpHzvFsXSjFycDcBAsVvBaTSyHKhdiukjkgsBcJssKoUnQiyywPtHruoAdHZZTrHQFmUTBQpyiGzqzvbNeqadIgzzXZuliwJDYTWwcwlqMGxZhVTAWDGFVgnXCLaGiQkgmQoddsbSAtmTReeKBYmFZXfgfmtCFhAgpTqhbMqYwBnVoYqJenZzRPoTItexzEzWeTZzJpKPupecpPzYZTxmHqEqzXbknERsRambykWpOSoVBcHKRiFCAmUgrkCGndedNtPpHeeBCroxeuJDduxgFibvSMxlEvPskuIkkRGAFcLMhAglfGzSaJhHwTjVdiSYlSdqvYCLCKcDHTUSebURMQLUJcjQJCbnfTgCXXoqcVduUylYcDemkdOWCQFvjyTGlIWSZNuzrHrzvCdeOtbYnevHefJhHXCQCJCTYpNPUmdUQrUtWiStAZnkoUcQoNXacaVMHniYcylWodViOUFLzjRtvLTqBXwjRDBrNCdzaMwxGAsevbFDwPkArBEVnNmJAjSDYrYywRypnQNrIgXxHlZUXlhChPNUaXOPzkXSeNbDwVwMPhZcYJRXoapaP";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String apiKey = request.getHeader("authKey");
        if (apiKey != null && isValidApiKey(apiKey)) {
            return true; // Allow the request to proceed
        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false; // Block the request
        }
    }

    private boolean isValidApiKey(String apiKey) {
        return apiKey.equals(AUTHKEY);
    }

}
