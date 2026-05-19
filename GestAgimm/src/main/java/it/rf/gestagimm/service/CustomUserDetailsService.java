package it.rf.gestagimm.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.repository.OperatoreRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private OperatoreRepository operatoreRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Operatore user = operatoreRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Utente non trovato: " + username);
        }

        String role = "ROLE_OPERATOR";
        if (user.getCatOp() != null && "Admin".equalsIgnoreCase(user.getCatOp().getDescrizioneOperatore())) {
            role = "ROLE_ADMIN";
        }

        return new User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(role))
        );
    }
}

