package co.edu.unicauca.reportesplusAPI.config;

import co.edu.unicauca.reportesplusAPI.permisos.PermisoResponseDTO;
import co.edu.unicauca.reportesplusAPI.permisos.PermisoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;

@Component
@Slf4j
@RequiredArgsConstructor
public class GrantedAuthoritiesConverter implements Converter<Jwt, Collection<GrantedAuthority>> {
    private final PermisoService userService;

    @Value("${auth0.audience}")
    private String namespace;

    @Override
    public Collection<GrantedAuthority> convert(@NonNull Jwt jwt) {
        String email = jwt.getClaim(namespace + "email");
        var grantedAuthorities = getUserAuthorities(email);
        log.trace("Configured granted authorities: {}", grantedAuthorities);
        return grantedAuthorities;
    }

    public Collection<GrantedAuthority> getUserAuthorities(String email) {
        var authorities = new ArrayList<GrantedAuthority>();
        userService.obtenerPermisosPorUsuario(email).stream()
            .map(PermisoResponseDTO::getIdDestino)
            .distinct()
            .map(SimpleGrantedAuthority::new)
            .forEach(authorities::add);
        return authorities;
    }
}
