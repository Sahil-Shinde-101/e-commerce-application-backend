package org.dnyanyog.services;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

import org.dnyanyog.dto.LoginRequest;
import org.dnyanyog.dto.LoginResponse;
import org.dnyanyog.encryption.EncryptionUtil;
import org.dnyanyog.entity.Users;
import org.dnyanyog.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
	
	@Autowired
	UsersRepository userRepo;
    
	@Autowired
	EncryptionUtil encryptionService;
	
	public LoginResponse validate(LoginRequest request)
	{
        LoginResponse response = new LoginResponse();
        
        Users user = userRepo.findByEmail(request.getEmail());
        if (user == null) {
            response.setStatus("Unsuccess");
            response.setMessage("User not found. Please create an account.");
            return response;
        }

        try {
			if (request.getPassword().equals(encryptionService.decrypt(user.getPassword()))) { 
			    response.setStatus("Success");
			    response.setMessage("Login Successful");
			    response.setUserId(user.getUserId());
			    response.setUserCode(user.getUserCode());
			   
			    return response;
			}
			
		} catch (Exception e) {
		    e.printStackTrace();
		    response.setStatus("Unsuccess");
		    response.setMessage("Error during password encryption");
		    return response;
		}

        response.setStatus("Unsuccess");
        response.setMessage("Login Unsuccessful.");
        return response;
	}
}
