package org.example.plugins.modules;

import org.example.core.Plugin;
import org.springframework.stereotype.Component;

@Component
public class ModuleB implements Plugin {
    @Override
    public void initialize() {
        System.out.println("Printing Module B implementation");
    }
}
