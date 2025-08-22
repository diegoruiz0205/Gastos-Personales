package Control.Gastos.Personales.DataDB;

import Control.Gastos.Personales.Entities.Role;
import Control.Gastos.Personales.Repositories.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer {
    @Autowired
    private RoleRepository roleRepository;

    @PostConstruct
    public void initRoles() {
        if (roleRepository.count() == 0) {
            roleRepository.save(Role.builder().name(Role.RoleName.ROLE_USER).build());
            roleRepository.save(Role.builder().name(Role.RoleName.ROLE_ADMIN).build());
            System.out.println("✅ Roles creados correctamente");
        } else {
            System.out.println("ℹ️ Roles ya existentes, no se crearon nuevos.");
        }
    }
}
