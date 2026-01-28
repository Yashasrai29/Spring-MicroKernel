package org.example.plugins.modules;

import org.example.core.Plugin;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "plugin.module.A.enabled", havingValue = "true", matchIfMissing = false)
public class ModuleA implements Plugin {
    @Override
    public void initialize() {
        System.out.println("Printing Module A implementation");
    }
}
