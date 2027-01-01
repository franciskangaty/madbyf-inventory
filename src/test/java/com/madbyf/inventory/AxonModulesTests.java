package com.madbyf.inventory;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class AxonModulesTests {

    @Test
    void modulesVerify() {
        ApplicationModules.of(InventoryApplication.class).verify();
    }
}
