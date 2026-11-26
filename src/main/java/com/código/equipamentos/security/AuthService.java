package br.com.emprestimos.equipamentos.security;

import br.com.emprestimos.equipamentos.web.ApiDtos.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;
import java.time.*;

@Service public class AuthService {
    private final AuthenticationManager manager; private final JwtEncoder encoder; private final long expiration;
    public AuthService(AuthenticationManager manager,JwtEncoder encoder,@Value("${app.jwt.expiration-minutes:120}") long expiration){this.manager=manager;this.encoder=encoder;this.expiration=expiration;}
    public LoginResponse login(LoginRequest request){
        Authentication auth=manager.authenticate(new UsernamePasswordAuthenticationToken(request.email(),request.password()));
        UserDetails user=(UserDetails)auth.getPrincipal(); Instant now=Instant.now();
        JwtClaimsSet claims=JwtClaimsSet.builder().issuer("emprestimos-api").issuedAt(now).expiresAt(now.plusSeconds(expiration*60)).subject(user.getUsername()).claim("roles",user.getAuthorities().stream().map(a->a.getAuthority().replace("ROLE_","")).toList()).build();
        String token=encoder.encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(),claims)).getTokenValue(); return new LoginResponse(token,"Bearer",expiration*60);
    }
}
