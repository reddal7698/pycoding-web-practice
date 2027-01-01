package com.pycoding.backend.member;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SignupService {
    private final MemberReposotory members;
    private final PasswordEncoder encoder;

    public SignupService(MemberReposotory members, PasswordEncoder encoder) {
        this.members = members;
        this.encoder = encoder;
    }

    public SignupResponse register(SignupRequest request) {
        String name = request.username();
        if(members.existsByUsername(name)) {
            throw new DuplicateUsernameException();
        }

        String hash = encoder.encode(request.password());
        try {
            Member saved = members.saveAndFlush(new Member(name, hash));
            return new SignupResponse(saved.getId(), saved.getUsername());
        } catch(DataIntegrityViolationException ex) {
            if(members.existsByUsername(name)) {
                throw new DuplicateUsernameException();
            }
            throw ex;
        }
    }
}

class DuplicateUsernameException extends RuntimeException {}