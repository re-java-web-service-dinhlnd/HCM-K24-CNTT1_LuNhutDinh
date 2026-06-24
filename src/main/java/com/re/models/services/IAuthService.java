package com.re.models.services;

import com.re.models.dtos.req.LoginReq;
import com.re.models.dtos.req.RegisterReq;
import com.re.models.dtos.res.JwtRes;

public interface IAuthService
{

    void register(RegisterReq req);

    JwtRes login(LoginReq req);

}
