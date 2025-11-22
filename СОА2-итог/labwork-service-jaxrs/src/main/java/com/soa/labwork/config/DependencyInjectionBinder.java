package com.soa.labwork.config;

import com.soa.labwork.repository.InMemoryLabWorkRepository;
import com.soa.labwork.repository.LabWorkRepository;
import com.soa.labwork.service.LabWorkService;
import com.soa.labwork.service.LabWorkServiceImpl;
import org.glassfish.hk2.utilities.binding.AbstractBinder;

public class DependencyInjectionBinder extends AbstractBinder {

    @Override
    protected void configure() {
        
        bind(InMemoryLabWorkRepository.class)
                .to(LabWorkRepository.class)
                .in(jakarta.inject.Singleton.class);
        
        bind(LabWorkServiceImpl.class)
                .to(LabWorkService.class)
                .in(jakarta.inject.Singleton.class);
    }
}
