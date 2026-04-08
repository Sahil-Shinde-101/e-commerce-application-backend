package org.dnyanyog.services;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

import org.dnyanyog.dto.SignupRequest;
import org.dnyanyog.dto.SignupResponse;
import org.dnyanyog.encryption.EncryptionUtil;
import org.dnyanyog.entity.Users;
import org.dnyanyog.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsersService {
	
	@Autowired
	UsersRepository usersRepo;
	
	@Autowired
	EncryptionUtil encryptionService;
	
	public SignupResponse addUser(SignupRequest request)
	{
		SignupResponse signupResponse = new SignupResponse();
		
		if (usersRepo.findByEmail(request.getEmail()) != null) {
            signupResponse.setStatus("Unsuccess");
            signupResponse.setMessage("Email is already registered. Please login.");
            return signupResponse;
        }

        Users user = new Users();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setUserCode("USR" + System.currentTimeMillis());
        try {
			user.setPassword(encryptionService.encrypt(request.getPassword()));
		}
        catch (Exception e) {
		    e.printStackTrace();
		    signupResponse.setStatus("Unsuccess");
		    signupResponse.setMessage("Error during password decryption");
		    return signupResponse;
		}

        usersRepo.save(user);

        signupResponse.setStatus("Success");
        signupResponse.setMessage("User registered successfully. Please log in.");
        return signupResponse;
    }
	
}


