package com.ays.Services;

import java.util.List;

import com.ays.Dto.DtoUser;
import com.ays.Dto.DtoUserIU;

public interface IUserService {

    DtoUser findById(Long id);
    DtoUser save(DtoUserIU userDto);
    void deleteById(Long id);
    DtoUser updateUser(Long id, DtoUserIU dtoUserIU);


}
