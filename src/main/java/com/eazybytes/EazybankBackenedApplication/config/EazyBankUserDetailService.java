package com.eazybytes.EazybankBackenedApplication.config;

import com.eazybytes.EazybankBackenedApplication.repository.CustomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EazyBankUserDetailService implements UserDetailsService {


    private final CustomRepository customRepository;

    //custom implementation because we have stored username,password and roles tables with different names in database ,
    // so we should provide our own implementation as per default UserDetailsService methods implementation

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer customer=customRepository.findByEmail(username).orElseThrow(()->new
                UsernameNotFoundException("User Details not found for user"+username));
        List<GrantedAuthority> authorities=List.of(new SimpleGrantedAuthority(customer.getRole()));
        return new User(customer.getEmail(), customer.getPwd(), authorities);
    }
}
