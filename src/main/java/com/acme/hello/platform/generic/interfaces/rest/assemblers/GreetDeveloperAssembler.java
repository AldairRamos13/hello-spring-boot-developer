package com.acme.hello.platform.generic.interfaces.rest.assemblers;

import com.acme.hello.platform.generic.domain.model.entity.Developer;
import com.acme.hello.platform.generic.interfaces.rest.resources.GreetDeveloperRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.ObjectUtils;

/**
 * Assembler class to convert a {@link GreetDeveloperRequest} into a {@link Developer} entity.
 */
public class GreetDeveloperAssembler {
    public static Developer toEntityFromRequest(GreetDeveloperRequest request){
        if (ObjectUtils.isEmpty(request)|| StringUtils.isAnyBlank(request.firstName(),request.lastName()))
            return null;
        return Developer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .build();
        }
    }

