package com.adobe.aem.guides.demo.core.models;

import javax.annotation.Resource;

import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, 
defaultInjectionStrategy = org.apache.sling.models.annotations.DefaultInjectionStrategy.OPTIONAL)

public class samplepojo {

    @ValueMapValue(name = "jcr:title")
    private String title;

    @ValueMapValue
    private String type;

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }
 
    }

