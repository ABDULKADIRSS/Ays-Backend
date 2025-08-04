package com.ays.Services.Impl;

import java.util.List;
import java.util.Optional;
import com.ays.entity.User;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ays.Dto.DtoAdressIU;
import com.ays.Dto.DtoUser;
import com.ays.Dto.DtoUserIU;
import com.ays.Services.IUserService;
import com.ays.repository.UserRepository;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public DtoUser findById(Long id) {
        Optional<User> optional = userRepository.findById(id);
        if (optional.isEmpty()) {
            return null;

        }
        DtoUser dto = new DtoUser();
        BeanUtils.copyProperties(optional.get(), dto);
        return dto;

    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public DtoUser save(DtoUserIU userDto) {
        User user = new User();

        BeanUtils.copyProperties(userDto, user);

        userRepository.save(user);

        DtoUser dtoUser = new DtoUser();

        BeanUtils.copyProperties(user, dtoUser);
        return dtoUser;

    }
    @Override
public DtoUser updateUser(Long id, DtoUserIU dtoUserIU) {

    User user = userRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

    user.setName(dtoUserIU.getName());
    user.setEmail(dtoUserIU.getEmail());
    user.setPassword(dtoUserIU.getPassword());

    User updated = userRepository.save(user);
    return convertToDto(updated);
}

private DtoUser convertToDto(User user) {
    DtoUser dto = new DtoUser();
    dto.setId(String.valueOf(user.getId()));

    dto.setName(user.getName());
    dto.setEmail(user.getEmail());
    // Parola gibi özel alanları koymak istemiyorsan buraya yazma.
    return dto;
}



}
