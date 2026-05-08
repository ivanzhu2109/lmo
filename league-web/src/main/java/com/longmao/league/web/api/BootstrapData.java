package com.longmao.league.web.api;

import com.longmao.league.application.MasterDataService;
import com.longmao.league.application.SeasonService;
import com.longmao.league.application.UserService;
import com.longmao.league.domain.EntityType;
import com.longmao.league.domain.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.EnumSet;

@Configuration
public class BootstrapData {
    @Bean
    CommandLineRunner seed(MasterDataService masterDataService, SeasonService seasonService, UserService userService) {
        return args -> {
            userService.register("admin01", "Admin1234", EnumSet.of(Role.SYS_ADMIN, Role.LEAGUE_OPERATOR));
            masterDataService.create(EntityType.LEAGUE, "LG-001", "Premier League", "bootstrap");
            seasonService.create("S-2026", "LG-001", "2026 Season", "bootstrap");
        };
    }
}
